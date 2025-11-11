package com.example.aulagraficos

import com.github.mikephil.charting.data.BarEntry
import com.github.mikephil.charting.data.Entry
import com.github.mikephil.charting.data.PieEntry

data class VendaMensal(val mes: String, val valor: Float)
data class UsuariosAtivos(val mes: String, val valor: Float)
data class Gasto(val categoria: String, val valor: Float)


object ChartDataProvider {
    // BarChart Data (Vendas Mensais) -
    private val salesDataRaw = listOf(
        VendaMensal("Jan", 35f),
        VendaMensal("Fev", 60f),
        VendaMensal("Mar", 45f),
        VendaMensal("Abr", 75f),
        VendaMensal("Mai", 50f),
        VendaMensal("Jun", 90f)
    )
    val MONTHS = salesDataRaw.map { it.mes }.toTypedArray()

    // Converte os dados brutos em BarEntry (lógica de conversão)
    fun getBarChartEntries(): List<BarEntry> {
        return salesDataRaw.mapIndexed { index, venda ->
            BarEntry(index.toFloat(), venda.valor)
        }
    }

    // - LineChart Data (Usuários Ativos - MAU) -
    private val mauDataRaw = listOf(
        UsuariosAtivos("T1/24", 150f),
        UsuariosAtivos("T2/24", 210f),
        UsuariosAtivos("T3/24", 320f),
        UsuariosAtivos("T4/24", 350f),
        UsuariosAtivos("T1/25", 400f),
        UsuariosAtivos("T2/25", 480f)
    )
    val QUARTERS = mauDataRaw.map { it.mes }.toTypedArray()
    fun getLineChartEntries(): List<Entry> {
        return mauDataRaw.mapIndexed { index, mau ->
            Entry(index.toFloat(), mau.valor)
        }
    }

    // - PieChart Data (Gastos) -
    private val expenseDataRaw = listOf(
        Gasto("Aluguel", 3500f),
        Gasto("Alimentação", 1200f),
        Gasto("Transporte", 450f),
        Gasto("Lazer", 300f),
        Gasto("Contas", 750f)
    )
    val GASTOS = expenseDataRaw.map { it.categoria }.toTypedArray()
    fun getPieChartEntries(): List<PieEntry> {
        return expenseDataRaw.map { gasto ->
            PieEntry(gasto.valor, gasto.categoria)
        }
    }

}