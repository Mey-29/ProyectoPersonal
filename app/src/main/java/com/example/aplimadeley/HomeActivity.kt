package com.example.aplimadeley

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import android.widget.TextView


class HomeActivity : AppCompatActivity() {
    private val EXTRA_USERNAME = "com.example.app.USERNAME"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_home)
        displayWelcomeMessage()
    }

    private fun displayWelcomeMessage() {
        // 1. Obtener el nombre de usuario del Intent
        // Usamos 'intent.getStringExtra' que es el método para obtener datos adjuntos
        val username = intent.getStringExtra(EXTRA_USERNAME)

        // 2. Referenciar el TextView de bienvenida
        val bienvenidaTextView = findViewById<TextView>(R.id.text_view_bienvenida)

        // 3. Construir y mostrar el mensaje
        if (username != null && username.isNotBlank()) {
            // Usamos capitalize() para poner la primera letra en mayúscula (e.g., "mara" -> "Mara")
            // Nota: En Kotlin moderno, capitalize() puede necesitar ser reemplazado por replaceFirstChar { it.uppercase() }
            // para compatibilidad, pero capitalize() es más simple para este ejemplo.
            bienvenidaTextView.text =
                "¡Hola, ${username.replaceFirstChar { if (it.isLowerCase()) it.titlecase() else it.toString() }}!"
        } else {
            // Mensaje por defecto si no se pudo obtener el nombre de usuario
            bienvenidaTextView.text = "¡Bienvenido, usuario desconocido!"
        }
    }
}