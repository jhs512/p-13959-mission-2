package com.domain.wiseSaying.service

import com.domain.Rq
import com.domain.wiseSaying.entity.WiseSaying
import com.domain.wiseSaying.repository.WiseSayingRepository
import com.domain.wiseSaying.service.WiseSayingService.wiseSayingRepository

object WiseSayingService {
    val wiseSayingRepository = WiseSayingRepository()

    var count : Int = 0

    fun clear() {
        wiseSayingRepository.clear()
        count = 0
    }

    fun register(content: String, author: String): Int {
        count++

        val wiseSaying = WiseSaying(count, author, content)

        wiseSayingRepository.save(wiseSaying)
        wiseSayingRepository.saveFile(wiseSaying)
        wiseSayingRepository.saveLastId(count)
        return count
    }

    fun getList(rq: Rq) : Map<Int, List<WiseSaying>> {
        var list: List<WiseSaying> = if (rq.map?.containsKey("keywordType") == true) {
            val keywordType = rq.map["keywordType"]?.toString() ?: ""
            val keyword = rq.map["keyword"]?.toString() ?: ""
            wiseSayingRepository.findAllByKeyword(keywordType, keyword)
        } else {
            wiseSayingRepository.findAll()
        }

        val reversedList = list.reversed()

        val map = mutableMapOf<Int, List<WiseSaying>>()
        val pageSize = 5

        reversedList.chunked(pageSize).forEachIndexed { index, pageList ->
            map[index + 1] = pageList // 페이지 번호는 1부터 시작
        }

        return map;
    }

    fun delete(rq: Rq) : String {
        wiseSayingRepository.deleteById(rq.id!!)
        return "${rq.id}번 명언이 삭제되었습니다."
    }

    fun modify(rq: Rq, content: String, author: String) {
        val wiseSaying = WiseSaying(rq.id!!, author, content)
        wiseSayingRepository.save(wiseSaying)
        wiseSayingRepository.saveFile(wiseSaying)
    }

    fun validateId(rq: Rq) : String? {
        if (rq.id == null) {
            return "유효하지 않은 id입니다."
        }

        if (wiseSayingRepository.findById(rq.id) == null) {
            return "${rq.id}번 명언은 존재하지 않습니다."
        }

        return null
    }

    fun findById(rq: Rq) : WiseSaying? {
        return wiseSayingRepository.findById(rq.id!!)
    }

    fun build() {
        wiseSayingRepository.build()
    }
}