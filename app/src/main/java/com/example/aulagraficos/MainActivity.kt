package com.example.aulagraficos

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.aulagraficos.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btBarChart.setOnClickListener(){
            btBarChartOnClick()
        }
        binding.btLineChart.setOnClickListener(){
            btBarLineOnClick()
        }
        binding.btPieChart.setOnClickListener(){
            btPieChartOnClick()
        }
    }

    private fun btBarLineOnClick() {
        val intent = Intent(this, LineChartActivity::class.java)
        startActivity(intent)
    }
    private fun btBarChartOnClick() {
        val intent = Intent(this, BarchartActivity::class.java)
        startActivity(intent)
    }
    private fun btPieChartOnClick() {
        val intent = Intent(this, PieChartActivity::class.java)
        startActivity(intent)
    }
}