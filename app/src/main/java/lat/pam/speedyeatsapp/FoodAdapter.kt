package lat.pam.speedyeatsapp

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import lat.pam.speedyeatsapp.databinding.ListItemFoodBinding // <-- CHANGE HERE

class FoodAdapter(
    private val foodList: List<Food>,
    private val onItemClick: (Food) -> Unit
) : RecyclerView.Adapter<FoodAdapter.FoodViewHolder>() {

    // ViewHolder untuk setiap item di RecyclerView
    inner class FoodViewHolder(val binding: ListItemFoodBinding) : RecyclerView.ViewHolder(binding.root) { // <-- CHANGE HERE
        fun bind(food: Food) {
            binding.ivFoodImage.setImageResource(food.imageResId)
            binding.tvFoodName.text = food.name
            binding.tvFoodPrice.text = "Rp ${food.price.toInt()}" // Format harga sesuai kebutuhan

            // Menangani klik pada item
            binding.root.setOnClickListener {
                onItemClick(food)
            }
        }
    }

    // Membuat ViewHolder baru
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): FoodViewHolder {
        val binding = ListItemFoodBinding.inflate(LayoutInflater.from(parent.context), parent, false) // <-- CHANGE HERE
        return FoodViewHolder(binding)
    }

    // Menghubungkan data ke ViewHolder
    override fun onBindViewHolder(holder: FoodViewHolder, position: Int) {
        holder.bind(foodList[position])
    }

    // Mengembalikan jumlah total item
    override fun getItemCount(): Int {
        return foodList.size
    }
}
