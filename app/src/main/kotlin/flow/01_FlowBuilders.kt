package org.example.app.flow

import kotlinx.coroutines.*
import kotlinx.coroutines.flow.*

/**
 * PHẦN 1: FLOW BUILDERS
 * Operators: flowOf, asFlow, flow, channelFlow, emptyFlow
 */

// ======================== BÀI TẬP ========================

/**
 * Bài 1.1: flowOf - Tạo flow từ các giá trị cố định
 *
 * Yêu cầu: Tạo một flow phát ra các số 10, 20, 30, 40, 50
 * Kết quả mong đợi: [10, 20, 30, 40, 50]
 */
fun exercise1_1_flowOf(): Flow<Int> {
    TODO("Implement flowOf exercise")
}

/**
 * Bài 1.2: asFlow - Chuyển đổi collection thành flow
 *
 * Yêu cầu: Chuyển đổi danh sách ["Kotlin", "Java", "Swift", "Dart"] thành flow
 * Kết quả mong đợi: [Kotlin, Java, Swift, Dart]
 */
fun exercise1_2_asFlow(): Flow<String> {
    val languages = listOf("Kotlin", "Java", "Swift", "Dart")
    TODO("Implement asFlow exercise")
}

/**
 * Bài 1.3: flow builder - Tạo flow tùy chỉnh
 *
 * Yêu cầu: Tạo flow phát ra bình phương của các số từ 1 đến 5
 * Kết quả mong đợi: [1, 4, 9, 16, 25]
 */
fun exercise1_3_flowBuilder(): Flow<Int> {
    TODO("Implement flow builder exercise")
}

/**
 * Bài 1.4: channelFlow - Flow với concurrent emissions
 *
 * Yêu cầu: Tạo channelFlow phát ra dữ liệu từ 2 nguồn song song
 * - Nguồn 1: phát "A1", "A2", "A3" (mỗi cái cách nhau 100ms)
 * - Nguồn 2: phát "B1", "B2", "B3" (mỗi cái cách nhau 150ms)
 * Kết quả mong đợi: Các phần tử xen kẽ (thứ tự có thể thay đổi)
 */
fun exercise1_4_channelFlow(): Flow<String> {
    TODO("Implement channelFlow exercise")
}

/**
 * Bài 1.5: emptyFlow & onEmpty
 *
 * Yêu cầu: Tạo một empty flow và sử dụng onEmpty để phát giá trị mặc định "default"
 * Kết quả mong đợi: [default]
 */
fun exercise1_5_emptyFlow(): Flow<String> {
    TODO("Implement emptyFlow exercise")
}

// ======================== ĐÁP ÁN ========================

object FlowBuildersAnswers {
    fun answer1_1() = flowOf(10, 20, 30, 40, 50)

    fun answer1_2() = listOf("Kotlin", "Java", "Swift", "Dart").asFlow()

    fun answer1_3() = flow {
        for (i in 1..5) emit(i * i)
    }

    fun answer1_4() = channelFlow {
        launch { for (i in 1..3) { delay(100); send("A$i") } }
        launch { for (i in 1..3) { delay(150); send("B$i") } }
    }

    fun answer1_5(): Flow<String> = emptyFlow<String>().onEmpty { emit("default") }
}
