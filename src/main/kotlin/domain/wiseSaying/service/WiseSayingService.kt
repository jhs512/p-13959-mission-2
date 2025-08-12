package com.domain.wiseSaying.service

import com.domain.Rq
import com.domain.wiseSaying.entity.WiseSaying
import com.domain.wiseSaying.repository.WiseSayingRepository

object WiseSayingService {
    val wiseSayingRepository = WiseSayingRepository()

    var count : Int = 0

    fun register(content: String, author: String): Int {
        count++

        val wiseSaying = WiseSaying(count, author, content)

        wiseSayingRepository.save(wiseSaying)
        return count
    }

    fun getList(rq: Rq) : List<WiseSaying> {
        var list = wiseSayingRepository.findAll();

        if(rq.map != null) {
            val keywordType = rq.map["keywordType"].toString()
            val keyword = rq.map["keyword"].toString()

            list = wiseSayingRepository.findAllByKeyword(keywordType, keyword)
        }

        return list;
    }

    fun delete(rq: Rq) : String {
        wiseSayingRepository.deleteById(rq.id!!)
        return "${rq.id}번 명언이 삭제되었습니다."
    }

    fun modify(rq: Rq, content: String, author: String) {
        wiseSayingRepository.save(WiseSaying(rq.id!!, author, content))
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
}