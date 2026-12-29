# Safety Notes

## 3-Minute Auto Shutdown Timer

**Current status: KEEP THE TIMER. DO NOT REMOVE.**

The 3-minute automatic shutdown timer in `MasumAccessibilityService.java` is intentional and required for safety during development and testing.

- It prevents the screen reader from remaining active indefinitely during testing.
- If something goes wrong, the service shuts itself down instead of requiring a phone reset or manual recovery.
- Do **not** remove `SAFETY_TIMEOUT_MS`, `SAFETY_WARNING_MS`, `safetyHandler`, `safetyWarning`, or `safetyShutdown` while the app is still being tested.
- Any removal must be a deliberate decision, not an accidental edit.

## When Removal Is Allowed

The timer may be removed **only after the app is fully complete and stable**, meaning:

- Screen reader announcements work reliably across common apps.
- Focus, window changes, and content changes are announced correctly.
- No crashes or freezes occur during normal use.
- The app has been tested long enough to confirm it does not need the automatic safety shutdown.

## How To Remove The Timer (Future Procedure)

1. Open `app/src/main/java/com/masum/screenreader/MasumAccessibilityService.java`.
2. Remove the constants `SAFETY_TIMEOUT_MS` and `SAFETY_WARNING_MS`.
3. Remove the `safetyHandler`, `safetyWarning`, and `safetyShutdown` fields.
4. Remove the two `safetyHandler.postDelayed(...)` calls from `onServiceConnected()`.
5. Remove the `safetyHandler.removeCallbacks(...)` calls from `onDestroy()`.
6. Remove the now-unused `Handler` and `Looper` imports.
7. Change the startup announcement from "তিন মিনিট পর বন্ধ হবে" to a message without the timer.
8. Build a new APK and test it on the device.
9. Update this note to record the removal date and reason.

## Important Reminder

Do not remove the timer just because the app looks finished. Remove it only after confirming the app is genuinely complete and stable. Until then, this safety timer stays in place.
