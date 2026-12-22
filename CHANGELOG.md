## v4.9.3 - 2026-12-23

### Features
- Added 200 new commands, including more apt, Flatpak, UFW, Terraform and bcftools subcommands, xorriso, lxd, tfenv and lua-language-server

### Fixes
- Fixed the Linux desktop app crashing on launch for some users
- Fixed formatting on new command pages and the clock-rs config example

### Improvements
- Improved and expanded many existing command pages
- Native Qt Linux app no longer needs libxcrypt-compat
- Upgraded dependencies (Compose Multiplatform 1.13.0, Android Gradle Plugin 9.5.3)

## v4.9.2 - 2026-11-09

### Features
- Added 151 new commands, including Flux extras, terraform-workspace, ufw-app, mkarchiso, mirrorselect, grdctl, fuseiso and sesh
- Added Nix, checkupdates and git-crypt basics

### Fixes
- Fixed a crash when selecting text in long lists
- Stopped the Commands tab from opening the first command on wide layouts
- Fixed formatting on many command pages and corrected octal permission wording

### Improvements
- Upgraded dependencies (Kotlin 2.4.21, Compose Multiplatform 1.12.2, Gradle 9.9.0)

## v4.9.1 - 2026-10-15

### Features
- Added 120 new commands, including Terraform subcommands (graph, import, query), Stripe CLI tools, llm subcommands, Flux extras, jenkins-cli, far2l, ppa-purge, pyxel and the DEDA printer-dot toolkit

### Fixes
- Fixed a crash when opening a link with no app installed to handle it
- Corrected the ifreload flags

### Improvements
- Upgraded dependencies (Compose Material3 Adaptive 1.3.0, Gradle 9.8.1)

## v4.9.0 - 2026-09-26

### Features
- Added 115 new commands, including a large set of jj (Jujutsu) subcommands, Wine tools (winedbg, winemaker, wineserver and more), doctl extras, podman-commit, gopls, mold and xfreerdp3

### Improvements
- Upgraded dependencies (Kotlin 2.4.20, Compose Multiplatform 1.12.1, Android Gradle Plugin 9.4.1, Compose BOM 2026.09.00, SKIE 0.10.15)

## v4.8.0 — 2026-09-07

### Features
- Added 30 new commands, including docker-buildx helpers, jj-file, UFW extras, kcc-c2e/kcc-c2p, woodpecker-cli and meclaw
- Linux Qt GUI (x86_64 and aarch64) now ships with the full multi-platform release, including AUR `lcl-gui-bin` on Arch ARM

### Fixes
- Built the x86_64 Linux app against Arch's Qt so it starts on Arch Linux

### Improvements
- Upgraded dependencies (Android Gradle Plugin 9.4.0, Mordant 3.1.0, Spotless 8.10.2)

## v4.7.1 - 2026-09-05

### Features
- Replaced the Compose desktop app on Linux with a native Qt 6 / QML application, sharing the same Kotlin data and parsing layer as the Android and iOS apps
- The Linux app follows the active Omarchy theme: colours from the theme's `colors.toml`, type scale and spacing from its `shell.toml`, and it repaints live when the theme changes
- Added a user config file at `~/.config/lcl/config.toml` for font family and scale, the layout breakpoint, the section shown at startup, and optional colour overrides
- Added an aarch64 build, so the Linux app runs on ARM devices such as the PinePhone

### Notes
- Linux-only release; the Android, iOS, Windows and macOS apps are unchanged from v4.7.0

## v4.7.0 - 2026-08-30

### Features
- Added an open source licenses screen
- Added 26 new commands

### Improvements
- Rewrote TLDR examples for over 120 commands
- Improved accessibility on Android and iOS: screen reader labels, large text sizes, and tables that reflow instead of squeezing into unreadable columns
- Overhauled the icon set: redrew off-style icons, gave every basics group a fitting one, and removed unused art
- Removed the affiliate banners from the info dialog
- Upgraded dependencies

## v4.6.0 - 2026-08-26

