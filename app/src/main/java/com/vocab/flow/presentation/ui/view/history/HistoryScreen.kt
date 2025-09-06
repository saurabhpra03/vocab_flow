package com.vocab.flow.presentation.ui.view.history

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.ArrowBackIosNew
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.constraintlayout.compose.ConstraintLayout
import androidx.constraintlayout.compose.Dimension
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.paging.compose.collectAsLazyPagingItems
import com.vocab.flow.R
import com.vocab.flow.framework.database.VerbEntity
import com.vocab.flow.presentation.ui.theme.Black
import com.vocab.flow.presentation.ui.theme.Blue
import com.vocab.flow.presentation.ui.theme.DarkGray
import com.vocab.flow.presentation.ui.theme.LightGray
import com.vocab.flow.presentation.ui.theme.White
import com.vocab.flow.presentation.ui.view.common.AppLoader
import com.vocab.flow.presentation.ui.view.common.AppUI
import com.vocab.flow.presentation.ui.view.common.VerbForm
import com.vocab.flow.presentation.ui.view.common.WordAndMeaning
import com.vocab.flow.presentation.ui.viewModel.HistoryViewModel
import com.vocab.flow.presentation.utils.Resources

@Composable
fun HistoryScreen(
    onBack: () -> Unit,
    viewModel: HistoryViewModel = hiltViewModel()
) {
    val list = viewModel.items.collectAsLazyPagingItems()

    val expandedItem = remember { mutableIntStateOf(-1) }

    val isSearch = remember { mutableStateOf(false) }
    val search = remember { mutableStateOf("") }
    val searchList = remember { mutableStateOf<List<VerbEntity>>(emptyList()) }
    val isLoading = remember { mutableStateOf(false) }

    viewModel.searchHistoryFlow.collectAsState().value?.let {
        when (it) {
            is Resources.Loading -> {
                isLoading.value = true
            }

            is Resources.Success -> {
                searchList.value = it.data
                isLoading.value = false
                viewModel.clearFlow()
            }

            is Resources.Failed -> {
                searchList.value = emptyList()
                isLoading.value = false
                viewModel.clearFlow()
            }
        }
    }

    AppUI(
        title = {
            AnimatedVisibility(
                visible = !isSearch.value,
                content = {
                    Text(
                        text = stringResource(R.string.verbs),
                        style = TextStyle(
                            fontSize = 17.sp,
                            fontWeight = FontWeight.Bold,
                            fontStyle = FontStyle.Normal,
                            color = Blue
                        ),
                        textAlign = TextAlign.Center
                    )
                }
            )

            AnimatedVisibility(
                visible = isSearch.value,
                content = {
                    TextField(
                        value = search.value,
                        onValueChange = {
                            search.value = it.trim()
                            if (search.value.trim().isNotEmpty()) {
                                viewModel.searchVerb(search.value.trim())
                            }
                        },
                        placeholder = {
                            Text(
                                text = stringResource(R.string.search),
                                style = TextStyle(
                                    fontSize = 15.sp,
                                    fontWeight = FontWeight.Normal,
                                    fontStyle = FontStyle.Normal,
                                    color = LightGray
                                )
                            )
                        },
                        textStyle = TextStyle(
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Normal,
                            fontStyle = FontStyle.Normal,
                            color = White
                        ),
                        maxLines = 1,
                        keyboardOptions = KeyboardOptions(
                            autoCorrectEnabled = false,
                            imeAction = ImeAction.Done,
                            keyboardType = KeyboardType.Text
                        ),
                        colors = TextFieldDefaults.colors(
                            focusedContainerColor = Black,
                            errorContainerColor = Black,
                            disabledContainerColor = Black,
                            unfocusedContainerColor = Black,
                            cursorColor = Blue,
                            focusedIndicatorColor = Black,
                            errorIndicatorColor = Black,
                            disabledIndicatorColor = Black,
                            unfocusedIndicatorColor = Black
                        )
                    )
                }
            )
        },
        navigationIcon = {
            IconButton(
                onClick = {
                    onBack()
                }
            ) {
                Icon(
                    imageVector = Icons.Rounded.ArrowBackIosNew,
                    contentDescription = "Back",
                    tint = Blue
                )
            }
        },
        actions = {
            IconButton(
                onClick = {
                    when (isSearch.value) {
                        true -> {
                            search.value = ""
                            searchList.value = emptyList()
                            isSearch.value = false
                        }

                        else -> isSearch.value = true
                    }
                }
            ) {
                Icon(
                    imageVector = if (isSearch.value) Icons.Rounded.Close else Icons.Rounded.Search,
                    contentDescription = "Search",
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
                refVerbs,
                refLoader,
                refEmpty) = createRefs()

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

            LazyColumn(
                modifier = Modifier
                    .constrainAs(refVerbs) {
                        start.linkTo(parent.start)
                        top.linkTo(refDivider.bottom, 20.dp)
                        end.linkTo(parent.end)
                        bottom.linkTo(parent.bottom)
                        width = Dimension.fillToConstraints
                        height = Dimension.fillToConstraints
                    }
            ) {
                val totalCount = if (isSearch.value && search.value.trim().isNotEmpty()) searchList.value.size else list.itemCount

                items(totalCount) { index ->
                    val items = if (isSearch.value && search.value.trim().isNotEmpty()) searchList.value[index] else list[index]

                    Card(
                        modifier = Modifier
                            .padding(start = 20.dp, end = 20.dp, bottom = 20.dp)
                            .fillMaxWidth()
                            .clickable(
                                enabled = true,
                                onClick = {
                                    expandedItem.intValue = if (expandedItem.intValue == index) -1 else index
                                }
                            ),
                        shape = RoundedCornerShape(7.dp),
                        colors = CardDefaults.elevatedCardColors(
                            containerColor = DarkGray
                        )
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(bottom = 10.dp)
                        ) {
                            WordAndMeaning(
                                topPadding = 10.dp,
                                title = "${stringResource(R.string.word)}: ",
                                value = items?.word ?: ""
                            )

                            WordAndMeaning(
                                topPadding = 5.dp,
                                title = "${stringResource(R.string.gujarati)}: ",
                                value = items?.gujarati ?: ""
                            )

                            if (expandedItem.intValue == index) {
                                HorizontalDivider(
                                    modifier = Modifier
                                        .padding(vertical = 20.dp)
                                        .fillMaxWidth(),
                                    thickness = 0.5.dp,
                                    color = LightGray
                                )

                                VerbForm(
                                    topPadding = 0.dp,
                                    title = stringResource(R.string.base_form),
                                    value = items?.v1 ?: ""
                                )

                                VerbForm(
                                    topPadding = 20.dp,
                                    title = stringResource(R.string.past_simple),
                                    value = items?.v2 ?: ""
                                )

                                VerbForm(
                                    topPadding = 20.dp,
                                    title = stringResource(R.string.past_participle),
                                    value = items?.v3 ?: ""
                                )

                                VerbForm(
                                    topPadding = 20.dp,
                                    title = stringResource(R.string.present_participle),
                                    value = items?.v4 ?: ""
                                )
                            }
                        }
                    }
                }
            }

            AppLoader(
                modifier = Modifier
                    .constrainAs(refLoader) {
                        start.linkTo(parent.start)
                        top.linkTo(parent.top)
                        end.linkTo(parent.end)
                        bottom.linkTo(parent.bottom)
                    },
                isLoading = isLoading.value
            )

            if (!isLoading.value
                && searchList.value.isEmpty()
                && list.itemSnapshotList.isEmpty()
            ) {
                Text(
                    modifier = Modifier
                        .constrainAs(refEmpty) {
                            start.linkTo(parent.start)
                            top.linkTo(parent.top)
                            end.linkTo(parent.end)
                            bottom.linkTo(parent.bottom)
                        },
                    text = stringResource(R.string.no_data_found),
                    style = TextStyle(
                        fontSize = 17.sp,
                        fontStyle = FontStyle.Normal,
                        fontWeight = FontWeight.Normal,
                        color = LightGray
                    )
                )
            }
        }
    }

}