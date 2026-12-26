@file:Suppress("DEPRECATION")

package id.buaja.sainggik.core.designsystem.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import id.buaja.sainggik.core.designsystem.icon.SainggikIcon
import id.buaja.sainggik.core.designsystem.icon.collection.Calendar
import id.buaja.sainggik.core.designsystem.icon.collection.Close
import id.buaja.sainggik.core.designsystem.icon.collection.Dropdown
import id.buaja.sainggik.core.designsystem.icon.collection.Search
import id.buaja.sainggik.core.designsystem.theme.SainggikTheme
import id.buaja.sainggik.core.designsystem.utils.rippleClickable

@Immutable
data class SainggikTextFieldColors(
    val containerColor: Color,
    val disabledContainerColor: Color,
    val textColor: Color,
    val disabledTextColor: Color,
    val placeholderColor: Color,
    val labelColor: Color,
    val errorLabelColor: Color,
    val borderColor: Color,
    val focusedBorderColor: Color,
    val errorBorderColor: Color,
    val cursorColor: Color,
    val errorCursorColor: Color,
    val supportingTextColor: Color,
    val errorSupportingTextColor: Color,
    val iconColor: Color,
    val focusedIconColor: Color,
)

enum class SainggikTextFieldSize(
    val minHeight: Dp,
    val verticalPadding: Dp,
    val iconSize: Dp,
) {
    ExtraSmall(
        minHeight = SainggikTextFieldDefaults.ExtraSmallMinHeight,
        verticalPadding = 6.dp,
        iconSize = 14.dp,
    ),
    Compact(
        minHeight = SainggikTextFieldDefaults.CompactMinHeight,
        verticalPadding = 7.dp,
        iconSize = 14.dp,
    ),
    Small(
        minHeight = SainggikTextFieldDefaults.SmallMinHeight,
        verticalPadding = 8.dp,
        iconSize = 18.dp,
    ),
    Medium(
        minHeight = SainggikTextFieldDefaults.MediumMinHeight,
        verticalPadding = 12.dp,
        iconSize = 20.dp,
    ),
}

object SainggikTextFieldDefaults {
    val ExtraSmallMinHeight = 32.dp
    val CompactMinHeight = 34.dp
    val SmallMinHeight = 38.dp
    val MediumMinHeight = 45.dp
    val TextAreaMinHeight = 144.dp

    @Composable
    fun textStyle(size: SainggikTextFieldSize): TextStyle = when (size) {
        SainggikTextFieldSize.ExtraSmall -> SainggikTheme.typography.bodySmall.copy(
            fontWeight = FontWeight.Medium,
        )
        SainggikTextFieldSize.Compact -> SainggikTheme.typography.bodySmall
        SainggikTextFieldSize.Small -> SainggikTheme.typography.bodyMedium
        SainggikTextFieldSize.Medium -> SainggikTheme.typography.bodyMedium.copy(
            lineHeight = 14.sp,
        )
    }

    @Composable
    fun colors(
        containerColor: Color = SainggikTheme.colors.surfaceContainerLowest,
        disabledContainerColor: Color = SainggikTheme.colors.surfaceContainer,
        textColor: Color = SainggikTheme.colors.onSurface,
        disabledTextColor: Color = SainggikTheme.colors.onSurfaceVariant,
        placeholderColor: Color = SainggikTheme.colors.onSurfaceVariant.copy(alpha = 0.7f),
        labelColor: Color = SainggikTheme.colors.onSurface,
        errorLabelColor: Color = SainggikTheme.colors.error,
        borderColor: Color = SainggikTheme.colors.outlineVariant,
        focusedBorderColor: Color = SainggikTheme.colors.primary,
        errorBorderColor: Color = SainggikTheme.colors.error,
        cursorColor: Color = SainggikTheme.colors.primary,
        errorCursorColor: Color = SainggikTheme.colors.error,
        supportingTextColor: Color = SainggikTheme.colors.onSurfaceVariant,
        errorSupportingTextColor: Color = SainggikTheme.colors.error,
        iconColor: Color = SainggikTheme.colors.onSurfaceVariant,
        focusedIconColor: Color = SainggikTheme.colors.primary,
    ): SainggikTextFieldColors = SainggikTextFieldColors(
        containerColor = containerColor,
        disabledContainerColor = disabledContainerColor,
        textColor = textColor,
        disabledTextColor = disabledTextColor,
        placeholderColor = placeholderColor,
        labelColor = labelColor,
        errorLabelColor = errorLabelColor,
        borderColor = borderColor,
        focusedBorderColor = focusedBorderColor,
        errorBorderColor = errorBorderColor,
        cursorColor = cursorColor,
        errorCursorColor = errorCursorColor,
        supportingTextColor = supportingTextColor,
        errorSupportingTextColor = errorSupportingTextColor,
        iconColor = iconColor,
        focusedIconColor = focusedIconColor,
    )
}

