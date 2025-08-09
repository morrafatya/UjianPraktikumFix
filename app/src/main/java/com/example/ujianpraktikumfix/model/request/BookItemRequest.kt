package com.example.ujianpraktikumfix.model.request

data class BookItemRequest(
    val id_book: String,
    val title: String,
    val description: String,
    val thumbnail:String
)