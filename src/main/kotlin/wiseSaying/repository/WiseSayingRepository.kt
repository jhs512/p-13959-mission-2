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

    fun findById(id: Int): WiseSaying? {
        return list.find { it.id == id }
    }

    fun deleteById(id: Int) {
        list.removeIf { it.id == id }
    }
}