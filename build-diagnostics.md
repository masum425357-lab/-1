# Build diagnostics

- checked (UTC): 2026-12-31T20:49:04Z
- latest commit: 9702476 ci: status -> Building APK (gradle assembleRelease) [skip ci] (2026-12-31T20:48:52Z)
- latest build run: 53035928870 (febb3a4e0bb55571e2a085bb1c059ea457b6e5ee)

## build-apk.yml state
state: active

## Latest build run jobs
job: build - completed/failure

## Latest build run steps
- build / Set up job: completed/success
- build / Run actions/checkout@v4: completed/success
- build / Apply Bengali TTS and focus fixes: completed/success
- build / Prefer Indian Bengali female voice: completed/success
- build / Prepare status tracking: completed/success
- build / Initialize build status: completed/success
- build / Set app version from run number: completed/success
- build / Set up Java: completed/success
- build / Install Java 17: completed/success
- build / Set up Gradle: completed/success
- build / Install Gradle: completed/success
- build / Verify Android SDK: completed/success
- build / Build release APK: completed/failure
- build / Upload APK: completed/skipped
- build / Upload artifact: completed/skipped
- build / Upload build log on failure: completed/success
- build / Publish GitHub Release: completed/skipped
- build / Create release: completed/skipped
- build / Delete older releases: completed/skipped
- build / Mark build succeeded: completed/skipped
- build / Mark build failed: completed/success
- build / Post Install Java 17: completed/success
- build / Post Run actions/checkout@v4: completed/success
- build / Complete job: completed/success

