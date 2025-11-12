package com.example.lab_week_10.viewmodels

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class TotalViewModel: ViewModel() {
    private val _totalValue = MutableLiveData<Int>()
    val totalValue: LiveData<Int> = _totalValue

    private val _totalDate = MutableLiveData<String>()
    val totalDate: LiveData<String> = _totalDate

    init {
        _totalValue.value = 0
    }

    fun incrementTotal() {
        val currentValue = _totalValue.value?: 0
        _totalValue.value = currentValue + 1
    }

    fun setTotalValue(newTotal: Int) {
        _totalValue.value = newTotal
    }

    fun setTotalDate(newDate: String) {
        _totalDate.value = newDate
    }
}