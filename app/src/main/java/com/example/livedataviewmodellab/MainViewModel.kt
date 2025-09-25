package com.example.livedataviewmodellab

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class MainViewModel : ViewModel() {
    private val _items = MutableLiveData<List<String>>()
    val items: LiveData<List<String>> get() = _items

    init {
        loadInitialData()
    }

    private fun loadInitialData() {
        _items.value = listOf("Item 1", "Item 2", "Item 3")
    }

    fun updateList() {
        _items.value = listOf("Updated Item 1", "Updated Item 2", "Updated Item 3", "New Item 4")
    }
}