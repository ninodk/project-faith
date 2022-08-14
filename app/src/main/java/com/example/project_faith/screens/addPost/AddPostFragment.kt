package com.example.project_faith.screens.addPost

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.text.set
import androidx.databinding.DataBindingUtil
import androidx.fragment.app.Fragment
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider
import com.example.project_faith.R
import com.example.project_faith.databinding.FragmentAddPostBinding

class AddPostFragment : Fragment() {
    private lateinit var viewModel: AddPostViewModel
    private lateinit var binding: FragmentAddPostBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = DataBindingUtil.inflate(inflater, R.layout.fragment_add_post, container, false)
        viewModel = ViewModelProvider(this).get(AddPostViewModel::class.java)

        binding.submitPostButton.setOnClickListener{
            viewModel.updateTitle()
        }
        viewModel.postTitle.observe(viewLifecycleOwner, Observer { newTitle ->
            binding.textView3.text = newTitle
        })

        return binding.root
    }
}