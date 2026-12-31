# Build diagnostics

- checked (UTC): 2026-12-31T23:06:08Z
- latest commit: f2151d7 ci: status -> unknown [skip ci] (2026-12-31T23:05:51Z)
- latest build run: 53052886394 (11d50dd9b1decd0cefad5d1802ab2d68b2effa32)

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
- build / Apply click event and newline fix: completed/failure
- build / Prepare status tracking: completed/skipped
- build / Initialize build status: completed/skipped
- build / Set app version from run number: completed/skipped
- build / Set up Java: completed/skipped
- build / Install Java 17: completed/skipped
- build / Set up Gradle: completed/skipped
- build / Install Gradle: completed/skipped
- build / Verify Android SDK: completed/skipped
- build / Build release APK: completed/skipped
- build / Upload APK: completed/skipped
- build / Upload artifact: completed/skipped
- build / Upload build log on failure: completed/success
- build / Publish GitHub Release: completed/skipped
- build / Create release: completed/skipped
- build / Delete older releases: completed/skipped
- build / Mark build succeeded: completed/skipped
- build / Mark build failed: completed/success
- build / Post Run actions/checkout@v4: completed/success
- build / Complete job: completed/success

## Where and why it is stuck
- Diagnosis: **BUILD FAILED**
- Failed at: build / Apply click event and newline fix
- Error lines:
```text
build	Apply click event and newline fix	2026-12-31T23:05:51.3634381Z error: failed to push some refs to 'https://github.com/masum425357-lab/-1'
build	Apply click event and newline fix	2026-12-31T23:05:51.4362360Z     raise CalledProcessError(retcode, process.args,
build	Apply click event and newline fix	2026-12-31T23:05:51.4367033Z subprocess.CalledProcessError: Command '['git', 'push']' returned non-zero exit status 1.
build	Apply click event and newline fix	2026-12-31T23:05:51.4523686Z ##[error]Process completed with exit code 1.
```

## Last failed run analysis
- Failed run: #53052886394 (11d50dd9b1decd0cefad5d1802ab2d68b2effa32)
- Failed at: build / Apply click event and newline fix

### Error lines
```text
build	Apply click event and newline fix	2026-12-31T23:05:51.3634381Z error: failed to push some refs to 'https://github.com/masum425357-lab/-1'
build	Apply click event and newline fix	2026-12-31T23:05:51.4362360Z     raise CalledProcessError(retcode, process.args,
build	Apply click event and newline fix	2026-12-31T23:05:51.4367033Z subprocess.CalledProcessError: Command '['git', 'push']' returned non-zero exit status 1.
build	Apply click event and newline fix	2026-12-31T23:05:51.4523686Z ##[error]Process completed with exit code 1.
```

### Log tail
```text
build	Apply click event and newline fix	﻿2026-12-31T23:05:51.0259942Z ##[group]Run python3 scripts/fix-click-and-newline.py
build	Apply click event and newline fix	2026-12-31T23:05:51.0261326Z ^[[36;1mpython3 scripts/fix-click-and-newline.py^[[0m
build	Apply click event and newline fix	2026-12-31T23:05:51.0282534Z shell: /usr/bin/bash -e {0}
build	Apply click event and newline fix	2026-12-31T23:05:51.0283500Z ##[endgroup]
build	Apply click event and newline fix	2026-12-31T23:05:51.0664801Z [main 938d3d0] Persist click event Java fixes [skip ci]
build	Apply click event and newline fix	2026-12-31T23:05:51.0666179Z  1 file changed, 2 insertions(+)
build	Apply click event and newline fix	2026-12-31T23:05:51.3631262Z To https://github.com/masum425357-lab/-1
build	Apply click event and newline fix	2026-12-31T23:05:51.3632684Z  ! [rejected]        main -> main (non-fast-forward)
build	Apply click event and newline fix	2026-12-31T23:05:51.3634381Z error: failed to push some refs to 'https://github.com/masum425357-lab/-1'
build	Apply click event and newline fix	2026-12-31T23:05:51.3653819Z hint: Updates were rejected because the tip of your current branch is behind
build	Apply click event and newline fix	2026-12-31T23:05:51.3656250Z hint: its remote counterpart. If you want to integrate the remote changes,
build	Apply click event and newline fix	2026-12-31T23:05:51.3657889Z hint: use 'git pull' before pushing again.
build	Apply click event and newline fix	2026-12-31T23:05:51.3659530Z hint: See the 'Note about fast-forwards' in 'git push --help' for details.
build	Apply click event and newline fix	2026-12-31T23:05:51.4350975Z Traceback (most recent call last):
build	Apply click event and newline fix	2026-12-31T23:05:51.4353522Z   File "/home/runner/work/-1/-1/scripts/fix-click-and-newline.py", line 57, in <module>
build	Apply click event and newline fix	2026-12-31T23:05:51.4356412Z     subprocess.run(['git', 'push'], check=True)
build	Apply click event and newline fix	2026-12-31T23:05:51.4358512Z     ~~~~~~~~~~~~~~^^^^^^^^^^^^^^^^^^^^^^^^^^^^^
build	Apply click event and newline fix	2026-12-31T23:05:51.4360339Z   File "/usr/lib/python3.14/subprocess.py", line 578, in run
build	Apply click event and newline fix	2026-12-31T23:05:51.4362360Z     raise CalledProcessError(retcode, process.args,
build	Apply click event and newline fix	2026-12-31T23:05:51.4364451Z                              output=stdout, stderr=stderr)
build	Apply click event and newline fix	2026-12-31T23:05:51.4367033Z subprocess.CalledProcessError: Command '['git', 'push']' returned non-zero exit status 1.
build	Apply click event and newline fix	2026-12-31T23:05:51.4523686Z ##[error]Process completed with exit code 1.
```

## Recent Build APK runs
2026-12-31T23:05:40Z completed/failure 11d50dd #53052886394
2026-12-31T23:03:33Z completed/success 4f6cc09 #53052628139
2026-12-31T22:46:01Z completed/success 31a6ce6 #53050622918
2026-12-31T22:44:58Z completed/failure 05ffeff #53050492506
2026-12-31T22:39:39Z completed/success 156af88 #53049870927
