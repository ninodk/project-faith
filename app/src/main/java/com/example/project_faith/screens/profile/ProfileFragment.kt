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
import com.example.project_faith.databinding.FragmentProfileBinding

class ProfileFragment : Fragment() {
    private lateinit var binding: FragmentProfileBinding
    private lateinit var viewModel: ProfileViewModel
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

        viewModelFactory = ProfileViewModelFactory("@nino","none")
        viewModel = ViewModelProvider(this, viewModelFactory).get(ProfileViewModel::class.java)

        //Automate communication between PostViewModel and PostView layout
        binding.profileViewModel = viewModel
        //Adding LiveData's Lifecycle owner
        //Automates data binding layout -> no need for observers
        binding.lifecycleOwner = this

//        // Add observer for username - will replace later by ViewModel added to Data Binding!!
//        viewModel.username.observe(viewLifecycleOwner, Observer { newUsername ->
//            binding.textView.text = newUsername.toString()
//        })
//        // Add observer for avatar - will replace later by ViewModel added to Data Binding!!
//        viewModel.avatar.observe(viewLifecycleOwner, Observer { newAvatar ->
//            binding.textView2.text = newAvatar.toString()
//        })

        return binding.root
    }
}