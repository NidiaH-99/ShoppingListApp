package Entity
import Entity.Products

data class Person(
    var id: String,
    var name: String,
    var firstLastName: String,
    var secondLastName: String,
    var phone: Int,
    var email: String,
    val products: MutableList<Products> = mutableListOf()
) {
    fun addProduct(product: Products) {
        products.add(product)
    }

    fun removeProduct(productId: String) {
        products.removeAll { it.id == productId }
    }
}
