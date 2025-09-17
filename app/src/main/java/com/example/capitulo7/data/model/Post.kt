package com.example.capitulo7.data.model

import android.R
import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Post(
    val id: String,
    val descricao: String
): Parcelable
