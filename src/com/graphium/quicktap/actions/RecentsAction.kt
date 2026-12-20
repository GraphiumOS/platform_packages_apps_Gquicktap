/*
 * SPDX-FileCopyrightText: TheParasiteProject
 * SPDX-License-Identifier: GPL-3.0
 */

package com.graphium.quicktap.actions

import android.content.Context
import android.view.KeyEvent

class RecentsAction(context: Context) : SendKeyCodeAction(context, KeyEvent.KEYCODE_APP_SWITCH) {
    override fun canRun() = isDeviceInteractiveAndUnlocked(context)

    override fun canRunWhenScreenOff() = false
}
