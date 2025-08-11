package com

import java.util.Scanner

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
    println("== 명언 앱 ==")

    Scanner(System.`in`).use { scanner ->
        while (true) {
            print("명령) ")
            val command = scanner.nextLine()
            when (command) {
                "종료" -> {
                    println("프로그램을 종료합니다.")
                    break
                }
            }
        }
    }
}
