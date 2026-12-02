package com.example

import com.example.data.CourseStream
import com.example.data.NoticeCategory
import com.example.ui.CampusViewModel
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class ExampleUnitTest {
  @Test
  fun `filter notices by category and query`() {
    val viewModel = CampusViewModel()
    viewModel.onNoticeCategorySelect(NoticeCategory.EXAMS)
    assertTrue(viewModel.uiState.value.filteredNotices.isNotEmpty())
    assertTrue(viewModel.uiState.value.filteredNotices.all { it.category == NoticeCategory.EXAMS })

    viewModel.onNoticeCategorySelect(NoticeCategory.ALL)
    viewModel.onNoticeQueryChange("Library")
    assertEquals(1, viewModel.uiState.value.filteredNotices.size)
  }

  @Test
  fun `filter courses by stream and query`() {
    val viewModel = CampusViewModel()
    viewModel.onCourseStreamSelect(CourseStream.PHARMACY)
    assertTrue(viewModel.uiState.value.filteredCourses.isNotEmpty())
    assertTrue(viewModel.uiState.value.filteredCourses.all { it.stream == CourseStream.PHARMACY })

    viewModel.onCourseStreamSelect(CourseStream.ALL)
    viewModel.onCourseQueryChange("B.Tech")
    assertEquals(1, viewModel.uiState.value.filteredCourses.size)
  }
}
