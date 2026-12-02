package com.example

import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Call
import androidx.compose.material.icons.outlined.Campaign
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.School
import androidx.compose.material.icons.rounded.Call
import androidx.compose.material.icons.rounded.Campaign
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.School
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.NavigationRailItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.data.CampusDirectory
import com.example.data.CampusEvent
import com.example.data.NoticeItem
import com.example.ui.CampusViewModel
import com.example.ui.components.KgiTopHeader
import com.example.ui.screens.ContactScreen
import com.example.ui.screens.CourseDetailSheet
import com.example.ui.screens.CoursesScreen
import com.example.ui.screens.EventDetailSheet
import com.example.ui.screens.EventsScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.NoticeDetailSheet
import com.example.ui.screens.NoticesScreen
import com.example.ui.theme.KgiKanpurTheme
import kotlinx.coroutines.launch

object KgiRoutes {
  const val HOME = "home"
  const val NOTICES = "notices"
  const val COURSES = "courses"
  const val EVENTS = "events"
  const val CONTACT = "contact"
}

private data class BottomNavTab(
  val route: String,
  val labelRes: Int,
  val selectedIcon: ImageVector,
  val unselectedIcon: ImageVector,
  val testTag: String,
)

private val PrimaryTabs =
  listOf(
    BottomNavTab(
      route = KgiRoutes.HOME,
      labelRes = R.string.nav_home,
      selectedIcon = Icons.Rounded.Home,
      unselectedIcon = Icons.Outlined.Home,
      testTag = "nav_tab_home",
    ),
    BottomNavTab(
      route = KgiRoutes.NOTICES,
      labelRes = R.string.nav_notices,
      selectedIcon = Icons.Rounded.Campaign,
      unselectedIcon = Icons.Outlined.Campaign,
      testTag = "nav_tab_notices",
    ),
    BottomNavTab(
      route = KgiRoutes.COURSES,
      labelRes = R.string.nav_courses,
      selectedIcon = Icons.Rounded.School,
      unselectedIcon = Icons.Outlined.School,
      testTag = "nav_tab_courses",
    ),
    BottomNavTab(
      route = KgiRoutes.CONTACT,
      labelRes = R.string.nav_contact,
      selectedIcon = Icons.Rounded.Call,
      unselectedIcon = Icons.Outlined.Call,
      testTag = "nav_tab_contact",
    ),
  )

class MainActivity : ComponentActivity() {
  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    enableEdgeToEdge()
    setContent {
      KgiKanpurTheme {
        KgiCampusApp()
      }
    }
  }
}

