# Build diagnostics

- checked (UTC): 2026-12-31T22:05:52Z
- latest commit: 4591083 ci: update build diagnostics [skip ci] (2026-12-31T21:28:58Z)
- latest build run: 53036409246 (05dc52fb76889e5636e4867c7bd3313f9143430d)

## build-apk.yml state
state: active

## Latest build run jobs
job: build - completed/success

## Latest build run steps
- build / Set up job: completed/success
- build / Run actions/checkout@v4: completed/success
- build / Apply Bengali TTS and focus fixes: completed/success
- build / Prefer Indian Bengali female voice: completed/success
- build / Repair malformed newline literal: completed/success
- build / Prepare status tracking: completed/success
- build / Initialize build status: completed/success
- build / Set app version from run number: completed/success
- build / Set up Java: completed/success
- build / Install Java 17: completed/success
- build / Set up Gradle: completed/success
- build / Install Gradle: completed/success
- build / Verify Android SDK: completed/success
- build / Build release APK: completed/success
- build / Upload APK: completed/success
- build / Upload artifact: completed/success
- build / Upload build log on failure: completed/skipped
- build / Publish GitHub Release: completed/success
- build / Create release: completed/success
- build / Delete older releases: completed/success
- build / Mark build succeeded: completed/success
- build / Mark build failed: completed/skipped
- build / Post Install Java 17: completed/success
- build / Post Run actions/checkout@v4: completed/success
- build / Complete job: completed/success

## Where and why it is stuck
- Diagnosis: **BUILD SUCCEEDED**

## Last failed run analysis
- Failed run: #53035928870 (febb3a4e0bb55571e2a085bb1c059ea457b6e5ee)
- Failed at: build / Build release APK

