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
import com.example.project_faith.R
import com.example.project_faith.databinding.FragmentPostBinding
import com.example.project_faith.databinding.PostViewBinding
class PostFragment : Fragment() {
    private lateinit var binding: FragmentPostBinding
    private lateinit var viewModel: PostViewModel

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
        viewModel = ViewModelProvider(this).get(PostViewModel::class.java)

        binding.postCommentButton.setOnClickListener{
            viewModel.newTitle()
        }
        viewModel.title.observe(viewLifecycleOwner, Observer { newTitle ->
            binding.postTitleTextview.text = newTitle
        })

        return super.onCreateView(inflater, container, savedInstanceState)
    }
}