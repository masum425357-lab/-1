# Build diagnostics

- checked (UTC): 2026-12-31T20:37:15Z
- latest commit: a946c95 ci: update build diagnostics [skip ci] (2026-12-31T20:35:31Z)
- latest build run: 53034278160 (684555a444623934d81db1853dc11306646d24c3)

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
- build / Post Install Gradle: completed/success
- build / Post Install Java 17: completed/success
- build / Post Run actions/checkout@v4: completed/success
- build / Complete job: completed/success

## Where and why it is stuck
- Diagnosis: **BUILD FAILED**
- Failed at: build / Build release APK
- Error lines:
```text
build	Build release APK	2026-12-31T20:35:49.2088578Z error: failed to push some refs to 'https://github.com/masum425357-lab/-1'
build	Build release APK	2026-12-31T20:35:51.7196618Z error: failed to push some refs to 'https://github.com/masum425357-lab/-1'
build	Build release APK	2026-12-31T20:35:54.1874856Z error: failed to push some refs to 'https://github.com/masum425357-lab/-1'
build	Build release APK	2026-12-31T20:35:56.7288260Z error: failed to push some refs to 'https://github.com/masum425357-lab/-1'
build	Build release APK	2026-12-31T20:35:59.2384836Z error: failed to push some refs to 'https://github.com/masum425357-lab/-1'
build	Build release APK	2026-12-31T20:36:21.4159045Z file or directory '/home/runner/work/-1/-1/app/src/main/kotlin', not found
build	Build release APK	2026-12-31T20:36:21.4159602Z file or directory '/home/runner/work/-1/-1/app/src/release/java', not found
build	Build release APK	2026-12-31T20:36:21.4160387Z file or directory '/home/runner/work/-1/-1/app/src/release/kotlin', not found
build	Build release APK	2026-12-31T20:36:21.4160947Z file or directory '/home/runner/work/-1/-1/app/src/release/java', not found
build	Build release APK	2026-12-31T20:36:21.4161514Z file or directory '/home/runner/work/-1/-1/app/src/main/kotlin', not found
build	Build release APK	2026-12-31T20:36:21.4162024Z file or directory '/home/runner/work/-1/-1/app/src/release/java', not found
build	Build release APK	2026-12-31T20:36:21.4162543Z file or directory '/home/runner/work/-1/-1/app/src/release/kotlin', not found
build	Build release APK	2026-12-31T20:36:21.4163063Z file or directory '/home/runner/work/-1/-1/app/src/release/java', not found
build	Build release APK	2026-12-31T20:36:23.4150593Z > Task :app:compileReleaseJavaWithJavac FAILED
build	Build release APK	2026-12-31T20:36:23.4159008Z Full recompilation is required because no incremental change information is available. This is usually caused by clean builds or changing compiler arguments.
build	Build release APK	2026-12-31T20:36:23.4190822Z file or directory '/home/runner/work/-1/-1/app/src/release/java', not found
build	Build release APK	2026-12-31T20:36:23.4202082Z /home/runner/work/-1/-1/app/src/main/java/com/masum/screenreader/MasumAccessibilityService.java:365: error: illegal line end in character literal
build	Build release APK	2026-12-31T20:36:23.4203637Z 1 error
build	Build release APK	2026-12-31T20:36:23.5284051Z FAILURE: Build failed with an exception.
build	Build release APK	2026-12-31T20:36:23.5285755Z Execution failed for task ':app:compileReleaseJavaWithJavac'.
build	Build release APK	2026-12-31T20:36:23.5286670Z > Compilation failed; see the compiler output below.
build	Build release APK	2026-12-31T20:36:23.5288014Z   /home/runner/work/-1/-1/app/src/main/java/com/masum/screenreader/MasumAccessibilityService.java:365: error: illegal line end in character literal
build	Build release APK	2026-12-31T20:36:23.5290746Z   1 error
build	Build release APK	2026-12-31T20:36:23.5292213Z > Check your code and dependencies to fix the compilation error(s)
build	Build release APK	2026-12-31T20:36:23.5294416Z * Exception is:
build	Build release APK	2026-12-31T20:36:23.5296045Z org.gradle.api.tasks.TaskExecutionException: Execution failed for task ':app:compileReleaseJavaWithJavac'.
build	Build release APK	2026-12-31T20:36:23.5299419Z 	at org.gradle.internal.Try$Failure.ifSuccessfulOrElse(Try.java:288)
build	Build release APK	2026-12-31T20:36:23.5314242Z 	at org.gradle.api.internal.tasks.execution.CatchExceptionTaskExecuter.execute(CatchExceptionTaskExecuter.java:36)
build	Build release APK	2026-12-31T20:36:23.5362829Z 	at org.gradle.internal.concurrent.ExecutorPolicy$CatchAndRecordFailures.onExecute(ExecutorPolicy.java:64)
build	Build release APK	2026-12-31T20:36:23.5366409Z Caused by: org.gradle.api.internal.tasks.compile.CompilationFailedException: Compilation failed; see the compiler output below.
build	Build release APK	2026-12-31T20:36:23.5368516Z /home/runner/work/-1/-1/app/src/main/java/com/masum/screenreader/MasumAccessibilityService.java:365: error: illegal line end in character literal
build	Build release APK	2026-12-31T20:36:23.5371688Z 1 error
build	Build release APK	2026-12-31T20:36:23.5376134Z 	at org.gradle.api.internal.tasks.compile.NormalizingJavaCompiler.delegateAndHandleErrors(NormalizingJavaCompiler.java:98)
build	Build release APK	2026-12-31T20:36:23.5486008Z 	at org.gradle.internal.execution.steps.TimeoutStep.executeWithoutTimeout(TimeoutStep.java:75)
build	Build release APK	2026-12-31T20:36:23.5487460Z 	at org.gradle.internal.execution.steps.TimeoutStep.execute(TimeoutStep.java:55)
build	Build release APK	2026-12-31T20:36:23.5602773Z BUILD FAILED in 22s
build	Build release APK	2026-12-31T20:36:23.8917560Z ##[error]Process completed with exit code 1.
```

