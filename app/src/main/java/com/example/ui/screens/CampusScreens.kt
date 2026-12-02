package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AccessTime
import androidx.compose.material.icons.outlined.Campaign
import androidx.compose.material.icons.outlined.Event
import androidx.compose.material.icons.outlined.LocationOn
import androidx.compose.material.icons.outlined.MailOutline
import androidx.compose.material.icons.outlined.Phone
import androidx.compose.material.icons.rounded.Call
import androidx.compose.material.icons.rounded.Campaign
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Email
import androidx.compose.material.icons.rounded.Event
import androidx.compose.material.icons.rounded.Map
import androidx.compose.material.icons.rounded.School
import androidx.compose.material.icons.rounded.Share
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.CampusDirectory
import com.example.data.CampusEvent
import com.example.data.CourseProgram
import com.example.data.CourseStream
import com.example.data.NoticeCategory
import com.example.data.NoticeItem
import com.example.ui.CampusUiState
import com.example.ui.components.CampusSearchBar
import com.example.ui.components.CourseCard
import com.example.ui.components.EmptyFilterState
import com.example.ui.components.EventCard
import com.example.ui.components.NoticeCard
import com.example.ui.components.QuickAccessTile
import com.example.ui.components.SectionHeaderRow
import com.example.ui.theme.KgiBlue
import com.example.ui.theme.KgiOrange

@Composable
fun HomeScreen(
  uiState: CampusUiState,
  onNavigateToNotices: () -> Unit,
  onNavigateToCourses: () -> Unit,
  onNavigateToEvents: () -> Unit,
  onNavigateToContact: () -> Unit,
  onNoticeClick: (NoticeItem) -> Unit,
  onEventClick: (CampusEvent) -> Unit,
  onOpenMap: () -> Unit,
  modifier: Modifier = Modifier,
) {
  val newNoticeCount = uiState.notices.count { it.isNew }

  LazyColumn(
    modifier = modifier.fillMaxSize().testTag("home_screen"),
    contentPadding = PaddingValues(16.dp),
    verticalArrangement = Arrangement.spacedBy(16.dp),
  ) {
    item {
      SectionHeaderRow(title = stringResource(R.string.section_quick_access))
    }

    item {
      Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
          QuickAccessTile(
            title = stringResource(R.string.nav_notices),
            badgeText = if (newNoticeCount > 0) "$newNoticeCount New" else "${uiState.notices.size}",
            icon = Icons.Rounded.Campaign,
            accentColor = KgiOrange,
            containerColor = MaterialTheme.colorScheme.secondaryContainer,
            onClick = onNavigateToNotices,
            testTag = "quick_tile_notices",
            modifier = Modifier.weight(1f),
          )
          QuickAccessTile(
            title = stringResource(R.string.nav_courses),
            badgeText = "${uiState.courses.size} Programs",
            icon = Icons.Rounded.School,
            accentColor = MaterialTheme.colorScheme.primary,
            containerColor = MaterialTheme.colorScheme.primaryContainer,
            onClick = onNavigateToCourses,
            testTag = "quick_tile_courses",
            modifier = Modifier.weight(1f),
          )
        }
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
          QuickAccessTile(
            title = stringResource(R.string.nav_events),
            badgeText = "${uiState.events.size} Upcoming",
            icon = Icons.Rounded.Event,
            accentColor = MaterialTheme.colorScheme.tertiary,
            containerColor = MaterialTheme.colorScheme.tertiaryContainer,
            onClick = onNavigateToEvents,
            testTag = "quick_tile_events",
            modifier = Modifier.weight(1f),
          )
          QuickAccessTile(
            title = stringResource(R.string.nav_contact),
            badgeText = "Helpdesk",
            icon = Icons.Rounded.Call,
            accentColor = MaterialTheme.colorScheme.primary,
            containerColor = MaterialTheme.colorScheme.primaryContainer,
            onClick = onNavigateToContact,
            testTag = "quick_tile_contact",
            modifier = Modifier.weight(1f),
          )
        }
      }
    }

    item {
      SectionHeaderRow(
        title = stringResource(R.string.section_latest_highlights),
        actionLabel = stringResource(R.string.action_view_all),
        onActionClick = onNavigateToNotices,
        actionTestTag = "home_view_all_notices",
      )
    }

    uiState.notices.firstOrNull()?.let { latestNotice ->
      item {
        NoticeCard(notice = latestNotice, onClick = { onNoticeClick(latestNotice) })
      }
    }

    uiState.events.firstOrNull()?.let { nextEvent ->
      item {
        SectionHeaderRow(
          title = stringResource(R.string.section_events),
          actionLabel = stringResource(R.string.action_view_all),
          onActionClick = onNavigateToEvents,
          actionTestTag = "home_view_all_events",
        )
      }
      item {
        EventCard(event = nextEvent, onClick = { onEventClick(nextEvent) })
      }
    }

    item {
      Card(
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = Modifier.fillMaxWidth(),
      ) {
        Column(
          modifier = Modifier.fillMaxWidth().padding(16.dp),
          verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
          Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp),
          ) {
            Icon(
              imageVector = Icons.Outlined.LocationOn,
              contentDescription = null,
              tint = KgiOrange,
            )
            Column(modifier = Modifier.weight(1f)) {
              Text(
                text = stringResource(R.string.institution_full_name),
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface,
              )
              Text(
                text = CampusDirectory.CAMPUS_SHORT_ADDRESS,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
              )
            }
          }
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
          ) {
            OutlinedButton(
              onClick = onOpenMap,
              modifier = Modifier.weight(1f).minimumInteractiveComponentSize().testTag("home_map_button"),
            ) {
              Icon(
                imageVector = Icons.Rounded.Map,
                contentDescription = null,
                modifier = Modifier.size(18.dp),
              )
              Spacer(modifier = Modifier.width(6.dp))
              Text(text = "Campus Map")
            }
            Button(
              onClick = onNavigateToContact,
              colors = ButtonDefaults.buttonColors(containerColor = KgiBlue),
              modifier =
                Modifier.weight(1f).minimumInteractiveComponentSize().testTag("home_admissions_button"),
            ) {
              Text(text = "Admissions")
            }
          }
        }
      }
    }
  }
}

