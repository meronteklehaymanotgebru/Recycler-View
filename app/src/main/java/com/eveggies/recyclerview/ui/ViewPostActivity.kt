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
import com.eveggies.recyclerview.model.Comment
import com.eveggies.recyclerview.R
import com.eveggies.recyclerview.api.ApiClient
import com.eveggies.recyclerview.api.ApiInterface
import com.eveggies.recyclerview.databinding.ActivityViewPostBinding
import com.eveggies.recyclerview.viewmodel.PostsViewModel
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class ViewPostActivity : AppCompatActivity() {
    private var postId = 0
    val postsViewModel: PostsViewModel by viewModels ()
    lateinit  var binding: ActivityViewPostBinding
//            creates binding class for every xml layout
//    private lateinit var rvComments: RecyclerView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding= ActivityViewPostBinding.inflate(layoutInflater)
        enableEdgeToEdge()
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        if (intent.extras != null) {
            postId = intent.extras!!.getInt("POST_ID")
        }
    }

    override fun onResume() {
        super.onResume()
        postsViewModel.fetchPostById(postId)
        postsViewModel.postLiveData.observe(this,{post->binding.rvComments

        })
//        findviewby id is outdated don't use it
//        rvComments = findViewById(R.id.rvComments)
//        rvComments.layoutManager = LinearLayoutManager(this)
////        fetchComments()
//        Toast.makeText(this, "Post ID: $postId", Toast.LENGTH_SHORT).show()
    }}

//    private fun fetchComments() {
//        val retrofit = ApiClient.buildApiClient(ApiInterface::class.java)
//        val request = retrofit.getCommentsForPost(postId)
//        request.enqueue(object : Callback<List<Comment>> {
//            override fun onResponse(call: Call<List<Comment>>, response: Response<List<Comment>>) {
//                if (response.isSuccessful) {
//                    val comments = response.body() ?: emptyList()
//                    val commentAdapter = CommentRvAdapter(comments)
//                    rvComments.adapter = commentAdapter
//                } else {
//                    Toast.makeText(this@ViewPostActivity, "Error: ${response.errorBody()?.string()}", Toast.LENGTH_LONG).show()
//                }
//            }
//
//            override fun onFailure(call: Call<List<Comment>>, t: Throwable) {
//                Toast.makeText(this@ViewPostActivity, "Failure: ${t.message}", Toast.LENGTH_LONG).show()
//            }
//        })
//    }
//}


//Q:inflating Inflating is the process of adding a view (. xml) to activity on runtime. Layout inflater just reads the XML file and creates the specified views via reflection in top-down order.??