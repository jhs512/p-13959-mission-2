import com.wiseSayingController.WiseSayingController
import java.io.ByteArrayInputStream
import java.io.ByteArrayOutputStream
import java.io.PrintStream
import java.util.Scanner
import kotlin.test.Test
import kotlin.test.assertEquals

class WiseSayingControllerTest {
    @Test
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
}