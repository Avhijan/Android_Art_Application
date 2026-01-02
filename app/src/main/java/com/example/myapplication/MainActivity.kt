package com.example.myapplication

import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?)
    {

        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        val myCanvas = findViewById<MyCanvas>(R.id.myCanvas)
        val btnRed = findViewById<Button>(R.id.btnRed)
        val btnBlue = findViewById<Button>(R.id.btnBlue)
        val btnWhite = findViewById<Button>(R.id.btnWhite)
        val btnBlack = findViewById<Button>(R.id.btnBlack)
        val btnGreen = findViewById<Button>(R.id.btnGreen)
        val btnYellow = findViewById<Button>(R.id.btnYellow)


        btnRed.setOnClickListener {
            myCanvas.changeColor(android.graphics.Color.RED)
        }

        btnBlue.setOnClickListener {
            myCanvas.changeColor(android.graphics.Color.BLUE)
        }
        btnWhite.setOnClickListener {
            myCanvas.changeColor(android.graphics.Color.WHITE)
        }
        btnBlack.setOnClickListener {
            myCanvas.changeColor(android.graphics.Color.BLACK)
        }
        btnGreen.setOnClickListener {
            myCanvas.changeColor(android.graphics.Color.GREEN)
        }
        btnYellow.setOnClickListener {
            myCanvas.changeColor(android.graphics.Color.YELLOW)
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets

        }
    }
}