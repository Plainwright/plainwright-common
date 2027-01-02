# Changelog

Everything added, changed or removed in plainwright-common, newest first.
Versions follow major.minor.patch. 1.0.0 arrives with Plainwright 1.0.

## [0.0.4] - Unreleased

### Changed
- **A new About screen.** Every app shows with its real icon, and the ones on your phone have an Open button. This app's icon, version and
  promises come first, with What's new, Report a problem, Source code and the website under them.

## [0.0.3] - 2026-12-28

### Added
- FocusWright, PhotoWright, LightWright and DesignWright are out: About Plainwright shows a Download button for them.

### Fixed
- Selected chips, sheets, menus, switches and messages are in the app's own colours instead of Material's lilac.

## [0.0.2] - 2026-12-26

### Added
- About Plainwright: a button that opens the app's page on the website to check for a new version, and a Download button next to
  each app that is out. Apps still to come say Planned. Links open in the browser; the apps stay offline.
- `PlainwrightApp.released` and `PlainwrightApp.page`, with tests.

## [0.0.1] - 2026-12-10

### Added
- Android library setup (Kotlin, Jetpack Compose, Android 9 and newer), built from inside each app as a git submodule.
- `PlainwrightTheme`: the family colours in light and dark mode, with each app's own colour as the accent.
- `PLAINWRIGHT_APPS`: the 12 apps with their names, jobs, package IDs, repos, colours and waves.
- About Plainwright screen: app version, the no-ads promise, the licence, links to the source code and website, and the other apps.
- Unit tests for the app list.
