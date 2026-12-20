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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.input.InputTransformation
import androidx.compose.foundation.text.input.KeyboardActionHandler
import androidx.compose.foundation.text.input.OutputTransformation
import androidx.compose.foundation.text.input.TextFieldLineLimits
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.foundation.text.input.clearText
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.foundation.text.input.setTextAndPlaceCursorAtEnd
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import id.buaja.sainggik.core.designsystem.icon.SainggikIcon
import id.buaja.sainggik.core.designsystem.icon.collection.Dropdown
import id.buaja.sainggik.core.designsystem.theme.SainggikTheme
import id.buaja.sainggik.core.designsystem.utils.rippleClickable
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.drop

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
    val focusedIconColor: Color
)

object SainggikTextFieldDefaults {
    val MinHeight = 56.dp
    val TextAreaMinHeight = 144.dp
    val SearchMinHeight = 48.dp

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
        focusedIconColor: Color = SainggikTheme.colors.primary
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
        focusedIconColor = focusedIconColor
    )
}

@Composable
fun SainggikTextField(
    state: TextFieldState,
    label: String,
    placeholder: String,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    readOnly: Boolean = false,
    lineLimits: TextFieldLineLimits = TextFieldLineLimits.Default,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
    onKeyboardAction: KeyboardActionHandler? = null,
    inputTransformation: InputTransformation? = null,
    outputTransformation: OutputTransformation? = null,
    supportingText: String? = null,
    isError: Boolean = false,
    colors: SainggikTextFieldColors = SainggikTextFieldDefaults.colors()
) {
    BasicSainggikTextField(
        modifier = modifier,
        state = state,
        label = label,
        placeholder = placeholder,
        enabled = enabled,
        readOnly = readOnly,
        lineLimits = lineLimits,
        keyboardOptions = keyboardOptions,
        onKeyboardAction = onKeyboardAction,
        inputTransformation = inputTransformation,
        outputTransformation = outputTransformation,
        supportingText = supportingText,
        isError = isError,
        colors = colors
    )
}

@Composable
fun SainggikNominalTextField(
    state: TextFieldState,
    label: String,
    modifier: Modifier = Modifier,
    placeholder: String = "0",
    prefix: String = "Rp",
    enabled: Boolean = true,
    isError: Boolean = false,
    supportingText: String? = null,
    keyboardOptions: KeyboardOptions = KeyboardOptions(
        keyboardType = KeyboardType.Number
    ),
    onKeyboardAction: KeyboardActionHandler? = null,
    inputTransformation: InputTransformation? = null,
    outputTransformation: OutputTransformation? = null,
    colors: SainggikTextFieldColors = SainggikTextFieldDefaults.colors()
) {
    BasicSainggikTextField(
        modifier = modifier,
        state = state,
        label = label,
        placeholder = placeholder,
        prefix = prefix,
        enabled = enabled,
        lineLimits = TextFieldLineLimits.SingleLine,
        keyboardOptions = keyboardOptions,
        onKeyboardAction = onKeyboardAction,
        inputTransformation = inputTransformation,
        outputTransformation = outputTransformation,
        supportingText = supportingText,
        isError = isError,
        colors = colors,
        inputTextStyle = SainggikTheme.typography.monoMedium.copy(
            fontSize = 18.sp,
            fontWeight = FontWeight.Normal
        )
    )
}