@Composable
fun NoticesScreen(
  uiState: CampusUiState,
  onQueryChange: (String) -> Unit,
  onCategorySelect: (NoticeCategory) -> Unit,
  onNoticeClick: (NoticeItem) -> Unit,
  modifier: Modifier = Modifier,
) {
  val filtered = uiState.filteredNotices

  LazyColumn(
    modifier = modifier.fillMaxSize().testTag("notices_screen"),
    contentPadding = PaddingValues(16.dp),
    verticalArrangement = Arrangement.spacedBy(12.dp),
  ) {
    item {
      Text(
        text = stringResource(R.string.section_notices),
        style = MaterialTheme.typography.headlineSmall,
        color = MaterialTheme.colorScheme.onBackground,
      )
    }

    item {
      CampusSearchBar(
        query = uiState.noticeQuery,
        onQueryChange = onQueryChange,
        placeholder = stringResource(R.string.action_search_hint),
        testTag = "notices_search_input",
      )
    }

    item {
      LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        items(NoticeCategory.entries) { category ->
          val selected = uiState.selectedNoticeCategory == category
          FilterChip(
            selected = selected,
            onClick = { onCategorySelect(category) },
            label = { Text(text = category.label) },
            colors =
              FilterChipDefaults.filterChipColors(
                selectedContainerColor = MaterialTheme.colorScheme.primary,
                selectedLabelColor = Color.White,
              ),
            modifier = Modifier.testTag("notice_filter_${category.name.lowercase()}"),
          )
        }
      }
    }

    if (filtered.isEmpty()) {
      item {
        EmptyFilterState(
          onReset = {
            onQueryChange("")
            onCategorySelect(NoticeCategory.ALL)
          }
        )
      }
    } else {
      items(filtered, key = { it.id }) { notice ->
        NoticeCard(notice = notice, onClick = { onNoticeClick(notice) })
      }
    }
  }
}

