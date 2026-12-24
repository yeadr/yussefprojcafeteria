package com.example.yussefprojectecafeteria

import android.content.Context
import android.util.Base64
import java.security.MessageDigest
import java.security.SecureRandom
import javax.crypto.SecretKeyFactory
import javax.crypto.spec.PBEKeySpec
import androidx.core.content.edit

class UsuarioPrefs(context: Context) {

    private val prefs = context.getSharedPreferences("usuarios", Context.MODE_PRIVATE)

    fun existe(email: String): Boolean = prefs.contains("${email}_hash")

    fun registrar(nombre: String, email: String, password: String) {
        val sal = ByteArray(16)
        SecureRandom().nextBytes(sal)

        prefs.edit {
            putString("${email}_nombre", nombre)
                .putString("${email}_sal", Base64.encodeToString(sal, Base64.NO_WRAP))
                .putString(
                    "${email}_hash",
                    Base64.encodeToString(hash(password, sal), Base64.NO_WRAP)
                )
        }
    }

    fun validar(email: String, password: String): Boolean {
        val sal = prefs.getString("${email}_sal", null) ?: return false
        val guardado = prefs.getString("${email}_hash", null) ?: return false

        return MessageDigest.isEqual(
            Base64.decode(guardado, Base64.NO_WRAP),
            hash(password, Base64.decode(sal, Base64.NO_WRAP))
        )
    }

    private fun hash(password: String, sal: ByteArray): ByteArray {
        val spec = PBEKeySpec(password.toCharArray(), sal, 10000, 256)
        return SecretKeyFactory.getInstance("PBKDF2WithHmacSHA1").generateSecret(spec).encoded
    }
}