## Where and why it is stuck
- Diagnosis: **BUILD FAILED**
- Failed at: build / Build release APK
- Error lines:
```text
build	Build release APK	2026-12-31T20:48:33.6790858Z Downloading https://repo.maven.apache.org/maven2/com/google/errorprone/error_prone_annotations/2.28.0/error_prone_annotations-2.28.0.jar to /home/runner/.gradle/.tmp/gradle_download2021909111948763331bin
build	Build release APK	2026-12-31T20:48:33.6803319Z Downloading https://repo.maven.apache.org/maven2/com/google/guava/failureaccess/1.0.2/failureaccess-1.0.2.jar to /home/runner/.gradle/.tmp/gradle_download16011794871638931398bin
build	Build release APK	2026-12-31T20:48:34.7841395Z Caching disabled for InstrumentationAnalysisTransform: /home/runner/.gradle/caches/modules-2/files-2.1/com.google.errorprone/error_prone_annotations/2.28.0/59fc00087ce372de42e394d2c789295dff2d19f0/error_prone_annotations-2.28.0.jar because:
build	Build release APK	2026-12-31T20:48:34.8952982Z Caching disabled for InstrumentationAnalysisTransform: /home/runner/.gradle/caches/modules-2/files-2.1/com.google.guava/failureaccess/1.0.2/c4a06a64e650562f30b7bf9aaec1bfed43aca12b/failureaccess-1.0.2.jar because:
build	Build release APK	2026-12-31T20:48:39.4078467Z Caching disabled for MergeInstrumentationAnalysisTransform: /home/runner/.gradle/caches/modules-2/files-2.1/com.google.errorprone/error_prone_annotations/2.28.0/59fc00087ce372de42e394d2c789295dff2d19f0/error_prone_annotations-2.28.0.jar because:
build	Build release APK	2026-12-31T20:48:39.4628493Z Caching disabled for ExternalDependencyInstrumentingArtifactTransform: /home/runner/.gradle/caches/modules-2/files-2.1/com.google.errorprone/error_prone_annotations/2.28.0/59fc00087ce372de42e394d2c789295dff2d19f0/error_prone_annotations-2.28.0.jar because:
build	Build release APK	2026-12-31T20:48:39.6208501Z Caching disabled for MergeInstrumentationAnalysisTransform: /home/runner/.gradle/caches/modules-2/files-2.1/com.google.guava/failureaccess/1.0.2/c4a06a64e650562f30b7bf9aaec1bfed43aca12b/failureaccess-1.0.2.jar because:
build	Build release APK	2026-12-31T20:48:39.6215316Z Caching disabled for ExternalDependencyInstrumentingArtifactTransform: /home/runner/.gradle/caches/modules-2/files-2.1/com.google.guava/failureaccess/1.0.2/c4a06a64e650562f30b7bf9aaec1bfed43aca12b/failureaccess-1.0.2.jar because:
build	Build release APK	2026-12-31T20:48:49.1829571Z file or directory '/home/runner/work/-1/-1/app/src/main/kotlin', not found
build	Build release APK	2026-12-31T20:48:49.1830115Z file or directory '/home/runner/work/-1/-1/app/src/release/java', not found
build	Build release APK	2026-12-31T20:48:49.1830670Z file or directory '/home/runner/work/-1/-1/app/src/release/kotlin', not found
build	Build release APK	2026-12-31T20:48:49.1831230Z file or directory '/home/runner/work/-1/-1/app/src/release/java', not found
build	Build release APK	2026-12-31T20:48:49.1831794Z file or directory '/home/runner/work/-1/-1/app/src/main/kotlin', not found
build	Build release APK	2026-12-31T20:48:49.1832330Z file or directory '/home/runner/work/-1/-1/app/src/release/java', not found
build	Build release APK	2026-12-31T20:48:49.1832869Z file or directory '/home/runner/work/-1/-1/app/src/release/kotlin', not found
build	Build release APK	2026-12-31T20:48:49.1833413Z file or directory '/home/runner/work/-1/-1/app/src/release/java', not found
build	Build release APK	2026-12-31T20:48:51.2791691Z Full recompilation is required because no incremental change information is available. This is usually caused by clean builds or changing compiler arguments.
build	Build release APK	2026-12-31T20:48:51.2793012Z file or directory '/home/runner/work/-1/-1/app/src/release/java', not found
build	Build release APK	2026-12-31T20:48:51.4789240Z /home/runner/work/-1/-1/app/src/main/java/com/masum/screenreader/MasumAccessibilityService.java:366: error: illegal line end in character literal
build	Build release APK	2026-12-31T20:48:51.5786092Z 1 error
build	Build release APK	2026-12-31T20:48:51.5798206Z > Task :app:compileReleaseJavaWithJavac FAILED
build	Build release APK	2026-12-31T20:48:51.5800480Z FAILURE: Build failed with an exception.
build	Build release APK	2026-12-31T20:48:51.5801250Z Execution failed for task ':app:compileReleaseJavaWithJavac'.
build	Build release APK	2026-12-31T20:48:51.5801713Z > Compilation failed; see the compiler output below.
build	Build release APK	2026-12-31T20:48:51.5802411Z   /home/runner/work/-1/-1/app/src/main/java/com/masum/screenreader/MasumAccessibilityService.java:366: error: illegal line end in character literal
build	Build release APK	2026-12-31T20:48:51.5803677Z   1 error
build	Build release APK	2026-12-31T20:48:51.5804356Z > Check your code and dependencies to fix the compilation error(s)
build	Build release APK	2026-12-31T20:48:51.5805709Z * Exception is:
build	Build release APK	2026-12-31T20:48:51.5806205Z org.gradle.api.tasks.TaskExecutionException: Execution failed for task ':app:compileReleaseJavaWithJavac'.
build	Build release APK	2026-12-31T20:48:51.5808085Z 	at org.gradle.internal.Try$Failure.ifSuccessfulOrElse(Try.java:288)
build	Build release APK	2026-12-31T20:48:51.5815572Z 	at org.gradle.api.internal.tasks.execution.CatchExceptionTaskExecuter.execute(CatchExceptionTaskExecuter.java:36)
build	Build release APK	2026-12-31T20:48:51.5857806Z 	at org.gradle.internal.concurrent.ExecutorPolicy$CatchAndRecordFailures.onExecute(ExecutorPolicy.java:64)
build	Build release APK	2026-12-31T20:48:51.5860213Z Caused by: org.gradle.api.internal.tasks.compile.CompilationFailedException: Compilation failed; see the compiler output below.
build	Build release APK	2026-12-31T20:48:51.5861619Z /home/runner/work/-1/-1/app/src/main/java/com/masum/screenreader/MasumAccessibilityService.java:366: error: illegal line end in character literal
build	Build release APK	2026-12-31T20:48:51.5863174Z 1 error
build	Build release APK	2026-12-31T20:48:51.5865907Z 	at org.gradle.api.internal.tasks.compile.NormalizingJavaCompiler.delegateAndHandleErrors(NormalizingJavaCompiler.java:98)
build	Build release APK	2026-12-31T20:48:51.6110387Z 	at org.gradle.internal.execution.steps.TimeoutStep.executeWithoutTimeout(TimeoutStep.java:75)
build	Build release APK	2026-12-31T20:48:51.6111040Z 	at org.gradle.internal.execution.steps.TimeoutStep.execute(TimeoutStep.java:55)
build	Build release APK	2026-12-31T20:48:51.6167676Z BUILD FAILED in 42s
build	Build release APK	2026-12-31T20:48:51.8552871Z ##[error]Process completed with exit code 1.
```

