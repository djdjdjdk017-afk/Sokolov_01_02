package com.bignerdranch.android.sokolovia_01_02

import android.content.Intent
import android.os.Bundle
import android.widget.*
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import java.util.Locale

class ShapeSelectionActivity : AppCompatActivity() {

    private lateinit var spinner : Spinner
    private lateinit var ivShape : ImageView
    private lateinit var etInput1 : EditText
    private lateinit var etInput2 : EditText
    private lateinit var btnCalculate : Button
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_shape_selection)

        spinner = findViewById(R.id.spinner)
        ivShape = findViewById(R.id.ivShape)
        etInput1 = findViewById(R.id.etInput1)
        etInput2 = findViewById(R.id.etInput2)
        btnCalculate = findViewById(R.id.btnCalculate)

        val shapes = arrayOf("Треугольник", "Круг")
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, shapes)
        spinner.adapter = adapter

        spinner.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(
                parent: AdapterView<*>?,
                view: View?,
                position: Int,
                id: Long
            ) {
                if (position == 0) {
                    ivShape.setImageResource(R.drawable.triangle_img)
                    etInput1.hint = "Введите сторону a"
                    etInput2.visibility = View.VISIBLE
                    etInput2.hint = "Введите сторону b"
                } else {
                    ivShape.setImageResource(R.drawable.circle_img)
                    etInput1.hint = "Введите периметр P"
                    etInput2.visibility = View.GONE
                }
            }
            override fun onNothingSelected(parent: AdapterView<*>?) {}
        }

        btnCalculate.setOnClickListener {
            val pos = spinner.selectedItemPosition

            try{
                val shapeName : String
                val resultStr : String

                if (pos == 0) {
                    if (etInput1.text.toString().isEmpty() || etInput2.text.toString().isEmpty()) {
                        Toast.makeText(this, "Заполните все поля", Toast.LENGTH_SHORT).show()
                        return@setOnClickListener
                    }
                    val a = etInput1.text.toString().toDouble()
                    val b = etInput2.text.toString().toDouble()
                    shapeName = "Треугольник"
                    resultStr = String.format(Locale.US, "%.2f", (2 * a + b))
                } else {
                    if (etInput1.text.toString().isEmpty()) {
                        Toast.makeText(this, "Заполните поле", Toast.LENGTH_SHORT).show()
                        return@setOnClickListener
                    }
                    val p = etInput1.text.toString().toDouble()
                    shapeName = "Круг"
                    resultStr = String.format(Locale.US, "%.2f", (p / (2 * Math.PI)))
                }

                val intent = Intent(this, ResultActivity::class.java)
                intent.putExtra("SHAPE_NAME", shapeName)
                intent.putExtra("RESULT", resultStr)
                startActivity(intent)
            } catch (e: NumberFormatException) {
                Toast.makeText(this, "Введите корректное значение", Toast.LENGTH_SHORT).show()
            }
        }
    }
}