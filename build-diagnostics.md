# Build diagnostics

- checked (UTC): 2026-12-31T23:52:01Z
- latest commit: 3f16325 Add web reading modes and heading navigation (2027-01-01T05:51:34+06:00)
- latest build run: 53058081710 (3f16325e92669a4a7e0ca07f1a690bfe493d43fc)

## build-apk.yml state
state: active

## Latest build run jobs
job: build - in_progress/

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
- build / Build release APK: in_progress/null
- build / Upload APK: pending/null
- build / Upload artifact: pending/null
- build / Upload build log on failure: pending/null
- build / Publish GitHub Release: pending/null
- build / Create release: pending/null
- build / Delete older releases: pending/null
- build / Mark build succeeded: pending/null
- build / Mark build failed: pending/null
- build / Post Install Java 17: pending/null
- build / Post Run actions/checkout@v4: pending/null

## Where and why it is stuck
- Diagnosis: **BUILD STUCK AT STEP — Build release APK**
- Runner assigned: yes (GitHub Actions 1000001392)
- Current step: Build release APK
- Running for: 0 minutes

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
2026-12-31T23:51:43Z in_progress/ 3f16325 #53058081710
2026-12-31T23:45:32Z completed/success 18d18e0 #53057404585
2026-12-31T23:28:48Z completed/success a8ce5c3 #53055532614
2026-12-31T23:23:20Z completed/success 4544ffa #53054933632
2026-12-31T23:08:53Z completed/success 2182356 #53053262595
