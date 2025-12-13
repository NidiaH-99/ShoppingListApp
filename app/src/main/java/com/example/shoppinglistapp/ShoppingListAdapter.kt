package com.example.shoppinglistapp

import Entity.Products
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button   // <<-- AÑADIDO #1: Import para los botones
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.shoppinglistapp.R

// El listener será la Activity que implementará la interfaz para "escuchar" los clics.
// También cambiamos la lista a MutableList para poder borrar elementos.
class ShoppingListAdapter(
    private val productList: MutableList<Products>, // <<-- AÑADIDO #2: Cambiado de List a MutableList
    private val listener: OnItemClickListener        // <<-- AÑADIDO #2: El listener para los clics
) : RecyclerView.Adapter<ShoppingListAdapter.ProductViewHolder>() {

    // AÑADIDO #3: INTERFAZ DE COMUNICACIÓN
    // Esta interfaz define las acciones (clics) que el Adapter puede notificar a la Activity.
    interface OnItemClickListener {
        fun onEditClick(product: Products, position: Int)
        fun onDeleteClick(position: Int)
    }

    // El ViewHolder ahora también "sostiene" las referencias a los botones.
    class ProductViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val itemName: TextView = itemView.findViewById(R.id.tvItemName)
        val itemQuantity: TextView = itemView.findViewById(R.id.tvItemQuantity)
        val itemPrice: TextView = itemView.findViewById(R.id.tvItemPrice)
        // AÑADIDO #4: Obtenemos la referencia a los botones del layout de la fila
        val editButton: Button = itemView.findViewById(R.id.btnEdit)
        val deleteButton: Button = itemView.findViewById(R.id.btnDelete)
    }

    // Tu onCreateViewHolder se mantiene igual, ¡perfecto!
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProductViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.activity_products, parent, false)
        return ProductViewHolder(view)
    }

    // onBindViewHolder ahora también asignará los eventos de clic a los botones.
    override fun onBindViewHolder(holder: ProductViewHolder, position: Int) {
        val product = productList[position]

        // Tu lógica para mostrar datos se mantiene intacta.
        holder.itemName.text = product.name
        holder.itemQuantity.text = "x${product.amount}"
        holder.itemPrice.text = String.format("$%.2f", product.price)

        // AÑADIDO #5: ASIGNACIÓN DE LOS CLICS
        // Cuando se presione un botón, se llamará a la función correspondiente de la interfaz.
        // La Activity será la encargada de darle una acción a esa llamada.
        holder.editButton.setOnClickListener {
            listener.onEditClick(product, position)
        }

        holder.deleteButton.setOnClickListener {
            listener.onDeleteClick(position)
        }
    }

    // Tu getItemCount se mantiene igual.
    override fun getItemCount(): Int {
        return productList.size
    }
}
