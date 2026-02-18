package org.example.app.flow

import kotlinx.coroutines.*
import kotlinx.coroutines.flow.*

/**
 * PHẦN BONUS: BÀI TẬP TỔNG HỢP
 * Kết hợp nhiều operators để giải quyết bài toán thực tế
 */

data class DashboardState(
    val userName: String,
    val theme: String,
    val notificationCount: Int
)

// ======================== BÀI TẬP ========================

/**
 * Bài Bonus 1: Real-world Search Feature
 *
 * Yêu cầu: Implement search feature hoàn chỉnh
 * 1. Nhận search query từ flow
 * 2. debounce 300ms
 * 3. Loại bỏ query trùng lặp liên tiếp
 * 4. Bỏ qua query rỗng
 * 5. flatMapLatest để gọi search API (mô phỏng)
 * 6. catch lỗi và trả về kết quả rỗng
 * 7. flowOn Dispatchers.Default cho phần search
 */
@OptIn(FlowPreview::class, ExperimentalCoroutinesApi::class)
fun exerciseBonus1_searchFeature(queryFlow: Flow<String>): Flow<List<String>> {
    TODO("Implement search feature exercise")
}

/**
 * Bài Bonus 2: Pagination with Flow
 *
 * Yêu cầu: Implement pagination sử dụng flow
 * - Mỗi trang có 3 items
 * - Tổng cộng 3 trang
 * - Sử dụng flow builder + emit từng trang
 * - Transform thành flat list of items
 *
 * Kết quả mong đợi: [Item_1, Item_2, ..., Item_9]
 */
fun exerciseBonus2_pagination(): Flow<String> {
    TODO("Implement pagination exercise")
}

/**
 * Bài Bonus 3: Combine multiple data sources
 *
 * Yêu cầu: Kết hợp dữ liệu từ 3 nguồn:
 * - User flow: phát user info (delay 100ms)
 * - Settings flow: phát user settings (delay 200ms)
 * - Notifications flow: phát notification count (delay 150ms)
 * Kết hợp thành DashboardState
 */
fun exerciseBonus3_combineSources(): Flow<DashboardState> {
    val userFlow = flow { delay(100); emit("Alice") }
    val settingsFlow = flow { delay(200); emit("Dark") }
    val notificationsFlow = flow { delay(150); emit(5) }
    TODO("Implement combine sources exercise")
}

// ======================== ĐÁP ÁN ========================

object BonusAnswers {
    @OptIn(FlowPreview::class, ExperimentalCoroutinesApi::class)
    fun answerBonus1(queryFlow: Flow<String>) = queryFlow
        .debounce(300)
        .distinctUntilChanged()
        .filter { it.isNotBlank() }
        .flatMapLatest { query ->
            flow {
                delay(200)
                emit(listOf("Result1 for $query", "Result2 for $query"))
            }
        }
        .catch { emit(emptyList()) }
        .flowOn(Dispatchers.Default)

    fun answerBonus2() = flow {
        for (page in 1..3) {
            delay(100)
            emit((1..3).map { "Item_${(page - 1) * 3 + it}" })
        }
    }.transform { page -> page.forEach { emit(it) } }

    fun answerBonus3(): Flow<DashboardState> {
        val userFlow = flow { delay(100); emit("Alice") }
        val settingsFlow = flow { delay(200); emit("Dark") }
        val notificationsFlow = flow { delay(150); emit(5) }
        return combine(userFlow, settingsFlow, notificationsFlow) { user, theme, count ->
            DashboardState(user, theme, count)
        }
    }
}
