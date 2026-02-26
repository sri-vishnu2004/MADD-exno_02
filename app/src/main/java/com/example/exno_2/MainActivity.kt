package com.example.exno_2

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val editValue1 = findViewById<EditText>(R.id.edit_value1)
        val editValue2 = findViewById<EditText>(R.id.edit_value2)
        val editResult = findViewById<EditText>(R.id.edit_result)

        val btnAdd = findViewById<Button>(R.id.btn_add)
        val btnSub = findViewById<Button>(R.id.btn_sub)
        val btnMul = findViewById<Button>(R.id.btn_mul)
        val btnDiv = findViewById<Button>(R.id.btn_div)
        val btnMod = findViewById<Button>(R.id.btn_mod)

        fun calculate(operation: (Double, Double) -> Double) {
            val val1Str = editValue1.text.toString()
            val val2Str = editValue2.text.toString()

            if (val1Str.isEmpty() || val2Str.isEmpty()) {
                Toast.makeText(this, "Please enter both values", Toast.LENGTH_SHORT).show()
                return
            }

            val val1 = val1Str.toDouble()
            val val2 = val2Str.toDouble()

            try {
                val result = operation(val1, val2)
                editResult.setText(result.toString())
            } catch (e: Exception) {
                Toast.makeText(this, "Error: ${e.message}", Toast.LENGTH_SHORT).show()
            }
        }

        btnAdd.setOnClickListener { calculate { a, b -> a + b } }
        btnSub.setOnClickListener { calculate { a, b -> a - b } }
        btnMul.setOnClickListener { calculate { a, b -> a * b } }
        btnDiv.setOnClickListener {
            calculate { a, b ->
                if (b == 0.0) throw ArithmeticException("Division by zero")
                a / b
            }
        }
        btnMod.setOnClickListener {
            calculate { a, b ->
                if (b == 0.0) throw ArithmeticException("Modulo by zero")
                a % b
            }
        }
    }
}
