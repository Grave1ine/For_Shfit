package com.project.domain.model

import android.annotation.SuppressLint
import android.os.Parcelable
import kotlinx.parcelize.Parcelize


@Parcelize
data class User(
    val name: String,
    val email: String,
    val phone: String,
    val address: String,
    val photoUrl: String
): Parcelable

