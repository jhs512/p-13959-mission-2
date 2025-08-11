package com.wiseSaying.service

class WiseSayingService {
    var count : Int = 0

    fun register(content: String, author: String): Int {
        count++

        return count
    }
}