package com.vocab.flow.presentation.ui.view.common

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.vocab.flow.presentation.ui.theme.Blue
import com.vocab.flow.presentation.ui.theme.White
import com.vocab.flow.presentation.utils.Const.capitalizeFirstLetter

@Composable
fun VerbForm(topPadding: Dp, title: String, value: String) {
    Row(
        modifier = Modifier
            .padding(start = 10.dp, top = topPadding, end = 10.dp)
            .fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Start
    ) {
        Text(
            text = "$title: ",
            style = TextStyle(
                fontSize = 17.sp,
                fontStyle = FontStyle.Normal,
                fontWeight = FontWeight.Medium,
                color = Blue
            )
        )

        Text(
            text = value.capitalizeFirstLetter(),
            style = TextStyle(
                fontSize = 17.sp,
                fontStyle = FontStyle.Normal,
                fontWeight = FontWeight.Normal,
                color = White
            )
        )
    }
}