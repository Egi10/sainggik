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

val SainggikIcon.SyncProblem: ImageVector
    get() {
        if (_SyncProblem != null) {
            return _SyncProblem!!
        }
        _SyncProblem = ImageVector.Builder(
            name = "SyncProblem",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(fill = SolidColor(Color(0xFF1B1B22))) {
                moveTo(120f, 800f)
                verticalLineToRelative(-80f)
                horizontalLineToRelative(110f)
                lineToRelative(-16f, -14f)
                quadToRelative(-52f, -46f, -73f, -105f)
                reflectiveQuadToRelative(-21f, -119f)
                quadToRelative(0f, -111f, 66.5f, -197.5f)
                reflectiveQuadTo(360f, 170f)
                verticalLineToRelative(84f)
                quadToRelative(-72f, 26f, -116f, 88.5f)
                reflectiveQuadTo(200f, 482f)
                quadToRelative(0f, 45f, 17f, 87.5f)
                reflectiveQuadToRelative(53f, 78.5f)
                lineToRelative(10f, 10f)
                verticalLineToRelative(-98f)
                horizontalLineToRelative(80f)
                verticalLineToRelative(240f)
                horizontalLineTo(120f)
                close()
                moveToRelative(331.5f, -131.5f)
                quadTo(440f, 657f, 440f, 640f)
                reflectiveQuadToRelative(11.5f, -28.5f)
                quadTo(463f, 600f, 480f, 600f)
                reflectiveQuadToRelative(28.5f, 11.5f)
                quadTo(520f, 623f, 520f, 640f)
                reflectiveQuadToRelative(-11.5f, 28.5f)
                quadTo(497f, 680f, 480f, 680f)
                reflectiveQuadToRelative(-28.5f, -11.5f)
                close()
                moveTo(440f, 520f)
                verticalLineToRelative(-240f)
                horizontalLineToRelative(80f)
                verticalLineToRelative(240f)
                horizontalLineToRelative(-80f)
                close()
                moveToRelative(160f, 270f)
                verticalLineToRelative(-84f)
                quadToRelative(72f, -26f, 116f, -88.5f)
                reflectiveQuadTo(760f, 478f)
                quadToRelative(0f, -45f, -17f, -87.5f)
                reflectiveQuadTo(690f, 312f)
                lineToRelative(-10f, -10f)
                verticalLineToRelative(98f)
                horizontalLineToRelative(-80f)
                verticalLineToRelative(-240f)
                horizontalLineToRelative(240f)
                verticalLineToRelative(80f)
                horizontalLineTo(730f)
                lineToRelative(16f, 14f)
                quadToRelative(49f, 49f, 71.5f, 106.5f)
                reflectiveQuadTo(840f, 478f)
                quadToRelative(0f, 111f, -66.5f, 197.5f)
                reflectiveQuadTo(600f, 790f)
                close()
            }
        }.build()

        return _SyncProblem!!
    }

@Suppress("ObjectPropertyName")
private var _SyncProblem: ImageVector? = null

@Preview
@Composable
private fun SyncProblemPreview() {
    Box(modifier = Modifier.padding(12.dp)) {
        Image(
            imageVector = SainggikIcon.SyncProblem,
            contentDescription = null,
        )
    }
}
