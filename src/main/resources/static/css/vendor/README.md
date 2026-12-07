# Bundled icon libraries

| Library | Version | Upstream package |
| --- | --- | --- |
| Font Awesome Free | 7.3.1 | https://www.npmjs.com/package/@fortawesome/fontawesome-free |
| flag-icons | 7.6.0 | https://www.npmjs.com/package/flag-icons |

Files are copied unchanged from the corresponding npm release archives. Font
Awesome includes `css/all.min.css`, all webfonts and `LICENSE.txt`. flag-icons
includes `css/flag-icons.min.css`, all flag SVGs and `LICENSE`.

Keep the CSS and its relative webfont/SVG directory structure together when
updating. Preserve upstream licence files and CSS attribution headers. No npm
installation or CDN access is required to build or serve these assets.

Font Awesome retains the existing `fa`/`fas`/`far` classes and legacy icon-name
aliases. flag-icons uses `fi fi-de` or `fi fi-gb`, with `fis` for square flags.
