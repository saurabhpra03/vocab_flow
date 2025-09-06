package com.vocab.flow.presentation.ui.view.common

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ProgressIndicatorDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.vocab.flow.presentation.ui.theme.Blue
import com.vocab.flow.presentation.ui.theme.LightGray
import com.vocab.flow.presentation.ui.theme.White

@Composable
fun AppLoader(modifier: Modifier, isLoading: Boolean) {
    AnimatedVisibility(
        modifier = modifier,
        visible = isLoading,
    ) {
        Card(
            modifier = Modifier
                .size(100.dp),
            shape = RoundedCornerShape(7.dp),
            border = BorderStroke(0.5.dp, LightGray),
            colors = CardDefaults.cardColors(
                containerColor = Blue
            )
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator(
                    strokeCap = ProgressIndicatorDefaults.CircularIndeterminateStrokeCap,
                    color = White
                )
            }
        }
    }
}