@Composable
fun SainggikSearchField(
    state: TextFieldState,
    modifier: Modifier = Modifier,
    placeholder: String = "Cari transaksi atau kantong...",
    enabled: Boolean = true,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
    onKeyboardAction: KeyboardActionHandler? = null,
    colors: SainggikTextFieldColors = SainggikTextFieldDefaults.colors()
) {
    var isFocused by remember {
        mutableStateOf(
            value = false
        )
    }
    val borderColor = if (isFocused) {
        colors.focusedBorderColor
    } else {
        colors.borderColor
    }

    BasicTextField(
        modifier = modifier
            .onFocusChanged {
                isFocused = it.isFocused
            },
        state = state,
        enabled = enabled,
        lineLimits = TextFieldLineLimits.SingleLine,
        textStyle = SainggikTheme.typography.bodyMedium.copy(
            color = if (enabled) {
                colors.textColor
            } else {
                colors.disabledTextColor
            }
        ),
        keyboardOptions = keyboardOptions,
        onKeyboardAction = onKeyboardAction,
        cursorBrush = SolidColor(
            value = colors.cursorColor
        ),
        decorator = { innerTextField ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .defaultMinSize(
                        minHeight = SainggikTextFieldDefaults.SearchMinHeight
                    )
                    .background(
                        color = if (enabled) {
                            colors.containerColor
                        } else {
                            colors.disabledContainerColor
                        },
                        shape = SainggikTheme.shapes.full
                    )
                    .border(
                        width = if (isFocused) {
                            1.5.dp
                        } else {
                            1.dp
                        },
                        color = borderColor,
                        shape = SainggikTheme.shapes.full
                    )
                    .padding(
                        horizontal = 16.dp
                    ),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    modifier = Modifier
                        .size(20.dp),
                    imageVector = Icons.Rounded.Search,
                    contentDescription = "Cari",
                    tint = if (isFocused) {
                        colors.focusedIconColor
                    } else {
                        colors.iconColor
                    }
                )

                Spacer(
                    modifier = Modifier
                        .width(SainggikTheme.spacing.gutterMd)
                )

                Box(
                    modifier = Modifier
                        .weight(1f),
                    contentAlignment = Alignment.CenterStart
                ) {
                    if (state.text.isEmpty()) {
                        Text(
                            text = placeholder,
                            style = SainggikTheme.typography.bodyMedium,
                            color = colors.placeholderColor
                        )
                    }

                    innerTextField()
                }

                if (state.text.isNotEmpty() && enabled) {
                    Spacer(
                        modifier = Modifier
                            .width(SainggikTheme.spacing.gutterSm)
                    )

                    Box(
                        modifier = Modifier
                            .size(24.dp)
                            .clip(
                                shape = SainggikTheme.shapes.full
                            )
                            .rippleClickable(
                                onClick = {
                                    state.clearText()
                                },
                                role = Role.Button
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            modifier = Modifier
                                .size(16.dp),
                            imageVector = Icons.Rounded.Close,
                            contentDescription = "Hapus pencarian",
                            tint = colors.iconColor
                        )
                    }
                }
            }
        }
    )
}

