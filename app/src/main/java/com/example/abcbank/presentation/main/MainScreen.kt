package com.example.abcbank.presentation.main

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import com.example.abcbank.R
import com.example.abcbank.domain.models.ListItem
import com.example.abcbank.domain.models.PageStatistics
import com.example.abcbank.presentation.theme.MyTheme
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(factory: MainViewModelFactory) {
    val viewModel: MainViewModel = viewModel(factory = factory)
    val pages by viewModel.pages.collectAsState()
    val statistics by viewModel.statistics.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    val error by viewModel.error.collectAsState()
    val filteredItems by viewModel.filteredItems.collectAsState()
    val searchQuery by viewModel.searchQuery.collectAsState()
    val currentPageIndex by viewModel.currentPageIndex.collectAsState()
    var showStatistics by rememberSaveable { mutableStateOf(false) }
    val pagerState = rememberPagerState(pageCount = { pages.size })
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(pagerState.currentPage) {
        viewModel.onPageSelected(pagerState.currentPage)
    }

    LaunchedEffect(error) {
        error?.let {
            snackbarHostState.showSnackbar(it)
            viewModel.clearError()
        }
    }

    if (isLoading) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            CircularProgressIndicator()
        }
    } else if (pages.isNotEmpty()) {
        Scaffold(
            floatingActionButton = {
                FloatingActionButton(
                    onClick = { showStatistics = true },
                    shape = CircleShape,
                    containerColor = MyTheme.colors.fabBackground,
                    contentColor = colorResource(R.color.white)
                ) {
                    Icon(
                        Icons.Default.Info,
                        contentDescription = stringResource(R.string.fab_statistics_icon)
                    )
                }
            },
            snackbarHost = { SnackbarHost(snackbarHostState) },
        ) { paddingValues ->

            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues),
                contentPadding = PaddingValues(
                    horizontal = dimensionResource(R.dimen.main_horizontal_padding),
                    vertical = dimensionResource(R.dimen.main_vertical_padding)
                ),
                verticalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.main_vertical_padding))
            )
            {

                item {
                    HorizontalPager(
                        state = pagerState,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(dimensionResource(R.dimen.carousel_height))
                    ) { page ->
                        Image(
                            painter = painterResource(pages[page].imageRes),
                            contentDescription = null,
                            modifier = Modifier
                                .fillMaxSize()
                                .clip(RoundedCornerShape(dimensionResource(R.dimen.carousel_corner_radius))),
                            contentScale = ContentScale.Crop
                        )
                    }
                }

                item {
                    PagerIndicator(
                        pageCount = pages.size,
                        currentPage = pagerState.currentPage,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = dimensionResource(R.dimen.pager_indicator_padding))
                    )
                }

                stickyHeader {
                    SearchBar(
                        query = searchQuery,
                        onQueryChange = { viewModel.onSearchQueryChanged(it) },
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = dimensionResource(R.dimen.search_field_padding))
                    )
                }

                items(filteredItems) { item ->
                    ListItemCard(
                        imageRes = item.imageRes,
                        item = item
                    )
                }
            }
        }

        if (showStatistics) {
            val currentPageStatistics = statistics.getOrNull(currentPageIndex)

            if (currentPageStatistics != null) {
                StatisticsBottomSheet(
                    statistics = listOf(currentPageStatistics),
                    onDismiss = { showStatistics = false }
                )
            }
        }
    }
}

@Composable
fun PagerIndicator(
    pageCount: Int,
    currentPage: Int,
    modifier: Modifier = Modifier,
    activeColor: Color = MaterialTheme.colorScheme.primary,
    inactiveColor: Color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.3f)
) {
    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically
    ) {
        repeat(pageCount) { index ->
            val color = if (index == currentPage) activeColor else inactiveColor
            Box(
                modifier = Modifier
                    .padding(horizontal = dimensionResource(R.dimen.pager_indicator_padding))
                    .size(dimensionResource(R.dimen.pager_indicator_size))
                    .clip(CircleShape)
                    .background(color)
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SearchBar(
    query: String,
    onQueryChange: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    TextField(
        value = query,
        onValueChange = onQueryChange,
        modifier = modifier,
        placeholder = { Text(stringResource(R.string.search_hint)) },
        shape = RoundedCornerShape(dimensionResource(R.dimen.search_field_corner_radius)),
        leadingIcon = {
            Icon(
                imageVector = Icons.Default.Search,
                contentDescription = null
            )
        },
        trailingIcon = {
            if (query.isNotEmpty()) {
                IconButton(
                    onClick = { onQueryChange("") }
                ) {
                    Icon(
                        imageVector = Icons.Default.Close,
                        contentDescription = stringResource(R.string.clear_search)
                    )
                }
            }
        },
        colors = TextFieldDefaults.colors(
            focusedIndicatorColor = Color.Transparent,
            unfocusedIndicatorColor = Color.Transparent,
            disabledIndicatorColor = Color.Transparent
        )
    )
}

@Composable
fun ListItemCard(
    imageRes: Int,
    item: ListItem
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(dimensionResource(R.dimen.list_item_corner_radius)),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(dimensionResource(R.dimen.list_item_row_padding)),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                painter = painterResource(id = imageRes),
                contentDescription = null,
                modifier = Modifier
                    .size(dimensionResource(R.dimen.list_item_image_size))
                    .clip(RoundedCornerShape(dimensionResource(R.dimen.list_item_corner_radius))),
                contentScale = ContentScale.Crop
            )

            Spacer(modifier = Modifier.width(dimensionResource(R.dimen.list_item_spacer_width)))

            Column {
                Text(
                    text = item.title,
                    style = MaterialTheme.typography.titleMedium
                )
                Text(
                    text = item.subtitle,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MyTheme.colors.searchHint
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StatisticsBottomSheet(
    statistics: List<PageStatistics>,
    onDismiss: () -> Unit
) {
    val sheetState = rememberModalBottomSheetState()

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(dimensionResource(R.dimen.statistics_dialog_padding))
        ) {
            Text(
                text = stringResource(R.string.statistics_dialog_title),
                style = MaterialTheme.typography.headlineMedium,
                modifier = Modifier.padding(bottom = dimensionResource(R.dimen.statistics_dialog_title_padding))
            )

            LazyColumn(
                modifier = Modifier.fillMaxWidth().heightIn(max = dimensionResource(R.dimen.statistics_dialog_height)),
                verticalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.statistics_dialog_vertical_space))
            ) {
                items(statistics) { stat ->
                    StatisticsItem(stat)
                }
            }

            Button(
                onClick = onDismiss,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = dimensionResource(R.dimen.statistics_dialog_button_padding))
            ) {
                Text(stringResource(R.string.statistics_button_close))
            }
        }
    }
}

@Composable
fun StatisticsItem(stat: PageStatistics) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = dimensionResource(R.dimen.statistics_dialog_item_padding))
    ) {
        Text(
            text = stringResource(
                R.string.statistics_item_title,
                stat.pageNumber,
                stat.itemCount
            ),
            style = MaterialTheme.typography.titleMedium
        )

        Spacer(modifier = Modifier.height(dimensionResource(R.dimen.statistics_dialog_item_spacer)))

        stat.topCharacters.forEach { char ->
            Text(
                text = "${char.character} = ${char.count}",
                style = MaterialTheme.typography.bodyMedium,
                color = MyTheme.colors.searchHint
            )
        }

        HorizontalDivider(modifier = Modifier.padding(top = dimensionResource(R.dimen.statistics_dialog_item_divider)))
    }
}