## Last failed run analysis
- Failed run: #53034278160 (684555a444623934d81db1853dc11306646d24c3)
- Failed at: build / Build release APK

### Error lines
```text
build	Build release APK	2026-12-31T20:35:49.2088578Z error: failed to push some refs to 'https://github.com/masum425357-lab/-1'
build	Build release APK	2026-12-31T20:35:51.7196618Z error: failed to push some refs to 'https://github.com/masum425357-lab/-1'
build	Build release APK	2026-12-31T20:35:54.1874856Z error: failed to push some refs to 'https://github.com/masum425357-lab/-1'
build	Build release APK	2026-12-31T20:35:56.7288260Z error: failed to push some refs to 'https://github.com/masum425357-lab/-1'
build	Build release APK	2026-12-31T20:35:59.2384836Z error: failed to push some refs to 'https://github.com/masum425357-lab/-1'
build	Build release APK	2026-12-31T20:36:21.4159045Z file or directory '/home/runner/work/-1/-1/app/src/main/kotlin', not found
build	Build release APK	2026-12-31T20:36:21.4159602Z file or directory '/home/runner/work/-1/-1/app/src/release/java', not found
build	Build release APK	2026-12-31T20:36:21.4160387Z file or directory '/home/runner/work/-1/-1/app/src/release/kotlin', not found
build	Build release APK	2026-12-31T20:36:21.4160947Z file or directory '/home/runner/work/-1/-1/app/src/release/java', not found
build	Build release APK	2026-12-31T20:36:21.4161514Z file or directory '/home/runner/work/-1/-1/app/src/main/kotlin', not found
build	Build release APK	2026-12-31T20:36:21.4162024Z file or directory '/home/runner/work/-1/-1/app/src/release/java', not found
build	Build release APK	2026-12-31T20:36:21.4162543Z file or directory '/home/runner/work/-1/-1/app/src/release/kotlin', not found
build	Build release APK	2026-12-31T20:36:21.4163063Z file or directory '/home/runner/work/-1/-1/app/src/release/java', not found
build	Build release APK	2026-12-31T20:36:23.4150593Z > Task :app:compileReleaseJavaWithJavac FAILED
build	Build release APK	2026-12-31T20:36:23.4159008Z Full recompilation is required because no incremental change information is available. This is usually caused by clean builds or changing compiler arguments.
build	Build release APK	2026-12-31T20:36:23.4190822Z file or directory '/home/runner/work/-1/-1/app/src/release/java', not found
build	Build release APK	2026-12-31T20:36:23.4202082Z /home/runner/work/-1/-1/app/src/main/java/com/masum/screenreader/MasumAccessibilityService.java:365: error: illegal line end in character literal
build	Build release APK	2026-12-31T20:36:23.4203637Z 1 error
build	Build release APK	2026-12-31T20:36:23.5284051Z FAILURE: Build failed with an exception.
build	Build release APK	2026-12-31T20:36:23.5285755Z Execution failed for task ':app:compileReleaseJavaWithJavac'.
build	Build release APK	2026-12-31T20:36:23.5286670Z > Compilation failed; see the compiler output below.
build	Build release APK	2026-12-31T20:36:23.5288014Z   /home/runner/work/-1/-1/app/src/main/java/com/masum/screenreader/MasumAccessibilityService.java:365: error: illegal line end in character literal
build	Build release APK	2026-12-31T20:36:23.5290746Z   1 error
build	Build release APK	2026-12-31T20:36:23.5292213Z > Check your code and dependencies to fix the compilation error(s)
build	Build release APK	2026-12-31T20:36:23.5294416Z * Exception is:
build	Build release APK	2026-12-31T20:36:23.5296045Z org.gradle.api.tasks.TaskExecutionException: Execution failed for task ':app:compileReleaseJavaWithJavac'.
build	Build release APK	2026-12-31T20:36:23.5299419Z 	at org.gradle.internal.Try$Failure.ifSuccessfulOrElse(Try.java:288)
build	Build release APK	2026-12-31T20:36:23.5314242Z 	at org.gradle.api.internal.tasks.execution.CatchExceptionTaskExecuter.execute(CatchExceptionTaskExecuter.java:36)
build	Build release APK	2026-12-31T20:36:23.5362829Z 	at org.gradle.internal.concurrent.ExecutorPolicy$CatchAndRecordFailures.onExecute(ExecutorPolicy.java:64)
build	Build release APK	2026-12-31T20:36:23.5366409Z Caused by: org.gradle.api.internal.tasks.compile.CompilationFailedException: Compilation failed; see the compiler output below.
build	Build release APK	2026-12-31T20:36:23.5368516Z /home/runner/work/-1/-1/app/src/main/java/com/masum/screenreader/MasumAccessibilityService.java:365: error: illegal line end in character literal
build	Build release APK	2026-12-31T20:36:23.5371688Z 1 error
build	Build release APK	2026-12-31T20:36:23.5376134Z 	at org.gradle.api.internal.tasks.compile.NormalizingJavaCompiler.delegateAndHandleErrors(NormalizingJavaCompiler.java:98)
build	Build release APK	2026-12-31T20:36:23.5486008Z 	at org.gradle.internal.execution.steps.TimeoutStep.executeWithoutTimeout(TimeoutStep.java:75)
build	Build release APK	2026-12-31T20:36:23.5487460Z 	at org.gradle.internal.execution.steps.TimeoutStep.execute(TimeoutStep.java:55)
build	Build release APK	2026-12-31T20:36:23.5602773Z BUILD FAILED in 22s
build	Build release APK	2026-12-31T20:36:23.8917560Z ##[error]Process completed with exit code 1.
```

