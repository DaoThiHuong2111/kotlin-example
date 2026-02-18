package org.example.app.flow

import kotlinx.coroutines.*
import kotlinx.coroutines.flow.*

/**
 * PHẦN 4: FLATTENING OPERATORS
 * Operators: flatMapConcat, flatMapMerge, flatMapLatest
 */

// ======================== BÀI TẬP ========================

/**
 * Bài 4.1: flatMapConcat - Map rồi flatten tuần tự
 *
 * Yêu cầu: Từ flow [1, 2, 3], với mỗi số tạo flow ["X_n", "Y_n"]
 * Ví dụ: 1 -> flow ["X_1", "Y_1"]
 * Kết quả mong đợi: [X_1, Y_1, X_2, Y_2, X_3, Y_3]
 */
@OptIn(FlowPreview::class, ExperimentalCoroutinesApi::class)
fun exercise4_1_flatMapConcat(): Flow<String> {
    TODO("Implement flatMapConcat exercise")
}

/**
 * Bài 4.2: flatMapMerge - Map rồi flatten đồng thời
 *
 * Yêu cầu: Từ flow [1, 2, 3], mỗi số tạo flow con phát ra 2 giá trị với delay
 * Quan sát sự khác biệt thứ tự so với flatMapConcat
 */
@OptIn(FlowPreview::class, ExperimentalCoroutinesApi::class)
fun exercise4_2_flatMapMerge(): Flow<String> {
    TODO("Implement flatMapMerge exercise")
}

/**
 * Bài 4.3: flatMapLatest - Chỉ giữ flow con mới nhất
 *
 * Yêu cầu: Mô phỏng search-as-you-type:
 * - Flow input: "K", "Ko", "Kot" (mỗi cái cách nhau 200ms)
 * - Mỗi input tạo flow tìm kiếm mất 300ms
 * - Chỉ kết quả tìm kiếm cuối cùng ("Kot") hoàn thành
 *
 * Kết quả mong đợi: [Results for: Kot] (các tìm kiếm trước bị cancel)
 */
@OptIn(ExperimentalCoroutinesApi::class)
fun exercise4_3_flatMapLatest(): Flow<String> {
    val searchQueries = flow {
        emit("K"); delay(200)
        emit("Ko"); delay(200)
        emit("Kot")
    }
    TODO("Implement flatMapLatest exercise")
}

// ======================== ĐÁP ÁN ========================

object FlatteningAnswers {
    @OptIn(FlowPreview::class, ExperimentalCoroutinesApi::class)
    fun answer4_1() = flowOf(1, 2, 3).flatMapConcat { n ->
        flowOf("X_$n", "Y_$n")
    }

    @OptIn(FlowPreview::class, ExperimentalCoroutinesApi::class)
    fun answer4_2() = flowOf(1, 2, 3).flatMapMerge { n ->
        flow {
            delay(100L - n * 20L)
            emit("First_$n")
            delay(100)
            emit("Second_$n")
        }
    }

    @OptIn(ExperimentalCoroutinesApi::class)
    fun answer4_3(): Flow<String> {
        val searchQueries = flow {
            emit("K"); delay(200)
            emit("Ko"); delay(200)
            emit("Kot")
        }
        return searchQueries.flatMapLatest { query ->
            flow { delay(300); emit("Results for: $query") }
        }
    }
}
