package com.rootstrap.androidcomposebase.ui.pages.login

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.rootstrap.R
import com.rootstrap.androidcomposebase.ui.pages.login.LogInViewModel.Companion.PASSWORD_MIN_LENGTH
import com.rootstrap.flowforms.core.common.StatusCodes
import com.rootstrap.yourAppName.ui.common.AppButton
import com.rootstrap.yourAppName.ui.common.AppTextField
import com.rootstrap.yourAppName.ui.navigation.MainRoutes
import com.rootstrap.yourAppName.ui.navigation.NavigationAppData
import com.rootstrap.yourAppName.ui.theme.AppTheme
import org.koin.androidx.compose.koinViewModel

@Composable
fun CollectionScreen(
    viewModel: LogInViewModel = koinViewModel()
) {
    val uiState by viewModel.uiStateFlow.collectAsStateWithLifecycle()
    val event: LoginEvent? by viewModel.eventFlow.collectAsStateWithLifecycle(null)
    val navController = NavigationAppData.navController



    CollectionScreen()
}

@Composable
fun CollectionScreen(
) {
    Column(
        verticalArrangement = Arrangement.SpaceEvenly,
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .padding(horizontal = AppTheme.dimens.paddingDouble)
    ) {
       Text(text = "Collection")
    }
}

@Preview(showSystemUi = true)
@Composable
private fun CollectionScreenPreview() {
    AppTheme {
        CollectionScreen(
        )
    }
}
