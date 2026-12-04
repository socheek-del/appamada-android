# Appamāda for Android

Build a Compose Books list from the [shared API](https://github.com/socheek-del/appamada-web/blob/main/BLUEPRINT.md). Give each book a title, available author and language, View and Download. Retain list position when returning from the reader. Room stores cached-book metadata and the last page.

Evaluate the open-source [AndroidX PDF viewer](https://developer.android.com/jetpack/androidx/releases/pdf) on supported OS and extension levels. Wrap it with Appamāda navigation. On minSdk 26 devices outside its support range, prototype platform PdfRenderer with paged, zoomable rendering and bounded bitmap memory. Compare both paths using text and scanned Myanmar PDFs, TalkBack, rotation and a large book. Record compatibility and text-accessibility gaps before selecting the release renderer.

View stages a complete PDF in cacheDir, validates it and atomically publishes it by asset ID and revision. Resolve local files first and reconcile Room after eviction. Download launches ACTION_CREATE_DOCUMENT with application/pdf and a suggested filename. Stream the verified bytes to the returned URI. Test cancellation, low storage, offline reopening and opening the export after clearing the app cache.

## Android beta delivery

When the Android build returns, add a release tag workflow that builds and verifies a signed APK, then uploads it to Firebase App Distribution using the configured invitation list. Register org.appamada.android in Firebase and enable App Distribution. Configure FIREBASE_APP_ID as a GitHub Actions variable and FIREBASE_SERVICE_ACCOUNT_JSON as a secret for a service account with the Firebase App Distribution Admin role. FIREBASE_APP_DISTRIBUTION_TESTERS contains the comma-separated recipients. Configure the upload signing secrets in the release environment. Verify a tester receives access and installs the tagged build. [Firebase CLI distribution guide](https://firebase.google.com/docs/app-distribution/android/distribute-cli)

Run ./init.sh to verify the blueprint baseline. Restore Android compilation, lint and unit tests in CI with the first app target.

Open Settings from Books or the reader to choose System, Light or Dark appearance and System, English or မြန်မာ interface language. Apply preferences immediately and persist them locally for offline use.

Use the [shared visual and typography guide](https://github.com/socheek-del/appamada-web/blob/main/DESIGN-RESEARCH.md) for native controls, monochrome themes and scalable English and Burmese text.
