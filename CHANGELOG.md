# Changelog

All notable changes to this project will be documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.0.0/).
Entries are written in British English.

## Unreleased

### Added

- Added `traudel` as a bootstrapped regular user. Her name is her default password. ([Issue #24]).
- Introduced this changelog to document notable changes.
- Added `AGENTS.md` with project guidance, build and test commands, data-safety
  rules and coding conventions for coding agents ([Issue #21]).
- Added a shared IntelliJ IDEA project code style to prevent explicit Java
  imports from being replaced with wildcard imports during optimisation. Only
  the two project code-style files are versioned; personal IDE settings remain
  ignored ([PR #19]).

### Changed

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
[E2E PR #5]: https://github.com/voteeasy/webapp-e2e-tests/pull/5