@Composable
fun SainggikTextField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    placeholder: String,
    modifier: Modifier = Modifier,
    size: SainggikTextFieldSize = SainggikTextFieldSize.Medium,
    enabled: Boolean = true,
    readOnly: Boolean = false,
    singleLine: Boolean = false,
    maxLines: Int = if (singleLine) {
        1
    } else {
        Int.MAX_VALUE
    },
    minLines: Int = 1,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
    keyboardActions: KeyboardActions = KeyboardActions.Default,
    visualTransformation: VisualTransformation = VisualTransformation.None,
    supportingText: String? = null,
    isError: Boolean = false,
    shape: Shape = SainggikTheme.shapes.medium,
    labelStyle: TextStyle = SainggikTheme.typography.labelLarge,
    colors: SainggikTextFieldColors = SainggikTextFieldDefaults.colors(),
) {
    BasicSainggikTextField(
        modifier = modifier,
        value = value,
        onValueChange = onValueChange,
        label = label,
        placeholder = placeholder,
        size = size,
        enabled = enabled,
        readOnly = readOnly,
        singleLine = singleLine,
        maxLines = maxLines,
        minLines = minLines,
        keyboardOptions = keyboardOptions,
        keyboardActions = keyboardActions,
        visualTransformation = visualTransformation,
        supportingText = supportingText,
        isError = isError,
        shape = shape,
        labelStyle = labelStyle,
        colors = colors,
    )
}

@Composable
fun SainggikNominalTextField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    modifier: Modifier = Modifier,
    size: SainggikTextFieldSize = SainggikTextFieldSize.Medium,
    placeholder: String = "0",
    prefix: String = "Rp",
    enabled: Boolean = true,
    isError: Boolean = false,
    supportingText: String? = null,
    keyboardOptions: KeyboardOptions = KeyboardOptions(
        keyboardType = KeyboardType.Number,
    ),
    keyboardActions: KeyboardActions = KeyboardActions.Default,
    visualTransformation: VisualTransformation = VisualTransformation.None,
    colors: SainggikTextFieldColors = SainggikTextFieldDefaults.colors(),
) {
    BasicSainggikTextField(
        modifier = modifier,
        value = value,
        onValueChange = onValueChange,
        label = label,
        placeholder = placeholder,
        size = size,
        prefix = prefix,
        enabled = enabled,
        singleLine = true,
        maxLines = 1,
        keyboardOptions = keyboardOptions,
        keyboardActions = keyboardActions,
        visualTransformation = visualTransformation,
        supportingText = supportingText,
        isError = isError,
        colors = colors,
        inputTextStyle = SainggikTheme.typography.monoMedium.copy(
            fontSize = 18.sp,
            fontWeight = FontWeight.Normal,
        ),
    )
}

