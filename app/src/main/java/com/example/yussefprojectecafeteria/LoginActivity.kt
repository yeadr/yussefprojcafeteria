package com.example.yussefprojectecafeteria

import android.content.Intent
import android.os.Bundle
import android.os.SystemClock
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.databinding.DataBindingUtil
import com.example.yussefprojectecafeteria.databinding.ActivityLoginBinding

class LoginActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLoginBinding
    private lateinit var usuarioPrefs: UsuarioPrefs

    override fun onCreate(savedInstanceState: Bundle?) {
        val splashScreen = installSplashScreen()
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val dursplash = 1500L

        binding = DataBindingUtil.setContentView(this, R.layout.activity_login)
        usuarioPrefs = UsuarioPrefs(this)

        if (savedInstanceState == null && intent.hasCategory(Intent.CATEGORY_LAUNCHER)) {
            val inicio = SystemClock.elapsedRealtime()
            splashScreen.setKeepOnScreenCondition {
                SystemClock.elapsedRealtime() - inicio < dursplash
            }
        }

        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val barras = insets.getInsets(
                WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.ime()
            )
            v.setPadding(barras.left, barras.top, barras.right, barras.bottom)
            insets
        }

        binding.btnEntrar.setOnClickListener { entrar() }
        binding.btnIrRegistro.setOnClickListener {
            startActivity(Intent(this, RegistreActivity::class.java))
        }
        binding.btnVerMenu.setOnClickListener {
            startActivity(Intent(this, MenuActivity::class.java))
        }
    }

    private fun entrar() {
        val email = binding.etEmail.text.toString().trim().lowercase()
        val password = binding.etPassword.text.toString()

        if (usuarioPrefs.validar(email, password)) {
            startActivity(
                Intent(this, MenuActivity::class.java)
                    .putExtra(MenuActivity.EXTRA_USUARIO, email)
            )
            finish()
        } else {
            binding.tilPassword.error = getString(R.string.error_login)
        }
    }
}