## Last failed run analysis
- Failed run: #53035928870 (febb3a4e0bb55571e2a085bb1c059ea457b6e5ee)
- Failed at: build / Build release APK

### Error lines
```text
build	Build release APK	2026-12-31T20:48:33.6790858Z Downloading https://repo.maven.apache.org/maven2/com/google/errorprone/error_prone_annotations/2.28.0/error_prone_annotations-2.28.0.jar to /home/runner/.gradle/.tmp/gradle_download2021909111948763331bin
build	Build release APK	2026-12-31T20:48:33.6803319Z Downloading https://repo.maven.apache.org/maven2/com/google/guava/failureaccess/1.0.2/failureaccess-1.0.2.jar to /home/runner/.gradle/.tmp/gradle_download16011794871638931398bin
build	Build release APK	2026-12-31T20:48:34.7841395Z Caching disabled for InstrumentationAnalysisTransform: /home/runner/.gradle/caches/modules-2/files-2.1/com.google.errorprone/error_prone_annotations/2.28.0/59fc00087ce372de42e394d2c789295dff2d19f0/error_prone_annotations-2.28.0.jar because:
build	Build release APK	2026-12-31T20:48:34.8952982Z Caching disabled for InstrumentationAnalysisTransform: /home/runner/.gradle/caches/modules-2/files-2.1/com.google.guava/failureaccess/1.0.2/c4a06a64e650562f30b7bf9aaec1bfed43aca12b/failureaccess-1.0.2.jar because:
build	Build release APK	2026-12-31T20:48:39.4078467Z Caching disabled for MergeInstrumentationAnalysisTransform: /home/runner/.gradle/caches/modules-2/files-2.1/com.google.errorprone/error_prone_annotations/2.28.0/59fc00087ce372de42e394d2c789295dff2d19f0/error_prone_annotations-2.28.0.jar because:
build	Build release APK	2026-12-31T20:48:39.4628493Z Caching disabled for ExternalDependencyInstrumentingArtifactTransform: /home/runner/.gradle/caches/modules-2/files-2.1/com.google.errorprone/error_prone_annotations/2.28.0/59fc00087ce372de42e394d2c789295dff2d19f0/error_prone_annotations-2.28.0.jar because:
build	Build release APK	2026-12-31T20:48:39.6208501Z Caching disabled for MergeInstrumentationAnalysisTransform: /home/runner/.gradle/caches/modules-2/files-2.1/com.google.guava/failureaccess/1.0.2/c4a06a64e650562f30b7bf9aaec1bfed43aca12b/failureaccess-1.0.2.jar because:
build	Build release APK	2026-12-31T20:48:39.6215316Z Caching disabled for ExternalDependencyInstrumentingArtifactTransform: /home/runner/.gradle/caches/modules-2/files-2.1/com.google.guava/failureaccess/1.0.2/c4a06a64e650562f30b7bf9aaec1bfed43aca12b/failureaccess-1.0.2.jar because:
build	Build release APK	2026-12-31T20:48:49.1829571Z file or directory '/home/runner/work/-1/-1/app/src/main/kotlin', not found
build	Build release APK	2026-12-31T20:48:49.1830115Z file or directory '/home/runner/work/-1/-1/app/src/release/java', not found
build	Build release APK	2026-12-31T20:48:49.1830670Z file or directory '/home/runner/work/-1/-1/app/src/release/kotlin', not found
build	Build release APK	2026-12-31T20:48:49.1831230Z file or directory '/home/runner/work/-1/-1/app/src/release/java', not found
build	Build release APK	2026-12-31T20:48:49.1831794Z file or directory '/home/runner/work/-1/-1/app/src/main/kotlin', not found
build	Build release APK	2026-12-31T20:48:49.1832330Z file or directory '/home/runner/work/-1/-1/app/src/release/java', not found
build	Build release APK	2026-12-31T20:48:49.1832869Z file or directory '/home/runner/work/-1/-1/app/src/release/kotlin', not found
build	Build release APK	2026-12-31T20:48:49.1833413Z file or directory '/home/runner/work/-1/-1/app/src/release/java', not found
build	Build release APK	2026-12-31T20:48:51.2791691Z Full recompilation is required because no incremental change information is available. This is usually caused by clean builds or changing compiler arguments.
build	Build release APK	2026-12-31T20:48:51.2793012Z file or directory '/home/runner/work/-1/-1/app/src/release/java', not found
build	Build release APK	2026-12-31T20:48:51.4789240Z /home/runner/work/-1/-1/app/src/main/java/com/masum/screenreader/MasumAccessibilityService.java:366: error: illegal line end in character literal
build	Build release APK	2026-12-31T20:48:51.5786092Z 1 error
build	Build release APK	2026-12-31T20:48:51.5798206Z > Task :app:compileReleaseJavaWithJavac FAILED
build	Build release APK	2026-12-31T20:48:51.5800480Z FAILURE: Build failed with an exception.
build	Build release APK	2026-12-31T20:48:51.5801250Z Execution failed for task ':app:compileReleaseJavaWithJavac'.
build	Build release APK	2026-12-31T20:48:51.5801713Z > Compilation failed; see the compiler output below.
build	Build release APK	2026-12-31T20:48:51.5802411Z   /home/runner/work/-1/-1/app/src/main/java/com/masum/screenreader/MasumAccessibilityService.java:366: error: illegal line end in character literal
build	Build release APK	2026-12-31T20:48:51.5803677Z   1 error
build	Build release APK	2026-12-31T20:48:51.5804356Z > Check your code and dependencies to fix the compilation error(s)
build	Build release APK	2026-12-31T20:48:51.5805709Z * Exception is:
build	Build release APK	2026-12-31T20:48:51.5806205Z org.gradle.api.tasks.TaskExecutionException: Execution failed for task ':app:compileReleaseJavaWithJavac'.
build	Build release APK	2026-12-31T20:48:51.5808085Z 	at org.gradle.internal.Try$Failure.ifSuccessfulOrElse(Try.java:288)
build	Build release APK	2026-12-31T20:48:51.5815572Z 	at org.gradle.api.internal.tasks.execution.CatchExceptionTaskExecuter.execute(CatchExceptionTaskExecuter.java:36)
build	Build release APK	2026-12-31T20:48:51.5857806Z 	at org.gradle.internal.concurrent.ExecutorPolicy$CatchAndRecordFailures.onExecute(ExecutorPolicy.java:64)
build	Build release APK	2026-12-31T20:48:51.5860213Z Caused by: org.gradle.api.internal.tasks.compile.CompilationFailedException: Compilation failed; see the compiler output below.
build	Build release APK	2026-12-31T20:48:51.5861619Z /home/runner/work/-1/-1/app/src/main/java/com/masum/screenreader/MasumAccessibilityService.java:366: error: illegal line end in character literal
build	Build release APK	2026-12-31T20:48:51.5863174Z 1 error
build	Build release APK	2026-12-31T20:48:51.5865907Z 	at org.gradle.api.internal.tasks.compile.NormalizingJavaCompiler.delegateAndHandleErrors(NormalizingJavaCompiler.java:98)
build	Build release APK	2026-12-31T20:48:51.6110387Z 	at org.gradle.internal.execution.steps.TimeoutStep.executeWithoutTimeout(TimeoutStep.java:75)
build	Build release APK	2026-12-31T20:48:51.6111040Z 	at org.gradle.internal.execution.steps.TimeoutStep.execute(TimeoutStep.java:55)
build	Build release APK	2026-12-31T20:48:51.6167676Z BUILD FAILED in 42s
build	Build release APK	2026-12-31T20:48:51.8552871Z ##[error]Process completed with exit code 1.
```

