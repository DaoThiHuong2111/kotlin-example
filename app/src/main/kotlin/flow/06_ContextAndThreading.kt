package org.example.app.flow

import kotlinx.coroutines.*
import kotlinx.coroutines.flow.*

/**
 * PHẦN 6: CONTEXT & THREADING
 * Operators: flowOn, buffer, conflate
 */

// ======================== BÀI TẬP ========================

/**
 * Bài 6.1: flowOn - Thay đổi context của upstream
 *
 * Yêu cầu: Tạo flow phát ra tên thread hiện tại,
 * sử dụng flowOn(Dispatchers.Default) cho phần emit
 * In tên thread ở phần collect (sẽ khác với thread emit)
 */
fun exercise6_1_flowOn(): Flow<String> {
    TODO("Implement flowOn exercise")
}

/**
 * Bài 6.2: buffer - Sử dụng buffer để tăng hiệu suất
 *
 * Yêu cầu: Tạo flow phát ra 3 giá trị, mỗi giá trị mất 100ms để produce
 * Collector xử lý mỗi giá trị mất 200ms
 * Sử dụng buffer() để producer và consumer chạy đồng thời
 *
 * Không có buffer: ~900ms (3*100 + 3*200)
 * Có buffer: ~700ms (100 + 3*200)
 */
fun exercise6_2_buffer(): Flow<Int> {
    TODO("Implement buffer exercise")
}

/**
 * Bài 6.3: conflate - Bỏ qua giá trị trung gian khi collector chậm
 *
 * Yêu cầu: Tạo flow phát nhanh (mỗi 100ms) 5 giá trị
 * Collector xử lý chậm (mỗi 300ms)
 * Sử dụng conflate() để chỉ xử lý giá trị mới nhất
 */
fun exercise6_3_conflate(): Flow<Int> {
    TODO("Implement conflate exercise")
}

// ======================== ĐÁP ÁN ========================

object ContextAnswers {
    fun answer6_1() = flow {
        emit("Emitting on: ${Thread.currentThread().name}")
    }.flowOn(Dispatchers.Default)

    fun answer6_2() = flow {
        for (i in 1..3) { delay(100); emit(i) }
    }.buffer()

    fun answer6_3() = flow {
        for (i in 1..5) { delay(100); emit(i) }
    }.conflate()
}
