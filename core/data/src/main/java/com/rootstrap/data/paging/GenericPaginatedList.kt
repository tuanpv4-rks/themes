package com.rootstrap.data.paging

import androidx.paging.PagingSource
import androidx.paging.PagingState


class GenericPagingSource<T : Any>(
    private val fetchPage: suspend (page: Int, pageSize: Int) -> List<T>
) : PagingSource<Int, T>() {

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, T> {
        return try {
            val page = params.key ?: 1
            val data = fetchPage(page, params.loadSize)

            LoadResult.Page(
                data = data,
                prevKey = if (page == 1) null else page - 1,
                nextKey = if (data.isEmpty()) null else page + 1
            )
        } catch (e: Exception) {
            LoadResult.Error(e)
        }
    }

    override fun getRefreshKey(state: PagingState<Int, T>): Int? {
        return state.anchorPosition
    }
}
