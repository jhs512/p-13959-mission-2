package com.wiseSaying.controller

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

    fun getList() {
        val list = wiseSayingService.getList();
        val reversedList = list.reversed();

        for (item in reversedList) {
            println("${item.count} / ${item.author} / ${item.content}")
        }
    }
}