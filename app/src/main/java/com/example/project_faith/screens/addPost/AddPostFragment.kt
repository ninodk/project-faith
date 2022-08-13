package com.example.project_faith.screens.addPost

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.databinding.DataBindingUtil
import androidx.fragment.app.Fragment
import com.example.project_faith.R
import com.example.project_faith.databinding.FragmentAddPostBinding

class AddPostFragment : Fragment() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val binding: FragmentAddPostBinding = DataBindingUtil.inflate(inflater, R.layout.fragment_add_post, container, false)

        return binding.root
    }
}