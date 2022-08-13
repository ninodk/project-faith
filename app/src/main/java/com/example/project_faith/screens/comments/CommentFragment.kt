package com.example.project_faith.screens.comments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.databinding.DataBindingUtil
import androidx.databinding.DataBindingUtil.setContentView
import androidx.fragment.app.Fragment
import com.example.project_faith.R
import com.example.project_faith.databinding.FragmentCommentBinding

class CommentFragment : Fragment() {

    //private lateinit var binding: ViewCommentPostBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val binding: FragmentCommentBinding = DataBindingUtil.inflate(inflater, R.layout.fragment_comment, container, false)

        return binding.root
    }
}