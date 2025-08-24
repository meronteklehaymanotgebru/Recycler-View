package com.eveggies.recyclerview.repository
import com.eveggies.recyclerview.api.ApiClient
import com.eveggies.recyclerview.api.ApiInterface
import com.eveggies.recyclerview.model.Post
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.Dispatcher
import retrofit2.Response

class PostsRepository {
    val retrofit= ApiClient.buildApiClient(ApiInterface::class.java)
    suspend fun fetchPosts(): Response<List<Post>>{
        return withContext(Dispatchers.IO){
//            from main thread to i/o thread
            retrofit.getPosts()
        }
    }
    suspend fun fetchPostById(postId:Int):Response<Post>{
        return withContext(Dispatchers.IO){
            retrofit.getPostById(postId)
        }
    }
}
//repository is responsible for data fetching and persistence api calls and storing data from database or api
//view model connects ui and repository
