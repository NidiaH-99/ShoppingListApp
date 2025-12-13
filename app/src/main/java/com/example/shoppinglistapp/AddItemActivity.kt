package com.example.shoppinglistapp

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.Button // <<--- CORRECCIÓN #1: Import correcto
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
// Se eliminaron los imports de Compose que no se usan aquí

class AddItemActivity : AppCompatActivity() {

    private lateinit var etItemName: EditText
    private lateinit var etItemQuantity: EditText
    private lateinit var etItemPrice: EditText
    private lateinit var btnSave: Button // <<--- CORRECCIÓN #2: Tipo de botón correcto
    private lateinit var btnCancel: Button // <<--- CORRECCIÓN #2: Tipo de botón correcto

    private var isEditing = false
    private var itemPosition = -1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_item)

        etItemName = findViewById(R.id.etItemName)
        etItemQuantity = findViewById(R.id.etItemQuantity)
        etItemPrice = findViewById(R.id.etItemPrice)
        btnSave = findViewById(R.id.btnSave) // Ahora esto es compatible
        btnCancel = findViewById(R.id.btnCancel) // Ahora esto es compatible

        // Comprobamos si el Intent trae datos para editar
        if (intent.getBooleanExtra("ITEM_TO_EDIT", false)) {
            isEditing = true
            itemPosition = intent.getIntExtra("ITEM_POSITION", -1)

            // Ponemos los datos recibidos en los EditText (tu código aquí ya era correcto)
            etItemName.setText(intent.getStringExtra("ITEM_NAME"))
            etItemQuantity.setText(intent.getIntExtra("ITEM_AMOUNT", 0).toString())
            etItemPrice.setText(intent.getDoubleExtra("ITEM_PRICE", 0.0).toString())

            // Opcional: Cambiar el título de la actividad
            title = "Editar Producto"
        }

        btnSave.setOnClickListener {
            saveItemAndReturn()
        }

        btnCancel.setOnClickListener {
            setResult(Activity.RESULT_CANCELED)
            finish()
        }
    }

    private fun saveItemAndReturn() {
        val itemName = etItemName.text.toString()
        val quantityStr = etItemQuantity.text.toString()
        val priceStr = etItemPrice.text.toString()

        if (itemName.isBlank() || quantityStr.isBlank() || priceStr.isBlank()) {
            Toast.makeText(this, "Por favor, completa todos los campos", Toast.LENGTH_SHORT).show()
            return
        }

        val resultIntent = Intent()
        resultIntent.putExtra("ITEM_NAME", itemName)
        resultIntent.putExtra("ITEM_AMOUNT", quantityStr.toIntOrNull() ?: 0)
        resultIntent.putExtra("ITEM_PRICE", priceStr.toDoubleOrNull() ?: 0.0)

        // Si estamos editando, también devolvemos la posición del ítem
        if (isEditing) {
            resultIntent.putExtra("ITEM_POSITION", itemPosition)
        }

        setResult(Activity.RESULT_OK, resultIntent)
        finish()
    }
}
