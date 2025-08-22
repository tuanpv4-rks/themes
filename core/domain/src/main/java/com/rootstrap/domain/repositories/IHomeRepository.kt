package com.rootstrap.domain.repositories

import androidx.paging.Pager
import com.rootstrap.domain.models.reponse.UserModel

interface IHomeRepository {
    suspend fun getData(): Pager<Int, UserModel>
}
