package com.example.project_faith.screens.posts

import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.databinding.DataBindingUtil
import androidx.fragment.app.Fragment
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.fragment.navArgs
import com.example.project_faith.R
import com.example.project_faith.databinding.FragmentPostBinding
import com.example.project_faith.databinding.PostViewBinding
class PostFragment : Fragment() {
    private lateinit var binding: FragmentPostBinding
    private lateinit var viewModel: PostViewModel
    private lateinit var viewModelFactory: PostViewModelFactory
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
    }
    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
        binding = DataBindingUtil.inflate(inflater, R.layout.fragment_post, container, false)
        Log.i("PostFragment", "Called ViewModelProvider")
        // First time of exection of this line and request a PostViewModel from the ViewModelProvider
        // Creates a new instance of PostViewModel
        // That instance is associated with this fragment class
        //ViewModelProviders called again? (ex. Configuration Change) -> return a reference to an pre-existing PostViewModel associated
        //with this UI Controller/Fragment
        // This reastablishes the connection to the same ViewModel

        //val postFragmentArgs by navArgs<PostFragmentArgs>()
        viewModelFactory = PostViewModelFactory("First post","First description")
        viewModel = ViewModelProvider(this, viewModelFactory).get(PostViewModel::class.java)

        //Automate communication between PostViewModel and PostView layout
        binding.postViewModel = viewModel
        //Adding LiveData's Lifecycle owner
        //Automates data binding layout -> no need for observers
        binding.lifecycleOwner = this

//        // Add observer for title - will replace later by ViewModel added to Data Binding!!
//        viewModel.title.observe(viewLifecycleOwner, Observer { newTitle ->
//            binding.postTitleTextview.text = newTitle.toString()
//        })
//        // Add observer for description - will replace later by ViewModel added to Data Binding!!
//        viewModel.title.observe(viewLifecycleOwner, Observer { newTitle ->
//            binding.postTitleTextview.text = newTitle.toString()
//        })



        return binding.root
    }
}