@Composable
fun KgiCampusApp(viewModel: CampusViewModel = viewModel()) {
  val uiState by viewModel.uiState.collectAsStateWithLifecycle()
  val navController = rememberNavController()
  val navBackStackEntry by navController.currentBackStackEntryAsState()
  val currentRoute = navBackStackEntry?.destination?.route ?: KgiRoutes.HOME
  val snackbarHostState = remember { SnackbarHostState() }
  val coroutineScope = rememberCoroutineScope()
  val context = LocalContext.current

  val dialUnavailableMsg = stringResource(R.string.dialer_unavailable)
  val emailUnavailableMsg = stringResource(R.string.email_unavailable)

  fun showMessage(msg: String) {
    coroutineScope.launch { snackbarHostState.showSnackbar(msg) }
  }

  fun navigateTopLevel(route: String) {
    navController.navigate(route) {
      popUpTo(navController.graph.findStartDestination().id) { saveState = true }
      launchSingleTop = true
      restoreState = true
    }
  }

  fun launchDialer(phone: String) {
    val intent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:$phone"))
    try {
      context.startActivity(intent)
    } catch (_: ActivityNotFoundException) {
      showMessage(dialUnavailableMsg)
    }
  }

  fun launchEmail(email: String, subject: String) {
    val intent =
      Intent(Intent.ACTION_SENDTO).apply {
        data = Uri.parse("mailto:$email")
        putExtra(Intent.EXTRA_SUBJECT, subject)
      }
    try {
      context.startActivity(intent)
    } catch (_: ActivityNotFoundException) {
      showMessage(emailUnavailableMsg)
    }
  }

  fun launchMaps() {
    val query = Uri.encode(CampusDirectory.CAMPUS_ADDRESS)
    val intent = Intent(Intent.ACTION_VIEW, Uri.parse("geo:0,0?q=$query"))
    try {
      context.startActivity(intent)
    } catch (_: ActivityNotFoundException) {
      val webIntent =
        Intent(
          Intent.ACTION_VIEW,
          Uri.parse("https://maps.google.com/?q=$query"),
        )
      try {
        context.startActivity(webIntent)
      } catch (_: ActivityNotFoundException) {
        showMessage("Maps app is unavailable on this device.")
      }
    }
  }

  fun shareNotice(notice: NoticeItem) {
    shareText(
      context = context,
      text = "${notice.title}\n\n${notice.details}\n\n— ${notice.department}, KGI Kanpur (${notice.date})",
      onError = { showMessage("Unable to open share sheet.") },
    )
  }

  fun shareEvent(event: CampusEvent) {
    shareText(
      context = context,
      text = "${event.title}\n${event.date} · ${event.time}\nVenue: ${event.venue}\n\n${event.description}\n— KGI Kanpur",
      onError = { showMessage("Unable to open share sheet.") },
    )
  }

  val isSecondaryRoute = currentRoute == KgiRoutes.EVENTS

  BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
    val useNavigationRail = maxWidth >= 600.dp

    Scaffold(
      containerColor = MaterialTheme.colorScheme.background,
      snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
      contentWindowInsets = WindowInsets.navigationBars,
      topBar = {
        KgiTopHeader(
          title = stringResource(R.string.app_name),
          subtitle = stringResource(R.string.institution_full_name),
          showBackButton = isSecondaryRoute,
          onBackClick = { navController.popBackStack() },
        )
      },
      bottomBar = {
        if (!useNavigationRail) {
          NavigationBar(
            containerColor = MaterialTheme.colorScheme.surface,
            windowInsets = WindowInsets.navigationBars,
          ) {
            PrimaryTabs.forEach { tab ->
              val selected =
                navBackStackEntry?.destination?.hierarchy?.any { it.route == tab.route } == true
              NavigationBarItem(
                selected = selected,
                onClick = { navigateTopLevel(tab.route) },
                icon = {
                  Icon(
                    imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
                    contentDescription = stringResource(tab.labelRes),
                  )
                },
                label = { Text(text = stringResource(tab.labelRes)) },
                colors =
                  NavigationBarItemDefaults.colors(
                    selectedIconColor = MaterialTheme.colorScheme.primary,
                    selectedTextColor = MaterialTheme.colorScheme.primary,
                    indicatorColor = MaterialTheme.colorScheme.primaryContainer,
                  ),
                modifier = Modifier.testTag(tab.testTag),
              )
            }
          }
        }
      },
    ) { innerPadding ->
      Row(modifier = Modifier.fillMaxSize().padding(innerPadding)) {
        if (useNavigationRail) {
          NavigationRail(
            containerColor = MaterialTheme.colorScheme.surface,
            modifier = Modifier.fillMaxHeight(),
          ) {
            PrimaryTabs.forEach { tab ->
              val selected =
                navBackStackEntry?.destination?.hierarchy?.any { it.route == tab.route } == true
              NavigationRailItem(
                selected = selected,
                onClick = { navigateTopLevel(tab.route) },
                icon = {
                  Icon(
                    imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
                    contentDescription = stringResource(tab.labelRes),
                  )
                },
                label = { Text(text = stringResource(tab.labelRes)) },
                colors =
                  NavigationRailItemDefaults.colors(
                    selectedIconColor = MaterialTheme.colorScheme.primary,
                    selectedTextColor = MaterialTheme.colorScheme.primary,
                    indicatorColor = MaterialTheme.colorScheme.primaryContainer,
                  ),
                modifier = Modifier.testTag(tab.testTag),
              )
            }
          }
        }

        Box(
          modifier = Modifier.weight(1f).fillMaxHeight(),
          contentAlignment = Alignment.TopCenter,
        ) {
          Column(modifier = Modifier.widthIn(max = 760.dp).fillMaxSize()) {
            CampusNavHost(
              navController = navController,
              uiState = uiState,
              viewModel = viewModel,
              onNavigateTopLevel = ::navigateTopLevel,
              onNavigateToEvents = { navController.navigate(KgiRoutes.EVENTS) },
              onCallPhone = ::launchDialer,
              onSendEmail = ::launchEmail,
              onOpenMap = ::launchMaps,
            )
          }
        }
      }
    }
  }

  uiState.selectedNotice?.let { notice ->
    NoticeDetailSheet(
      notice = notice,
      onDismiss = { viewModel.onNoticeClick(null) },
      onShare = ::shareNotice,
    )
  }

  uiState.selectedCourse?.let { course ->
    CourseDetailSheet(
      course = course,
      onDismiss = { viewModel.onCourseClick(null) },
      onEnquire = {
        viewModel.onCourseClick(null)
        navigateTopLevel(KgiRoutes.CONTACT)
      },
    )
  }

  uiState.selectedEvent?.let { event ->
    EventDetailSheet(
      event = event,
      onDismiss = { viewModel.onEventClick(null) },
      onShare = ::shareEvent,
    )
  }
}

