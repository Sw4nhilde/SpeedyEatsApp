package lat.pam.speedyeatsapp

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.navigation.NavOptions
import androidx.navigation.fragment.findNavController
import lat.pam.speedyeatsapp.databinding.FragmentRegisterBinding

class RegisterFragment : Fragment() {

    private var _binding: FragmentRegisterBinding? = null
    private val binding get() = _binding!!
    private lateinit var sessionManager: SessionManager

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentRegisterBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        sessionManager = SessionManager(requireContext())

        binding.btnRegister.setOnClickListener {
            val namaLengkap = binding.etNamaLengkap.text.toString().trim()
            val username = binding.etUsernameRegister.text.toString().trim()
            val password = binding.etPasswordRegister.text.toString()

            if (namaLengkap.isEmpty() || username.isEmpty() || password.isEmpty()) {
                Toast.makeText(requireContext(), "Semua field harus diisi", Toast.LENGTH_SHORT).show()
            } else {
                // Simpan sesi
                sessionManager.createLoginSession(username, namaLengkap)

                // Pindah ke Home, dan HAPUS semua layar Auth/Login/Register dari back stack
                findNavController().navigate(R.id.action_registerFragment_to_homeFragment, null,
                    NavOptions.Builder().setPopUpTo(R.id.authFragment, true).build())
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}