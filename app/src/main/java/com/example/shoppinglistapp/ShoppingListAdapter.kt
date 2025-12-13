package com.example.shoppinglistapp

import Entity.Products
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.shoppinglistapp.R


class ShoppingListAdapter(
    private val productList: MutableList<Products>,
    private val listener: OnItemClickListener
) : RecyclerView.Adapter<ShoppingListAdapter.ProductViewHolder>() {


    interface OnItemClickListener {
        fun onEditClick(product: Products, position: Int)
        fun onDeleteClick(position: Int)
    }


    class ProductViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val itemName: TextView = itemView.findViewById(R.id.tvItemName)
        val itemQuantity: TextView = itemView.findViewById(R.id.tvItemQuantity)
        val itemPrice: TextView = itemView.findViewById(R.id.tvItemPrice)

        val editButton: Button = itemView.findViewById(R.id.btnEdit)
        val deleteButton: Button = itemView.findViewById(R.id.btnDelete)
    }


    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProductViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.activity_products, parent, false)
        return ProductViewHolder(view)
    }


    override fun onBindViewHolder(holder: ProductViewHolder, position: Int) {
        val product = productList[position]


        holder.itemName.text = product.name
        holder.itemQuantity.text = "x${product.amount}"
        holder.itemPrice.text = String.format("$%.2f", product.price)


        holder.editButton.setOnClickListener {
            listener.onEditClick(product, position)
        }

        holder.deleteButton.setOnClickListener {
            listener.onDeleteClick(position)
        }
    }


    override fun getItemCount(): Int {
        return productList.size
    }
}
