import { cp, readdir, readFile, writeFile } from 'node:fs/promises'
import { resolve, relative, join, extname } from 'node:path'
import { pathToFileURL } from 'node:url'
import CleanCSS from 'clean-css'
import { minify as minifyHtml } from 'html-minifier-terser'
import { minify as minifyJs } from 'terser'

export async function compress(text, extension) {
    if (extension === '.js') {
        const result = await minifyJs(text, {
            compress: false,
            mangle: false,
            format: { comments: /^!|@license|@preserve/ },
        })
        return result.code
    }
    if (extension === '.css') {
        const result = new CleanCSS({ level: 1, rebase: false }).minify(text)
        if (result.errors.length) throw new Error(result.errors.join('\n'))
        return result.styles
    }
    return minifyHtml(text, {
        collapseWhitespace: true,
        conservativeCollapse: true,
        removeComments: false,
        removeAttributeQuotes: false,
        minifyJS: false,
        minifyCSS: false,
        // Thymeleaf expressions and prototype/comment-based control flow are executable template syntax.
        ignoreCustomFragments: [/<script\b[^>]*>[\s\S]*?<\/script\s*>/gi,
            /<style\b[^>]*>[\s\S]*?<\/style\s*>/gi],
    })
}

export async function minifyResources(source, output) {
    const sourceRoot = resolve(source)
    const outputRoot = resolve(output)
    if (sourceRoot === outputRoot || sourceRoot.startsWith(outputRoot + '/') || outputRoot.startsWith(sourceRoot + '/')) {
        throw new Error('Minification output must be separate from source resources')
    }
    // Prepare a complete resource tree. Maven copies it into the actual classes directory,
    // which Clover may redirect after plugin configuration has already been interpolated.
    await cp(sourceRoot, outputRoot, { recursive: true })
    let files = 0
    let before = 0
    let after = 0
    async function visit(directory) {
        for (const entry of await readdir(directory, { withFileTypes: true })) {
            const path = join(directory, entry.name)
            if (entry.isDirectory()) {
                if (entry.name !== 'vendor') await visit(path)
                continue
            }
            const extension = extname(path)
            if (!['.js', '.css', '.html'].includes(extension) || /\.min\.(js|css)$/.test(path)) continue
            const name = relative(sourceRoot, path)
            if (!name.startsWith('static/') && !name.startsWith('templates/')) continue
            // Always read originals: incremental builds must never minify their own previous output.
            const text = await readFile(path, 'utf8')
            const compressed = await compress(text, extension)
            await writeFile(join(outputRoot, name), compressed, 'utf8')
            files++
            before += Buffer.byteLength(text)
            after += Buffer.byteLength(compressed)
        }
    }
    await visit(sourceRoot)
    return { files, before, after }
}

if (process.argv[1] && import.meta.url === pathToFileURL(resolve(process.argv[1])).href) {
    const source = process.argv[2] || process.env.VOTEEASY_RESOURCE_SOURCE
    const output = process.argv[3] || process.env.VOTEEASY_RESOURCE_OUTPUT
    if (!source || !output) {
        throw new Error('Supply source resources and Maven output directory as arguments or VOTEEASY_RESOURCE_SOURCE/VOTEEASY_RESOURCE_OUTPUT')
    }
    const result = await minifyResources(source, output)
    const percentSaved = result.before ? Math.round((result.before - result.after) / result.before * 100) : 0
    console.log(`Minified ${result.files} resource files: ${result.before} -> ${result.after} bytes (${percentSaved.toFixed(2)}% saved)`)
}
