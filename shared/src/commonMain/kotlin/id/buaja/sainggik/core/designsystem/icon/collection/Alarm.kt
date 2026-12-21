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

val SainggikIcon.Alarm: ImageVector
    get() {
        if (_Alarm != null) {
            return _Alarm!!
        }
        _Alarm = ImageVector.Builder(
            name = "Alarm",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(fill = SolidColor(Color(0xFF1B1B22))) {
                moveTo(339.5f, 851.5f)
                quadToRelative(-65.5f, -28.5f, -114f, -77f)
                reflectiveQuadToRelative(-77f, -114f)
                quadTo(120f, 595f, 120f, 520f)
                reflectiveQuadToRelative(28.5f, -140.5f)
                quadToRelative(28.5f, -65.5f, 77f, -114f)
                reflectiveQuadToRelative(114f, -77f)
                quadTo(405f, 160f, 480f, 160f)
                reflectiveQuadToRelative(140.5f, 28.5f)
                quadToRelative(65.5f, 28.5f, 114f, 77f)
                reflectiveQuadToRelative(77f, 114f)
                quadTo(840f, 445f, 840f, 520f)
                reflectiveQuadToRelative(-28.5f, 140.5f)
                quadToRelative(-28.5f, 65.5f, -77f, 114f)
                reflectiveQuadToRelative(-114f, 77f)
                quadTo(555f, 880f, 480f, 880f)
                reflectiveQuadToRelative(-140.5f, -28.5f)
                close()
                moveTo(480f, 520f)
                close()
                moveToRelative(112f, 168f)
                lineToRelative(56f, -56f)
                lineToRelative(-128f, -128f)
                verticalLineToRelative(-184f)
                horizontalLineToRelative(-80f)
                verticalLineToRelative(216f)
                lineToRelative(152f, 152f)
                close()
                moveTo(224f, 94f)
                lineToRelative(56f, 56f)
                lineToRelative(-170f, 170f)
                lineToRelative(-56f, -56f)
                lineToRelative(170f, -170f)
                close()
                moveToRelative(512f, 0f)
                lineToRelative(170f, 170f)
                lineToRelative(-56f, 56f)
                lineToRelative(-170f, -170f)
                lineToRelative(56f, -56f)
                close()
                moveTo(480f, 800f)
                quadToRelative(117f, 0f, 198.5f, -81.5f)
                reflectiveQuadTo(760f, 520f)
                quadToRelative(0f, -117f, -81.5f, -198.5f)
                reflectiveQuadTo(480f, 240f)
                quadToRelative(-117f, 0f, -198.5f, 81.5f)
                reflectiveQuadTo(200f, 520f)
                quadToRelative(0f, 117f, 81.5f, 198.5f)
                reflectiveQuadTo(480f, 800f)
                close()
            }
        }.build()

        return _Alarm!!
    }

@Suppress("ObjectPropertyName")
private var _Alarm: ImageVector? = null

@Preview
@Composable
private fun AlarmPreview() {
    Box(modifier = Modifier.padding(12.dp)) {
        Image(
            imageVector = SainggikIcon.Alarm,
            contentDescription = null,
        )
    }
}
