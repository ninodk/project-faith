package com.example.project_faith

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.navigation.findNavController
import androidx.navigation.ui.NavigationUI

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        //  Up Button Support
        //Alternative method because we in activity method
        //We get NavController from NavHostFragment with the ID by using KTX extension
        val navController = this.findNavController(R.id.myNavHostFragment)
        //Link the NavController to our ActionBar
        NavigationUI.setupActionBarWithNavController(this, navController)


        //Association between Layout and Activity
        setContentView(R.layout.activity_main)
    }

    override fun onSupportNavigateUp(): Boolean {
        val navController = this.findNavController(R.id.myNavHostFragment)
        return navController.navigateUp()
    }
}