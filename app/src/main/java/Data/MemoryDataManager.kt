package Data

import Entity.Person

import Entity.Products

object MemoryDataManager {

    private val personList = mutableListOf<Person>()
    private val productList = mutableListOf<Products>()

    fun add(obj: Any) {
        when (obj) {
            is Person -> personList.add(obj)
            is Products -> productList.add(obj)
            else -> throw Exception("Unsupported type")
        }
    }

    fun update(obj: Any) {
        when (obj) {
            is Person -> {
                remove(obj.id)
                personList.add(obj)
            }
            is Products -> {
                productList.removeIf { it.id == obj.id }
                productList.add(obj)
            }
        }
    }

    fun remove(id: String) {
        personList.removeIf { it.id == id }
        productList.removeIf { it.id == id }
    }

    fun getAllPersons(): List<Person> = personList

    fun getAllProducts(): List<Products> = productList

    fun getById(id: String): Any? {
        return personList.firstOrNull { it.id == id }
            ?: productList.firstOrNull { it.id == id }
    }

    fun getByFullName(fullName: String): Person? {
        return personList.firstOrNull {
            "${it.name} ${it.firstLastName} ${it.secondLastName}"
                .equals(fullName, ignoreCase = true)
        }
    }
}
