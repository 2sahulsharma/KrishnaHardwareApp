Krishna Hardware and Paints - Full Source Package
------------------------------------------------
This package contains a ready-to-open Android Studio project and a Node.js backend.
Open `android-app/` in Android Studio and run Gradle sync to build the debug APK.

Contents:
- android-app/        -> Android Studio project (Kotlin + Compose)
- backend/            -> Node.js backend (OpenAI Whisper + Google Vision proxy)
- .github/workflows/  -> GitHub Actions workflow for building debug APK
- assets/             -> logo and icon placeholders

IMPORTANT:
- Replace placeholder API keys in backend/.env.example before deploying.
- Update BACKEND_BASE_URL in android-app/app/src/main/java/com/example/hardwareshop/config/Config.kt
- This is a starter/full source; test and polish UI & permissions before production.
