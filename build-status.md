# Build status

| Field | Value |
|---|---|
| State | failed |
| Current step | failed |
| Commit | `aaf8ff31ea6f1451c9ed9241a3ee66767ae613b3` |
| Ref | `main` |
| Updated (UTC) | 2026-12-29T23:39:08Z |
| Run | https://github.com/masum425357-lab/-1/actions/runs/52638479596 |

## What is happening
The APK build failed. See the log tail below.

## Build log tail (last 120 lines)
\`\`\`text
To honour the JVM settings for this build a single-use Daemon process will be forked. For more on this, please refer to https://docs.gradle.org/9.3.1/userguide/gradle_daemon.html#sec:disabling_the_daemon in the Gradle documentation.
Daemon will be stopped at the end of the build 

> Configure project :app
WARNING: The option setting 'android.useAndroidX=false' is deprecated.
The current default is 'true'.
It will be removed in version 10.0 of the Android Gradle plugin.

> Task :app:preBuild UP-TO-DATE
> Task :app:preReleaseBuild UP-TO-DATE
> Task :app:mergeReleaseJniLibFolders
> Task :app:mergeReleaseNativeLibs NO-SOURCE
> Task :app:stripReleaseDebugSymbols NO-SOURCE
> Task :app:extractReleaseNativeSymbolTables NO-SOURCE
> Task :app:mergeReleaseNativeDebugMetadata NO-SOURCE
> Task :app:checkReleaseDuplicateClasses
> Task :app:generateReleaseResources
> Task :app:packageReleaseResources
> Task :app:processReleaseNavigationResources
> Task :app:javaPreCompileRelease
> Task :app:mapReleaseSourceSetPaths
> Task :app:checkReleaseAarMetadata
> Task :app:compileReleaseNavigationResources
> Task :app:createReleaseCompatibleScreenManifests
> Task :app:extractDeepLinksRelease
> Task :app:parseReleaseLocalResources
> Task :app:mergeReleaseResources
> Task :app:processReleaseMainManifest
> Task :app:generateReleaseRFile
> Task :app:processReleaseManifest
> Task :app:compileReleaseKotlin NO-SOURCE

> Task :app:compileReleaseJavaWithJavac FAILED
/home/runner/work/-1/-1/app/src/main/java/com/masum/screenreader/TextEditorActivity.java:136: error: cannot find symbol
        String selected = editor.getText().substring(from, to);
                                          ^
  symbol:   method substring(int,int)
  location: interface Editable
/home/runner/work/-1/-1/app/src/main/java/com/masum/screenreader/MasumAccessibilityService.java:429: error: cannot find symbol
                if (resultCode != RESULT_OK || resultData == null) {
                                  ^
  symbol: variable RESULT_OK
Note: Some input files use or override a deprecated API.
Note: Recompile with -Xlint:deprecation for details.
2 errors
gradle/actions: Writing build results to /home/runner/work/_temp/.gradle-actions/build-results/__run_2-1798587539454.json

[Incubating] Problems report is available at: file:///home/runner/work/-1/-1/build/reports/problems/problems-report.html

FAILURE: Build failed with an exception.

* What went wrong:
Execution failed for task ':app:compileReleaseJavaWithJavac'.
> Compilation failed; see the compiler output below.
  Note: Recompile with -Xlint:deprecation for details.
  Note: Some input files use or override a deprecated API.
  /home/runner/work/-1/-1/app/src/main/java/com/masum/screenreader/MasumAccessibilityService.java:429: error: cannot find symbol
                  if (resultCode != RESULT_OK || resultData == null) {
                                    ^
    symbol: variable RESULT_OK
  /home/runner/work/-1/-1/app/src/main/java/com/masum/screenreader/TextEditorActivity.java:136: error: cannot find symbol
          String selected = editor.getText().substring(from, to);
                                            ^
    symbol:   method substring(int,int)
    location: interface Editable
  2 errors

* Try:
> Check your code and dependencies to fix the compilation error(s)
> Run with --scan to get full insights from a Build Scan (powered by Develocity).

BUILD FAILED in 11s
17 actionable tasks: 17 executed
\`\`\`
