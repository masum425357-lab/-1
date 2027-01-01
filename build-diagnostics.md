# Build diagnostics

- checked (UTC): 2027-01-01T09:10:43Z
- latest commit: e4da5aa Allow querying all installed apps for TalkBack-style app list (2027-01-01T15:10:05+06:00)
- latest build run: 53117453103 (e4da5aa0219cdb83fba3b05a3e118869b27ad6ec)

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
- build / Remove safety timer: completed/success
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
- build / Persist safety timer removal: pending/null
- build / Mark build failed: pending/null
- build / Post Install Java 17: pending/null
- build / Post Run actions/checkout@v4: pending/null

## Where and why it is stuck
- Diagnosis: **BUILD STUCK AT STEP — Build release APK**
- Runner assigned: yes (GitHub Actions 1000001489)
- Current step: Build release APK
- Running for: 0 minutes

## Last failed run analysis
- Failed run: #53062804339 (881bedfb13b7afeaaf71ecc2264a691bcbd012cc)
- Failed at: build / Remove safety timer

### Error lines
```text
build	UNKNOWN STEP	2027-01-01T00:32:59.5029487Z ^[[36;1m    '    private static final long SAFETY_TIMEOUT_MS = 3 * 60 * 1000L;\n',^[[0m
build	UNKNOWN STEP	2027-01-01T00:32:59.5031938Z ^[[36;1m    '    private static final long SAFETY_WARNING_MS = SAFETY_TIMEOUT_MS - 10 * 1000L;\n',^[[0m
build	UNKNOWN STEP	2027-01-01T00:32:59.5065800Z ^[[36;1mfor token in ['SAFETY_TIMEOUT_MS', 'SAFETY_WARNING_MS', 'safetyHandler', 'safetyWarning', 'safetyShutdown', 'scheduleSafetyShutdown']:^[[0m
build	UNKNOWN STEP	2027-01-01T00:32:59.5087419Z ^[[36;1m    '- Re-add a timeout only if a future development build needs one.',^[[0m
build	UNKNOWN STEP	2027-01-01T00:32:59.5422482Z ##[error]Process completed with exit code 1.
build	UNKNOWN STEP	2027-01-01T00:32:59.7362771Z ##[group]Run bash scripts/ci-status.sh "$(cat .ci-step 2>/dev/null || echo unknown)" failed
build	UNKNOWN STEP	2027-01-01T00:32:59.7365114Z ^[[36;1mbash scripts/ci-status.sh "$(cat .ci-step 2>/dev/null || echo unknown)" failed^[[0m
build	UNKNOWN STEP	2027-01-01T00:32:59.7713662Z fatal: empty ident name (for <runner@runnervmtxfie.ynhfsyjgpapuzn53rqkdcwwgpe.cx.internal.cloudapp.net>) not allowed
build	UNKNOWN STEP	2027-01-01T00:32:59.7717266Z ##[error]Process completed with exit code 128.
```