@Composable
fun SainggikSearchField(
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    size: SainggikTextFieldSize = SainggikTextFieldSize.Small,
    placeholder: String = "Cari transaksi atau kantong...",
    enabled: Boolean = true,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
    keyboardActions: KeyboardActions = KeyboardActions.Default,
    colors: SainggikTextFieldColors = SainggikTextFieldDefaults.colors(),
) {
    var isFocused by remember {
        mutableStateOf(value = false)
    }
    val borderColor = if (isFocused) {
        colors.focusedBorderColor
    } else {
        colors.borderColor
    }
    val inputTextStyle = SainggikTextFieldDefaults.textStyle(size = size)

    BasicTextField(
        modifier = modifier
            .onFocusChanged {
                isFocused = it.isFocused
            },
        value = value,
        onValueChange = onValueChange,
        enabled = enabled,
        singleLine = true,
        textStyle = inputTextStyle.copy(
            color = if (enabled) {
                colors.textColor
            } else {
                colors.disabledTextColor
            },
        ),
        keyboardOptions = keyboardOptions,
        keyboardActions = keyboardActions,
        cursorBrush = SolidColor(value = colors.cursorColor),
        decorationBox = { innerTextField ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .defaultMinSize(
                        minHeight = size.minHeight,
                    )
                    .background(
                        color = if (enabled) {
                            colors.containerColor
                        } else {
                            colors.disabledContainerColor
                        },
                        shape = SainggikTheme.shapes.full,
                    )
                    .border(
                        width = if (isFocused) {
                            1.5.dp
                        } else {
                            1.dp
                        },
                        color = borderColor,
                        shape = SainggikTheme.shapes.full,
                    )
                    .padding(horizontal = 16.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Icon(
                    modifier = Modifier.size(size.iconSize),
                    imageVector = SainggikIcon.Search,
                    contentDescription = "Cari",
                    tint = if (isFocused) {
                        colors.focusedIconColor
                    } else {
                        colors.iconColor
                    },
                )

                Spacer(
                    modifier = Modifier.width(SainggikTheme.spacing.gutterMd),
                )

                Box(
                    modifier = Modifier
                        .weight(1f)
                        .padding(vertical = size.verticalPadding),
                    contentAlignment = Alignment.CenterStart,
                ) {
                    if (value.isEmpty()) {
                        Text(
                            text = placeholder,
                            style = inputTextStyle,
                            color = colors.placeholderColor,
                        )
                    }

                    innerTextField()
                }

                if (value.isNotEmpty() && enabled) {
                    val clearButtonSize = when (size) {
                        SainggikTextFieldSize.ExtraSmall,
                        SainggikTextFieldSize.Compact -> 22.dp

                        SainggikTextFieldSize.Small,
                        SainggikTextFieldSize.Medium -> 28.dp
                    }

                    Spacer(
                        modifier = Modifier.width(SainggikTheme.spacing.gutterSm),
                    )

                    Box(
                        modifier = Modifier
                            .size(clearButtonSize)
                            .clip(shape = SainggikTheme.shapes.full)
                            .background(
                                color = SainggikTheme.colors.surfaceContainer,
                                shape = SainggikTheme.shapes.full,
                            )
                            .rippleClickable(
                                onClick = {
                                    onValueChange("")
                                },
                                role = Role.Button,
                            ),
                        contentAlignment = Alignment.Center,
                    ) {
                        Icon(
                            modifier = Modifier.size(14.dp),
                            imageVector = SainggikIcon.Close,
                            contentDescription = "Hapus pencarian",
                            tint = colors.iconColor,
                        )
                    }
                }
            }
        },
    )
}

@Composable
fun SainggikTextAreaField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    placeholder: String,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    minLines: Int = 1,
    maxLines: Int = Int.MAX_VALUE,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
    keyboardActions: KeyboardActions = KeyboardActions.Default,
    supportingText: String? = null,
    isError: Boolean = false,
    colors: SainggikTextFieldColors = SainggikTextFieldDefaults.colors(),
) {
    BasicSainggikTextField(
        modifier = modifier,
        value = value,
        onValueChange = onValueChange,
        label = label,
        placeholder = placeholder,
        enabled = enabled,
        isTextArea = true,
        singleLine = false,
        minLines = minLines,
        maxLines = maxLines,
        keyboardOptions = keyboardOptions,
        keyboardActions = keyboardActions,
        supportingText = supportingText,
        isError = isError,
        colors = colors,
        inputTextStyle = SainggikTheme.typography.bodyMedium,
    )
}

