PHONE-ONLY BUILD STEPS

Important: Do not ask GitHub's chat assistant/Copilot to build this ZIP. GitHub Actions is the build service.

1. Download and extract this ZIP on your phone using Samsung My Files.
2. In Chrome, open github.com and sign in.
3. Create a NEW repository. Name it phonics-adventure. Choose Public or Private, then Create repository.
4. Open the repository page. Use Add file > Upload files.
5. Upload the CONTENTS of the extracted project folder, not the ZIP itself. This includes:
   - app folder
   - .github folder (turn on 'show hidden files' in My Files if needed)
   - build.gradle
   - settings.gradle
6. Commit the files to the main branch.
7. Open the repository's Actions tab.
8. Choose 'Build Phonics Adventure APK' from the workflows list, then tap 'Run workflow' if it has not started automatically.
9. Wait for the run to finish with a green check.
10. Open the completed run. Scroll to Artifacts and download 'Phonics-Adventure-debug-APK'.
11. Extract the downloaded artifact ZIP. It contains app-debug.apk.
12. Tap app-debug.apk to install. If Android asks, allow Chrome or My Files to install unknown apps for this one installation.

If GitHub's mobile page hides 'Actions' or 'Add file', open Chrome menu (⋮) and enable 'Desktop site'.

The workflow installs Java, Gradle, and Android SDK in GitHub's cloud runner, then builds the APK. It does not require those tools on your phone.