### Features
- Added 80 new commands, including Hyprland tools (hyprlock, hypridle, hyprcursor-util), libvirt snapshot helpers, AI/MCP CLIs, and the ksh/zsh `whence` builtin

### Fixes
- Fixed iOS archive build failing due to matchScrollTarget access

### Improvements
- Sped up search and markdown parsing
- Embedded AppImage update metadata and zsync for delta updates
- Upgraded dependencies (Compose Multiplatform 1.12.0, AGP 9.3.2, Compose BOM 2026.08.00, Gradle 9.7.1)

## v4.5.0 - 2026-08-02

### Features
- Added package install sections on command detail pages (Android and iOS)
- Added 71 new commands, including AI/agent tools (mere.run, claude helpers, agentnest), Proxmox and UFW helpers, disk utilities (nwipe, scrub), and other CLIs from tldr and Hacker News

### Fixes
- Fixed man page search UI jiggle on Android and iOS

### Improvements
- Improved documentation for existing commands
- Upgraded dependencies (Kotlin 2.4.10, AGP 9.3.1, and related tooling)

## v4.4.0 - 2026-07-19

### Features
- Added in-page man page search with match highlighting (Android and iOS)
- Added 139 new commands, including cloud/CLI tools (awsless, kafkactl, terraformer), MQTT clients, Kubernetes helpers (arkade, kapp, ytt), and utilities (pdfcpu, fzy, tinygo)
- Linked recent AI and disk tools into AI tools and Files & Folders basics

### Improvements
- Improved documentation for 426 existing commands

## v4.3.0 - 2026-07-14

### Features
- Added 68 new commands, including Docker and Proxmox container tools, Flux CD, Terraform state commands, and tidy-viewer

### Fixes
- Fixed broken resource links in new command pages

### Improvements
- Improved documentation for 197 existing commands
- Removed deprecated Accompanist libraries
- Upgraded dependencies, including Android Gradle Plugin 9.3.0
- Cleaned up Gradle build scripts

## v4.2.2 — 2026-06-28

### Features
- Added many new Linux commands, including zerofree and Wine registry tools
- Made the CLI TUI more interactive

### Improvements
- Improved command documentation, including Vim clipboard shortcuts and find -printf
- Upgraded dependencies

## v4.2.1 — 2026-06-19

### Features
- Added new Linux commands across multiple batches

### Improvements
- Improved command documentation across many entries
- Upgraded Gradle wrapper to 9.6.0

## v4.2.0 — 2026-06-13

### Features
- Link out to documentation, source code, and homepage of commands
- Show rich content in basics sections

### Fixes
- Fixed missing "see also" references across all command pages

### Improvements
- Added many new commands and improved existing documentation
- New icon mappings, including Backup & Imaging and System Recovery web icons
- Upgraded dependencies

## v4.1.0 — 2026-06-07

### Features
- Added system recovery and backup imaging content
- Added new Linux commands across multiple batches

### Improvements
- Refined command documentation across many entries
- Upgraded dependencies

## v4.0.6 — 2026-05-26

### Features
- Added new Linux commands across multiple batches

### Improvements
- Upgraded dependencies and SDKs

## v4.0.5 — 2026-05-19

### Features
- Added new Linux commands across multiple batches

### Improvements
- Refined command documentation across many entries
- Improved app performance
- Cleaned up Gradle build configuration

## v4.0.4 — 2026-05-16

### Features
- Added new Linux commands across multiple batches
- Expanded the AI tools basics category

### Improvements
- Refined command documentation across many entries
- Upgraded dependencies

## v4.0.3 — 2026-05-12

### Features
- Added new Linux commands across multiple batches

### Improvements
- Snappier navigation in the basics section
- Refined command documentation across many entries
- Upgraded SDKs and dependencies

## v4.0.2 — 2026-05-01

### Features
- Added new Linux commands across multiple batches (AI agents, dev tools, infra utilities)
- Added 10 commands to the AI tools basics category (dirac, vtcode, wuphf, auto-round, cuabot, kanwas, yourmemory, llmcat, memweave, agentbox)

