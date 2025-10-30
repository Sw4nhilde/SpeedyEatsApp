package lat.pam.speedyeatsapp

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

// Ini akan menyimpan data keranjang
data class CartItem(val food: Food, var quantity: Int = 1)

class CartViewModel : ViewModel() {

    private val _cartItems = MutableLiveData<MutableMap<String, CartItem>>(mutableMapOf())
    val cartItems: LiveData<MutableMap<String, CartItem>> get() = _cartItems

    private val _totalPrice = MutableLiveData<Double>(0.0)
    val totalPrice: LiveData<Double> get() = _totalPrice

    fun addItem(food: Food) {
        val map = _cartItems.value ?: mutableMapOf()
        val item = map[food.id]

        if (item == null) {
            map[food.id] = CartItem(food, 1) // Tambah baru
        } else {
            item.quantity++ // Tambah kuantitas
        }
        _cartItems.value = map
        calculateTotal()
    }

    fun removeItem(food: Food) {
        val map = _cartItems.value ?: mutableMapOf()
        val item = map[food.id]

        if (item != null) {
            if (item.quantity > 1) {
                item.quantity-- // Kurangi kuantitas
            } else {
                map.remove(food.id) // Hapus item
            }
        }
        _cartItems.value = map
        calculateTotal()
    }

    fun deleteItem(food: Food) {
        val map = _cartItems.value ?: mutableMapOf()
        map.remove(food.id)
        _cartItems.value = map
        calculateTotal()
    }

    fun clearCart() {
        _cartItems.value = mutableMapOf()
        _totalPrice.value = 0.0
    }

    private fun calculateTotal() {
        val map = _cartItems.value ?: mutableMapOf()
        var total = 0.0
        map.values.forEach { cartItem ->
            total += cartItem.food.price * cartItem.quantity
        }
        _totalPrice.value = total
    }
}