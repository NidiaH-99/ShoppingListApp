package Controller

import Data.MemoryDataManager
import Entity.Person
import android.content.Context
import com.example.shoppinglistapp.R
import Entity.Products

class PersonController(private val context: Context) {

    private val dataManager = MemoryDataManager

    fun addPerson(person: Person) {
        try {
            dataManager.add(person)
        } catch (e: Exception) {
            throw Exception(context.getString(R.string.ErrorMsgAdd))
        }
    }

    fun updatePerson(person: Person) {
        try {
            dataManager.update(person)
        } catch (e: Exception) {
            throw Exception(context.getString(R.string.ErrorMsgUpdate))
        }
    }

    fun removePerson(id: String) {
        try {
            dataManager.remove(id)
        } catch (e: Exception) {
            throw Exception(context.getString(R.string.ErrorMsgDelete))
        }
    }

    fun getById(id: String): Person {
        val result = dataManager.getById(id)
        if (result == null || result !is Person) {
            throw Exception(context.getString(R.string.MsgDataNoFound))
        }
        return result
    }

    fun getByFullName(fullName: String): Person {
        val result = dataManager.getByFullName(fullName)
        if (result == null || result !is Person) {
            throw Exception(context.getString(R.string.MsgDataNoFound))
        }
        return result
    }

    fun addProductToPerson(personId: String, product: Products) {
        val person = getById(personId)
        person.addProduct(product)
        updatePerson(person)
    }
}
