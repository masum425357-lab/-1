# Build diagnostics

- checked (UTC): 2026-12-31T20:02:33Z
- latest commit: 19988f5 refactor: remove legacy English TTS injection from build (2027-01-01T02:02:16+06:00)
- latest build run: 53029931899 (19988f589b1d1df194958d6bf127228ec11abd2a)

## build-apk.yml state
state: active

## Latest build run jobs
job: build - in_progress/

## Latest build run steps
- build / Set up job: completed/success
- build / Run actions/checkout@v4: in_progress/null
- build / Apply Bengali TTS and focus fixes: pending/null
- build / Prefer Indian Bengali female voice: pending/null
- build / Prepare status tracking: pending/null
- build / Initialize build status: pending/null
- build / Set app version from run number: pending/null
- build / Set up Java: pending/null
- build / Install Java 17: pending/null
- build / Set up Gradle: pending/null
- build / Install Gradle: pending/null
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
- build / Post Run actions/checkout@v4: pending/null

## Where and why it is stuck
- Diagnosis: **BUILD STUCK AT STEP — Set app version from run number**
- Runner assigned: yes (GitHub Actions 1000001285)
- Current step: Set app version from run number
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
2026-12-31T20:02:25Z in_progress/ 19988f5 #53029931899
2026-12-31T19:58:04Z completed/success c3e1351 #53029348051
2026-12-31T19:54:48Z completed/success bfb27eb #53028937730
2026-12-31T19:39:08Z completed/success 8c35bbe #53026865184
2026-12-31T19:30:00Z completed/failure 982fcdc #53025623690