@Composable
fun SainggikTextAreaField(
    state: TextFieldState,
    label: String,
    placeholder: String,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
    onKeyboardAction: KeyboardActionHandler? = null,
    supportingText: String? = null,
    isError: Boolean = false,
    colors: SainggikTextFieldColors = SainggikTextFieldDefaults.colors()
) {
    BasicSainggikTextField(
        modifier = modifier,
        state = state,
        label = label,
        placeholder = placeholder,
        enabled = enabled,
        isTextArea = true,
        lineLimits = TextFieldLineLimits.MultiLine(),
        keyboardOptions = keyboardOptions,
        onKeyboardAction = onKeyboardAction,
        supportingText = supportingText,
        isError = isError,
        colors = colors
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
    enabled: Boolean = true,
    colors: SainggikTextFieldColors = SainggikTextFieldDefaults.colors()
) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(
            space = SainggikTheme.spacing.gutterSm
        )
    ) {
        Text(
            text = label,
            style = SainggikTheme.typography.labelLarge,
            color = colors.labelColor
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .defaultMinSize(
                    minHeight = SainggikTextFieldDefaults.MinHeight
                )
                .clip(
                    shape = SainggikTheme.shapes.medium
                )
                .background(
                    color = if (enabled) {
                        colors.containerColor
                    } else {
                        colors.disabledContainerColor
                    },
                    shape = SainggikTheme.shapes.medium
                )
                .border(
                    width = 1.dp,
                    color = colors.borderColor,
                    shape = SainggikTheme.shapes.medium
                )
                .then(
                    if (enabled) {
                        Modifier.rippleClickable(
                            onClick = onTrailingIconClick
                        )
                    } else {
                        Modifier
                    }
                )
                .padding(
                    start = 16.dp
                ),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .weight(1f)
                    .padding(
                        vertical = 16.dp
                    ),
                contentAlignment = Alignment.CenterStart
            ) {
                Text(
                    text = value.ifEmpty {
                        placeholder
                    },
                    style = SainggikTheme.typography.bodyLarge,
                    color = when {
                        value.isEmpty() -> colors.placeholderColor
                        enabled -> colors.textColor
                        else -> colors.disabledTextColor
                    }
                )
            }

            Box(
                modifier = Modifier
                    .clip(
                        shape = RoundedCornerShape(
                            topEnd = 12.dp,
                            bottomEnd = 12.dp
                        )
                    )
                    .defaultMinSize(
                        minWidth = 44.dp,
                        minHeight = SainggikTextFieldDefaults.MinHeight
                    ),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = trailingIcon,
                    contentDescription = label,
                    tint = colors.iconColor
                )
            }
        }
    }
}

@Suppress("DEPRECATION")
@Deprecated(
    message = "Gunakan SainggikTextField(state: TextFieldState, ...) berbasis TextFieldState."
)
@Composable
fun SainggikTextField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    placeholder: String,
    modifier: Modifier = Modifier,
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
    colors: SainggikTextFieldColors = SainggikTextFieldDefaults.colors()
) {
    if (visualTransformation == VisualTransformation.None) {
        val state = rememberSyncedTextFieldState(
            value = value,
            onValueChange = onValueChange
        )
        val lineLimits = if (singleLine) {
            TextFieldLineLimits.SingleLine
        } else {
            TextFieldLineLimits.MultiLine(
                minHeightInLines = minLines,
                maxHeightInLines = maxLines
            )
        }

        SainggikTextField(
            modifier = modifier,
            state = state,
            label = label,
            placeholder = placeholder,
            lineLimits = lineLimits,
            keyboardOptions = keyboardOptions,
            supportingText = supportingText,
            isError = isError,
            colors = colors
        )
    } else {
        LegacyVisualTransformationTextField(
            modifier = modifier,
            value = value,
            onValueChange = onValueChange,
            label = label,
            placeholder = placeholder,
            singleLine = singleLine,
            maxLines = maxLines,
            minLines = minLines,
            keyboardOptions = keyboardOptions,
            keyboardActions = keyboardActions,
            visualTransformation = visualTransformation,
            supportingText = supportingText,
            isError = isError,
            colors = colors
        )
    }
}

@Deprecated(
    message = "Gunakan SainggikTextAreaField(state: TextFieldState, ...) berbasis TextFieldState."
)
@Composable
fun SainggikTextAreaField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    placeholder: String,
    modifier: Modifier = Modifier,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
    @Suppress("UNUSED_PARAMETER") keyboardActions: KeyboardActions = KeyboardActions.Default,
    colors: SainggikTextFieldColors = SainggikTextFieldDefaults.colors()
) {
    val state = rememberSyncedTextFieldState(
        value = value,
        onValueChange = onValueChange
    )

    SainggikTextAreaField(
        modifier = modifier,
        state = state,
        label = label,
        placeholder = placeholder,
        keyboardOptions = keyboardOptions,
        colors = colors
    )
}

