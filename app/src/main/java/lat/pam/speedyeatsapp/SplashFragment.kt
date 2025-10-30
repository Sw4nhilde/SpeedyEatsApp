package lat.pam.speedyeatsapp

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.NavOptions
import androidx.navigation.fragment.findNavController
import lat.pam.speedyeatsapp.databinding.FragmentSplashBinding

class SplashFragment : Fragment() {

    private var _binding: FragmentSplashBinding? = null
    private val binding get() = _binding!!
    private lateinit var sessionManager: SessionManager // Asumsi Anda sudah punya SessionManager.kt

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentSplashBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        sessionManager = SessionManager(requireContext())

        // Handler untuk delay 2 detik
        Handler(Looper.getMainLooper()).postDelayed({
            // Cek agar aplikasi tidak crash jika user keburu keluar
            if (isAdded) {
                if (sessionManager.isLoggedIn()) {
                    // Jika SUDAH, ke Home. Hapus Splash dari back stack.
                    findNavController().navigate(R.id.action_splashFragment_to_homeFragment, null,
                        NavOptions.Builder().setPopUpTo(R.id.splashFragment, true).build())
                } else {
                    // Jika BELUM, ke Auth. Hapus Splash dari back stack.
                    findNavController().navigate(R.id.action_splashFragment_to_authFragment, null,
                        NavOptions.Builder().setPopUpTo(R.id.splashFragment, true).build())
                }
            }
        }, 2000) // 2000 milidetik = 2 detik
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}