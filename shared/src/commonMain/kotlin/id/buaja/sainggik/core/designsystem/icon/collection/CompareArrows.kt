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

val SainggikIcon.CompareArrows: ImageVector
    get() {
        if (_CompareArrows != null) {
            return _CompareArrows!!
        }
        _CompareArrows = ImageVector.Builder(
            name = "CompareArrows",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(fill = SolidColor(Color(0xFF1B1B22))) {
                moveTo(320f, 800f)
                lineToRelative(-56f, -57f)
                lineToRelative(103f, -103f)
                horizontalLineTo(80f)
                verticalLineToRelative(-80f)
                horizontalLineToRelative(287f)
                lineTo(264f, 457f)
                lineToRelative(56f, -57f)
                lineToRelative(200f, 200f)
                lineToRelative(-200f, 200f)
                close()
                moveToRelative(320f, -240f)
                lineTo(440f, 360f)
                lineToRelative(200f, -200f)
                lineToRelative(56f, 57f)
                lineToRelative(-103f, 103f)
                horizontalLineToRelative(287f)
                verticalLineToRelative(80f)
                horizontalLineTo(593f)
                lineToRelative(103f, 103f)
                lineToRelative(-56f, 57f)
                close()
            }
        }.build()

        return _CompareArrows!!
    }

@Suppress("ObjectPropertyName")
private var _CompareArrows: ImageVector? = null

@Preview
@Composable
private fun CompareArrowsPreview() {
    Box(modifier = Modifier.padding(12.dp)) {
        Image(
            imageVector = SainggikIcon.CompareArrows,
            contentDescription = null,
        )
    }
}