### Improvements
- Tablet and desktop two-pane layouts now auto-select the first item so the detail pane shows real content instead of an empty placeholder
- Unified styling between basic categories and groups (consistent row layout, matching icon tint, neutral chevron color)
- Refined command documentation across many entries

## v4.0.1 — 2026-04-29

### Features
- Added new Linux commands

### Fixes
- Fix macOS status bar appearance
- Fix content alignment in command details
- Fix horizontal layout spacing

### Improvements
- Refined command detail UI
- Hide Android keyboard when tapping a search result
- Removed unnecessary animations

## v4.0.0 — 2026-04-29

### Features
- Native SwiftUI iOS app — full migration from the Compose-based iOS shell
- New Linux commands added
- Additional Ctrl+b prefix group keys, separated by command type
- Bookmark data migrations

### Improvements
- Modernized Material 3 layouts for phone and large screens
- Improved overall UI/UX and mobile navigation
- Faster search performance
- Better icon sharing logic
- Simplified actual/expect navigation implementations
- Upgraded Gradle and fixed warnings

## v3.7.10 — 2026-04-24

### Features
- Added new Linux commands

### Improvements
- Updated oneliners
- Upgraded dependencies

## v3.7.9 — 2026-04-21

### Features
- Added new Linux commands

### Improvements
- Improved existing command documentation
- Upgraded Android Gradle Plugin and removed versions plugin

## v3.7.8 — 2026-04-20

### Features
- Added new Linux commands

### Improvements
- Faster UI rendering on the command detail screen
- Improved existing command documentation

## v3.7.7 — 2026-04-15

### Features
- Add new Linux commands
- Add new commands to AI tools section

### Improvements
- Add LRU cache for content for faster lookups
- Upgrade Android Gradle Plugin and SDKs

## v3.7.6 — 2026-04-09

### Improvements
- Add new commands
- Improve command quality
- Massive desktop release build size and performance improvements

## v3.7.5 — 2026-04-05

### Features
- Add scrollbars to desktop build

### Fixes
- Fix asset index generation to exclude non-command files

### Improvements
- Add new Linux commands
- Prepare build for AGP 10
- Clean up code

## v3.7.4 — 2026-03-31

### Features
- Make content selectable
- Add new commands

### Fixes
- Fix race condition

### Improvements
- Improve Compose performance
- Improve command quality

## v3.7.3 — 2026-03-28

### Features
- Add new commands
- Add JavaScript Alpine Linux terminal to website

### Improvements
- Improve command quality
- Migrate to Compose catalog definitions
- Simplify terminal boot sequence
- Upgrade SDKs
- Improve website sorting

## v3.7.2 — 2026-03-23

### Features
- Add terminal games and ASCII previews
- Add missing command references from basics

### Fixes
- Fix website code preview CSS

### Improvements
- Improve UI performance by marking composables stable
- Move screen contents into separate content composable
- Remove unused code and duplicates
- Improve command quality

## v3.7.1 — 2026-03-21

### Features
- Add new commands
- Add emerge to package manager basics
- Add "ip a" to network interfaces

### Fixes
- Force LTR direction for code/commands
- Fix accessibility issues and improve website UI

### Improvements
- Upgrade Compose Multiplatform and Gradle
- Improve command quality
- Replace ads with GitHub Sponsors on website

## v3.7.0 — 2026-03-17

### Features
- Replace share with copy on desktop
- Add new commands

### Fixes
- Fix details UI for Shell scripting, tmux, and regular expressions
- Fix double navigation on rapid taps
- Fix iOS safe area spacing and theme colors
- Fix web search icon position

### Improvements
- Upgrade Koin and Kotlin 2.3.20
- Improve command detail and content quality
- Faster back navigation
- Improve compose navigation logic
- Code quality improvements

## v3.6.2 — 2026-03-15

### Features
- Add fast scroll to command lists
- Add new commands

### Improvements
- Migrate to Material 3
- Improve info dialog UI

## v3.6.1 — 2026-03-14

