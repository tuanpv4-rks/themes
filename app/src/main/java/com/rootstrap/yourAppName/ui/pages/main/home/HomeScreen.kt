package com.rootstrap.androidcomposebase.ui.pages.main.home
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.paging.compose.LazyPagingItems
import androidx.paging.compose.collectAsLazyPagingItems
import com.rootstrap.androidcomposebase.ui.pages.login.LogInScreen
import com.rootstrap.androidcomposebase.ui.pages.login.LoginEvent
import com.rootstrap.domain.models.reponse.UserModel
import com.rootstrap.yourAppName.ui.common.AppPaging
import com.rootstrap.yourAppName.ui.navigation.MainRoutes
import com.rootstrap.yourAppName.ui.navigation.NavigationAppData
import com.rootstrap.yourAppName.ui.pages.main.home.components.ItemUserList
import com.rootstrap.yourAppName.ui.pages.main.home.components.SwipeToDismissItem
import com.rootstrap.yourAppName.ui.theme.AppTheme
import okhttp3.internal.notify
import org.koin.androidx.compose.koinViewModel

@Composable
fun HomeScreen(
    viewModel: HomeViewModel = koinViewModel()
) {
    val uiState by viewModel.uiStateFlow.collectAsStateWithLifecycle()
    val event: HomeEvent? by viewModel.eventFlow.collectAsStateWithLifecycle(null)
    val navController = NavigationAppData.navController
    val users = viewModel.users.collectAsLazyPagingItems()

    LaunchedEffect(event) {
        when (event) {
            is HomeEvent.RefreshList -> {
//                users.refresh()
            }
            else -> Unit
        }
    }


    HomeScreen( uiState = uiState,users = users, onRemoveItem = { user ->
        viewModel.onRemoveItem(user)
    })
}

@Composable
fun HomeScreen(uiState : HomeUiState, users: LazyPagingItems<UserModel>, onRemoveItem: (UserModel) -> Unit) {
    Column(
        verticalArrangement = Arrangement.SpaceEvenly,
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .padding(horizontal = AppTheme.dimens.paddingDouble)
    ) {
        AppPaging(items = users) { item ->
            SwipeToDismissItem(item, onRemoveItem) {
                ItemUserList(item)
            }
        }
    }
}

@Preview(showSystemUi = true)
@Composable
private fun HomeScreenPreview() {
    AppTheme {
        HomeScreen(
        )
    }
}
