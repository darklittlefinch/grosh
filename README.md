# Grosh

Grosh is an Android app in development for managing personal finances and understanding everyday
spending.

The app is being built to help you:

- Track expenses and income by category.
- View your account balance and adjust it when needed.
- Explore monthly statistics and spending breakdowns.
- Browse, edit, and delete transactions in your history.
- Create and customize categories.
- Protect access to your finances with a PIN.

Grosh keeps financial records on your device and supports light and dark themes.

## Firebase setup

Before syncing the project with Gradle, open **Project settings** in the [Firebase Console](https://console.firebase.google.com/)
and download `google-services.json` for the Android app with package name `dev.emoritz.grosh`.
Save the file as `app/google-services.json` in your local checkout. Git ignores this file.
