package com.zeninlab3

import androidx.annotation.DrawableRes

data class FitnessTip(
    val dayNumber: Int,
    val title: String,
    val description: String,
    val fullDescription: String,
    @DrawableRes val imageResId: Int
)
