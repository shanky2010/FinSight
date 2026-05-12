package com.finsight.app.data.model

data class CategorySummary(
    val category: String,
    val total: Double,
    val percentage: Float = 0f
)
