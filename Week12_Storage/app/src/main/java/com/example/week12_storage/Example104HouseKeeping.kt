package com.example.week12_storage

// 예제 10-4 SQLite - 가계부

data class Example104HouseKeeping(
    val seq: Int,
    val category: String,
    val purpose: String,
    val date: String,
    val money: Int,
    val memo: String
)