### Improvements
- Improve command detail quality
- Upgrade AGP and Gradle

## v3.6.0 — 2026-03-12

### Features
- Add dynamic color/theme support for Android
- Add new commands
- Add "Build Debian Linux on Android 15+" section to tips

### Improvements
- Upgrade SDKs and dependencies
- Add Play Store build automatization

## v3.5.17 — 2026-03-09

### Improvements
- Add new commands

## v3.5.16 — 2026-03-07

### Improvements
- Add new commands
- Upgrade SDKs and dependencies

## v3.5.15 — 2026-03-05

### Features
- Update web TLDR UI

### Improvements
- Add new commands

## v3.5.14 — 2026-03-04

### Improvements
- Add more basics content
- Add new commands

## v3.5.13 — 2026-03-01

### Improvements
- Improve text editor data
- Add new commands

## v3.5.12 — 2026-02-25

### Improvements
- Add new commands
- Improve content quality

## v3.5.11 — 2026-02-14

### Improvements
- Add new commands
- Upgrade SDKs and dependencies
- Add Homebrew installation info

## v3.5.10 — 2026-02-11

### Features
- Add vim-style 'h'/'l' key navigation for CLI

### Fixes
- Fix slow AndroidAssetReader.listFiles()

### Improvements
- Improve command descriptions and taglines
- Expand tips content
- Upgrade SDKs and dependencies
- Remove unavailable ProGuard rules

## v3.5.9 — 2026-02-06

### Features
- Add AI tools content
- Add background color for each screen separately

### Improvements
- Improve basics content and add tips
- Performance improvements and preload commands

## v3.5.8 — 2026-02-05

### Features
- Migrate from AndroidX navigation to JetBrains navigation with back swipe support

### Fixes
- Fix deeplink tests

### Improvements
- Simplify base app layout composables
- Add new commands

## v3.5.7 — 2026-02-04

### Improvements
- Add new commands

## v3.5.6 — 2026-02-02

### Features
- Add native CLI
- Add App Store badge

### Fixes
- Fix duplicate id issue

## v3.5.5 — 2026-02-01

### Improvements
- Add new commands
- Update fastlane screenshots

## v3.5.4 — 2026-01-29

### Features
- Migrate to Compose Multiplatform
- Add AppImage support

### Fixes
- Fix user group commands
- Fix Xcode project setup

### Improvements
- Add missing icons

## v3.5.3 — 2026-01-27

### Improvements
- Add new commands

## v3.5.2 — 2026-01-25

### Improvements
- Add new commands

## v3.5.1 — 2026-01-24

### Improvements
- Add new commands

## v3.5.0 — 2026-01-22

### Features
- Migrate from database to markdown-based content

### Fixes
- Fix '#' inside code parsing

### Improvements
- Add new one-liners

## v3.4.13 — 2026-01-15

### Features
- Search any content with full-text search

### Fixes
- Fix input text cleared after rotation

### Improvements
- Improve performance
- Upgrade to Kotlin 2.3.0

## v3.4.12 — 2025-12-13

### Improvements
- Add new commands
- Upgrade SDKs and dependencies

## v3.4.11 — 2025-11-23

### Improvements
- Add new commands

## v3.4.10 — 2025-11-15

### Improvements
- Add new commands

## v3.4.9 — 2025-11-09

### Improvements
- Add new commands

## v3.4.8 — 2025-10-26

### Improvements
- Add new commands

## v3.4.7 — 2025-10-18

### Improvements
- Add new commands
- Upgrade SDKs and dependencies

## v3.4.6 — 2025-09-21

### Fixes
- Fix search bar accessibility issue

### Improvements
- Add new commands
- Upgrade SDKs and dependencies

## v3.4.5 — 2025-09-13

### Improvements
- Add new commands
- Upgrade SDKs and dependencies

## v3.4.4 — 2025-08-24

### Improvements
- Add new commands
- Upgrade SDKs and dependencies

## v3.4.3 — 2025-08-09

### Improvements
- Add new commands

## v3.4.2 — 2025-08-03

