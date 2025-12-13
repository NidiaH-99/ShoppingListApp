package Controller

import Data.MemoryDataManager

import android.content.Context
import com.example.shoppinglistapp.R
import Entity.Products

class ProductsController(private val context: Context) {

    private val dataManager = MemoryDataManager

    fun addProduct(product: Products) {
        try {
            dataManager.add(product)
        } catch (e: Exception) {
            throw Exception(context.getString(R.string.ErrorMsgAdd))
        }
    }

    fun updateProduct(product: Products) {
        try {
            dataManager.update(product)
        } catch (e: Exception) {
            throw Exception(context.getString(R.string.ErrorMsgUpdate))
        }
    }

    fun removeProduct(id: String) {
        try {
            dataManager.remove(id)
        } catch (e: Exception) {
            throw Exception(context.getString(R.string.ErrorMsgDelete))
        }
    }

    fun getById(id: String): Products {
        val result = dataManager.getById(id)
        if (result == null || result !is Products) {
            throw Exception(context.getString(R.string.MsgDataNoFound))
        }
        return result
    }
}
