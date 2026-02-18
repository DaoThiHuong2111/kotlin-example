package org.example.app.flow

import kotlinx.coroutines.*
import kotlinx.coroutines.flow.*

/**
 * PHẦN 3: COMBINING OPERATORS
 * Operators: zip, combine, merge, flattenConcat, flattenMerge
 */

// ======================== BÀI TẬP ========================

/**
 * Bài 3.1: zip - Kết hợp hai flow theo cặp
 *
 * Yêu cầu: Zip flow tên ["Alice", "Bob", "Charlie"] với flow tuổi [25, 30, 35]
 * thành flow chuỗi "Name(Age)"
 * Kết quả mong đợi: [Alice(25), Bob(30), Charlie(35)]
 */
fun exercise3_1_zip(): Flow<String> {
    val names = flowOf("Alice", "Bob", "Charlie")
    val ages = flowOf(25, 30, 35)
    TODO("Implement zip exercise")
}

/**
 * Bài 3.2: combine - Kết hợp flow với giá trị mới nhất
 *
 * Yêu cầu: Combine flow nhiệt độ và flow đơn vị
 * - Nhiệt độ: phát 20, 25, 30 (mỗi cái delay 300ms)
 * - Đơn vị: phát "°C", "°F" (mỗi cái delay 500ms)
 * Kết hợp thành "temperature unit"
 * Kết quả: Mỗi khi một trong hai flow phát giá trị mới, combine sẽ phát kết quả mới
 */
fun exercise3_2_combine(): Flow<String> {
    val temperatures = flow {
        listOf(20, 25, 30).forEach { delay(300); emit(it) }
    }
    val units = flow {
        listOf("°C", "°F").forEach { delay(500); emit(it) }
    }
    TODO("Implement combine exercise")
}

/**
 * Bài 3.3: merge - Gộp nhiều flow thành một
 *
 * Yêu cầu: Merge 3 flow:
 * - Flow 1: phát "A" sau 100ms
 * - Flow 2: phát "B" sau 50ms
 * - Flow 3: phát "C" sau 150ms
 * Kết quả mong đợi (theo thứ tự thời gian): [B, A, C]
 */
fun exercise3_3_merge(): Flow<String> {
    val flow1 = flow { delay(100); emit("A") }
    val flow2 = flow { delay(50); emit("B") }
    val flow3 = flow { delay(150); emit("C") }
    TODO("Implement merge exercise")
}

/**
 * Bài 3.4: flattenConcat - Nối các flow con tuần tự
 *
 * Yêu cầu: Từ flow chứa 3 flow con: Flow[1,2], Flow[3,4], Flow[5,6]
 * Nối chúng thành một flow duy nhất theo thứ tự
 * Kết quả mong đợi: [1, 2, 3, 4, 5, 6]
 */
@OptIn(ExperimentalCoroutinesApi::class)
fun exercise3_4_flattenConcat(): Flow<Int> {
    val flowOfFlows: Flow<Flow<Int>> = flowOf(
        flowOf(1, 2), flowOf(3, 4), flowOf(5, 6)
    )
    TODO("Implement flattenConcat exercise")
}

/**
 * Bài 3.5: flattenMerge - Gộp các flow con đồng thời
 *
 * Yêu cầu: Tương tự bài 3.4 nhưng sử dụng flattenMerge với concurrency = 2
 * Kết quả: Các phần tử có thể xen kẽ vì 2 flow chạy song song
 */
@OptIn(FlowPreview::class, ExperimentalCoroutinesApi::class)
fun exercise3_5_flattenMerge(): Flow<Int> {
    val flowOfFlows: Flow<Flow<Int>> = flowOf(
        flow { delay(100); emit(1); delay(100); emit(2) },
        flow { delay(50); emit(3); delay(50); emit(4) },
        flow { delay(150); emit(5); delay(150); emit(6) }
    )
    TODO("Implement flattenMerge exercise")
}

// ======================== ĐÁP ÁN ========================

object CombiningAnswers {
    fun answer3_1() = flowOf("Alice", "Bob", "Charlie")
        .zip(flowOf(25, 30, 35)) { name, age -> "$name($age)" }

    fun answer3_2(): Flow<String> {
        val temperatures = flow { listOf(20, 25, 30).forEach { delay(300); emit(it) } }
        val units = flow { listOf("°C", "°F").forEach { delay(500); emit(it) } }
        return temperatures.combine(units) { temp, unit -> "$temp $unit" }
    }

    fun answer3_3() = merge(
        flow { delay(100); emit("A") },
        flow { delay(50); emit("B") },
        flow { delay(150); emit("C") }
    )

    @OptIn(ExperimentalCoroutinesApi::class)
    fun answer3_4() = flowOf(flowOf(1, 2), flowOf(3, 4), flowOf(5, 6)).flattenConcat()

    @OptIn(FlowPreview::class, ExperimentalCoroutinesApi::class)
    fun answer3_5() = flowOf(
        flow { delay(100); emit(1); delay(100); emit(2) },
        flow { delay(50); emit(3); delay(50); emit(4) },
        flow { delay(150); emit(5); delay(150); emit(6) }
    ).flattenMerge(concurrency = 2)
}
