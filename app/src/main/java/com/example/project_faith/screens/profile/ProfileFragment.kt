package com.example.project_faith.screens.profile

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.databinding.DataBindingUtil
import androidx.fragment.app.Fragment
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider
import com.example.project_faith.R
import com.example.project_faith.database.FaithDatabase
import com.example.project_faith.databinding.FragmentProfileBinding

class ProfileFragment : Fragment() {
    private lateinit var binding: FragmentProfileBinding
    private lateinit var profileViewModel: ProfileViewModel
    private lateinit var viewModelFactory: ProfileViewModelFactory

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = DataBindingUtil.inflate(inflater, R.layout.fragment_profile, container, false)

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
        val dataSource = FaithDatabase.getInstance(application).userDao
        /**
         * First time of execution of this line and request a ViewModel from the ViewModelProvider
         *      Creates a new instance of PostViewModel
         *      That instance is associated with this fragment class
         * ViewModelProviders called again? (ex. Configuration Change)
         *      return a reference to an pre-existing ViewModel associated with this UI Controller/Fragment
         *      This reestablishes the connection to the same ViewModel
         */
        viewModelFactory = ProfileViewModelFactory(dataSource, application)
        profileViewModel = ViewModelProvider(this, viewModelFactory)[ProfileViewModel::class.java]
        /**
         * Setting current activity as Lifecycle owner of the binding
         *      Observing binding LiveData updates
         */
        binding.lifecycleOwner = this
        /**
         * Automate communication between ViewModel and ProfileView layout
         */
        binding.profileViewModel = profileViewModel

        return binding.root
    }
}