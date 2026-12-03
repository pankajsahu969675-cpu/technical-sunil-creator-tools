package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.outlined.Build
import androidx.compose.material.icons.outlined.CalendarMonth
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Menu
import androidx.compose.material.icons.outlined.PictureAsPdf
import androidx.compose.material.icons.rounded.Build
import androidx.compose.material.icons.rounded.CalendarMonth
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.Menu
import androidx.compose.material.icons.rounded.PictureAsPdf
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Snackbar
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.data.local.AppLanguage
import com.example.domain.CatalogData
import com.example.domain.CreatorToolId
import com.example.domain.bi
import com.example.localization.AppStrings
import com.example.ui.MainViewModel
import com.example.ui.components.BrandTopBar
import com.example.ui.navigation.Routes
import com.example.ui.screens.AllToolsScreen
import com.example.ui.screens.ContactUsScreen
import com.example.ui.screens.ContentPlannerScreen
import com.example.ui.screens.CreatorLearningScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.InfoDocumentScreen
import com.example.ui.screens.MoreHubScreen
import com.example.ui.screens.PdfStoreScreen
import com.example.ui.screens.PremiumServicesScreen
import com.example.ui.screens.ToolDetailHostScreen
import com.example.ui.theme.TechnicalSunilTheme

class MainActivity : ComponentActivity() {
  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    enableEdgeToEdge()
    setContent {
      TechnicalSunilTheme {
        TechnicalSunilApp()
      }
    }
  }
}

private data class BottomNavTab(
  val route: String,
  val label: String,
  val selectedIcon: ImageVector,
  val unselectedIcon: ImageVector,
)

