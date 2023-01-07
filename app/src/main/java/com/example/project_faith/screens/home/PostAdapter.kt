package com.example.project_faith.screens.home

import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.cardview.widget.CardView
import androidx.recyclerview.widget.RecyclerView
import com.example.project_faith.R
import com.example.project_faith.domain.Post
import com.example.project_faith.screens.utils.PostItemViewHolder

class PostAdapter : RecyclerView.Adapter<PostItemViewHolder>() {
    /**
     * Defining a data source
     */
    var data = listOf<Post>()

    override fun getItemCount(): Int {
        return data.size
    }

    override fun onBindViewHolder(holder: PostItemViewHolder, position: Int) {
        val item = data[position]
        holder.itemView.findViewById<TextView>(R.id.postTitle_textview).text = item?.title.toString()
        holder.itemView.findViewById<TextView>(R.id.postDescription_textview).text = item?.description.toString()
        holder.itemView.findViewById<TextView>(R.id.postAuthor_textview).text = item?.author.toString()
        holder.itemView.findViewById<TextView>(R.id.postLinks_textview).text = item?.links.toString()
        holder.itemView.findViewById<TextView>(R.id.postDate_textview).text = item?.postDate.toString()
        holder.itemView.findViewById<Button>(R.id.postFavorite_button).setOnClickListener{
            TODO("Not yet implemented")
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PostItemViewHolder {
        TODO("Not yet implemented")
    }
}