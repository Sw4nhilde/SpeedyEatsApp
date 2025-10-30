package lat.pam.speedyeatsapp

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.recyclerview.widget.LinearLayoutManager
import lat.pam.speedyeatsapp.databinding.FragmentHomeBinding
import java.util.UUID // Untuk ID unik

class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    private lateinit var sessionManager: SessionManager
    private val cartViewModel: CartViewModel by activityViewModels()

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        sessionManager = SessionManager(requireContext())

        // Tampilkan sapaan "Hi..."
        val user = sessionManager.getUserDetails()
        binding.tvGreeting.text = "Hi ${user[SessionManager.KEY_NAMA_LENGKAP] ?: "User"},"

        // === LISTENER PROMO (INI YANG DIUBAH) ===
        binding.btnOrderNowPromo.setOnClickListener {
            // 1. Buat item promo "Ayam Bakar"
            val promoFood = Food(
                id = "promo_ayam", // ID unik untuk item promo
                name = "Ayam Bakar Promo",
                price = 28000.0,
                description = "Ayam bakar madu spesial promo",
                imageResId = R.drawable.ayam_bakar
            )

            // 2. Masukkan ke keranjang (ViewModel)
            cartViewModel.addItem(promoFood)

            // 3. Tampilkan Toast message
            Toast.makeText(requireContext(), "${promoFood.name} ditambahkan ke keranjang", Toast.LENGTH_SHORT).show()
        }

        // Panggil fungsi untuk setup "Popular food"
        setupPopularFood()
    }

    private fun setupPopularFood() {

        // === DAFTAR 10 MENU BERBEDA (TIDAK HANYA NASGOR) ===
        val foodList = listOf(
            Food(UUID.randomUUID().toString(), "Nasi Goreng", 25000.0, "Nasi goreng spesial", R.drawable.nasi_goreng),
            Food(UUID.randomUUID().toString(), "Mie Ayam", 20000.0, "Mie ayam bakso", R.drawable.mie_ayam),
            Food(UUID.randomUUID().toString(), "Soto Betawi", 30000.0, "Soto daging santan", R.drawable.soto_betawi),
            Food(UUID.randomUUID().toString(), "Ayam Bakar", 28000.0, "Ayam bakar madu", R.drawable.ayam_bakar),
            Food(UUID.randomUUID().toString(), "Gado-Gado", 22000.0, "Gado-gado siram", R.drawable.gado),
            Food(UUID.randomUUID().toString(), "Sate Ayam", 35000.0, "Sate 10 tusuk", R.drawable.sate_ayam),
            Food(UUID.randomUUID().toString(), "Gurame Bakar", 55000.0, "Gurame ukuran sedang", R.drawable.gurame_bakar),
            Food(UUID.randomUUID().toString(), "Karedok", 19000.0, "Sayuran mentah", R.drawable.karedok),
            Food(UUID.randomUUID().toString(), "Nila Goreng", 27000.0, "Nila goreng sambal", R.drawable.nila_goreng),
            Food(UUID.randomUUID().toString(), "Combro", 15000.0, "Combro isi oncom", R.drawable.combro)
        )

        // Setup Adapter
        val foodAdapter = FoodAdapter(foodList) { foodDiklik ->
            cartViewModel.addItem(foodDiklik)
            Toast.makeText(requireContext(), "${foodDiklik.name} ditambahkan", Toast.LENGTH_SHORT).show()
        }

        // Setup RecyclerView
        binding.rvFoodList.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = foodAdapter
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}