@Composable
fun TechnicalSunilApp(viewModel: MainViewModel = viewModel()) {
  val language by viewModel.language.collectAsStateWithLifecycle()
  val configuredLinks by viewModel.configuredLinks.collectAsStateWithLifecycle()
  val plannerItems by viewModel.plannerItems.collectAsStateWithLifecycle()
  val snackMessage by viewModel.snackMessage.collectAsStateWithLifecycle()

  val navController = rememberNavController()
  val backStackEntry by navController.currentBackStackEntryAsState()
  val currentRoute = backStackEntry?.destination?.route
  val snackbarHostState = remember { SnackbarHostState() }

  LaunchedEffect(snackMessage) {
    val msg = snackMessage
    if (msg != null) {
      snackbarHostState.showSnackbar(msg)
      viewModel.clearMessage()
    }
  }

  val topTabs =
    listOf(
      BottomNavTab(
        Routes.HOME,
        AppStrings.navHome(language),
        Icons.Rounded.Home,
        Icons.Outlined.Home,
      ),
      BottomNavTab(
        Routes.ALL_TOOLS,
        AppStrings.navAllTools(language),
        Icons.Rounded.Build,
        Icons.Outlined.Build,
      ),
      BottomNavTab(
        Routes.PLANNER,
        AppStrings.navPlanner(language),
        Icons.Rounded.CalendarMonth,
        Icons.Outlined.CalendarMonth,
      ),
      BottomNavTab(
        Routes.PDF_STORE,
        AppStrings.navStore(language),
        Icons.Rounded.PictureAsPdf,
        Icons.Outlined.PictureAsPdf,
      ),
      BottomNavTab(
        Routes.MORE,
        AppStrings.navMore(language),
        Icons.Rounded.Menu,
        Icons.Outlined.Menu,
      ),
    )

  val isTopLevel = topTabs.any { it.route == currentRoute }

  val topBarTitle =
    when (currentRoute) {
      Routes.HOME -> AppStrings.brandName(language)
      Routes.ALL_TOOLS -> AppStrings.navAllTools(language)
      Routes.PLANNER -> bi(language, "Content Planner", "कंटेंट प्लानर")
      Routes.PDF_STORE -> AppStrings.navStore(language)
      Routes.MORE -> AppStrings.navMore(language)
      Routes.CREATOR_LEARNING -> AppStrings.pageLearning(language)
      Routes.PREMIUM_SERVICES -> AppStrings.pageServices(language)
      Routes.ABOUT -> AppStrings.pageAbout(language)
      Routes.CONTACT -> AppStrings.pageContact(language)
      Routes.PRIVACY -> AppStrings.pagePrivacy(language)
      Routes.TERMS -> AppStrings.pageTerms(language)
      Routes.DISCLAIMER -> AppStrings.pageDisclaimer(language)
      Routes.TOOL_DETAIL -> {
        val rawId = backStackEntry?.arguments?.getString("toolId")
        val meta = CatalogData.allTools.firstOrNull { it.id.name == rawId }
        if (meta != null) bi(language, meta.titleEn, meta.titleHi) else AppStrings.brandName(language)
      }
      else -> AppStrings.brandName(language)
    }

  fun navigateTab(route: String) {
    navController.navigate(route) {
      popUpTo(navController.graph.findStartDestination().id) { saveState = true }
      launchSingleTop = true
      restoreState = true
    }
  }

  fun openTool(toolId: CreatorToolId) {
    when (toolId) {
      CreatorToolId.CONTENT_PLANNER -> navigateTab(Routes.PLANNER)
      CreatorToolId.PDF_GUIDES -> navigateTab(Routes.PDF_STORE)
      CreatorToolId.CREATOR_LEARNING -> navController.navigate(Routes.CREATOR_LEARNING)
      CreatorToolId.PREMIUM_SERVICES -> navController.navigate(Routes.PREMIUM_SERVICES)
      else -> navController.navigate(Routes.toolDetail(toolId.name))
    }
  }

  BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
    val useRail = maxWidth >= 680.dp

    Scaffold(
      containerColor = MaterialTheme.colorScheme.background,
      contentWindowInsets = WindowInsets(0, 0, 0, 0),
      snackbarHost = {
        SnackbarHost(hostState = snackbarHostState) { data ->
          Snackbar(
            modifier = Modifier.padding(16.dp),
            shape = RoundedCornerShape(14.dp),
            containerColor = MaterialTheme.colorScheme.primary,
            contentColor = MaterialTheme.colorScheme.onPrimary,
          ) {
            Row(verticalAlignment = androidx.compose.ui.Alignment.CenterVertically) {
              Icon(
                imageVector = Icons.Rounded.CheckCircle,
                contentDescription = null,
                modifier = Modifier.size(18.dp),
              )
              Spacer(modifier = Modifier.width(8.dp))
              Text(text = data.visuals.message, style = MaterialTheme.typography.labelLarge)
            }
          }
        }
      },
      topBar = {
        BrandTopBar(
          title = topBarTitle,
          language = language,
          onToggleLanguage = { viewModel.toggleLanguage() },
          showBack = !isTopLevel,
          onBackClick = { navController.popBackStack() },
        )
      },
      bottomBar = {
        if (!useRail && isTopLevel) {
          NavigationBar(containerColor = MaterialTheme.colorScheme.surface) {
            topTabs.forEach { tab ->
              val selected =
                backStackEntry?.destination?.hierarchy?.any { it.route == tab.route } == true
              NavigationBarItem(
                selected = selected,
                onClick = { navigateTab(tab.route) },
                icon = {
                  Icon(
                    imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
                    contentDescription = tab.label,
                  )
                },
                label = {
                  Text(tab.label, maxLines = 1, overflow = TextOverflow.Ellipsis)
                },
                modifier = Modifier.testTag("nav_tab_${tab.route}"),
              )
            }
          }
        }
      },
    ) { innerPadding ->
      Row(modifier = Modifier.fillMaxSize().padding(innerPadding).imePadding()) {
        if (useRail && isTopLevel) {
          NavigationRail(containerColor = MaterialTheme.colorScheme.surface) {
            topTabs.forEach { tab ->
              val selected =
                backStackEntry?.destination?.hierarchy?.any { it.route == tab.route } == true
              NavigationRailItem(
                selected = selected,
                onClick = { navigateTab(tab.route) },
                icon = {
                  Icon(
                    imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
                    contentDescription = tab.label,
                  )
                },
                label = { Text(tab.label, maxLines = 1, overflow = TextOverflow.Ellipsis) },
              )
            }
          }
        }

        NavHost(
          navController = navController,
          startDestination = Routes.HOME,
          modifier = Modifier.weight(1f).fillMaxSize(),
        ) {
          composable(Routes.HOME) {
            HomeScreen(
              language = language,
              plannerItems = plannerItems,
              onOpenTool = ::openTool,
              onNavigateRoute = { r ->
                if (topTabs.any { it.route == r }) navigateTab(r) else navController.navigate(r)
              },
            )
          }

          composable(Routes.ALL_TOOLS) {
            AllToolsScreen(language = language, onOpenTool = ::openTool)
          }

          composable(
            route = Routes.TOOL_DETAIL,
            arguments = listOf(navArgument("toolId") { type = NavType.StringType }),
          ) { entry ->
            val rawId = entry.arguments?.getString("toolId").orEmpty()
            val toolId =
              CreatorToolId.entries.firstOrNull { it.name == rawId }
                ?: CreatorToolId.CAPTION_GENERATOR
            ToolDetailHostScreen(
              toolId = toolId,
              language = language,
              onMessage = { viewModel.showMessage(it) },
              onScheduleIdea = { item ->
                viewModel.savePlannerItem(item)
                navigateTab(Routes.PLANNER)
              },
            )
          }

          composable(Routes.PLANNER) {
            ContentPlannerScreen(
              language = language,
              items = plannerItems,
              onSaveItem = { viewModel.savePlannerItem(it) },
              onDeleteItem = { viewModel.deletePlannerItem(it) },
            )
          }

          composable(Routes.PDF_STORE) {
            PdfStoreScreen(
              language = language,
              configuredLinks = configuredLinks,
              onSaveLinks = { viewModel.saveConfiguredLinks(it) },
              onMessage = { viewModel.showMessage(it) },
            )
          }

          composable(Routes.CREATOR_LEARNING) {
            CreatorLearningScreen(
              language = language,
              onMessage = { viewModel.showMessage(it) },
            )
          }

          composable(Routes.PREMIUM_SERVICES) {
            PremiumServicesScreen(
              language = language,
              configuredLinks = configuredLinks,
              onSaveLinks = { viewModel.saveConfiguredLinks(it) },
              onMessage = { viewModel.showMessage(it) },
            )
          }

          composable(Routes.MORE) {
            MoreHubScreen(
              language = language,
              configuredLinks = configuredLinks,
              onSaveLinks = { viewModel.saveConfiguredLinks(it) },
              onNavigateRoute = { navController.navigate(it) },
            )
          }

          composable(Routes.ABOUT) {
            InfoDocumentScreen(
              title = AppStrings.pageAbout(language),
              sections = AppStrings.aboutSections(language),
              language = language,
            )
          }

          composable(Routes.CONTACT) {
            ContactUsScreen(
              language = language,
              configuredLinks = configuredLinks,
              onSaveLinks = { viewModel.saveConfiguredLinks(it) },
              onMessage = { viewModel.showMessage(it) },
            )
          }

          composable(Routes.PRIVACY) {
            InfoDocumentScreen(
              title = AppStrings.pagePrivacy(language),
              sections = AppStrings.privacySections(language),
              language = language,
            )
          }

          composable(Routes.TERMS) {
            InfoDocumentScreen(
              title = AppStrings.pageTerms(language),
              sections = AppStrings.termsSections(language),
              language = language,
            )
          }

          composable(Routes.DISCLAIMER) {
            InfoDocumentScreen(
              title = AppStrings.pageDisclaimer(language),
              sections = AppStrings.disclaimerSections(language),
              language = language,
            )
          }
        }
      }
    }
  }
}
