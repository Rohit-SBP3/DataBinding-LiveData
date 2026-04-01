package com.example.databindingwithlivedata

import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.databinding.DataBindingUtil
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.databindingwithlivedata.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    /* Data Binding:-
    * support library that allows you to bind UI components in your layouts to data sources
    * in your app using a declarative format rather than programmatically.
    *
    * findViewById.
    * Null Pointer Exception.
    * Performance & No Memory Leaks.
    * */

    lateinit var quoteViewModel: QuoteViewModel
    lateinit var dataBinding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        dataBinding = DataBindingUtil.setContentView(this, R.layout.activity_main)
        enableEdgeToEdge()
        // setContentView(R.layout.activity_main)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Old way
        /*val tvSup: TextView = findViewById<TextView>(R.id.tv_sup)
          val tvSub: TextView = findViewById<TextView>(R.id.tv_sub)
          val btn: Button = findViewById<Button>(R.id.btn_1)*/

        quoteViewModel = ViewModelProvider(this)[QuoteViewModel::class.java]
        dataBinding.viewModel = quoteViewModel
        dataBinding.lifecycleOwner = this

       /* quoteViewModel.quotesLiveData.observe(this) {
            dataBinding.quote = it
        }*/

        /*dataBinding.btn1.setOnClickListener {
            quoteViewModel.updateQuote(Quote("A man can't be a god!", "Rohit Singh"))
        }*/

        /*val quote = Quote("Man is his own god!", "Rohit Singh")
        dataBinding.quote = quote*/

    }
}