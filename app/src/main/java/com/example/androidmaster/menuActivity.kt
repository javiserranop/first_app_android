package com.example.androidmaster

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.androidmaster.firstapp.FirstAppActivity
import com.example.androidmaster.imccalculator.ImcCalculatorActivity
import com.example.androidmaster.settings.SettingsActivity
import com.example.androidmaster.superheroapp.SuperHeroListActivity
import com.example.androidmaster.todoapp.TodoActivity

class menuActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_menu)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val btnSaludo = findViewById<Button>(R.id.btnSaludo)
        // Llama a navigateToSaludo() cuando se haga clic en el botón
        btnSaludo.setOnClickListener { navigateToSaludo() }

        val btnIMCApp = findViewById<Button>(R.id.btnIMCApp)
        btnIMCApp.setOnClickListener { navigateToIMCApp() }

        val btnTODO = findViewById<Button>(R.id.btnTODO)
        btnTODO.setOnClickListener { navigateToTodoApp() }

        val btnSuperHero = findViewById<Button>(R.id.btnSuperHero)
        btnSuperHero.setOnClickListener { navigateToSuperHeroApp() }
        val btnSettings = findViewById<Button>(R.id.btnSettings)
        btnSettings.setOnClickListener { navigateToSettings() }

    }

    private fun navigateToTodoApp() {
        val intent = Intent(this, TodoActivity::class.java)
        startActivity(intent)
    }

    private fun navigateToSaludo() {
        val intent = Intent(this, FirstAppActivity::class.java)
        startActivity(intent)
    }
}

private fun menuActivity.navigateToSettings() {
    val intent = Intent(this, SettingsActivity::class.java)
    startActivity(intent)
}

private fun menuActivity.navigateToSuperHeroApp() {
val intent = Intent(this, SuperHeroListActivity::class.java)
startActivity(intent)}

private fun menuActivity.navigateToIMCApp() {
    val intent = Intent(this, ImcCalculatorActivity::class.java)
    startActivity(intent)
}

