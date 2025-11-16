package com.example.vaccinationtracker

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import androidx.fragment.app.Fragment

class DashboardFragment : Fragment() {

    private lateinit var logoutBtn: Button
    private lateinit var childName: TextView
    private lateinit var childGender: TextView
    private lateinit var childDOB: TextView
    private lateinit var childAge: TextView
    private lateinit var childWeight: TextView
    private lateinit var childHeight: TextView
    private lateinit var completedVaccines: LinearLayout
    private lateinit var upcomingVaccines: LinearLayout

    private var parentIdNumber: String? = null

    companion object {
        private const val ARG_ID_NUMBER = "id_number"

        fun newInstance(idNumber: String): DashboardFragment {
            val fragment = DashboardFragment()
            val args = Bundle()
            args.putString(ARG_ID_NUMBER, idNumber)
            fragment.arguments = args
            return fragment
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            parentIdNumber = it.getString(ARG_ID_NUMBER)
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.dashboard_fragment, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Initialize views
        logoutBtn = view.findViewById(R.id.logoutBtn)
        childName = view.findViewById(R.id.childName)
        childGender = view.findViewById(R.id.childName)
        childDOB = view.findViewById(R.id.childDOB)
        childAge = view.findViewById(R.id.childAge)
        childWeight = view.findViewById(R.id.childWeight)
        childHeight = view.findViewById(R.id.childHeight)
        completedVaccines = view.findViewById(R.id.completedVaccines)
        upcomingVaccines = view.findViewById(R.id.upcomingVaccines)

        // Load data
        loadVaccinationData(parentIdNumber)

        // Set logout button click listener
        logoutBtn.setOnClickListener {
            logout()
        }
    }

    private fun loadVaccinationData(idNumber: String?) {
        // 🟢 DATABASE CONNECTION: ALL DATA COMES FROM DATABASE
        /*
        val database = VaccinationDatabaseHelper(requireContext())
        val child = database.getChildByParentId(idNumber)

        if (child != null) {
            // Populate child information FROM DATABASE
            tvChildName.text = child.name
            tvChildGender.text = child.gender
            tvChildDOB.text = child.dateOfBirth
            tvChildAge.text = child.age
            tvChildWeight.text = child.weight  // 🟢 FROM DATABASE
            tvChildHeight.text = child.height   // 🟢 FROM DATABASE

            // Query vaccines FROM DATABASE
            val completedVaccines = database.getCompletedVaccines(child.id)
            val upcomingVaccines = database.getUpcomingVaccines(child.id)

            populateVaccines(completedVaccines, upcomingVaccines)
        } else {
            showNoData()
        }
        */

        // TEMPORARY: Using mock data for testing
        val data = fetchMockData()

        childName.text = data.child.name
        childGender.text = data.child.gender
        childDOB.text = data.child.dateOfBirth
        childAge.text = data.child.age
        childWeight.text = data.child.weight
        childHeight.text = data.child.height

        populateVaccines(data.completedVaccines, data.upcomingVaccines)
    }

    private fun populateVaccines(completed: List<Vaccine>, upcoming: List<Vaccine>) {
        // Populate completed vaccines
        completed.removeAllViews()
        if (completed.isEmpty()) {
            addNoDataText(completedVaccines, "No completed vaccines yet")
        } else {
            completed.forEach { vaccine ->
                addVaccineItem(completedVaccines, vaccine)
            }
        }

        // Populate upcoming vaccines
        upcomingVaccines.removeAllViews()
        if (upcoming.isEmpty()) {
            addNoDataText(upcomingVaccines, "No upcoming vaccines")
        } else {
            upcoming.forEach { vaccine ->
                addVaccineItem(upcomingVaccines, vaccine)
            }
        }
    }

    private fun addVaccineItem(container: LinearLayout, vaccine: Vaccine) {
        val view = LayoutInflater.from(requireContext())
            .inflate(R.layout.vaccine_item, container, false)

        val VaccineName = view.findViewById<TextView>(R.id.VaccineName)
        val VaccineDate = view.findViewById<TextView>(R.id.VaccineDate)

        VaccineName.text = vaccine.name
        VaccineDate.text = "Date: ${vaccine.date}"

        container.addView(view)
    }

    private fun addNoDataText(container: LinearLayout, message: String) {
        val textView = TextView(requireContext())
        textView.text = message
        textView.textSize = 14f
        textView.setPadding(8, 8, 8, 8)
        container.addView(textView)
    }

    private fun showNoData() {
        childName.text = "No data found"
        childGender.text = "-"
        childDOB.text = "-"
        childAge.text = "-"
        childWeight.text = "-"
        childHeight.text = "-"
        addNoDataText(completedVaccines, "No data available")
        addNoDataText(upcomingVaccines, "No data available")
    }

    private fun logout() {
        // Navigate back to login fragment
        (activity as MainActivity).loadFragment(LoginFragment())
    }

    // TEMPORARY: Mock data - 🟢 REPLACE WITH DATABASE
    private fun fetchMockData(): VaccinationRecord {
        val child = Child(
            id = "1",
            name = "Jane Wanjiku",
            gender = "Female",
            dateOfBirth = "15/03/2023",
            age = "1 year 8 months",
            weight = "10.5 kg",
            height = "78 cm"
        )

        val completed = listOf(
            Vaccine("BCG", "15/03/2023", "Completed"),
            Vaccine("OPV 0", "15/03/2023", "Completed"),
            Vaccine("DTP-HepB-Hib 1", "15/05/2023", "Completed"),
            Vaccine("OPV 1", "15/05/2023", "Completed"),
            Vaccine("Pneumococcal 1", "15/05/2023", "Completed")
        )

        val upcoming = listOf(
            Vaccine("Measles-Rubella 1", "15/12/2024", "Upcoming"),
            Vaccine("Vitamin A", "15/12/2024", "Upcoming")
        )

        return VaccinationRecord(child, completed, upcoming)
    }
}
