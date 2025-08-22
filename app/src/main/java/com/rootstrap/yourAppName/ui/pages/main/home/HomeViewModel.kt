package com.rootstrap.androidcomposebase.ui.pages.main.home

import android.util.Log
import androidx.lifecycle.viewModelScope
import androidx.paging.PagingData
import androidx.paging.cachedIn
import androidx.paging.filter
import androidx.paging.map
import com.rootstrap.domain.errors.GlobalNotifier
import com.rootstrap.domain.models.reponse.UserModel
import com.rootstrap.domain.repositories.IHomeRepository
import com.rootstrap.yourAppName.ui.base.BaseViewModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.emptyFlow
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class HomeViewModel(
    private val globalNotifier: GlobalNotifier,
    private val homeRepository: IHomeRepository,
) : BaseViewModel<HomeUiState, HomeEvent>(HomeUiState(), globalNotifier) {

    private val _removedIds = MutableStateFlow<Set<Int>>(emptySet()) // ✅ Store removed items
    private val _users = MutableStateFlow<PagingData<UserModel>>(PagingData.empty())

    val users: Flow<PagingData<UserModel>> = combine(
        _users,
        _removedIds
    ) { pagingData, removedIds ->
        pagingData.filter { it.id !in _removedIds.value }
    }.stateIn(viewModelScope, SharingStarted.Lazily, PagingData.empty())

    init {
        loadData()
    }

    private fun loadData() {
        viewModelScope.launch {
            homeRepository.getData()
                .flow
                .cachedIn(viewModelScope)  // Cache results to avoid re-fetching
                .collectLatest { pagingData ->
                    _users.value = pagingData  // Update StateFlow with new data
                }
        }
    }

    fun onRemoveItem(userModel: UserModel) {
        Log.d("KIETVA onRemoveItem", "onRemoveItem (userModel): $userModel") // Debugging Log
        _users.value =  _users.value.filter { it.id != userModel.id }
        viewModelScope.launch {
            _removedIds.value += userModel.id // ✅ Filter locally
        }
        pushEvent(HomeEvent.RefreshList())
    }

    companion object {
    }
}