### Improvements
- Add new commands
- Upgrade SDKs and dependencies

## v3.4.1 — 2025-07-13

### Improvements
- Add new commands
- Upgrade SDKs and dependencies

## v3.4.0 — 2025-06-28

### Improvements
- Add new commands
- Upgrade SDKs and dependencies

## v3.3.14 — 2025-06-14

### Fixes
- Fix HighlightedText crash (IndexOutOfBoundsException workaround)
- Fix text highlight rendering

### Improvements
- Simplify HighlightedText composable
- Add new commands
- Upgrade SDKs and dependencies

## v3.3.13 — 2025-06-01

### Improvements
- Refactor composables with Jetpack Compose best practices
- Modernize Gradle setup for KMP and Compose
- Add new commands

## v3.3.12 — 2025-05-29

### Fixes
- Fix web badge asset

### Improvements
- Add new commands
- Upgrade SDKs and dependencies

## v3.3.11 — 2025-05-25

### Fixes
- Fix edge-to-edge implementation for Play Store
- Fix max lines issue

### Improvements
- Add new commands
- Upgrade SDKs and dependencies

## v3.3.10 — 2025-05-18

### Fixes
- Fix CLI version task

### Improvements
- Refactor app version storing
- Add new commands
- Upgrade SDKs and dependencies

## v3.3.9 — 2025-05-11

### Improvements
- Add new commands
- Upgrade SDKs and dependencies

## v3.3.8 — 2025-05-04

### Improvements
- Add new commands

## v3.3.7 — 2025-04-27

### Features
- Add persistent expand/collapse sections toggle

### Improvements
- Add new commands

## v3.3.6 — 2025-04-26

### Improvements
- Add new commands

## v3.3.5 — 2025-04-18

### Improvements
- Add new commands
- Upgrade SDKs and dependencies

## v3.3.4 — 2025-04-06

### Fixes
- Fix crash and migrate deprecated APIs

### Improvements
- Upgrade Koin

## v3.3.3 — 2025-03-31

### Fixes
- Fix console search

### Improvements
- Add "see also" chips

## v3.3.2 — 2025-03-30

### Features
- Add "see also" chips
- Use Compose native HTML parsing

## v3.3.1 — 2025-03-29

### Improvements
- Maintenance release

## v3.3.0 — 2025-03-24

### Features
- Add JS/CSS minifier for web

### Improvements
- Improve web UI
- Upgrade SDKs and dependencies

## v3.2.7 — 2024-12-30

### Improvements
- Upgrade SDKs and dependencies

## v3.2.6 — 2024-09-01

### Improvements
- Migrate to Android 35
- Add new commands

## v3.2.5 — 2024-09-01

### Fixes
- Fix GitHub issues

### Improvements
- Add Spotless code formatter
- Migrate to Gradle version catalogs
- Upgrade SDKs and dependencies

## v3.2.4 — 2023-12-09

### Fixes
- Fix multiplatform Gradle setup

### Improvements
- Add new commands
- Upgrade SDKs and dependencies

## v3.2.2 — 2023-10-07

### Improvements
- Add new commands
- Upgrade SDKs and dependencies

## v3.2.1 — 2023-09-11

### Improvements
- Upgrade SDKs and dependencies

## v3.2.0 — 2023-07-02

