/*
 * SPDX-FileCopyrightText: TheParasiteProject
 * SPDX-License-Identifier: GPL-3.0
 */

package com.graphium.quicktap.sensors

interface Sensor {
    fun isListening(): Boolean

    fun startListening()

    fun stopListening()
}
