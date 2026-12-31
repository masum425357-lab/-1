# Build diagnostics

- checked (UTC): 2026-12-31T23:52:51Z
- latest commit: f7834e7 ci: status -> Building APK (gradle assembleRelease) [skip ci] (2026-12-31T23:52:38Z)
- latest build run: 53058081710 (3f16325e92669a4a7e0ca07f1a690bfe493d43fc)

## build-apk.yml state
state: active

## Latest build run jobs
job: build - completed/failure

## Latest build run steps
- build / Set up job: completed/success
- build / Run actions/checkout@v4: completed/success
- build / Apply Bengali TTS and focus fixes: completed/success
- build / Prefer Indian Bengali female voice: completed/success
- build / Announce item type and state: completed/success
- build / Recover missing button labels: completed/success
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
build	Build release APK	2026-12-31T23:52:24.8638902Z Caching disabled for MergeInstrumentationAnalysisTransform: /home/runner/.gradle/caches/modules-2/files-2.1/com.google.guava/failureaccess/1.0.2/c4a06a64e650562f30b7bf9aaec1bfed43aca12b/failureaccess-1.0.2.jar because:
build	Build release APK	2026-12-31T23:52:24.9560829Z Caching disabled for ExternalDependencyInstrumentingArtifactTransform: /home/runner/.gradle/caches/modules-2/files-2.1/com.google.guava/failureaccess/1.0.2/c4a06a64e650562f30b7bf9aaec1bfed43aca12b/failureaccess-1.0.2.jar because:
build	Build release APK	2026-12-31T23:52:33.9606697Z file or directory '/home/runner/work/-1/-1/app/src/main/kotlin', not found
build	Build release APK	2026-12-31T23:52:33.9636208Z file or directory '/home/runner/work/-1/-1/app/src/release/java', not found
build	Build release APK	2026-12-31T23:52:33.9666109Z file or directory '/home/runner/work/-1/-1/app/src/release/kotlin', not found
build	Build release APK	2026-12-31T23:52:33.9666585Z file or directory '/home/runner/work/-1/-1/app/src/release/java', not found
build	Build release APK	2026-12-31T23:52:33.9696208Z file or directory '/home/runner/work/-1/-1/app/src/main/kotlin', not found
build	Build release APK	2026-12-31T23:52:33.9698833Z file or directory '/home/runner/work/-1/-1/app/src/release/java', not found
build	Build release APK	2026-12-31T23:52:33.9726588Z file or directory '/home/runner/work/-1/-1/app/src/release/kotlin', not found
build	Build release APK	2026-12-31T23:52:33.9756085Z file or directory '/home/runner/work/-1/-1/app/src/release/java', not found
build	Build release APK	2026-12-31T23:52:35.9557171Z Full recompilation is required because no incremental change information is available. This is usually caused by clean builds or changing compiler arguments.
build	Build release APK	2026-12-31T23:52:35.9558453Z file or directory '/home/runner/work/-1/-1/app/src/release/java', not found
build	Build release APK	2026-12-31T23:52:36.4529360Z /home/runner/work/-1/-1/app/src/main/java/com/masum/screenreader/TalkBackSettledAccessibilityService.java:192: error: cannot find symbol
build	Build release APK	2026-12-31T23:52:36.4547422Z /home/runner/work/-1/-1/app/src/main/java/com/masum/screenreader/TalkBackSettledAccessibilityService.java:231: error: cannot find symbol
build	Build release APK	2026-12-31T23:52:36.4549318Z /home/runner/work/-1/-1/app/src/main/java/com/masum/screenreader/TalkBackSettledAccessibilityService.java:246: error: cannot find symbol
build	Build release APK	2026-12-31T23:52:36.4551586Z 3 errors
build	Build release APK	2026-12-31T23:52:36.5521665Z > Task :app:compileReleaseJavaWithJavac FAILED
build	Build release APK	2026-12-31T23:52:36.5542332Z FAILURE: Build failed with an exception.
build	Build release APK	2026-12-31T23:52:36.5542666Z Execution failed for task ':app:compileReleaseJavaWithJavac'.
build	Build release APK	2026-12-31T23:52:36.5542894Z > Compilation failed; see the compiler output below.
build	Build release APK	2026-12-31T23:52:36.5543524Z   /home/runner/work/-1/-1/app/src/main/java/com/masum/screenreader/TalkBackSettledAccessibilityService.java:192: error: cannot find symbol
build	Build release APK	2026-12-31T23:52:36.5576029Z   /home/runner/work/-1/-1/app/src/main/java/com/masum/screenreader/TalkBackSettledAccessibilityService.java:231: error: cannot find symbol
build	Build release APK	2026-12-31T23:52:36.5578153Z   /home/runner/work/-1/-1/app/src/main/java/com/masum/screenreader/TalkBackSettledAccessibilityService.java:246: error: cannot find symbol
build	Build release APK	2026-12-31T23:52:36.5580511Z   3 errors
build	Build release APK	2026-12-31T23:52:36.5581367Z > Check your code and dependencies to fix the compilation error(s)
build	Build release APK	2026-12-31T23:52:36.5582575Z * Exception is:
build	Build release APK	2026-12-31T23:52:36.5583290Z org.gradle.api.tasks.TaskExecutionException: Execution failed for task ':app:compileReleaseJavaWithJavac'.
build	Build release APK	2026-12-31T23:52:36.5584961Z 	at org.gradle.internal.Try$Failure.ifSuccessfulOrElse(Try.java:288)
build	Build release APK	2026-12-31T23:52:36.5599214Z 	at org.gradle.api.internal.tasks.execution.CatchExceptionTaskExecuter.execute(CatchExceptionTaskExecuter.java:36)
build	Build release APK	2026-12-31T23:52:36.5620020Z 	at org.gradle.internal.concurrent.ExecutorPolicy$CatchAndRecordFailures.onExecute(ExecutorPolicy.java:64)
build	Build release APK	2026-12-31T23:52:36.5621635Z Caused by: org.gradle.api.internal.tasks.compile.CompilationFailedException: Compilation failed; see the compiler output below.
build	Build release APK	2026-12-31T23:52:36.5622589Z /home/runner/work/-1/-1/app/src/main/java/com/masum/screenreader/TalkBackSettledAccessibilityService.java:192: error: cannot find symbol
build	Build release APK	2026-12-31T23:52:36.5625390Z /home/runner/work/-1/-1/app/src/main/java/com/masum/screenreader/TalkBackSettledAccessibilityService.java:231: error: cannot find symbol
build	Build release APK	2026-12-31T23:52:36.5628200Z /home/runner/work/-1/-1/app/src/main/java/com/masum/screenreader/TalkBackSettledAccessibilityService.java:246: error: cannot find symbol
build	Build release APK	2026-12-31T23:52:36.5631596Z 3 errors
build	Build release APK	2026-12-31T23:52:36.5633612Z 	at org.gradle.api.internal.tasks.compile.NormalizingJavaCompiler.delegateAndHandleErrors(NormalizingJavaCompiler.java:98)
build	Build release APK	2026-12-31T23:52:36.5686270Z 	at org.gradle.internal.execution.steps.TimeoutStep.executeWithoutTimeout(TimeoutStep.java:75)
build	Build release APK	2026-12-31T23:52:36.5686972Z 	at org.gradle.internal.execution.steps.TimeoutStep.execute(TimeoutStep.java:55)
build	Build release APK	2026-12-31T23:52:36.5742225Z BUILD FAILED in 36s
build	Build release APK	2026-12-31T23:52:36.7916728Z ##[error]Process completed with exit code 1.
```

## Last failed run analysis
- Failed run: #53058081710 (3f16325e92669a4a7e0ca07f1a690bfe493d43fc)
- Failed at: build / Build release APK

### Error lines
```text
build	Build release APK	2026-12-31T23:52:24.8638902Z Caching disabled for MergeInstrumentationAnalysisTransform: /home/runner/.gradle/caches/modules-2/files-2.1/com.google.guava/failureaccess/1.0.2/c4a06a64e650562f30b7bf9aaec1bfed43aca12b/failureaccess-1.0.2.jar because:
build	Build release APK	2026-12-31T23:52:24.9560829Z Caching disabled for ExternalDependencyInstrumentingArtifactTransform: /home/runner/.gradle/caches/modules-2/files-2.1/com.google.guava/failureaccess/1.0.2/c4a06a64e650562f30b7bf9aaec1bfed43aca12b/failureaccess-1.0.2.jar because:
build	Build release APK	2026-12-31T23:52:33.9606697Z file or directory '/home/runner/work/-1/-1/app/src/main/kotlin', not found
build	Build release APK	2026-12-31T23:52:33.9636208Z file or directory '/home/runner/work/-1/-1/app/src/release/java', not found
build	Build release APK	2026-12-31T23:52:33.9666109Z file or directory '/home/runner/work/-1/-1/app/src/release/kotlin', not found
build	Build release APK	2026-12-31T23:52:33.9666585Z file or directory '/home/runner/work/-1/-1/app/src/release/java', not found
build	Build release APK	2026-12-31T23:52:33.9696208Z file or directory '/home/runner/work/-1/-1/app/src/main/kotlin', not found
build	Build release APK	2026-12-31T23:52:33.9698833Z file or directory '/home/runner/work/-1/-1/app/src/release/java', not found
build	Build release APK	2026-12-31T23:52:33.9726588Z file or directory '/home/runner/work/-1/-1/app/src/release/kotlin', not found
build	Build release APK	2026-12-31T23:52:33.9756085Z file or directory '/home/runner/work/-1/-1/app/src/release/java', not found
build	Build release APK	2026-12-31T23:52:35.9557171Z Full recompilation is required because no incremental change information is available. This is usually caused by clean builds or changing compiler arguments.
build	Build release APK	2026-12-31T23:52:35.9558453Z file or directory '/home/runner/work/-1/-1/app/src/release/java', not found
build	Build release APK	2026-12-31T23:52:36.4529360Z /home/runner/work/-1/-1/app/src/main/java/com/masum/screenreader/TalkBackSettledAccessibilityService.java:192: error: cannot find symbol
build	Build release APK	2026-12-31T23:52:36.4547422Z /home/runner/work/-1/-1/app/src/main/java/com/masum/screenreader/TalkBackSettledAccessibilityService.java:231: error: cannot find symbol
build	Build release APK	2026-12-31T23:52:36.4549318Z /home/runner/work/-1/-1/app/src/main/java/com/masum/screenreader/TalkBackSettledAccessibilityService.java:246: error: cannot find symbol
build	Build release APK	2026-12-31T23:52:36.4551586Z 3 errors
build	Build release APK	2026-12-31T23:52:36.5521665Z > Task :app:compileReleaseJavaWithJavac FAILED
build	Build release APK	2026-12-31T23:52:36.5542332Z FAILURE: Build failed with an exception.
build	Build release APK	2026-12-31T23:52:36.5542666Z Execution failed for task ':app:compileReleaseJavaWithJavac'.
build	Build release APK	2026-12-31T23:52:36.5542894Z > Compilation failed; see the compiler output below.
build	Build release APK	2026-12-31T23:52:36.5543524Z   /home/runner/work/-1/-1/app/src/main/java/com/masum/screenreader/TalkBackSettledAccessibilityService.java:192: error: cannot find symbol
build	Build release APK	2026-12-31T23:52:36.5576029Z   /home/runner/work/-1/-1/app/src/main/java/com/masum/screenreader/TalkBackSettledAccessibilityService.java:231: error: cannot find symbol
build	Build release APK	2026-12-31T23:52:36.5578153Z   /home/runner/work/-1/-1/app/src/main/java/com/masum/screenreader/TalkBackSettledAccessibilityService.java:246: error: cannot find symbol
build	Build release APK	2026-12-31T23:52:36.5580511Z   3 errors
build	Build release APK	2026-12-31T23:52:36.5581367Z > Check your code and dependencies to fix the compilation error(s)
build	Build release APK	2026-12-31T23:52:36.5582575Z * Exception is:
build	Build release APK	2026-12-31T23:52:36.5583290Z org.gradle.api.tasks.TaskExecutionException: Execution failed for task ':app:compileReleaseJavaWithJavac'.
build	Build release APK	2026-12-31T23:52:36.5584961Z 	at org.gradle.internal.Try$Failure.ifSuccessfulOrElse(Try.java:288)
build	Build release APK	2026-12-31T23:52:36.5599214Z 	at org.gradle.api.internal.tasks.execution.CatchExceptionTaskExecuter.execute(CatchExceptionTaskExecuter.java:36)
build	Build release APK	2026-12-31T23:52:36.5620020Z 	at org.gradle.internal.concurrent.ExecutorPolicy$CatchAndRecordFailures.onExecute(ExecutorPolicy.java:64)
build	Build release APK	2026-12-31T23:52:36.5621635Z Caused by: org.gradle.api.internal.tasks.compile.CompilationFailedException: Compilation failed; see the compiler output below.
build	Build release APK	2026-12-31T23:52:36.5622589Z /home/runner/work/-1/-1/app/src/main/java/com/masum/screenreader/TalkBackSettledAccessibilityService.java:192: error: cannot find symbol
build	Build release APK	2026-12-31T23:52:36.5625390Z /home/runner/work/-1/-1/app/src/main/java/com/masum/screenreader/TalkBackSettledAccessibilityService.java:231: error: cannot find symbol
build	Build release APK	2026-12-31T23:52:36.5628200Z /home/runner/work/-1/-1/app/src/main/java/com/masum/screenreader/TalkBackSettledAccessibilityService.java:246: error: cannot find symbol
build	Build release APK	2026-12-31T23:52:36.5631596Z 3 errors
build	Build release APK	2026-12-31T23:52:36.5633612Z 	at org.gradle.api.internal.tasks.compile.NormalizingJavaCompiler.delegateAndHandleErrors(NormalizingJavaCompiler.java:98)
build	Build release APK	2026-12-31T23:52:36.5686270Z 	at org.gradle.internal.execution.steps.TimeoutStep.executeWithoutTimeout(TimeoutStep.java:75)
build	Build release APK	2026-12-31T23:52:36.5686972Z 	at org.gradle.internal.execution.steps.TimeoutStep.execute(TimeoutStep.java:55)
build	Build release APK	2026-12-31T23:52:36.5742225Z BUILD FAILED in 36s
build	Build release APK	2026-12-31T23:52:36.7916728Z ##[error]Process completed with exit code 1.
```

### Log tail
```text
build	Build release APK	2026-12-31T23:52:36.5677062Z 	at org.gradle.internal.execution.steps.ExecuteStep$1.call(ExecuteStep.java:61)
build	Build release APK	2026-12-31T23:52:36.5677913Z 	at org.gradle.internal.operations.DefaultBuildOperationRunner$CallableBuildOperationWorker.execute(DefaultBuildOperationRunner.java:209)
build	Build release APK	2026-12-31T23:52:36.5678964Z 	at org.gradle.internal.operations.DefaultBuildOperationRunner$CallableBuildOperationWorker.execute(DefaultBuildOperationRunner.java:204)
build	Build release APK	2026-12-31T23:52:36.5679900Z 	at org.gradle.internal.operations.DefaultBuildOperationRunner$2.execute(DefaultBuildOperationRunner.java:66)
build	Build release APK	2026-12-31T23:52:36.5680732Z 	at org.gradle.internal.operations.DefaultBuildOperationRunner$2.execute(DefaultBuildOperationRunner.java:59)
build	Build release APK	2026-12-31T23:52:36.5681601Z 	at org.gradle.internal.operations.DefaultBuildOperationRunner.execute(DefaultBuildOperationRunner.java:166)
build	Build release APK	2026-12-31T23:52:36.5682462Z 	at org.gradle.internal.operations.DefaultBuildOperationRunner.execute(DefaultBuildOperationRunner.java:59)
build	Build release APK	2026-12-31T23:52:36.5683295Z 	at org.gradle.internal.operations.DefaultBuildOperationRunner.call(DefaultBuildOperationRunner.java:53)
build	Build release APK	2026-12-31T23:52:36.5684021Z 	at org.gradle.internal.execution.steps.ExecuteStep.execute(ExecuteStep.java:61)
build	Build release APK	2026-12-31T23:52:36.5684656Z 	at org.gradle.internal.execution.steps.ExecuteStep.execute(ExecuteStep.java:47)
build	Build release APK	2026-12-31T23:52:36.5685406Z 	at org.gradle.internal.execution.steps.CancelExecutionStep.execute(CancelExecutionStep.java:42)
build	Build release APK	2026-12-31T23:52:36.5686270Z 	at org.gradle.internal.execution.steps.TimeoutStep.executeWithoutTimeout(TimeoutStep.java:75)
build	Build release APK	2026-12-31T23:52:36.5686972Z 	at org.gradle.internal.execution.steps.TimeoutStep.execute(TimeoutStep.java:55)
build	Build release APK	2026-12-31T23:52:36.5687735Z 	at org.gradle.internal.execution.steps.PreCreateOutputParentsStep.execute(PreCreateOutputParentsStep.java:51)
build	Build release APK	2026-12-31T23:52:36.5688766Z 	at org.gradle.internal.execution.steps.PreCreateOutputParentsStep.execute(PreCreateOutputParentsStep.java:29)
build	Build release APK	2026-12-31T23:52:36.5689654Z 	at org.gradle.internal.execution.steps.RemovePreviousOutputsStep.executeMutable(RemovePreviousOutputsStep.java:70)
build	Build release APK	2026-12-31T23:52:36.5690565Z 	at org.gradle.internal.execution.steps.RemovePreviousOutputsStep.executeMutable(RemovePreviousOutputsStep.java:40)
build	Build release APK	2026-12-31T23:52:36.5691342Z 	at org.gradle.internal.execution.steps.MutableStep.execute(MutableStep.java:25)
build	Build release APK	2026-12-31T23:52:36.5692108Z 	at org.gradle.internal.execution.steps.BroadcastChangingOutputsStep.execute(BroadcastChangingOutputsStep.java:62)
build	Build release APK	2026-12-31T23:52:36.5692999Z 	at org.gradle.internal.execution.steps.BroadcastChangingOutputsStep.execute(BroadcastChangingOutputsStep.java:27)
build	Build release APK	2026-12-31T23:52:36.5694014Z 	at org.gradle.internal.execution.steps.CaptureOutputsAfterExecutionStep.execute(CaptureOutputsAfterExecutionStep.java:69)
build	Build release APK	2026-12-31T23:52:36.5695133Z 	at org.gradle.internal.execution.steps.CaptureOutputsAfterExecutionStep.execute(CaptureOutputsAfterExecutionStep.java:46)
build	Build release APK	2026-12-31T23:52:36.5696139Z 	at org.gradle.internal.execution.steps.ResolveInputChangesStep.executeMutable(ResolveInputChangesStep.java:39)
build	Build release APK	2026-12-31T23:52:36.5697011Z 	at org.gradle.internal.execution.steps.ResolveInputChangesStep.executeMutable(ResolveInputChangesStep.java:28)
build	Build release APK	2026-12-31T23:52:36.5697766Z 	at org.gradle.internal.execution.steps.MutableStep.execute(MutableStep.java:25)
build	Build release APK	2026-12-31T23:52:36.5698473Z 	at org.gradle.internal.execution.steps.BuildCacheStep.executeWithoutCache(BuildCacheStep.java:192)
build	Build release APK	2026-12-31T23:52:36.5699241Z 	at org.gradle.internal.execution.steps.BuildCacheStep.lambda$execute$1(BuildCacheStep.java:76)
build	Build release APK	2026-12-31T23:52:36.5699864Z 	at org.gradle.internal.Either$Right.fold(Either.java:176)
build	Build release APK	2026-12-31T23:52:36.5700432Z 	at org.gradle.internal.execution.caching.CachingState.fold(CachingState.java:62)
build	Build release APK	2026-12-31T23:52:36.5701116Z 	at org.gradle.internal.execution.steps.BuildCacheStep.execute(BuildCacheStep.java:74)
build	Build release APK	2026-12-31T23:52:36.5701795Z 	at org.gradle.internal.execution.steps.BuildCacheStep.execute(BuildCacheStep.java:49)
build	Build release APK	2026-12-31T23:52:36.5702542Z 	at org.gradle.internal.execution.steps.StoreExecutionStateStep.execute(StoreExecutionStateStep.java:46)
build	Build release APK	2026-12-31T23:52:36.5703367Z 	at org.gradle.internal.execution.steps.StoreExecutionStateStep.execute(StoreExecutionStateStep.java:35)
build	Build release APK	2026-12-31T23:52:36.5704157Z 	at org.gradle.internal.execution.steps.SkipUpToDateStep.executeBecause(SkipUpToDateStep.java:75)
build	Build release APK	2026-12-31T23:52:36.5704917Z 	at org.gradle.internal.execution.steps.SkipUpToDateStep.lambda$execute$2(SkipUpToDateStep.java:53)
build	Build release APK	2026-12-31T23:52:36.5705652Z 	at org.gradle.internal.execution.steps.SkipUpToDateStep.execute(SkipUpToDateStep.java:53)
build	Build release APK	2026-12-31T23:52:36.5706603Z 	at org.gradle.internal.execution.steps.SkipUpToDateStep.execute(SkipUpToDateStep.java:35)
build	Build release APK	2026-12-31T23:52:36.5707496Z 	at org.gradle.internal.execution.steps.legacy.MarkSnapshottingInputsFinishedStep.execute(MarkSnapshottingInputsFinishedStep.java:37)
build	Build release APK	2026-12-31T23:52:36.5708534Z 	at org.gradle.internal.execution.steps.legacy.MarkSnapshottingInputsFinishedStep.execute(MarkSnapshottingInputsFinishedStep.java:27)
build	Build release APK	2026-12-31T23:52:36.5709606Z 	at org.gradle.internal.execution.steps.ResolveIncrementalCachingStateStep.executeDelegate(ResolveIncrementalCachingStateStep.java:49)
build	Build release APK	2026-12-31T23:52:36.5710640Z 	at org.gradle.internal.execution.steps.ResolveIncrementalCachingStateStep.executeDelegate(ResolveIncrementalCachingStateStep.java:27)
build	Build release APK	2026-12-31T23:52:36.5711635Z 	at org.gradle.internal.execution.steps.AbstractResolveCachingStateStep.execute(AbstractResolveCachingStateStep.java:71)
build	Build release APK	2026-12-31T23:52:36.5712576Z 	at org.gradle.internal.execution.steps.AbstractResolveCachingStateStep.execute(AbstractResolveCachingStateStep.java:39)
build	Build release APK	2026-12-31T23:52:36.5713441Z 	at org.gradle.internal.execution.steps.ResolveChangesStep.executeMutable(ResolveChangesStep.java:63)
build	Build release APK	2026-12-31T23:52:36.5714356Z 	at org.gradle.internal.execution.steps.ResolveChangesStep.executeMutable(ResolveChangesStep.java:34)
build	Build release APK	2026-12-31T23:52:36.5715072Z 	at org.gradle.internal.execution.steps.MutableStep.execute(MutableStep.java:25)
build	Build release APK	2026-12-31T23:52:36.5715840Z 	at org.gradle.internal.execution.steps.ValidateStep.execute(ValidateStep.java:64)
build	Build release APK	2026-12-31T23:52:36.5717176Z 	at org.gradle.internal.execution.steps.ValidateStep.execute(ValidateStep.java:42)
build	Build release APK	2026-12-31T23:52:36.5718101Z 	at org.gradle.internal.execution.steps.AbstractCaptureStateBeforeExecutionStep.execute(AbstractCaptureStateBeforeExecutionStep.java:77)
build	Build release APK	2026-12-31T23:52:36.5719188Z 	at org.gradle.internal.execution.steps.AbstractCaptureStateBeforeExecutionStep.execute(AbstractCaptureStateBeforeExecutionStep.java:46)
build	Build release APK	2026-12-31T23:52:36.5720241Z 	at org.gradle.internal.execution.steps.AbstractSkipEmptyWorkStep.executeWithNonEmptySources(AbstractSkipEmptyWorkStep.java:133)
build	Build release APK	2026-12-31T23:52:36.5721289Z 	at org.gradle.internal.execution.steps.AbstractSkipEmptyWorkStep.execute(AbstractSkipEmptyWorkStep.java:64)
build	Build release APK	2026-12-31T23:52:36.5722118Z 	at org.gradle.internal.execution.steps.AbstractSkipEmptyWorkStep.execute(AbstractSkipEmptyWorkStep.java:36)
build	Build release APK	2026-12-31T23:52:36.5723040Z 	at org.gradle.internal.execution.steps.legacy.MarkSnapshottingInputsStartedStep.execute(MarkSnapshottingInputsStartedStep.java:38)
build	Build release APK	2026-12-31T23:52:36.5724016Z 	at org.gradle.internal.execution.steps.LoadPreviousExecutionStateStep.execute(LoadPreviousExecutionStateStep.java:36)
build	Build release APK	2026-12-31T23:52:36.5724895Z 	at org.gradle.internal.execution.steps.LoadPreviousExecutionStateStep.execute(LoadPreviousExecutionStateStep.java:23)
build	Build release APK	2026-12-31T23:52:36.5725907Z 	at org.gradle.internal.execution.steps.HandleStaleOutputsStep.executeMutable(HandleStaleOutputsStep.java:77)
build	Build release APK	2026-12-31T23:52:36.5726770Z 	at org.gradle.internal.execution.steps.HandleStaleOutputsStep.executeMutable(HandleStaleOutputsStep.java:43)
build	Build release APK	2026-12-31T23:52:36.5728249Z 	at org.gradle.internal.execution.steps.MutableStep.execute(MutableStep.java:25)
build	Build release APK	2026-12-31T23:52:36.5729118Z 	at org.gradle.internal.execution.steps.AssignMutableWorkspaceStep.lambda$execute$0(AssignMutableWorkspaceStep.java:35)
build	Build release APK	2026-12-31T23:52:36.5729941Z 	at org.gradle.api.internal.tasks.execution.TaskExecution$4.withWorkspace(TaskExecution.java:305)
build	Build release APK	2026-12-31T23:52:36.5730752Z 	at org.gradle.internal.execution.steps.AssignMutableWorkspaceStep.execute(AssignMutableWorkspaceStep.java:31)
build	Build release APK	2026-12-31T23:52:36.5731610Z 	at org.gradle.internal.execution.steps.AssignMutableWorkspaceStep.execute(AssignMutableWorkspaceStep.java:22)
build	Build release APK	2026-12-31T23:52:36.5732410Z 	at org.gradle.internal.execution.steps.ChoosePipelineStep.execute(ChoosePipelineStep.java:40)
build	Build release APK	2026-12-31T23:52:36.5733152Z 	at org.gradle.internal.execution.steps.ChoosePipelineStep.execute(ChoosePipelineStep.java:23)
build	Build release APK	2026-12-31T23:52:36.5734075Z 	at org.gradle.internal.execution.steps.ExecuteWorkBuildOperationFiringStep.lambda$execute$2(ExecuteWorkBuildOperationFiringStep.java:67)
build	Build release APK	2026-12-31T23:52:36.5735123Z 	at org.gradle.internal.execution.steps.ExecuteWorkBuildOperationFiringStep.execute(ExecuteWorkBuildOperationFiringStep.java:67)
build	Build release APK	2026-12-31T23:52:36.5736266Z 	at org.gradle.internal.execution.steps.ExecuteWorkBuildOperationFiringStep.execute(ExecuteWorkBuildOperationFiringStep.java:39)
build	Build release APK	2026-12-31T23:52:36.5737157Z 	at org.gradle.internal.execution.steps.IdentityCacheStep.execute(IdentityCacheStep.java:46)
build	Build release APK	2026-12-31T23:52:36.5737895Z 	at org.gradle.internal.execution.steps.IdentityCacheStep.execute(IdentityCacheStep.java:34)
build	Build release APK	2026-12-31T23:52:36.5738583Z 	at org.gradle.internal.execution.steps.IdentifyStep.execute(IdentifyStep.java:44)
build	Build release APK	2026-12-31T23:52:36.5739229Z 	at org.gradle.internal.execution.steps.IdentifyStep.execute(IdentifyStep.java:31)
build	Build release APK	2026-12-31T23:52:36.5739947Z 	at org.gradle.internal.execution.impl.DefaultExecutionEngine$1.execute(DefaultExecutionEngine.java:68)
build	Build release APK	2026-12-31T23:52:36.5740816Z 	at org.gradle.api.internal.tasks.execution.ExecuteActionsTaskExecuter.executeIfValid(ExecuteActionsTaskExecuter.java:132)
build	Build release APK	2026-12-31T23:52:36.5741619Z 	... 30 more
build	Build release APK	2026-12-31T23:52:36.5741866Z 
build	Build release APK	2026-12-31T23:52:36.5742007Z 
build	Build release APK	2026-12-31T23:52:36.5742225Z BUILD FAILED in 36s
build	Build release APK	2026-12-31T23:52:36.5742565Z 13 actionable tasks: 13 executed
build	Build release APK	2026-12-31T23:52:36.7916728Z ##[error]Process completed with exit code 1.
```

## Recent Build APK runs
2026-12-31T23:51:43Z completed/failure 3f16325 #53058081710
2026-12-31T23:45:32Z completed/success 18d18e0 #53057404585
2026-12-31T23:28:48Z completed/success a8ce5c3 #53055532614
2026-12-31T23:23:20Z completed/success 4544ffa #53054933632
2026-12-31T23:08:53Z completed/success 2182356 #53053262595
