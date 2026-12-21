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

val SainggikIcon.NorthEast: ImageVector
    get() {
        if (_NorthEast != null) {
            return _NorthEast!!
        }
        _NorthEast = ImageVector.Builder(
            name = "NorthEast",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(fill = SolidColor(Color(0xFF1B1B22))) {
                moveTo(216f, 800f)
                lineToRelative(-56f, -56f)
                lineToRelative(464f, -464f)
                horizontalLineTo(360f)
                verticalLineToRelative(-80f)
                horizontalLineToRelative(400f)
                verticalLineToRelative(400f)
                horizontalLineToRelative(-80f)
                verticalLineToRelative(-264f)
                lineTo(216f, 800f)
                close()
            }
        }.build()

        return _NorthEast!!
    }

@Suppress("ObjectPropertyName")
private var _NorthEast: ImageVector? = null

@Preview
@Composable
private fun NorthEastPreview() {
    Box(modifier = Modifier.padding(12.dp)) {
        Image(
            imageVector = SainggikIcon.NorthEast,
            contentDescription = null,
        )
    }
}
