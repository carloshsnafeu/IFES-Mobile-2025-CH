package com.example.myapplication

import android.os.Bundle
import android.widget.ArrayAdapter
import androidx.appcompat.app.AppCompatActivity
import com.carlos.myapplication.databinding.ActivityMainBinding


class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Configurar o spinner com as opções de gênero
        val generos = arrayOf("Masculino", "Feminino")
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, generos)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.spinnerGenero.adapter = adapter

        binding.btnCalcular.setOnClickListener {
            val idadeStr = binding.etIdade.text.toString()
            val genero = binding.spinnerGenero.selectedItem.toString()

            if (idadeStr.isNotEmpty()) {
                val idade = idadeStr.toInt()
                val resultado = if (genero == "Masculino") {
                    65 - idade
                } else {
                    62 - idade
                }

                val texto = if (resultado > 0) {
                    "Faltam $resultado anos para se aposentar.."
                } else {
                    "Você já pode se aposentar!"
                }

                binding.tvResultado.text = texto
            } else {
                binding.tvResultado.text = "Insira sua idade."
            }
        }
    }
}
