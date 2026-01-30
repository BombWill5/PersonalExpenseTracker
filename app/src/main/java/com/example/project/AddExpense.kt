package com.example.project

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.navigation.fragment.findNavController
import androidx.room.Room
import com.example.project.databinding.FragmentAddExpenseBinding

class AddExpense : Fragment() {

    private lateinit var binding: FragmentAddExpenseBinding

    private lateinit var db : ExpenseDatabase
    private lateinit var expenseDAO : expenseDAO



    val categories = arrayListOf(
        "Select a category",
        "Restaurants and bars",
        "Transport",
        "Medical attention",
        "Rent",
        "Hosting",
        "Entertainment",
        "Supermarket",
        "Shopping",
        "Others"
    )

    val currencies = arrayListOf(
        "EUR",
        "USD",
        "MXN",
        "CHF",
        "ZL"
    )



    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = FragmentAddExpenseBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        db = ExpenseDatabase.getInstance(requireContext())
        expenseDAO = db.expenseDAO()



        val adapterCategory = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_spinner_item,
            categories
        )

        val adapterCurrency = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_spinner_item,
            currencies
        )

        adapterCategory.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        adapterCurrency.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)

        binding.currencySpinner.adapter = adapterCurrency
        binding.categorySpinner.adapter = adapterCategory


        binding.goBackButton.setOnClickListener {
            findNavController().navigate(R.id.action_addExpense_to_fragmentMain)
        }
        binding.addButton.setOnClickListener {
            addExpense()
        }




    }


    private fun buildExpenseDatabase(): ExpenseDatabase {
        val db = Room.databaseBuilder(
            requireContext().applicationContext,
            ExpenseDatabase::class.java, "expenses-database"
        )
            .allowMainThreadQueries()
            .build()
        return db
    }

    private fun getExpenseDAO(db: ExpenseDatabase): expenseDAO {
        val expenseDAO = db.expenseDAO()
        return expenseDAO
    }

    private fun addExpense() {
        val title = binding.ETtitle.text.toString()
        val category = binding.categorySpinner.selectedItem.toString()
        val amount = binding.ETamount.text.toString()
        val currency = binding.currencySpinner.selectedItem.toString()
        val day = binding.datePicker.dayOfMonth.toString()
        val month = binding.datePicker.month + 1
        val year = binding.datePicker.year.toString()
        val date = "$day/$month/$year"


        if(title.isBlank()){
            Toast.makeText(requireContext(), "Please, add a title.", Toast.LENGTH_SHORT).show()
            return
        }

        if(amount.isBlank()){
            Toast.makeText(requireContext(), "Please, add an amount.", Toast.LENGTH_SHORT).show()
            return
        }

        if(category == "Select a category"){
            Toast.makeText(requireContext(), "Please, select a category.", Toast.LENGTH_SHORT).show()
            return
        }

        val expense = Expense( title, category, amount, currency, date)
        expenseDAO.insertAll(expense)
        Toast.makeText(requireContext(), "Expense added", Toast.LENGTH_SHORT).show()
        findNavController().navigate(R.id.action_addExpense_to_fragmentMain)
    }
}



