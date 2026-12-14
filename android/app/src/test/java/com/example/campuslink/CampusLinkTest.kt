package com.example.campuslink

import org.junit.Assert.assertEquals
import org.junit.Test

class CampusLinkTest {

      @Test
      fun pendingTasksComeFirst_thenEarliestDueDate() {
          val a = Task(1, "A", "X", dueDate = 300, done = false)
          val b = Task(2, "B", "X", dueDate = 100, done = true)
          val c = Task(3, "C", "X", dueDate = 200, done = false)

          val sorted = listOf(a, b, c).sortedForDisplay()

          assertEquals(listOf(3L, 1L, 2L), sorted.map { it.id })
      }

      @Test
      fun csvField_doublesEmbeddedQuotes() {
          val result = TaskExporter.csvField("say \"hi\"")
          assertEquals("\"say \"\"hi\"\"\"", result)
      }

      @Test
      fun csvField_keepsCommasInsideQuotes() {
          assertEquals("\"Data, Structures\"", TaskExporter.csvField("Data, Structures"))
      }
}
