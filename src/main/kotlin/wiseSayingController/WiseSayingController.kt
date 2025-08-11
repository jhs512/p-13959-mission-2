package com.wiseSayingController

import java.util.Scanner

class WiseSayingController {
    fun register(scanner: Scanner) {
        print("명언 : ")
        val content = scanner.nextLine();
        print("작가 : ")
        val author = scanner.nextLine();
        println("1번 명언이 등록되었습니다.")
    }
}