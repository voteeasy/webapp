# Changelog

All notable changes to this project will be documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.0.0/).
Entries are written in British English.

## Unreleased

### Added

- Included Actuator in all Maven profiles, with minimal anonymous liveness and
  database-aware readiness probes for monitoring and E2E startup checks ([Issue #46]).
- Extended deletion integration coverage to populated and deactivated
  organisations, multiple meetings, redeemed and unused invitations, settings,
  option links and preservation of foreign data. Database failure injection
  verifies rollback after partial deletion. Direct option-deletion regressions
  verify that removing an unused option preserves its proposal and sibling
  options, including when other options have received votes ([Issue #37]).
- Added PostgreSQL-backed HTTP integration regressions for voting before the
  start, voting from an existing session after organisation deactivation, and
  cross-organisation proposal disclosure, deletion and state changes. Separate
  checks confirm that the voting link is only rendered while voting is open and
  that authorised participants and administrators retain access ([Issue #37]).
- Added `traudel` as a bootstrapped regular user. Her name is her default password. ([Issue #24]).
- Introduced this changelog to document notable changes.
- Added `AGENTS.md` with project guidance, build and test commands, data-safety
  rules and coding conventions for coding agents ([Issue #21]).
- Added a shared IntelliJ IDEA project code style to prevent explicit Java
  imports from being replaced with wildcard imports during optimisation. Only
  the two project code-style files are versioned; personal IDE settings remain
  ignored ([PR #19]).

### Changed

- Migrated all templates to Bootstrap 5.3.9, served locally with Popper 2.
  Updated form/spacing utilities, dark navigation, modal and alert controls, and
  native tooltip APIs. Retained jQuery for existing application form scripts.
  E2E tests cover menus, role colours, mobile navigation, dialogs and clipboard
  feedback; proposal IDs now use a CSS-independent test selector ([Issue #48]).
- Minify application CSS, JavaScript and Thymeleaf HTML in packaged JARs before
  packaging, replacing the timestamp-skipping YUI step. Readable sources,
  pre-minified vendor assets and executable Thymeleaf template syntax are preserved
  ([Issue #48]).
- Updated Bootstrap CSS and JavaScript to 4.6.2 and jQuery to 3.7.1, served locally
  with Popper included in the Bootstrap bundle. Replaced remote Google Charts
  with local Chart.js pie charts (2D), keeping the data tables unchanged. UI assets
  no longer require external downloads ([Issue #48]).
- Standardised Docker Compose and integration tests on PostgreSQL 19, using
  the versioned Docker data-directory layout and SCRAM authentication in Compose.
  Existing older clusters require migration or an explicit disposable-data
  reset ([Issue #46]).
- Updated Font Awesome Free to 7.3.1 and flag-icons to 7.6.0. Icon stylesheets,
  webfonts and flag SVGs are served locally instead of from CDNs ([Issue #47]).
- Migrated to Spring Boot 4.2.0, including modular MVC, Liquibase and test
  starters, relocated test imports and JSpecify nullability annotations.
  Three-part login, session persistence and logout remain covered by
  PostgreSQL-backed integration tests ([Issue #32]).
- Clarified the empty voting-results overview: no results
  are currently available, and cast votes only appear in this overview once
  voting on the respective proposal has ended. This avoids suggesting that no
  votes have been cast while a vote is still open. Individual vote-view permissions
  remain unchanged.
- Centralised the example organisation, account and role definitions in
  `SeedTenant`, `SeedUser` and `SeedRole` enums. Profile and user bootstrap share
  the role definitions, and account creation uses a single loop, preserving
  existing password hashes, role combinations, disabled organisations and the
  rule that existing example accounts are not reseeded ([Issue #24]).
- Updated Apache Commons Lang from 3.20.0 to 3.22.0 ([PR #19]).
- Replaced wildcard imports throughout the Java sources and tests with explicit
  imports, and migrated the remaining JUnit assertions to AssertJ ([PR #19]).
- Restricted `NUMERIC` settings to whole numbers within the Java `int` range
  (-2,147,483,648 to 2,147,483,647), matching the values read by
  `ReadSettingService`. Validation now uses a regular expression for the format
  and `Integer.parseInt()` for the range, rather than `NumberUtils.isParsable()`.
  Optional `+` or `-` signs and leading zeroes are accepted; decimal numbers,
  exponential notation, `NaN`, infinity, whitespace and out-of-range values are
  rejected. `ALPHANUMERIC` and `UUID` validation remain unchanged ([PR #19]).

### Fixed

- Restored the login stylesheet and centred the login and self-service forms
  with vertical padding while retaining wide input fields. Enlarged the three
  self-service selection icons and their click targets ([Issue #48]).
- Added landscape print layouts for the meeting overview, meeting agenda,
  proposal list, individual proposal results, participation history and
  invitation list ([Issue #48]).
- Show a distinct off-switch icon for disabled invitation tokens and
  organisations, so the state is distinguishable by shape as well as colour
  ([Issue #48]).
- Displayed self-service credentials in responsive cards with larger QR codes.
  Print styles place the cards side by side and keep the QR codes intact
  ([Issue #48]).
- Prevented the navigation bar from covering page headings when menu labels wrap
  at intermediate screen widths. Restored the visual highlight for the active
  navigation section and corrected the highlight for pages linked from the
  administration menu ([Issue #48]).
- Restored three separate grey sections on the welcome page and added spacing
  between headings, icons and descriptions after the Bootstrap 5 migration
  ([Issue #48]).
- Restored the version information table without row dividers and renamed
  its second column to ‘Value’ (‘Wert’ in German) ([Issue #48]).
- Fixed the display of the anonymity and administrator voting checkboxes on the
  new proposal form and verified that clicking their labels toggles them
  ([Issue #48]).
- Use Maven's actual resource output directory for minification, including
  `target/clover/classes` in instrumented CI builds ([Issue #48]).
- Display the actual build start time in the version information instead of
  Maven's fixed reproducible-build timestamp from 1980. Build and last-commit
  times are displayed as `yyyy-MM-dd HH:mm:ss (UTC)` ([Issue #46]).
- Fixed role display in the footer and change-name/password forms: only
  `ROLE_USER`, `ROLE_ADMIN` and `ROLE_TENANT_ADMIN` are shown, excluding technical
  authentication authorities ([Issue #47]).
- Separated navigation icons, labels and dropdown arrows to prevent overlap
  after the icon-library update. The complete admin-menu toggle remains orange
  for organisation administrators and red for superadmins ([Issue #47]).
- Restored Remember-me login for regular users and administrators. Signed cookies
  retain the organisation, restore the correct roles after the browser session
  ends, and are cleared on logout. Invalid cookies and deactivated organisations
  cannot restore access ([Issue #44]).
- Fixed invitation-page rendering with populated tokens: clipboard buttons now
  read escaped token data from an HTML attribute instead of embedding it in
  an executable event-handler expression ([Issue #32]).

### Security

- Mask rejected invitation tokens in registration logs as three leading
  characters, `...` and three trailing characters (for example `ABC...345`).
  Tokens shorter than nine characters are fully masked as `...`, and control
  characters in the visible fragments are replaced to prevent forged log lines.
  Token lookup and redemption behaviour remain unchanged ([Issue #37]).
- Reject votes before voting on a proposal has started or after it has closed,
  and reject votes from existing sessions when their organisation has been
  deactivated. The same state checks also prevent unavailable voting forms from
  being served through direct URLs ([Issue #37]).
- Enforce organisation ownership when looking up proposals, preventing foreign
  administrators from viewing voting details, deleting proposals or changing
  their voting state ([Issue #37]).

### Fixed

- Removed the deletion cascade from an option to its parent proposal. Deleting
  an unused option no longer deletes the entire proposal or fails because
  another option has received votes. Options referenced by existing votes remain
  protected by their foreign key; deleting a whole proposal still removes its
  votes, option links and options. No database migration or reset is required.
  See [deletion behaviour](docs/deletion-behaviour.md) ([Issue #37]).
- Restored deletion of organisations containing votes after the proposal ownership
  checks were tightened. Privileged organisation cleanup now removes votes and
  their option links before deleting proposals, while ordinary organisation
  administrators remain restricted to their own data. Regression tests exercise
  committed HTTP transactions with multiple votes ([Issue #37]).
- Corrected ten entity relationships from one-to-one to many-to-one so an
  organisation can have multiple users, meetings, invitations and settings;
  users can create multiple meetings and settings, participate repeatedly and
  vote on multiple proposals; meetings and proposals can have multiple
  participants and votes. Each user still belongs to exactly one organisation,
  and usernames remain unique within that organisation. The mappings now agree
  with the existing Liquibase schema; no database migration is required
  ([Issue #37]).
- Preserved commas in voting option names instead of silently removing them, and
  prevented comma-containing selections from being split into separate options
  during form submission. Regression tests cover commas, slashes, backslashes
  and HTML-sensitive characters in agenda items and options ([Issue #30]).
- Fixed login failures when usernames or organisation names contain `13`.
  Internal login encoding now uses a shared Unicode line separator rather than
  the decimal value of a Unicode character category; inputs containing the
  reserved separator and malformed encoded identities are rejected ([Issue #28]).
- Prevented disabled or already redeemed invitation tokens from creating user
  accounts, including direct calls to the user registration service. Reactivated,
  unused tokens remain redeemable once ([Issue #26]).
- Corrected the invitation overview's usable-token count to exclude disabled and
  redeemed tokens while preserving the general administrative open-token count
  ([Issue #26]).
- Fixed missing self-service login QR codes when generated passwords contain
  slashes or other reserved characters. QR image links now use encoded query
  parameters, and the login links inside QR codes encode each credential value.
  Existing path-based QR links remain available for backwards compatibility
  ([E2E PR #5]).
- Prevented the Commons Lang update from changing numeric setting validation
  behaviour and allowing values that cannot be read as integers ([PR #19]).

[PR #19]: https://github.com/voteeasy/webapp/pull/19
[Issue #21]: https://github.com/voteeasy/webapp/issues/21
[Issue #24]: https://github.com/voteeasy/webapp/issues/24
[Issue #26]: https://github.com/voteeasy/webapp/issues/26
[Issue #28]: https://github.com/voteeasy/webapp/issues/28
[Issue #30]: https://github.com/voteeasy/webapp/issues/30
[Issue #32]: https://github.com/voteeasy/webapp/issues/32
[Issue #37]: https://github.com/voteeasy/webapp/issues/37
[Issue #44]: https://github.com/voteeasy/webapp/issues/44
[Issue #46]: https://github.com/voteeasy/webapp/issues/46
[Issue #47]: https://github.com/voteeasy/webapp/issues/47
[Issue #48]: https://github.com/voteeasy/webapp/issues/48
[E2E PR #5]: https://github.com/voteeasy/webapp-e2e-tests/pull/5
