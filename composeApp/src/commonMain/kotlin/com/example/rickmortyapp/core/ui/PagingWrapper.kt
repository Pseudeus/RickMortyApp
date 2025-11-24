package com.example.rickmortyapp.core.ui

import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.runtime.Composable
import androidx.paging.LoadState
import androidx.paging.compose.LazyPagingItems

enum class PagingType {
    ROW,
    COLUMN,
    VERTICAL_GRID
}

@Composable
fun <T: Any> PagingWrapper(
    pagingItems: LazyPagingItems<T>,
    pagingType: PagingType,
    initialView: @Composable () -> Unit = {},
    emptyView: @Composable () -> Unit = {},
    extraItemsView: @Composable () -> Unit = {},
    itemView: @Composable (T) -> Unit
) {
    when (pagingItems.loadState.refresh) {
        is LoadState.Loading if pagingItems.itemCount == 0 -> {
            initialView()
        }

        is LoadState.NotLoading if pagingItems.itemCount == 0 -> {
            emptyView()
        }

        else -> {
            when (pagingType)  {
                PagingType.ROW -> {
                    LazyRow {
                        items(pagingItems.itemCount) { pos ->
                            pagingItems[pos]?.let {
                                itemView(it)
                            }
                        }
                    }
                }
                PagingType.COLUMN -> {
                    LazyColumn {
                        items(pagingItems.itemCount) { pos ->
                            pagingItems[pos]?.let {
                                itemView(it)
                            }
                        }
                    }
                }
                PagingType.VERTICAL_GRID -> {
                    LazyVerticalGrid(columns = GridCells.Fixed(2)) {
                        items(pagingItems.itemCount) { pos ->
                            pagingItems[pos]?.let {
                                itemView(it)
                            }
                        }
                    }
                }
            }


            if (pagingItems.loadState.append is LoadState.Loading) {
                extraItemsView()
            }
        }
    }
}