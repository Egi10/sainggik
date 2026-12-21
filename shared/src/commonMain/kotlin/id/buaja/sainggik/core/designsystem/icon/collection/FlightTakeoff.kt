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

val SainggikIcon.FlightTakeoff: ImageVector
    get() {
        if (_FlightTakeoff != null) {
            return _FlightTakeoff!!
        }
        _FlightTakeoff = ImageVector.Builder(
            name = "FlightTakeoff",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(fill = SolidColor(Color(0xFF1B1B22))) {
                moveTo(120f, 840f)
                verticalLineToRelative(-80f)
                horizontalLineToRelative(720f)
                verticalLineToRelative(80f)
                horizontalLineTo(120f)
                close()
                moveToRelative(70f, -200f)
                lineTo(40f, 390f)
                lineToRelative(96f, -26f)
                lineToRelative(112f, 94f)
                lineToRelative(140f, -37f)
                lineToRelative(-207f, -276f)
                lineToRelative(116f, -31f)
                lineToRelative(299f, 251f)
                lineToRelative(170f, -46f)
                quadToRelative(32f, -9f, 60.5f, 7.5f)
                reflectiveQuadTo(864f, 375f)
                quadToRelative(9f, 32f, -7.5f, 60.5f)
                reflectiveQuadTo(808f, 473f)
                lineTo(190f, 640f)
                close()
            }
        }.build()

        return _FlightTakeoff!!
    }

@Suppress("ObjectPropertyName")
private var _FlightTakeoff: ImageVector? = null

@Preview
@Composable
private fun FlightTakeoffPreview() {
    Box(modifier = Modifier.padding(12.dp)) {
        Image(
            imageVector = SainggikIcon.FlightTakeoff,
            contentDescription = null,
        )
    }
}
