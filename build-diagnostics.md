# Build diagnostics

- checked (UTC): 2026-12-31T20:35:22Z
- latest commit: 441a131 ci: update build diagnostics [skip ci] (2026-12-31T20:35:09Z)
- latest build run: 53034278160 (684555a444623934d81db1853dc11306646d24c3)

## build-apk.yml state
state: active

## Latest build run jobs
job: build - in_progress/

## Latest build run steps
- build / Set up job: completed/success
- build / Run actions/checkout@v4: completed/success
- build / Apply Bengali TTS and focus fixes: completed/success
- build / Prefer Indian Bengali female voice: completed/success
- build / Prepare status tracking: completed/success
- build / Initialize build status: completed/success
- build / Set app version from run number: completed/success
- build / Set up Java: in_progress/null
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
- Diagnosis: **BUILD STUCK AT STEP — Set up Gradle**
- Runner assigned: yes (GitHub Actions 1000001316)
- Current step: Set up Gradle
- Running for: 0 minutes

## Last failed run analysis
- Failed run: #53025623690 (982fcdc1098fd2117ed91c36077fcff24ee82d5a)
- Failed at: build / Apply Bengali TTS and focus fixes

### Error lines
```text
build	UNKNOWN STEP	2026-12-31T19:30:08.3190151Z error: failed to push some refs to 'https://github.com/masum425357-lab/-1'
build	UNKNOWN STEP	2026-12-31T19:30:08.3712329Z     raise CalledProcessError(retcode, process.args,
build	UNKNOWN STEP	2026-12-31T19:30:08.3712784Z subprocess.CalledProcessError: Command '['git', 'push']' returned non-zero exit status 1.
build	UNKNOWN STEP	2026-12-31T19:30:08.3853187Z ##[error]Process completed with exit code 1.
build	UNKNOWN STEP	2026-12-31T19:30:08.5241688Z ##[group]Run ./scripts/ci-status.sh "$(cat .ci-step 2>/dev/null || echo unknown)" failed
build	UNKNOWN STEP	2026-12-31T19:30:08.5242273Z ^[[36;1m./scripts/ci-status.sh "$(cat .ci-step 2>/dev/null || echo unknown)" failed^[[0m
build	UNKNOWN STEP	2026-12-31T19:30:08.5396907Z /home/runner/work/_temp/a95b3f22-e06a-4bee-8321-737da99fd524.sh: line 1: ./scripts/ci-status.sh: Permission denied
build	UNKNOWN STEP	2026-12-31T19:30:08.5402774Z ##[error]Process completed with exit code 126.
```

