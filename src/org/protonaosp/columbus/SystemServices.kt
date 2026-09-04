/*
 * SPDX-FileCopyrightText: TheParasiteProject
 * SPDX-License-Identifier: GPL-3.0
 */

package org.protonaosp.columbus

import android.content.Context

inline fun <reified T : Any> Context.requireSystemService(): T =
    getSystemService(T::class.java) ?: error("${T::class.simpleName} not available")

inline fun <reified T : Any> Context.systemServiceOrNull(): T? = getSystemService(T::class.java)
