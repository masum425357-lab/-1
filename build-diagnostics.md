# Build diagnostics

- checked (UTC): 2027-01-01T00:33:46Z
- latest commit: 797838d ci: update build diagnostics [skip ci] (2027-01-01T00:33:00Z)
- latest build run: 53062804339 (881bedfb13b7afeaaf71ecc2264a691bcbd012cc)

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
- build / Remove safety timer: completed/failure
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
- build / Persist safety timer removal: completed/skipped
- build / Mark build failed: completed/failure
- build / Post Run actions/checkout@v4: completed/success
- build / Complete job: completed/success

## Where and why it is stuck
- Diagnosis: **BUILD FAILED**
- Failed at: build / Remove safety timer
- Error lines:
```text
build	Remove safety timer	2027-01-01T00:32:59.5029481Z ^[[36;1m    '    private static final long SAFETY_TIMEOUT_MS = 3 * 60 * 1000L;\n',^[[0m
build	Remove safety timer	2027-01-01T00:32:59.5031932Z ^[[36;1m    '    private static final long SAFETY_WARNING_MS = SAFETY_TIMEOUT_MS - 10 * 1000L;\n',^[[0m
build	Remove safety timer	2027-01-01T00:32:59.5065794Z ^[[36;1mfor token in ['SAFETY_TIMEOUT_MS', 'SAFETY_WARNING_MS', 'safetyHandler', 'safetyWarning', 'safetyShutdown', 'scheduleSafetyShutdown']:^[[0m
build	Remove safety timer	2027-01-01T00:32:59.5087415Z ^[[36;1m    '- Re-add a timeout only if a future development build needs one.',^[[0m
build	Remove safety timer	2027-01-01T00:32:59.5422446Z ##[error]Process completed with exit code 1.
build	Mark build failed	﻿2027-01-01T00:32:59.7362737Z ##[group]Run bash scripts/ci-status.sh "$(cat .ci-step 2>/dev/null || echo unknown)" failed
build	Mark build failed	2027-01-01T00:32:59.7365109Z ^[[36;1mbash scripts/ci-status.sh "$(cat .ci-step 2>/dev/null || echo unknown)" failed^[[0m
build	Mark build failed	2027-01-01T00:32:59.7418136Z shell: /usr/bin/bash -e {0}
build	Mark build failed	2027-01-01T00:32:59.7419481Z ##[endgroup]
build	Mark build failed	2027-01-01T00:32:59.7703084Z Author identity unknown
build	Mark build failed	2027-01-01T00:32:59.7704161Z 
build	Mark build failed	2027-01-01T00:32:59.7704641Z *** Please tell me who you are.
build	Mark build failed	2027-01-01T00:32:59.7705257Z 
build	Mark build failed	2027-01-01T00:32:59.7705539Z Run
build	Mark build failed	2027-01-01T00:32:59.7705889Z 
build	Mark build failed	2027-01-01T00:32:59.7706402Z   git config --global user.email "you@example.com"
build	Mark build failed	2027-01-01T00:32:59.7707513Z   git config --global user.name "Your Name"
build	Mark build failed	2027-01-01T00:32:59.7708236Z 
build	Mark build failed	2027-01-01T00:32:59.7709299Z to set your account's default identity.
build	Mark build failed	2027-01-01T00:32:59.7711176Z Omit --global to set the identity only in this repository.
build	Mark build failed	2027-01-01T00:32:59.7712245Z 
build	Mark build failed	2027-01-01T00:32:59.7713612Z fatal: empty ident name (for <runner@runnervmtxfie.ynhfsyjgpapuzn53rqkdcwwgpe.cx.internal.cloudapp.net>) not allowed
build	Mark build failed	2027-01-01T00:32:59.7717258Z ##[error]Process completed with exit code 128.
```

## Last failed run analysis
- Failed run: #53062804339 (881bedfb13b7afeaaf71ecc2264a691bcbd012cc)
- Failed at: build / Remove safety timer

