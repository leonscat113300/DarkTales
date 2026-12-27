package com.darktales.app.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.darktales.app.R
import com.darktales.app.ui.theme.Estedad
import com.darktales.app.ui.theme.LocalDarkTales
import kotlinx.coroutines.delay

private data class HeroSlide(val imageRes: Int, val title: String, val subtitle: String)

@OptIn(androidx.compose.foundation.ExperimentalFoundationApi::class)
@Composable
fun HeroCarousel(onOpenCategory: (String) -> Unit) {
    val p = LocalDarkTales.current
    val slides = listOf(
        HeroSlide(R.drawable.hero_graveyard, stringResource(R.string.cat_crime), stringResource(R.string.hero_slide1_sub)),
        HeroSlide(R.drawable.hero_forest, stringResource(R.string.cat_folk), stringResource(R.string.hero_slide2_sub)),
        HeroSlide(R.drawable.hero_mansion, stringResource(R.string.cat_haunted), stringResource(R.string.hero_slide3_sub))
    )
    val pagerState = rememberPagerState(pageCount = { slides.size })

    LaunchedEffect(pagerState) {
        while (true) {
            delay(4500)
            val next = (pagerState.currentPage + 1) % slides.size
            pagerState.animateScrollToPage(next)
        }
    }

    HorizontalPager(
        state = pagerState,
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp)
            .height(190.dp)
            .clip(RoundedCornerShape(20.dp))
    ) { page ->
        val slide = slides[page]
        Box(Modifier.fillMaxSize().background(p.card)) {
            Image(
                painterResource(slide.imageRes), null,
                Modifier.fillMaxSize(), contentScale = ContentScale.Crop
            )
            Box(
                Modifier.fillMaxSize().background(
                    Brush.verticalGradient(
                        listOf(Color(0x220B0A0F), Color(0xD90B0A0F))
                    )
                )
            )
            Column(
                Modifier.align(Alignment.BottomStart).padding(18.dp)
            ) {
                Text(
                    slide.title,
                    color = Color.White,
                    fontFamily = Estedad, fontWeight = FontWeight.Bold,
                    fontSize = 20.sp
                )
                Text(
                    slide.subtitle,
                    color = Color(0xFFC9C2D4),
                    fontSize = 12.sp
                )
            }
        }
    }
}