### Log tail
```text
build	UNKNOWN STEP	2027-01-01T00:32:59.5049740Z ^[[36;1m        s = s.replace(item, '', 1)^[[0m
build	UNKNOWN STEP	2027-01-01T00:32:59.5051100Z ^[[36;1m^[[0m
build	UNKNOWN STEP	2027-01-01T00:32:59.5052185Z ^[[36;1mif '    private void scheduleSafetyShutdown() {' in s:^[[0m
build	UNKNOWN STEP	2027-01-01T00:32:59.5054197Z ^[[36;1m    start = s.index('    private void scheduleSafetyShutdown() {')^[[0m
build	UNKNOWN STEP	2027-01-01T00:32:59.5055970Z ^[[36;1m    end = s.index('\n    }\n', start) + len('\n    }\n')^[[0m
build	UNKNOWN STEP	2027-01-01T00:32:59.5057366Z ^[[36;1m    s = s[:start] + s[end:]^[[0m
build	UNKNOWN STEP	2027-01-01T00:32:59.5058453Z ^[[36;1m^[[0m
build	UNKNOWN STEP	2027-01-01T00:32:59.5059483Z ^[[36;1mold = 'মাসুম স্ক্রিন রিডার চালু হয়েছে, তিন মিনিট পর বন্ধ হবে'^[[0m
build	UNKNOWN STEP	2027-01-01T00:32:59.5061026Z ^[[36;1mif old in s:^[[0m
build	UNKNOWN STEP	2027-01-01T00:32:59.5062211Z ^[[36;1m    s = s.replace(old, 'মাসুম স্ক্রিন রিডার চালু হয়েছে', 1)^[[0m
build	UNKNOWN STEP	2027-01-01T00:32:59.5063587Z ^[[36;1m^[[0m
build	UNKNOWN STEP	2027-01-01T00:32:59.5065800Z ^[[36;1mfor token in ['SAFETY_TIMEOUT_MS', 'SAFETY_WARNING_MS', 'safetyHandler', 'safetyWarning', 'safetyShutdown', 'scheduleSafetyShutdown']:^[[0m
build	UNKNOWN STEP	2027-01-01T00:32:59.5068365Z ^[[36;1m    if token in s:^[[0m
build	UNKNOWN STEP	2027-01-01T00:32:59.5069670Z ^[[36;1m        raise SystemExit(f'Leftover safety token: {token}')^[[0m
build	UNKNOWN STEP	2027-01-01T00:32:59.5071235Z ^[[36;1mp.write_text(s)^[[0m
build	UNKNOWN STEP	2027-01-01T00:32:59.5072202Z ^[[36;1m^[[0m
build	UNKNOWN STEP	2027-01-01T00:32:59.5073077Z ^[[36;1mnotes = Path('SAFETY-NOTES.md')^[[0m
build	UNKNOWN STEP	2027-01-01T00:32:59.5074296Z ^[[36;1mnotes.write_text('\n'.join([^[[0m
build	UNKNOWN STEP	2027-01-01T00:32:59.5075429Z ^[[36;1m    '# Safety Notes',^[[0m
build	UNKNOWN STEP	2027-01-01T00:32:59.5076438Z ^[[36;1m    '',^[[0m
build	UNKNOWN STEP	2027-01-01T00:32:59.5077503Z ^[[36;1m    '## 3-Minute Auto Shutdown Timer — Removed',^[[0m
build	UNKNOWN STEP	2027-01-01T00:32:59.5078872Z ^[[36;1m    '',^[[0m
build	UNKNOWN STEP	2027-01-01T00:32:59.5080275Z ^[[36;1m    'Removed on 2027-01-01 after the app was confirmed stable for normal use.',^[[0m
build	UNKNOWN STEP	2027-01-01T00:32:59.5082084Z ^[[36;1m    '',^[[0m
build	UNKNOWN STEP	2027-01-01T00:32:59.5083343Z ^[[36;1m    '- The service no longer shuts itself down during normal use.',^[[0m
build	UNKNOWN STEP	2027-01-01T00:32:59.5085370Z ^[[36;1m    '- The startup announcement no longer mentions a shutdown timer.',^[[0m
build	UNKNOWN STEP	2027-01-01T00:32:59.5087419Z ^[[36;1m    '- Re-add a timeout only if a future development build needs one.',^[[0m
build	UNKNOWN STEP	2027-01-01T00:32:59.5088997Z ^[[36;1m    '',^[[0m
build	UNKNOWN STEP	2027-01-01T00:32:59.5089849Z ^[[36;1m]))^[[0m
build	UNKNOWN STEP	2027-01-01T00:32:59.5090831Z ^[[36;1mPY^[[0m
build	UNKNOWN STEP	2027-01-01T00:32:59.5130518Z shell: /usr/bin/bash -e {0}
build	UNKNOWN STEP	2027-01-01T00:32:59.5131673Z ##[endgroup]
build	UNKNOWN STEP	2027-01-01T00:32:59.5379149Z Leftover safety token: safetyHandler
build	UNKNOWN STEP	2027-01-01T00:32:59.5422482Z ##[error]Process completed with exit code 1.
build	UNKNOWN STEP	2027-01-01T00:32:59.5649026Z ##[group]Run actions/upload-artifact@v4
build	UNKNOWN STEP	2027-01-01T00:32:59.5649978Z with:
build	UNKNOWN STEP	2027-01-01T00:32:59.5650864Z   name: build-log
build	UNKNOWN STEP	2027-01-01T00:32:59.5651679Z   path: build.log
build	UNKNOWN STEP	2027-01-01T00:32:59.5652458Z   if-no-files-found: ignore
build	UNKNOWN STEP	2027-01-01T00:32:59.5653297Z   compression-level: 6
build	UNKNOWN STEP	2027-01-01T00:32:59.5654075Z   overwrite: false
build	UNKNOWN STEP	2027-01-01T00:32:59.5654867Z   include-hidden-files: false
build	UNKNOWN STEP	2027-01-01T00:32:59.5655685Z ##[endgroup]
build	UNKNOWN STEP	2027-01-01T00:32:59.7097091Z (node:2152) [DEP0040] DeprecationWarning: The `punycode` module is deprecated. Please use a userland alternative instead.
build	UNKNOWN STEP	2027-01-01T00:32:59.7100504Z (Use `node --trace-deprecation ...` to show where the warning was created)
build	UNKNOWN STEP	2027-01-01T00:32:59.7111060Z No files were found with the provided path: build.log. No artifacts will be uploaded.
build	UNKNOWN STEP	2027-01-01T00:32:59.7362771Z ##[group]Run bash scripts/ci-status.sh "$(cat .ci-step 2>/dev/null || echo unknown)" failed
build	UNKNOWN STEP	2027-01-01T00:32:59.7365114Z ^[[36;1mbash scripts/ci-status.sh "$(cat .ci-step 2>/dev/null || echo unknown)" failed^[[0m
build	UNKNOWN STEP	2027-01-01T00:32:59.7418165Z shell: /usr/bin/bash -e {0}
build	UNKNOWN STEP	2027-01-01T00:32:59.7419488Z ##[endgroup]
build	UNKNOWN STEP	2027-01-01T00:32:59.7703153Z Author identity unknown
build	UNKNOWN STEP	2027-01-01T00:32:59.7704169Z 
build	UNKNOWN STEP	2027-01-01T00:32:59.7704646Z *** Please tell me who you are.
build	UNKNOWN STEP	2027-01-01T00:32:59.7705260Z 
build	UNKNOWN STEP	2027-01-01T00:32:59.7705543Z Run
build	UNKNOWN STEP	2027-01-01T00:32:59.7705892Z 
build	UNKNOWN STEP	2027-01-01T00:32:59.7706410Z   git config --global user.email "you@example.com"
build	UNKNOWN STEP	2027-01-01T00:32:59.7707520Z   git config --global user.name "Your Name"
build	UNKNOWN STEP	2027-01-01T00:32:59.7708239Z 
build	UNKNOWN STEP	2027-01-01T00:32:59.7709308Z to set your account's default identity.
build	UNKNOWN STEP	2027-01-01T00:32:59.7711190Z Omit --global to set the identity only in this repository.
build	UNKNOWN STEP	2027-01-01T00:32:59.7712250Z 
build	UNKNOWN STEP	2027-01-01T00:32:59.7713662Z fatal: empty ident name (for <runner@runnervmtxfie.ynhfsyjgpapuzn53rqkdcwwgpe.cx.internal.cloudapp.net>) not allowed
build	UNKNOWN STEP	2027-01-01T00:32:59.7717266Z ##[error]Process completed with exit code 128.
build	UNKNOWN STEP	2027-01-01T00:32:59.7912880Z Post job cleanup.
build	UNKNOWN STEP	2027-01-01T00:32:59.8653937Z [command]/usr/bin/git version
build	UNKNOWN STEP	2027-01-01T00:32:59.8697385Z git version 2.56.1
build	UNKNOWN STEP	2027-01-01T00:32:59.8733242Z Temporarily overriding HOME='/home/runner/work/_temp/01d6de86-2c25-49d7-b352-10d3009b275d' before making global git config changes
build	UNKNOWN STEP	2027-01-01T00:32:59.8736808Z Adding repository directory to the temporary git global config as a safe directory
build	UNKNOWN STEP	2027-01-01T00:32:59.8739398Z [command]/usr/bin/git config --global --add safe.directory /home/runner/work/-1/-1
build	UNKNOWN STEP	2027-01-01T00:32:59.8773343Z [command]/usr/bin/git config --local --name-only --get-regexp core\.sshCommand
build	UNKNOWN STEP	2027-01-01T00:32:59.8808026Z [command]/usr/bin/git submodule foreach --recursive sh -c "git config --local --name-only --get-regexp 'core\.sshCommand' && git config --local --unset-all 'core.sshCommand' || :"
build	UNKNOWN STEP	2027-01-01T00:32:59.9123994Z [command]/usr/bin/git config --local --name-only --get-regexp http\.https\:\/\/github\.com\/\.extraheader
build	UNKNOWN STEP	2027-01-01T00:32:59.9155681Z http.https://github.com/.extraheader
build	UNKNOWN STEP	2027-01-01T00:32:59.9165218Z [command]/usr/bin/git config --local --unset-all http.https://github.com/.extraheader
build	UNKNOWN STEP	2027-01-01T00:32:59.9208201Z [command]/usr/bin/git submodule foreach --recursive sh -c "git config --local --name-only --get-regexp 'http\.https\:\/\/github\.com\/\.extraheader' && git config --local --unset-all 'http.https://github.com/.extraheader' || :"
build	UNKNOWN STEP	2027-01-01T00:32:59.9482542Z [command]/usr/bin/git config --local --name-only --get-regexp ^includeIf\.gitdir:
build	UNKNOWN STEP	2027-01-01T00:32:59.9514539Z [command]/usr/bin/git submodule foreach --recursive git config --local --show-origin --name-only --get-regexp remote.origin.url
build	UNKNOWN STEP	2027-01-01T00:32:59.9896224Z Cleaning up orphan processes
build	UNKNOWN STEP	2027-01-01T00:33:00.0391481Z ##[warning]Node.js 20 is deprecated. The following actions target Node.js 20 but are being forced to run on Node.js 24: actions/checkout@v4, actions/upload-artifact@v4. For more information see: https://github.blog/changelog/2025-09-19-deprecation-of-node-20-on-github-actions-runners/
```

## Recent Build APK runs
2027-01-01T09:10:15Z in_progress/ e4da5aa #53117453103
2027-01-01T08:56:23Z completed/success fcd2cf8 #53116023836
2027-01-01T07:02:22Z completed/success e92fbe2 #53104228566
2027-01-01T06:27:17Z completed/success 0e1551c #53100546635
2027-01-01T06:26:23Z completed/cancelled fe3734c #53100455205
