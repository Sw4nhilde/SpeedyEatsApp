package lat.pam.speedyeatsapp

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.NavOptions
import androidx.navigation.fragment.findNavController
import lat.pam.speedyeatsapp.databinding.FragmentSuccessBinding

class SuccessFragment : Fragment() {

    private var _binding: FragmentSuccessBinding? = null
    private val binding get() = _binding!!

    private val cartViewModel: CartViewModel by activityViewModels()
    private lateinit var sessionManager: SessionManager

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentSuccessBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        sessionManager = SessionManager(requireContext())

        // 1. Tampilkan sapaan
        val user = sessionManager.getUserDetails()
        val namaLengkap = user[SessionManager.KEY_NAMA_LENGKAP] ?: "Pengguna"
        binding.tvSuccessMessage.text = "Halo $namaLengkap,\nTerima kasih sudah memesan dan mohon tunggu dikirim sampai kurir mengantarkan pesanan anda."

        // 2. Bersihkan keranjang
        cartViewModel.clearCart()

        // 3. Tombol kembali ke Home
        binding.btnKembaliHome.setOnClickListener {
            // Navigasi ke Home dan bersihkan semua back stack (Auth, Order, Address, Success)
            findNavController().navigate(R.id.homeFragment, null,
                NavOptions.Builder().setPopUpTo(R.id.nav_graph, true).build())
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}