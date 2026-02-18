package org.example.app.flow

import kotlinx.coroutines.*
import kotlinx.coroutines.flow.*

/**
 * PHẦN 10: DEBOUNCE & THROTTLE
 * Operators: debounce, sample, distinctUntilChanged, distinctUntilChangedBy
 */

data class UserData(val name: String, val age: Int)

// ======================== BÀI TẬP ========================

/**
 * Bài 10.1: debounce - Chỉ phát giá trị khi không có giá trị mới trong khoảng thời gian
 *
 * Yêu cầu: Mô phỏng user typing search:
 * - "H" (0ms), "He" (100ms), "Hel" (200ms), "Hell" (600ms), "Hello" (700ms)
 * - debounce(300ms): chỉ phát giá trị sau 300ms không có input mới
 * Kết quả mong đợi: ["Hel", "Hello"]
 */
@OptIn(FlowPreview::class)
fun exercise10_1_debounce(): Flow<String> {
    val searchInput = flow {
        emit("H")
        delay(100)
        emit("He")
        delay(100)
        emit("Hel")
        delay(400)
        emit("Hell")
        delay(100)
        emit("Hello")
    }
    TODO("Implement debounce exercise")
}

/**
 * Bài 10.2: sample - Lấy mẫu giá trị mới nhất theo chu kỳ
 *
 * Yêu cầu: Flow phát giá trị liên tục (mỗi 50ms) từ 1 đến 10
 * Sample mỗi 200ms
 * Kết quả: Chỉ nhận giá trị mới nhất tại mỗi mốc 200ms
 */
@OptIn(FlowPreview::class)
fun exercise10_2_sample(): Flow<Int> {
    val fastFlow = flow {
        for (i in 1..10) { delay(50); emit(i) }
    }
    TODO("Implement sample exercise")
}

/**
 * Bài 10.3: distinctUntilChanged - Loại bỏ giá trị trùng lặp liên tiếp
 *
 * Yêu cầu: Từ flow [1, 1, 2, 2, 3, 1, 1, 3, 3], loại bỏ giá trị trùng lặp liên tiếp
 * Kết quả mong đợi: [1, 2, 3, 1, 3]
 */
fun exercise10_3_distinctUntilChanged(): Flow<Int> {
    TODO("Implement distinctUntilChanged exercise")
}

/**
 * Bài 10.4: distinctUntilChangedBy - Loại bỏ trùng lặp theo key selector
 *
 * Yêu cầu: Từ flow các UserData(name, age), loại bỏ user có cùng name liên tiếp
 * Input: [UserData("A",20), UserData("A",25), UserData("B",30), UserData("B",35), UserData("A",40)]
 * Kết quả mong đợi: [UserData("A",20), UserData("B",30), UserData("A",40)]
 */
fun exercise10_4_distinctUntilChangedBy(): Flow<UserData> {
    val users = flowOf(
        UserData("A", 20), UserData("A", 25),
        UserData("B", 30), UserData("B", 35),
        UserData("A", 40)
    )
    TODO("Implement distinctUntilChangedBy exercise")
}

// ======================== ĐÁP ÁN ========================

object DebounceAnswers {
    @OptIn(FlowPreview::class)
    fun answer10_1(): Flow<String> {
        val searchInput = flow {
            emit("H"); delay(100)
            emit("He"); delay(100)
            emit("Hel"); delay(400)
            emit("Hell"); delay(100)
            emit("Hello")
        }
        return searchInput.debounce(300)
    }

    @OptIn(FlowPreview::class)
    fun answer10_2(): Flow<Int> {
        val fastFlow = flow { for (i in 1..10) { delay(50); emit(i) } }
        return fastFlow.sample(200)
    }

    fun answer10_3() = flowOf(1, 1, 2, 2, 3, 1, 1, 3, 3).distinctUntilChanged()

    fun answer10_4() = flowOf(
        UserData("A", 20), UserData("A", 25),
        UserData("B", 30), UserData("B", 35),
        UserData("A", 40)
    ).distinctUntilChangedBy { it.name }
}
