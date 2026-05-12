package com.finsight.app.utils

import java.text.SimpleDateFormat
import java.util.*

object DateUtils {

    fun getMonthStartMillis(calendar: Calendar = Calendar.getInstance()): Long {
        val cal = calendar.clone() as Calendar
        cal.set(Calendar.DAY_OF_MONTH, 1)
        cal.set(Calendar.HOUR_OF_DAY, 0)
        cal.set(Calendar.MINUTE, 0)
        cal.set(Calendar.SECOND, 0)
        cal.set(Calendar.MILLISECOND, 0)
        return cal.timeInMillis
    }

    fun getMonthEndMillis(calendar: Calendar = Calendar.getInstance()): Long {
        val cal = calendar.clone() as Calendar
        cal.set(Calendar.DAY_OF_MONTH, cal.getActualMaximum(Calendar.DAY_OF_MONTH))
        cal.set(Calendar.HOUR_OF_DAY, 23)
        cal.set(Calendar.MINUTE, 59)
        cal.set(Calendar.SECOND, 59)
        cal.set(Calendar.MILLISECOND, 999)
        return cal.timeInMillis
    }

    fun getCurrentMonthYear(): String {
        val sdf = SimpleDateFormat("MM-yyyy", Locale.getDefault())
        return sdf.format(Date())
    }

    fun formatDate(millis: Long): String {
        val sdf = SimpleDateFormat("dd MMM yyyy", Locale.getDefault())
        return sdf.format(Date(millis))
    }

    fun formatDateTime(millis: Long): String {
        val sdf = SimpleDateFormat("dd MMM, hh:mm a", Locale.getDefault())
        return sdf.format(Date(millis))
    }

    fun getMonthName(calendar: Calendar = Calendar.getInstance()): String {
        val sdf = SimpleDateFormat("MMMM yyyy", Locale.getDefault())
        return sdf.format(calendar.time)
    }

    fun getPreviousMonthMillis(): Pair<Long, Long> {
        val cal = Calendar.getInstance()
        cal.add(Calendar.MONTH, -1)
        return Pair(getMonthStartMillis(cal), getMonthEndMillis(cal))
    }
}

object CategoryUtils {

    val CATEGORIES = listOf(
        "Food", "Travel", "Bills", "Shopping", "Health",
        "Entertainment", "Education", "Rent", "Others"
    )

    val CATEGORY_COLORS = mapOf(
        "Food"          to 0xFF1D9E75.toInt(),
        "Travel"        to 0xFF534AB7.toInt(),
        "Bills"         to 0xFFD85A30.toInt(),
        "Shopping"      to 0xFFD4537E.toInt(),
        "Health"        to 0xFF378ADD.toInt(),
        "Entertainment" to 0xFFBA7517.toInt(),
        "Education"     to 0xFF639922.toInt(),
        "Rent"          to 0xFFE24B4A.toInt(),
        "Others"        to 0xFF888780.toInt()
    )

    val CATEGORY_ICONS = mapOf(
        "Food"          to "🍛",
        "Travel"        to "🚌",
        "Bills"         to "💡",
        "Shopping"      to "🛍",
        "Health"        to "💊",
        "Entertainment" to "🎬",
        "Education"     to "📚",
        "Rent"          to "🏠",
        "Others"        to "📦"
    )

    fun getColor(category: String): Int =
        CATEGORY_COLORS[category] ?: 0xFF888780.toInt()

    fun getIcon(category: String): String =
        CATEGORY_ICONS[category] ?: "📦"
}

object CurrencyUtils {
    fun format(amount: Double): String {
        return "₹%,.0f".format(amount)
    }
}