@Composable
fun CoursesScreen(
  uiState: CampusUiState,
  onQueryChange: (String) -> Unit,
  onStreamSelect: (CourseStream) -> Unit,
  onCourseClick: (CourseProgram) -> Unit,
  modifier: Modifier = Modifier,
) {
  val filtered = uiState.filteredCourses

  LazyColumn(
    modifier = modifier.fillMaxSize().testTag("courses_screen"),
    contentPadding = PaddingValues(16.dp),
    verticalArrangement = Arrangement.spacedBy(12.dp),
  ) {
    item {
      Text(
        text = stringResource(R.string.section_courses),
        style = MaterialTheme.typography.headlineSmall,
        color = MaterialTheme.colorScheme.onBackground,
      )
    }

    item {
      CampusSearchBar(
        query = uiState.courseQuery,
        onQueryChange = onQueryChange,
        placeholder = "Search B.Tech, Pharmacy, MBA, BCA…",
        testTag = "courses_search_input",
      )
    }

    item {
      LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        items(CourseStream.entries) { stream ->
          val selected = uiState.selectedCourseStream == stream
          FilterChip(
            selected = selected,
            onClick = { onStreamSelect(stream) },
            label = { Text(text = stream.label) },
            colors =
              FilterChipDefaults.filterChipColors(
                selectedContainerColor = MaterialTheme.colorScheme.primary,
                selectedLabelColor = Color.White,
              ),
            modifier = Modifier.testTag("course_filter_${stream.name.lowercase()}"),
          )
        }
      }
    }

    if (filtered.isEmpty()) {
      item {
        EmptyFilterState(
          onReset = {
            onQueryChange("")
            onStreamSelect(CourseStream.ALL)
          }
        )
      }
    } else {
      items(filtered, key = { it.id }) { course ->
        CourseCard(course = course, onClick = { onCourseClick(course) })
      }
    }
  }
}

@Composable
fun EventsScreen(
  uiState: CampusUiState,
  onEventClick: (CampusEvent) -> Unit,
  modifier: Modifier = Modifier,
) {
  LazyColumn(
    modifier = modifier.fillMaxSize().testTag("events_screen"),
    contentPadding = PaddingValues(16.dp),
    verticalArrangement = Arrangement.spacedBy(12.dp),
  ) {
    item {
      Text(
        text = stringResource(R.string.section_events),
        style = MaterialTheme.typography.headlineSmall,
        color = MaterialTheme.colorScheme.onBackground,
      )
    }

    items(uiState.events, key = { it.id }) { event ->
      EventCard(event = event, onClick = { onEventClick(event) })
    }
  }
}

