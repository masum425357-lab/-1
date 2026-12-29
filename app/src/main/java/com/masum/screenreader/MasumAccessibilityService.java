package com.masum.screenreader;

import android.accessibilityservice.AccessibilityService;
import android.view.accessibility.AccessibilityEvent;

public class MasumAccessibilityService extends AccessibilityService {
    @Override
    public void onAccessibilityEvent(AccessibilityEvent event) {
        // Screen reading logic will be added in the next development phase.
    }

    @Override
    public void onInterrupt() {
    }
}