### Error lines
```text
build	Remove safety timer	2027-01-01T00:32:59.5029481Z ^[[36;1m    '    private static final long SAFETY_TIMEOUT_MS = 3 * 60 * 1000L;\n',^[[0m
build	Remove safety timer	2027-01-01T00:32:59.5031932Z ^[[36;1m    '    private static final long SAFETY_WARNING_MS = SAFETY_TIMEOUT_MS - 10 * 1000L;\n',^[[0m
build	Remove safety timer	2027-01-01T00:32:59.5065794Z ^[[36;1mfor token in ['SAFETY_TIMEOUT_MS', 'SAFETY_WARNING_MS', 'safetyHandler', 'safetyWarning', 'safetyShutdown', 'scheduleSafetyShutdown']:^[[0m
build	Remove safety timer	2027-01-01T00:32:59.5087415Z ^[[36;1m    '- Re-add a timeout only if a future development build needs one.',^[[0m
build	Remove safety timer	2027-01-01T00:32:59.5422446Z ##[error]Process completed with exit code 1.
build	Mark build failed	﻿2027-01-01T00:32:59.7362737Z ##[group]Run bash scripts/ci-status.sh "$(cat .ci-step 2>/dev/null || echo unknown)" failed
build	Mark build failed	2027-01-01T00:32:59.7365109Z ^[[36;1mbash scripts/ci-status.sh "$(cat .ci-step 2>/dev/null || echo unknown)" failed^[[0m
build	Mark build failed	2027-01-01T00:32:59.7418136Z shell: /usr/bin/bash -e {0}
build	Mark build failed	2027-01-01T00:32:59.7419481Z ##[endgroup]
build	Mark build failed	2027-01-01T00:32:59.7703084Z Author identity unknown
build	Mark build failed	2027-01-01T00:32:59.7704161Z 
build	Mark build failed	2027-01-01T00:32:59.7704641Z *** Please tell me who you are.
build	Mark build failed	2027-01-01T00:32:59.7705257Z 
build	Mark build failed	2027-01-01T00:32:59.7705539Z Run
build	Mark build failed	2027-01-01T00:32:59.7705889Z 
build	Mark build failed	2027-01-01T00:32:59.7706402Z   git config --global user.email "you@example.com"
build	Mark build failed	2027-01-01T00:32:59.7707513Z   git config --global user.name "Your Name"
build	Mark build failed	2027-01-01T00:32:59.7708236Z 
build	Mark build failed	2027-01-01T00:32:59.7709299Z to set your account's default identity.
build	Mark build failed	2027-01-01T00:32:59.7711176Z Omit --global to set the identity only in this repository.
build	Mark build failed	2027-01-01T00:32:59.7712245Z 
build	Mark build failed	2027-01-01T00:32:59.7713612Z fatal: empty ident name (for <runner@runnervmtxfie.ynhfsyjgpapuzn53rqkdcwwgpe.cx.internal.cloudapp.net>) not allowed
build	Mark build failed	2027-01-01T00:32:59.7717258Z ##[error]Process completed with exit code 128.
```

