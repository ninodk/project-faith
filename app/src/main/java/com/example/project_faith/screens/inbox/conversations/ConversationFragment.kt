package com.example.project_faith.screens.inbox.conversations

import androidx.lifecycle.ViewModelProvider
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.databinding.DataBindingUtil
import com.example.project_faith.R
import com.example.project_faith.database.FaithDatabase
import com.example.project_faith.databinding.FragmentConversationBinding

class ConversationFragment : Fragment() {
    private lateinit var conversationViewModel: ConversationViewModel
    private lateinit var conversationViewModelFactory: ConversationViewModelFactory
    private lateinit var binding: FragmentConversationBinding

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = DataBindingUtil.inflate(inflater, R.layout.fragment_conversation, container, false)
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
        val dataSource = FaithDatabase.getInstance(application).conversationDao
        /**
         * First time of execution of this line and request a ConversationViewModel from the ViewModelProvider
         *      Creates a new instance of ConversationViewModel
         *      That instance is associated with this fragment class
         * ViewModelProviders called again? (ex. Configuration Change)
         *      return a reference to an pre-existing ConversationViewModel associated with this UI Controller/Fragment
         *      This reestablishes the connection to the same ViewModel
         */
        conversationViewModelFactory = ConversationViewModelFactory(dataSource, application)
        conversationViewModel = ViewModelProvider(this, conversationViewModelFactory)[ConversationViewModel::class.java]

        /**
         * Setting current activity as Lifecycle owner of the binding
         *      Observing binding LiveData updates
         */
        binding.lifecycleOwner = this
        /**
         * Automate communication between PostViewModel and PostView layout
         */
        binding.conversationViewModel = conversationViewModel

        return binding.root
    }

}