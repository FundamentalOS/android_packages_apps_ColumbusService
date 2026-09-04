/*
 * SPDX-FileCopyrightText: The Proton AOSP Project
 * SPDX-FileCopyrightText: TheParasiteProject
 * SPDX-License-Identifier: GPL-3.0
 */

package org.protonaosp.columbus.actions

import android.content.Context
import android.os.Handler
import android.os.Looper
import android.os.PowerManager
import android.view.WindowManager
import com.android.internal.util.ScreenshotHelper
import org.protonaosp.columbus.requireSystemService

class ScreenshotAction(context: Context) : Action(context) {
    val helper = ScreenshotHelper(context)
    private val handler = Handler.createAsync(Looper.getMainLooper())
    val pm: PowerManager = context.requireSystemService<PowerManager>()

    override fun canRun() = pm.isInteractive

    override fun canRunWhenScreenOff() = false

    override fun run() {
        helper.takeScreenshot(WindowManager.ScreenshotSource.SCREENSHOT_OTHER, handler, null)
    }
}
