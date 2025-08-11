import com.wiseSaying.controller.WiseSayingController
import com.wiseSaying.entity.WiseSaying
import com.wiseSaying.service.WiseSayingService
import org.junit.jupiter.api.DisplayName
import java.io.ByteArrayInputStream
import java.io.ByteArrayOutputStream
import java.io.PrintStream
import java.util.Scanner
import kotlin.test.Test
import kotlin.test.assertEquals

class WiseSayingControllerTest {



    @Test
    @DisplayName("등록: 정상 등록")
    fun `register 함수는 명언과 작가를 입력받아 등록 메시지를 출력해야 한다`() {
        // 1. 테스트 준비
        val input = "삶은 짧고 예술은 길다\n레오나르도 다빈치\n"
        val inputStream = ByteArrayInputStream(input.toByteArray())
        val scanner = Scanner(inputStream)
        val outputStream = ByteArrayOutputStream()
        System.setOut(PrintStream(outputStream))

        val controller = WiseSayingController()

        // 2. 테스트 실행
        controller.register(scanner)

        // 3. 결과 확인
        val output = outputStream.toString().replace("\r\n", "\n")

        val expectedOutput = "명언 : 작가 : 1번 명언이 등록되었습니다.\n"

        // 실제 출력과 예상 출력이 일치하는지 확인합니다.
        assertEquals(expectedOutput, output)

        // 시스템 기본 출력으로 복원
        System.setOut(System.out)
    }

    @Test
    @DisplayName("등록: 숫자 증가 확인")
    fun `register 함수를 두 번 호출하면 명언 번호가 1번, 2번으로 증가해야 한다`() {
        // 1. 테스트 준비
        // 두 번의 입력(명언, 작가)을 시뮬레이션하는 문자열
        val input = "삶은 짧고 예술은 길다\n레오나르도 다빈치\n행동이 곧 나를 말해준다\n벤저민 프랭클린\n"
        val inputStream = ByteArrayInputStream(input.toByteArray())
        val scanner = Scanner(inputStream)

        val outputStream = ByteArrayOutputStream()
        System.setOut(PrintStream(outputStream))

        val controller = WiseSayingController()

        // 2. 테스트 실행
        // register 함수를 두 번 호출합니다.
        controller.register(scanner)
        controller.register(scanner)

        // 3. 결과 확인
        val output = outputStream.toString().replace("\r\n", "\n")

        // 예상되는 출력 문자열 (두 번의 결과가 모두 포함됨)
        val expectedOutput = "명언 : 작가 : 1번 명언이 등록되었습니다.\n" +
                "명언 : 작가 : 2번 명언이 등록되었습니다.\n"

        assertEquals(expectedOutput, output)

        // 시스템 기본 출력으로 복원
        System.setOut(System.out)
    }
}