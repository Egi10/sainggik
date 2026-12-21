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

val SainggikIcon.FitnessCenter: ImageVector
    get() {
        if (_FitnessCenter != null) {
            return _FitnessCenter!!
        }
        _FitnessCenter = ImageVector.Builder(
            name = "FitnessCenter",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(fill = SolidColor(Color(0xFF1B1B22))) {
                moveTo(536f, 876f)
                lineToRelative(-56f, -56f)
                lineToRelative(142f, -142f)
                lineToRelative(-340f, -340f)
                lineToRelative(-142f, 142f)
                lineToRelative(-56f, -56f)
                lineToRelative(56f, -58f)
                lineToRelative(-56f, -56f)
                lineToRelative(84f, -84f)
                lineToRelative(-56f, -58f)
                lineToRelative(56f, -56f)
                lineToRelative(58f, 56f)
                lineToRelative(84f, -84f)
                lineToRelative(56f, 56f)
                lineToRelative(58f, -56f)
                lineToRelative(56f, 56f)
                lineToRelative(-142f, 142f)
                lineToRelative(340f, 340f)
                lineToRelative(142f, -142f)
                lineToRelative(56f, 56f)
                lineToRelative(-56f, 58f)
                lineToRelative(56f, 56f)
                lineToRelative(-84f, 84f)
                lineToRelative(56f, 58f)
                lineToRelative(-56f, 56f)
                lineToRelative(-58f, -56f)
                lineToRelative(-84f, 84f)
                lineToRelative(-56f, -56f)
                lineToRelative(-58f, 56f)
                close()
            }
        }.build()

        return _FitnessCenter!!
    }

@Suppress("ObjectPropertyName")
private var _FitnessCenter: ImageVector? = null

@Preview
@Composable
private fun FitnessCenterPreview() {
    Box(modifier = Modifier.padding(12.dp)) {
        Image(
            imageVector = SainggikIcon.FitnessCenter,
            contentDescription = null,
        )
    }
}
