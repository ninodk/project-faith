package com.example.project_faith.screens.inbox

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.databinding.DataBindingUtil
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import com.example.project_faith.R
import com.example.project_faith.database.FaithDatabase
import com.example.project_faith.databinding.FragmentInboxBinding

class InboxFragment : Fragment() {
    private lateinit var binding: FragmentInboxBinding
    private lateinit var inboxViewModel: InboxViewModel
    private lateinit var inboxViewModelFactory: InboxViewModelFactory

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = DataBindingUtil.inflate(inflater, R.layout.fragment_inbox, container, false)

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
        val conversationDb = FaithDatabase.getInstance(application).conversationDao
        val chatDb = FaithDatabase.getInstance(application).chatDao
        /**
         * First time of execution of this line and request a PostViewModel from the ViewModelProvider
         *      Creates a new instance of PostViewModel
         *      That instance is associated with this fragment class
         * ViewModelProviders called again? (ex. Configuration Change)
         *      return a reference to an pre-existing PostViewModel associated with this UI Controller/Fragment
         *      This reestablishes the connection to the same ViewModel
         */
        inboxViewModelFactory = InboxViewModelFactory(conversationDb, chatDb, application)
        inboxViewModel = ViewModelProvider(this)[InboxViewModel::class.java]

        /**
         * Setting current activity as Lifecycle owner of the binding
         *      Observing binding LiveData updates
         */
        binding.lifecycleOwner = this
        /**
         * Automate communication between PostViewModel and PostView layout
         */
        binding.inboxViewModel = inboxViewModel

        return binding.root
    }
}