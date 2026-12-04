package com.example.greenfood.data.repository

import android.content.Context
import android.content.SharedPreferences
import com.example.greenfood.ui.viewmodel.UserAccount
import org.json.JSONArray
import org.json.JSONObject

class UserAccountPersistenceManager(context: Context) {
    private val prefs: SharedPreferences = context.getSharedPreferences("greenfood_user_data", Context.MODE_PRIVATE)

    fun saveAccounts(accounts: List<UserAccount>) {
        val array = JSONArray()
        accounts.forEach { acc ->
            val obj = JSONObject().apply {
                put("name", acc.name)
                put("phone", acc.phone)
                put("email", acc.email)
                put("passwordHash", acc.passwordHash)
            }
            array.put(obj)
        }
        prefs.edit().putString("registered_accounts_json", array.toString()).apply()
    }

    fun loadAccounts(): List<UserAccount> {
        val jsonStr = prefs.getString("registered_accounts_json", null) ?: return emptyList()
        return try {
            val array = JSONArray(jsonStr)
            val list = mutableListOf<UserAccount>()
            for (i in 0 until array.length()) {
                val obj = array.getJSONObject(i)
                list.add(
                    UserAccount(
                        name = obj.optString("name", ""),
                        phone = obj.optString("phone", ""),
                        email = obj.optString("email", ""),
                        passwordHash = obj.optString("passwordHash", "")
                    )
                )
            }
            list
        } catch (e: Exception) {
            emptyList()
        }
    }

    fun saveSession(isLoggedIn: Boolean, phone: String, name: String, email: String) {
        prefs.edit()
            .putBoolean("is_logged_in", isLoggedIn)
            .putString("logged_phone", phone)
            .putString("logged_name", name)
            .putString("logged_email", email)
            .apply()
    }

    fun loadSession(): SessionData? {
        val isLoggedIn = prefs.getBoolean("is_logged_in", false)
        if (!isLoggedIn) return null
        val phone = prefs.getString("logged_phone", "") ?: ""
        val name = prefs.getString("logged_name", "") ?: ""
        val email = prefs.getString("logged_email", "") ?: ""
        return SessionData(isLoggedIn, phone, name, email)
    }

    fun clearSession() {
        prefs.edit()
            .putBoolean("is_logged_in", false)
            .remove("logged_phone")
            .remove("logged_name")
            .remove("logged_email")
            .apply()
    }

    fun saveFavoriteRestaurants(favIds: Set<String>) {
        prefs.edit().putStringSet("favorite_restaurant_ids", favIds).apply()
    }

    fun loadFavoriteRestaurants(): Set<String> {
        return prefs.getStringSet("favorite_restaurant_ids", emptySet()) ?: emptySet()
    }
}

data class SessionData(
    val isLoggedIn: Boolean,
    val phone: String,
    val name: String,
    val email: String
)
