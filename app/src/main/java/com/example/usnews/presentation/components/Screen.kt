package com.example.usnews.presentation.components

sealed class Screen(val route: String) {
    data object NewsList: Screen("NewsList")
    data object NewsDetail: Screen("NewsDetail")
}