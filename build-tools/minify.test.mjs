import { test } from 'node:test'
import assert from 'node:assert/strict'
import { mkdtemp, mkdir, writeFile, readFile, rm } from 'node:fs/promises'
import { tmpdir } from 'node:os'
import { join } from 'node:path'
import vm from 'node:vm'
import { execFileSync } from 'node:child_process'
import { fileURLToPath } from 'node:url'
import { compress, minifyResources } from './minify.mjs'

test('HTML retains Thymeleaf attributes, comments, inline code and significant whitespace', async () => {
    const script = '<script th:inline="javascript">\n/*[# th:each="row : ${rows}"]*/\n[[${row}]],\n/*[/]*/\n</script>'
    const input = `<!doctype html>\n<html xmlns:th="https://www.thymeleaf.org"><body>\n    <!--/* template comment */-->\n    <span th:text="\${name}">Name</span> <span>suffix</span>\n    <pre>  a\n  b </pre><textarea>  x\n y </textarea>\n    ${script}\n</body></html>`
    const result = await compress(input, '.html')
    assert.ok(result.length < input.length)
    assert.ok(result.includes('th:text="${name}"'))
    assert.ok(result.includes('<!--/* template comment */-->'))
    assert.ok(result.includes('</span> <span>'))
    assert.ok(result.includes('<pre>  a\n  b </pre>'))
    assert.ok(result.includes('<textarea>  x\n y </textarea>'))
    assert.ok(result.includes(script))
})

test('JavaScript preserves global functions and CSS keeps relative asset URLs', async () => {
    const script = await compress('/*! licence */\nfunction example(value) {\n  return value + 1;\n}\n', '.js')
    const context = vm.createContext({})
    vm.runInContext(script, context)
    assert.equal(context.example(2), 3)
    assert.ok(script.includes('licence'))
    const css = await compress('/*! licence */\n.example {\n color: red;\n background: url(../img/logo.png);\n}\n', '.css')
    assert.ok(css.includes('../img/logo.png'))
    assert.ok(css.includes('licence'))
    await assert.rejects(() => compress('function {', '.js'))
})

test('CLI prepares resources in a separate directory with spaces before Maven copies them', async () => {
    const directory = await mkdtemp(join(tmpdir(), 'voteeasy clover '))
    try {
        const source = join(directory, 'src/main/resources')
        const output = join(directory, 'target/clover/classes')
        for (const root of [source, output]) await mkdir(join(root, 'static/css'), { recursive: true })
        const input = '.example {\n    color: red;\n}\n'
        await writeFile(join(source, 'static/css/signin.css'), input)
        const result = execFileSync(process.execPath,
            [fileURLToPath(new URL('./minify.mjs', import.meta.url)), source, output], { encoding: 'utf8' })
        assert.match(result, /Minified 1 resource files/)
        assert.equal(await readFile(join(output, 'static/css/signin.css'), 'utf8'), '.example{color:red}')
        assert.equal(await readFile(join(source, 'static/css/signin.css'), 'utf8'), input)
        const pom = await readFile(new URL('../pom.xml', import.meta.url), 'utf8')
        assert.ok(pom.includes('<VOTEEASY_RESOURCE_OUTPUT>${project.build.directory}/minified-resources</VOTEEASY_RESOURCE_OUTPUT>'))
        assert.ok(pom.includes('<directory>${project.build.directory}/minified-resources</directory>'))
        const envOutput = join(directory, 'Maven staged resources')
        execFileSync(process.execPath, [fileURLToPath(new URL('./minify.mjs', import.meta.url))], {
            env: { ...process.env, VOTEEASY_RESOURCE_SOURCE: source, VOTEEASY_RESOURCE_OUTPUT: envOutput },
        })
        assert.equal(await readFile(join(envOutput, 'static/css/signin.css'), 'utf8'), '.example{color:red}')
    } finally {
        await rm(directory, { recursive: true, force: true })
    }
})

test('packaging is repeatable and leaves sources and third-party minified files unchanged', async () => {
    const directory = await mkdtemp(join(tmpdir(), 'voteeasy-minify-'))
    try {
        const source = join(directory, 'source')
        const output = join(directory, 'output')
        for (const root of [source, output]) {
            await mkdir(join(root, 'static'), { recursive: true })
        }
        const original = 'function example() {\n    return 42;\n}\n'
        await writeFile(join(source, 'static/example.js'), original)
        await writeFile(join(source, 'static/library.min.js'), 'upstream source')
        await writeFile(join(output, 'static/library.min.js'), 'unchanged upstream output')
        const first = await minifyResources(source, output)
        const content = await readFile(join(output, 'static/example.js'), 'utf8')
        const second = await minifyResources(source, output)
        assert.deepEqual(first, second)
        assert.ok(first.after < first.before)
        assert.equal(await readFile(join(output, 'static/example.js'), 'utf8'), content)
        assert.equal(await readFile(join(source, 'static/example.js'), 'utf8'), original)
        assert.equal(await readFile(join(output, 'static/library.min.js'), 'utf8'), 'upstream source')
        await assert.rejects(() => minifyResources(source, source))
    } finally {
        await rm(directory, { recursive: true, force: true })
    }
})
