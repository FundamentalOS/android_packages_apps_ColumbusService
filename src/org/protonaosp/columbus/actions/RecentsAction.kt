/*
 * SPDX-FileCopyrightText: TheParasiteProject
 * SPDX-License-Identifier: GPL-3.0
 */

package org.protonaosp.columbus.actions

import android.content.Context
import android.view.KeyEvent

// Toggle the recents/overview screen.
//
// The upstream implementation called IStatusBarService#toggleRecentApps(), a
// method that only exists on TheParasiteProject's frameworks/base fork. On a
// stock AOSP/LineageOS base that method is absent (toggleRecentApps lives on the
// internal IStatusBar callback interface, not on IStatusBarService), so calling
// it fails to compile. Instead we inject KEYCODE_APP_SWITCH, which
// PhoneWindowManager maps to toggleRecentApps() on short press. This reuses the
// already-present INJECT_EVENTS permission and the SendKeyCodeAction injection
// path, requiring no frameworks/base modification.
class RecentsAction(context: Context) :
    SendKeyCodeAction(context, KeyEvent.KEYCODE_APP_SWITCH) {

    override fun canRun() = isDeviceInteractiveAndUnlocked(context)

    override fun canRunWhenScreenOff() = false
}
