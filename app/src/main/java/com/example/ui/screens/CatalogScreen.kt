package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.FilterList
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Sort
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.ScrollableTabRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRowDefaults
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.Region
import com.example.model.TitleCategory
import com.example.model.WiiUTitle
import com.example.ui.components.ElsenLoveFooter
import com.example.ui.components.HeroBanner
import com.example.ui.components.WiiUTitleCard
import com.example.ui.theme.DarkNavyBackground
import com.example.ui.theme.DarkNavyBorder
import com.example.ui.theme.DarkNavyCard
import com.example.ui.theme.DarkNavySurfaceVariant
import com.example.ui.theme.WiiUCyanLight
import com.example.ui.theme.WiiUCyanPrimary
import com.example.viewmodel.TitleSort

@Composable
fun CatalogScreen(
    titles: List<WiiUTitle>,
    searchQuery: String,
    selectedRegion: Region,
    selectedCategory: TitleCategory,
    selectedSort: TitleSort,
    activeDownloadsCount: Int,
    completedDownloadsCount: Int,
    onSearchChange: (String) -> Unit,
    onRegionSelect: (Region) -> Unit,
    onCategorySelect: (TitleCategory) -> Unit,
    onSortSelect: (TitleSort) -> Unit,
    onTitleClick: (WiiUTitle) -> Unit,
    onDownloadClick: (WiiUTitle) -> Unit,
    onToggleFavorite: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val focusManager = LocalFocusManager.current
    var showSortMenu by remember { mutableStateOf(false) }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(DarkNavyBackground)
            .testTag("catalog_screen"),
        contentPadding = PaddingValues(bottom = 80.dp)
    ) {
        // 1. Hero banner with title count & active queue
        item {
            HeroBanner(
                totalTitles = titles.size,
                activeDownloads = activeDownloadsCount,
                completedDownloads = completedDownloadsCount
            )
        }

        // 2. Search & Sort Bar
        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 6.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = onSearchChange,
                    placeholder = {
                        Text(
                            text = "Search titles, Title ID, tags...",
                            color = Color.White.copy(alpha = 0.5f),
                            fontSize = 13.sp
                        )
                    },
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Default.Search,
                            contentDescription = "Search",
                            tint = WiiUCyanLight
                        )
                    },
                    trailingIcon = {
                        if (searchQuery.isNotEmpty()) {
                            IconButton(onClick = { onSearchChange("") }) {
                                Icon(
                                    imageVector = Icons.Default.Clear,
                                    contentDescription = "Clear",
                                    tint = Color.White.copy(alpha = 0.6f)
                                )
                            }
                        }
                    },
                    modifier = Modifier
                        .weight(1f)
                        .testTag("catalog_search_input"),
                    shape = RoundedCornerShape(14.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = DarkNavyCard,
                        unfocusedContainerColor = DarkNavyCard,
                        focusedBorderColor = WiiUCyanPrimary,
                        unfocusedBorderColor = DarkNavyBorder,
                        focusedTextColor = Color.White,
                        unfocusedTextColor = Color.White
                    ),
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
                    keyboardActions = KeyboardActions(onSearch = { focusManager.clearFocus() })
                )

                Spacer(modifier = Modifier.width(8.dp))

                // Sort Button
                Box {
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = DarkNavyCard,
                        border = androidx.compose.foundation.BorderStroke(1.dp, DarkNavyBorder),
                        modifier = Modifier
                            .size(52.dp)
                            .clickable { showSortMenu = true }
                            .testTag("sort_button")
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = Icons.Default.Sort,
                                contentDescription = "Sort",
                                tint = WiiUCyanLight
                            )
                        }
                    }

                    DropdownMenu(
                        expanded = showSortMenu,
                        onDismissRequest = { showSortMenu = false },
                        modifier = Modifier.background(DarkNavyCard)
                    ) {
                        TitleSort.entries.forEach { sort ->
                            DropdownMenuItem(
                                text = {
                                    Text(
                                        text = sort.label,
                                        color = if (selectedSort == sort) WiiUCyanLight else Color.White,
                                        fontWeight = if (selectedSort == sort) FontWeight.Bold else FontWeight.Normal
                                    )
                                },
                                onClick = {
                                    onSortSelect(sort)
                                    showSortMenu = false
                                }
                            )
                        }
                    }
                }
            }
        }

        // 3. Region Filter Tabs
        item {
            ScrollableTabRow(
                selectedTabIndex = Region.entries.indexOf(selectedRegion),
                containerColor = Color.Transparent,
                contentColor = WiiUCyanLight,
                edgePadding = 16.dp,
                indicator = { tabPositions ->
                    val index = Region.entries.indexOf(selectedRegion)
                    if (index >= 0 && index < tabPositions.size) {
                        TabRowDefaults.SecondaryIndicator(
                            Modifier.tabIndicatorOffset(tabPositions[index]),
                            color = WiiUCyanLight,
                            height = 3.dp
                        )
                    }
                },
                divider = {}
            ) {
                Region.entries.forEach { region ->
                    val isSelected = selectedRegion == region
                    Tab(
                        selected = isSelected,
                        onClick = { onRegionSelect(region) },
                        text = {
                            Text(
                                text = "${region.flag} ${region.displayName}",
                                color = if (isSelected) WiiUCyanLight else Color.White.copy(alpha = 0.6f),
                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                                fontSize = 13.sp
                            )
                        }
                    )
                }
            }
        }

        // 4. Category Filter Chips
        item {
            LazyRow(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp),
                contentPadding = PaddingValues(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(TitleCategory.entries) { category ->
                    val isSelected = selectedCategory == category
                    FilterChip(
                        selected = isSelected,
                        onClick = { onCategorySelect(category) },
                        label = {
                            Text(
                                text = "${category.badge} ${category.displayName}",
                                fontSize = 12.sp,
                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
                            )
                        },
                        shape = RoundedCornerShape(10.dp),
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = WiiUCyanPrimary,
                            selectedLabelColor = Color.White,
                            containerColor = DarkNavyCard,
                            labelColor = Color.White.copy(alpha = 0.8f)
                        ),
                        border = FilterChipDefaults.filterChipBorder(
                            enabled = true,
                            selected = isSelected,
                            borderColor = DarkNavyBorder,
                            selectedBorderColor = WiiUCyanLight
                        )
                    )
                }
            }
        }

        // 5. Results Counter
        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 4.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "${titles.size} titles found",
                    style = MaterialTheme.typography.labelMedium.copy(
                        color = Color.White.copy(alpha = 0.6f),
                        fontSize = 12.sp
                    )
                )

                Text(
                    text = "Sort: ${selectedSort.label}",
                    style = MaterialTheme.typography.labelSmall.copy(
                        color = WiiUCyanLight,
                        fontSize = 11.sp
                    )
                )
            }
        }

        // 6. Title list
        if (titles.isEmpty()) {
            item {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(48.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(text = "🔍", fontSize = 42.sp)
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = "No titles matched your filter",
                        style = MaterialTheme.typography.titleMedium.copy(
                            color = Color.White,
                            fontWeight = FontWeight.Bold
                        )
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "Try clearing search keywords or switching regions",
                        style = MaterialTheme.typography.bodySmall.copy(
                            color = Color.White.copy(alpha = 0.6f)
                        )
                    )
                }
            }
        } else {
            items(titles, key = { it.id }) { title ->
                Box(modifier = Modifier.padding(horizontal = 16.dp, vertical = 5.dp)) {
                    WiiUTitleCard(
                        title = title,
                        onTitleClick = onTitleClick,
                        onDownloadClick = onDownloadClick,
                        onToggleFavorite = onToggleFavorite
                    )
                }
            }
        }

        // 7. Made with love by elsen footer
        item {
            Spacer(modifier = Modifier.height(16.dp))
            ElsenLoveFooter(isCardStyle = true)
        }
    }
}
