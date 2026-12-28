package com.example.yussefprojectecafeteria

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.GravityCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.databinding.DataBindingUtil
import androidx.fragment.app.Fragment
import com.example.yussefprojectecafeteria.databinding.ActivityMenuBinding
import com.example.yussefprojectecafeteria.databinding.NavHeaderBinding

class MenuActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMenuBinding
    private val sharedViewModel: SharedViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = DataBindingUtil.setContentView(this, R.layout.activity_menu)

        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val barras = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(barras.left, barras.top, barras.right, barras.bottom)
            WindowInsetsCompat.CONSUMED
        }

        configurarDrawer()

        binding.bottomNav.setOnItemSelectedListener { item ->
            mostrar(item.itemId)
            true
        }

        if (savedInstanceState == null) {
            mostrar(R.id.navMenjars)
        }
    }

    override fun onRestoreInstanceState(savedInstanceState: Bundle) {
        super.onRestoreInstanceState(savedInstanceState)
        marcar(binding.bottomNav.selectedItemId)
    }

    private fun configurarDrawer() {
        val cabecera = NavHeaderBinding.inflate(layoutInflater, binding.navigationView, false)
        cabecera.usuario = sharedViewModel.usuario ?: getString(R.string.invitado)
        binding.navigationView.addHeaderView(cabecera.root)

        if (sharedViewModel.usuario == null) {
            binding.navigationView.menu.findItem(R.id.navSesion).setTitle(R.string.iniciar_sesion)
        }

        binding.toolbar.setNavigationOnClickListener {
            binding.drawer.openDrawer(GravityCompat.START)
        }

        binding.navigationView.setNavigationItemSelectedListener { item ->
            binding.drawer.closeDrawer(GravityCompat.START)
            if (item.itemId == R.id.navSesion) {
                salir()
            } else {
                binding.bottomNav.selectedItemId = item.itemId
            }
            true
        }
    }

    private fun mostrar(id: Int) {
        val fragment: Fragment = when (id) {
            R.id.navBegudes -> BegudesFragment()
            R.id.navPostres -> PostresFragment()
            R.id.navPagament -> PagamentFragment()
            R.id.navHistorial -> HistorialFragment()
            else -> MenjarsFragment()
        }

        supportFragmentManager.beginTransaction()
            .replace(R.id.contenedor, fragment)
            .commit()

        marcar(id)
    }

    private fun marcar(id: Int) {
        binding.navigationView.setCheckedItem(id)
        binding.toolbar.title = binding.bottomNav.menu.findItem(id).title
    }

    private fun salir() {
        if (sharedViewModel.usuario != null) {
            sharedViewModel.vaciarCarrito()
            startActivity(Intent(this, LoginActivity::class.java))
        }
        finish()
    }

    companion object {
        const val EXTRA_USUARIO = "usuario"
    }
}