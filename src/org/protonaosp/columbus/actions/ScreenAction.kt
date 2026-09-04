/*
 * SPDX-FileCopyrightText: The Proton AOSP Project
 * SPDX-FileCopyrightText: TheParasiteProject
 * SPDX-License-Identifier: GPL-3.0
 */

package org.protonaosp.columbus.actions

import android.content.Context
import android.os.PowerManager
import android.os.SystemClock
import org.protonaosp.columbus.requireSystemService

class ScreenAction(context: Context) : Action(context) {
    val pm: PowerManager = context.requireSystemService<PowerManager>()

    override fun run() {
        if (pm.isInteractive) {
            pm.goToSleep(
                SystemClock.uptimeMillis(),
                PowerManager.GO_TO_SLEEP_REASON_POWER_BUTTON,
                0,
            )
        } else {
            pm.wakeUp(
                SystemClock.uptimeMillis(),
                PowerManager.WAKE_REASON_GESTURE,
                "org.protonaosp.columbus:GESTURE",
            )
        }
    }
}
