package com.insa.gamelist.models

data class Game(
    var id: Int,
    var title: String,
    var type: String,
    var console: List<String>,
    var editor: String,
    var developer: String,
    var timestamp: Long,
    var image: String,
    var description: String,
    var isFavorite: Boolean = false
) {

}
