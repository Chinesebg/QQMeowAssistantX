package com.example.u7e5f3218e9.ui

import android.os.Build
import androidx.activity.compose.BackHandler
import androidx.activity.compose.PredictiveBackHandler
import androidx.annotation.StringRes
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.slideOutVertically
import androidx.compose.animation.togetherWith
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.spring
import androidx.compose.foundation.MutatePriority
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.PagerState
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Cottage
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.saveable.rememberSaveableStateHolder
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.u7e5f3218e9.R
import com.example.u7e5f3218e9.config.AppConfig
import com.example.u7e5f3218e9.ui.liquid.rememberCombinedBackdrop
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.job
import kotlinx.coroutines.launch
import top.yukonga.miuix.kmp.blur.Backdrop
import top.yukonga.miuix.kmp.blur.layerBackdrop
import top.yukonga.miuix.kmp.blur.rememberLayerBackdrop
import kotlin.math.abs
import kotlin.math.sqrt

@Composable
fun MiaoAssistantApp(
    config: AppConfig,
    serviceEnabled: Boolean,
    onConfigChange: (AppConfig) -> Unit,
    onOpenAccessibilitySettings: () -> Unit,
    onInvalidRules: (Int) -> Unit,
) {
    var subPage by rememberSaveable { mutableStateOf<AppSubPage?>(null) }
    val pagerState = rememberPagerState(pageCount = { MainDestination.entries.size })
    val scope = rememberCoroutineScope()
    val mainPagerState = remember(pagerState, scope) { MiaoMainPagerState(pagerState, scope) }
    val stateHolder = rememberSaveableStateHolder()

    LaunchedEffect(pagerState.currentPage) {
        mainPagerState.syncPage()
    }

    fun navigateBack() {
        subPage = when (subPage) {
            AppSubPage.LICENSES, AppSubPage.MAINTAINERS -> AppSubPage.ABOUT
            else -> null
        }
    }

    var predictiveBackProgress by remember { mutableFloatStateOf(0f) }

    fun navigateBackOrHome() {
        if (subPage != null) {
            navigateBack()
        } else if (mainPagerState.selectedPage != MainDestination.HOME.ordinal) {
            mainPagerState.animateToPage(MainDestination.HOME.ordinal)
        }
    }

    val canNavigateBack = subPage != null || mainPagerState.selectedPage != MainDestination.HOME.ordinal
    if (config.predictiveBackEnabled && Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
        PredictiveBackHandler(enabled = canNavigateBack) { progressFlow ->
            try {
                progressFlow.collect { backEvent ->
                    predictiveBackProgress = backEvent.progress
                }
                navigateBackOrHome()
            } finally {
                predictiveBackProgress = 0f
            }
        }
    } else {
        BackHandler(enabled = canNavigateBack) { navigateBackOrHome() }
    }

    AnimatedContent(
        targetState = subPage,
        modifier = Modifier
            .fillMaxSize()
            .graphicsLayer {
                translationX = size.width * 0.22f * predictiveBackProgress
                alpha = 1f - 0.07f * predictiveBackProgress
            },
        transitionSpec = {
            if (targetState.depth < initialState.depth) {
                (slideInHorizontally { -it / 4 } + fadeIn()) togetherWith
                    (slideOutHorizontally { it } + fadeOut())
            } else {
                (slideInHorizontally { it } + fadeIn()) togetherWith
                    (slideOutHorizontally { -it / 4 } + fadeOut())
            }
        },
        label = "settingsSubPage",
    ) { page ->
        stateHolder.SaveableStateProvider(page?.name ?: "main") {
        when (page) {
            AppSubPage.APPEARANCE -> AppearancePage(
                config = config,
                onConfigChange = onConfigChange,
                onBack = ::navigateBack,
                onOpenGlass = { subPage = AppSubPage.LIQUID_GLASS },
            )

            AppSubPage.LIQUID_GLASS -> LiquidGlassPage(
                config = config,
                onConfigChange = onConfigChange,
                onBack = ::navigateBack,
            )

            AppSubPage.ABOUT -> AboutPage(
                config = config,
                onBack = ::navigateBack,
                onOpenLicenses = { subPage = AppSubPage.LICENSES },
                onOpenMaintainers = { subPage = AppSubPage.MAINTAINERS },
            )

            AppSubPage.LICENSES -> ThirdPartyLicensesPage(
                config = config,
                onBack = ::navigateBack,
            )

            AppSubPage.MAINTAINERS -> MaintainersPage(
                config = config,
                onBack = ::navigateBack,
            )

            AppSubPage.PRIVACY -> PrivacyPage(
                config = config,
                onBack = ::navigateBack,
            )

            AppSubPage.EASTER_EGG -> EasterEggPage(
                config = config,
                onBack = ::navigateBack,
            )

            null -> MainPager(
                config = config,
                serviceEnabled = serviceEnabled,
                mainPagerState = mainPagerState,
                onConfigChange = onConfigChange,
                onOpenAccessibilitySettings = onOpenAccessibilitySettings,
                onInvalidRules = onInvalidRules,
                onOpenAppearance = { subPage = AppSubPage.APPEARANCE },
                onOpenAbout = { subPage = AppSubPage.ABOUT },
                onOpenPrivacy = { subPage = AppSubPage.PRIVACY },
                onOpenEasterEgg = { subPage = AppSubPage.EASTER_EGG },
            )
        }
        }
    }
}

