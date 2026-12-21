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

val SainggikIcon.CardGiftcard: ImageVector
    get() {
        if (_CardGiftcard != null) {
            return _CardGiftcard!!
        }
        _CardGiftcard = ImageVector.Builder(
            name = "CardGiftcard",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(fill = SolidColor(Color(0xFF1B1B22))) {
                moveTo(160f, 680f)
                verticalLineToRelative(80f)
                horizontalLineToRelative(640f)
                verticalLineToRelative(-80f)
                horizontalLineTo(160f)
                close()
                moveToRelative(0f, -440f)
                horizontalLineToRelative(88f)
                quadToRelative(-5f, -9f, -6.5f, -19f)
                reflectiveQuadToRelative(-1.5f, -21f)
                quadToRelative(0f, -50f, 35f, -85f)
                reflectiveQuadToRelative(85f, -35f)
                quadToRelative(30f, 0f, 55.5f, 15.5f)
                reflectiveQuadTo(460f, 134f)
                lineToRelative(20f, 26f)
                lineToRelative(20f, -26f)
                quadToRelative(18f, -24f, 44f, -39f)
                reflectiveQuadToRelative(56f, -15f)
                quadToRelative(50f, 0f, 85f, 35f)
                reflectiveQuadToRelative(35f, 85f)
                quadToRelative(0f, 11f, -1.5f, 21f)
                reflectiveQuadToRelative(-6.5f, 19f)
                horizontalLineToRelative(88f)
                quadToRelative(33f, 0f, 56.5f, 23.5f)
                reflectiveQuadTo(880f, 320f)
                verticalLineToRelative(440f)
                quadToRelative(0f, 33f, -23.5f, 56.5f)
                reflectiveQuadTo(800f, 840f)
                horizontalLineTo(160f)
                quadToRelative(-33f, 0f, -56.5f, -23.5f)
                reflectiveQuadTo(80f, 760f)
                verticalLineToRelative(-440f)
                quadToRelative(0f, -33f, 23.5f, -56.5f)
                reflectiveQuadTo(160f, 240f)
                close()
                moveToRelative(0f, 320f)
                horizontalLineToRelative(640f)
                verticalLineToRelative(-240f)
                horizontalLineTo(596f)
                lineToRelative(84f, 114f)
                lineToRelative(-64f, 46f)
                lineToRelative(-136f, -184f)
                lineToRelative(-136f, 184f)
                lineToRelative(-64f, -46f)
                lineToRelative(82f, -114f)
                horizontalLineTo(160f)
                verticalLineToRelative(240f)
                close()
                moveToRelative(228.5f, -331.5f)
                quadTo(400f, 217f, 400f, 200f)
                reflectiveQuadToRelative(-11.5f, -28.5f)
                quadTo(377f, 160f, 360f, 160f)
                reflectiveQuadToRelative(-28.5f, 11.5f)
                quadTo(320f, 183f, 320f, 200f)
                reflectiveQuadToRelative(11.5f, 28.5f)
                quadTo(343f, 240f, 360f, 240f)
                reflectiveQuadToRelative(28.5f, -11.5f)
                close()
                moveTo(600f, 240f)
                quadToRelative(17f, 0f, 28.5f, -11.5f)
                reflectiveQuadTo(640f, 200f)
                quadToRelative(0f, -17f, -11.5f, -28.5f)
                reflectiveQuadTo(600f, 160f)
                quadToRelative(-17f, 0f, -28.5f, 11.5f)
                reflectiveQuadTo(560f, 200f)
                quadToRelative(0f, 17f, 11.5f, 28.5f)
                reflectiveQuadTo(600f, 240f)
                close()
            }
        }.build()

        return _CardGiftcard!!
    }

@Suppress("ObjectPropertyName")
private var _CardGiftcard: ImageVector? = null

@Preview
@Composable
private fun CardGiftcardPreview() {
    Box(modifier = Modifier.padding(12.dp)) {
        Image(
            imageVector = SainggikIcon.CardGiftcard,
            contentDescription = null,
        )
    }
}
