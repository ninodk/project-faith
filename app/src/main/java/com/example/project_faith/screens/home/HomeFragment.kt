package com.example.project_faith.screens.home

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.view.MenuHost
import androidx.databinding.DataBindingUtil
import androidx.fragment.app.Fragment
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.Navigation
import androidx.navigation.findNavController
import com.example.project_faith.R
import com.example.project_faith.database.FaithDatabase
import com.example.project_faith.databinding.FragmentHomeBinding
import com.example.project_faith.screens.addPost.AddPostFragment
import com.example.project_faith.screens.posts.PostViewModel
import com.example.project_faith.screens.posts.PostViewModelFactory
import timber.log.Timber

class HomeFragment : Fragment() {
    private lateinit var binding: FragmentHomeBinding
    private lateinit var homeViewModel: HomeViewModel
    private lateinit var homeViewModelFactory: HomeViewModelFactory

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = DataBindingUtil.inflate(inflater, R.layout.fragment_home, container, false)

        /**
         * Application Context reference to its connected fragment
         * We pass this to our ViewModelProvider
         * Function requireNotNull
         *      @throws: IllegalArgumentException when value is null
         */
        val application = requireNotNull(this.activity).application
        /**
         * Defining a data source through a dependency of a DAO
         */
        val dataSource = FaithDatabase.getInstance(application).postDao
        /**
         * First time of execution of this line and request a HomeViewModel from the ViewModelProvider
         *      Creates a new instance of HomeViewModel
         *      That instance is associated with this fragment class
         * ViewModelProviders called again? (ex. Configuration Change)
         *      return a reference to an pre-existing HomeViewModel associated with this UI Controller/Fragment
         *      This reestablishes the connection to the same ViewModel
         */
        homeViewModelFactory = HomeViewModelFactory(dataSource, application)
        homeViewModel = ViewModelProvider(this, homeViewModelFactory)[HomeViewModel::class.java]

        /**
         * Setting current activity as Lifecycle owner of the binding
         *      Observing binding LiveData updates
         */
        binding.lifecycleOwner = this
        /**
         * Automate communication between HomeViewModel and HomeView layout
         */
        binding.homeViewModel = homeViewModel

        binding.addPostButton.setOnClickListener(
            //Navigation controller ophalen van Navigation Host
            //Nodig om te kunnen navigeren tussen verschillende bestemmingen
            Navigation.createNavigateOnClickListener(R.id.action_homeFragment_to_addPostFragment)
        )

        return binding.root
    }
}