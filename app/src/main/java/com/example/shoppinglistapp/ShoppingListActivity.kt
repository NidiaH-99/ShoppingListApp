package com.example.shoppinglistapp

import Entity.Products
import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import java.util.*

// ======================= INICIO DEL CAMBIO #1 =======================
// La Activity ahora implementa la interfaz del Adapter para poder "escuchar" los clics en los botones.
class ShoppingListActivity : AppCompatActivity(), ShoppingListAdapter.OnItemClickListener {
// ======================== FIN DEL CAMBIO #1 =========================

    private lateinit var btnAddItem: Button
    private lateinit var btnCheckout: Button
    private lateinit var rvShoppingList: RecyclerView
    private lateinit var tvTotal: TextView

    private val productList = mutableListOf<Products>()
    private lateinit var shoppingAdapter: ShoppingListAdapter

    // Este launcher se mantiene igual, es para AÑADIR nuevos productos.
    private val addItemLauncher = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
        if (result.resultCode == Activity.RESULT_OK) {
            val data: Intent? = result.data
            val itemName = data?.getStringExtra("ITEM_NAME")
            val itemAmount = data?.getIntExtra("ITEM_AMOUNT", 0) ?: 0
            val itemPrice = data?.getDoubleExtra("ITEM_PRICE", 0.0) ?: 0.0

            if (itemName != null) {
                val newProduct = Products(
                    id = UUID.randomUUID().toString(),
                    name = itemName,
                    price = itemPrice,
                    amount = itemAmount
                )
                productList.add(newProduct)
                shoppingAdapter.notifyItemInserted(productList.size - 1)
                updateTotal()
            }
        }
    }

    // ======================= INICIO DEL CAMBIO #2 =======================
    // AÑADIMOS UN NUEVO LAUNCHER: Este se usará para recibir el resultado de EDITAR un producto.
    private val editItemLauncher = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
        if (result.resultCode == Activity.RESULT_OK) {
            val data: Intent? = result.data
            // Obtenemos la posición del ítem que se editó.
            val position = data?.getIntExtra("ITEM_POSITION", -1) ?: -1

            if (position != -1) {
                // Recuperamos los nuevos datos del producto.
                val editedName = data?.getStringExtra("ITEM_NAME") ?: ""
                val editedAmount = data?.getIntExtra("ITEM_AMOUNT", 0) ?: 0
                val editedPrice = data?.getDoubleExtra("ITEM_PRICE", 0.0) ?: 0.0

                // Actualizamos el producto directamente en la lista.
                val productToUpdate = productList[position]
                productToUpdate.name = editedName
                productToUpdate.amount = editedAmount
                productToUpdate.price = editedPrice

                // Notificamos al adapter que el ítem en esa posición ha cambiado para que refresque la vista.
                shoppingAdapter.notifyItemChanged(position)
                updateTotal() // Actualizamos el precio total.
            }
        }
    }
    // ======================== FIN DEL CAMBIO #2 =========================


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_shopping_list)

        // Tu código de inicialización de vistas se mantiene igual.
        btnAddItem = findViewById(R.id.btnAddItem)
        btnCheckout = findViewById(R.id.btnCheckout)
        rvShoppingList = findViewById(R.id.rvShoppingList)
        tvTotal = findViewById(R.id.tvTotal)

        setupRecyclerView()

        // Tu listener para añadir items se mantiene igual.
        btnAddItem.setOnClickListener {
            val intent = Intent(this, AddItemActivity::class.java)
            addItemLauncher.launch(intent)
        }

        // Tu listener para el checkout se mantiene igual.
        btnCheckout.setOnClickListener {
            val totalAmount = tvTotal.text.toString()
            Toast.makeText(this, "Procediendo al pago: $totalAmount", Toast.LENGTH_LONG).show()
        }

        updateTotal()
    }

    private fun setupRecyclerView() {
        // ======================= INICIO DEL CAMBIO #3 =======================
        // Al crear el adapter, ahora le pasamos "this" como listener.
        // "this" se refiere a esta misma Activity, que ahora implementa OnItemClickListener.
        shoppingAdapter = ShoppingListAdapter(productList, this)
        // ======================== FIN DEL CAMBIO #3 =========================
        rvShoppingList.adapter = shoppingAdapter
        rvShoppingList.layoutManager = LinearLayoutManager(this)
    }

    // Tu método updateTotal se mantiene igual.
    private fun updateTotal() {
        val total = productList.sumOf { it.price * it.amount }
        tvTotal.text = String.format("Total: $%.2f", total)
    }


    // ======================= INICIO DEL CAMBIO #4 =======================
    // --- IMPLEMENTACIÓN DE LOS MÉTODOS DE LA INTERFAZ ---
    // Este código se ejecutará cuando el usuario presione el botón "EDITAR" en una fila.

    override fun onEditClick(product: Products, position: Int) {
        // 1. Creamos un intent para abrir AddItemActivity (la misma pantalla que para añadir).
        val intent = Intent(this, AddItemActivity::class.java)

        // 2. Le añadimos "extras" para que AddItemActivity sepa que estamos editando.
        intent.putExtra("ITEM_TO_EDIT", true) // Bandera para indicar que es modo edición.
        intent.putExtra("ITEM_POSITION", position) // La posición del ítem para devolverla después.
        intent.putExtra("ITEM_NAME", product.name) // Los datos actuales del producto.
        intent.putExtra("ITEM_AMOUNT", product.amount)
        intent.putExtra("ITEM_PRICE", product.price)

        // 3. Lanzamos la actividad usando el NUEVO launcher de edición.
        editItemLauncher.launch(intent)
    }

    // Este código se ejecutará cuando el usuario presione el botón "BORRAR" en una fila.
    override fun onDeleteClick(position: Int) {
        // 1. Eliminamos el producto de nuestra lista de datos.
        productList.removeAt(position)
        // 2. Notificamos al adapter que un ítem ha sido eliminado en esa posición.
        shoppingAdapter.notifyItemRemoved(position)
        // 3. (Opcional pero recomendado) Notificamos un cambio en el rango para evitar problemas de índice.
        shoppingAdapter.notifyItemRangeChanged(position, productList.size)
        // 4. Actualizamos el total.
        updateTotal()

        Toast.makeText(this, "Producto eliminado", Toast.LENGTH_SHORT).show()
    }
    // ======================== FIN DEL CAMBIO #4 =========================
}
