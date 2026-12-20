package id.buaja.sainggik.core.designsystem.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.SheetState
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.dp
import id.buaja.sainggik.core.designsystem.theme.SainggikTheme

@Immutable
data class SainggikModalBottomSheetColors(
    val containerColor: Color,
    val contentColor: Color,
    val dragHandleColor: Color
)

object SainggikModalBottomSheetDefaults {
    val Shape: Shape = RoundedCornerShape(
        topStart = 24.dp,
        topEnd = 24.dp
    )
    val ContentPadding = PaddingValues(
        horizontal = 16.dp,
        vertical = 12.dp
    )

    @Composable
    fun colors(
        containerColor: Color = SainggikTheme.colors.surfaceContainerLowest,
        contentColor: Color = SainggikTheme.colors.onSurface,
        dragHandleColor: Color = SainggikTheme.colors.outlineVariant
    ): SainggikModalBottomSheetColors = SainggikModalBottomSheetColors(
        containerColor = containerColor,
        contentColor = contentColor,
        dragHandleColor = dragHandleColor
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SainggikModalBottomSheet(
    onDismissRequest: () -> Unit,
    sheetState: SheetState = rememberModalBottomSheetState(
        skipPartiallyExpanded = true,
        confirmValueChange = { true }
    ),
    content: @Composable BoxScope.() -> Unit,
    modifier: Modifier = Modifier,
    contentPadding: PaddingValues = SainggikModalBottomSheetDefaults.ContentPadding,
    shape: Shape = SainggikModalBottomSheetDefaults.Shape,
    colors: SainggikModalBottomSheetColors = SainggikModalBottomSheetDefaults.colors()
) {
    ModalBottomSheet(
        modifier = modifier,
        onDismissRequest = onDismissRequest,
        sheetState = sheetState,
        shape = shape,
        containerColor = colors.containerColor,
        contentColor = colors.contentColor,
        dragHandle = {
            Box(
                modifier = Modifier
                    .padding(
                        vertical = 12.dp
                    )
                    .size(
                        width = 36.dp,
                        height = 4.dp
                    )
                    .clip(
                        shape = SainggikTheme.shapes.full
                    )
                    .background(
                        color = colors.dragHandleColor
                    )
            )
        },
        content = {
            Box(
                modifier = Modifier
                    .padding(
                        paddingValues = contentPadding
                    )
            ) {
                content()
            }
        }
    )
}
