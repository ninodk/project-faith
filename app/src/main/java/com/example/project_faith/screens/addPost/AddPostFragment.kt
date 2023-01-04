package com.example.project_faith.screens.addPost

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
import com.example.project_faith.databinding.FragmentAddPostBinding

class AddPostFragment : Fragment() {
    private lateinit var addPostViewModel: AddPostViewModel
    private lateinit var binding: FragmentAddPostBinding
    private lateinit var addPostViewModelFactory: AddPostViewModelFactory

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = DataBindingUtil.inflate(inflater, R.layout.fragment_add_post, container, false)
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
         * First time of execution of this line and request a AddPostViewModel from the ViewModelProvider
         *      Creates a new instance of AddPostViewModel
         *      That instance is associated with this fragment class
         * ViewModelProviders called again? (ex. Configuration Change)
         *      return a reference to an pre-existing AddPostViewModel associated with this UI Controller/Fragment
         *      This reestablishes the connection to the same ViewModel
         */
        addPostViewModelFactory = AddPostViewModelFactory(dataSource, application)
        addPostViewModel = ViewModelProvider(this, addPostViewModelFactory)[AddPostViewModel::class.java]
        /**
         * Setting current activity as Lifecycle owner of the binding
         *      Observing binding LiveData updates
         */
        binding.lifecycleOwner = this
        /**
         * Automate communication between PostViewModel and PostView layout
         */
        binding.addPostViewModel = addPostViewModel
        /**
         * OnClickListeners
         */
        binding.submitPostButton.setOnClickListener{
            addPostViewModel.updateTitle()
        }
        addPostViewModel.postTitle.observe(viewLifecycleOwner, Observer { newTitle ->
            binding.textView3.text = newTitle
        })

        return binding.root
    }
}