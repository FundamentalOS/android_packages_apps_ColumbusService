/*
 * SPDX-FileCopyrightText: TheParasiteProject
 * SPDX-License-Identifier: GPL-3.0
 */

package org.protonaosp.columbus.actions

import android.app.KeyguardManager
import android.content.Context
import android.os.PowerManager
import org.protonaosp.columbus.requireSystemService

fun isDeviceInteractiveAndUnlocked(context: Context): Boolean {
    val pm: PowerManager = context.requireSystemService<PowerManager>()
    val km: KeyguardManager = context.requireSystemService<KeyguardManager>()
    return pm.isInteractive && !km.isDeviceLocked
}
