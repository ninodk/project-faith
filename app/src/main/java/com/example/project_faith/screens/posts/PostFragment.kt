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
import androidx.navigation.fragment.findNavController
import com.example.project_faith.R
import com.example.project_faith.database.FaithDatabase
import com.example.project_faith.databinding.FragmentPostBinding

class PostFragment : Fragment() {
    private lateinit var binding: FragmentPostBinding
    private lateinit var postViewModel: PostViewModel
    private lateinit var postViewModelFactory: PostViewModelFactory

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = DataBindingUtil.inflate(inflater, R.layout.fragment_post, container, false)
        Log.i("PostFragment", "Called ViewModelProvider")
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
         * First time of execution of this line and request a PostViewModel from the ViewModelProvider
         *      Creates a new instance of PostViewModel
         *      That instance is associated with this fragment class
         * ViewModelProviders called again? (ex. Configuration Change)
         *      return a reference to an pre-existing PostViewModel associated with this UI Controller/Fragment
         *      This reestablishes the connection to the same ViewModel
         */
        postViewModelFactory = PostViewModelFactory(dataSource, application)
        postViewModel = ViewModelProvider(this, postViewModelFactory)[PostViewModel::class.java]

        /**
         * Setting current activity as Lifecycle owner of the binding
         *      Observing binding LiveData updates
         */
        binding.lifecycleOwner = this
        /**
         * Automate communication between PostViewModel and PostView layout
         */
        binding.postViewModel = postViewModel

        postViewModel.navigateToDetail.observe(viewLifecycleOwner, Observer { post ->
            post?.let {
                this.findNavController()
                    .navigate(PostFragmentDirections.actionPostFragmentToPostDetailFragment(post.postId))
                postViewModel.doneNavigating()
            }
        })

        return binding.root
    }
}