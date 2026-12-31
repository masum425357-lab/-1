# Build diagnostics

- checked (UTC): 2026-12-31T20:23:20Z
- latest commit: 351f0b3 ci: status -> Build completed [skip ci] (2026-12-31T20:22:54Z)
- latest build run: 53032441377 (6f99143ad932407c48f090ef0a62203c0589f0e7)

## build-apk.yml state
state: active

## Latest build run jobs
job: build - completed/success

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
- build / Build release APK: completed/success
- build / Upload APK: completed/success
- build / Upload artifact: completed/success
- build / Upload build log on failure: completed/skipped
- build / Publish GitHub Release: completed/success
- build / Create release: completed/success
- build / Delete older releases: completed/success
- build / Mark build succeeded: completed/success
- build / Mark build failed: completed/skipped
- build / Post Install Gradle: completed/success
- build / Post Install Java 17: completed/success
- build / Post Run actions/checkout@v4: completed/success
- build / Complete job: completed/success

## Where and why it is stuck
- Diagnosis: **BUILD SUCCEEDED**

## Last failed run analysis
- Failed run: #53025623690 (982fcdc1098fd2117ed91c36077fcff24ee82d5a)
- Failed at: build / Apply Bengali TTS and focus fixes

### Error lines
```text
build	Apply Bengali TTS and focus fixes	2026-12-31T19:30:08.3190147Z error: failed to push some refs to 'https://github.com/masum425357-lab/-1'
build	Apply Bengali TTS and focus fixes	2026-12-31T19:30:08.3712326Z     raise CalledProcessError(retcode, process.args,
build	Apply Bengali TTS and focus fixes	2026-12-31T19:30:08.3712782Z subprocess.CalledProcessError: Command '['git', 'push']' returned non-zero exit status 1.
build	Apply Bengali TTS and focus fixes	2026-12-31T19:30:08.3853145Z ##[error]Process completed with exit code 1.
build	Mark build failed	﻿2026-12-31T19:30:08.5241660Z ##[group]Run ./scripts/ci-status.sh "$(cat .ci-step 2>/dev/null || echo unknown)" failed
build	Mark build failed	2026-12-31T19:30:08.5242270Z ^[[36;1m./scripts/ci-status.sh "$(cat .ci-step 2>/dev/null || echo unknown)" failed^[[0m
build	Mark build failed	2026-12-31T19:30:08.5287386Z shell: /usr/bin/bash -e {0}
build	Mark build failed	2026-12-31T19:30:08.5287595Z ##[endgroup]
build	Mark build failed	2026-12-31T19:30:08.5396853Z /home/runner/work/_temp/a95b3f22-e06a-4bee-8321-737da99fd524.sh: line 1: ./scripts/ci-status.sh: Permission denied
build	Mark build failed	2026-12-31T19:30:08.5402739Z ##[error]Process completed with exit code 126.
```

### Log tail
```text
build	Apply Bengali TTS and focus fixes	﻿2026-12-31T19:30:07.0708441Z ##[group]Run python3 scripts/apply-fixes.py
build	Apply Bengali TTS and focus fixes	2026-12-31T19:30:07.0708687Z ^[[36;1mpython3 scripts/apply-fixes.py^[[0m
build	Apply Bengali TTS and focus fixes	2026-12-31T19:30:07.0741988Z shell: /usr/bin/bash -e {0}
build	Apply Bengali TTS and focus fixes	2026-12-31T19:30:07.0742145Z ##[endgroup]
build	Apply Bengali TTS and focus fixes	2026-12-31T19:30:07.1087441Z [main eeeffd9] Persist fast file navigation fixes [skip ci]
build	Apply Bengali TTS and focus fixes	2026-12-31T19:30:07.1087957Z  1 file changed, 2 insertions(+)
build	Apply Bengali TTS and focus fixes	2026-12-31T19:30:08.3188638Z To https://github.com/masum425357-lab/-1
build	Apply Bengali TTS and focus fixes	2026-12-31T19:30:08.3189472Z  ! [remote rejected] main -> main (cannot lock ref 'refs/heads/main': is at 056234b392c9cd2edab0afb06b3299b512eed3ec but expected 982fcdc1098fd2117ed91c36077fcff24ee82d5a)
build	Apply Bengali TTS and focus fixes	2026-12-31T19:30:08.3190147Z error: failed to push some refs to 'https://github.com/masum425357-lab/-1'
build	Apply Bengali TTS and focus fixes	2026-12-31T19:30:08.3709737Z Traceback (most recent call last):
build	Apply Bengali TTS and focus fixes	2026-12-31T19:30:08.3711113Z   File "/home/runner/work/-1/-1/scripts/apply-fixes.py", line 237, in <module>
build	Apply Bengali TTS and focus fixes	2026-12-31T19:30:08.3711641Z     subprocess.run(['git', 'push'], check=True)
build	Apply Bengali TTS and focus fixes	2026-12-31T19:30:08.3711816Z     ~~~~~~~~~~~~~~^^^^^^^^^^^^^^^^^^^^^^^^^^^^^
build	Apply Bengali TTS and focus fixes	2026-12-31T19:30:08.3712095Z   File "/usr/lib/python3.14/subprocess.py", line 578, in run
build	Apply Bengali TTS and focus fixes	2026-12-31T19:30:08.3712326Z     raise CalledProcessError(retcode, process.args,
build	Apply Bengali TTS and focus fixes	2026-12-31T19:30:08.3712516Z                              output=stdout, stderr=stderr)
build	Apply Bengali TTS and focus fixes	2026-12-31T19:30:08.3712782Z subprocess.CalledProcessError: Command '['git', 'push']' returned non-zero exit status 1.
build	Apply Bengali TTS and focus fixes	2026-12-31T19:30:08.3853145Z ##[error]Process completed with exit code 1.
build	Mark build failed	﻿2026-12-31T19:30:08.5241660Z ##[group]Run ./scripts/ci-status.sh "$(cat .ci-step 2>/dev/null || echo unknown)" failed
build	Mark build failed	2026-12-31T19:30:08.5242270Z ^[[36;1m./scripts/ci-status.sh "$(cat .ci-step 2>/dev/null || echo unknown)" failed^[[0m
build	Mark build failed	2026-12-31T19:30:08.5287386Z shell: /usr/bin/bash -e {0}
build	Mark build failed	2026-12-31T19:30:08.5287595Z ##[endgroup]
build	Mark build failed	2026-12-31T19:30:08.5396853Z /home/runner/work/_temp/a95b3f22-e06a-4bee-8321-737da99fd524.sh: line 1: ./scripts/ci-status.sh: Permission denied
build	Mark build failed	2026-12-31T19:30:08.5402739Z ##[error]Process completed with exit code 126.
```

## Recent Build APK runs
2026-12-31T20:21:00Z completed/success 6f99143 #53032441377
2026-12-31T20:20:13Z completed/cancelled 5c73ab6 #53032333403
2026-12-31T20:03:17Z completed/success 1973ee6 #53030046992
2026-12-31T20:02:25Z completed/cancelled 19988f5 #53029931899
2026-12-31T19:58:04Z completed/success c3e1351 #53029348051
