package com.wiseSaying.controller

import com.Rq
import com.wiseSaying.service.WiseSayingService
import java.util.Scanner

class WiseSayingController {
    val wiseSayingService = WiseSayingService()

    fun register(scanner: Scanner) {
        print("명언 : ")
        val content = scanner.nextLine();
        print("작가 : ")
        val author = scanner.nextLine();

        val count = wiseSayingService.register(content, author)
        println("${count}번 명언이 등록되었습니다.")
    }

    fun getList(rq: Rq) {
        val list = wiseSayingService.getList(rq);
        val reversedList = list.reversed();

        println(" ---------------- ")
        println("번호 / 작가 / 명언")
        println(" ---------------- ")
        println("검색타입 : ${rq.map?.get("keywordType")?.toString()}")
        println("검색어 : ${rq.map?.get("keyword")?.toString()}")
        println(" ---------------- ")

        for (item in reversedList) {
            println("${item.id} / ${item.author} / ${item.content}")
        }
    }

    fun delete(rq: Rq) {
        val validationError = wiseSayingService.validateId(rq)

        if (validationError != null) {
            // 검증에 실패하면 오류 메시지를 출력하고 함수를 종료.
            println(validationError)
            return
        }

        // 검증을 통과한 경우에만 삭제 로직을 실행.
        val response = wiseSayingService.delete(rq)
        println(response)
    }

    fun modify(rq: Rq, scanner: Scanner) {
        val validationError = wiseSayingService.validateId(rq)

        if (validationError != null) {
            // 검증에 실패하면 오류 메시지를 출력하고 함수를 종료.
            println(validationError)
            return
        }

        val wiseSaying = wiseSayingService.findById(rq)!!
        print("명언(기존) : ${wiseSaying.content}\n명언 : ")
        val newContent = scanner.nextLine().trim()
        print("작가(기존) : ${wiseSaying.author}\n작가 : ")
        val newAuthor = scanner.nextLine().trim()

        wiseSayingService.modify(rq, newContent, newAuthor)
    }
}