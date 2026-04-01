package com.example.databindingwithlivedata

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import android.util.Log

class QuoteViewModel: ViewModel() {

    private val _quotesLiveData = MutableLiveData<Quote>(Quote("Man is his own god!", "Rohit Singh"))
    val quotesLiveData: LiveData<Quote> = _quotesLiveData

    fun updateQuote(quote: Quote){
        _quotesLiveData.value = quote
    }

    fun updateQ(){
        _quotesLiveData.value = Quote("Life is a blessing","Rohit Singh")
    }
}