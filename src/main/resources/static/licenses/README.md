# Bundled UI dependencies

Release files are copied unchanged from their npm archives. No npm installation
or external asset download is needed when building or running VoteEasy.

| Package | Version | Local files |
| --- | --- | --- |
| bootstrap | 5.3.9 | `css/bootstrap.min.css`, `js/bootstrap.bundle.min.js` and source maps |
| jquery | 3.7.1 | `js/jquery.min.js` and source map |
| chart.js | 4.5.1 | `js/chart.umd.min.js` and source map |

Bootstrap's bundle includes Popper 2; do not load a second Popper or Bootstrap
script. Bootstrap uses native JavaScript APIs and `data-bs-*` attributes. jQuery
is retained only for VoteEasy's existing form scripts. Licence files are retained
alongside this document; Bootstrap's bundle also contains Popper's licence notice.

Bootstrap release archive: https://registry.npmjs.org/bootstrap/-/bootstrap-5.3.9.tgz
The CSS/JavaScript distributions and source maps are copied unchanged from
`package/dist`; `package/LICENSE` is retained as `bootstrap-LICENSE`.

## Charts: origin and local replacement

The application previously loaded Google Charts from
`https://www.gstatic.com/charts/loader.js`, selecting the remotely maintained
`current` release and its `corechart` package. Google Charts has **not** been
copied into this repository; it has been replaced with Chart.js.

The local replacement comes from the official `chart.js` npm package, version
4.5.1:

- Project: https://github.com/chartjs/Chart.js
- Documentation: https://www.chartjs.org/docs/4.5.1/
- Release archive: https://registry.npmjs.org/chart.js/-/chart.js-4.5.1.tgz
- `package/dist/chart.umd.min.js` → `static/js/chart.umd.min.js`
- `package/dist/chart.umd.min.js.map` → `static/js/chart.umd.min.js.map`
- `package/LICENSE.md` → `static/licenses/chartjs-LICENSE.md` (MIT)

`static/js/voteeasyCharts.js` is VoteEasy's own integration code, not a Google
Charts or Chart.js distribution file. It renders the table counts on
`templates/admin/cardinality.html` and the voting-option counts on
`templates/votes/show-by-id.html`. Both receive their data from the existing
server-rendered model; no external chart service receives those data.

Pie charts are responsive and two-dimensional rather than Google's former 3D
charts. Labels and values remain in the page's table and chart tooltips.

Font Awesome and flag-icons are documented separately in `css/vendor/README.md`.

To update, obtain the matching npm release archives, replace the distribution
files and source maps together, and retain the upstream attribution and licences.
See https://github.com/voteeasy/webapp/issues/48.
