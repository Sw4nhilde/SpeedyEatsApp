package lat.pam.speedyeatsapp

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import lat.pam.speedyeatsapp.databinding.ListItemCartBinding
import java.text.NumberFormat
import java.util.Locale

class CartAdapter(
    private var cartItems: List<CartItem>, // Gunakan CartItem, bukan Food
    private val onIncrease: (CartItem) -> Unit,
    private val onDecrease: (CartItem) -> Unit,
    private val onDelete: (CartItem) -> Unit
) : RecyclerView.Adapter<CartAdapter.CartViewHolder>() {

    inner class CartViewHolder(private val binding: ListItemCartBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(cartItem: CartItem) {
            val localeID = Locale("in", "ID")
            val formatRupiah = NumberFormat.getCurrencyInstance(localeID)

            binding.tvCartFoodName.text = cartItem.food.name
            val totalPricePerItem = cartItem.food.price * cartItem.quantity
            binding.tvCartPrice.text = formatRupiah.format(totalPricePerItem)

            binding.ivCartImage.setImageResource(cartItem.food.imageResId)
            binding.tvCartQuantity.text = cartItem.quantity.toString()

            // Tambahkan listener
            binding.ivIncrease.setOnClickListener { onIncrease(cartItem) }
            binding.ivDecrease.setOnClickListener { onDecrease(cartItem) }
            binding.ivDelete.setOnClickListener { onDelete(cartItem) }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CartViewHolder {
        val binding = ListItemCartBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return CartViewHolder(binding)
    }

    override fun onBindViewHolder(holder: CartViewHolder, position: Int) {
        holder.bind(cartItems[position])
    }

    override fun getItemCount() = cartItems.size

    // Fungsi untuk update data dari ViewModel
    fun updateData(newItems: List<CartItem>) {
        cartItems = newItems
        notifyDataSetChanged() // Cara sederhana, bisa diganti DiffUtil jika ada waktu
    }
}