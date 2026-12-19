package com.example

import com.example.data.content.CurriculumContent
import com.example.data.content.GlossaryAndFaqContent
import com.example.data.content.LabsAndGamesContent
import com.example.data.content.QuestionBank
import com.example.data.model.DifficultyLevel
import com.example.data.model.QuestionType
import com.example.utils.PersianUtils
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class HardwareLabAuditTest {

    @Test
    fun curriculumContainsExactConfirmedChaptersAndLessons() {
        assertEquals(2, CurriculumContent.chapters.size)
        val mb = CurriculumContent.getLessonsByChapter(1)
        val cpu = CurriculumContent.getLessonsByChapter(2)
        assertEquals(6, mb.size)
        assertEquals(5, cpu.size)
        // Unique lesson IDs
        val allIds = CurriculumContent.lessons.map { it.id }
        assertEquals(allIds.size, allIds.toSet().size)
        // Every lesson has non-empty Persian exercise & review questions
        CurriculumContent.lessons.forEach { lesson ->
            assertTrue(lesson.definition.isNotBlank())
            assertTrue(lesson.summary.isNotBlank())
            assertTrue(lesson.exercise.options.size == 4)
            assertTrue(lesson.exercise.correctIndex in 0..3)
            assertTrue(lesson.reviewQuestions.isNotEmpty())
        }
    }

    @Test
    fun questionBankHasNoDuplicatesAndValidIndexes() {
        val qs = QuestionBank.allQuestions
        assertEquals(qs.size, qs.map { it.id }.toSet().size)
        assertEquals(qs.size, qs.map { it.question.trim() }.toSet().size)

        val mcq = QuestionBank.getQuestions("جامع", null, QuestionType.MCQ)
        val tf = QuestionBank.getQuestions("جامع", null, QuestionType.TRUE_FALSE)
        val desc = QuestionBank.getQuestions("جامع", null, QuestionType.DESCRIPTIVE)
        assertTrue(mcq.size >= 25)
        assertTrue(tf.size >= 10)
        assertTrue(desc.size >= 8)

        mcq.forEach {
            assertEquals(4, it.options.size)
            assertTrue(it.correctIndex in 0..3)
            assertTrue(it.explanation.isNotBlank())
        }
        tf.forEach {
            assertTrue(it.correctIndex in 0..1)
        }
        desc.forEach {
            assertTrue(it.modelAnswer.isNotBlank())
            assertTrue(it.rubricCriteria.isNotEmpty())
        }
        val advCpu = QuestionBank.getQuestions("پردازنده", DifficultyLevel.ADVANCED, QuestionType.MCQ)
        assertTrue(advCpu.isNotEmpty())
    }

    @Test
    fun offlineGlossaryAndFaqSearchWorkAccurately() {
        assertTrue(GlossaryAndFaqContent.glossaryEntries.size >= 30)
        val foundRam = GlossaryAndFaqContent.searchOfflineFaq("چگونه رم دوکاناله نصب کنیم؟")
        assertTrue(foundRam.isNotEmpty())
        assertTrue(foundRam.first().answer.contains("A2"))

        val notFound = GlossaryAndFaqContent.searchOfflineFaq("xyznonexistent123")
        assertTrue(notFound.isEmpty())
    }

    @Test
    fun motherboardHotspotsAnd3DLabAreValid() {
        assertEquals(6, LabsAndGamesContent.motherboardHotspots.size)
        LabsAndGamesContent.motherboardHotspots.forEach { hs ->
            assertTrue(hs.left in 0f..1f && hs.right in 0f..1f && hs.left < hs.right)
            assertTrue(hs.top in 0f..1f && hs.bottom in 0f..1f && hs.top < hs.bottom)
        }
        assertEquals(9, LabsAndGamesContent.labComponents3D.size)
        assertEquals(6, LabsAndGamesContent.troubleshootingScenarios.size)
        assertEquals(8, LabsAndGamesContent.achievements.size)
    }

    @Test
    fun persianUtilitiesFormatCorrectly() {
        assertEquals("۱۲۳۴۵", PersianUtils.toPersianDigits("12345"))
        assertEquals("۸۵٪", PersianUtils.formatPercent(85))
        val code = PersianUtils.generateCertificateCode(3)
        assertTrue(code.startsWith("HL-"))
        assertFalse(code.contains(" "))
        assertEquals(2, PersianUtils.levelFromXp(300))
    }
}
