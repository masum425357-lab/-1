# Build diagnostics

- checked (UTC): 2026-12-31T23:05:32Z
- latest commit: ef8c85c ci: status -> Build completed [skip ci] (2026-12-31T23:05:18Z)
- latest build run: 53052628139 (4f6cc09d238c2da7145d0082b1e42cd76aa409b8)

## build-apk.yml state
state: active

## Latest build run jobs
job: build - completed/success

## Latest build run steps
- build / Set up job: completed/success
- build / Run actions/checkout@v4: completed/success
- build / Apply Bengali TTS and focus fixes: completed/success
- build / Prefer Indian Bengali female voice: completed/success
- build / Announce item type and state: completed/success
- build / Recover missing button labels: completed/success
- build / Repair malformed newline literal: completed/success
- build / Apply click event and newline fix: completed/success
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
- Failed run: #53050492506 (05ffeffbd3438282ecf1a8a2003135ca260e3fb7)
- Failed at: build / Apply click event and newline fix

### Error lines
```text
build	Apply click event and newline fix	2026-12-31T22:45:21.5405795Z error: failed to push some refs to 'https://github.com/masum425357-lab/-1'
build	Apply click event and newline fix	2026-12-31T22:45:21.7413667Z     raise CalledProcessError(retcode, process.args,
build	Apply click event and newline fix	2026-12-31T22:45:21.7414543Z subprocess.CalledProcessError: Command '['git', 'push']' returned non-zero exit status 1.
build	Apply click event and newline fix	2026-12-31T22:45:21.7555761Z ##[error]Process completed with exit code 1.
```

### Log tail
```text
build	Apply click event and newline fix	﻿2026-12-31T22:45:21.2333862Z ##[group]Run python3 scripts/fix-click-and-newline.py
build	Apply click event and newline fix	2026-12-31T22:45:21.2334204Z ^[[36;1mpython3 scripts/fix-click-and-newline.py^[[0m
build	Apply click event and newline fix	2026-12-31T22:45:21.2353444Z shell: /usr/bin/bash -e {0}
build	Apply click event and newline fix	2026-12-31T22:45:21.2353709Z ##[endgroup]
build	Apply click event and newline fix	2026-12-31T22:45:21.2656288Z [main 96b1ec7] Persist click event Java fixes [skip ci]
build	Apply click event and newline fix	2026-12-31T22:45:21.2656763Z  1 file changed, 2 insertions(+)
build	Apply click event and newline fix	2026-12-31T22:45:21.5390470Z To https://github.com/masum425357-lab/-1
build	Apply click event and newline fix	2026-12-31T22:45:21.5390940Z  ! [rejected]        main -> main (non-fast-forward)
build	Apply click event and newline fix	2026-12-31T22:45:21.5405795Z error: failed to push some refs to 'https://github.com/masum425357-lab/-1'
build	Apply click event and newline fix	2026-12-31T22:45:21.5406346Z hint: Updates were rejected because the tip of your current branch is behind
build	Apply click event and newline fix	2026-12-31T22:45:21.5406814Z hint: its remote counterpart. If you want to integrate the remote changes,
build	Apply click event and newline fix	2026-12-31T22:45:21.5407150Z hint: use 'git pull' before pushing again.
build	Apply click event and newline fix	2026-12-31T22:45:21.5407442Z hint: See the 'Note about fast-forwards' in 'git push --help' for details.
build	Apply click event and newline fix	2026-12-31T22:45:21.7411784Z Traceback (most recent call last):
build	Apply click event and newline fix	2026-12-31T22:45:21.7412336Z   File "/home/runner/work/-1/-1/scripts/fix-click-and-newline.py", line 57, in <module>
build	Apply click event and newline fix	2026-12-31T22:45:21.7412689Z     subprocess.run(['git', 'push'], check=True)
build	Apply click event and newline fix	2026-12-31T22:45:21.7413133Z     ~~~~~~~~~~~~~~^^^^^^^^^^^^^^^^^^^^^^^^^^^^^
build	Apply click event and newline fix	2026-12-31T22:45:21.7413386Z   File "/usr/lib/python3.14/subprocess.py", line 578, in run
build	Apply click event and newline fix	2026-12-31T22:45:21.7413667Z     raise CalledProcessError(retcode, process.args,
build	Apply click event and newline fix	2026-12-31T22:45:21.7413926Z                              output=stdout, stderr=stderr)
build	Apply click event and newline fix	2026-12-31T22:45:21.7414543Z subprocess.CalledProcessError: Command '['git', 'push']' returned non-zero exit status 1.
build	Apply click event and newline fix	2026-12-31T22:45:21.7555761Z ##[error]Process completed with exit code 1.
```

## Recent Build APK runs
2026-12-31T23:03:33Z completed/success 4f6cc09 #53052628139
2026-12-31T22:46:01Z completed/success 31a6ce6 #53050622918
2026-12-31T22:44:58Z completed/failure 05ffeff #53050492506
2026-12-31T22:39:39Z completed/success 156af88 #53049870927
2026-12-31T22:33:11Z completed/success 1fea003 #53049106891