@Composable
fun SainggikSelectableTextField(
    value: String,
    label: String,
    placeholder: String,
    trailingIcon: ImageVector,
    onTrailingIconClick: () -> Unit,
    modifier: Modifier = Modifier,
    size: SainggikTextFieldSize = SainggikTextFieldSize.Medium,
    enabled: Boolean = true,
    shape: Shape = SainggikTheme.shapes.medium,
    labelStyle: TextStyle = SainggikTheme.typography.labelLarge,
    trailingIconSize: Dp = size.iconSize,
    colors: SainggikTextFieldColors = SainggikTextFieldDefaults.colors(),
) {
    val inputTextStyle = SainggikTextFieldDefaults.textStyle(size = size)

    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(
            space = SainggikTheme.spacing.gutterSm,
        ),
    ) {
        Text(
            text = label,
            style = labelStyle,
            color = colors.labelColor,
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .defaultMinSize(
                    minHeight = size.minHeight,
                )
                .clip(shape = shape)
                .background(
                    color = if (enabled) {
                        colors.containerColor
                    } else {
                        colors.disabledContainerColor
                    },
                    shape = shape,
                )
                .border(
                    width = 1.dp,
                    color = colors.borderColor,
                    shape = shape,
                )
                .then(
                    if (enabled) {
                        Modifier.rippleClickable(
                            onClick = onTrailingIconClick,
                            role = Role.Button,
                        )
                    } else {
                        Modifier
                    },
                )
                .padding(horizontal = 14.dp),
            horizontalArrangement = Arrangement.spacedBy(
                space = SainggikTheme.spacing.gutterSm,
            ),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Box(
                modifier = Modifier
                    .weight(1f)
                    .padding(vertical = size.verticalPadding),
                contentAlignment = Alignment.CenterStart,
            ) {
                Text(
                    text = value.ifEmpty { placeholder },
                    style = inputTextStyle,
                    color = when {
                        value.isEmpty() -> colors.placeholderColor
                        enabled -> colors.textColor
                        else -> colors.disabledTextColor
                    },
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
            }

            Icon(
                modifier = Modifier.size(trailingIconSize),
                imageVector = trailingIcon,
                contentDescription = label,
                tint = if (enabled) {
                    colors.iconColor
                } else {
                    colors.disabledTextColor
                },
            )
        }
    }
}

@Composable
private fun BasicSainggikTextField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    placeholder: String,
    colors: SainggikTextFieldColors,
    modifier: Modifier = Modifier,
    size: SainggikTextFieldSize = SainggikTextFieldSize.Medium,
    prefix: String? = null,
    enabled: Boolean = true,
    readOnly: Boolean = false,
    isTextArea: Boolean = false,
    singleLine: Boolean = false,
    maxLines: Int = if (singleLine) {
        1
    } else {
        Int.MAX_VALUE
    },
    minLines: Int = 1,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
    keyboardActions: KeyboardActions = KeyboardActions.Default,
    visualTransformation: VisualTransformation = VisualTransformation.None,
    supportingText: String? = null,
    isError: Boolean = false,
    shape: Shape = SainggikTheme.shapes.medium,
    labelStyle: TextStyle = SainggikTheme.typography.labelLarge,
    inputTextStyle: TextStyle = SainggikTextFieldDefaults.textStyle(size = size),
) {
    var isFocused by remember {
        mutableStateOf(value = false)
    }

    val borderColor = when {
        isError -> colors.errorBorderColor
        isFocused && !readOnly -> colors.focusedBorderColor
        else -> colors.borderColor
    }
    val borderWidth = if (isError || (isFocused && !readOnly)) {
        1.5.dp
    } else {
        1.dp
    }

    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(
            space = SainggikTheme.spacing.gutterSm,
        ),
    ) {
        Text(
            text = label,
            style = labelStyle,
            color = if (isError) {
                colors.errorLabelColor
            } else {
                colors.labelColor
            },
        )

        BasicTextField(
            modifier = Modifier
                .onFocusChanged {
                    isFocused = it.isFocused
                },
            value = value,
            onValueChange = onValueChange,
            enabled = enabled,
            readOnly = readOnly,
            textStyle = inputTextStyle.copy(
                color = if (enabled) {
                    colors.textColor
                } else {
                    colors.disabledTextColor
                },
            ),
            singleLine = singleLine,
            maxLines = maxLines,
            minLines = minLines,
            keyboardOptions = keyboardOptions,
            keyboardActions = keyboardActions,
            visualTransformation = visualTransformation,
            cursorBrush = SolidColor(
                value = if (isError) {
                    colors.errorCursorColor
                } else {
                    colors.cursorColor
                },
            ),
            decorationBox = { innerTextField ->
                SainggikTextFieldContainer(
                    isEmpty = value.isEmpty(),
                    placeholder = placeholder,
                    size = size,
                    prefix = prefix,
                    enabled = enabled,
                    isTextArea = isTextArea,
                    shape = shape,
                    colors = colors,
                    borderColor = borderColor,
                    borderWidth = borderWidth,
                    inputTextStyle = inputTextStyle,
                    innerTextField = innerTextField,
                )
            },
        )

        supportingText?.let {
            Text(
                text = it,
                style = SainggikTheme.typography.bodySmall,
                color = if (isError) {
                    colors.errorSupportingTextColor
                } else {
                    colors.supportingTextColor
                },
            )
        }
    }
}

