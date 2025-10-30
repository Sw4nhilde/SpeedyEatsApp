package lat.pam.speedyeatsapp

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.NavOptions
import androidx.navigation.fragment.findNavController
import lat.pam.speedyeatsapp.databinding.FragmentProfileBinding

class ProfileFragment : Fragment() {

    private var _binding: FragmentProfileBinding? = null
    private val binding get() = _binding!!

    private lateinit var sessionManager: SessionManager

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentProfileBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        sessionManager = SessionManager(requireContext())

        // 1. TAMPILKAN DATA USER
        val userDetails = sessionManager.getUserDetails()
        binding.tvProfileName.text = userDetails[SessionManager.KEY_NAMA_LENGKAP] ?: "Nama Tidak Ditemukan"
        binding.tvProfileUsername.text = userDetails[SessionManager.KEY_USERNAME] ?: "Username Tidak Ditemukan"

        // 2. FUNGSI LOGOUT
        binding.btnLogout.setOnClickListener {
            sessionManager.logoutUser()

            // Navigasi ke Auth dan bersihkan semua back stack
            findNavController().navigate(R.id.authFragment, null,
                NavOptions.Builder().setPopUpTo(R.id.nav_graph, true).build())
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}