package org.example.app.flow

import kotlinx.coroutines.flow.*

/**
 * PHẦN 2: TRANSFORMATION OPERATORS
 * Operators: map, mapNotNull, transform, filter, filterIsInstance, takeWhile, dropWhile, scan, runningReduce
 */

// ======================== BÀI TẬP ========================

/**
 * Bài 2.1: map - Chuyển đổi từng phần tử
 *
 * Yêu cầu: Chuyển đổi flow số [1, 2, 3, 4, 5] thành flow chuỗi ["#1", "#2", "#3", "#4", "#5"]
 * Kết quả mong đợi: [#1, #2, #3, #4, #5]
 */
fun exercise2_1_map(): Flow<String> {
    TODO("Implement map exercise")
}

/**
 * Bài 2.2: mapNotNull - Map và loại bỏ null
 *
 * Yêu cầu: Từ flow ["1", "abc", "3", "xyz", "5"], parse thành Int, bỏ qua giá trị không parse được
 * Kết quả mong đợi: [1, 3, 5]
 */
fun exercise2_2_mapNotNull(): Flow<Int> {
    val input = flowOf("1", "abc", "3", "xyz", "5")
    TODO("Implement mapNotNull exercise")
}

/**
 * Bài 2.3: transform - Biến đổi linh hoạt (có thể emit nhiều giá trị)
 *
 * Yêu cầu: Từ flow [1, 2, 3], với mỗi số phát ra cả số gốc và bình phương của nó
 * Kết quả mong đợi: [1, 1, 2, 4, 3, 9]
 */
fun exercise2_3_transform(): Flow<Int> {
    TODO("Implement transform exercise")
}

/**
 * Bài 2.4: filter & filterNot
 *
 * Yêu cầu: Từ flow [1, 2, 3, 4, 5, 6, 7, 8, 9, 10]
 * - Lọc ra các số chẵn VÀ lớn hơn 4
 * Kết quả mong đợi: [6, 8, 10]
 */
fun exercise2_4_filter(): Flow<Int> {
    TODO("Implement filter exercise")
}

/**
 * Bài 2.5: filterIsInstance - Lọc theo kiểu dữ liệu
 *
 * Yêu cầu: Từ flow chứa [1, "hello", 2.5, "world", 3, true], lọc ra chỉ các String
 * Kết quả mong đợi: [hello, world]
 */
fun exercise2_5_filterIsInstance(): Flow<String> {
    val mixedFlow: Flow<Any> = flowOf(1, "hello", 2.5, "world", 3, true)
    TODO("Implement filterIsInstance exercise")
}

/**
 * Bài 2.6: takeWhile - Lấy phần tử trong khi điều kiện đúng
 *
 * Yêu cầu: Từ flow [2, 4, 6, 7, 8, 10], lấy các phần tử trong khi chúng còn chẵn
 * (dừng khi gặp số lẻ đầu tiên)
 * Kết quả mong đợi: [2, 4, 6]
 */
fun exercise2_6_takeWhile(): Flow<Int> {
    TODO("Implement takeWhile exercise")
}

/**
 * Bài 2.7: dropWhile - Bỏ qua phần tử trong khi điều kiện đúng
 *
 * Yêu cầu: Từ flow [1, 2, 3, 10, 20, 30], bỏ qua các phần tử nhỏ hơn 10
 * Kết quả mong đợi: [10, 20, 30]
 */
fun exercise2_7_dropWhile(): Flow<Int> {
    TODO("Implement dropWhile exercise")
}

/**
 * Bài 2.8: scan - Tích lũy giá trị (phát ra mỗi bước trung gian)
 *
 * Yêu cầu: Từ flow [1, 2, 3, 4, 5], tính tổng tích lũy với giá trị ban đầu là 0
 * Kết quả mong đợi: [0, 1, 3, 6, 10, 15]
 */
fun exercise2_8_scan(): Flow<Int> {
    TODO("Implement scan exercise")
}

/**
 * Bài 2.9: runningReduce - Giống scan nhưng không có giá trị khởi tạo
 *
 * Yêu cầu: Từ flow [1, 2, 3, 4, 5], tính tổng tích lũy
 * Kết quả mong đợi: [1, 3, 6, 10, 15]
 */
fun exercise2_9_runningReduce(): Flow<Int> {
    TODO("Implement runningReduce exercise")
}

// ======================== ĐÁP ÁN ========================

object TransformationAnswers {
    fun answer2_1() = flowOf(1, 2, 3, 4, 5).map { "#$it" }

    fun answer2_2() = flowOf("1", "abc", "3", "xyz", "5").mapNotNull { it.toIntOrNull() }

    fun answer2_3() = flowOf(1, 2, 3).transform { emit(it); emit(it * it) }

    fun answer2_4() = (1..10).asFlow().filter { it % 2 == 0 && it > 4 }

    fun answer2_5(): Flow<String> = flowOf(1, "hello", 2.5, "world", 3, true).filterIsInstance<String>()

    fun answer2_6() = flowOf(2, 4, 6, 7, 8, 10).takeWhile { it % 2 == 0 }

    fun answer2_7() = flowOf(1, 2, 3, 10, 20, 30).dropWhile { it < 10 }

    fun answer2_8() = flowOf(1, 2, 3, 4, 5).scan(0) { acc, value -> acc + value }

    fun answer2_9() = flowOf(1, 2, 3, 4, 5).runningReduce { acc, value -> acc + value }
}