### Log tail
```text
build	UNKNOWN STEP	2026-12-31T19:30:07.0391873Z ^[[36;1m                .setContentType(AudioAttributes.CONTENT_TYPE_SPEECH)^[[0m
build	UNKNOWN STEP	2026-12-31T19:30:07.0392064Z ^[[36;1m                .build());^[[0m
build	UNKNOWN STEP	2026-12-31T19:30:07.0392268Z ^[[36;1m        String language = android.provider.Settings.Secure.getString(^[[0m
build	UNKNOWN STEP	2026-12-31T19:30:07.0392565Z ^[[36;1m                getContentResolver(), android.provider.Settings.Secure.TTS_DEFAULT_LANG);^[[0m
build	UNKNOWN STEP	2026-12-31T19:30:07.0392807Z ^[[36;1m        if (!"bn".equals(language)) {^[[0m
build	UNKNOWN STEP	2026-12-31T19:30:07.0392991Z ^[[36;1m            int result = tts.setLanguage(Locale.ENGLISH);^[[0m
build	UNKNOWN STEP	2026-12-31T19:30:07.0393275Z ^[[36;1m            if (result == TextToSpeech.LANG_MISSING_DATA || result == TextToSpeech.LANG_NOT_SUPPORTED) {^[[0m
build	UNKNOWN STEP	2026-12-31T19:30:07.0393548Z ^[[36;1m                tts.setLanguage(Locale.getDefault());^[[0m
build	UNKNOWN STEP	2026-12-31T19:30:07.0393716Z ^[[36;1m            }^[[0m
build	UNKNOWN STEP	2026-12-31T19:30:07.0393836Z ^[[36;1m        }^[[0m
build	UNKNOWN STEP	2026-12-31T19:30:07.0393965Z ^[[36;1m        applySpeechSettings();^[[0m
build	UNKNOWN STEP	2026-12-31T19:30:07.0394120Z ^[[36;1m        ttsReady = true;^[[0m
build	UNKNOWN STEP	2026-12-31T19:30:07.0394268Z ^[[36;1m        if ("bn".equals(language)) {^[[0m
build	UNKNOWN STEP	2026-12-31T19:30:07.0394493Z ^[[36;1m            speak("মাসুম স্ক্রিন রিডার চালু হয়েছে, তিন মিনিট পর বন্ধ হবে", true);^[[0m
build	UNKNOWN STEP	2026-12-31T19:30:07.0394692Z ^[[36;1m        } else {^[[0m
build	UNKNOWN STEP	2026-12-31T19:30:07.0394900Z ^[[36;1m            speak("Masum Screen Reader is on. It will stop after three minutes.", true);^[[0m
build	UNKNOWN STEP	2026-12-31T19:30:07.0395125Z ^[[36;1m        }^[[0m
build	UNKNOWN STEP	2026-12-31T19:30:07.0395610Z ^[[36;1m    }, engine);^[[0m
build	UNKNOWN STEP	2026-12-31T19:30:07.0395734Z ^[[36;1m}^[[0m
build	UNKNOWN STEP	2026-12-31T19:30:07.0395840Z ^[[36;1m^[[0m
build	UNKNOWN STEP	2026-12-31T19:30:07.0395938Z ^[[36;1m'''^[[0m
build	UNKNOWN STEP	2026-12-31T19:30:07.0396071Z ^[[36;1ms = s.replace(marker, method + marker, 1)^[[0m
build	UNKNOWN STEP	2026-12-31T19:30:07.0396237Z ^[[36;1mp.write_text(s)^[[0m
build	UNKNOWN STEP	2026-12-31T19:30:07.0396377Z ^[[36;1mprint('Google TTS startup applied')^[[0m
build	UNKNOWN STEP	2026-12-31T19:30:07.0396648Z ^[[36;1mPY^[[0m
build	UNKNOWN STEP	2026-12-31T19:30:07.0458608Z shell: /usr/bin/bash -e {0}
build	UNKNOWN STEP	2026-12-31T19:30:07.0458764Z ##[endgroup]
build	UNKNOWN STEP	2026-12-31T19:30:07.0650547Z Google TTS startup already applied
build	UNKNOWN STEP	2026-12-31T19:30:07.0708469Z ##[group]Run python3 scripts/apply-fixes.py
build	UNKNOWN STEP	2026-12-31T19:30:07.0708690Z ^[[36;1mpython3 scripts/apply-fixes.py^[[0m
build	UNKNOWN STEP	2026-12-31T19:30:07.0741994Z shell: /usr/bin/bash -e {0}
build	UNKNOWN STEP	2026-12-31T19:30:07.0742146Z ##[endgroup]
build	UNKNOWN STEP	2026-12-31T19:30:07.1087531Z [main eeeffd9] Persist fast file navigation fixes [skip ci]
build	UNKNOWN STEP	2026-12-31T19:30:07.1087961Z  1 file changed, 2 insertions(+)
build	UNKNOWN STEP	2026-12-31T19:30:08.3188702Z To https://github.com/masum425357-lab/-1
build	UNKNOWN STEP	2026-12-31T19:30:08.3189489Z  ! [remote rejected] main -> main (cannot lock ref 'refs/heads/main': is at 056234b392c9cd2edab0afb06b3299b512eed3ec but expected 982fcdc1098fd2117ed91c36077fcff24ee82d5a)
build	UNKNOWN STEP	2026-12-31T19:30:08.3190151Z error: failed to push some refs to 'https://github.com/masum425357-lab/-1'
build	UNKNOWN STEP	2026-12-31T19:30:08.3709802Z Traceback (most recent call last):
build	UNKNOWN STEP	2026-12-31T19:30:08.3711119Z   File "/home/runner/work/-1/-1/scripts/apply-fixes.py", line 237, in <module>
build	UNKNOWN STEP	2026-12-31T19:30:08.3711643Z     subprocess.run(['git', 'push'], check=True)
build	UNKNOWN STEP	2026-12-31T19:30:08.3711908Z     ~~~~~~~~~~~~~~^^^^^^^^^^^^^^^^^^^^^^^^^^^^^
build	UNKNOWN STEP	2026-12-31T19:30:08.3712097Z   File "/usr/lib/python3.14/subprocess.py", line 578, in run
build	UNKNOWN STEP	2026-12-31T19:30:08.3712329Z     raise CalledProcessError(retcode, process.args,
build	UNKNOWN STEP	2026-12-31T19:30:08.3712518Z                              output=stdout, stderr=stderr)
build	UNKNOWN STEP	2026-12-31T19:30:08.3712784Z subprocess.CalledProcessError: Command '['git', 'push']' returned non-zero exit status 1.
build	UNKNOWN STEP	2026-12-31T19:30:08.3853187Z ##[error]Process completed with exit code 1.
build	UNKNOWN STEP	2026-12-31T19:30:08.3948051Z ##[group]Run actions/upload-artifact@v4
build	UNKNOWN STEP	2026-12-31T19:30:08.3948232Z with:
build	UNKNOWN STEP	2026-12-31T19:30:08.3948364Z   name: build-log
build	UNKNOWN STEP	2026-12-31T19:30:08.3948498Z   path: build.log
build	UNKNOWN STEP	2026-12-31T19:30:08.3948617Z   if-no-files-found: ignore
build	UNKNOWN STEP	2026-12-31T19:30:08.3948754Z   compression-level: 6
build	UNKNOWN STEP	2026-12-31T19:30:08.3948875Z   overwrite: false
build	UNKNOWN STEP	2026-12-31T19:30:08.3948997Z   include-hidden-files: false
build	UNKNOWN STEP	2026-12-31T19:30:08.3949134Z ##[endgroup]
build	UNKNOWN STEP	2026-12-31T19:30:08.5046398Z (node:2264) [DEP0040] DeprecationWarning: The `punycode` module is deprecated. Please use a userland alternative instead.
build	UNKNOWN STEP	2026-12-31T19:30:08.5047106Z (Use `node --trace-deprecation ...` to show where the warning was created)
build	UNKNOWN STEP	2026-12-31T19:30:08.5058077Z No files were found with the provided path: build.log. No artifacts will be uploaded.
build	UNKNOWN STEP	2026-12-31T19:30:08.5241688Z ##[group]Run ./scripts/ci-status.sh "$(cat .ci-step 2>/dev/null || echo unknown)" failed
build	UNKNOWN STEP	2026-12-31T19:30:08.5242273Z ^[[36;1m./scripts/ci-status.sh "$(cat .ci-step 2>/dev/null || echo unknown)" failed^[[0m
build	UNKNOWN STEP	2026-12-31T19:30:08.5287410Z shell: /usr/bin/bash -e {0}
build	UNKNOWN STEP	2026-12-31T19:30:08.5287599Z ##[endgroup]
build	UNKNOWN STEP	2026-12-31T19:30:08.5396907Z /home/runner/work/_temp/a95b3f22-e06a-4bee-8321-737da99fd524.sh: line 1: ./scripts/ci-status.sh: Permission denied
build	UNKNOWN STEP	2026-12-31T19:30:08.5402774Z ##[error]Process completed with exit code 126.
build	UNKNOWN STEP	2026-12-31T19:30:08.5484287Z Post job cleanup.
build	UNKNOWN STEP	2026-12-31T19:30:08.6068994Z [command]/usr/bin/git version
build	UNKNOWN STEP	2026-12-31T19:30:08.6104752Z git version 2.56.1
build	UNKNOWN STEP	2026-12-31T19:30:08.6132526Z Temporarily overriding HOME='/home/runner/work/_temp/4a222ba4-a167-4628-81ef-2a873a206efd' before making global git config changes
build	UNKNOWN STEP	2026-12-31T19:30:08.6133293Z Adding repository directory to the temporary git global config as a safe directory
build	UNKNOWN STEP	2026-12-31T19:30:08.6135847Z [command]/usr/bin/git config --global --add safe.directory /home/runner/work/-1/-1
build	UNKNOWN STEP	2026-12-31T19:30:08.6176449Z [command]/usr/bin/git config --local --name-only --get-regexp core\.sshCommand
build	UNKNOWN STEP	2026-12-31T19:30:08.6211645Z [command]/usr/bin/git submodule foreach --recursive sh -c "git config --local --name-only --get-regexp 'core\.sshCommand' && git config --local --unset-all 'core.sshCommand' || :"
build	UNKNOWN STEP	2026-12-31T19:30:08.6488168Z [command]/usr/bin/git config --local --name-only --get-regexp http\.https\:\/\/github\.com\/\.extraheader
build	UNKNOWN STEP	2026-12-31T19:30:08.6514222Z http.https://github.com/.extraheader
build	UNKNOWN STEP	2026-12-31T19:30:08.6523311Z [command]/usr/bin/git config --local --unset-all http.https://github.com/.extraheader
build	UNKNOWN STEP	2026-12-31T19:30:08.6557237Z [command]/usr/bin/git submodule foreach --recursive sh -c "git config --local --name-only --get-regexp 'http\.https\:\/\/github\.com\/\.extraheader' && git config --local --unset-all 'http.https://github.com/.extraheader' || :"
build	UNKNOWN STEP	2026-12-31T19:30:08.6815434Z [command]/usr/bin/git config --local --name-only --get-regexp ^includeIf\.gitdir:
build	UNKNOWN STEP	2026-12-31T19:30:08.6844366Z [command]/usr/bin/git submodule foreach --recursive git config --local --show-origin --name-only --get-regexp remote.origin.url
build	UNKNOWN STEP	2026-12-31T19:30:08.7186645Z Cleaning up orphan processes
build	UNKNOWN STEP	2026-12-31T19:30:08.7448592Z ##[warning]Node.js 20 is deprecated. The following actions target Node.js 20 but are being forced to run on Node.js 24: actions/checkout@v4, actions/upload-artifact@v4. For more information see: https://github.blog/changelog/2025-09-19-deprecation-of-node-20-on-github-actions-runners/
```

## Recent Build APK runs
2026-12-31T20:34:57Z in_progress/ 684555a #53034278160
2026-12-31T20:34:07Z completed/cancelled d16f792 #53034168080
2026-12-31T20:33:26Z completed/cancelled ab67a23 #53034077730
2026-12-31T20:32:29Z completed/cancelled ce57734 #53033949474
2026-12-31T20:21:00Z completed/success 6f99143 #53032441377
