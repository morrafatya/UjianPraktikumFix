package com.example.ujianpraktikumfix.model.response

data class CollectionResponse(
    val code: Int,
    val message: String,
    val data: List<CollectionBook>
)

data class CollectionBook(
    val id_book: String,
    val title: String,
    val description: String,
    val thumbnail:String
)