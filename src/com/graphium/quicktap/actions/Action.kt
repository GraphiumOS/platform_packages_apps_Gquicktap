/*
 * SPDX-FileCopyrightText: The Proton AOSP Project
 * SPDX-FileCopyrightText: TheParasiteProject
 * SPDX-License-Identifier: GPL-3.0-or-later
 */

package com.graphium.quicktap.actions

import android.content.Context

abstract class Action(val context: Context) {
    open fun canRun() = true

    open fun canRunWhenScreenOff() = true

    abstract fun run()

    open fun destroy() {}
}
