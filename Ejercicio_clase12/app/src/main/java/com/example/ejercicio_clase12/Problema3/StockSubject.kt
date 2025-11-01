package com.example.ejercicio_clase12.Problema3

import androidx.compose.runtime.mutableStateOf

//sujeto encargado de notificar suscriptores
class StockSubject {
    private val observers = mutableStateOf<StockObserver>()

    fun addObserver(o: StockObserver) { observers += o}
    fun removeObserver(o: StockObserver) { observers -= o}

    fun notifyChange(update: StockUpdate) {
        observers.forEach { it.onStockChanged(update)}
    }
}