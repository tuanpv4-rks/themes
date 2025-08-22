package com.rootstrap.data.repositories

import androidx.paging.Pager
import androidx.paging.PagingConfig
import com.rootstrap.data.network.AuthApi
import com.rootstrap.data.paging.GenericPagingSource
import com.rootstrap.domain.models.reponse.UserModel
import com.rootstrap.domain.repositories.IHomeRepository
import kotlinx.coroutines.delay

class HomeRepository(private val authApi: AuthApi) : IHomeRepository {
    override suspend fun getData(): Pager<Int, UserModel> {
        return Pager(
            config = PagingConfig(
                pageSize = 10,
                enablePlaceholders = false
            ),
            pagingSourceFactory = {
                GenericPagingSource { page, pageSize ->
                    delay(1000)
                    List(pageSize) { index ->
                        val userId = ((page - 1) * pageSize) + index + 1
                        UserModel(
                            id = userId,
                            name = "User $userId",
                            email = "user$userId@example.com",
                            avatarUrl = "https://i.pravatar.cc/150?img=$userId"
                        )
                    }
                }
            })
    }
}
