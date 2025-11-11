package com.example.aulagraficos

import com.github.mikephil.charting.formatter.ValueFormatter
import java.text.DecimalFormat


class ThousandsValueFormatter: ValueFormatter() {
    private val format = DecimalFormat(" #, #0")
    override fun getFormattedValue(value: Float): String {
        return if (value >= 1000) {
            "${format.format(value / 1000)}k"
        } else {
            format.format(value)
        }
    }
}