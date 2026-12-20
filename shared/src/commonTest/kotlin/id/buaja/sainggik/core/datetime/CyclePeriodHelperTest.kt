package id.buaja.sainggik.core.datetime

import kotlinx.datetime.LocalDate
import kotlin.test.Test
import kotlin.test.assertEquals

class CyclePeriodHelperTest {
    @Test
    fun `getCyclePeriod returns cycle starting on payday of reference month`() {
        val referenceDate = LocalDate(year = 2026, month = 12, day = 20)

        val cycle = DateTimeHelper.getCyclePeriod(
            payday = 26,
            referenceDate = referenceDate,
        )

        assertEquals(LocalDate(year = 2026, month = 12, day = 26), cycle.startDate)
        assertEquals(LocalDate(year = 2027, month = 1, day = 25), cycle.endDate)
        assertEquals("26 Des 2026 – 25 Jan 2027", cycle.formatLabel())
    }

    @Test
    fun `getActiveCyclePeriod when reference date before payday starts from previous month`() {
        val referenceDate = LocalDate(year = 2026, month = 12, day = 20)

        val cycle = DateTimeHelper.getActiveCyclePeriod(
            payday = 26,
            referenceDate = referenceDate,
        )

        assertEquals(LocalDate(year = 2026, month = 11, day = 26), cycle.startDate)
        assertEquals(LocalDate(year = 2026, month = 12, day = 25), cycle.endDate)
    }

    @Test
    fun `getActiveCyclePeriod when reference date on or after payday starts from current month`() {
        val referenceDate = LocalDate(year = 2026, month = 12, day = 26)

        val cycle = DateTimeHelper.getActiveCyclePeriod(
            payday = 26,
            referenceDate = referenceDate,
        )

        assertEquals(LocalDate(year = 2026, month = 12, day = 26), cycle.startDate)
        assertEquals(LocalDate(year = 2027, month = 1, day = 25), cycle.endDate)
    }

    @Test
    fun `getActiveCyclePeriod with payday 1 covers full calendar month`() {
        val referenceDate = LocalDate(year = 2026, month = 12, day = 20)

        val cycle = DateTimeHelper.getActiveCyclePeriod(
            payday = 1,
            referenceDate = referenceDate,
        )

        assertEquals(LocalDate(year = 2026, month = 12, day = 1), cycle.startDate)
        assertEquals(LocalDate(year = 2026, month = 12, day = 31), cycle.endDate)
    }
}
