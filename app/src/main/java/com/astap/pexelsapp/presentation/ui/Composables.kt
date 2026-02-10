package com.astap.pexelsapp.presentation.ui

import android.util.Log
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid
import androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridCells
import androidx.compose.foundation.lazy.staggeredgrid.items
import androidx.compose.foundation.lazy.staggeredgrid.rememberLazyStaggeredGridState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.IconToggleButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.astap.pexelsapp.R
import com.astap.pexelsapp.domain.Photo


@Composable
fun FavouriteNavigationTab(
    modifier: Modifier = Modifier,
    isActive: Boolean,
    onClick: () -> Unit,
) {

    IconToggleButton(
        modifier = modifier.fillMaxHeight(),
        checked = isActive,
        onCheckedChange = { onClick() },
        shape = RectangleShape
    ) {
        Column(
            modifier = Modifier.fillMaxHeight(),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Icon(
                modifier = Modifier
                    .width(24.dp),
                painter = painterResource(R.drawable.ic_selector),
                contentDescription = "Home",

                tint = if (isActive) Color.Unspecified else Color.Transparent
            )

            Icon(
                modifier = Modifier.width(24.dp),
                contentDescription = "Favourite",
                painter = if (isActive) painterResource(R.drawable.ic_bookmark_icon_active)
                else painterResource(R.drawable.ic_bookmark_icon_inactive),

                tint = if (isActive) Color.Unspecified else MaterialTheme.colorScheme.tertiary
            )

        }
    }
}

@Composable
fun HomeNavigationTab(
    modifier: Modifier = Modifier,
    isActive: Boolean,
    onClick: () -> Unit,
) {
    IconToggleButton(
        modifier = modifier.fillMaxHeight(),
        checked = isActive,
        onCheckedChange = { onClick() },
        shape = RectangleShape
    ) {
        Column(
            modifier = Modifier.fillMaxHeight(),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Icon(
                modifier = Modifier
                    .width(24.dp),
                painter = painterResource(R.drawable.ic_selector),
                contentDescription = "Home",

                tint = if (isActive) Color.Unspecified else Color.Transparent
            )

            if (isActive) {
                Box(
                    modifier = Modifier,
                    contentAlignment = Alignment.BottomCenter
                ) {
                    Icon(
                        modifier = Modifier.width(24.dp),
                        painter = painterResource(R.drawable.ic_home_button_active),
                        contentDescription = "Search",

                        tint = MaterialTheme.colorScheme.secondary
                    )
                    Icon(
                        modifier = Modifier.width(24.dp),
                        painter = painterResource(R.drawable.ic_on_home_button_icon),
                        contentDescription = "q",
                        tint = MaterialTheme.colorScheme.background
                    )
                }
            } else {
                Icon(
                    modifier = Modifier
                        .height(24.dp),
                    painter = painterResource(R.drawable.ic_home_button_inactive),
                    contentDescription = "q",
                    tint = MaterialTheme.colorScheme.tertiary
                )
            }
        }
    }
}

@Composable
fun PhotoCollection(
    modifier: Modifier = Modifier,
    onClick: (Int) -> Unit,
    photos: List<Photo>,
) {
    val scrollState = rememberLazyStaggeredGridState()


    LazyVerticalStaggeredGrid(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
        contentPadding = PaddingValues.Zero,
        columns = StaggeredGridCells.Fixed(2),
        state = scrollState,
        horizontalArrangement = Arrangement.spacedBy(16.dp),
        verticalItemSpacing = 16.dp,
        content = {

            items(photos) { photo ->
                AsyncImage(
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(200.dp)
                        .clickable(onClick = {
                            Log.d("PhotoCollection", "${photo.id}")
                            onClick(photo.id)
                        }),
                    model = photo.src,
                    contentDescription = "Photo",
                    contentScale = ContentScale.FillWidth,
                )
            }
        }
    )
}