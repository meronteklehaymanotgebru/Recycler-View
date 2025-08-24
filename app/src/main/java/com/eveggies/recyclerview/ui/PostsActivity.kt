package com.eveggies.recyclerview.ui

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.eveggies.recyclerview.model.Post
import com.eveggies.recyclerview.R
import com.eveggies.recyclerview.api.ApiClient
import com.eveggies.recyclerview.api.ApiInterface
import com.eveggies.recyclerview.viewmodel.PostsViewModel
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class PostsActivity : AppCompatActivity() {
    lateinit var rvPost: RecyclerView
        val postsViewModel: PostsViewModel by viewModels()
//    viewmodels hols state of the activity even though it was killed like when filling out a form and there is disconnection
//    why not just create instance of the viewmodel- idf we are chnaging the orientation of a device, enables a reinitiation of a new activity
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_post)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    override fun onResume() {
        super.onResume()
        rvPost = findViewById(R.id.rvPost)
        rvPost.layoutManager = LinearLayoutManager(this)
       postsViewModel.fetchPosts()
        postsViewModel.postsLiveData.observe(this,{posts->
            val postsAdapter= PostRVAdapter(baseContext,posts)
            rvPost.adapter=postsAdapter
        })
        postsViewModel.errorLiveData.observe(this,{err-> Toast.makeText(this,err,Toast.LENGTH_SHORT).show()})
    }
}

//observer will run and posts will run and set the adapter
//Global app context and activity context
//Shortcut to import alt+enter
//context tells the environment we are on
//the activity is dispalyed based on the activity u are living in
//global-created from the moment you create teh app until you leave it
//used to access resources so that you pass the context it knows where u at
//activity is used to access databases
//super class that tells where u currently are and tell you what is happening