@Composable
private fun SainggikTextFieldContainer(
    isEmpty: Boolean,
    placeholder: String,
    size: SainggikTextFieldSize,
    prefix: String?,
    enabled: Boolean,
    isTextArea: Boolean,
    shape: Shape,
    colors: SainggikTextFieldColors,
    borderColor: Color,
    borderWidth: Dp,
    inputTextStyle: TextStyle,
    innerTextField: @Composable () -> Unit,
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .defaultMinSize(
                minHeight = if (isTextArea) {
                    SainggikTextFieldDefaults.TextAreaMinHeight
                } else {
                    size.minHeight
                },
            )
            .background(
                color = if (enabled) {
                    colors.containerColor
                } else {
                    colors.disabledContainerColor
                },
                shape = shape,
            )
            .border(
                width = borderWidth,
                color = borderColor,
                shape = shape,
            ),
        contentAlignment = if (isTextArea) {
            Alignment.TopStart
        } else {
            Alignment.CenterStart
        },
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            verticalAlignment = if (isTextArea) {
                Alignment.Top
            } else {
                Alignment.CenterVertically
            },
        ) {
            prefix?.let {
                Text(
                    modifier = Modifier.padding(end = SainggikTheme.spacing.gutterSm),
                    text = it,
                    style = SainggikTheme.typography.labelLarge,
                    color = colors.iconColor,
                )
            }

            Box(
                modifier = Modifier
                    .weight(1f)
                    .padding(vertical = size.verticalPadding),
                contentAlignment = Alignment.CenterStart,
            ) {
                if (isEmpty) {
                    Text(
                        text = placeholder,
                        style = inputTextStyle,
                        color = colors.placeholderColor,
                    )
                }

                innerTextField()
            }
        }
    }
}

@Preview
@Composable
private fun SainggikTextFieldPreview() {
    SainggikTheme {
        var searchQuery by remember { mutableStateOf("") }
        var nominal by remember { mutableStateOf("8.450.000") }
        var name by remember { mutableStateOf("") }
        var compactName by remember { mutableStateOf("") }
        var notes by remember { mutableStateOf("") }

        Column(
            modifier = Modifier
                .background(color = SainggikTheme.colors.surfaceContainerLow)
                .padding(all = SainggikTheme.spacing.pageMargin),
            verticalArrangement = Arrangement.spacedBy(
                space = SainggikTheme.spacing.gutterLg,
            ),
        ) {
            SainggikSearchField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
            )

            SainggikNominalTextField(
                value = nominal,
                onValueChange = { nominal = it },
                label = "Nominal Transaksi",
                supportingText = "Masukkan nominal dalam Rupiah",
            )

            SainggikTextField(
                modifier = Modifier.fillMaxWidth(),
                value = name,
                onValueChange = { name = it },
                label = "Nama Kantong (Medium 45dp)",
                placeholder = "Contoh: Dana Darurat",
            )

            SainggikTextField(
                modifier = Modifier.fillMaxWidth(),
                value = compactName,
                onValueChange = { compactName = it },
                size = SainggikTextFieldSize.Small,
                label = "Nama Panggilan (Small 38dp)",
                placeholder = "Contoh: Raka",
            )

            SainggikSearchField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                size = SainggikTextFieldSize.Compact,
                placeholder = "Cari catatan (Compact 34dp)...",
            )

            SainggikSelectableTextField(
                value = "",
                label = "Kategori",
                placeholder = "Pilih kategori",
                trailingIcon = SainggikIcon.Dropdown,
                onTrailingIconClick = {},
            )

            SainggikSelectableTextField(
                value = "26 Des 2026",
                label = "Tanggal Mulai (ExtraSmall 32dp)",
                placeholder = "Pilih tanggal",
                trailingIcon = SainggikIcon.Calendar,
                onTrailingIconClick = {},
                size = SainggikTextFieldSize.ExtraSmall,
                shape = SainggikTheme.shapes.full,
                labelStyle = SainggikTheme.typography.labelMedium,
                colors = SainggikTextFieldDefaults.colors(
                    containerColor = SainggikTheme.colors.surfaceContainerLow,
                    labelColor = SainggikTheme.colors.onSurfaceVariant,
                    iconColor = SainggikTheme.colors.primary,
                ),
            )

            SainggikTextAreaField(
                value = notes,
                onValueChange = { notes = it },
                label = "Catatan",
                placeholder = "Tambahkan keterangan transaksi...",
            )
        }
    }
}
