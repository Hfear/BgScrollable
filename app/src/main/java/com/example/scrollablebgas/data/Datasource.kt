package com.example.scrollablebgas.data

import com.example.scrollablebgas.R
import com.example.scrollablebgas.model.SlideImage

class Datasource {
    fun loadImages(): List<SlideImage> {
        return listOf(
            SlideImage(R.drawable.city, R.string.caption_city),
            SlideImage(R.drawable.train, R.string.caption_train),
            SlideImage(R.drawable.crow, R.string.caption_crow),
            SlideImage(R.drawable.kitchen, R.string.caption_kitchen),
            SlideImage(R.drawable.trees, R.string.caption_trees),
            SlideImage(R.drawable.cats, R.string.caption_cats),
            SlideImage(R.drawable.duck, R.string.caption_duck),
            SlideImage(R.drawable.enderman, R.string.caption_enderman),
            SlideImage(R.drawable.pier, R.string.caption_pier),
            SlideImage(R.drawable.rainbow, R.string.caption_rainbow)
        )
    }
}