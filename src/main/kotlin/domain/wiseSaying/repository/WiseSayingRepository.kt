package com.domain.wiseSaying.repository

import com.domain.wiseSaying.entity.WiseSaying

class WiseSayingRepository {
    var list: MutableList<WiseSaying> = mutableListOf();

    fun save(wiseSaying: WiseSaying) {
        val index = list.indexOfFirst { it.id == wiseSaying.id }

        if (index != -1) {
            // 인덱스가 존재하면 해당 위치의 요소를 교체합니다.
            list[index] = wiseSaying
        } else {
            // 존재하지 않으면 새로 추가합니다.
            list.add(wiseSaying)
        }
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

    fun findAllByKeyword(keywordType: String, keyword: String) : List<WiseSaying> {
        return when (keywordType) {
            "content" -> list.filter { it.content.contains(keyword, ignoreCase = true)}
            "author" -> list.filter {it.author.contains(keyword, ignoreCase = true)}
            else -> emptyList();
        }
    }
}