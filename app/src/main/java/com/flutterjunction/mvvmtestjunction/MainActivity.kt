package com.flutterjunction.mvvmtestjunction

import android.os.Bundle
import android.util.Log

import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.flutterjunction.mvvmtestjunction.adapter.ProductAdapter
import com.flutterjunction.mvvmtestjunction.viewmodels.MainViewModel
import com.flutterjunction.mvvmtestjunction.viewmodels.MainViewModelFactory


class MainActivity : AppCompatActivity() {
    lateinit var mainViewModel: MainViewModel
    lateinit var recyclerView: RecyclerView
    lateinit var adapter: ProductAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        recyclerView = findViewById(R.id.productList)
        recyclerView.layoutManager = GridLayoutManager(this, 2)

        val repository = (application as StoreApplication).productRepository
        mainViewModel = ViewModelProvider(this, MainViewModelFactory(repository))[MainViewModel::class.java]

        mainViewModel.getProducts()

        mainViewModel.products.observe(this, Observer {
            when (it) {
                is NetworkResult.Success -> {
                    Log.d("JunctionMAIN", it.data.toString())
                    adapter = ProductAdapter(it.data!!)
                    recyclerView.adapter = adapter

                }

                is NetworkResult.Error -> {  Log.d("JunctionMAIN", "ERROR....")}
                is NetworkResult.Loading<*> -> {
                    Log.d("JunctionMAIN", "LOADING....")
                }
            }
        })
    }
}