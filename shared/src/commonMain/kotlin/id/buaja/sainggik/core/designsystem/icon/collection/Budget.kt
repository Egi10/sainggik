package id.buaja.sainggik.core.designsystem.icon.collection

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp
import id.buaja.sainggik.core.designsystem.icon.SainggikIcon

val SainggikIcon.Budget: ImageVector
    get() {
        if (_Budget != null) {
            return _Budget!!
        }
        _Budget = ImageVector.Builder(
            name = "Budget",
            defaultWidth = 18.dp,
            defaultHeight = 18.dp,
            viewportWidth = 18f,
            viewportHeight = 18f
        ).apply {
            path(fill = SolidColor(Color(0xFF1F108E))) {
                moveTo(10.181f, 7.819f)
                verticalLineTo(0.975f)
                curveTo(11.981f, 1.263f, 13.5f, 2.025f, 14.738f, 3.263f)
                curveTo(15.975f, 4.5f, 16.737f, 6.019f, 17.025f, 7.819f)
                horizontalLineTo(10.181f)
                close()
                moveTo(7.819f, 17.006f)
                curveTo(5.819f, 16.706f, 4.172f, 15.8f, 2.878f, 14.288f)
                curveTo(1.584f, 12.775f, 0.938f, 11.012f, 0.938f, 9f)
                curveTo(0.938f, 6.975f, 1.584f, 5.203f, 2.878f, 3.684f)
                curveTo(4.172f, 2.166f, 5.819f, 1.263f, 7.819f, 0.975f)
                verticalLineTo(17.006f)
                close()
                moveTo(10.181f, 17.006f)
                verticalLineTo(10.181f)
                horizontalLineTo(17.025f)
                curveTo(16.775f, 11.969f, 16.022f, 13.488f, 14.766f, 14.738f)
                curveTo(13.509f, 15.988f, 11.981f, 16.744f, 10.181f, 17.006f)
                close()
            }
        }.build()

        return _Budget!!
    }

@Suppress("ObjectPropertyName")
private var _Budget: ImageVector? = null