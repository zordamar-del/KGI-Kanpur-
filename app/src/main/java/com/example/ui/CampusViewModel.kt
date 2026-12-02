package com.example.ui

import androidx.lifecycle.ViewModel
import com.example.data.CampusDirectory
import com.example.data.CampusEvent
import com.example.data.ContactChannel
import com.example.data.CourseProgram
import com.example.data.CourseStream
import com.example.data.NoticeCategory
import com.example.data.NoticeItem
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class CampusUiState(
  val noticeQuery: String = "",
  val selectedNoticeCategory: NoticeCategory = NoticeCategory.ALL,
  val notices: List<NoticeItem> = CampusDirectory.notices,
  val selectedNotice: NoticeItem? = null,
  val courseQuery: String = "",
  val selectedCourseStream: CourseStream = CourseStream.ALL,
  val courses: List<CourseProgram> = CampusDirectory.courses,
  val selectedCourse: CourseProgram? = null,
  val events: List<CampusEvent> = CampusDirectory.events,
  val selectedEvent: CampusEvent? = null,
  val contacts: List<ContactChannel> = CampusDirectory.contacts,
) {
  val filteredNotices: List<NoticeItem>
    get() =
      notices.filter { item ->
        val matchesCategory =
          selectedNoticeCategory == NoticeCategory.ALL || item.category == selectedNoticeCategory
        val q = noticeQuery.trim()
        val matchesQuery =
          q.isEmpty() ||
            item.title.contains(q, ignoreCase = true) ||
            item.summary.contains(q, ignoreCase = true) ||
            item.department.contains(q, ignoreCase = true)
        matchesCategory && matchesQuery
      }

  val filteredCourses: List<CourseProgram>
    get() =
      courses.filter { course ->
        val matchesStream =
          selectedCourseStream == CourseStream.ALL || course.stream == selectedCourseStream
        val q = courseQuery.trim()
        val matchesQuery =
          q.isEmpty() ||
            course.name.contains(q, ignoreCase = true) ||
            course.code.contains(q, ignoreCase = true) ||
            course.highlights.any { it.contains(q, ignoreCase = true) }
        matchesStream && matchesQuery
      }
}

class CampusViewModel : ViewModel() {
  private val _uiState = MutableStateFlow(CampusUiState())
  val uiState: StateFlow<CampusUiState> = _uiState.asStateFlow()

  fun onNoticeQueryChange(query: String) {
    _uiState.update { it.copy(noticeQuery = query) }
  }

  fun onNoticeCategorySelect(category: NoticeCategory) {
    _uiState.update { it.copy(selectedNoticeCategory = category) }
  }

  fun onNoticeClick(notice: NoticeItem?) {
    _uiState.update { it.copy(selectedNotice = notice) }
  }

  fun onCourseQueryChange(query: String) {
    _uiState.update { it.copy(courseQuery = query) }
  }

  fun onCourseStreamSelect(stream: CourseStream) {
    _uiState.update { it.copy(selectedCourseStream = stream) }
  }

  fun onCourseClick(course: CourseProgram?) {
    _uiState.update { it.copy(selectedCourse = course) }
  }

  fun onEventClick(event: CampusEvent?) {
    _uiState.update { it.copy(selectedEvent = event) }
  }
}
