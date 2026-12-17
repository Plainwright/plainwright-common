# plainwright-common

Shared code for the [Plainwright](https://plainwright.app) Android apps: the parts every app uses, so they look and work the same.

> **Status: in development, version 0.0.1.** Used by ScanWright, PageWright, NoteWright and TaskWright; not stable yet.

## Planned contents

- Backup and restore (export to one file, import on a new phone)
- Trash that keeps deleted items for 30 days
- The About Plainwright screen, linking to the other apps
- The shared theme: colours, type, light and dark mode
- Accessibility helpers for TalkBack and large text

## How an app uses it

Every Plainwright app includes this repo as a git submodule in its `common/` folder and builds it from source,
so F-Droid can build each app without any downloaded binaries:

```
git submodule add https://github.com/Plainwright/plainwright-common.git common
```

In the app's `settings.gradle.kts`, add `include(":common")`, then `implementation(project(":common"))` in
`app/build.gradle.kts`. The library uses the app's version catalog, so the app's `gradle/libs.versions.toml` needs
the `android-library` and `compose-compiler` plugins and the Compose libraries.

To move an app to a newer version of the shared code, update the submodule from inside the app repo:

```
git -C common pull origin main
git add common
git commit -m "chore: update plainwright-common"
```

Version 0.0.1 contains the shared theme, the list of the 12 apps, and the About Plainwright screen.
See [CHANGELOG.md](CHANGELOG.md) for what changes in each version.

Every push and pull request is built, tested and linted on GitHub Actions inside each app that uses it, so a change
that would break one of them shows up before it reaches `main`.

## Licence

GNU General Public License v3.0. See [LICENSE](LICENSE).
