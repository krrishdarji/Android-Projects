# Android Projects

Eight standalone Android Studio projects exploring Kotlin and Jetpack Compose.

| Folder | Focus | Progress |
| --- | --- | --- |
| [loginui](loginui) | Shopping app with Firebase, Firestore, StateFlow and Compose navigation | Data layer and UI components in progress |
| [insta_profile](insta_profile) | Profile header, avatar and account statistics | UI prototype |
| [instaramui](instaramui) | Home screen with custom top and bottom bars | UI prototype |
| [weatherApp](weatherApp) | Ktor HTTP client and weather response models | Live requests pending |
| [Noteapp](Noteapp) | Note editor and scrollable list | Preview data only |
| [loginscreen](loginscreen) | Login and signup layout | UI prototype |
| [forpractice](forpractice) | Compose exercises | Starter |
| [zomatoclone](zomatoclone) | Food app scaffold | Starter |

## Running an example

Open an individual project folder in Android Studio, sync Gradle and select an emulator or device. Some examples are available only through Compose Preview. Builds have not been verified.

Local SDK paths and Firebase configuration are excluded. For Firebase experiments, use a test project and supply your own app/google-services.json where required.

**Shopping app development warning** — UserData.toMap() includes a password field. Remove it from profile serialization and check all Firestore writes before testing with real credentials.
