package com.wiseSaying.service

import com.wiseSaying.entity.WiseSaying
import com.wiseSaying.repository.WiseSayingRepository

class WiseSayingService {
    val wiseSayingRepository = WiseSayingRepository()

    var count : Int = 0

    fun register(content: String, author: String): Int {
        count++

        val wiseSaying = WiseSaying(count, author, content)

        wiseSayingRepository.save(wiseSaying)
        return count
    }

    fun getList() : List<WiseSaying> {
        val list = wiseSayingRepository.findAll();

        return list;
    }
}