package com.example.project_faith.screens.utils

import android.widget.TextView
import androidx.cardview.widget.CardView
import androidx.recyclerview.widget.RecyclerView

/**
 * A ViewHolder holds a view for the [RecyclerView] as well as providing additional information
 * to the RecyclerView such as where on the screen it was last drawn during scrolling.
 */
// ViewHolder that holds a single [CardView].
class PostItemViewHolder(val cardView: CardView): RecyclerView.ViewHolder(cardView)