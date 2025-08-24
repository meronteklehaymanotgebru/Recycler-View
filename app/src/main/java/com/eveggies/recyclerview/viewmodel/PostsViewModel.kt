package com.eveggies.recyclerview.viewmodel

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.eveggies.recyclerview.model.Post
import com.eveggies.recyclerview.repository.PostsRepository
import kotlinx.coroutines.launch

class PostsViewModel: ViewModel() {
val postsLiveData= MutableLiveData<List<Post>>()
    val errorLiveData=MutableLiveData<String>()
 val postLiveData= MutableLiveData<Post>()
    private val postsRepository= PostsRepository()
//    live data is an observable data holder, used to hold data
//    if you susbscribe it will notify you with the new data it gets
    fun fetchPosts(){
        viewModelScope.launch{
//            launch create new caroutine within a certain scope of view model/ why? to hold the state of the view cause the activity is unreliable
//            view model also have a lifecycle if you were in activity a and navigated to activity d we need to kill the viewmodel in a cause there is no need anymore with it's caroutine
            val response=postsRepository.fetchPosts()
            if(response.isSuccessful){
                postsLiveData.postValue(response.body())

            }
            else{
                errorLiveData.postValue(response.errorBody()?.string())
            }
//            the response it in the i/o thread
        }
    }
    fun fetchPostById(postId:Int){
viewModelScope.launch {
    val response=postsRepository.fetchPostById(postId)
    if(response.isSuccessful){
        postLiveData.postValue(response.body())

    }
    else{
        errorLiveData.postValue(response.errorBody()?.string())
    }
}
    }
}


//carroutines came from routines ///reusable block of code yield the resources/threads
//A suspend function can execute long-running operations (like network requests, database queries, or heavy computations) without blocking the thread it's called on. Instead of blocking, it can "suspend" its execution, allowing the underlying thread to perform other tasks.
//functions that cooperate with  one another
//suspend function makes them caroutines
// not necessarily one function can be a chain of functions that perform a certain task they can keep on calling eachother
//OSI models???
//Keyword for Coroutines:
//suspend is a keyword used to mark functions that can be paused and resumed, enabling non-blocking asynchronous programming with Kotlin Coroutines.
//Non-blocking Execution:
//When a suspending function is called within a coroutine, it doesn't block the thread it's running on. Instead, the coroutine is suspended until the result of the suspending operation is available. This allows the thread to perform other tasks while waiting.
//Sequential-looking Asynchronous Code:
//Suspending functions allow writing asynchronous code that appears synchronous, improving readability and simplifying error handling compared to callback-based approaches.
//Example:
//In Retrofit, marking a function with suspend allows it to perform network requests within a coroutine, making the code look like a regular synchronous call while being asynchronous under the hood.
//enqueue:
//Callback-based Asynchrony:
//enqueue is a method typically used in callback-based asynchronous APIs, such as older versions of Retrofit or other libraries that rely on callbacks for handling responses.
//Non-blocking by Design:
//When enqueue is called, the operation is initiated in the background, and the calling thread is not blocked. The result is delivered through callback methods (e.g., onResponse, onFailure).
//Manual Callback Handling:
//Developers must manually implement callback interfaces and handle the success and failure cases within those callbacks, which can lead to "callback hell" in complex scenarios.
//Example:
//In older Retrofit versions, enqueue was used to make network requests, with the onResponse and onFailure methods of a Callback interface handling the results.