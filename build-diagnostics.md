# Build diagnostics

- checked (UTC): 2026-12-31T22:23:48Z
- latest commit: 767d2b2 ci: status -> Building APK (gradle assembleRelease) [skip ci] (2026-12-31T22:23:38Z)
- latest build run: 53047833703 (c1d25888f84d448bcf228bf38f78c942ffcb1630)

## build-apk.yml state
state: active

## Latest build run jobs
job: build - completed/failure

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
build	Build release APK	2026-12-31T22:23:18.2217701Z Downloading https://repo.maven.apache.org/maven2/com/google/errorprone/error_prone_annotations/2.28.0/error_prone_annotations-2.28.0.jar to /home/runner/.gradle/.tmp/gradle_download3432095598386237984bin
build	Build release APK	2026-12-31T22:23:18.2329476Z Downloading https://repo.maven.apache.org/maven2/com/google/guava/failureaccess/1.0.2/failureaccess-1.0.2.jar to /home/runner/.gradle/.tmp/gradle_download5155707007898401524bin
build	Build release APK	2026-12-31T22:23:19.6316132Z Caching disabled for InstrumentationAnalysisTransform: /home/runner/.gradle/caches/modules-2/files-2.1/com.google.errorprone/error_prone_annotations/2.28.0/59fc00087ce372de42e394d2c789295dff2d19f0/error_prone_annotations-2.28.0.jar because:
build	Build release APK	2026-12-31T22:23:19.7316396Z Caching disabled for InstrumentationAnalysisTransform: /home/runner/.gradle/caches/modules-2/files-2.1/com.google.guava/failureaccess/1.0.2/c4a06a64e650562f30b7bf9aaec1bfed43aca12b/failureaccess-1.0.2.jar because:
build	Build release APK	2026-12-31T22:23:24.4844179Z Caching disabled for MergeInstrumentationAnalysisTransform: /home/runner/.gradle/caches/modules-2/files-2.1/com.google.errorprone/error_prone_annotations/2.28.0/59fc00087ce372de42e394d2c789295dff2d19f0/error_prone_annotations-2.28.0.jar because:
build	Build release APK	2026-12-31T22:23:24.5038600Z Caching disabled for ExternalDependencyInstrumentingArtifactTransform: /home/runner/.gradle/caches/modules-2/files-2.1/com.google.errorprone/error_prone_annotations/2.28.0/59fc00087ce372de42e394d2c789295dff2d19f0/error_prone_annotations-2.28.0.jar because:
build	Build release APK	2026-12-31T22:23:24.6268436Z Caching disabled for MergeInstrumentationAnalysisTransform: /home/runner/.gradle/caches/modules-2/files-2.1/com.google.guava/failureaccess/1.0.2/c4a06a64e650562f30b7bf9aaec1bfed43aca12b/failureaccess-1.0.2.jar because:
build	Build release APK	2026-12-31T22:23:24.6291136Z Caching disabled for ExternalDependencyInstrumentingArtifactTransform: /home/runner/.gradle/caches/modules-2/files-2.1/com.google.guava/failureaccess/1.0.2/c4a06a64e650562f30b7bf9aaec1bfed43aca12b/failureaccess-1.0.2.jar because:
build	Build release APK	2026-12-31T22:23:35.4280856Z file or directory '/home/runner/work/-1/-1/app/src/main/kotlin', not found
build	Build release APK	2026-12-31T22:23:35.4281232Z file or directory '/home/runner/work/-1/-1/app/src/release/java', not found
build	Build release APK	2026-12-31T22:23:35.4281613Z file or directory '/home/runner/work/-1/-1/app/src/release/kotlin', not found
build	Build release APK	2026-12-31T22:23:35.4281977Z file or directory '/home/runner/work/-1/-1/app/src/release/java', not found
build	Build release APK	2026-12-31T22:23:35.4282491Z file or directory '/home/runner/work/-1/-1/app/src/main/kotlin', not found
build	Build release APK	2026-12-31T22:23:35.4283005Z file or directory '/home/runner/work/-1/-1/app/src/release/java', not found
build	Build release APK	2026-12-31T22:23:35.4283525Z file or directory '/home/runner/work/-1/-1/app/src/release/kotlin', not found
build	Build release APK	2026-12-31T22:23:35.4284049Z file or directory '/home/runner/work/-1/-1/app/src/release/java', not found
build	Build release APK	2026-12-31T22:23:37.4231634Z Full recompilation is required because no incremental change information is available. This is usually caused by clean builds or changing compiler arguments.
build	Build release APK	2026-12-31T22:23:37.4232755Z file or directory '/home/runner/work/-1/-1/app/src/release/java', not found
build	Build release APK	2026-12-31T22:23:37.6218952Z /home/runner/work/-1/-1/app/src/main/java/com/masum/screenreader/MasumAccessibilityService.java:365: error: illegal line end in character literal
build	Build release APK	2026-12-31T22:23:37.7228045Z 1 error
build	Build release APK	2026-12-31T22:23:37.7228964Z > Task :app:compileReleaseJavaWithJavac FAILED
build	Build release APK	2026-12-31T22:23:37.7231157Z FAILURE: Build failed with an exception.
build	Build release APK	2026-12-31T22:23:37.7232041Z Execution failed for task ':app:compileReleaseJavaWithJavac'.
build	Build release APK	2026-12-31T22:23:37.7232555Z > Compilation failed; see the compiler output below.
build	Build release APK	2026-12-31T22:23:37.7233377Z   /home/runner/work/-1/-1/app/src/main/java/com/masum/screenreader/MasumAccessibilityService.java:365: error: illegal line end in character literal
build	Build release APK	2026-12-31T22:23:37.7235860Z   1 error
build	Build release APK	2026-12-31T22:23:37.7236701Z > Check your code and dependencies to fix the compilation error(s)
build	Build release APK	2026-12-31T22:23:37.7238196Z * Exception is:
build	Build release APK	2026-12-31T22:23:37.7238793Z org.gradle.api.tasks.TaskExecutionException: Execution failed for task ':app:compileReleaseJavaWithJavac'.
build	Build release APK	2026-12-31T22:23:37.7245471Z 	at org.gradle.internal.Try$Failure.ifSuccessfulOrElse(Try.java:288)
build	Build release APK	2026-12-31T22:23:37.7254370Z 	at org.gradle.api.internal.tasks.execution.CatchExceptionTaskExecuter.execute(CatchExceptionTaskExecuter.java:36)
build	Build release APK	2026-12-31T22:23:37.7279607Z 	at org.gradle.internal.concurrent.ExecutorPolicy$CatchAndRecordFailures.onExecute(ExecutorPolicy.java:64)
build	Build release APK	2026-12-31T22:23:37.7281808Z Caused by: org.gradle.api.internal.tasks.compile.CompilationFailedException: Compilation failed; see the compiler output below.
build	Build release APK	2026-12-31T22:23:37.7282992Z /home/runner/work/-1/-1/app/src/main/java/com/masum/screenreader/MasumAccessibilityService.java:365: error: illegal line end in character literal
build	Build release APK	2026-12-31T22:23:37.7284605Z 1 error
build	Build release APK	2026-12-31T22:23:37.7287044Z 	at org.gradle.api.internal.tasks.compile.NormalizingJavaCompiler.delegateAndHandleErrors(NormalizingJavaCompiler.java:98)
build	Build release APK	2026-12-31T22:23:37.7351917Z 	at org.gradle.internal.execution.steps.TimeoutStep.executeWithoutTimeout(TimeoutStep.java:75)
build	Build release APK	2026-12-31T22:23:37.7352710Z 	at org.gradle.internal.execution.steps.TimeoutStep.execute(TimeoutStep.java:55)
build	Build release APK	2026-12-31T22:23:37.7414618Z BUILD FAILED in 41s
build	Build release APK	2026-12-31T22:23:37.9483711Z ##[error]Process completed with exit code 1.
```

## Last failed run analysis
- Failed run: #53047833703 (c1d25888f84d448bcf228bf38f78c942ffcb1630)
- Failed at: build / Build release APK

### Error lines
```text
build	Build release APK	2026-12-31T22:23:18.2217701Z Downloading https://repo.maven.apache.org/maven2/com/google/errorprone/error_prone_annotations/2.28.0/error_prone_annotations-2.28.0.jar to /home/runner/.gradle/.tmp/gradle_download3432095598386237984bin
build	Build release APK	2026-12-31T22:23:18.2329476Z Downloading https://repo.maven.apache.org/maven2/com/google/guava/failureaccess/1.0.2/failureaccess-1.0.2.jar to /home/runner/.gradle/.tmp/gradle_download5155707007898401524bin
build	Build release APK	2026-12-31T22:23:19.6316132Z Caching disabled for InstrumentationAnalysisTransform: /home/runner/.gradle/caches/modules-2/files-2.1/com.google.errorprone/error_prone_annotations/2.28.0/59fc00087ce372de42e394d2c789295dff2d19f0/error_prone_annotations-2.28.0.jar because:
build	Build release APK	2026-12-31T22:23:19.7316396Z Caching disabled for InstrumentationAnalysisTransform: /home/runner/.gradle/caches/modules-2/files-2.1/com.google.guava/failureaccess/1.0.2/c4a06a64e650562f30b7bf9aaec1bfed43aca12b/failureaccess-1.0.2.jar because:
build	Build release APK	2026-12-31T22:23:24.4844179Z Caching disabled for MergeInstrumentationAnalysisTransform: /home/runner/.gradle/caches/modules-2/files-2.1/com.google.errorprone/error_prone_annotations/2.28.0/59fc00087ce372de42e394d2c789295dff2d19f0/error_prone_annotations-2.28.0.jar because:
build	Build release APK	2026-12-31T22:23:24.5038600Z Caching disabled for ExternalDependencyInstrumentingArtifactTransform: /home/runner/.gradle/caches/modules-2/files-2.1/com.google.errorprone/error_prone_annotations/2.28.0/59fc00087ce372de42e394d2c789295dff2d19f0/error_prone_annotations-2.28.0.jar because:
build	Build release APK	2026-12-31T22:23:24.6268436Z Caching disabled for MergeInstrumentationAnalysisTransform: /home/runner/.gradle/caches/modules-2/files-2.1/com.google.guava/failureaccess/1.0.2/c4a06a64e650562f30b7bf9aaec1bfed43aca12b/failureaccess-1.0.2.jar because:
build	Build release APK	2026-12-31T22:23:24.6291136Z Caching disabled for ExternalDependencyInstrumentingArtifactTransform: /home/runner/.gradle/caches/modules-2/files-2.1/com.google.guava/failureaccess/1.0.2/c4a06a64e650562f30b7bf9aaec1bfed43aca12b/failureaccess-1.0.2.jar because:
build	Build release APK	2026-12-31T22:23:35.4280856Z file or directory '/home/runner/work/-1/-1/app/src/main/kotlin', not found
build	Build release APK	2026-12-31T22:23:35.4281232Z file or directory '/home/runner/work/-1/-1/app/src/release/java', not found
build	Build release APK	2026-12-31T22:23:35.4281613Z file or directory '/home/runner/work/-1/-1/app/src/release/kotlin', not found
build	Build release APK	2026-12-31T22:23:35.4281977Z file or directory '/home/runner/work/-1/-1/app/src/release/java', not found
build	Build release APK	2026-12-31T22:23:35.4282491Z file or directory '/home/runner/work/-1/-1/app/src/main/kotlin', not found
build	Build release APK	2026-12-31T22:23:35.4283005Z file or directory '/home/runner/work/-1/-1/app/src/release/java', not found
build	Build release APK	2026-12-31T22:23:35.4283525Z file or directory '/home/runner/work/-1/-1/app/src/release/kotlin', not found
build	Build release APK	2026-12-31T22:23:35.4284049Z file or directory '/home/runner/work/-1/-1/app/src/release/java', not found
build	Build release APK	2026-12-31T22:23:37.4231634Z Full recompilation is required because no incremental change information is available. This is usually caused by clean builds or changing compiler arguments.
build	Build release APK	2026-12-31T22:23:37.4232755Z file or directory '/home/runner/work/-1/-1/app/src/release/java', not found
build	Build release APK	2026-12-31T22:23:37.6218952Z /home/runner/work/-1/-1/app/src/main/java/com/masum/screenreader/MasumAccessibilityService.java:365: error: illegal line end in character literal
build	Build release APK	2026-12-31T22:23:37.7228045Z 1 error
build	Build release APK	2026-12-31T22:23:37.7228964Z > Task :app:compileReleaseJavaWithJavac FAILED
build	Build release APK	2026-12-31T22:23:37.7231157Z FAILURE: Build failed with an exception.
build	Build release APK	2026-12-31T22:23:37.7232041Z Execution failed for task ':app:compileReleaseJavaWithJavac'.
build	Build release APK	2026-12-31T22:23:37.7232555Z > Compilation failed; see the compiler output below.
build	Build release APK	2026-12-31T22:23:37.7233377Z   /home/runner/work/-1/-1/app/src/main/java/com/masum/screenreader/MasumAccessibilityService.java:365: error: illegal line end in character literal
build	Build release APK	2026-12-31T22:23:37.7235860Z   1 error
build	Build release APK	2026-12-31T22:23:37.7236701Z > Check your code and dependencies to fix the compilation error(s)
build	Build release APK	2026-12-31T22:23:37.7238196Z * Exception is:
build	Build release APK	2026-12-31T22:23:37.7238793Z org.gradle.api.tasks.TaskExecutionException: Execution failed for task ':app:compileReleaseJavaWithJavac'.
build	Build release APK	2026-12-31T22:23:37.7245471Z 	at org.gradle.internal.Try$Failure.ifSuccessfulOrElse(Try.java:288)
build	Build release APK	2026-12-31T22:23:37.7254370Z 	at org.gradle.api.internal.tasks.execution.CatchExceptionTaskExecuter.execute(CatchExceptionTaskExecuter.java:36)
build	Build release APK	2026-12-31T22:23:37.7279607Z 	at org.gradle.internal.concurrent.ExecutorPolicy$CatchAndRecordFailures.onExecute(ExecutorPolicy.java:64)
build	Build release APK	2026-12-31T22:23:37.7281808Z Caused by: org.gradle.api.internal.tasks.compile.CompilationFailedException: Compilation failed; see the compiler output below.
build	Build release APK	2026-12-31T22:23:37.7282992Z /home/runner/work/-1/-1/app/src/main/java/com/masum/screenreader/MasumAccessibilityService.java:365: error: illegal line end in character literal
build	Build release APK	2026-12-31T22:23:37.7284605Z 1 error
build	Build release APK	2026-12-31T22:23:37.7287044Z 	at org.gradle.api.internal.tasks.compile.NormalizingJavaCompiler.delegateAndHandleErrors(NormalizingJavaCompiler.java:98)
build	Build release APK	2026-12-31T22:23:37.7351917Z 	at org.gradle.internal.execution.steps.TimeoutStep.executeWithoutTimeout(TimeoutStep.java:75)
build	Build release APK	2026-12-31T22:23:37.7352710Z 	at org.gradle.internal.execution.steps.TimeoutStep.execute(TimeoutStep.java:55)
build	Build release APK	2026-12-31T22:23:37.7414618Z BUILD FAILED in 41s
build	Build release APK	2026-12-31T22:23:37.9483711Z ##[error]Process completed with exit code 1.
```

### Log tail
```text
build	Build release APK	2026-12-31T22:23:37.7341180Z 	at org.gradle.internal.execution.steps.ExecuteStep$1.call(ExecuteStep.java:61)
build	Build release APK	2026-12-31T22:23:37.7342123Z 	at org.gradle.internal.operations.DefaultBuildOperationRunner$CallableBuildOperationWorker.execute(DefaultBuildOperationRunner.java:209)
build	Build release APK	2026-12-31T22:23:37.7343386Z 	at org.gradle.internal.operations.DefaultBuildOperationRunner$CallableBuildOperationWorker.execute(DefaultBuildOperationRunner.java:204)
build	Build release APK	2026-12-31T22:23:37.7344499Z 	at org.gradle.internal.operations.DefaultBuildOperationRunner$2.execute(DefaultBuildOperationRunner.java:66)
build	Build release APK	2026-12-31T22:23:37.7345520Z 	at org.gradle.internal.operations.DefaultBuildOperationRunner$2.execute(DefaultBuildOperationRunner.java:59)
build	Build release APK	2026-12-31T22:23:37.7346558Z 	at org.gradle.internal.operations.DefaultBuildOperationRunner.execute(DefaultBuildOperationRunner.java:166)
build	Build release APK	2026-12-31T22:23:37.7347725Z 	at org.gradle.internal.operations.DefaultBuildOperationRunner.execute(DefaultBuildOperationRunner.java:59)
build	Build release APK	2026-12-31T22:23:37.7348624Z 	at org.gradle.internal.operations.DefaultBuildOperationRunner.call(DefaultBuildOperationRunner.java:53)
build	Build release APK	2026-12-31T22:23:37.7349394Z 	at org.gradle.internal.execution.steps.ExecuteStep.execute(ExecuteStep.java:61)
build	Build release APK	2026-12-31T22:23:37.7350128Z 	at org.gradle.internal.execution.steps.ExecuteStep.execute(ExecuteStep.java:47)
build	Build release APK	2026-12-31T22:23:37.7351063Z 	at org.gradle.internal.execution.steps.CancelExecutionStep.execute(CancelExecutionStep.java:42)
build	Build release APK	2026-12-31T22:23:37.7351917Z 	at org.gradle.internal.execution.steps.TimeoutStep.executeWithoutTimeout(TimeoutStep.java:75)
build	Build release APK	2026-12-31T22:23:37.7352710Z 	at org.gradle.internal.execution.steps.TimeoutStep.execute(TimeoutStep.java:55)
build	Build release APK	2026-12-31T22:23:37.7353595Z 	at org.gradle.internal.execution.steps.PreCreateOutputParentsStep.execute(PreCreateOutputParentsStep.java:51)
build	Build release APK	2026-12-31T22:23:37.7354530Z 	at org.gradle.internal.execution.steps.PreCreateOutputParentsStep.execute(PreCreateOutputParentsStep.java:29)
build	Build release APK	2026-12-31T22:23:37.7355728Z 	at org.gradle.internal.execution.steps.RemovePreviousOutputsStep.executeMutable(RemovePreviousOutputsStep.java:70)
build	Build release APK	2026-12-31T22:23:37.7356782Z 	at org.gradle.internal.execution.steps.RemovePreviousOutputsStep.executeMutable(RemovePreviousOutputsStep.java:40)
build	Build release APK	2026-12-31T22:23:37.7357875Z 	at org.gradle.internal.execution.steps.MutableStep.execute(MutableStep.java:25)
build	Build release APK	2026-12-31T22:23:37.7358738Z 	at org.gradle.internal.execution.steps.BroadcastChangingOutputsStep.execute(BroadcastChangingOutputsStep.java:62)
build	Build release APK	2026-12-31T22:23:37.7359851Z 	at org.gradle.internal.execution.steps.BroadcastChangingOutputsStep.execute(BroadcastChangingOutputsStep.java:27)
build	Build release APK	2026-12-31T22:23:37.7360999Z 	at org.gradle.internal.execution.steps.CaptureOutputsAfterExecutionStep.execute(CaptureOutputsAfterExecutionStep.java:69)
build	Build release APK	2026-12-31T22:23:37.7362095Z 	at org.gradle.internal.execution.steps.CaptureOutputsAfterExecutionStep.execute(CaptureOutputsAfterExecutionStep.java:46)
build	Build release APK	2026-12-31T22:23:37.7363132Z 	at org.gradle.internal.execution.steps.ResolveInputChangesStep.executeMutable(ResolveInputChangesStep.java:39)
build	Build release APK	2026-12-31T22:23:37.7364111Z 	at org.gradle.internal.execution.steps.ResolveInputChangesStep.executeMutable(ResolveInputChangesStep.java:28)
build	Build release APK	2026-12-31T22:23:37.7364993Z 	at org.gradle.internal.execution.steps.MutableStep.execute(MutableStep.java:25)
build	Build release APK	2026-12-31T22:23:37.7365757Z 	at org.gradle.internal.execution.steps.BuildCacheStep.executeWithoutCache(BuildCacheStep.java:192)
build	Build release APK	2026-12-31T22:23:37.7366642Z 	at org.gradle.internal.execution.steps.BuildCacheStep.lambda$execute$1(BuildCacheStep.java:76)
build	Build release APK	2026-12-31T22:23:37.7367456Z 	at org.gradle.internal.Either$Right.fold(Either.java:176)
build	Build release APK	2026-12-31T22:23:37.7368095Z 	at org.gradle.internal.execution.caching.CachingState.fold(CachingState.java:62)
build	Build release APK	2026-12-31T22:23:37.7368790Z 	at org.gradle.internal.execution.steps.BuildCacheStep.execute(BuildCacheStep.java:74)
build	Build release APK	2026-12-31T22:23:37.7369482Z 	at org.gradle.internal.execution.steps.BuildCacheStep.execute(BuildCacheStep.java:49)
build	Build release APK	2026-12-31T22:23:37.7370249Z 	at org.gradle.internal.execution.steps.StoreExecutionStateStep.execute(StoreExecutionStateStep.java:46)
build	Build release APK	2026-12-31T22:23:37.7371057Z 	at org.gradle.internal.execution.steps.StoreExecutionStateStep.execute(StoreExecutionStateStep.java:35)
build	Build release APK	2026-12-31T22:23:37.7371942Z 	at org.gradle.internal.execution.steps.SkipUpToDateStep.executeBecause(SkipUpToDateStep.java:75)
build	Build release APK	2026-12-31T22:23:37.7372785Z 	at org.gradle.internal.execution.steps.SkipUpToDateStep.lambda$execute$2(SkipUpToDateStep.java:53)
build	Build release APK	2026-12-31T22:23:37.7373579Z 	at org.gradle.internal.execution.steps.SkipUpToDateStep.execute(SkipUpToDateStep.java:53)
build	Build release APK	2026-12-31T22:23:37.7374323Z 	at org.gradle.internal.execution.steps.SkipUpToDateStep.execute(SkipUpToDateStep.java:35)
build	Build release APK	2026-12-31T22:23:37.7375324Z 	at org.gradle.internal.execution.steps.legacy.MarkSnapshottingInputsFinishedStep.execute(MarkSnapshottingInputsFinishedStep.java:37)
build	Build release APK	2026-12-31T22:23:37.7376526Z 	at org.gradle.internal.execution.steps.legacy.MarkSnapshottingInputsFinishedStep.execute(MarkSnapshottingInputsFinishedStep.java:27)
build	Build release APK	2026-12-31T22:23:37.7377934Z 	at org.gradle.internal.execution.steps.ResolveIncrementalCachingStateStep.executeDelegate(ResolveIncrementalCachingStateStep.java:49)
build	Build release APK	2026-12-31T22:23:37.7379158Z 	at org.gradle.internal.execution.steps.ResolveIncrementalCachingStateStep.executeDelegate(ResolveIncrementalCachingStateStep.java:27)
build	Build release APK	2026-12-31T22:23:37.7380302Z 	at org.gradle.internal.execution.steps.AbstractResolveCachingStateStep.execute(AbstractResolveCachingStateStep.java:71)
build	Build release APK	2026-12-31T22:23:37.7381420Z 	at org.gradle.internal.execution.steps.AbstractResolveCachingStateStep.execute(AbstractResolveCachingStateStep.java:39)
build	Build release APK	2026-12-31T22:23:37.7382761Z 	at org.gradle.internal.execution.steps.ResolveChangesStep.executeMutable(ResolveChangesStep.java:63)
build	Build release APK	2026-12-31T22:23:37.7383651Z 	at org.gradle.internal.execution.steps.ResolveChangesStep.executeMutable(ResolveChangesStep.java:34)
build	Build release APK	2026-12-31T22:23:37.7384717Z 	at org.gradle.internal.execution.steps.MutableStep.execute(MutableStep.java:25)
build	Build release APK	2026-12-31T22:23:37.7385525Z 	at org.gradle.internal.execution.steps.ValidateStep.execute(ValidateStep.java:64)
build	Build release APK	2026-12-31T22:23:37.7386266Z 	at org.gradle.internal.execution.steps.ValidateStep.execute(ValidateStep.java:42)
build	Build release APK	2026-12-31T22:23:37.7387450Z 	at org.gradle.internal.execution.steps.AbstractCaptureStateBeforeExecutionStep.execute(AbstractCaptureStateBeforeExecutionStep.java:77)
build	Build release APK	2026-12-31T22:23:37.7388926Z 	at org.gradle.internal.execution.steps.AbstractCaptureStateBeforeExecutionStep.execute(AbstractCaptureStateBeforeExecutionStep.java:46)
build	Build release APK	2026-12-31T22:23:37.7390254Z 	at org.gradle.internal.execution.steps.AbstractSkipEmptyWorkStep.executeWithNonEmptySources(AbstractSkipEmptyWorkStep.java:133)
build	Build release APK	2026-12-31T22:23:37.7391561Z 	at org.gradle.internal.execution.steps.AbstractSkipEmptyWorkStep.execute(AbstractSkipEmptyWorkStep.java:64)
build	Build release APK	2026-12-31T22:23:37.7392596Z 	at org.gradle.internal.execution.steps.AbstractSkipEmptyWorkStep.execute(AbstractSkipEmptyWorkStep.java:36)
build	Build release APK	2026-12-31T22:23:37.7393804Z 	at org.gradle.internal.execution.steps.legacy.MarkSnapshottingInputsStartedStep.execute(MarkSnapshottingInputsStartedStep.java:38)
build	Build release APK	2026-12-31T22:23:37.7395038Z 	at org.gradle.internal.execution.steps.LoadPreviousExecutionStateStep.execute(LoadPreviousExecutionStateStep.java:36)
build	Build release APK	2026-12-31T22:23:37.7396211Z 	at org.gradle.internal.execution.steps.LoadPreviousExecutionStateStep.execute(LoadPreviousExecutionStateStep.java:23)
build	Build release APK	2026-12-31T22:23:37.7397451Z 	at org.gradle.internal.execution.steps.HandleStaleOutputsStep.executeMutable(HandleStaleOutputsStep.java:77)
build	Build release APK	2026-12-31T22:23:37.7398400Z 	at org.gradle.internal.execution.steps.HandleStaleOutputsStep.executeMutable(HandleStaleOutputsStep.java:43)
build	Build release APK	2026-12-31T22:23:37.7399161Z 	at org.gradle.internal.execution.steps.MutableStep.execute(MutableStep.java:25)
build	Build release APK	2026-12-31T22:23:37.7399938Z 	at org.gradle.internal.execution.steps.AssignMutableWorkspaceStep.lambda$execute$0(AssignMutableWorkspaceStep.java:35)
build	Build release APK	2026-12-31T22:23:37.7400838Z 	at org.gradle.api.internal.tasks.execution.TaskExecution$4.withWorkspace(TaskExecution.java:305)
build	Build release APK	2026-12-31T22:23:37.7401729Z 	at org.gradle.internal.execution.steps.AssignMutableWorkspaceStep.execute(AssignMutableWorkspaceStep.java:31)
build	Build release APK	2026-12-31T22:23:37.7402673Z 	at org.gradle.internal.execution.steps.AssignMutableWorkspaceStep.execute(AssignMutableWorkspaceStep.java:22)
build	Build release APK	2026-12-31T22:23:37.7403607Z 	at org.gradle.internal.execution.steps.ChoosePipelineStep.execute(ChoosePipelineStep.java:40)
build	Build release APK	2026-12-31T22:23:37.7404401Z 	at org.gradle.internal.execution.steps.ChoosePipelineStep.execute(ChoosePipelineStep.java:23)
build	Build release APK	2026-12-31T22:23:37.7405408Z 	at org.gradle.internal.execution.steps.ExecuteWorkBuildOperationFiringStep.lambda$execute$2(ExecuteWorkBuildOperationFiringStep.java:67)
build	Build release APK	2026-12-31T22:23:37.7406691Z 	at org.gradle.internal.execution.steps.ExecuteWorkBuildOperationFiringStep.execute(ExecuteWorkBuildOperationFiringStep.java:67)
build	Build release APK	2026-12-31T22:23:37.7408089Z 	at org.gradle.internal.execution.steps.ExecuteWorkBuildOperationFiringStep.execute(ExecuteWorkBuildOperationFiringStep.java:39)
build	Build release APK	2026-12-31T22:23:37.7409130Z 	at org.gradle.internal.execution.steps.IdentityCacheStep.execute(IdentityCacheStep.java:46)
build	Build release APK	2026-12-31T22:23:37.7409935Z 	at org.gradle.internal.execution.steps.IdentityCacheStep.execute(IdentityCacheStep.java:34)
build	Build release APK	2026-12-31T22:23:37.7410785Z 	at org.gradle.internal.execution.steps.IdentifyStep.execute(IdentifyStep.java:44)
build	Build release APK	2026-12-31T22:23:37.7411449Z 	at org.gradle.internal.execution.steps.IdentifyStep.execute(IdentifyStep.java:31)
build	Build release APK	2026-12-31T22:23:37.7412258Z 	at org.gradle.internal.execution.impl.DefaultExecutionEngine$1.execute(DefaultExecutionEngine.java:68)
build	Build release APK	2026-12-31T22:23:37.7413236Z 	at org.gradle.api.internal.tasks.execution.ExecuteActionsTaskExecuter.executeIfValid(ExecuteActionsTaskExecuter.java:132)
build	Build release APK	2026-12-31T22:23:37.7413959Z 	... 30 more
build	Build release APK	2026-12-31T22:23:37.7414161Z 
build	Build release APK	2026-12-31T22:23:37.7414254Z 
build	Build release APK	2026-12-31T22:23:37.7414618Z BUILD FAILED in 41s
build	Build release APK	2026-12-31T22:23:37.7414947Z 13 actionable tasks: 13 executed
build	Build release APK	2026-12-31T22:23:37.9483711Z ##[error]Process completed with exit code 1.
```

## Recent Build APK runs
2026-12-31T22:22:27Z completed/failure c1d2588 #53047833703
2026-12-31T22:20:34Z completed/cancelled f4332e8 #53047599486
2026-12-31T20:51:32Z completed/success 05dc52f #53036409246
2026-12-31T20:47:46Z completed/failure febb3a4 #53035928870
2026-12-31T20:34:57Z completed/failure 684555a #53034278160
