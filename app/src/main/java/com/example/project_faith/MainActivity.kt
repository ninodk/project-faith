package com.example.project_faith

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        //associatie tussen layout en activity / omzetting KT objecten
        setContentView(R.layout.activity_main)
    }
}