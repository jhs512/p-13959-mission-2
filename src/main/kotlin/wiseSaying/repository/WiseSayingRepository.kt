package com.wiseSaying.repository

import com.wiseSaying.entity.WiseSaying

class WiseSayingRepository {
    var list: MutableList<WiseSaying> = mutableListOf();

    fun save(wiseSaying: WiseSaying) {
        list.add(wiseSaying);
    }

    fun findAll(): List<WiseSaying> {
        return list;
    }
}