# ktheme

Kotlin Multiplatform library.

### Run Sample App

- Desktop JVM: `./gradlew :sample:desktopApp:run`
- Android: open project in Android Studio and run `:sample:androidApp` (or `./gradlew :sample:androidApp:installDebug`)
- iOS: open `sample/iosApp/iosApp.xcodeproj` in Xcode and run
- Wasm: `./gradlew :sample:webApp:wasmJsBrowserDevelopmentRun`

### Publish to MavenLocal

1) Run `./gradlew :ktheme:publishToMavenLocal`
2) Open `~/.m2/repository/com/feraxhp/ktheme/`

### Publish to MavenCentral

1) Create an account and a namespace on Sonatype:
   https://central.sonatype.org/register/central-portal/#create-an-account
2) Add developer id, name, email and the project url to `./ktheme/build.gradle.kts`
3) Generate a GPG key:
   https://getstream.io/blog/publishing-libraries-to-mavencentral-2021/#generating-a-gpg-key-pair
   ```bash
   gpg --full-gen-key
   gpg --keyserver keyserver.ubuntu.com --send-keys XXXXXXXX
   gpg --export-secret-key XXXXXXXX > XXXXXXXX.gpg
   ```
4) Add these lines to `gradle.properties`:
   ```properties
   signing.keyId=XXXXXXXX
   signing.password=[key password]
   signing.secretKeyRingFile=../XXXXXXXX.gpg
   mavenCentralUsername=[generated username]
   mavenCentralPassword=[generated password]
   ```
5) Run `./gradlew :ktheme:publishAndReleaseToMavenCentral --no-configuration-cache`
