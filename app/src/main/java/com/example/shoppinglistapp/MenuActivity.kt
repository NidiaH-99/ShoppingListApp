package com.example.shoppinglistapp

import Entity.MenuItem
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MenuActivity : AppCompatActivity() {

    private lateinit var rvMenu: RecyclerView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_menu)


        val toolbar: Toolbar = findViewById(R.id.toolbar)
        setSupportActionBar(toolbar)

        rvMenu = findViewById(R.id.rvMenu)
        setupMenu()
    }

    private fun setupMenu() {
        val menuItems = createMenuItems()
        rvMenu.layoutManager = LinearLayoutManager(this)
        rvMenu.adapter = MenuAdapter(menuItems)
    }

    private fun createMenuItems(): List<MenuItem> {
        return listOf(
            MenuItem(
                title = "Shopping List",
                iconResId = android.R.drawable.ic_menu_agenda,
                action = {
                    val intent = Intent(this, ShoppingListActivity::class.java)
                    startActivity(intent)
                }
            ),
            MenuItem(
                title = "Search",
                iconResId = android.R.drawable.ic_menu_search,
                action = {
                    val intent = Intent(this, SearchActivity::class.java)
                    startActivity(intent)
                }
            ),
            MenuItem(
                title = "Camera",
                iconResId = android.R.drawable.ic_menu_camera,

                action = {

                    val intent = Intent(this, CamaraActivity::class.java)
                    startActivity(intent)
                }
            ),
            MenuItem(
                title = "Gallery",
                iconResId = android.R.drawable.ic_menu_gallery,
                action = { showToast("Funcionalidad de Galería no implementada") }
            ),
            MenuItem(
                title = "Record Video",
                iconResId = android.R.drawable.ic_media_play,
                action = { showToast("Funcionalidad de Grabar Video no implementada") }
            ),
            MenuItem(
                title = "Maps",
                iconResId = android.R.drawable.ic_dialog_map,
                action = { showToast("Funcionalidad de Mapas no implementada") }
            )
        )
    }

    private fun showToast(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }
}
