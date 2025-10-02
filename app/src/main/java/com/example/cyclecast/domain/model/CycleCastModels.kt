package com.example.cyclecast.domain.model

data class CycleCastScore(
    val score: Int,
    val recommendation: CycleCastRecommendation,
    val factors: List<CycleCastFactor>,
    val overallRating: String
)

enum class CycleCastRecommendation {
    EXCELLENT,
    GOOD,
    MODERATE,
    POOR,
    DANGEROUS
}

data class CycleCastFactor(
    val name: String,
    val score: Int,
    val weight: Double,
    val description: String,
    val icon: String
)