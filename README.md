# Fulbariya College Portal — Native Android

A fresh Kotlin + XML Android Studio project based on the supplied 12-screen visual references. Package: `com.college.portal`.

## Open and build
1. Open this folder in Android Studio (Giraffe or newer).
2. Use JDK 17 and Android SDK 35; allow Gradle sync.
3. Set `SUPABASE_URL`, `SUPABASE_ANON_KEY`, `CLOUDINARY_CLOUD`, and `CLOUDINARY_PRESET` in `app/src/main/java/com/college/portal/Constants.kt`.
4. Run the SQL in `database/college_database_setup.sql` in Supabase SQL Editor.
5. Deploy Edge Functions with Supabase CLI after setting `SUPABASE_URL`, `SUPABASE_ANON_KEY`, and `SUPABASE_SERVICE_ROLE_KEY` secrets.

## Important setup notes
- The app is native Android (no WebView).
- The supplied screenshots are UI references, not extractable campus photo assets. Replace the neutral campus header on onboarding with the college's approved campus image and emblem when available.
- The app source includes the requested file paths and starter implementations. Before production release, finish admin CRUD screens, connect Firebase/FCM credentials, add server-side role provisioning, test RLS with anon/authenticated/admin accounts, and configure a secure password-confirmation flow for batch deletion.
- Do not ship service-role keys in the Android app. Only the Supabase anon key belongs in the client.
- The registration flow uses Supabase Auth signup without OTP UI and records a pending student profile; email confirmation behavior must be disabled/configured in Supabase Auth if truly OTP-free signup is required.
