package com.example.aulagraficos

import com.github.mikephil.charting.formatter.ValueFormatter

class MonthAxisFormatter(private val labels: Array<String>) : ValueFormatter() {
    override fun getFormattedValue(value: Float): String {
        val index = value.toInt()
        // Retorna o rótulo se o índice for válido, caso contrário, retorna uma string
        //vazia
        return if (index >= 0 && index < labels.size) {
            labels[index]
        } else {
            ""
        }
    }
}