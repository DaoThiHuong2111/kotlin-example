package org.example.app.flow

import kotlinx.coroutines.*
import kotlinx.coroutines.flow.*

/**
 * PHẦN 7: ERROR HANDLING
 * Operators: catch, retry, retryWhen, onCompletion
 */

// ======================== BÀI TẬP ========================

/**
 * Bài 7.1: catch - Bắt exception trong flow
 *
 * Yêu cầu: Tạo flow phát [1, 2, 3], nhưng throw exception khi giá trị = 2
 * Sử dụng catch để bắt lỗi và emit giá trị -1 thay thế
 * Kết quả mong đợi: [1, -1]
 */
fun exercise7_1_catch(): Flow<Int> {
    TODO("Implement catch exercise")
}

/**
 * Bài 7.2: retry - Thử lại khi gặp lỗi
 *
 * Yêu cầu: Tạo flow mô phỏng network call thất bại 2 lần rồi thành công
 * Sử dụng retry(2) để thử lại tối đa 2 lần
 * Kết quả mong đợi: "Success" (sau 2 lần retry)
 */
fun exercise7_2_retry(): Flow<String> {
    var attempts = 0
    TODO("Implement retry exercise")
}

/**
 * Bài 7.3: retryWhen - Thử lại có điều kiện
 *
 * Yêu cầu: Tạo flow thất bại, sử dụng retryWhen để:
 * - Retry nếu exception là IOException VÀ chưa retry quá 3 lần
 * - Delay 100ms giữa mỗi lần retry
 */
fun exercise7_3_retryWhen(): Flow<String> {
    var attempts = 0
    TODO("Implement retryWhen exercise")
}

/**
 * Bài 7.4: catch + onCompletion kết hợp
 *
 * Yêu cầu: Tạo flow phát [1, 2, 3] với exception ở giá trị 2
 * - catch: emit -1 khi có lỗi
 * - onCompletion: in "Flow completed"
 * Kết quả mong đợi: Collect [1, -1], sau đó in "Flow completed"
 */
fun exercise7_4_catchAndCompletion(): Flow<Int> {
    TODO("Implement catch + onCompletion exercise")
}

// ======================== ĐÁP ÁN ========================

object ErrorHandlingAnswers {
    fun answer7_1() = flow {
        for (i in 1..3) {
            if (i == 2) throw RuntimeException("Error at $i")
            emit(i)
        }
    }.catch { emit(-1) }

    fun answer7_2(): Flow<String> {
        var attempts = 0
        return flow {
            attempts++
            if (attempts < 3) throw RuntimeException("Attempt $attempts failed")
            emit("Success")
        }.retry(2)
    }

    fun answer7_3(): Flow<String> {
        var attempts = 0
        return flow {
            attempts++
            if (attempts < 4) throw java.io.IOException("Network error #$attempts")
            emit("Success")
        }.retryWhen { cause, attempt ->
            if (cause is java.io.IOException && attempt < 3) {
                delay(100)
                true
            } else false
        }
    }

    fun answer7_4() = flow {
        for (i in 1..3) {
            if (i == 2) throw RuntimeException("Error at $i")
            emit(i)
        }
    }.catch { emit(-1) }
     .onCompletion { println("Flow completed") }
}