### Log tail
```text
build	Build release APK	2026-12-31T20:36:23.5468080Z 	at org.gradle.internal.execution.steps.ExecuteStep$1.call(ExecuteStep.java:61)
build	Build release APK	2026-12-31T20:36:23.5469766Z 	at org.gradle.internal.operations.DefaultBuildOperationRunner$CallableBuildOperationWorker.execute(DefaultBuildOperationRunner.java:209)
build	Build release APK	2026-12-31T20:36:23.5472040Z 	at org.gradle.internal.operations.DefaultBuildOperationRunner$CallableBuildOperationWorker.execute(DefaultBuildOperationRunner.java:204)
build	Build release APK	2026-12-31T20:36:23.5473834Z 	at org.gradle.internal.operations.DefaultBuildOperationRunner$2.execute(DefaultBuildOperationRunner.java:66)
build	Build release APK	2026-12-31T20:36:23.5475358Z 	at org.gradle.internal.operations.DefaultBuildOperationRunner$2.execute(DefaultBuildOperationRunner.java:59)
build	Build release APK	2026-12-31T20:36:23.5477007Z 	at org.gradle.internal.operations.DefaultBuildOperationRunner.execute(DefaultBuildOperationRunner.java:166)
build	Build release APK	2026-12-31T20:36:23.5478634Z 	at org.gradle.internal.operations.DefaultBuildOperationRunner.execute(DefaultBuildOperationRunner.java:59)
build	Build release APK	2026-12-31T20:36:23.5480413Z 	at org.gradle.internal.operations.DefaultBuildOperationRunner.call(DefaultBuildOperationRunner.java:53)
build	Build release APK	2026-12-31T20:36:23.5481813Z 	at org.gradle.internal.execution.steps.ExecuteStep.execute(ExecuteStep.java:61)
build	Build release APK	2026-12-31T20:36:23.5483155Z 	at org.gradle.internal.execution.steps.ExecuteStep.execute(ExecuteStep.java:47)
build	Build release APK	2026-12-31T20:36:23.5484547Z 	at org.gradle.internal.execution.steps.CancelExecutionStep.execute(CancelExecutionStep.java:42)
build	Build release APK	2026-12-31T20:36:23.5486008Z 	at org.gradle.internal.execution.steps.TimeoutStep.executeWithoutTimeout(TimeoutStep.java:75)
build	Build release APK	2026-12-31T20:36:23.5487460Z 	at org.gradle.internal.execution.steps.TimeoutStep.execute(TimeoutStep.java:55)
build	Build release APK	2026-12-31T20:36:23.5488957Z 	at org.gradle.internal.execution.steps.PreCreateOutputParentsStep.execute(PreCreateOutputParentsStep.java:51)
build	Build release APK	2026-12-31T20:36:23.5490792Z 	at org.gradle.internal.execution.steps.PreCreateOutputParentsStep.execute(PreCreateOutputParentsStep.java:29)
build	Build release APK	2026-12-31T20:36:23.5493158Z 	at org.gradle.internal.execution.steps.RemovePreviousOutputsStep.executeMutable(RemovePreviousOutputsStep.java:70)
build	Build release APK	2026-12-31T20:36:23.5494841Z 	at org.gradle.internal.execution.steps.RemovePreviousOutputsStep.executeMutable(RemovePreviousOutputsStep.java:40)
build	Build release APK	2026-12-31T20:36:23.5496382Z 	at org.gradle.internal.execution.steps.MutableStep.execute(MutableStep.java:25)
build	Build release APK	2026-12-31T20:36:23.5498882Z 	at org.gradle.internal.execution.steps.BroadcastChangingOutputsStep.execute(BroadcastChangingOutputsStep.java:62)
build	Build release APK	2026-12-31T20:36:23.5500737Z 	at org.gradle.internal.execution.steps.BroadcastChangingOutputsStep.execute(BroadcastChangingOutputsStep.java:27)
build	Build release APK	2026-12-31T20:36:23.5502610Z 	at org.gradle.internal.execution.steps.CaptureOutputsAfterExecutionStep.execute(CaptureOutputsAfterExecutionStep.java:69)
build	Build release APK	2026-12-31T20:36:23.5504663Z 	at org.gradle.internal.execution.steps.CaptureOutputsAfterExecutionStep.execute(CaptureOutputsAfterExecutionStep.java:46)
build	Build release APK	2026-12-31T20:36:23.5506518Z 	at org.gradle.internal.execution.steps.ResolveInputChangesStep.executeMutable(ResolveInputChangesStep.java:39)
build	Build release APK	2026-12-31T20:36:23.5508298Z 	at org.gradle.internal.execution.steps.ResolveInputChangesStep.executeMutable(ResolveInputChangesStep.java:28)
build	Build release APK	2026-12-31T20:36:23.5509813Z 	at org.gradle.internal.execution.steps.MutableStep.execute(MutableStep.java:25)
build	Build release APK	2026-12-31T20:36:23.5511340Z 	at org.gradle.internal.execution.steps.BuildCacheStep.executeWithoutCache(BuildCacheStep.java:192)
build	Build release APK	2026-12-31T20:36:23.5512848Z 	at org.gradle.internal.execution.steps.BuildCacheStep.lambda$execute$1(BuildCacheStep.java:76)
build	Build release APK	2026-12-31T20:36:23.5514073Z 	at org.gradle.internal.Either$Right.fold(Either.java:176)
build	Build release APK	2026-12-31T20:36:23.5515215Z 	at org.gradle.internal.execution.caching.CachingState.fold(CachingState.java:62)
build	Build release APK	2026-12-31T20:36:23.5516620Z 	at org.gradle.internal.execution.steps.BuildCacheStep.execute(BuildCacheStep.java:74)
build	Build release APK	2026-12-31T20:36:23.5518009Z 	at org.gradle.internal.execution.steps.BuildCacheStep.execute(BuildCacheStep.java:49)
build	Build release APK	2026-12-31T20:36:23.5519510Z 	at org.gradle.internal.execution.steps.StoreExecutionStateStep.execute(StoreExecutionStateStep.java:46)
build	Build release APK	2026-12-31T20:36:23.5521414Z 	at org.gradle.internal.execution.steps.StoreExecutionStateStep.execute(StoreExecutionStateStep.java:35)
build	Build release APK	2026-12-31T20:36:23.5522968Z 	at org.gradle.internal.execution.steps.SkipUpToDateStep.executeBecause(SkipUpToDateStep.java:75)
build	Build release APK	2026-12-31T20:36:23.5524470Z 	at org.gradle.internal.execution.steps.SkipUpToDateStep.lambda$execute$2(SkipUpToDateStep.java:53)
build	Build release APK	2026-12-31T20:36:23.5525949Z 	at org.gradle.internal.execution.steps.SkipUpToDateStep.execute(SkipUpToDateStep.java:53)
build	Build release APK	2026-12-31T20:36:23.5527429Z 	at org.gradle.internal.execution.steps.SkipUpToDateStep.execute(SkipUpToDateStep.java:35)
build	Build release APK	2026-12-31T20:36:23.5529450Z 	at org.gradle.internal.execution.steps.legacy.MarkSnapshottingInputsFinishedStep.execute(MarkSnapshottingInputsFinishedStep.java:37)
build	Build release APK	2026-12-31T20:36:23.5531975Z 	at org.gradle.internal.execution.steps.legacy.MarkSnapshottingInputsFinishedStep.execute(MarkSnapshottingInputsFinishedStep.java:27)
build	Build release APK	2026-12-31T20:36:23.5534216Z 	at org.gradle.internal.execution.steps.ResolveIncrementalCachingStateStep.executeDelegate(ResolveIncrementalCachingStateStep.java:49)
build	Build release APK	2026-12-31T20:36:23.5536507Z 	at org.gradle.internal.execution.steps.ResolveIncrementalCachingStateStep.executeDelegate(ResolveIncrementalCachingStateStep.java:27)
build	Build release APK	2026-12-31T20:36:23.5538634Z 	at org.gradle.internal.execution.steps.AbstractResolveCachingStateStep.execute(AbstractResolveCachingStateStep.java:71)
build	Build release APK	2026-12-31T20:36:23.5540878Z 	at org.gradle.internal.execution.steps.AbstractResolveCachingStateStep.execute(AbstractResolveCachingStateStep.java:39)
build	Build release APK	2026-12-31T20:36:23.5542903Z 	at org.gradle.internal.execution.steps.ResolveChangesStep.executeMutable(ResolveChangesStep.java:63)
build	Build release APK	2026-12-31T20:36:23.5544568Z 	at org.gradle.internal.execution.steps.ResolveChangesStep.executeMutable(ResolveChangesStep.java:34)
build	Build release APK	2026-12-31T20:36:23.5546483Z 	at org.gradle.internal.execution.steps.MutableStep.execute(MutableStep.java:25)
build	Build release APK	2026-12-31T20:36:23.5547912Z 	at org.gradle.internal.execution.steps.ValidateStep.execute(ValidateStep.java:64)
build	Build release APK	2026-12-31T20:36:23.5549320Z 	at org.gradle.internal.execution.steps.ValidateStep.execute(ValidateStep.java:42)
build	Build release APK	2026-12-31T20:36:23.5551361Z 	at org.gradle.internal.execution.steps.AbstractCaptureStateBeforeExecutionStep.execute(AbstractCaptureStateBeforeExecutionStep.java:77)
build	Build release APK	2026-12-31T20:36:23.5554071Z 	at org.gradle.internal.execution.steps.AbstractCaptureStateBeforeExecutionStep.execute(AbstractCaptureStateBeforeExecutionStep.java:46)
build	Build release APK	2026-12-31T20:36:23.5556472Z 	at org.gradle.internal.execution.steps.AbstractSkipEmptyWorkStep.executeWithNonEmptySources(AbstractSkipEmptyWorkStep.java:133)
build	Build release APK	2026-12-31T20:36:23.5558589Z 	at org.gradle.internal.execution.steps.AbstractSkipEmptyWorkStep.execute(AbstractSkipEmptyWorkStep.java:64)
build	Build release APK	2026-12-31T20:36:23.5560704Z 	at org.gradle.internal.execution.steps.AbstractSkipEmptyWorkStep.execute(AbstractSkipEmptyWorkStep.java:36)
build	Build release APK	2026-12-31T20:36:23.5562784Z 	at org.gradle.internal.execution.steps.legacy.MarkSnapshottingInputsStartedStep.execute(MarkSnapshottingInputsStartedStep.java:38)
build	Build release APK	2026-12-31T20:36:23.5564611Z 	at org.gradle.internal.execution.steps.LoadPreviousExecutionStateStep.execute(LoadPreviousExecutionStateStep.java:36)
build	Build release APK	2026-12-31T20:36:23.5566186Z 	at org.gradle.internal.execution.steps.LoadPreviousExecutionStateStep.execute(LoadPreviousExecutionStateStep.java:23)
build	Build release APK	2026-12-31T20:36:23.5581039Z 	at org.gradle.internal.execution.steps.HandleStaleOutputsStep.executeMutable(HandleStaleOutputsStep.java:77)
build	Build release APK	2026-12-31T20:36:23.5582331Z 	at org.gradle.internal.execution.steps.HandleStaleOutputsStep.executeMutable(HandleStaleOutputsStep.java:43)
build	Build release APK	2026-12-31T20:36:23.5583169Z 	at org.gradle.internal.execution.steps.MutableStep.execute(MutableStep.java:25)
build	Build release APK	2026-12-31T20:36:23.5584012Z 	at org.gradle.internal.execution.steps.AssignMutableWorkspaceStep.lambda$execute$0(AssignMutableWorkspaceStep.java:35)
build	Build release APK	2026-12-31T20:36:23.5584914Z 	at org.gradle.api.internal.tasks.execution.TaskExecution$4.withWorkspace(TaskExecution.java:305)
build	Build release APK	2026-12-31T20:36:23.5585759Z 	at org.gradle.internal.execution.steps.AssignMutableWorkspaceStep.execute(AssignMutableWorkspaceStep.java:31)
build	Build release APK	2026-12-31T20:36:23.5586664Z 	at org.gradle.internal.execution.steps.AssignMutableWorkspaceStep.execute(AssignMutableWorkspaceStep.java:22)
build	Build release APK	2026-12-31T20:36:23.5587515Z 	at org.gradle.internal.execution.steps.ChoosePipelineStep.execute(ChoosePipelineStep.java:40)
build	Build release APK	2026-12-31T20:36:23.5588268Z 	at org.gradle.internal.execution.steps.ChoosePipelineStep.execute(ChoosePipelineStep.java:23)
build	Build release APK	2026-12-31T20:36:23.5589211Z 	at org.gradle.internal.execution.steps.ExecuteWorkBuildOperationFiringStep.lambda$execute$2(ExecuteWorkBuildOperationFiringStep.java:67)
build	Build release APK	2026-12-31T20:36:23.5590922Z 	at org.gradle.internal.execution.steps.ExecuteWorkBuildOperationFiringStep.execute(ExecuteWorkBuildOperationFiringStep.java:67)
build	Build release APK	2026-12-31T20:36:23.5593343Z 	at org.gradle.internal.execution.steps.ExecuteWorkBuildOperationFiringStep.execute(ExecuteWorkBuildOperationFiringStep.java:39)
build	Build release APK	2026-12-31T20:36:23.5594783Z 	at org.gradle.internal.execution.steps.IdentityCacheStep.execute(IdentityCacheStep.java:46)
build	Build release APK	2026-12-31T20:36:23.5595946Z 	at org.gradle.internal.execution.steps.IdentityCacheStep.execute(IdentityCacheStep.java:34)
build	Build release APK	2026-12-31T20:36:23.5597043Z 	at org.gradle.internal.execution.steps.IdentifyStep.execute(IdentifyStep.java:44)
build	Build release APK	2026-12-31T20:36:23.5598132Z 	at org.gradle.internal.execution.steps.IdentifyStep.execute(IdentifyStep.java:31)
build	Build release APK	2026-12-31T20:36:23.5599301Z 	at org.gradle.internal.execution.impl.DefaultExecutionEngine$1.execute(DefaultExecutionEngine.java:68)
build	Build release APK	2026-12-31T20:36:23.5600905Z 	at org.gradle.api.internal.tasks.execution.ExecuteActionsTaskExecuter.executeIfValid(ExecuteActionsTaskExecuter.java:132)
build	Build release APK	2026-12-31T20:36:23.5601944Z 	... 30 more
build	Build release APK	2026-12-31T20:36:23.5602157Z 
build	Build release APK	2026-12-31T20:36:23.5602604Z 
build	Build release APK	2026-12-31T20:36:23.5602773Z BUILD FAILED in 22s
build	Build release APK	2026-12-31T20:36:23.5603189Z 17 actionable tasks: 17 executed
build	Build release APK	2026-12-31T20:36:23.8917560Z ##[error]Process completed with exit code 1.
```

## Recent Build APK runs
2026-12-31T20:34:57Z completed/failure 684555a #53034278160
2026-12-31T20:34:07Z completed/cancelled d16f792 #53034168080
2026-12-31T20:33:26Z completed/cancelled ab67a23 #53034077730
2026-12-31T20:32:29Z completed/cancelled ce57734 #53033949474
2026-12-31T20:21:00Z completed/success 6f99143 #53032441377
