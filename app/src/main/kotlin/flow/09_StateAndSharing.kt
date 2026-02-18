package org.example.app.flow

import kotlinx.coroutines.*
import kotlinx.coroutines.flow.*

/**
 * PHẦN 9: STATE & SHARING
 * Operators: MutableStateFlow, MutableSharedFlow, stateIn, shareIn
 */

// ======================== BÀI TẬP ========================

/**
 * Bài 9.1: MutableStateFlow - State holder reactive
 *
 * Yêu cầu: Tạo MutableStateFlow với giá trị ban đầu 0
 * Update giá trị qua 3 bước: 0 -> 10 -> 20 -> 30
 * Thu thập tất cả các giá trị
 */
suspend fun exercise9_1_stateFlow(): List<Int> {
    TODO("Implement MutableStateFlow exercise")
}

/**
 * Bài 9.2: MutableSharedFlow - Event bus
 *
 * Yêu cầu: Tạo MutableSharedFlow và mô phỏng event bus
 * - Emit 3 events: "LOGIN", "NAVIGATE", "LOGOUT"
 * - Collector nhận tất cả events
 */
suspend fun exercise9_2_sharedFlow(): List<String> {
    TODO("Implement MutableSharedFlow exercise")
}

/**
 * Bài 9.3: stateIn - Chuyển cold flow thành StateFlow
 *
 * Yêu cầu: Chuyển flow phát [1, 2, 3] thành StateFlow
 * với initialValue = 0 và SharingStarted.Eagerly
 */
suspend fun exercise9_3_stateIn(): Unit = coroutineScope {
    val coldFlow = flowOf(1, 2, 3)
    TODO("Implement stateIn exercise")
}

/**
 * Bài 9.4: shareIn - Chia sẻ flow cho nhiều collectors
 *
 * Yêu cầu: Tạo flow đếm từ 1 đến 5 (mỗi số delay 100ms)
 * Share flow này cho 2 collectors sử dụng shareIn
 * Cả 2 collectors đều nhận các giá trị giống nhau
 */
suspend fun exercise9_4_shareIn(): Unit = coroutineScope {
    TODO("Implement shareIn exercise")
}

// ======================== ĐÁP ÁN ========================

object StateAndSharingAnswers {
    suspend fun answer9_1(): List<Int> = coroutineScope {
        val stateFlow = MutableStateFlow(0)
        val results = mutableListOf<Int>()
        val job = launch {
            stateFlow.take(4).collect { results.add(it) }
        }
        delay(50)
        stateFlow.value = 10
        delay(50)
        stateFlow.value = 20
        delay(50)
        stateFlow.value = 30
        job.join()
        results
    }

    suspend fun answer9_2(): List<String> = coroutineScope {
        val sharedFlow = MutableSharedFlow<String>()
        val results = mutableListOf<String>()
        val job = launch {
            sharedFlow.take(3).collect { results.add(it) }
        }
        delay(50)
        sharedFlow.emit("LOGIN")
        sharedFlow.emit("NAVIGATE")
        sharedFlow.emit("LOGOUT")
        job.join()
        results
    }

    suspend fun answer9_3() = coroutineScope {
        val coldFlow = flowOf(1, 2, 3)
        val stateFlow = coldFlow.stateIn(
            scope = this,
            started = SharingStarted.Eagerly,
            initialValue = 0
        )
        delay(100)
        println("StateFlow value: ${stateFlow.value}")
        coroutineContext.cancelChildren()
    }
}