### Error lines
```text
build	UNKNOWN STEP	2026-12-31T20:48:34.8952985Z Caching disabled for InstrumentationAnalysisTransform: /home/runner/.gradle/caches/modules-2/files-2.1/com.google.guava/failureaccess/1.0.2/c4a06a64e650562f30b7bf9aaec1bfed43aca12b/failureaccess-1.0.2.jar because:
build	UNKNOWN STEP	2026-12-31T20:48:39.4078479Z Caching disabled for MergeInstrumentationAnalysisTransform: /home/runner/.gradle/caches/modules-2/files-2.1/com.google.errorprone/error_prone_annotations/2.28.0/59fc00087ce372de42e394d2c789295dff2d19f0/error_prone_annotations-2.28.0.jar because:
build	UNKNOWN STEP	2026-12-31T20:48:39.4628514Z Caching disabled for ExternalDependencyInstrumentingArtifactTransform: /home/runner/.gradle/caches/modules-2/files-2.1/com.google.errorprone/error_prone_annotations/2.28.0/59fc00087ce372de42e394d2c789295dff2d19f0/error_prone_annotations-2.28.0.jar because:
build	UNKNOWN STEP	2026-12-31T20:48:39.6208508Z Caching disabled for MergeInstrumentationAnalysisTransform: /home/runner/.gradle/caches/modules-2/files-2.1/com.google.guava/failureaccess/1.0.2/c4a06a64e650562f30b7bf9aaec1bfed43aca12b/failureaccess-1.0.2.jar because:
build	UNKNOWN STEP	2026-12-31T20:48:39.6215324Z Caching disabled for ExternalDependencyInstrumentingArtifactTransform: /home/runner/.gradle/caches/modules-2/files-2.1/com.google.guava/failureaccess/1.0.2/c4a06a64e650562f30b7bf9aaec1bfed43aca12b/failureaccess-1.0.2.jar because:
build	UNKNOWN STEP	2026-12-31T20:48:49.1829574Z file or directory '/home/runner/work/-1/-1/app/src/main/kotlin', not found
build	UNKNOWN STEP	2026-12-31T20:48:49.1830117Z file or directory '/home/runner/work/-1/-1/app/src/release/java', not found
build	UNKNOWN STEP	2026-12-31T20:48:49.1830672Z file or directory '/home/runner/work/-1/-1/app/src/release/kotlin', not found
build	UNKNOWN STEP	2026-12-31T20:48:49.1831232Z file or directory '/home/runner/work/-1/-1/app/src/release/java', not found
build	UNKNOWN STEP	2026-12-31T20:48:49.1831796Z file or directory '/home/runner/work/-1/-1/app/src/main/kotlin', not found
build	UNKNOWN STEP	2026-12-31T20:48:49.1832332Z file or directory '/home/runner/work/-1/-1/app/src/release/java', not found
build	UNKNOWN STEP	2026-12-31T20:48:49.1832871Z file or directory '/home/runner/work/-1/-1/app/src/release/kotlin', not found
build	UNKNOWN STEP	2026-12-31T20:48:49.1833415Z file or directory '/home/runner/work/-1/-1/app/src/release/java', not found
build	UNKNOWN STEP	2026-12-31T20:48:51.2791695Z Full recompilation is required because no incremental change information is available. This is usually caused by clean builds or changing compiler arguments.
build	UNKNOWN STEP	2026-12-31T20:48:51.2793015Z file or directory '/home/runner/work/-1/-1/app/src/release/java', not found
build	UNKNOWN STEP	2026-12-31T20:48:51.4789291Z /home/runner/work/-1/-1/app/src/main/java/com/masum/screenreader/MasumAccessibilityService.java:366: error: illegal line end in character literal
build	UNKNOWN STEP	2026-12-31T20:48:51.5786137Z 1 error
build	UNKNOWN STEP	2026-12-31T20:48:51.5798211Z > Task :app:compileReleaseJavaWithJavac FAILED
build	UNKNOWN STEP	2026-12-31T20:48:51.5800484Z FAILURE: Build failed with an exception.
build	UNKNOWN STEP	2026-12-31T20:48:51.5801253Z Execution failed for task ':app:compileReleaseJavaWithJavac'.
build	UNKNOWN STEP	2026-12-31T20:48:51.5801716Z > Compilation failed; see the compiler output below.
build	UNKNOWN STEP	2026-12-31T20:48:51.5802415Z   /home/runner/work/-1/-1/app/src/main/java/com/masum/screenreader/MasumAccessibilityService.java:366: error: illegal line end in character literal
build	UNKNOWN STEP	2026-12-31T20:48:51.5803680Z   1 error
build	UNKNOWN STEP	2026-12-31T20:48:51.5804359Z > Check your code and dependencies to fix the compilation error(s)
build	UNKNOWN STEP	2026-12-31T20:48:51.5805712Z * Exception is:
build	UNKNOWN STEP	2026-12-31T20:48:51.5806209Z org.gradle.api.tasks.TaskExecutionException: Execution failed for task ':app:compileReleaseJavaWithJavac'.
build	UNKNOWN STEP	2026-12-31T20:48:51.5808089Z 	at org.gradle.internal.Try$Failure.ifSuccessfulOrElse(Try.java:288)
build	UNKNOWN STEP	2026-12-31T20:48:51.5815579Z 	at org.gradle.api.internal.tasks.execution.CatchExceptionTaskExecuter.execute(CatchExceptionTaskExecuter.java:36)
build	UNKNOWN STEP	2026-12-31T20:48:51.5857819Z 	at org.gradle.internal.concurrent.ExecutorPolicy$CatchAndRecordFailures.onExecute(ExecutorPolicy.java:64)
build	UNKNOWN STEP	2026-12-31T20:48:51.5860226Z Caused by: org.gradle.api.internal.tasks.compile.CompilationFailedException: Compilation failed; see the compiler output below.
build	UNKNOWN STEP	2026-12-31T20:48:51.5861623Z /home/runner/work/-1/-1/app/src/main/java/com/masum/screenreader/MasumAccessibilityService.java:366: error: illegal line end in character literal
build	UNKNOWN STEP	2026-12-31T20:48:51.5863176Z 1 error
build	UNKNOWN STEP	2026-12-31T20:48:51.5865916Z 	at org.gradle.api.internal.tasks.compile.NormalizingJavaCompiler.delegateAndHandleErrors(NormalizingJavaCompiler.java:98)
build	UNKNOWN STEP	2026-12-31T20:48:51.6110394Z 	at org.gradle.internal.execution.steps.TimeoutStep.executeWithoutTimeout(TimeoutStep.java:75)
build	UNKNOWN STEP	2026-12-31T20:48:51.6111043Z 	at org.gradle.internal.execution.steps.TimeoutStep.execute(TimeoutStep.java:55)
build	UNKNOWN STEP	2026-12-31T20:48:51.6167679Z BUILD FAILED in 42s
build	UNKNOWN STEP	2026-12-31T20:48:51.8552900Z ##[error]Process completed with exit code 1.
build	UNKNOWN STEP	2026-12-31T20:48:52.1798642Z (node:2627) [DEP0169] DeprecationWarning: `url.parse()` behavior is not standardized and prone to errors that have security implications. Use the WHATWG URL API instead. CVEs are not issued for `url.parse()` vulnerabilities.
build	UNKNOWN STEP	2026-12-31T20:48:52.6023436Z ##[group]Run bash scripts/ci-status.sh "$(cat .ci-step 2>/dev/null || echo unknown)" failed
build	UNKNOWN STEP	2026-12-31T20:48:52.6023797Z ^[[36;1mbash scripts/ci-status.sh "$(cat .ci-step 2>/dev/null || echo unknown)" failed^[[0m
```

