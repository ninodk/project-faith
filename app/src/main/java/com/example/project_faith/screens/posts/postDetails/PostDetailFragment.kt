package com.example.project_faith.screens.posts.postDetails

import androidx.lifecycle.ViewModelProvider
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.databinding.DataBindingUtil
import androidx.lifecycle.Observer
import com.example.project_faith.R
import com.example.project_faith.database.FaithDatabase
import com.example.project_faith.databinding.FragmentPostDetailBinding
import com.google.android.material.snackbar.Snackbar

class PostDetailFragment : Fragment() {
    private lateinit var binding: FragmentPostDetailBinding
    private lateinit var postDetailViewModel: PostDetailViewModel
    private lateinit var postDetailViewModelFactory: PostDetailViewModelFactory

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = DataBindingUtil.inflate(inflater, R.layout.fragment_post_detail, container, false)

        val application = requireNotNull(this.activity).application
        val arguments = PostDetailFragmentArgs.fromBundle(requireArguments())
        val dataSource = FaithDatabase.getInstance(application).postDao
        // Create an instance of the ViewModel Factory.
        postDetailViewModelFactory = PostDetailViewModelFactory(arguments.postId, dataSource)
        postDetailViewModel = ViewModelProvider(this, postDetailViewModelFactory)[PostDetailViewModel::class.java]

        binding.lifecycleOwner = this
        binding.postDetailViewModel = postDetailViewModel

        postDetailViewModel.showSnackBarEvent.observe(viewLifecycleOwner, Observer { event ->
            if (event == true) {
                Snackbar.make(
                    requireActivity().findViewById(android.R.id.content),
                    getString(R.string.cleared_message),
                    Snackbar.LENGTH_SHORT // Duration of message show
                ).show()
                // Reset state to make sure the snackbar is only shown once, even if the device
                // has a configuration change.
                postDetailViewModel.doneShowingSnackbar()
            }
        })
        return binding.root
    }

}