package lat.pam.speedyeatsapp

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import lat.pam.speedyeatsapp.databinding.FragmentOrderBinding
import java.text.NumberFormat
import java.util.Locale

class OrderFragment : Fragment() {

    private var _binding: FragmentOrderBinding? = null
    private val binding get() = _binding!!

    // Dapatkan ViewModel yang sama dengan Home
    private val cartViewModel: CartViewModel by activityViewModels()

    private lateinit var cartAdapter: CartAdapter

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentOrderBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupRecyclerView()
        observeViewModel()

        binding.btnCheckout.setOnClickListener {
            findNavController().navigate(R.id.action_orderFragment_to_addressFragment)
        }
    }

    private fun setupRecyclerView() {
        cartAdapter = CartAdapter(
            cartItems = emptyList(),
            onIncrease = { cartItem -> cartViewModel.addItem(cartItem.food) },
            onDecrease = { cartItem -> cartViewModel.removeItem(cartItem.food) },
            onDelete = { cartItem -> cartViewModel.deleteItem(cartItem.food) }
        )
        binding.rvCartItems.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = cartAdapter
        }
    }

    private fun observeViewModel() {
        val localeID = Locale("in", "ID")
        // Buat format Rupiah tanpa desimal
        val formatRupiah = NumberFormat.getCurrencyInstance(localeID)
        formatRupiah.maximumFractionDigits = 0

        // Amati perubahan di keranjang
        cartViewModel.cartItems.observe(viewLifecycleOwner) { cartMap ->
            val items = cartMap.values.toList()
            cartAdapter.updateData(items)

            // Sembunyikan/tampilkan tombol checkout
            binding.btnCheckout.isEnabled = items.isNotEmpty()
            binding.bottomCheckoutLayout.visibility = if (items.isNotEmpty()) View.VISIBLE else View.GONE
        }

        // Amati perubahan total harga
        cartViewModel.totalPrice.observe(viewLifecycleOwner) { total ->
            binding.tvTotalBill.text = formatRupiah.format(total)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}