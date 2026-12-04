# Appamāda for Android · appamada-android

Build a native Kotlin and Jetpack Compose app with Material 3 Adaptive layouts. Use screen-level state holders for Catalog, Library, Reader and Playback and a persistent download coordinator. Room stores catalog entries needed offline, bookmarks, progress and transfer metadata. Use the same stable IDs as the [catalog contract](https://github.com/socheek-del/appamada-web/blob/main/BLUEPRINT.md).

## Status

Implementation step 1 builds locally: lint, unit tests, debug APK and release bundle pass with Gradle 9.9.3 on JDK 21. The app compiles against SDK 37.2 with targetSdk 36. GitHub Actions has not run yet.

- Written: Kotlin DSL build with a version catalog (AGP 9.5.3, Kotlin 2.3.21, KSP 2.3.15, Room 2.8.5, Compose BOM 2026.12.00), English and Burmese resources, adaptive navigation shell, Room v1 schema with DAOs and Robolectric tests, unsigned CI (lint, unit tests, debug APK, unsigned bundle), and a tag-gated signed release workflow.
- Provisional: application ID and namespace `org.appamada.android`, minSdk 26 until the PDF reader spike, and Burmese strings as drafts pending reviewer sign-off.
- Gradle wrapper: `gradlew`, `gradlew.bat` and `gradle/wrapper/` are pinned to Gradle 9.9.3 with its distribution SHA-256.
- Pending: a first hosted CI run, and Mobbin research before design sign-off. Build and test require JDK 21, since Robolectric's SDK 36 sandbox needs it.
- Release secrets in the `release` environment: `APPAMADA_UPLOAD_KEYSTORE_BASE64`, `APPAMADA_UPLOAD_STORE_PASSWORD`, `APPAMADA_UPLOAD_KEY_ALIAS`, `APPAMADA_UPLOAD_KEY_PASSWORD`.

## Window and posture behavior

| Available space or posture | Layout |
| --- | --- |
| Compact phone or folded cover screen | Bottom navigation and one pane. Reader and full player take the available width. |
| Expanded tablet or unfolded screen | Navigation rail with list and detail panes. Offer full-width reading and viewing. Preserve the selected item when collapsing to one pane. |
| Separating vertical hinge | Keep the list and detail on opposite sides where both fit. Keep text, page content and controls within an unobstructed pane. |
| Tabletop | Place video above the fold and transport controls below. When either region is too small, fall back to a usable single pane. |

Choose layout from the current window and folding features. Preserve page, zoom anchor, playback session, search results and focus through rotation, fold/unfold and multi-window resizing. Test both square and wide inner-display profiles, including large font settings. [Android foldable design guidance](https://developer.android.com/develop/adaptive-apps/guides/foldables/learn-about-foldables)

## Reader and players

Use AndroidX PDF viewer where the selected version supports the device's OS and SDK extension. Decide the support floor after a reader trial with large Myanmar books. For older supported devices, budget an embedded renderer with paging, zoom and accessible text extraction for text PDFs. A raster-only fallback would fail the text-reading acceptance test. Test the reader at the lowest supported version before committing to it. Open files through app-private descriptors and restore pages from Room. [AndroidX PDF releases and compatibility](https://developer.android.com/jetpack/androidx/releases/pdf)

Use Media3 ExoPlayer and a MediaSessionService for one audio/video session across screens. Support lock-screen controls, audio focus, headset disconnects, captions where provided, speed selection and position recovery. Media3 downloads manage playable media and serve cached bytes offline. Persist the mapping between an asset revision and the Media3 download ID. Transfer PDFs into app-private files with a resumable coordinator, using the applicable Android user-initiated transfer or background-work API for the supported OS. Reconcile library records with files and Media3 completion status before marking content available. [Media3 offline downloads](https://developer.android.com/media/media3/exoplayer/downloading-media) · [Background playback](https://developer.android.com/media/media3/session/background-playback)

## Verification and delivery

GitHub Actions on standard Linux runners runs Gradle lint, unit and catalog contract tests, then builds a debug package. Use hosted emulator jobs for compact and expanded UI journeys and fold-state transitions. Verify that unfolding does not create a second player or restart a transfer. Include process death mid-download, low storage, TalkBack focus and airplane-mode launches in beta acceptance.

A protected tag builds a signed Android App Bundle and uploads it to the Play internal track. Keep upload credentials and Play publishing access in a release-only environment. Confirm owner access to the existing package name, Play App Signing and upload key before choosing an update path. Complete initial Play Console setup before automated uploads. Promote the tested bundle to production with staged rollout. [Android publishing](https://developer.android.com/studio/publish) · [Google Play publishing API](https://developers.google.com/android-publisher)

## Implementation order

Use the Mobbin MCP for screen and flow design decisions and cite the references in the design issue or PR. [Shared design research workflow](https://github.com/socheek-del/appamada-web/blob/main/IMPLEMENTATION.md#design-research--web-ios-and-android)

Start in parallel and track pending integrations using the [handoff protocol](https://github.com/socheek-del/appamada-web/blob/main/COORDINATION.md).

1. Start with the [shared runbook](https://github.com/socheek-del/appamada-web/blob/main/IMPLEMENTATION.md). Create the Gradle wrapper, Compose shell, English and Burmese resources, first Room migration and unsigned Linux CI. Pin JDK and Gradle versions. Add hosted emulator jobs after the first debug build passes.
2. Decode pinned contract fixtures and implement navigation backed by window size and folding features. Keep the selected item and state in a lifecycle-aware owner shared across adaptive layouts. Test window changes while scrolled and while focused on a control.
3. Run the PDF reader spike on the highest and lowest candidate OS versions with searchable and scanned Myanmar PDFs. Record SDK extension availability and accessibility checks. Select a supported reader path before freezing the minimum OS. Build paging, bookmarks and local file opening against fixtures in parallel.
4. Integrate Media3 player, session and download components. Keep the player in the playback service, attach or detach view surfaces during window changes and verify the player instance survives. Implement foreground/background behavior using the requirements for the chosen target SDK.
5. Implement PDF transfers and offline library reconciliation. Test retry, failed validator, cancelled request, file deletion, upgrade migration and process restart with a hosted emulator.
6. Add protected signed bundle delivery to Play internal testing. Run hinge posture, TalkBack, lock-screen and offline journeys on distributed builds. Verify any prior-package upgrade before production promotion.