### Fixes
- Fix case-sensitive search (#32)

### Improvements
- Clarify ln command documentation
- Upgrade SDKs and dependencies

## v3.1.2 — 2023-05-18

### Features
- Add monochrome icon support (#28)

### Improvements
- Add ViewModels and refactor code
- Replace StaggeredGrid with native Compose implementation

## v3.1.0 — 2023-05-14

### Fixes
- Fix bottom bar state reset on rotation using rememberSaveable
- Fix issue #23

### Improvements
- Remove references to Bitwarden
- Add new commands
- Upgrade SDKs and dependencies

## v3.0.8 — 2023-01-07

### Improvements
- Add Micro text editor entry (#15)
- Add new commands and update metadata
- Upgrade SDKs and dependencies

## v3.0.7 — 2022-11-26

### Features
- Add bookmark feedback dialog

### Improvements
- Adjust layouts and add more padding
- Add new commands
- Upgrade SDKs and dependencies

## v3.0.6 — 2022-10-29

### Features
- Add Gradle command info

### Improvements
- Change basics/tips listing layout
- Move composables and add previews
- Upgrade SDKs and dependencies

## v3.0.5 — 2022-10-09

### Features
- Add sitemap.xml builder

### Fixes
- Fix soft 404 "see also" links

### Improvements
- Add new commands
- Upgrade SDKs and dependencies
- Update website style

## v3.0.4 — 2022-08-15

### Features
- Add store/readme screenshot automation

### Improvements
- Use lighter black for dark mode background
- Keep root navbar items highlighted when navigating to children
- Replace command ListItem with custom Row
- Upgrade Compose compiler to 1.3.0 and other SDKs

## v3.0.3 — 2022-08-01

### Features
- Add desktop CLI
- Add search priority sorting
- Add Android database version updater

### Improvements
- Upgrade to Compose 1.2.0 and Kotlin 1.7.10
- Move CLI app to its own module
- Add new commands

## v3.0.2 — 2022-07-11

### Features
- Add Jetpack Compose tests
- Reuse navigation for deeplinks with optional parameters

### Fixes
- Fix card width for cursor navigation tip

### Improvements
- Prepare tip sections in ViewModel
- Replace deprecated jcenter with mavenCentral

## v3.0.1 — 2022-07-07

### Features
- Add search for command descriptions
- Add common tests

### Improvements
- Add ProGuard rules
- Add TLDR info
- Replace deprecated fromHtml with AndroidX HtmlCompat
- Rearrange code and add shared code documentation

## v3.0.0 — 2022-07-06

### Features
- Migrate to Jetpack Compose
- Add ViewModels
- Add screen with progress bar for database initialization
- Add static website builder
- Add MarkdownBuilder for auto markdown generation
- Add signed APK build via GitHub Actions

### Improvements
- Migrate to AndroidX preferences
- Upgrade Compose SDKs and Android SDK to 33
- Add fastlane structure and F-Droid store info builder
- Add license info

## v2.2.0 — 2019-11-17

### Features
- Add file permission and printing basics
- Add permission basics and tips
- Add AndroidX preferences

### Improvements
- Add image content descriptions
- Add missing ripple effects
- Upgrade Kotlin to 1.3.60, Gradle, and Realm

## v2.1.0 — 2019-10-22

### Features
- Kotlin Multiplatform project conversion

### Improvements
- Migrate to AndroidX
- Migrate to new Realm model schema
- Remove Firebase Analytics
- Convert to gradle.kts
- Update database with better text formatting
- Increase target/compile SDK to 29
- Upgrade Gradle, Kotlin, and Realm

## v2.0.2 — 2018-12-29

### Fixes
- Fix crash when disabling text selection

### Improvements
- Target SDK 28
- Upgrade Kotlin, Realm, Firebase, support libs, and Gradle build tools

## v2.0.0 — 2018-07-08

### Features
- 100% Kotlin conversion
- Add adaptive app icon
- Add fast scroller
- Add deeplinks for tips
- Add link sharing for man pages
- Replace custom font with downloadable font

### Improvements
- Replace all AsyncTasks with coroutines
- Replace all RelativeLayouts with ConstraintLayout
- Replace ExpandableListView with RecyclerView
- Remove Butterknife in favor of Kotlin synthetic
- Add TLDR license to about screen
- Code cleanup and optimization

## v1.7.5 — 2017-06-05

### Fixes
- Bug fixes

### Improvements
- Add required attribute to all strings in Realm models
- Add GitHub basic category

## v1.7.4 — 2017-06-01

### Features
- Initial release with ~2,500 man pages
- Command database with search and filter
- Quiz mode
- Tip screen with expandable lists
- Integration with commandlinefu.com API
- Man page link sharing

### Improvements
- LTR layout support
- RecyclerView-based lists with icons
