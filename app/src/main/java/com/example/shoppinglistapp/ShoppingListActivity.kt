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


class ShoppingListActivity : AppCompatActivity(), ShoppingListAdapter.OnItemClickListener {

    // 1. Declarar el nuevo botón
    private lateinit var btnBackToMenu: Button
    private lateinit var btnAddItem: Button
    private lateinit var btnCheckout: Button
    private lateinit var rvShoppingList: RecyclerView
    private lateinit var tvTotal: TextView

    private val productList = mutableListOf<Products>()
    private lateinit var shoppingAdapter: ShoppingListAdapter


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

    private val editItemLauncher = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
        if (result.resultCode == Activity.RESULT_OK) {
            val data: Intent? = result.data
            val position = data?.getIntExtra("ITEM_POSITION", -1) ?: -1

            if (position != -1) {
                val editedName = data?.getStringExtra("ITEM_NAME") ?: ""
                val editedAmount = data?.getIntExtra("ITEM_AMOUNT", 0) ?: 0
                val editedPrice = data?.getDoubleExtra("ITEM_PRICE", 0.0) ?: 0.0

                val productToUpdate = productList[position]
                productToUpdate.name = editedName
                productToUpdate.amount = editedAmount
                productToUpdate.price = editedPrice

                shoppingAdapter.notifyItemChanged(position)
                updateTotal()
            }
        }
    }



    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_shopping_list)


        btnBackToMenu = findViewById(R.id.btnBackToMenu)
        btnAddItem = findViewById(R.id.btnAddItem)
        btnCheckout = findViewById(R.id.btnCheckout)
        rvShoppingList = findViewById(R.id.rvShoppingList)
        tvTotal = findViewById(R.id.tvTotal)

        setupRecyclerView()


        btnBackToMenu.setOnClickListener {

            val intent = Intent(this, MenuActivity::class.java)
            startActivity(intent)

            finish()
        }

        btnAddItem.setOnClickListener {
            val intent = Intent(this, AddItemActivity::class.java)
            addItemLauncher.launch(intent)
        }


        btnCheckout.setOnClickListener {
            val totalAmount = tvTotal.text.toString()
            Toast.makeText(this, "Procediendo al pago: $totalAmount", Toast.LENGTH_LONG).show()
        }

        updateTotal()
    }

    private fun setupRecyclerView() {
        shoppingAdapter = ShoppingListAdapter(productList, this)

        rvShoppingList.adapter = shoppingAdapter
        rvShoppingList.layoutManager = LinearLayoutManager(this)
    }


    private fun updateTotal() {
        val total = productList.sumOf { it.price * it.amount }
        tvTotal.text = String.format("Total: $%.2f", total)
    }


    override fun onEditClick(product: Products, position: Int) {
        val intent = Intent(this, AddItemActivity::class.java)

        intent.putExtra("ITEM_TO_EDIT", true)
        intent.putExtra("ITEM_POSITION", position)
        intent.putExtra("ITEM_NAME", product.name)
        intent.putExtra("ITEM_AMOUNT", product.amount)
        intent.putExtra("ITEM_PRICE", product.price)

        editItemLauncher.launch(intent)
    }

    override fun onDeleteClick(position: Int) {
        productList.removeAt(position)
        shoppingAdapter.notifyItemRemoved(position)
        shoppingAdapter.notifyItemRangeChanged(position, productList.size)
        updateTotal()
        Toast.makeText(this, "Producto eliminado", Toast.LENGTH_SHORT).show()
    }

}

