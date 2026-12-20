/*
 * SPDX-FileCopyrightText: TheParasiteProject
 * SPDX-License-Identifier: GPL-3.0
 */

package com.graphium.quicktap.sensors

abstract class QuickTapSensor : Sensor {
    interface Listener {
        fun onGestureDetected(sensor: QuickTapSensor, msg: Int)
    }

    private var listener: Listener? = null

    fun reportGestureDetected(msg: Int) {
        listener?.onGestureDetected(this, msg)
    }

    fun setGestureListener(listener: Listener?) {
        this.listener = listener
    }

    open fun updateSensitivity(sensitivity: Float) {}
}
