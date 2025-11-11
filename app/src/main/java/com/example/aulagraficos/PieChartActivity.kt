package com.example.aulagraficos

import android.graphics.Color
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.aulagraficos.databinding.ActivityPieChartBinding
import com.github.mikephil.charting.data.PieData
import com.github.mikephil.charting.data.PieDataSet
import com.github.mikephil.charting.formatter.PercentFormatter
import com.github.mikephil.charting.utils.ColorTemplate

class PieChartActivity : AppCompatActivity() {
    private lateinit var binding: ActivityPieChartBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityPieChartBinding.inflate(layoutInflater)
        setContentView(binding.root)
        val gastos = ChartDataProvider.GASTOS
        setupPieChart()
        loadPieChartData(gastos)
    }

    private fun setupPieChart() {
        // Configurações Gerais
        binding.pieChart.description.isEnabled = false // Remove a descrição
        binding.pieChart.isDrawHoleEnabled = true // Habilita o "buraco" central (Donut Chart)
        binding.pieChart.setHoleColor(Color.WHITE)
        binding.pieChart.transparentCircleRadius =
            58f // Raio do círculo transparente ao redor do buraco
        binding.pieChart.holeRadius = 55f // Raio do buraco central
        // Configuração do Texto Central
        binding.pieChart.setDrawCenterText(true)
        binding.pieChart.centerText = "Gastos" // Texto que aparece no centro do donut
        binding.pieChart.setCenterTextColor(Color.BLACK)
        binding.pieChart.setCenterTextSize(16f)
        // Configuração dos Rótulos (Entradas)
        binding.pieChart.setEntryLabelColor(Color.BLACK) // Cor do texto dos rótulos
        binding.pieChart.setEntryLabelTextSize(12f)
        // Configuração da Legenda
        val legend = binding.pieChart.legend
        legend.verticalAlignment =
            com.github.mikephil.charting.components.Legend.LegendVerticalAlignment.BOTTOM
        legend.horizontalAlignment =
            com.github.mikephil.charting.components.Legend.LegendHorizontalAlignment.LEFT
        legend.orientation =
            com.github.mikephil.charting.components.Legend.LegendOrientation.HORIZONTAL
        legend.setDrawInside(false) // Desenha a legenda fora do gráfico
    }

    private fun loadPieChartData(labels: Array<String>) {
        // 1. Chama a lógica de negócio para obter entradas prontas
        val entries = ChartDataProvider.getPieChartEntries()
        // Criação do DataSet
        val dataSet = PieDataSet(entries, "Categorias")
        // Cores
        // Uso de cores pré-definidas da biblioteca
        val colors: ArrayList<Int> = ArrayList()
        colors.addAll(ColorTemplate.COLORFUL_COLORS.toList())
        colors.addAll(ColorTemplate.JOYFUL_COLORS.toList())
        dataSet.colors = colors
        // Configuração do DataSet
        dataSet.sliceSpace = 2f // Espaço entre as fatias
        dataSet.selectionShift = 5f // Afasta a fatia selecionada
        dataSet.valueLinePart1OffsetPercentage = 80f // Distância do rótulo
        //dataSet.valueLinePart1Length = 0.2f
        //dataSet.valueLinePart2Length = 0.4f
        // dataSet.setUsingSliceColorAsValueLineColor(true)
        // Linha do rótulo com a cor da fatia
        // Criação do Data
        val pieData = PieData(dataSet)
        // Formata os valores para porcentagem
        pieData.setValueFormatter(PercentFormatter(binding.pieChart))
        pieData.setValueTextSize(14f)
        pieData.setValueTextColor(Color.BLACK)
        // Atribuição e Animação
        binding.pieChart.data = pieData
        binding.pieChart.setUsePercentValues(true) // Mostra os valores como porcentagem (afeta o formatador)
        binding.pieChart.animateY(1400)
        binding.pieChart.invalidate() // Força o redesenho
    }
}