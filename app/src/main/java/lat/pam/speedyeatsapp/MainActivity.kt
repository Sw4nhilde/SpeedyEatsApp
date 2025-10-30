package lat.pam.speedyeatsapp
import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.setupWithNavController
import lat.pam.speedyeatsapp.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val navHostFragment = supportFragmentManager.findFragmentById(R.id.nav_host_fragment) as NavHostFragment
        val navController = navHostFragment.navController

        // Hubungkan Bottom Nav dengan NavController
        binding.bottomNavigation.setupWithNavController(navController)

        // Sembunyikan Bottom Nav di layar non-utama (Splash, Auth, Login, dll)
        navController.addOnDestinationChangedListener { _, destination, _ ->
            when (destination.id) {
                // Tampilkan di 3 tab utama
                R.id.homeFragment,
                R.id.orderFragment,
                R.id.profileFragment -> {
                    binding.bottomNavigation.visibility = View.VISIBLE
                }
                // Sembunyikan di semua layar lain
                else -> {
                    binding.bottomNavigation.visibility = View.GONE
                }
            }
        }
    }
}