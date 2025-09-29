package com.example.aplimadeley

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import android.widget.TextView
import android.content.Intent
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
class LoginActivity : AppCompatActivity() {
    private val PREDEFINED_USER = "mara"
    private val PREDEFINED_PASS = "1234"
    private val EXTRA_USERNAME = "com.example.app.USERNAME"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_login)

        setupRegistroLink()
        setupLoginButton()
    }
    private fun setupLoginButton() {
        val buttonLogin = findViewById<Button>(R.id.button_login)
        val inputUsuario = findViewById<EditText>(R.id.edit_text_usuario)
        val inputContrasena = findViewById<EditText>(R.id.edit_text_contrasena)

        buttonLogin.setOnClickListener {
            val usuario = inputUsuario.text.toString().trim()
            val contrasena = inputContrasena.text.toString()

            // 1. VALIDACIÓN SIMPLE
            if (usuario == PREDEFINED_USER && contrasena == PREDEFINED_PASS) {

                // 2. CREDENCIALES CORRECTAS: Navegar y pasar datos
                val intent = Intent(this, HomeActivity::class.java).apply {
                    // Usamos putExtra() para adjuntar el nombre de usuario ("mara") al Intent
                    putExtra(EXTRA_USERNAME, usuario)
                }
                startActivity(intent)
                finish()

            } else {
                // 3. CREDENCIALES INCORRECTAS: Mostrar mensaje de error
                Toast.makeText(this, "Usuario o contraseña incorrectos.", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun setupRegistroLink() {
        // 1. Encontramos el TextView que sirve como enlace de registro
        val textViewRegistrarse = findViewById<TextView>(R.id.text_view_registrarse)

        // 2. Establecemos el listener de clic en ese TextView
        textViewRegistrarse.setOnClickListener {
            // 3. Creamos un Intent para ir a la actividad de registro
            // RECUERDA: Reemplazar 'RegistroActivity' con el nombre real de tu clase de registro.
            val intent = Intent(this, RegisterActivity::class.java)

            // 4. Iniciamos la transición a la nueva pantalla
            startActivity(intent)
        }
    }
}