### Log tail
```text
build	Build release APK	2026-12-31T20:48:51.6101248Z 	at org.gradle.internal.execution.steps.ExecuteStep$1.call(ExecuteStep.java:61)
build	Build release APK	2026-12-31T20:48:51.6102055Z 	at org.gradle.internal.operations.DefaultBuildOperationRunner$CallableBuildOperationWorker.execute(DefaultBuildOperationRunner.java:209)
build	Build release APK	2026-12-31T20:48:51.6103051Z 	at org.gradle.internal.operations.DefaultBuildOperationRunner$CallableBuildOperationWorker.execute(DefaultBuildOperationRunner.java:204)
build	Build release APK	2026-12-31T20:48:51.6103972Z 	at org.gradle.internal.operations.DefaultBuildOperationRunner$2.execute(DefaultBuildOperationRunner.java:66)
build	Build release APK	2026-12-31T20:48:51.6104772Z 	at org.gradle.internal.operations.DefaultBuildOperationRunner$2.execute(DefaultBuildOperationRunner.java:59)
build	Build release APK	2026-12-31T20:48:51.6105599Z 	at org.gradle.internal.operations.DefaultBuildOperationRunner.execute(DefaultBuildOperationRunner.java:166)
build	Build release APK	2026-12-31T20:48:51.6106401Z 	at org.gradle.internal.operations.DefaultBuildOperationRunner.execute(DefaultBuildOperationRunner.java:59)
build	Build release APK	2026-12-31T20:48:51.6107219Z 	at org.gradle.internal.operations.DefaultBuildOperationRunner.call(DefaultBuildOperationRunner.java:53)
build	Build release APK	2026-12-31T20:48:51.6107966Z 	at org.gradle.internal.execution.steps.ExecuteStep.execute(ExecuteStep.java:61)
build	Build release APK	2026-12-31T20:48:51.6108993Z 	at org.gradle.internal.execution.steps.ExecuteStep.execute(ExecuteStep.java:47)
build	Build release APK	2026-12-31T20:48:51.6109641Z 	at org.gradle.internal.execution.steps.CancelExecutionStep.execute(CancelExecutionStep.java:42)
build	Build release APK	2026-12-31T20:48:51.6110387Z 	at org.gradle.internal.execution.steps.TimeoutStep.executeWithoutTimeout(TimeoutStep.java:75)
build	Build release APK	2026-12-31T20:48:51.6111040Z 	at org.gradle.internal.execution.steps.TimeoutStep.execute(TimeoutStep.java:55)
build	Build release APK	2026-12-31T20:48:51.6111781Z 	at org.gradle.internal.execution.steps.PreCreateOutputParentsStep.execute(PreCreateOutputParentsStep.java:51)
build	Build release APK	2026-12-31T20:48:51.6112596Z 	at org.gradle.internal.execution.steps.PreCreateOutputParentsStep.execute(PreCreateOutputParentsStep.java:29)
build	Build release APK	2026-12-31T20:48:51.6113467Z 	at org.gradle.internal.execution.steps.RemovePreviousOutputsStep.executeMutable(RemovePreviousOutputsStep.java:70)
build	Build release APK	2026-12-31T20:48:51.6114664Z 	at org.gradle.internal.execution.steps.RemovePreviousOutputsStep.executeMutable(RemovePreviousOutputsStep.java:40)
build	Build release APK	2026-12-31T20:48:51.6115441Z 	at org.gradle.internal.execution.steps.MutableStep.execute(MutableStep.java:25)
build	Build release APK	2026-12-31T20:48:51.6116152Z 	at org.gradle.internal.execution.steps.BroadcastChangingOutputsStep.execute(BroadcastChangingOutputsStep.java:62)
build	Build release APK	2026-12-31T20:48:51.6117034Z 	at org.gradle.internal.execution.steps.BroadcastChangingOutputsStep.execute(BroadcastChangingOutputsStep.java:27)
build	Build release APK	2026-12-31T20:48:51.6118173Z 	at org.gradle.internal.execution.steps.CaptureOutputsAfterExecutionStep.execute(CaptureOutputsAfterExecutionStep.java:69)
build	Build release APK	2026-12-31T20:48:51.6119210Z 	at org.gradle.internal.execution.steps.CaptureOutputsAfterExecutionStep.execute(CaptureOutputsAfterExecutionStep.java:46)
build	Build release APK	2026-12-31T20:48:51.6120102Z 	at org.gradle.internal.execution.steps.ResolveInputChangesStep.executeMutable(ResolveInputChangesStep.java:39)
build	Build release APK	2026-12-31T20:48:51.6121134Z 	at org.gradle.internal.execution.steps.ResolveInputChangesStep.executeMutable(ResolveInputChangesStep.java:28)
build	Build release APK	2026-12-31T20:48:51.6121865Z 	at org.gradle.internal.execution.steps.MutableStep.execute(MutableStep.java:25)
build	Build release APK	2026-12-31T20:48:51.6122569Z 	at org.gradle.internal.execution.steps.BuildCacheStep.executeWithoutCache(BuildCacheStep.java:192)
build	Build release APK	2026-12-31T20:48:51.6123305Z 	at org.gradle.internal.execution.steps.BuildCacheStep.lambda$execute$1(BuildCacheStep.java:76)
build	Build release APK	2026-12-31T20:48:51.6123932Z 	at org.gradle.internal.Either$Right.fold(Either.java:176)
build	Build release APK	2026-12-31T20:48:51.6124477Z 	at org.gradle.internal.execution.caching.CachingState.fold(CachingState.java:62)
build	Build release APK	2026-12-31T20:48:51.6125125Z 	at org.gradle.internal.execution.steps.BuildCacheStep.execute(BuildCacheStep.java:74)
build	Build release APK	2026-12-31T20:48:51.6125767Z 	at org.gradle.internal.execution.steps.BuildCacheStep.execute(BuildCacheStep.java:49)
build	Build release APK	2026-12-31T20:48:51.6126537Z 	at org.gradle.internal.execution.steps.StoreExecutionStateStep.execute(StoreExecutionStateStep.java:46)
build	Build release APK	2026-12-31T20:48:51.6127389Z 	at org.gradle.internal.execution.steps.StoreExecutionStateStep.execute(StoreExecutionStateStep.java:35)
build	Build release APK	2026-12-31T20:48:51.6128310Z 	at org.gradle.internal.execution.steps.SkipUpToDateStep.executeBecause(SkipUpToDateStep.java:75)
build	Build release APK	2026-12-31T20:48:51.6129093Z 	at org.gradle.internal.execution.steps.SkipUpToDateStep.lambda$execute$2(SkipUpToDateStep.java:53)
build	Build release APK	2026-12-31T20:48:51.6129811Z 	at org.gradle.internal.execution.steps.SkipUpToDateStep.execute(SkipUpToDateStep.java:53)
build	Build release APK	2026-12-31T20:48:51.6130548Z 	at org.gradle.internal.execution.steps.SkipUpToDateStep.execute(SkipUpToDateStep.java:35)
build	Build release APK	2026-12-31T20:48:51.6131438Z 	at org.gradle.internal.execution.steps.legacy.MarkSnapshottingInputsFinishedStep.execute(MarkSnapshottingInputsFinishedStep.java:37)
build	Build release APK	2026-12-31T20:48:51.6132471Z 	at org.gradle.internal.execution.steps.legacy.MarkSnapshottingInputsFinishedStep.execute(MarkSnapshottingInputsFinishedStep.java:27)
build	Build release APK	2026-12-31T20:48:51.6133561Z 	at org.gradle.internal.execution.steps.ResolveIncrementalCachingStateStep.executeDelegate(ResolveIncrementalCachingStateStep.java:49)
build	Build release APK	2026-12-31T20:48:51.6134597Z 	at org.gradle.internal.execution.steps.ResolveIncrementalCachingStateStep.executeDelegate(ResolveIncrementalCachingStateStep.java:27)
build	Build release APK	2026-12-31T20:48:51.6135595Z 	at org.gradle.internal.execution.steps.AbstractResolveCachingStateStep.execute(AbstractResolveCachingStateStep.java:71)
build	Build release APK	2026-12-31T20:48:51.6136507Z 	at org.gradle.internal.execution.steps.AbstractResolveCachingStateStep.execute(AbstractResolveCachingStateStep.java:39)
build	Build release APK	2026-12-31T20:48:51.6137348Z 	at org.gradle.internal.execution.steps.ResolveChangesStep.executeMutable(ResolveChangesStep.java:63)
build	Build release APK	2026-12-31T20:48:51.6138141Z 	at org.gradle.internal.execution.steps.ResolveChangesStep.executeMutable(ResolveChangesStep.java:34)
build	Build release APK	2026-12-31T20:48:51.6142163Z 	at org.gradle.internal.execution.steps.MutableStep.execute(MutableStep.java:25)
build	Build release APK	2026-12-31T20:48:51.6142799Z 	at org.gradle.internal.execution.steps.ValidateStep.execute(ValidateStep.java:64)
build	Build release APK	2026-12-31T20:48:51.6143429Z 	at org.gradle.internal.execution.steps.ValidateStep.execute(ValidateStep.java:42)
build	Build release APK	2026-12-31T20:48:51.6144267Z 	at org.gradle.internal.execution.steps.AbstractCaptureStateBeforeExecutionStep.execute(AbstractCaptureStateBeforeExecutionStep.java:77)
build	Build release APK	2026-12-31T20:48:51.6145353Z 	at org.gradle.internal.execution.steps.AbstractCaptureStateBeforeExecutionStep.execute(AbstractCaptureStateBeforeExecutionStep.java:46)
build	Build release APK	2026-12-31T20:48:51.6146550Z 	at org.gradle.internal.execution.steps.AbstractSkipEmptyWorkStep.executeWithNonEmptySources(AbstractSkipEmptyWorkStep.java:133)
build	Build release APK	2026-12-31T20:48:51.6147597Z 	at org.gradle.internal.execution.steps.AbstractSkipEmptyWorkStep.execute(AbstractSkipEmptyWorkStep.java:64)
build	Build release APK	2026-12-31T20:48:51.6148411Z 	at org.gradle.internal.execution.steps.AbstractSkipEmptyWorkStep.execute(AbstractSkipEmptyWorkStep.java:36)
build	Build release APK	2026-12-31T20:48:51.6149482Z 	at org.gradle.internal.execution.steps.legacy.MarkSnapshottingInputsStartedStep.execute(MarkSnapshottingInputsStartedStep.java:38)
build	Build release APK	2026-12-31T20:48:51.6150431Z 	at org.gradle.internal.execution.steps.LoadPreviousExecutionStateStep.execute(LoadPreviousExecutionStateStep.java:36)
build	Build release APK	2026-12-31T20:48:51.6151545Z 	at org.gradle.internal.execution.steps.LoadPreviousExecutionStateStep.execute(LoadPreviousExecutionStateStep.java:23)
build	Build release APK	2026-12-31T20:48:51.6152435Z 	at org.gradle.internal.execution.steps.HandleStaleOutputsStep.executeMutable(HandleStaleOutputsStep.java:77)
build	Build release APK	2026-12-31T20:48:51.6153290Z 	at org.gradle.internal.execution.steps.HandleStaleOutputsStep.executeMutable(HandleStaleOutputsStep.java:43)
build	Build release APK	2026-12-31T20:48:51.6153985Z 	at org.gradle.internal.execution.steps.MutableStep.execute(MutableStep.java:25)
build	Build release APK	2026-12-31T20:48:51.6154749Z 	at org.gradle.internal.execution.steps.AssignMutableWorkspaceStep.lambda$execute$0(AssignMutableWorkspaceStep.java:35)
build	Build release APK	2026-12-31T20:48:51.6155547Z 	at org.gradle.api.internal.tasks.execution.TaskExecution$4.withWorkspace(TaskExecution.java:305)
build	Build release APK	2026-12-31T20:48:51.6156350Z 	at org.gradle.internal.execution.steps.AssignMutableWorkspaceStep.execute(AssignMutableWorkspaceStep.java:31)
build	Build release APK	2026-12-31T20:48:51.6157188Z 	at org.gradle.internal.execution.steps.AssignMutableWorkspaceStep.execute(AssignMutableWorkspaceStep.java:22)
build	Build release APK	2026-12-31T20:48:51.6158098Z 	at org.gradle.internal.execution.steps.ChoosePipelineStep.execute(ChoosePipelineStep.java:40)
build	Build release APK	2026-12-31T20:48:51.6158799Z 	at org.gradle.internal.execution.steps.ChoosePipelineStep.execute(ChoosePipelineStep.java:23)
build	Build release APK	2026-12-31T20:48:51.6159707Z 	at org.gradle.internal.execution.steps.ExecuteWorkBuildOperationFiringStep.lambda$execute$2(ExecuteWorkBuildOperationFiringStep.java:67)
build	Build release APK	2026-12-31T20:48:51.6160727Z 	at org.gradle.internal.execution.steps.ExecuteWorkBuildOperationFiringStep.execute(ExecuteWorkBuildOperationFiringStep.java:67)
build	Build release APK	2026-12-31T20:48:51.6161738Z 	at org.gradle.internal.execution.steps.ExecuteWorkBuildOperationFiringStep.execute(ExecuteWorkBuildOperationFiringStep.java:39)
build	Build release APK	2026-12-31T20:48:51.6162553Z 	at org.gradle.internal.execution.steps.IdentityCacheStep.execute(IdentityCacheStep.java:46)
build	Build release APK	2026-12-31T20:48:51.6163258Z 	at org.gradle.internal.execution.steps.IdentityCacheStep.execute(IdentityCacheStep.java:34)
build	Build release APK	2026-12-31T20:48:51.6163913Z 	at org.gradle.internal.execution.steps.IdentifyStep.execute(IdentifyStep.java:44)
build	Build release APK	2026-12-31T20:48:51.6164546Z 	at org.gradle.internal.execution.steps.IdentifyStep.execute(IdentifyStep.java:31)
build	Build release APK	2026-12-31T20:48:51.6165219Z 	at org.gradle.internal.execution.impl.DefaultExecutionEngine$1.execute(DefaultExecutionEngine.java:68)
build	Build release APK	2026-12-31T20:48:51.6166096Z 	at org.gradle.api.internal.tasks.execution.ExecuteActionsTaskExecuter.executeIfValid(ExecuteActionsTaskExecuter.java:132)
build	Build release APK	2026-12-31T20:48:51.6166735Z 	... 30 more
build	Build release APK	2026-12-31T20:48:51.6166951Z 
build	Build release APK	2026-12-31T20:48:51.6167024Z 
build	Build release APK	2026-12-31T20:48:51.6167676Z BUILD FAILED in 42s
build	Build release APK	2026-12-31T20:48:51.6168193Z 13 actionable tasks: 13 executed
build	Build release APK	2026-12-31T20:48:51.8552871Z ##[error]Process completed with exit code 1.
```

## Recent Build APK runs
2026-12-31T20:47:46Z completed/failure febb3a4 #53035928870
2026-12-31T20:34:57Z completed/failure 684555a #53034278160
2026-12-31T20:34:07Z completed/cancelled d16f792 #53034168080
2026-12-31T20:33:26Z completed/cancelled ab67a23 #53034077730
2026-12-31T20:32:29Z completed/cancelled ce57734 #53033949474
