# Build status

| Field | Value |
|---|---|
| State | failed |
| Current step | failed |
| Commit | `a6923e0c2c6bc6c9d9f940ec6833e4bc8f832a92` |
| Ref | `main` |
| Updated (UTC) | 2026-12-29T22:46:11Z |
| Run | https://github.com/masum425357-lab/-1/actions/runs/52630279548 |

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
> Task :app:generateReleaseResources
> Task :app:checkReleaseDuplicateClasses
> Task :app:packageReleaseResources
> Task :app:processReleaseNavigationResources
> Task :app:javaPreCompileRelease
> Task :app:checkReleaseAarMetadata
> Task :app:mapReleaseSourceSetPaths
> Task :app:compileReleaseNavigationResources
> Task :app:parseReleaseLocalResources
> Task :app:createReleaseCompatibleScreenManifests
> Task :app:extractDeepLinksRelease
> Task :app:generateReleaseRFile
> Task :app:processReleaseMainManifest
> Task :app:mergeReleaseResources
> Task :app:compileReleaseKotlin NO-SOURCE

> Task :app:compileReleaseJavaWithJavac FAILED
/home/runner/work/-1/-1/app/src/main/java/com/masum/screenreader/MasumAccessibilityService.java:598: error: cannot find symbol
        String translatedRole = translateRoleDescription(node.getRoleDescription());
                                                             ^
  symbol:   method getRoleDescription()
  location: variable node of type AccessibilityNodeInfo
Note: /home/runner/work/-1/-1/app/src/main/java/com/masum/screenreader/MasumAccessibilityService.java uses or overrides a deprecated API.
Note: Recompile with -Xlint:deprecation for details.
1 error
gradle/actions: Writing build results to /home/runner/work/_temp/.gradle-actions/build-results/__run_2-1798584360687.json

[Incubating] Problems report is available at: file:///home/runner/work/-1/-1/build/reports/problems/problems-report.html

FAILURE: Build failed with an exception.

* What went wrong:
Execution failed for task ':app:compileReleaseJavaWithJavac'.
> Compilation failed; see the compiler output below.
  Note: /home/runner/work/-1/-1/app/src/main/java/com/masum/screenreader/MasumAccessibilityService.java uses or overrides a deprecated API.
  Note: Recompile with -Xlint:deprecation for details.
  /home/runner/work/-1/-1/app/src/main/java/com/masum/screenreader/MasumAccessibilityService.java:598: error: cannot find symbol
          String translatedRole = translateRoleDescription(node.getRoleDescription());
                                                               ^
    symbol:   method getRoleDescription()
    location: variable node of type AccessibilityNodeInfo
  1 error

* Try:
> Check your code and dependencies to fix the compilation error(s)
> Run with --scan to get full insights from a Build Scan (powered by Develocity).

BUILD FAILED in 13s
16 actionable tasks: 16 executed
\`\`\`
