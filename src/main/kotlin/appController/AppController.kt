package appController;

import com.wiseSaying.controller.WiseSayingController
import java.util.Scanner

public class AppController {
    val wiseSayingController = WiseSayingController()

    fun run() {
        Scanner(System.`in`).use { scanner ->
            while (true) {
                print("명령) ")
                val command = scanner.nextLine()
                when (command) {
                    "종료" -> {
                        println("프로그램을 종료합니다.")
                        break
                    }
                    "등록" -> wiseSayingController.register(scanner);
                    "목록" -> wiseSayingController.getList();
                }
            }
        }
    }
}
