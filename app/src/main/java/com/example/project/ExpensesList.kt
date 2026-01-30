package com.example.project

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import androidx.navigation.fragment.findNavController
import com.example.project.databinding.FragmentAddExpenseBinding
import com.example.project.databinding.FragmentExpensesListBinding

class ExpensesList : Fragment() {
    private lateinit var binding: FragmentExpensesListBinding
    private val listOfExpenses = ArrayList<String>()
    private val expensesRaw = ArrayList<Expense>()



    private lateinit var adapter: ArrayAdapter<String>

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = FragmentExpensesListBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val db = ExpenseDatabase.getInstance(requireContext())
        val dao = db.expenseDAO()

        adapter = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_list_item_1,
            listOfExpenses
        )
        binding.LVexpenses.adapter = adapter

        binding.goBackButton.setOnClickListener {
            findNavController().navigate(R.id.action_expensesList_to_fragmentMain)
        }

        binding.eurButton.setOnClickListener {
            val expenses = dao.getByCurrency("EUR")
            initLists(expenses)
            adapter.notifyDataSetChanged()
        }

        binding.usdButton.setOnClickListener {
            val expenses = dao.getByCurrency("USD")
            initLists(expenses)
            adapter.notifyDataSetChanged()
        }

        binding.mxnButton.setOnClickListener {
            val expenses = dao.getByCurrency("MXN")
            initLists(expenses)
            adapter.notifyDataSetChanged()
        }

        binding.chfButton.setOnClickListener {
            val expenses = dao.getByCurrency("CHF")
            initLists(expenses)
            adapter.notifyDataSetChanged()
        }

        binding.zlButton.setOnClickListener {
            val expenses = dao.getByCurrency("ZL")
            initLists(expenses)
            adapter.notifyDataSetChanged()
        }

        binding.resetButton.setOnClickListener {
            val expenses = dao.getAll()
            initLists(expenses)
            adapter.notifyDataSetChanged()
        }

        binding.LVexpenses.setOnItemLongClickListener { _, _, position, _ ->
            val expenseToDelete = expensesRaw[position]

            dao.delete(expenseToDelete)

            expensesRaw.removeAt(position)
            listOfExpenses.removeAt(position)

            adapter.notifyDataSetChanged()
            true
        }


        val initialExpenses = dao.getAll()
        initLists(initialExpenses)
        adapter.notifyDataSetChanged()


    }

    private fun initLists(expenses: List<Expense>) {
        listOfExpenses.clear()
        expensesRaw.clear()


        var sumEUR = 0f
        var sumUSD = 0f
        var sumMXN = 0f
        var sumCHF = 0f
        var sumZL = 0f

        for (e in expenses) {
            expensesRaw.add(e)
            listOfExpenses.add("${e.title} | ${e.category} | ${e.amount} ${e.currency} | ${e.date}")
            when (e.currency) {
                "EUR" -> sumEUR += e.amount.toString().toFloat()
                "USD" -> sumUSD += e.amount.toString().toFloat()
                "MXN" -> sumMXN += e.amount.toString().toFloat()
                "CHF" -> sumCHF += e.amount.toString().toFloat()
                "ZL" -> sumZL += e.amount.toString().toFloat()
            }
        }

        binding.TVeur.text = "EUR: $sumEUR"
        binding.TVusd.text = "USD: $sumUSD"
        binding.TVmxn.text = "MXN: $sumMXN"
        binding.TVchf.text = "CHF: $sumCHF"
        binding.TVzl.text = "ZL: $sumZL"
    }
}



