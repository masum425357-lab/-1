# Build diagnostics

- checked (UTC): 2026-12-31T19:39:29Z
- latest commit: 8c35bbe ci: trigger fresh build with step diagnostics (2027-01-01T01:38:59+06:00)
- latest build run: 53026865184 (8c35bbe3c7a15667583f81246ddbe48c7e8ea239)

## build-apk.yml state
state: active

## Latest build run jobs
job: build - in_progress/

## Latest build run steps
- build / Set up job: completed/success
- build / Run actions/checkout@v4: completed/success
- build / Apply Google TTS startup with system fallback: completed/success
- build / Apply Bengali TTS and focus fixes: completed/success
- build / Prepare status tracking: completed/success
- build / Initialize build status: completed/success
- build / Set app version from run number: completed/success
- build / Set up Java: completed/success
- build / Install Java 17: completed/success
- build / Set up Gradle: completed/success
- build / Install Gradle: in_progress/null
- build / Verify Android SDK: pending/null
- build / Build release APK: pending/null
- build / Upload APK: pending/null
- build / Upload artifact: pending/null
- build / Upload build log on failure: pending/null
- build / Publish GitHub Release: pending/null
- build / Create release: pending/null
- build / Delete older releases: pending/null
- build / Mark build succeeded: pending/null
- build / Mark build failed: pending/null
- build / Post Install Gradle: pending/null
- build / Post Install Java 17: pending/null
- build / Post Run actions/checkout@v4: pending/null

## Where and why it is stuck
- Diagnosis: **BUILD STUCK AT STEP — Install Gradle**
- Runner assigned: yes (GitHub Actions 1000001277)
- Current step: Install Gradle
- Running for: 0 minutes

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
2026-12-31T19:39:08Z in_progress/ 8c35bbe #53026865184
2026-12-31T19:30:00Z completed/failure 982fcdc #53025623690
2026-12-31T19:26:09Z completed/failure 5ddd6ce #53025129309
2026-12-31T19:11:54Z completed/failure 104204e #53023170720
2026-12-31T19:04:09Z completed/failure 4b169fe #53022074128
