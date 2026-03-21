package com.stivenlopera.lorq2.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class SearchViewModel : ViewModel() {

    private val _searchText = MutableLiveData("")
    val searchText: LiveData<String> = _searchText

    fun updateText(newText: String) {
        if (_searchText.value != newText) {
            _searchText.value = newText
        }
    }
}

