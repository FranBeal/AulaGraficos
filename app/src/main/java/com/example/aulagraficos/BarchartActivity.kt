package com.example.aulagraficos

import android.graphics.Color
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.aulagraficos.databinding.ActivityBarchartBinding
import com.github.mikephil.charting.components.XAxis
import com.github.mikephil.charting.data.BarData
import com.github.mikephil.charting.data.BarDataSet
import com.github.mikephil.charting.data.Entry
import com.github.mikephil.charting.highlight.Highlight
import com.github.mikephil.charting.listener.OnChartValueSelectedListener

class BarchartActivity : AppCompatActivity() {
    private lateinit var binding: ActivityBarchartBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityBarchartBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // O array MONTHS vem do provedor
        val months = ChartDataProvider.MONTHS

        setupBarChart(months)

        loadBarChartData()

        setupChartInteraction(months)
    }

    private fun setupBarChart(labels: Array<String>) {
        // 1. Configurações Gerais
        binding.barChart.description.isEnabled = false // Remove a descrição padrão
        binding.barChart.setTouchEnabled(true)
        binding.barChart.isDragEnabled = true
        binding.barChart.setScaleEnabled(true) // Habilita zoom
        binding.barChart.setPinchZoom(false)
        // 2. Animação
        binding.barChart.animateY(1500) // Anima o gráfico em 1.5 segundos
        // 3. Configuração do Eixo X
        val xAxis = binding.barChart.xAxis
        xAxis.position = XAxis.XAxisPosition.BOTTOM // Rótulos na parte inferior
        xAxis.setDrawGridLines(false) // Remove as linhas de grade verticais
        xAxis.granularity = 1f // Define o intervalo mínimo entre os valores (importante
        //para rótulos de texto)
        xAxis.isGranularityEnabled = true

        // Usa o array de rótulos do provedor
        xAxis.valueFormatter = MonthAxisFormatter(labels)
        xAxis.labelCount = labels.size

        // 4. Configuração do Eixo Y (Esquerda)
        val leftAxis = binding.barChart.axisLeft
        leftAxis.setDrawGridLines(true)
        leftAxis.axisMinimum = 0f // Inicia o eixo Y em 0
        leftAxis.textColor = Color.DKGRAY
        // 5. Configuração do Eixo Y (Direita) - Desabilitado neste caso
        binding.barChart.axisRight.isEnabled = false

    }

    private fun loadBarChartData() {
        // 1. Chama a lógica de negócio para obter entradas prontas
        val entries = ChartDataProvider.getBarChartEntries()
        // Criação do DataSet
        val dataSet = BarDataSet(entries, "Vendas Mensais (Milhões)")
        dataSet.color = Color.parseColor("#4CAF50") // Cor verde para as barras
        dataSet.valueTextColor = Color.BLACK // Cor do texto dos valores
        dataSet.valueTextSize = 12f
        // Criação do Data e atribuição ao gráfico
        val barData = BarData(dataSet)
        barData.barWidth = 0.8f // Largura das barras
        binding.barChart.data = barData
        binding.barChart.invalidate() // Força o redesenho do gráfico
    }

    private fun setupChartInteraction(labels: Array<String>) {
        binding.barChart.setOnChartValueSelectedListener(object : OnChartValueSelectedListener {
            override fun onValueSelected(e: Entry?, h: Highlight?) {
                if(e != null) {
                    val xIndex = e.x.toInt()
                    // Usa o array de rótulos passado para a função
                    val month = labels[xIndex]
                    val value = e.y
                    binding.tvFeedback.text = "Mês: $month | Venda: R$ ${value}M"
                }
            }
            override fun onNothingSelected() {
                binding.tvFeedback.setText(R.string.feedback_inicial)
            }
        })
    }
}