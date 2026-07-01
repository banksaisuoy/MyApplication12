package com.example.myapplication.data

object AuthRepository {
    private var currentUser: User? = null

    fun login(email: String, password: String): Boolean {
        // Mock authentication logic
        if (email.isNotBlank() && password.length >= 6) {
            currentUser = User(id = "1", email = email, name = email.substringBefore("@"))
            return true
        }
        return false
    }

    fun getCurrentUser(): User? {
        return currentUser
    }

    fun logout() {
        currentUser = null
    }
}
