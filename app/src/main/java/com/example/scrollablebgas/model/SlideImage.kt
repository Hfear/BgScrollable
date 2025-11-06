package com.example.scrollablebgas.model

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes

data class SlideImage(
    @DrawableRes val imageRes: Int,
    @StringRes val captionRes: Int
)