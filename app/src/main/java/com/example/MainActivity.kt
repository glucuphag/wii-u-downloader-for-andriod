package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.Download
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.SportsEsports
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Snackbar
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.data.TitleDatabase
import com.example.model.DownloadFormat
import com.example.model.Region
import com.example.model.TitleCategory
import com.example.model.WiiUTitle
import com.example.ui.screens.AboutScreen
import com.example.ui.screens.CatalogScreen
import com.example.ui.screens.QueueScreen
import com.example.ui.screens.TitleDetailSheet
import com.example.ui.screens.ToolsScreen
import com.example.ui.theme.DarkNavyBackground
import com.example.ui.theme.DarkNavyBorder
import com.example.ui.theme.DarkNavyCard
import com.example.ui.theme.DarkNavySurfaceVariant
import com.example.ui.theme.MyApplicationTheme
import com.example.ui.theme.WiiUCyanLight
import com.example.ui.theme.WiiUCyanPrimary
import com.example.ui.theme.WiiUEmeraldSuccess
import com.example.ui.theme.WiiURoseTag
import com.example.viewmodel.WiiUViewModel

class MainActivity : ComponentActivity() {

    private val viewModel: WiiUViewModel by viewModels()

    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme(darkTheme = true) {
                WiiUDownloaderApp(viewModel = viewModel)
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WiiUDownloaderApp(viewModel: WiiUViewModel) {
    var selectedNavIndex by remember { mutableIntStateOf(0) }
    val snackbarHostState = remember { SnackbarHostState() }

    val titles by viewModel.filteredTitles.collectAsStateWithLifecycle()
    val searchQuery by viewModel.searchQuery.collectAsStateWithLifecycle()
    val selectedRegion by viewModel.selectedRegion.collectAsStateWithLifecycle()
    val selectedCategory by viewModel.selectedCategory.collectAsStateWithLifecycle()
    val selectedSort by viewModel.selectedSort.collectAsStateWithLifecycle()
    val selectedTitle by viewModel.selectedTitle.collectAsStateWithLifecycle()
    val downloadFormat by viewModel.downloadFormat.collectAsStateWithLifecycle()
    val downloadTasks by viewModel.downloadTasks.collectAsStateWithLifecycle()
    val activeDownloadsCount by viewModel.activeCount.collectAsStateWithLifecycle()
    val completedDownloadsCount by viewModel.completedCount.collectAsStateWithLifecycle()
    val lookupInput by viewModel.lookupInput.collectAsStateWithLifecycle()
    val lookupResult by viewModel.lookupResult.collectAsStateWithLifecycle()
    val toastMessage by viewModel.toastMessage.collectAsStateWithLifecycle()

    LaunchedEffect(toastMessage) {
        toastMessage?.let {
            snackbarHostState.showSnackbar(it)
            viewModel.dismissToast()
        }
    }

    if (selectedTitle != null) {
        BackHandler {
            viewModel.selectTitle(null)
        }
    } else if (selectedNavIndex != 0) {
        BackHandler {
            selectedNavIndex = 0
        }
    }

    Scaffold(
        modifier = Modifier
            .fillMaxSize()
            .testTag("wiiu_downloader_root"),
        containerColor = DarkNavyBackground,
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .size(32.dp)
                                .clip(RoundedCornerShape(8.dp))
                                .background(WiiUCyanPrimary)
                                .border(1.dp, WiiUCyanLight, RoundedCornerShape(8.dp)),
                            contentAlignment = Alignment.Center
                        ) {
                            Image(
                                painter = painterResource(id = R.drawable.ic_wiiu_logo),
                                contentDescription = "Logo",
                                modifier = Modifier.size(26.dp)
                            )
                        }
                        Spacer(modifier = Modifier.width(10.dp))
                        Column(horizontalAlignment = Alignment.Start) {
                            Text(
                                text = "Wii U Downloader",
                                style = MaterialTheme.typography.titleMedium.copy(
                                    fontWeight = FontWeight.ExtraBold,
                                    color = Color.White
                                )
                            )
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text(
                                    text = "Made with ",
                                    style = MaterialTheme.typography.labelSmall.copy(
                                        fontSize = 10.sp,
                                        color = Color.White.copy(alpha = 0.6f)
                                    )
                                )
                                Icon(
                                    imageVector = Icons.Default.Favorite,
                                    contentDescription = null,
                                    tint = WiiURoseTag,
                                    modifier = Modifier.size(10.dp)
                                )
                                Text(
                                    text = " by elsen",
                                    style = MaterialTheme.typography.labelSmall.copy(
                                        fontSize = 10.sp,
                                        color = WiiUCyanLight,
                                        fontWeight = FontWeight.Bold
                                    )
                                )
                            }
                        }
                    }
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = DarkNavyCard,
                    titleContentColor = Color.White
                )
            )
        },
        bottomBar = {
            NavigationBar(
                containerColor = DarkNavyCard,
                tonalElevation = 8.dp
            ) {
                // 1. Catalog Tab
                NavigationBarItem(
                    selected = selectedNavIndex == 0,
                    onClick = { selectedNavIndex = 0 },
                    icon = {
                        Icon(
                            imageVector = Icons.Default.SportsEsports,
                            contentDescription = "Catalog",
                            modifier = Modifier.size(24.dp)
                        )
                    },
                    label = { Text("Catalog", fontSize = 11.sp, fontWeight = FontWeight.SemiBold) },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = WiiUCyanLight,
                        selectedTextColor = WiiUCyanLight,
                        unselectedIconColor = Color.White.copy(alpha = 0.5f),
                        unselectedTextColor = Color.White.copy(alpha = 0.5f),
                        indicatorColor = WiiUCyanPrimary.copy(alpha = 0.25f)
                    ),
                    modifier = Modifier.testTag("nav_catalog")
                )

                // 2. Queue Tab
                NavigationBarItem(
                    selected = selectedNavIndex == 1,
                    onClick = { selectedNavIndex = 1 },
                    icon = {
                        BadgedBox(
                            badge = {
                                if (activeDownloadsCount > 0) {
                                    Badge(
                                        containerColor = WiiUCyanPrimary,
                                        contentColor = Color.White
                                    ) {
                                        Text("$activeDownloadsCount")
                                    }
                                }
                            }
                        ) {
                            Icon(
                                imageVector = Icons.Default.Download,
                                contentDescription = "Queue",
                                modifier = Modifier.size(24.dp)
                            )
                        }
                    },
                    label = { Text("Queue", fontSize = 11.sp, fontWeight = FontWeight.SemiBold) },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = WiiUCyanLight,
                        selectedTextColor = WiiUCyanLight,
                        unselectedIconColor = Color.White.copy(alpha = 0.5f),
                        unselectedTextColor = Color.White.copy(alpha = 0.5f),
                        indicatorColor = WiiUCyanPrimary.copy(alpha = 0.25f)
                    ),
                    modifier = Modifier.testTag("nav_queue")
                )

                // 3. Tools Tab
                NavigationBarItem(
                    selected = selectedNavIndex == 2,
                    onClick = { selectedNavIndex = 2 },
                    icon = {
                        Icon(
                            imageVector = Icons.Default.Build,
                            contentDescription = "Tools",
                            modifier = Modifier.size(24.dp)
                        )
                    },
                    label = { Text("Tools", fontSize = 11.sp, fontWeight = FontWeight.SemiBold) },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = WiiUCyanLight,
                        selectedTextColor = WiiUCyanLight,
                        unselectedIconColor = Color.White.copy(alpha = 0.5f),
                        unselectedTextColor = Color.White.copy(alpha = 0.5f),
                        indicatorColor = WiiUCyanPrimary.copy(alpha = 0.25f)
                    ),
                    modifier = Modifier.testTag("nav_tools")
                )

                // 4. About Tab
                NavigationBarItem(
                    selected = selectedNavIndex == 3,
                    onClick = { selectedNavIndex = 3 },
                    icon = {
                        Icon(
                            imageVector = Icons.Default.Info,
                            contentDescription = "About",
                            modifier = Modifier.size(24.dp)
                        )
                    },
                    label = { Text("About", fontSize = 11.sp, fontWeight = FontWeight.SemiBold) },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = WiiUCyanLight,
                        selectedTextColor = WiiUCyanLight,
                        unselectedIconColor = Color.White.copy(alpha = 0.5f),
                        unselectedTextColor = Color.White.copy(alpha = 0.5f),
                        indicatorColor = WiiUCyanPrimary.copy(alpha = 0.25f)
                    ),
                    modifier = Modifier.testTag("nav_about")
                )
            }
        },
        snackbarHost = {
            SnackbarHost(
                hostState = snackbarHostState,
                snackbar = { data ->
                    Snackbar(
                        snackbarData = data,
                        containerColor = DarkNavySurfaceVariant,
                        contentColor = Color.White,
                        actionColor = WiiUCyanLight,
                        shape = RoundedCornerShape(12.dp)
                    )
                }
            )
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            AnimatedContent(
                targetState = selectedNavIndex,
                transitionSpec = { fadeIn() togetherWith fadeOut() },
                label = "ScreenTransition"
            ) { targetIndex ->
                when (targetIndex) {
                    0 -> CatalogScreen(
                        titles = titles,
                        searchQuery = searchQuery,
                        selectedRegion = selectedRegion,
                        selectedCategory = selectedCategory,
                        selectedSort = selectedSort,
                        activeDownloadsCount = activeDownloadsCount,
                        completedDownloadsCount = completedDownloadsCount,
                        onSearchChange = viewModel::onSearchQueryChange,
                        onRegionSelect = viewModel::onRegionSelect,
                        onCategorySelect = viewModel::onCategorySelect,
                        onSortSelect = viewModel::onSortSelect,
                        onTitleClick = viewModel::selectTitle,
                        onDownloadClick = { title ->
                            viewModel.startDownload(title, "Base Game")
                        },
                        onToggleFavorite = viewModel::toggleFavorite
                    )
                    1 -> QueueScreen(
                        tasks = downloadTasks,
                        onPause = viewModel::pauseDownload,
                        onResume = viewModel::resumeDownload,
                        onCancel = viewModel::cancelDownload,
                        onClearCompleted = viewModel::clearCompleted,
                        onBrowseCatalog = { selectedNavIndex = 0 }
                    )
                    2 -> ToolsScreen(
                        lookupInput = lookupInput,
                        lookupResult = lookupResult,
                        onLookupInputChange = viewModel::setLookupInput,
                        onPerformLookup = viewModel::performTitleLookup,
                        onDirectDownloadLookup = { lookup ->
                            val tempTitle = WiiUTitle(
                                id = lookup.titleId,
                                titleId = lookup.titleId,
                                name = lookup.name,
                                region = Region.USA,
                                category = TitleCategory.GAME,
                                version = lookup.tmdVersion,
                                sizeBytes = 1_500_000_000L,
                                sizeFormatted = lookup.estimatedSize,
                                developer = "Nintendo NUS",
                                releaseYear = "2024",
                                description = "Direct NUS query package for Title ID ${lookup.titleId}"
                            )
                            viewModel.startDownload(tempTitle, lookup.category)
                            selectedNavIndex = 1
                        }
                    )
                    3 -> AboutScreen()
                }
            }

            // Title Detail Bottom Sheet
            TitleDetailSheet(
                title = selectedTitle,
                selectedFormat = downloadFormat,
                onFormatSelect = viewModel::setDownloadFormat,
                onDownloadPackage = { title, pkgType, customTitleId, customSize ->
                    viewModel.startDownload(title, pkgType, customTitleId, customSize)
                },
                onDownloadAll = { title ->
                    viewModel.startDownload(title, "Base Game")
                    if (title.updateVersion != null) {
                        viewModel.startDownload(title, "Update (${title.updateVersion})", title.updateTitleId)
                    }
                    if (title.dlcTitleId != null) {
                        viewModel.startDownload(title, "DLC Pack", title.dlcTitleId)
                    }
                },
                onDismiss = { viewModel.selectTitle(null) }
            )
        }
    }
}