@Composable
private fun CampusNavHost(
  navController: NavHostController,
  uiState: com.example.ui.CampusUiState,
  viewModel: CampusViewModel,
  onNavigateTopLevel: (String) -> Unit,
  onNavigateToEvents: () -> Unit,
  onCallPhone: (String) -> Unit,
  onSendEmail: (String, String) -> Unit,
  onOpenMap: () -> Unit,
) {
  NavHost(
    navController = navController,
    startDestination = KgiRoutes.HOME,
    enterTransition = { fadeIn() },
    exitTransition = { fadeOut() },
  ) {
    composable(KgiRoutes.HOME) {
      HomeScreen(
        uiState = uiState,
        onNavigateToNotices = { onNavigateTopLevel(KgiRoutes.NOTICES) },
        onNavigateToCourses = { onNavigateTopLevel(KgiRoutes.COURSES) },
        onNavigateToEvents = onNavigateToEvents,
        onNavigateToContact = { onNavigateTopLevel(KgiRoutes.CONTACT) },
        onNoticeClick = { viewModel.onNoticeClick(it) },
        onEventClick = { viewModel.onEventClick(it) },
        onOpenMap = onOpenMap,
      )
    }

    composable(KgiRoutes.NOTICES) {
      NoticesScreen(
        uiState = uiState,
        onQueryChange = viewModel::onNoticeQueryChange,
        onCategorySelect = viewModel::onNoticeCategorySelect,
        onNoticeClick = { viewModel.onNoticeClick(it) },
      )
    }

    composable(KgiRoutes.COURSES) {
      CoursesScreen(
        uiState = uiState,
        onQueryChange = viewModel::onCourseQueryChange,
        onStreamSelect = viewModel::onCourseStreamSelect,
        onCourseClick = { viewModel.onCourseClick(it) },
      )
    }

    composable(KgiRoutes.EVENTS) {
      EventsScreen(
        uiState = uiState,
        onEventClick = { viewModel.onEventClick(it) },
      )
    }

    composable(KgiRoutes.CONTACT) {
      ContactScreen(
        uiState = uiState,
        onCallPhone = onCallPhone,
        onSendEmail = onSendEmail,
        onOpenMap = onOpenMap,
      )
    }
  }
}

private fun shareText(
  context: Context,
  text: String,
  onError: () -> Unit,
) {
  val sendIntent =
    Intent(Intent.ACTION_SEND).apply {
      type = "text/plain"
      putExtra(Intent.EXTRA_TEXT, text)
    }
  try {
    context.startActivity(Intent.createChooser(sendIntent, "Share via"))
  } catch (_: ActivityNotFoundException) {
    onError()
  }
}
