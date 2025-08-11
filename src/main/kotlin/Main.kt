package com

import appController.AppController
import java.util.Scanner
import kotlin.run


//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
    val appController = AppController();

    println("== 명언 앱 ==")

    appController.run()
}
