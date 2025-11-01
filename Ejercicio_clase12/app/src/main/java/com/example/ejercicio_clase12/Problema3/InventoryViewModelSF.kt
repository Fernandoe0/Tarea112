package com.example.ejercicio_clase12.Problema3

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class InventoryViewModelSF(
    private val subject: StockSubject
) : ViewModel(), stockObserver {

    private val _stockFlow = MutableStateFlow<StockUpdate?>(null)
    val stockFlow: StateFlow<StockUpdate?> = _stockFlow

    init { subject.addObserver(this) }

    override fun onStockChanged(update: StockUpdate) {
        _stockFlow.value = update
    }

    override fun onCleared() {
        subject.removeObserver(this)
        super.onCleared()
    }
}