package org.example.app.flow

import kotlinx.coroutines.*
import kotlinx.coroutines.flow.*

/**
 * PHẦN 5: TERMINAL OPERATORS
 * Operators: toList, toSet, first, firstOrNull, reduce, fold, count, launchIn
 */

// ======================== BÀI TẬP ========================

/**
 * Bài 5.1: toList & toSet
 *
 * Yêu cầu: Thu thập flow [1, 2, 2, 3, 3, 3] thành List và Set
 * Kết quả mong đợi:
 * - List: [1, 2, 2, 3, 3, 3]
 * - Set: [1, 2, 3]
 */
suspend fun exercise5_1_toListAndSet(): Pair<List<Int>, Set<Int>> {
    val flow = flowOf(1, 2, 2, 3, 3, 3)
    TODO("Implement toList & toSet exercise")
}

/**
 * Bài 5.2: first & firstOrNull
 *
 * Yêu cầu: Từ flow [10, 20, 30, 40, 50]
 * - Tìm số chẵn đầu tiên lớn hơn 25
 * - Tìm số lẻ đầu tiên (không tồn tại -> null)
 * Kết quả mong đợi: firstEven = 30, firstOdd = null
 */
suspend fun exercise5_2_firstAndFirstOrNull(): Pair<Int, Int?> {
    val flow = flowOf(10, 20, 30, 40, 50)
    TODO("Implement first & firstOrNull exercise")
}

/**
 * Bài 5.3: reduce - Rút gọn flow thành một giá trị
 *
 * Yêu cầu: Tính tích của tất cả số trong flow [1, 2, 3, 4, 5]
 * Kết quả mong đợi: 120 (1*2*3*4*5)
 */
suspend fun exercise5_3_reduce(): Int {
    TODO("Implement reduce exercise")
}

/**
 * Bài 5.4: fold - Tương tự reduce nhưng có giá trị khởi tạo
 *
 * Yêu cầu: Nối các chuỗi trong flow ["Hello", "World", "Kotlin"] với separator " | "
 * Bắt đầu với "Languages:"
 * Kết quả mong đợi: "Languages: | Hello | World | Kotlin"
 */
suspend fun exercise5_4_fold(): String {
    val flow = flowOf("Hello", "World", "Kotlin")
    TODO("Implement fold exercise")
}

/**
 * Bài 5.5: count - Đếm số phần tử
 *
 * Yêu cầu: Đếm số phần tử chẵn trong flow [1, 2, 3, 4, 5, 6, 7, 8, 9, 10]
 * Kết quả mong đợi: 5
 */
suspend fun exercise5_5_count(): Int {
    TODO("Implement count exercise")
}

/**
 * Bài 5.6: launchIn - Collect flow trong CoroutineScope
 *
 * Yêu cầu: Sử dụng onEach + launchIn để collect flow [1, 2, 3] trong scope
 */
suspend fun exercise5_6_launchIn(): Unit = coroutineScope {
    val results = mutableListOf<Int>()
    TODO("Implement launchIn exercise")
}

// ======================== ĐÁP ÁN ========================

object TerminalAnswers {
    suspend fun answer5_1(): Pair<List<Int>, Set<Int>> {
        val flow = flowOf(1, 2, 2, 3, 3, 3)
        return flow.toList() to flow.toSet()
    }

    suspend fun answer5_2(): Pair<Int, Int?> {
        val flow = flowOf(10, 20, 30, 40, 50)
        val firstEven = flow.first { it > 25 }
        val firstOdd = flow.firstOrNull { it % 2 != 0 }
        return firstEven to firstOdd
    }

    suspend fun answer5_3() = flowOf(1, 2, 3, 4, 5).reduce { acc, value -> acc * value }

    suspend fun answer5_4() = flowOf("Hello", "World", "Kotlin")
        .fold("Languages:") { acc, value -> "$acc | $value" }

    suspend fun answer5_5() = (1..10).asFlow().count { it % 2 == 0 }
}