@Composable
private fun rememberSyncedTextFieldState(
    value: String,
    onValueChange: (String) -> Unit
): TextFieldState {
    val state = rememberTextFieldState(
        initialText = value
    )

    LaunchedEffect(value) {
        if (state.text.toString() != value) {
            state.setTextAndPlaceCursorAtEnd(value)
        }
    }

    LaunchedEffect(state) {
        snapshotFlow {
            state.text.toString()
        }
            .drop(1)
            .distinctUntilChanged()
            .collect { currentText ->
                if (currentText != value) {
                    onValueChange(currentText)
                }
            }
    }

    return state
}

@Composable
private fun BasicSainggikTextField(
    state: TextFieldState,
    label: String,
    placeholder: String,
    colors: SainggikTextFieldColors,
    modifier: Modifier = Modifier,
    prefix: String? = null,
    enabled: Boolean = true,
    readOnly: Boolean = false,
    isTextArea: Boolean = false,
    lineLimits: TextFieldLineLimits = TextFieldLineLimits.Default,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
    onKeyboardAction: KeyboardActionHandler? = null,
    inputTransformation: InputTransformation? = null,
    outputTransformation: OutputTransformation? = null,
    supportingText: String? = null,
    isError: Boolean = false,
    inputTextStyle: TextStyle = SainggikTheme.typography.bodyLarge
) {
    var isFocused by remember {
        mutableStateOf(
            value = false
        )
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
            space = SainggikTheme.spacing.gutterSm
        )
    ) {
        Text(
            text = label,
            style = SainggikTheme.typography.labelLarge,
            color = if (isError) {
                colors.errorLabelColor
            } else {
                colors.labelColor
            }
        )

        BasicTextField(
            modifier = Modifier
                .onFocusChanged {
                    isFocused = it.isFocused
                },
            state = state,
            enabled = enabled,
            readOnly = readOnly,
            inputTransformation = inputTransformation,
            textStyle = inputTextStyle.copy(
                color = if (enabled) {
                    colors.textColor
                } else {
                    colors.disabledTextColor
                }
            ),
            keyboardOptions = keyboardOptions,
            onKeyboardAction = onKeyboardAction,
            lineLimits = lineLimits,
            outputTransformation = outputTransformation,
            cursorBrush = SolidColor(
                value = if (isError) {
                    colors.errorCursorColor
                } else {
                    colors.cursorColor
                }
            ),
            decorator = { innerTextField ->
                SainggikTextFieldContainer(
                    isEmpty = state.text.isEmpty(),
                    placeholder = placeholder,
                    prefix = prefix,
                    enabled = enabled,
                    isTextArea = isTextArea,
                    colors = colors,
                    borderColor = borderColor,
                    borderWidth = borderWidth,
                    inputTextStyle = inputTextStyle,
                    innerTextField = innerTextField
                )
            }
        )

        supportingText?.let {
            Text(
                text = it,
                style = SainggikTheme.typography.bodySmall,
                color = if (isError) {
                    colors.errorSupportingTextColor
                } else {
                    colors.supportingTextColor
                }
            )
        }
    }
}

@Suppress("DEPRECATION")
@Composable
private fun LegacyVisualTransformationTextField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    placeholder: String,
    colors: SainggikTextFieldColors,
    modifier: Modifier = Modifier,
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
    isError: Boolean = false
) {
    var isFocused by remember {
        mutableStateOf(
            value = false
        )
    }
    val borderColor = when {
        isError -> colors.errorBorderColor
        isFocused -> colors.focusedBorderColor
        else -> colors.borderColor
    }
    val borderWidth = if (isError || isFocused) {
        1.5.dp
    } else {
        1.dp
    }

    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(
            space = SainggikTheme.spacing.gutterSm
        )
    ) {
        Text(
            text = label,
            style = SainggikTheme.typography.labelLarge,
            color = if (isError) {
                colors.errorLabelColor
            } else {
                colors.labelColor
            }
        )

        BasicTextField(
            modifier = Modifier
                .onFocusChanged {
                    isFocused = it.isFocused
                },
            value = value,
            onValueChange = onValueChange,
            textStyle = SainggikTheme.typography.bodyLarge.copy(
                color = colors.textColor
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
                }
            ),
            decorationBox = { innerTextField ->
                SainggikTextFieldContainer(
                    isEmpty = value.isEmpty(),
                    placeholder = placeholder,
                    prefix = null,
                    enabled = true,
                    isTextArea = false,
                    colors = colors,
                    borderColor = borderColor,
                    borderWidth = borderWidth,
                    inputTextStyle = SainggikTheme.typography.bodyLarge,
                    innerTextField = innerTextField
                )
            }
        )

        supportingText?.let {
            Text(
                text = it,
                style = SainggikTheme.typography.bodySmall,
                color = if (isError) {
                    colors.errorSupportingTextColor
                } else {
                    colors.supportingTextColor
                }
            )
        }
    }
}