### Log tail
```text
build	UNKNOWN STEP	2026-12-31T20:48:51.6152445Z 	at org.gradle.internal.execution.steps.HandleStaleOutputsStep.executeMutable(HandleStaleOutputsStep.java:77)
build	UNKNOWN STEP	2026-12-31T20:48:51.6153292Z 	at org.gradle.internal.execution.steps.HandleStaleOutputsStep.executeMutable(HandleStaleOutputsStep.java:43)
build	UNKNOWN STEP	2026-12-31T20:48:51.6153988Z 	at org.gradle.internal.execution.steps.MutableStep.execute(MutableStep.java:25)
build	UNKNOWN STEP	2026-12-31T20:48:51.6154751Z 	at org.gradle.internal.execution.steps.AssignMutableWorkspaceStep.lambda$execute$0(AssignMutableWorkspaceStep.java:35)
build	UNKNOWN STEP	2026-12-31T20:48:51.6155550Z 	at org.gradle.api.internal.tasks.execution.TaskExecution$4.withWorkspace(TaskExecution.java:305)
build	UNKNOWN STEP	2026-12-31T20:48:51.6156352Z 	at org.gradle.internal.execution.steps.AssignMutableWorkspaceStep.execute(AssignMutableWorkspaceStep.java:31)
build	UNKNOWN STEP	2026-12-31T20:48:51.6157190Z 	at org.gradle.internal.execution.steps.AssignMutableWorkspaceStep.execute(AssignMutableWorkspaceStep.java:22)
build	UNKNOWN STEP	2026-12-31T20:48:51.6158100Z 	at org.gradle.internal.execution.steps.ChoosePipelineStep.execute(ChoosePipelineStep.java:40)
build	UNKNOWN STEP	2026-12-31T20:48:51.6158806Z 	at org.gradle.internal.execution.steps.ChoosePipelineStep.execute(ChoosePipelineStep.java:23)
build	UNKNOWN STEP	2026-12-31T20:48:51.6159709Z 	at org.gradle.internal.execution.steps.ExecuteWorkBuildOperationFiringStep.lambda$execute$2(ExecuteWorkBuildOperationFiringStep.java:67)
build	UNKNOWN STEP	2026-12-31T20:48:51.6160730Z 	at org.gradle.internal.execution.steps.ExecuteWorkBuildOperationFiringStep.execute(ExecuteWorkBuildOperationFiringStep.java:67)
build	UNKNOWN STEP	2026-12-31T20:48:51.6161740Z 	at org.gradle.internal.execution.steps.ExecuteWorkBuildOperationFiringStep.execute(ExecuteWorkBuildOperationFiringStep.java:39)
build	UNKNOWN STEP	2026-12-31T20:48:51.6162556Z 	at org.gradle.internal.execution.steps.IdentityCacheStep.execute(IdentityCacheStep.java:46)
build	UNKNOWN STEP	2026-12-31T20:48:51.6163260Z 	at org.gradle.internal.execution.steps.IdentityCacheStep.execute(IdentityCacheStep.java:34)
build	UNKNOWN STEP	2026-12-31T20:48:51.6163915Z 	at org.gradle.internal.execution.steps.IdentifyStep.execute(IdentifyStep.java:44)
build	UNKNOWN STEP	2026-12-31T20:48:51.6164552Z 	at org.gradle.internal.execution.steps.IdentifyStep.execute(IdentifyStep.java:31)
build	UNKNOWN STEP	2026-12-31T20:48:51.6165222Z 	at org.gradle.internal.execution.impl.DefaultExecutionEngine$1.execute(DefaultExecutionEngine.java:68)
build	UNKNOWN STEP	2026-12-31T20:48:51.6166099Z 	at org.gradle.api.internal.tasks.execution.ExecuteActionsTaskExecuter.executeIfValid(ExecuteActionsTaskExecuter.java:132)
build	UNKNOWN STEP	2026-12-31T20:48:51.6166738Z 	... 30 more
build	UNKNOWN STEP	2026-12-31T20:48:51.6166955Z 
build	UNKNOWN STEP	2026-12-31T20:48:51.6167026Z 
build	UNKNOWN STEP	2026-12-31T20:48:51.6167679Z BUILD FAILED in 42s
build	UNKNOWN STEP	2026-12-31T20:48:51.6168197Z 13 actionable tasks: 13 executed
build	UNKNOWN STEP	2026-12-31T20:48:51.8552900Z ##[error]Process completed with exit code 1.
build	UNKNOWN STEP	2026-12-31T20:48:51.8603965Z ##[group]Run actions/upload-artifact@v4
build	UNKNOWN STEP	2026-12-31T20:48:51.8604143Z with:
build	UNKNOWN STEP	2026-12-31T20:48:51.8604263Z   name: build-log
build	UNKNOWN STEP	2026-12-31T20:48:51.8604383Z   path: build.log
build	UNKNOWN STEP	2026-12-31T20:48:51.8604510Z   if-no-files-found: ignore
build	UNKNOWN STEP	2026-12-31T20:48:51.8604652Z   compression-level: 6
build	UNKNOWN STEP	2026-12-31T20:48:51.8604783Z   overwrite: false
build	UNKNOWN STEP	2026-12-31T20:48:51.8604913Z   include-hidden-files: false
build	UNKNOWN STEP	2026-12-31T20:48:51.8605053Z env:
build	UNKNOWN STEP	2026-12-31T20:48:51.8605230Z   JAVA_HOME: /opt/hostedtoolcache/Java_Temurin-Hotspot_jdk/17.0.21-2/x64
build	UNKNOWN STEP	2026-12-31T20:48:51.8605508Z   JAVA_HOME_17_X64: /opt/hostedtoolcache/Java_Temurin-Hotspot_jdk/17.0.21-2/x64
build	UNKNOWN STEP	2026-12-31T20:48:51.8605728Z ##[endgroup]
build	UNKNOWN STEP	2026-12-31T20:48:51.9719013Z (node:2627) [DEP0040] DeprecationWarning: The `punycode` module is deprecated. Please use a userland alternative instead.
build	UNKNOWN STEP	2026-12-31T20:48:51.9719533Z (Use `node --trace-deprecation ...` to show where the warning was created)
build	UNKNOWN STEP	2026-12-31T20:48:51.9751363Z With the provided path, there will be 1 file uploaded
build	UNKNOWN STEP	2026-12-31T20:48:51.9754547Z Artifact name is valid!
build	UNKNOWN STEP	2026-12-31T20:48:51.9755008Z Root directory input is valid!
build	UNKNOWN STEP	2026-12-31T20:48:52.1594024Z Beginning upload of artifact content to blob storage
build	UNKNOWN STEP	2026-12-31T20:48:52.1798642Z (node:2627) [DEP0169] DeprecationWarning: `url.parse()` behavior is not standardized and prone to errors that have security implications. Use the WHATWG URL API instead. CVEs are not issued for `url.parse()` vulnerabilities.
build	UNKNOWN STEP	2026-12-31T20:48:52.2471078Z Uploaded bytes 31835
build	UNKNOWN STEP	2026-12-31T20:48:52.2654646Z Finished uploading artifact content to blob storage!
build	UNKNOWN STEP	2026-12-31T20:48:52.2655070Z SHA256 digest of uploaded artifact zip is 49a95ac232fd145316e4819ee116cd29cbe5de615160dfa1e7c1caf29b7a7a41
build	UNKNOWN STEP	2026-12-31T20:48:52.2656212Z Finalizing artifact upload
build	UNKNOWN STEP	2026-12-31T20:48:52.5878510Z Artifact build-log.zip successfully finalized. Artifact ID 18358687014
build	UNKNOWN STEP	2026-12-31T20:48:52.5879060Z Artifact build-log has been successfully uploaded! Final size is 31835 bytes. Artifact ID is 18358687014
build	UNKNOWN STEP	2026-12-31T20:48:52.5884444Z Artifact download URL: https://github.com/masum425357-lab/-1/actions/runs/53035928870/artifacts/18358687014
build	UNKNOWN STEP	2026-12-31T20:48:52.6023436Z ##[group]Run bash scripts/ci-status.sh "$(cat .ci-step 2>/dev/null || echo unknown)" failed
build	UNKNOWN STEP	2026-12-31T20:48:52.6023797Z ^[[36;1mbash scripts/ci-status.sh "$(cat .ci-step 2>/dev/null || echo unknown)" failed^[[0m
build	UNKNOWN STEP	2026-12-31T20:48:52.6055307Z shell: /usr/bin/bash -e {0}
build	UNKNOWN STEP	2026-12-31T20:48:52.6055460Z env:
build	UNKNOWN STEP	2026-12-31T20:48:52.6055640Z   JAVA_HOME: /opt/hostedtoolcache/Java_Temurin-Hotspot_jdk/17.0.21-2/x64
build	UNKNOWN STEP	2026-12-31T20:48:52.6055923Z   JAVA_HOME_17_X64: /opt/hostedtoolcache/Java_Temurin-Hotspot_jdk/17.0.21-2/x64
build	UNKNOWN STEP	2026-12-31T20:48:52.6056137Z ##[endgroup]
build	UNKNOWN STEP	2026-12-31T20:48:52.6261929Z [main 9702476] ci: status -> Building APK (gradle assembleRelease) [skip ci]
build	UNKNOWN STEP	2026-12-31T20:48:52.6262378Z  1 file changed, 157 insertions(+), 3 deletions(-)
build	UNKNOWN STEP	2026-12-31T20:48:54.0064110Z To https://github.com/masum425357-lab/-1
build	UNKNOWN STEP	2026-12-31T20:48:54.0064513Z    eeab4f9..9702476  HEAD -> main
build	UNKNOWN STEP	2026-12-31T20:48:54.0173604Z Post job cleanup.
build	UNKNOWN STEP	2026-12-31T20:48:54.1093916Z (node:2668) [DEP0040] DeprecationWarning: The `punycode` module is deprecated. Please use a userland alternative instead.
build	UNKNOWN STEP	2026-12-31T20:48:54.1094546Z (Use `node --trace-deprecation ...` to show where the warning was created)
build	UNKNOWN STEP	2026-12-31T20:48:54.1223936Z Post job cleanup.
build	UNKNOWN STEP	2026-12-31T20:48:54.1850299Z [command]/usr/bin/git version
build	UNKNOWN STEP	2026-12-31T20:48:54.1886483Z git version 2.56.1
build	UNKNOWN STEP	2026-12-31T20:48:54.1913205Z Temporarily overriding HOME='/home/runner/work/_temp/1003beba-3872-4394-b46c-b84e3f61829d' before making global git config changes
build	UNKNOWN STEP	2026-12-31T20:48:54.1914079Z Adding repository directory to the temporary git global config as a safe directory
build	UNKNOWN STEP	2026-12-31T20:48:54.1917376Z [command]/usr/bin/git config --global --add safe.directory /home/runner/work/-1/-1
build	UNKNOWN STEP	2026-12-31T20:48:54.1956422Z [command]/usr/bin/git config --local --name-only --get-regexp core\.sshCommand
build	UNKNOWN STEP	2026-12-31T20:48:54.1989351Z [command]/usr/bin/git submodule foreach --recursive sh -c "git config --local --name-only --get-regexp 'core\.sshCommand' && git config --local --unset-all 'core.sshCommand' || :"
build	UNKNOWN STEP	2026-12-31T20:48:54.2285799Z [command]/usr/bin/git config --local --name-only --get-regexp http\.https\:\/\/github\.com\/\.extraheader
build	UNKNOWN STEP	2026-12-31T20:48:54.2325075Z http.https://github.com/.extraheader
build	UNKNOWN STEP	2026-12-31T20:48:54.2350148Z [command]/usr/bin/git config --local --unset-all http.https://github.com/.extraheader
build	UNKNOWN STEP	2026-12-31T20:48:54.2393847Z [command]/usr/bin/git submodule foreach --recursive sh -c "git config --local --name-only --get-regexp 'http\.https\:\/\/github\.com\/\.extraheader' && git config --local --unset-all 'http.https://github.com/.extraheader' || :"
build	UNKNOWN STEP	2026-12-31T20:48:54.2699905Z [command]/usr/bin/git config --local --name-only --get-regexp ^includeIf\.gitdir:
build	UNKNOWN STEP	2026-12-31T20:48:54.2734445Z [command]/usr/bin/git submodule foreach --recursive git config --local --show-origin --name-only --get-regexp remote.origin.url
build	UNKNOWN STEP	2026-12-31T20:48:54.3076153Z Cleaning up orphan processes
build	UNKNOWN STEP	2026-12-31T20:48:54.3326184Z ##[warning]Node.js 20 is deprecated. The following actions target Node.js 20 but are being forced to run on Node.js 24: actions/checkout@v4, actions/setup-java@v4, actions/upload-artifact@v4. For more information see: https://github.blog/changelog/2025-09-19-deprecation-of-node-20-on-github-actions-runners/
```

## Recent Build APK runs
2026-12-31T20:51:32Z completed/success 05dc52f #53036409246
2026-12-31T20:47:46Z completed/failure febb3a4 #53035928870
2026-12-31T20:34:57Z completed/failure 684555a #53034278160
2026-12-31T20:34:07Z completed/cancelled d16f792 #53034168080
2026-12-31T20:33:26Z completed/cancelled ab67a23 #53034077730
