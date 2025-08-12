package com.domain

class Rq(command:String) {
    val id : Int?
    val map : Map<String, Any>?
    val action: String

    init {
        val part = command.split("?", limit = 2)
        action = part[0]

        if (part.size > 1) {
            //part의 쿼리들을 저장한 리스트
            val params = part[1].split("&").map{ it.trim() }
            map = separateParam(params)
            id = map["id"] as? Int
        } else {
            map = null
            id = null
        }
    }

    private fun separateParam(params : List<String>) : Map<String, Any> {
        val map = mutableMapOf<String, Any>()

        for (param in params) {
            val parts = param.split("=", limit = 2)

            if (parts.size == 2) {
                val key = parts[0].trim()
                val value = parts[1].trim()

                // 값이 숫자인지 확인하고 타입 변환
                val typedValue = value.toIntOrNull() ?: value
                map[key] = typedValue
            }
        }

        return map.toMap()
    }
}