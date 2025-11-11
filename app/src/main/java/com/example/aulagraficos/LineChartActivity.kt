package com.example.aulagraficos

import android.graphics.Color
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.aulagraficos.databinding.ActivityLineChartBinding
import com.github.mikephil.charting.components.XAxis
import com.github.mikephil.charting.data.Entry
import com.github.mikephil.charting.data.LineData
import com.github.mikephil.charting.data.LineDataSet
import com.github.mikephil.charting.interfaces.datasets.ILineDataSet

class LineChartActivity : AppCompatActivity() {
    private lateinit var binding: ActivityLineChartBinding
    // Rótulos para o Eixo X (meses)
    private val QUARTERS = arrayOf("T1/24", "T2/24", "T3/24", "T4/24", "T1/25", "T2/25")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLineChartBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val quarters = ChartDataProvider.QUARTERS

        setupLineChart(quarters)
        loadLineChartData()
    }

    private fun setupLineChart(labels: Array<String>) {
        // Configurações Gerais
        binding.lineChart.description.isEnabled = false // Remove a descrição
        binding.lineChart.setDrawGridBackground(false)
        binding.lineChart.setTouchEnabled(true)
        binding.lineChart.isDragEnabled = true
        binding.lineChart.setScaleEnabled(true)
        binding.lineChart.setPinchZoom(true)
        binding.lineChart.setBackgroundColor(Color.WHITE)
        // Configuração do Eixo X
        val xAxis = binding.lineChart.xAxis
        xAxis.position = XAxis.XAxisPosition.BOTTOM
        xAxis.setDrawGridLines(false) // Linhas de grade X desabilitadas
        xAxis.granularity = 1f
        xAxis.isGranularityEnabled = true
        // Reutilizamos o MonthAxisFormatter ou criamos um novo para trimestres
        xAxis.valueFormatter = MonthAxisFormatter(labels)
        xAxis.labelCount = labels.size
        // Configuração do Eixo Y (Esquerda)
        val leftAxis = binding.lineChart.axisLeft
        leftAxis.axisMinimum = 0f // Inicia o eixo Y em zero
        leftAxis.setDrawGridLines(true)
        // Formatador customizado para o Eixo Y (ex: adicionar 'k' para milhares)
        leftAxis.valueFormatter = ThousandsValueFormatter()
        // Configuração do Eixo Y (Direita)
        binding.lineChart.axisRight.isEnabled = false
        // Animação
        binding.lineChart.animateX(1000) // Animação no eixo X
    }

    private fun loadLineChartData() {
        // Dados de usuários ativos mensais (MAU - em milhares)
        val mauData = listOf(150f, 210f, 320f, 350f, 400f, 480f)
        val entries: ArrayList<Entry> = ArrayList()
        mauData.forEachIndexed { index, value ->
            // x: índice, y: valor (em milhares)
            entries.add(Entry(index.toFloat(), value))
        }
        // Criação do DataSet
        val dataSet = LineDataSet(entries, "Usuários Ativos (em milhares)")
        dataSet.color = Color.BLUE
        dataSet.lineWidth = 3f
        dataSet.setCircleColor(Color.BLUE)
        dataSet.setDrawCircleHole(false)
        dataSet.valueTextSize = 10f
        dataSet.valueFormatter = ThousandsValueFormatter() // Aplica o formatador nos
        //valores dos pontos
        // Preenchimento abaixo da linha (opcional)
        dataSet.setDrawFilled(true)
        dataSet.fillColor = Color.BLUE
        dataSet.fillAlpha = 50 // Transparência do preenchimento
        // Criação do Data e atribuição ao gráfico
        val dataSets: ArrayList<ILineDataSet> = ArrayList()
        dataSets.add(dataSet)
        val lineData = LineData(dataSets)
        binding.lineChart.data = lineData
        binding.lineChart.invalidate()
    }

}