@Composable
fun ContactScreen(
  uiState: CampusUiState,
  onCallPhone: (String) -> Unit,
  onSendEmail: (String, String) -> Unit,
  onOpenMap: () -> Unit,
  modifier: Modifier = Modifier,
) {
  LazyColumn(
    modifier = modifier.fillMaxSize().testTag("contact_screen"),
    contentPadding = PaddingValues(16.dp),
    verticalArrangement = Arrangement.spacedBy(14.dp),
  ) {
    item {
      Text(
        text = stringResource(R.string.section_contact),
        style = MaterialTheme.typography.headlineSmall,
        color = MaterialTheme.colorScheme.onBackground,
      )
    }

    item {
      Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Button(
          onClick = { onCallPhone(CampusDirectory.MAIN_PHONE) },
          colors = ButtonDefaults.buttonColors(containerColor = KgiBlue, contentColor = Color.White),
          shape = RoundedCornerShape(14.dp),
          modifier =
            Modifier.fillMaxWidth().height(52.dp).minimumInteractiveComponentSize().testTag("call_campus_button"),
        ) {
          Icon(imageVector = Icons.Rounded.Call, contentDescription = null)
          Spacer(modifier = Modifier.width(8.dp))
          Text(
            text = "${stringResource(R.string.action_call_campus)} · ${CampusDirectory.MAIN_PHONE_DISPLAY}",
            style = MaterialTheme.typography.labelLarge,
          )
        }

        Button(
          onClick = {
            onSendEmail(
              CampusDirectory.ADMISSIONS_EMAIL,
              "Admission Enquiry — KGI Kanpur",
            )
          },
          colors =
            ButtonDefaults.buttonColors(containerColor = KgiOrange, contentColor = Color.White),
          shape = RoundedCornerShape(14.dp),
          modifier =
            Modifier.fillMaxWidth().height(52.dp).minimumInteractiveComponentSize().testTag("email_campus_button"),
        ) {
          Icon(imageVector = Icons.Rounded.Email, contentDescription = null)
          Spacer(modifier = Modifier.width(8.dp))
          Text(
            text = "${stringResource(R.string.action_email_campus)} · ${CampusDirectory.ADMISSIONS_EMAIL}",
            style = MaterialTheme.typography.labelLarge,
          )
        }
      }
    }

    item {
      Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = Modifier.fillMaxWidth(),
      ) {
        Column(
          modifier = Modifier.fillMaxWidth().padding(16.dp),
          verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
          Row(
            verticalAlignment = Alignment.Top,
            horizontalArrangement = Arrangement.spacedBy(10.dp),
          ) {
            Icon(
              imageVector = Icons.Outlined.LocationOn,
              contentDescription = null,
              tint = KgiOrange,
            )
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
              Text(
                text = stringResource(R.string.institution_full_name),
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface,
              )
              Text(
                text = CampusDirectory.CAMPUS_ADDRESS,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
              )
            }
          }

          Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp),
          ) {
            Icon(
              imageVector = Icons.Outlined.AccessTime,
              contentDescription = null,
              tint = MaterialTheme.colorScheme.primary,
            )
            Text(
              text = CampusDirectory.OFFICE_HOURS,
              style = MaterialTheme.typography.bodySmall,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
          }

          OutlinedButton(
            onClick = onOpenMap,
            modifier = Modifier.fillMaxWidth().minimumInteractiveComponentSize().testTag("open_maps_button"),
          ) {
            Icon(
              imageVector = Icons.Rounded.Map,
              contentDescription = null,
              modifier = Modifier.size(18.dp),
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(text = "Open Campus Location in Maps")
          }
        }
      }
    }

    item {
      Text(
        text = "Department Directory",
        style = MaterialTheme.typography.titleLarge,
        color = MaterialTheme.colorScheme.onBackground,
      )
    }

    items(uiState.contacts, key = { it.id }) { channel ->
      Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = Modifier.fillMaxWidth(),
      ) {
        Row(
          modifier = Modifier.fillMaxWidth().padding(16.dp),
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
          Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Text(
              text = channel.title,
              style = MaterialTheme.typography.titleMedium,
              color = MaterialTheme.colorScheme.onSurface,
            )
            Text(
              text = channel.subtitle,
              style = MaterialTheme.typography.bodySmall,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            Text(
              text = channel.email,
              style = MaterialTheme.typography.labelMedium,
              color = MaterialTheme.colorScheme.primary,
            )
          }

          IconButton(
            onClick = { onCallPhone(channel.phone) },
            modifier = Modifier.minimumInteractiveComponentSize().testTag("call_${channel.id}"),
          ) {
            Icon(
              imageVector = Icons.Outlined.Phone,
              contentDescription = "Call ${channel.title}",
              tint = MaterialTheme.colorScheme.primary,
            )
          }

          IconButton(
            onClick = { onSendEmail(channel.email, "${channel.title} Enquiry — KGI Kanpur") },
            modifier = Modifier.minimumInteractiveComponentSize().testTag("email_${channel.id}"),
          ) {
            Icon(
              imageVector = Icons.Outlined.MailOutline,
              contentDescription = "Email ${channel.title}",
              tint = KgiOrange,
            )
          }
        }
      }
    }
  }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NoticeDetailSheet(
  notice: NoticeItem,
  onDismiss: () -> Unit,
  onShare: (NoticeItem) -> Unit,
) {
  ModalBottomSheet(onDismissRequest = onDismiss) {
    Column(
      modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 8.dp),
      verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
      Row(
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically,
      ) {
        if (notice.isNew) {
          Surface(shape = RoundedCornerShape(99.dp), color = KgiOrange) {
            Text(
              text = stringResource(R.string.badge_new),
              style = MaterialTheme.typography.labelSmall,
              color = Color.White,
              modifier = Modifier.padding(horizontal = 9.dp, vertical = 3.dp),
            )
          }
        }
        Text(
          text = "${notice.category.label} · ${notice.date}",
          style = MaterialTheme.typography.labelMedium,
          color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
      }

      Text(
        text = notice.title,
        style = MaterialTheme.typography.headlineSmall,
        color = MaterialTheme.colorScheme.onSurface,
      )

      Text(
        text = "Issued by ${notice.department}",
        style = MaterialTheme.typography.labelLarge,
        color = MaterialTheme.colorScheme.primary,
      )

      HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)

      Text(
        text = notice.details,
        style = MaterialTheme.typography.bodyLarge,
        color = MaterialTheme.colorScheme.onSurface,
      )

      Row(
        modifier = Modifier.fillMaxWidth().padding(top = 8.dp, bottom = 16.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
      ) {
        OutlinedButton(
          onClick = { onShare(notice) },
          modifier = Modifier.weight(1f).minimumInteractiveComponentSize().testTag("share_notice_button"),
        ) {
          Icon(
            imageVector = Icons.Rounded.Share,
            contentDescription = null,
            modifier = Modifier.size(18.dp),
          )
          Spacer(modifier = Modifier.width(6.dp))
          Text(text = stringResource(R.string.action_share))
        }
        Button(
          onClick = onDismiss,
          modifier = Modifier.weight(1f).minimumInteractiveComponentSize().testTag("close_notice_button"),
        ) {
          Text(text = stringResource(R.string.action_close))
        }
      }
    }
  }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CourseDetailSheet(
  course: CourseProgram,
  onDismiss: () -> Unit,
  onEnquire: () -> Unit,
) {
  ModalBottomSheet(onDismissRequest = onDismiss) {
    Column(
      modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 8.dp),
      verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
      Row(
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically,
      ) {
        Surface(shape = RoundedCornerShape(99.dp), color = MaterialTheme.colorScheme.primary) {
          Text(
            text = course.code,
            style = MaterialTheme.typography.labelMedium,
            color = Color.White,
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
          )
        }
        Text(
          text = "${course.stream.label} · ${course.duration}",
          style = MaterialTheme.typography.labelMedium,
          color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
      }

      Text(
        text = course.name,
        style = MaterialTheme.typography.headlineSmall,
        color = MaterialTheme.colorScheme.onSurface,
      )

      Text(
        text = course.affiliation,
        style = MaterialTheme.typography.bodyMedium,
        color = MaterialTheme.colorScheme.primary,
        fontWeight = FontWeight.Medium,
      )

      HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)

      Text(
        text = "Eligibility",
        style = MaterialTheme.typography.titleSmall,
        color = MaterialTheme.colorScheme.onSurface,
      )
      Text(
        text = course.eligibility,
        style = MaterialTheme.typography.bodyMedium,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
      )

      Text(
        text = "Specializations & Highlights",
        style = MaterialTheme.typography.titleSmall,
        color = MaterialTheme.colorScheme.onSurface,
      )
      Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
        course.highlights.forEach { item ->
          Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp),
          ) {
            Icon(
              imageVector = Icons.Rounded.CheckCircle,
              contentDescription = null,
              tint = KgiOrange,
              modifier = Modifier.size(18.dp),
            )
            Text(
              text = item,
              style = MaterialTheme.typography.bodyMedium,
              color = MaterialTheme.colorScheme.onSurface,
            )
          }
        }
      }

      Row(
        modifier = Modifier.fillMaxWidth().padding(top = 8.dp, bottom = 16.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
      ) {
        OutlinedButton(
          onClick = onDismiss,
          modifier = Modifier.weight(1f).minimumInteractiveComponentSize(),
        ) {
          Text(text = stringResource(R.string.action_close))
        }
        Button(
          onClick = onEnquire,
          colors = ButtonDefaults.buttonColors(containerColor = KgiOrange, contentColor = Color.White),
          modifier = Modifier.weight(1f).minimumInteractiveComponentSize().testTag("course_enquire_button"),
        ) {
          Text(text = "Enquire Now")
        }
      }
    }
  }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EventDetailSheet(
  event: CampusEvent,
  onDismiss: () -> Unit,
  onShare: (CampusEvent) -> Unit,
) {
  ModalBottomSheet(onDismissRequest = onDismiss) {
    Column(
      modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 8.dp),
      verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
      Row(
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically,
      ) {
        Icon(
          imageVector = Icons.Outlined.Event,
          contentDescription = null,
          tint = KgiOrange,
        )
        Text(
          text = "${event.date} · ${event.time}",
          style = MaterialTheme.typography.labelLarge,
          color = MaterialTheme.colorScheme.primary,
        )
      }

      Text(
        text = event.title,
        style = MaterialTheme.typography.headlineSmall,
        color = MaterialTheme.colorScheme.onSurface,
      )

      Text(
        text = "${event.venue} · ${event.organizer}",
        style = MaterialTheme.typography.bodyMedium,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
      )

      HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)

      Text(
        text = event.description,
        style = MaterialTheme.typography.bodyLarge,
        color = MaterialTheme.colorScheme.onSurface,
      )

      Row(
        modifier = Modifier.fillMaxWidth().padding(top = 8.dp, bottom = 16.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
      ) {
        OutlinedButton(
          onClick = { onShare(event) },
          modifier = Modifier.weight(1f).minimumInteractiveComponentSize(),
        ) {
          Icon(
            imageVector = Icons.Rounded.Share,
            contentDescription = null,
            modifier = Modifier.size(18.dp),
          )
          Spacer(modifier = Modifier.width(6.dp))
          Text(text = stringResource(R.string.action_share))
        }
        Button(
          onClick = onDismiss,
          modifier = Modifier.weight(1f).minimumInteractiveComponentSize(),
        ) {
          Text(text = stringResource(R.string.action_close))
        }
      }
    }
  }
}
