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
import androidx.navigation.NavController
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.AppBarConfiguration
import androidx.navigation.ui.NavigationUI
import com.example.yussefprojectecafeteria.databinding.ActivityMenuBinding
import com.example.yussefprojectecafeteria.databinding.NavHeaderBinding

class MenuActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMenuBinding
    private lateinit var navController: NavController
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

        configurarNavegacion()
        configurarDrawer()
    }

    private fun configurarNavegacion() {
        val navHost =
            supportFragmentManager.findFragmentById(R.id.contenedor) as NavHostFragment
        navController = navHost.navController

        val secciones = setOf(
            R.id.navMenjars,
            R.id.navBegudes,
            R.id.navPostres,
            R.id.navPagament,
            R.id.navHistorial
        )
        val configuracion = AppBarConfiguration.Builder(secciones)
            .setOpenableLayout(binding.drawer)
            .build()

        NavigationUI.setupWithNavController(binding.toolbar, navController, configuracion)
        NavigationUI.setupWithNavController(binding.bottomNav, navController)
        NavigationUI.setupWithNavController(binding.navigationView, navController)
    }

    private fun configurarDrawer() {
        val cabecera = NavHeaderBinding.inflate(layoutInflater, binding.navigationView, false)
        cabecera.usuario = sharedViewModel.usuario ?: getString(R.string.invitado)
        binding.navigationView.addHeaderView(cabecera.root)

        if (sharedViewModel.usuario == null) {
            binding.navigationView.menu.findItem(R.id.navSesion).setTitle(R.string.iniciar_sesion)
        }

        binding.navigationView.setNavigationItemSelectedListener { item ->
            binding.drawer.closeDrawer(GravityCompat.START)
            if (item.itemId == R.id.navSesion) {
                salir()
                true
            } else {
                NavigationUI.onNavDestinationSelected(item, navController)
            }
        }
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