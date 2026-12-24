package com.example.yussefprojectecafeteria

import android.content.Intent
import android.os.Bundle
import android.util.Patterns
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.databinding.DataBindingUtil
import com.example.yussefprojectecafeteria.databinding.ActivityRegistreBinding

class RegistreActivity : AppCompatActivity() {

    private lateinit var binding: ActivityRegistreBinding
    private lateinit var usuarioPrefs: UsuarioPrefs

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = DataBindingUtil.setContentView(this, R.layout.activity_registre)
        usuarioPrefs = UsuarioPrefs(this)

        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val barras = insets.getInsets(
                WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.ime()
            )
            v.setPadding(barras.left, barras.top, barras.right, barras.bottom)
            insets
        }

        binding.btnRegistrar.setOnClickListener { registrar() }
        binding.btnIrLogin.setOnClickListener { finish() }
        binding.btnVerMenu.setOnClickListener {
            startActivity(Intent(this, MenuActivity::class.java))
        }
    }

    private fun registrar() {
        val nombre = binding.etNombre.text.toString().trim()
        val email = binding.etEmail.text.toString().trim().lowercase()
        val password = binding.etPassword.text.toString()
        val repetir = binding.etRepetir.text.toString()

        val errorNombre = if (nombre.isEmpty()) getString(R.string.error_nombre) else null
        val errorEmail = when {
            !Patterns.EMAIL_ADDRESS.matcher(email).matches() -> getString(R.string.error_email)
            usuarioPrefs.existe(email) -> getString(R.string.error_email_existe)
            else -> null
        }
        val errorPassword = if (password.length < 6) getString(R.string.error_password) else null
        val errorRepetir = if (password != repetir) getString(R.string.error_repetir) else null

        binding.tilNombre.error = errorNombre
        binding.tilEmail.error = errorEmail
        binding.tilPassword.error = errorPassword
        binding.tilRepetir.error = errorRepetir

        if (listOf(errorNombre, errorEmail, errorPassword, errorRepetir).all { it == null }) {
            usuarioPrefs.registrar(nombre, email, password)
            Toast.makeText(this, R.string.registro_ok, Toast.LENGTH_SHORT).show()
            finish()
        }
    }
}