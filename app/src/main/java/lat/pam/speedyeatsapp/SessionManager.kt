package lat.pam.speedyeatsapp

import android.content.Context
import android.content.SharedPreferences

class SessionManager(context: Context) {

    private val sharedPreferences: SharedPreferences
    private val editor: SharedPreferences.Editor

    companion object {
        private const val PREF_NAME = "UtsAppSession"
        private const val KEY_IS_LOGGED_IN = "isLoggedIn"
        const val KEY_USERNAME = "username"
        const val KEY_NAMA_LENGKAP = "namaLengkap"
    }

    init {
        sharedPreferences = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        editor = sharedPreferences.edit()
    }

    // Fungsi untuk menyimpan data saat register/login
    fun createLoginSession(username: String, namaLengkap: String) {
        editor.putBoolean(KEY_IS_LOGGED_IN, true)
        editor.putString(KEY_USERNAME, username)
        editor.putString(KEY_NAMA_LENGKAP, namaLengkap)
        editor.apply()
    }

    fun isLoggedIn(): Boolean {
        return sharedPreferences.getBoolean(KEY_IS_LOGGED_IN, false)
    }

    fun getUserDetails(): HashMap<String, String?> {
        val user = HashMap<String, String?>()
        user[KEY_USERNAME] = sharedPreferences.getString(KEY_USERNAME, null)
        user[KEY_NAMA_LENGKAP] = sharedPreferences.getString(KEY_NAMA_LENGKAP, null)
        return user
    }
    fun logoutUser() {
        editor.clear()
        editor.apply()
    }

}