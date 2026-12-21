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

val SainggikIcon.Warning: ImageVector
    get() {
        if (_Warning != null) {
            return _Warning!!
        }
        _Warning = ImageVector.Builder(
            name = "Warning",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(fill = SolidColor(Color(0xFF1B1B22))) {
                moveTo(40f, 840f)
                lineToRelative(440f, -760f)
                lineToRelative(440f, 760f)
                horizontalLineTo(40f)
                close()
                moveToRelative(138f, -80f)
                horizontalLineToRelative(604f)
                lineTo(480f, 240f)
                lineTo(178f, 760f)
                close()
                moveToRelative(330.5f, -51.5f)
                quadTo(520f, 697f, 520f, 680f)
                reflectiveQuadToRelative(-11.5f, -28.5f)
                quadTo(497f, 640f, 480f, 640f)
                reflectiveQuadToRelative(-28.5f, 11.5f)
                quadTo(440f, 663f, 440f, 680f)
                reflectiveQuadToRelative(11.5f, 28.5f)
                quadTo(463f, 720f, 480f, 720f)
                reflectiveQuadToRelative(28.5f, -11.5f)
                close()
                moveTo(440f, 600f)
                horizontalLineToRelative(80f)
                verticalLineToRelative(-200f)
                horizontalLineToRelative(-80f)
                verticalLineToRelative(200f)
                close()
                moveToRelative(40f, -100f)
                close()
            }
        }.build()

        return _Warning!!
    }

@Suppress("ObjectPropertyName")
private var _Warning: ImageVector? = null

@Preview
@Composable
private fun WarningPreview() {
    Box(modifier = Modifier.padding(12.dp)) {
        Image(
            imageVector = SainggikIcon.Warning,
            contentDescription = null,
        )
    }
}
