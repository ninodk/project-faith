package com.example.project_faith

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.databinding.DataBindingUtil
import androidx.drawerlayout.widget.DrawerLayout
import androidx.navigation.NavController
import androidx.navigation.findNavController
import androidx.navigation.ui.AppBarConfiguration
import androidx.navigation.ui.NavigationUI
import com.example.project_faith.databinding.ActivityMainBinding
import com.google.android.material.bottomnavigation.BottomNavigationView
import timber.log.Timber

class MainActivity : AppCompatActivity() {
    private lateinit var drawerLayout: DrawerLayout
    private lateinit var appBarConfiguration: AppBarConfiguration

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Timber.i("OnCreate Called")
        //Association between Layout and Activity
        setContentView(R.layout.activity_main)


        // Initialize drawer layout
        drawerLayout = findViewById(R.id.drawerLayout)

        //  Up Button Support
        //Alternative method because we in activity method
        //We get NavController from NavHostFragment with the ID by using KTX extension
        val navController = this.findNavController(R.id.navHostFragment)
        //Link the NavController to our ActionBar
        // We add drawer layout as 3rd param
        NavigationUI.setupActionBarWithNavController(this, navController, drawerLayout)
        appBarConfiguration = AppBarConfiguration(navController.graph, drawerLayout)

        val bottomNavigationView = findViewById<BottomNavigationView>(R.id.bottom_navigation)
        NavigationUI.setupWithNavController(bottomNavigationView, navController)
        // Set up navigation UI to know about navigation view
        NavigationUI.setupWithNavController(bottomNavigationView, navController)

    }

    override fun onSupportNavigateUp(): Boolean {
        val navController = this.findNavController(R.id.navHostFragment)
        // When we reach our startdestination we replace the up button with the Navigation Drawer Button
        // By Navigation UI
        //return NavigationUI.navigateUp(navController, drawerLayout)
        return navController.navigateUp()
    }

    override fun onStart() {
        super.onStart()
        Timber.i("onStart Called")
    }
}