@Composable
private fun MainPager(
    config: AppConfig,
    serviceEnabled: Boolean,
    mainPagerState: MiaoMainPagerState,
    onConfigChange: (AppConfig) -> Unit,
    onOpenAccessibilitySettings: () -> Unit,
    onInvalidRules: (Int) -> Unit,
    onOpenAppearance: () -> Unit,
    onOpenAbout: () -> Unit,
    onOpenPrivacy: () -> Unit,
    onOpenEasterEgg: () -> Unit,
) {
    val pagerState = mainPagerState.pagerState
    var bottomBarVisible by remember { mutableStateOf(true) }
    val destinations = MainDestination.entries
    val bottomBarItems = destinations.map { destination ->
        BottomBarItem(
            label = stringResource(destination.label),
            icon = destination.icon,
        )
    }

    val glassActive = MiaoGlass.active
    val backgroundBackdrop = LocalGlassBackdrop.current
    val pagerBackdropBase = MiaoTheme.colors.surface
    val pagerBackdrop = if (glassActive) {
        rememberLayerBackdrop {
            if (backgroundBackdrop == null) drawRect(pagerBackdropBase)
            drawContent()
        }
    } else {
        null
    }
    val combinedBackdrop: Backdrop? = when {
        backgroundBackdrop != null && pagerBackdrop != null ->
            rememberCombinedBackdrop(backgroundBackdrop, pagerBackdrop)
        else -> pagerBackdrop ?: backgroundBackdrop
    }

    // The floating bar is an overlay. Reserving its height keeps the pager from resizing
    // and bouncing when the bar auto-hides.
    val navBarPadding = WindowInsets.navigationBars.asPaddingValues().calculateBottomPadding()
    val bottomInnerPadding = navBarPadding + if (MiaoTheme.isMaterial3) 96.dp else 76.dp

    LaunchedEffect(mainPagerState.selectedPage, config.fixedBottomBar) {
        bottomBarVisible = true
    }

    Box(modifier = Modifier.fillMaxSize()) {
        HorizontalPager(
            state = pagerState,
            modifier = Modifier
                .fillMaxSize()
                .then(if (pagerBackdrop != null) Modifier.layerBackdrop(pagerBackdrop) else Modifier),
            beyondViewportPageCount = 1,
            overscrollEffect = null,
            key = { page -> destinations[page].name },
        ) { page ->
            when (destinations[page]) {
                MainDestination.HOME -> HomePage(
                    config = config,
                    serviceEnabled = serviceEnabled,
                    bottomInnerPadding = bottomInnerPadding,
                    onConfigChange = onConfigChange,
                    onOpenAccessibilitySettings = onOpenAccessibilitySettings,
                    onInvalidRules = onInvalidRules,
                    onScrollDown = { down ->
                        if (!config.fixedBottomBar) bottomBarVisible = !down
                    },
                )

                MainDestination.SETTINGS -> SettingsPage(
                    config = config,
                    bottomInnerPadding = bottomInnerPadding,
                    onOpenAppearance = onOpenAppearance,
                    onOpenAbout = onOpenAbout,
                    onOpenPrivacy = onOpenPrivacy,
                    onOpenEasterEgg = onOpenEasterEgg,
                    onConfigChange = onConfigChange,
                    onScrollDown = { down ->
                        if (!config.fixedBottomBar) bottomBarVisible = !down
                    },
                )
            }
        }

        AnimatedVisibility(
            visible = config.fixedBottomBar || bottomBarVisible,
            modifier = Modifier.align(Alignment.BottomCenter),
            enter = slideInVertically { it } + fadeIn(),
            exit = slideOutVertically { it } + fadeOut(),
        ) {
            MiaoBottomBar(
                items = bottomBarItems,
                selectedIndex = mainPagerState.selectedPage,
                liquidGlass = glassActive,
                backdrop = combinedBackdrop,
                onSelected = { index ->
                    bottomBarVisible = true
                    mainPagerState.animateToPage(index)
                },
            )
        }
    }
}

