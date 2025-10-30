package lat.pam.speedyeatsapp

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import lat.pam.speedyeatsapp.databinding.FragmentAddressBinding

class AddressFragment : Fragment() {

    private var _binding: FragmentAddressBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentAddressBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.btnOrderKirim.setOnClickListener {
            val nama = binding.etNamaLengkapAlamat.text.toString().trim()
            val alamat = binding.etAlamat.text.toString().trim()

            if (nama.isEmpty() || alamat.isEmpty()) {
                Toast.makeText(requireContext(), "Nama dan Alamat tidak boleh kosong", Toast.LENGTH_SHORT).show()
            } else {
                // Navigasi ke layar sukses
                findNavController().navigate(R.id.action_addressFragment_to_successFragment)
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}