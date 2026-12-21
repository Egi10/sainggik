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

val SainggikIcon.SouthWest: ImageVector
    get() {
        if (_SouthWest != null) {
            return _SouthWest!!
        }
        _SouthWest = ImageVector.Builder(
            name = "SouthWest",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(fill = SolidColor(Color(0xFF1B1B22))) {
                moveTo(200f, 760f)
                verticalLineToRelative(-400f)
                horizontalLineToRelative(80f)
                verticalLineToRelative(264f)
                lineToRelative(464f, -464f)
                lineToRelative(56f, 56f)
                lineToRelative(-464f, 464f)
                horizontalLineToRelative(264f)
                verticalLineToRelative(80f)
                horizontalLineTo(200f)
                close()
            }
        }.build()

        return _SouthWest!!
    }

@Suppress("ObjectPropertyName")
private var _SouthWest: ImageVector? = null

@Preview
@Composable
private fun SouthWestPreview() {
    Box(modifier = Modifier.padding(12.dp)) {
        Image(
            imageVector = SainggikIcon.SouthWest,
            contentDescription = null,
        )
    }
}
