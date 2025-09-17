package com.example.capitulo7

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.capitulo7.adapter.PostAdapter
import com.example.capitulo7.data.model.Post
import com.example.capitulo7.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var postAdapter: PostAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
    }

    private fun initRecylerView(postList: List<Post>){
        postAdapter = PostAdapter(postList)
        binding.recyclerView.
    }

    private fun getPost() = listOf<Post>(
        Post(0,"Post 0"),
        Post(1,"Post 1"),
        Post(2,"Post 2"),
        Post(3,"Post 3"),


    )
}