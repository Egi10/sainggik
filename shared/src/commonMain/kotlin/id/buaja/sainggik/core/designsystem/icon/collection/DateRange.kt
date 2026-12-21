package id.buaja.sainggik.core.designsystem.icon.collection

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import id.buaja.sainggik.core.designsystem.icon.SainggikIcon

val SainggikIcon.DateRange: ImageVector
    get() {
        if (_DateRange != null) {
            return _DateRange!!
        }
        _DateRange = ImageVector.Builder(
            name = "DateRange",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(fill = SolidColor(Color(0xFF1B1B22))) {
                moveTo(291.5f, 548.5f)
                quadTo(280f, 537f, 280f, 520f)
                reflectiveQuadToRelative(11.5f, -28.5f)
                quadTo(303f, 480f, 320f, 480f)
                reflectiveQuadToRelative(28.5f, 11.5f)
                quadTo(360f, 503f, 360f, 520f)
                reflectiveQuadToRelative(-11.5f, 28.5f)
                quadTo(337f, 560f, 320f, 560f)
                reflectiveQuadToRelative(-28.5f, -11.5f)
                close()
                moveToRelative(160f, 0f)
                quadTo(440f, 537f, 440f, 520f)
                reflectiveQuadToRelative(11.5f, -28.5f)
                quadTo(463f, 480f, 480f, 480f)
                reflectiveQuadToRelative(28.5f, 11.5f)
                quadTo(520f, 503f, 520f, 520f)
                reflectiveQuadToRelative(-11.5f, 28.5f)
                quadTo(497f, 560f, 480f, 560f)
                reflectiveQuadToRelative(-28.5f, -11.5f)
                close()
                moveToRelative(160f, 0f)
                quadTo(600f, 537f, 600f, 520f)
                reflectiveQuadToRelative(11.5f, -28.5f)
                quadTo(623f, 480f, 640f, 480f)
                reflectiveQuadToRelative(28.5f, 11.5f)
                quadTo(680f, 503f, 680f, 520f)
                reflectiveQuadToRelative(-11.5f, 28.5f)
                quadTo(657f, 560f, 640f, 560f)
                reflectiveQuadToRelative(-28.5f, -11.5f)
                close()
                moveTo(200f, 880f)
                quadToRelative(-33f, 0f, -56.5f, -23.5f)
                reflectiveQuadTo(120f, 800f)
                verticalLineToRelative(-560f)
                quadToRelative(0f, -33f, 23.5f, -56.5f)
                reflectiveQuadTo(200f, 160f)
                horizontalLineToRelative(40f)
                verticalLineToRelative(-80f)
                horizontalLineToRelative(80f)
                verticalLineToRelative(80f)
                horizontalLineToRelative(320f)
                verticalLineToRelative(-80f)
                horizontalLineToRelative(80f)
                verticalLineToRelative(80f)
                horizontalLineToRelative(40f)
                quadToRelative(33f, 0f, 56.5f, 23.5f)
                reflectiveQuadTo(840f, 240f)
                verticalLineToRelative(560f)
                quadToRelative(0f, 33f, -23.5f, 56.5f)
                reflectiveQuadTo(760f, 880f)
                horizontalLineTo(200f)
                close()
                moveToRelative(0f, -80f)
                horizontalLineToRelative(560f)
                verticalLineToRelative(-400f)
                horizontalLineTo(200f)
                verticalLineToRelative(400f)
                close()
                moveToRelative(0f, -480f)
                horizontalLineToRelative(560f)
                verticalLineToRelative(-80f)
                horizontalLineTo(200f)
                verticalLineToRelative(80f)
                close()
                moveToRelative(0f, 0f)
                verticalLineToRelative(-80f)
                verticalLineToRelative(80f)
                close()
            }
        }.build()

        return _DateRange!!
    }

@Suppress("ObjectPropertyName")
private var _DateRange: ImageVector? = null

@Preview
@Composable
private fun DateRangePreview() {
    Box(modifier = Modifier.padding(12.dp)) {
        Image(
            imageVector = SainggikIcon.DateRange,
            contentDescription = null,
        )
    }
}
