package id.buaja.sainggik.core.designsystem.icon.collection

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp
import id.buaja.sainggik.core.designsystem.icon.SainggikIcon

val SainggikIcon.Home: ImageVector
    get() {
        if (_Home != null) {
            return _Home!!
        }
        _Home = ImageVector.Builder(
            name = "Home",
            defaultWidth = 18.dp,
            defaultHeight = 18.dp,
            viewportWidth = 18f,
            viewportHeight = 18f
        ).apply {
            path(fill = SolidColor(Color(0xFF464553))) {
                moveTo(4.725f, 14.025f)
                horizontalLineTo(6.319f)
                verticalLineTo(9.319f)
                horizontalLineTo(11.681f)
                verticalLineTo(14.025f)
                horizontalLineTo(13.275f)
                verticalLineTo(7.613f)
                lineTo(9f, 4.406f)
                lineTo(4.725f, 7.613f)
                verticalLineTo(14.025f)
                close()
                moveTo(2.362f, 16.388f)
                verticalLineTo(6.431f)
                lineTo(9f, 1.444f)
                lineTo(15.637f, 6.425f)
                verticalLineTo(16.388f)
                horizontalLineTo(9.6f)
                verticalLineTo(11.4f)
                horizontalLineTo(8.4f)
                verticalLineTo(16.388f)
                horizontalLineTo(2.362f)
                close()
            }
        }.build()

        return _Home!!
    }

@Suppress("ObjectPropertyName")
private var _Home: ImageVector? = null
