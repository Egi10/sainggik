package id.buaja.sainggik.core.designsystem.icon.collection

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp
import id.buaja.sainggik.core.designsystem.icon.SainggikIcon

val SainggikIcon.Activity: ImageVector
    get() {
        if (_Activity != null) {
            return _Activity!!
        }
        _Activity = ImageVector.Builder(
            name = "Activity",
            defaultWidth = 18.dp,
            defaultHeight = 18.dp,
            viewportWidth = 18f,
            viewportHeight = 18f
        ).apply {
            path(fill = SolidColor(Color(0xFF464553))) {
                moveTo(5.231f, 15.637f)
                lineTo(0.863f, 11.288f)
                lineTo(5.231f, 6.938f)
                lineTo(6.881f, 8.606f)
                lineTo(5.381f, 10.106f)
                horizontalLineTo(9.788f)
                verticalLineTo(12.469f)
                horizontalLineTo(5.381f)
                lineTo(6.881f, 13.969f)
                lineTo(5.231f, 15.637f)
                close()
                moveTo(12.769f, 11.063f)
                lineTo(11.119f, 9.394f)
                lineTo(12.619f, 7.894f)
                horizontalLineTo(8.212f)
                verticalLineTo(5.531f)
                horizontalLineTo(12.619f)
                lineTo(11.119f, 4.031f)
                lineTo(12.769f, 2.362f)
                lineTo(17.138f, 6.713f)
                lineTo(12.769f, 11.063f)
                close()
            }
        }.build()

        return _Activity!!
    }

@Suppress("ObjectPropertyName")
private var _Activity: ImageVector? = null
