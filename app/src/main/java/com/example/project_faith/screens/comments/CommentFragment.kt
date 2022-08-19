package com.example.project_faith.screens.comments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.compose.runtime.snapshots.Snapshot.Companion.observe
import androidx.databinding.DataBindingUtil
import androidx.databinding.DataBindingUtil.setContentView
import androidx.fragment.app.Fragment
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.project_faith.R
import com.example.project_faith.databinding.FragmentCommentBinding

class CommentFragment : Fragment() {

    private lateinit var binding: FragmentCommentBinding
    private lateinit var viewModel: CommentViewModel
    private lateinit var viewModelFactory: CommentViewModelFactory

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
    }

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
        binding = DataBindingUtil.inflate(inflater, R.layout.fragment_comment, container, false)

        //We specify to the the ViewModelProviders to use this factory for the creation of the CommentViewModel
        //It uses the Create method to create the ViewModel
        viewModelFactory = CommentViewModelFactory("First comment")
        viewModel = ViewModelProvider(this, viewModelFactory).get(CommentViewModel::class.java)

        //Automate communication between CommentViewModel and CommentView layout
        binding.commentViewModel = viewModel
        //Adding LiveData's Lifecycle owner
        //Automates data binding layout -> no need for observers
        binding.lifecycleOwner = this

//        // Add observer for text - will replace later by ViewModel added to Data Binding!!
//        viewModel.text.observe(viewLifecycleOwner, Observer { newText ->
//            binding.textView4.text = newText.toString()
//        })

        return binding.root
    }
}