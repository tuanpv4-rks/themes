package com.rootstrap.androidcomposebase.ui.pages.main.home
import androidx.paging.PagingData
import com.rootstrap.domain.models.reponse.UserModel
import com.rootstrap.yourAppName.ui.base.UiState
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.emptyFlow


data class HomeUiState(
    val users: Flow<PagingData<UserModel>> = emptyFlow()
) : UiState

sealed class HomeEvent {
    class RefreshList : HomeEvent()
}
