package com.example.vaccinationtracker

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.fragment.app.Fragment


class LoginFragment : Fragment() {

    private lateinit var inputNumber: EditText
    private lateinit var inputPassword: EditText
    private lateinit var loginBtn: Button
    private lateinit var error: TextView

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.login_fragment, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Initialize views
        inputNumber = view.findViewById(R.id.inputNumber)
        inputPassword = view.findViewById(R.id.inputPassword)
        loginBtn = view.findViewById(R.id.loginBtn)
        error = view.findViewById(R.id.error)

        // Set login button click listener
        loginBtn.setOnClickListener {
            handleLogin()
        }
    }

    private fun handleLogin() {
        val idNumber = inputNumber.text.toString().trim()
        val password = inputPassword.text.toString().trim()

        // Validate inputs
        when {
            idNumber.isEmpty() -> {
                showError("Please enter your ID number")
                return
            }
            password.isEmpty() -> {
                showError("Please enter your password")
                return
            }
            !isValidKenyanId(idNumber) -> {
                showError("Invalid Kenyan ID number (7-8 digits required)")
                return
            }
        }

        // Hide error message
        error.visibility = View.GONE

        // 🟢 DATABASE CONNECTION NEEDED HERE
        authenticateUser(idNumber, password)
    }

    private fun authenticateUser(idNumber: String, password: String) {
        // 🟢 DATABASE CONNECTION: Replace with actual database authentication
        /*
        val database = VaccinationDatabaseHelper(requireContext())
        val parent = database.verifyParentCredentials(idNumber, password)

        if (parent != null) {
            // Login successful - navigate to dashboard
            val dashboardFragment = DashboardFragment.newInstance(idNumber)
            (activity as MainActivity).loadFragment(dashboardFragment)
        } else {
            showError("Invalid ID number or password")
        }
        */

        // TEMPORARY: Mock authentication for testing
        val isValid = true

        if (isValid) {
            // Navigate to dashboard fragment
            val dashboardFragment = DashboardFragment.newInstance(idNumber)
            (activity as MainActivity).loadFragment(dashboardFragment)
        } else {
            showError("Invalid ID number or password")
        }
    }

    private fun isValidKenyanId(idNumber: String): Boolean {
        return idNumber.matches(Regex("^[0-9]{7,8}$"))
    }

    private fun showError(message: String) {
        error.text = message
        error.visibility = View.VISIBLE
    }
}