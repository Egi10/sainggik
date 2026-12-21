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

val SainggikIcon.Savings: ImageVector
    get() {
        if (_Savings != null) {
            return _Savings!!
        }
        _Savings = ImageVector.Builder(
            name = "Savings",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(fill = SolidColor(Color(0xFF1B1B22))) {
                moveTo(668.5f, 428.5f)
                quadTo(680f, 417f, 680f, 400f)
                reflectiveQuadToRelative(-11.5f, -28.5f)
                quadTo(657f, 360f, 640f, 360f)
                reflectiveQuadToRelative(-28.5f, 11.5f)
                quadTo(600f, 383f, 600f, 400f)
                reflectiveQuadToRelative(11.5f, 28.5f)
                quadTo(623f, 440f, 640f, 440f)
                reflectiveQuadToRelative(28.5f, -11.5f)
                close()
                moveTo(320f, 360f)
                horizontalLineToRelative(200f)
                verticalLineToRelative(-80f)
                horizontalLineTo(320f)
                verticalLineToRelative(80f)
                close()
                moveTo(180f, 840f)
                quadToRelative(-34f, -114f, -67f, -227.5f)
                reflectiveQuadTo(80f, 380f)
                quadToRelative(0f, -92f, 64f, -156f)
                reflectiveQuadToRelative(156f, -64f)
                horizontalLineToRelative(200f)
                quadToRelative(29f, -38f, 70.5f, -59f)
                reflectiveQuadToRelative(89.5f, -21f)
                quadToRelative(25f, 0f, 42.5f, 17.5f)
                reflectiveQuadTo(720f, 140f)
                quadToRelative(0f, 6f, -1.5f, 12f)
                reflectiveQuadToRelative(-3.5f, 11f)
                quadToRelative(-4f, 11f, -7.5f, 22.5f)
                reflectiveQuadTo(702f, 209f)
                lineToRelative(91f, 91f)
                horizontalLineToRelative(87f)
                verticalLineToRelative(279f)
                lineToRelative(-113f, 37f)
                lineToRelative(-67f, 224f)
                horizontalLineTo(480f)
                verticalLineToRelative(-80f)
                horizontalLineToRelative(-80f)
                verticalLineToRelative(80f)
                horizontalLineTo(180f)
                close()
                moveToRelative(60f, -80f)
                horizontalLineToRelative(80f)
                verticalLineToRelative(-80f)
                horizontalLineToRelative(240f)
                verticalLineToRelative(80f)
                horizontalLineToRelative(80f)
                lineToRelative(62f, -206f)
                lineToRelative(98f, -33f)
                verticalLineToRelative(-141f)
                horizontalLineToRelative(-40f)
                lineTo(620f, 240f)
                quadToRelative(0f, -20f, 2.5f, -38.5f)
                reflectiveQuadTo(630f, 164f)
                quadToRelative(-29f, 8f, -51f, 27.5f)
                reflectiveQuadTo(547f, 240f)
                horizontalLineTo(300f)
                quadToRelative(-58f, 0f, -99f, 41f)
                reflectiveQuadToRelative(-41f, 99f)
                quadToRelative(0f, 98f, 27f, 191.5f)
                reflectiveQuadTo(240f, 760f)
                close()
                moveToRelative(240f, -298f)
                close()
            }
        }.build()

        return _Savings!!
    }

@Suppress("ObjectPropertyName")
private var _Savings: ImageVector? = null

@Preview
@Composable
private fun SavingsPreview() {
    Box(modifier = Modifier.padding(12.dp)) {
        Image(
            imageVector = SainggikIcon.Savings,
            contentDescription = null,
        )
    }
}
