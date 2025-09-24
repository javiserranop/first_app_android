package com.example.androidmaster.imccalculator

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.androidmaster.R
import com.example.androidmaster.imccalculator.ImcCalculatorActivity.Companion.IMC_KEY

class ResultIMCActivity : AppCompatActivity() {

    private lateinit var tvResult: TextView
    private lateinit var tvIMC: TextView
    private lateinit var tvDescription: TextView
    private lateinit var btnRecalculate: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_result_imcactivity)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val result = intent.extras?.getDouble(IMC_KEY) ?: -1.0
        initComponents()
        initUI(result)
        initListeners()


    }

    private fun initListeners() {
        btnRecalculate.setOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }
    }

    private fun initUI(result: Double) {
        tvIMC.text = result.toString()
        when (result) {
            in 0.00..18.50 -> { //Bajo peso

                tvResult.text= getString(R.string.underweight)
                tvDescription.text= getString(R.string.description_underweight)
                tvResult.setTextColor(ContextCompat.getColor(this, R.color.peso_bajo))
            }
            in 18.51..24.99 -> { //Peso Normal

                tvResult.text=getString(R.string.normal)
                tvDescription.text=getString(R.string.description_normal)
                tvResult.setTextColor(ContextCompat.getColor(this, R.color.peso_normal))
            }
            in 25.00..29.99 -> { //Sobrepeso

                tvResult.text = getString(R.string.overweight)
                tvDescription.text = getString(R.string.description_overweight)
                tvResult.setTextColor(ContextCompat.getColor(this, R.color.sobrepeso))
            }
            in 30.00..99.99 -> { //obesidad

                tvResult.text = getString(R.string.obesity)
                tvDescription.text = getString(R.string.description_obesity)
                tvResult.setTextColor(ContextCompat.getColor(this, R.color.obesidad))
            }
            else -> { //Error}
                tvIMC.text = getString(R.string.error)
                tvResult.text =  getString(R.string.error)
                tvDescription.text =  getString(R.string.error)
                tvResult.setTextColor(ContextCompat.getColor(this, R.color.obesidad))
            }
        }
    }

    private fun initComponents() {
        tvResult = findViewById(R.id.tvResult)
        tvIMC = findViewById(R.id.tvIMC)
        tvDescription = findViewById(R.id.tvDescription)
        btnRecalculate= findViewById(R.id.btnRecalculate)
    }
}