package com.example.dogbreedsgallery.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.dogbreedsgallery.data.repository.BreedRepository
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class BreedViewModel(
    private val repository: BreedRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(BreedUiState())
    val uiState = _uiState.asStateFlow()

    private val _events = MutableSharedFlow<String>(
        extraBufferCapacity = 1
    )
    val events = _events.asSharedFlow()

    init {
        observeBreeds()
        refreshBreeds()
    }

    private fun observeBreeds() {
        viewModelScope.launch {
            repository.getAllBreeds().collect { breeds ->

                _uiState.update {
                    it.copy(breeds = breeds)
                }
            }
        }
    }

    fun refreshBreeds() {
        viewModelScope.launch {

            _uiState.update {
                it.copy(
                    isLoading = true,
                    error = null
                )
            }

            try {
                repository.refreshBreeds()

            } catch (e: CancellationException) {
                throw e

            } catch (e: Exception) {

                val message = "Failed to refresh breeds"

                _uiState.update {
                    it.copy(error = message)
                }

                _events.emit(message)

            } finally {

                _uiState.update {
                    it.copy(isLoading = false)
                }
            }
        }
    }
}