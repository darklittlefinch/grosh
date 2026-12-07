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

Before syncing the project with Gradle, open **Project settings** in the
[Firebase Console](https://console.firebase.google.com/) and download `google-services.json`
for the Android app with package name `dev.emoritz.grosh`.
Save the file as `app/google-services.json` in your local checkout. Git ignores this file.

For separate Firebase projects, use `app/src/dev/google-services.json` and
`app/src/prod/google-services.json` for the `dev` and `prod` variants. Both use the Android package
name `dev.emoritz.grosh`.

### Remote Config defaults

The `devDebug` and `prodDebug` builds download the published client template by default and update
`app/src/<environment>/assets/remote_config_default_values.xml`. Keep the updated XML in Git.
Release builds use the stored XML. To use it in a debug build as well, pass
`-PforceFetchFirebaseRemoteConfig=false` to Gradle.

Place a service account JSON key from the matching Firebase project at
`secret_keys/dev/firebasePrivateToken.json` or `secret_keys/prod/firebasePrivateToken.json`. The
service account needs the
[Firebase Remote Config Viewer role](https://cloud.google.com/iam/docs/roles-permissions/cloudconfig).
The `secret_keys` directory is ignored by Git.

`FirebaseRemoteConfigService` provides raw values. `RemoteConfigRepository` returns typed
currencies, starter categories, chart category limits, and reminder availability. Each typed
setting uses the active Firebase value when valid and falls back to the XML bundled with the
selected environment. Category names are represented by Android string resource keys.
