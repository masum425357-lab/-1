# Build diagnostics

- checked (UTC): 2026-12-31T23:23:28Z
- latest commit: 4544ffa feat: toggle screen reader with long press on suspend shortcut (2027-01-01T05:23:11+06:00)
- latest build run: 53054933632 (4544ffaf0cade6f4a7b72b0efea7c8a6fe94eedb)

## build-apk.yml state
state: active

## Latest build run jobs
job: build - queued/

## Latest build run steps
No build steps have started yet.

## Where and why it is stuck
- Diagnosis: **BUILD NOT STARTED — NO RUNNER ASSIGNED**
- Runner assigned: no
- Waiting in queue: 0 minutes
- Requested runner labels: ubuntu-latest
- GitHub does not expose the scheduler's exact reason for withholding a runner.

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
2026-12-31T23:23:20Z queued/ 4544ffa #53054933632
2026-12-31T23:08:53Z completed/success 2182356 #53053262595
2026-12-31T23:05:40Z completed/failure 11d50dd #53052886394
2026-12-31T23:03:33Z completed/success 4f6cc09 #53052628139
2026-12-31T22:46:01Z completed/success 31a6ce6 #53050622918