@Composable
private fun SainggikTextFieldContainer(
    isEmpty: Boolean,
    placeholder: String,
    prefix: String?,
    enabled: Boolean,
    isTextArea: Boolean,
    colors: SainggikTextFieldColors,
    borderColor: Color,
    borderWidth: Dp,
    inputTextStyle: TextStyle,
    innerTextField: @Composable () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .defaultMinSize(
                minHeight = if (isTextArea) {
                    SainggikTextFieldDefaults.TextAreaMinHeight
                } else {
                    SainggikTextFieldDefaults.MinHeight
                }
            )
            .background(
                color = if (enabled) {
                    colors.containerColor
                } else {
                    colors.disabledContainerColor
                },
                shape = SainggikTheme.shapes.medium
            )
            .border(
                width = borderWidth,
                color = borderColor,
                shape = SainggikTheme.shapes.medium
            ),
        contentAlignment = if (isTextArea) {
            Alignment.TopStart
        } else {
            Alignment.CenterStart
        }
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(
                    horizontal = 16.dp
                ),
            verticalAlignment = if (isTextArea) {
                Alignment.Top
            } else {
                Alignment.CenterVertically
            }
        ) {
            prefix?.let {
                Text(
                    modifier = Modifier
                        .padding(
                            end = SainggikTheme.spacing.gutterSm
                        ),
                    text = it,
                    style = SainggikTheme.typography.labelLarge,
                    color = colors.iconColor
                )
            }

            Box(
                modifier = Modifier
                    .weight(1f)
                    .padding(
                        vertical = 16.dp
                    ),
                contentAlignment = Alignment.CenterStart
            ) {
                if (isEmpty) {
                    Text(
                        text = placeholder,
                        style = inputTextStyle,
                        color = colors.placeholderColor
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
        val searchState = rememberTextFieldState()
        val nominalState = rememberTextFieldState(
            initialText = "8.450.000"
        )
        val nameState = rememberTextFieldState()
        val notesState = rememberTextFieldState()

        Column(
            modifier = Modifier
                .background(
                    color = SainggikTheme.colors.surfaceContainerLow
                )
                .padding(
                    all = SainggikTheme.spacing.pageMargin
                ),
            verticalArrangement = Arrangement.spacedBy(
                space = SainggikTheme.spacing.gutterLg
            )
        ) {
            SainggikSearchField(
                state = searchState
            )

            SainggikNominalTextField(
                state = nominalState,
                label = "Nominal Transaksi",
                supportingText = "Masukkan nominal dalam Rupiah"
            )

            SainggikTextField(
                modifier = Modifier
                    .fillMaxWidth(),
                state = nameState,
                label = "Nama Kantong",
                placeholder = "Contoh: Dana Darurat"
            )

            SainggikSelectableTextField(
                value = "",
                label = "Kategori",
                placeholder = "Pilih kategori",
                trailingIcon = SainggikIcon.Dropdown,
                onTrailingIconClick = {}
            )

            SainggikTextAreaField(
                state = notesState,
                label = "Catatan",
                placeholder = "Tambahkan keterangan transaksi..."
            )
        }
    }
}
