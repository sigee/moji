package hu.sigee.moji.ui.components

import androidx.compose.runtime.saveable.Saver
import androidx.compose.runtime.saveable.SaverScope
import hu.sigee.moji.core.Point
import hu.sigee.moji.core.Stroke
import org.junit.Assert.assertEquals
import org.junit.Test

class StrokesSaverTest {
    private val scope = SaverScope { true }

    private fun <T : Any, S : Any> Saver<T, S>.roundTrip(value: T): T? = restore(with(this) { scope.save(value) }!!)

    private val a: Stroke = listOf(Point(1f, 2f), Point(3.5f, 4.25f), Point(108f, 0f))
    private val b: Stroke = listOf(Point(50f, 60f))

    @Test
    fun `drawn strokes survive saving`() {
        assertEquals(listOf(a, b), StrokesSaver.roundTrip(listOf(a, b)))
        assertEquals(emptyList<Stroke>(), StrokesSaver.roundTrip(emptyList()))
    }

    @Test
    fun `every kana of a word keeps its own drawing`() {
        val drawings = listOf(listOf(a), emptyList(), listOf(b, a))
        assertEquals(drawings, DrawingsSaver.roundTrip(drawings))
    }
}
