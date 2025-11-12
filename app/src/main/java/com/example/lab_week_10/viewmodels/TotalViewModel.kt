package com.example.lab_week_10.viewmodels

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class TotalViewModel: ViewModel() {
    private val _total = MutableLiveData<Int>()
    var total: LiveData<Int> = _total

    init {
        _total.value = 0
    }

    fun incrementTotal() {
        val currentValue = _total.value ?: 0
        _total.value = currentValue + 1
    }
}