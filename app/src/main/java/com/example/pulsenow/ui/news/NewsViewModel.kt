package com.example.pulsenow.ui.news

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pulsenow.data.model.Article
import com.example.pulsenow.data.model.NewsOrigin
import com.example.pulsenow.data.repository.NewsRepository
import kotlinx.coroutines.launch

class NewsViewModel(
    private val repository: NewsRepository
) : ViewModel() {

    private val _newsList = MutableLiveData<List<Article>>()
    val newsList: LiveData<List<Article>> = _newsList

    private val _loading = MutableLiveData<Boolean>()
    val loading: LiveData<Boolean> = _loading

    private val _error = MutableLiveData<String?>()
    val error: LiveData<String?> = _error

    init {
        loadNews()
    }

    fun loadNews() {
        viewModelScope.launch {
            _loading.postValue(true)
            _error.postValue(null)
            try {
                val combined = repository.getAllNews()
                if (combined.isEmpty()) {
                    _error.postValue("No hay noticias disponibles ahora.")
                } else {
                    _newsList.postValue(combined)
                }
            } catch (e: Exception) {
                _error.postValue(e.message ?: "Error al obtener noticias")
                e.printStackTrace()
            } finally {
                _loading.postValue(false)
            }
        }
    }
}

