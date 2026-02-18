package org.example.app.flow

import kotlinx.coroutines.flow.*

/**
 * PHẦN 8: LIFECYCLE OPERATORS
 * Operators: onStart, onEach, onCompletion, onEmpty
 */

// ======================== BÀI TẬP ========================

/**
 * Bài 8.1: onStart - Thực hiện action khi flow bắt đầu
 *
 * Yêu cầu: Tạo flow [1, 2, 3] và emit giá trị 0 ở onStart
 * Kết quả mong đợi: [0, 1, 2, 3]
 */
fun exercise8_1_onStart(): Flow<Int> {
    TODO("Implement onStart exercise")
}

/**
 * Bài 8.2: onEach - Thực hiện side effect cho mỗi phần tử
 *
 * Yêu cầu: Tạo flow [1, 2, 3, 4, 5] và dùng onEach để logging mỗi phần tử
 * (in "Processing: X" cho mỗi giá trị)
 * Flow vẫn phát ra giá trị gốc
 */
fun exercise8_2_onEach(): Flow<Int> {
    TODO("Implement onEach exercise")
}

/**
 * Bài 8.3: onCompletion - Thực hiện action khi flow hoàn thành
 *
 * Yêu cầu: Tạo flow [1, 2, 3] và in "Completed successfully" khi hoàn thành
 * Nếu có exception, in "Completed with error: <message>"
 */
fun exercise8_3_onCompletion(): Flow<Int> {
    TODO("Implement onCompletion exercise")
}

/**
 * Bài 8.4: onEmpty - Thực hiện action khi flow rỗng
 *
 * Yêu cầu: Tạo flow rỗng, sử dụng onEmpty để emit "No data available"
 * Kết quả mong đợi: [No data available]
 */
fun exercise8_4_onEmpty(): Flow<String> {
    TODO("Implement onEmpty exercise")
}

// ======================== ĐÁP ÁN ========================

object LifecycleAnswers {
    fun answer8_1() = flowOf(1, 2, 3).onStart { emit(0) }

    fun answer8_2() = flowOf(1, 2, 3, 4, 5).onEach { println("Processing: $it") }

    fun answer8_3() = flowOf(1, 2, 3).onCompletion { cause ->
        if (cause == null) println("Completed successfully")
        else println("Completed with error: ${cause.message}")
    }

    fun answer8_4(): Flow<String> = emptyFlow<String>().onEmpty { emit("No data available") }
}
