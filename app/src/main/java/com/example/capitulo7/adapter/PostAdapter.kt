package com.example.capitulo7.adapter

import android.util.Log.v
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.capitulo7.adapter.PostAdapter.*
import com.example.capitulo7.data.model.Post
import com.example.capitulo7.databinding.PostItemBinding


class PostAdapter(
    var postList: List<Post>
) : RecyclerView.Adapter<MyViewHolder>() {
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MyViewHolder {
        val view = PostItemBinding.inflate(
            LayoutInflater.from(parent.context), parent,false
        )
        return MyViewHolder(view)
    }

    override fun getItemCount() = postList.size

    override fun onBindViewHolder(holder: MyViewHolder, position: Int) {
        val post = postList[position]
        holder.binding.texttitle.text = post.description
    }



    inner class MyViewHolder(val binding: PostItemBinding) : RecyclerView.ViewHolder(binding.root) {

    }

}