private class MiaoMainPagerState(
    val pagerState: PagerState,
    private val coroutineScope: CoroutineScope,
) {
    var selectedPage by mutableIntStateOf(pagerState.currentPage)
        private set

    private var navigating = false
    private var navigationJob: Job? = null

    fun animateToPage(targetPage: Int) {
        if (targetPage == selectedPage || targetPage !in 0 until pagerState.pageCount) return

        navigationJob?.cancel()
        selectedPage = targetPage
        navigating = true
        navigationJob = coroutineScope.launch {
            val runningJob = coroutineContext.job
            try {
                pagerState.springAnimateToPage(targetPage)
            } finally {
                if (navigationJob == runningJob) {
                    navigating = false
                    if (pagerState.currentPage != targetPage) {
                        selectedPage = pagerState.currentPage
                    }
                }
            }
        }
    }

    fun syncPage() {
        if (!navigating && selectedPage != pagerState.currentPage) {
            selectedPage = pagerState.currentPage
        }
    }
}

private suspend fun PagerState.springAnimateToPage(targetPage: Int) {
    if (targetPage !in 0 until pageCount) return
    var shouldSnapToTarget = false
    scroll(MutatePriority.UserInput) {
        val pageSize = layoutInfo.pageSize + layoutInfo.pageSpacing
        val distance = targetPage - currentPage - currentPageOffsetFraction
        val scrollPixels = distance * pageSize
        if (abs(scrollPixels) <= 0.5f) return@scroll

        var consumedScroll = 0f
        var skipScroll = false
        Animatable(0f).animateTo(
            targetValue = scrollPixels,
            animationSpec = PagerNavigationSpring,
        ) {
            if (skipScroll) return@animateTo

            val delta = value - consumedScroll
            if (abs(delta) > 0.5f) {
                val consumed = scrollBy(delta)
                consumedScroll += consumed
                if (abs(delta - consumed) > 0.1f) {
                    shouldSnapToTarget = true
                    skipScroll = true
                }
            } else {
                consumedScroll = value
            }

            if (abs(velocity) < 0.1f && abs(scrollPixels - consumedScroll) < 1f) {
                skipScroll = true
            }
        }

        val remaining = scrollPixels - consumedScroll
        if (abs(remaining) > 0.5f) scrollBy(remaining)
    }

    if (shouldSnapToTarget || currentPage != targetPage) {
        scrollToPage(targetPage)
    }
}

private enum class AppSubPage {
    APPEARANCE,
    LIQUID_GLASS,
    ABOUT,
    LICENSES,
    MAINTAINERS,
    PRIVACY,
    EASTER_EGG,
}

private val AppSubPage?.depth: Int
    get() = when (this) {
        null -> 0
        AppSubPage.LICENSES, AppSubPage.MAINTAINERS -> 2
        else -> 1
    }

private enum class MainDestination(
    @get:StringRes val label: Int,
    val icon: ImageVector,
) {
    HOME(R.string.nav_home, Icons.Rounded.Cottage),
    SETTINGS(R.string.nav_settings, Icons.Rounded.Settings),
}

private val PagerNavigationSpring = spring<Float>(
    dampingRatio = 32.31f / (2f * sqrt(322.2f)),
    stiffness = 322.2f,
    visibilityThreshold = 0.5f,
)
