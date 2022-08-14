package com.example.project_faith.screens.home

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.view.MenuHost
import androidx.databinding.DataBindingUtil
import androidx.fragment.app.Fragment
import androidx.lifecycle.Lifecycle
import androidx.navigation.Navigation
import androidx.navigation.findNavController
import com.example.project_faith.R
import com.example.project_faith.databinding.FragmentHomeBinding
import com.example.project_faith.screens.addPost.AddPostFragment
import timber.log.Timber

class HomeFragment : Fragment() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val binding: FragmentHomeBinding = DataBindingUtil.inflate(inflater, R.layout.fragment_home, container, false)


        binding.addPostButton.setOnClickListener(
            //Navigation controller ophalen van Navigation Host
            //Nodig om te kunnen navigeren tussen verschillende bestemmingen
            Navigation.createNavigateOnClickListener(R.id.action_homeFragment_to_addPostFragment)
        )

        return binding.root
    }
}