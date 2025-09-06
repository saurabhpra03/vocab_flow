package com.vocab.flow.presentation.ui.view.home

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.PagerDefaults
import androidx.compose.foundation.pager.PagerSnapDistance
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.ListAlt
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.util.lerp
import androidx.constraintlayout.compose.ConstraintLayout
import androidx.constraintlayout.compose.Dimension
import androidx.hilt.navigation.compose.hiltViewModel
import com.vocab.flow.R
import com.vocab.flow.presentation.ui.theme.Blue
import com.vocab.flow.presentation.ui.theme.DarkGray
import com.vocab.flow.presentation.ui.theme.LightGray
import com.vocab.flow.presentation.ui.view.common.AppLoader
import com.vocab.flow.presentation.ui.view.common.AppUI
import com.vocab.flow.presentation.ui.view.common.VerbForm
import com.vocab.flow.presentation.ui.view.common.WordAndMeaning
import com.vocab.flow.presentation.ui.viewModel.HomeViewModel
import com.vocab.flow.presentation.utils.Const.capitalizeFirstLetter
import com.vocab.flow.presentation.utils.Resources
import com.vocab.flow.presentation.utils.SharedPref
import kotlin.math.absoluteValue

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    sharedPref: SharedPref,
    gotoHistoryScreen: () -> Unit,
    viewModel: HomeViewModel = hiltViewModel(),
) {
    val dailyWordFlow = viewModel.dailyWords.collectAsState()
    var list by remember { mutableStateOf(sharedPref.getDailyWords()) }
    var isLoading by remember { mutableStateOf(false) }

    var pagerState = rememberPagerState { list.size }


    dailyWordFlow.value?.let {
        when (it) {
            is Resources.Loading -> {
                isLoading = true
            }

            is Resources.Success -> {
                list = it.data
                pagerState = rememberPagerState { list.size }
                isLoading = false

                viewModel.clearDailyWordsFlow()
            }

            is Resources.Failed -> {
                isLoading = false

                viewModel.clearDailyWordsFlow()
            }
        }
    }

    AppUI(
        title = {
            Text(
                text = stringResource(R.string.app_name),
                style = TextStyle(
                    fontSize = 17.sp,
                    fontWeight = FontWeight.Bold,
                    fontStyle = FontStyle.Normal,
                    color = Blue
                ),
                textAlign = TextAlign.Center
            )
        },
        actions = {
            IconButton(
                onClick = {
                    gotoHistoryScreen()
                }
            ) {
                Icon(
                    imageVector = Icons.Rounded.ListAlt,
                    contentDescription = "History",
                    tint = Blue
                )
            }
        }
    ) { innerPadding ->
        ConstraintLayout(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
        ) {
            val (
                refDivider,
                refComeBackText,
                refWords,
                refLoader) = createRefs()

            HorizontalDivider(
                modifier = Modifier
                    .constrainAs(refDivider) {
                        start.linkTo(parent.start)
                        top.linkTo(parent.top)
                        end.linkTo(parent.end)
                        width = Dimension.fillToConstraints
                    },
                thickness = 0.5.dp,
                color = LightGray
            )

            Text(
                modifier = Modifier
                    .constrainAs(refComeBackText) {
                        start.linkTo(parent.start)
                        top.linkTo(refDivider.bottom, 20.dp)
                        end.linkTo(parent.end)
                    },
                text = if (pagerState.currentPage + 1 == list.size) stringResource(R.string.come_back_tomorrow_for_ten_more_words) else "",
                style = TextStyle(
                    fontSize = 17.sp,
                    fontStyle = FontStyle.Normal,
                    fontWeight = FontWeight.Normal,
                    color = Blue
                )
            )

            AnimatedVisibility(
                modifier = Modifier
                    .constrainAs(refWords) {
                        start.linkTo(parent.start)
                        top.linkTo(refComeBackText.bottom, 30.dp)
                        end.linkTo(parent.end)
                        bottom.linkTo(parent.bottom, 30.dp)
                        width = Dimension.fillToConstraints
                        height = Dimension.fillToConstraints
                    },
                visible = list.isNotEmpty(),
                content = {
                    HorizontalPager(
                        state = pagerState,
                        flingBehavior = PagerDefaults.flingBehavior(
                            state = pagerState,
                            pagerSnapDistance = PagerSnapDistance.atMost(0)
                        ),
                        contentPadding = PaddingValues(horizontal = 25.dp)
                    ) { page ->

                        val verb = list[page]

                        Card(
                            modifier = Modifier
                                .fillMaxSize()
                                .graphicsLayer {
                                    val pageOffSet = (
                                            (pagerState.currentPage - page) + pagerState
                                                .currentPageOffsetFraction
                                            ).absoluteValue
                                    alpha = lerp(
                                        start = 0.5f,
                                        stop = 1f,
                                        fraction = 1f - pageOffSet.coerceIn(0f, 1f)
                                    )
                                    scaleY = lerp(
                                        start = 0.75f,
                                        stop = 1f,
                                        fraction = 1f - pageOffSet.coerceIn(0f, 1f)
                                    )
                                },
                            shape = RoundedCornerShape(7.dp),
                            colors = CardDefaults.cardColors(
                                containerColor = DarkGray
                            )
                        ) {
                            LazyColumn(
                                modifier = Modifier
                                    .fillMaxSize()
                            ) {
                                item {
                                    Text(
                                        modifier = Modifier
                                            .padding(top = 20.dp)
                                            .fillMaxWidth(),
                                        text = stringResource(R.string.verb_card),
                                        style = TextStyle(
                                            fontSize = 17.sp,
                                            fontStyle = FontStyle.Normal,
                                            fontWeight = FontWeight.Bold,
                                            color = Blue
                                        ),
                                        textAlign = TextAlign.Center
                                    )
                                }

                                item {
                                    HorizontalDivider(
                                        modifier = Modifier
                                            .padding(top = 20.dp)
                                            .fillMaxWidth(),
                                        thickness = 0.5.dp,
                                        color = LightGray
                                    )
                                }

                                item {
                                    WordAndMeaning(
                                        topPadding = 20.dp,
                                        title = stringResource(R.string.word),
                                        value = verb.word.capitalizeFirstLetter()
                                    )
                                }

                                item {
                                    WordAndMeaning(
                                        topPadding = 5.dp,
                                        title = stringResource(R.string.gujarati),
                                        value = verb.gujarati
                                    )
                                }

                                item {
                                    HorizontalDivider(
                                        modifier = Modifier
                                            .padding(vertical = 20.dp)
                                            .fillMaxWidth(),
                                        thickness = 0.5.dp,
                                        color = LightGray
                                    )
                                }

                                item {
                                    VerbForm(
                                        topPadding = 0.dp,
                                        title = stringResource(R.string.base_form),
                                        value = verb.v1
                                    )
                                }

                                item {
                                    VerbForm(
                                        topPadding = 20.dp,
                                        title = stringResource(R.string.past_simple),
                                        value = verb.v2
                                    )
                                }

                                item {
                                    VerbForm(
                                        topPadding = 20.dp,
                                        title = stringResource(R.string.past_participle),
                                        value = verb.v3
                                    )
                                }

                                item {
                                    VerbForm(
                                        topPadding = 20.dp,
                                        title = stringResource(R.string.present_participle),
                                        value = verb.v4
                                    )
                                }
                            }
                        }
                    }
                }
            )

            AppLoader(
                modifier = Modifier
                    .constrainAs(refLoader) {
                        start.linkTo(parent.start)
                        top.linkTo(parent.top)
                        end.linkTo(parent.end)
                        bottom.linkTo(parent.bottom)
                    },
                isLoading = isLoading
            )
        }
    }
}