### Log tail
```text
build	Remove safety timer	﻿2027-01-01T00:32:59.5019922Z ##[group]Run python3 - <<'PY'
build	Remove safety timer	2027-01-01T00:32:59.5021349Z ^[[36;1mpython3 - <<'PY'^[[0m
build	Remove safety timer	2027-01-01T00:32:59.5022432Z ^[[36;1mfrom pathlib import Path^[[0m
build	Remove safety timer	2027-01-01T00:32:59.5023531Z ^[[36;1m^[[0m
build	Remove safety timer	2027-01-01T00:32:59.5025115Z ^[[36;1mp = Path('app/src/main/java/com/masum/screenreader/MasumAccessibilityService.java')^[[0m
build	Remove safety timer	2027-01-01T00:32:59.5027077Z ^[[36;1ms = p.read_text()^[[0m
build	Remove safety timer	2027-01-01T00:32:59.5028082Z ^[[36;1mremovals = [^[[0m
build	Remove safety timer	2027-01-01T00:32:59.5029481Z ^[[36;1m    '    private static final long SAFETY_TIMEOUT_MS = 3 * 60 * 1000L;\n',^[[0m
build	Remove safety timer	2027-01-01T00:32:59.5031932Z ^[[36;1m    '    private static final long SAFETY_WARNING_MS = SAFETY_TIMEOUT_MS - 10 * 1000L;\n',^[[0m
build	Remove safety timer	2027-01-01T00:32:59.5034576Z ^[[36;1m    '    private final Handler safetyHandler = new Handler(Looper.getMainLooper());\n',^[[0m
build	Remove safety timer	2027-01-01T00:32:59.5037367Z ^[[36;1m    '    private final Runnable safetyWarning = () -> speak("দশ সেকেন্ড পর স্ক্রিন রিডার বন্ধ হবে", true);\n',^[[0m
build	Remove safety timer	2027-01-01T00:32:59.5039893Z ^[[36;1m    '    private final Runnable safetyShutdown = this::disableSelf;\n',^[[0m
build	Remove safety timer	2027-01-01T00:32:59.5041833Z ^[[36;1m    '\n        scheduleSafetyShutdown();\n',^[[0m
build	Remove safety timer	2027-01-01T00:32:59.5043436Z ^[[36;1m    '        safetyHandler.removeCallbacks(safetyWarning);\n',^[[0m
build	Remove safety timer	2027-01-01T00:32:59.5045278Z ^[[36;1m    '        safetyHandler.removeCallbacks(safetyShutdown);\n',^[[0m
build	Remove safety timer	2027-01-01T00:32:59.5046764Z ^[[36;1m]^[[0m
build	Remove safety timer	2027-01-01T00:32:59.5047620Z ^[[36;1mfor item in removals:^[[0m
build	Remove safety timer	2027-01-01T00:32:59.5048670Z ^[[36;1m    if item in s:^[[0m
build	Remove safety timer	2027-01-01T00:32:59.5049735Z ^[[36;1m        s = s.replace(item, '', 1)^[[0m
build	Remove safety timer	2027-01-01T00:32:59.5051094Z ^[[36;1m^[[0m
build	Remove safety timer	2027-01-01T00:32:59.5052179Z ^[[36;1mif '    private void scheduleSafetyShutdown() {' in s:^[[0m
build	Remove safety timer	2027-01-01T00:32:59.5054190Z ^[[36;1m    start = s.index('    private void scheduleSafetyShutdown() {')^[[0m
build	Remove safety timer	2027-01-01T00:32:59.5055965Z ^[[36;1m    end = s.index('\n    }\n', start) + len('\n    }\n')^[[0m
build	Remove safety timer	2027-01-01T00:32:59.5057361Z ^[[36;1m    s = s[:start] + s[end:]^[[0m
build	Remove safety timer	2027-01-01T00:32:59.5058440Z ^[[36;1m^[[0m
build	Remove safety timer	2027-01-01T00:32:59.5059477Z ^[[36;1mold = 'মাসুম স্ক্রিন রিডার চালু হয়েছে, তিন মিনিট পর বন্ধ হবে'^[[0m
build	Remove safety timer	2027-01-01T00:32:59.5061017Z ^[[36;1mif old in s:^[[0m
build	Remove safety timer	2027-01-01T00:32:59.5062206Z ^[[36;1m    s = s.replace(old, 'মাসুম স্ক্রিন রিডার চালু হয়েছে', 1)^[[0m
build	Remove safety timer	2027-01-01T00:32:59.5063582Z ^[[36;1m^[[0m
build	Remove safety timer	2027-01-01T00:32:59.5065794Z ^[[36;1mfor token in ['SAFETY_TIMEOUT_MS', 'SAFETY_WARNING_MS', 'safetyHandler', 'safetyWarning', 'safetyShutdown', 'scheduleSafetyShutdown']:^[[0m
build	Remove safety timer	2027-01-01T00:32:59.5068360Z ^[[36;1m    if token in s:^[[0m
build	Remove safety timer	2027-01-01T00:32:59.5069666Z ^[[36;1m        raise SystemExit(f'Leftover safety token: {token}')^[[0m
build	Remove safety timer	2027-01-01T00:32:59.5071229Z ^[[36;1mp.write_text(s)^[[0m
build	Remove safety timer	2027-01-01T00:32:59.5072197Z ^[[36;1m^[[0m
build	Remove safety timer	2027-01-01T00:32:59.5073072Z ^[[36;1mnotes = Path('SAFETY-NOTES.md')^[[0m
build	Remove safety timer	2027-01-01T00:32:59.5074286Z ^[[36;1mnotes.write_text('\n'.join([^[[0m
build	Remove safety timer	2027-01-01T00:32:59.5075423Z ^[[36;1m    '# Safety Notes',^[[0m
build	Remove safety timer	2027-01-01T00:32:59.5076432Z ^[[36;1m    '',^[[0m
build	Remove safety timer	2027-01-01T00:32:59.5077482Z ^[[36;1m    '## 3-Minute Auto Shutdown Timer — Removed',^[[0m
build	Remove safety timer	2027-01-01T00:32:59.5078866Z ^[[36;1m    '',^[[0m
build	Remove safety timer	2027-01-01T00:32:59.5080267Z ^[[36;1m    'Removed on 2027-01-01 after the app was confirmed stable for normal use.',^[[0m
build	Remove safety timer	2027-01-01T00:32:59.5082079Z ^[[36;1m    '',^[[0m
build	Remove safety timer	2027-01-01T00:32:59.5083337Z ^[[36;1m    '- The service no longer shuts itself down during normal use.',^[[0m
build	Remove safety timer	2027-01-01T00:32:59.5085366Z ^[[36;1m    '- The startup announcement no longer mentions a shutdown timer.',^[[0m
build	Remove safety timer	2027-01-01T00:32:59.5087415Z ^[[36;1m    '- Re-add a timeout only if a future development build needs one.',^[[0m
build	Remove safety timer	2027-01-01T00:32:59.5088992Z ^[[36;1m    '',^[[0m
build	Remove safety timer	2027-01-01T00:32:59.5089843Z ^[[36;1m]))^[[0m
build	Remove safety timer	2027-01-01T00:32:59.5090826Z ^[[36;1mPY^[[0m
build	Remove safety timer	2027-01-01T00:32:59.5130504Z shell: /usr/bin/bash -e {0}
build	Remove safety timer	2027-01-01T00:32:59.5131666Z ##[endgroup]
build	Remove safety timer	2027-01-01T00:32:59.5379053Z Leftover safety token: safetyHandler
build	Remove safety timer	2027-01-01T00:32:59.5422446Z ##[error]Process completed with exit code 1.
build	Mark build failed	﻿2027-01-01T00:32:59.7362737Z ##[group]Run bash scripts/ci-status.sh "$(cat .ci-step 2>/dev/null || echo unknown)" failed
build	Mark build failed	2027-01-01T00:32:59.7365109Z ^[[36;1mbash scripts/ci-status.sh "$(cat .ci-step 2>/dev/null || echo unknown)" failed^[[0m
build	Mark build failed	2027-01-01T00:32:59.7418136Z shell: /usr/bin/bash -e {0}
build	Mark build failed	2027-01-01T00:32:59.7419481Z ##[endgroup]
build	Mark build failed	2027-01-01T00:32:59.7703084Z Author identity unknown
build	Mark build failed	2027-01-01T00:32:59.7704161Z 
build	Mark build failed	2027-01-01T00:32:59.7704641Z *** Please tell me who you are.
build	Mark build failed	2027-01-01T00:32:59.7705257Z 
build	Mark build failed	2027-01-01T00:32:59.7705539Z Run
build	Mark build failed	2027-01-01T00:32:59.7705889Z 
build	Mark build failed	2027-01-01T00:32:59.7706402Z   git config --global user.email "you@example.com"
build	Mark build failed	2027-01-01T00:32:59.7707513Z   git config --global user.name "Your Name"
build	Mark build failed	2027-01-01T00:32:59.7708236Z 
build	Mark build failed	2027-01-01T00:32:59.7709299Z to set your account's default identity.
build	Mark build failed	2027-01-01T00:32:59.7711176Z Omit --global to set the identity only in this repository.
build	Mark build failed	2027-01-01T00:32:59.7712245Z 
build	Mark build failed	2027-01-01T00:32:59.7713612Z fatal: empty ident name (for <runner@runnervmtxfie.ynhfsyjgpapuzn53rqkdcwwgpe.cx.internal.cloudapp.net>) not allowed
build	Mark build failed	2027-01-01T00:32:59.7717258Z ##[error]Process completed with exit code 128.
```

## Recent Build APK runs
2027-01-01T00:32:47Z completed/failure 881bedf #53062804339
2027-01-01T00:31:05Z completed/cancelled 40692ad #53062606691
2027-01-01T00:27:37Z completed/success 1fb0b27 #53062190790
2027-01-01T00:14:15Z completed/success 982ef39 #53060623028
2026-12-31T23:57:57Z completed/success a150551 #53058744013
