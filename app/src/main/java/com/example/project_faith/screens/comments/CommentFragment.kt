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
import com.example.project_faith.database.FaithDatabase
import com.example.project_faith.databinding.FragmentCommentBinding

class CommentFragment : Fragment() {

    private lateinit var binding: FragmentCommentBinding
    private lateinit var commentViewModel: CommentViewModel
    private lateinit var commentViewModelFactory: CommentViewModelFactory

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
    }

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
        binding = DataBindingUtil.inflate(inflater, R.layout.fragment_comment, container, false)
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
        val dataSource = FaithDatabase.getInstance(application).commentDao
        /**
         * First time of execution of this line and request a CommentViewModel from the ViewModelProvider
         *      Creates a new instance of CommentViewModel
         *      That instance is associated with this fragment class
         * ViewModelProviders called again? (ex. Configuration Change)
         *      return a reference to an pre-existing CommentViewModel associated with this UI Controller/Fragment
         *      This reestablishes the connection to the same ViewModel
         */
        commentViewModelFactory = CommentViewModelFactory(dataSource, application)
        commentViewModel = ViewModelProvider(this, commentViewModelFactory)[CommentViewModel::class.java]

        /**
         * Setting current activity as Lifecycle owner of the binding
         *      Observing binding LiveData updates
         */
        binding.lifecycleOwner = this
        /**
         * Automate communication between CommentViewModel and CommentView layout
         */
        binding.commentViewModel = commentViewModel

        return binding.root
    }
}