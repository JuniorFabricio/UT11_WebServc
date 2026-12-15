package com.example.ut11_webservce

import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.ut11_webservce.databinding.ActivityMainBinding
import com.squareup.picasso.Picasso
import kotlinx.coroutines.launch
import retrofit2.HttpException
import java.io.IOException

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.consultarbtnr.setOnClickListener {
            val id = binding.idbuscar.text.toString().toIntOrNull()
            if (id == null || id !in 1..10) {
                binding.idbuscar.error = "Introduce un número del 1 al 10"
                return@setOnClickListener
            }
            consultar(id)
        }
    }

    private fun consultar(id: Int) {
        lifecycleScope.launch {
            binding.barraProgresion.visibility = View.VISIBLE
            binding.estado.text = ""
            try {
                val e = RetrofitClient.api.getExplorador(id)

                binding.nombrep.text = "Nombre: ${e.name}"
                binding.alias.text = "Alias: ${e.username}"
                binding.correoo.text = "Correo: ${e.email}"
                binding.ciudad.text = "Ciudad: ${e.address.city}"
                binding.fortaleza.text = "Fortaleza: ${e.company.name}"

                Picasso.get()
                    .load("https://picsum.photos/id/${10 + id}/500/350")
                    .placeholder(android.R.drawable.ic_menu_gallery)
                    .error(android.R.drawable.ic_delete)
                    .into(binding.imagenRetrato)
            } catch (ex: IOException) {
                binding.estado.text = "Sin conexión: no se pudo contactar con los Archivos de Gondor."
            } catch (ex: HttpException) {
                binding.estado.text = "Error del servidor (código ${ex.code()})."
            } finally {
                binding.barraProgresion.visibility = View.GONE
            }
        }
    }
}