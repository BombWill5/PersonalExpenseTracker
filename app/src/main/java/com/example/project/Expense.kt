package com.example.project

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class Expense(
    @PrimaryKey(autoGenerate = true) val expenseID: Int,
    @ColumnInfo(name = "title") val title: String?,
    @ColumnInfo(name = "category") val category: String?,
    @ColumnInfo(name = "amount") val amount: String?,
    @ColumnInfo(name = "currency") val currency: String?,
    @ColumnInfo(name = "date") val date: String?
){
    constructor(
        title: String?,
        category: String?,
        amount: String?,
        currency: String?,
        date: String?
    ) : this(0, title, category, amount, currency, date)
}