package com.example.udice.ui.components

import androidx.annotation.DrawableRes
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import coil3.compose.AsyncImage

@Composable
fun ProfileAvatar(url: String?, @DrawableRes defaultPhoto: Int, modifier: Modifier = Modifier) {
    val academicPhoto = painterResource(defaultPhoto)
    AsyncImage(
        model = url,
        contentDescription = null,
        placeholder = academicPhoto,
        fallback = academicPhoto,
        error = academicPhoto,
        contentScale = ContentScale.Crop,
        modifier = modifier.clip(CircleShape)
    )
}
