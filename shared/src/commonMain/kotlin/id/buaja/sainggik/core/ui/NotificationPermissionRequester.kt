package id.buaja.sainggik.core.ui

import androidx.compose.runtime.Composable

@Composable
expect fun rememberNotificationPermissionRequester(
    onResult: (Boolean) -> Unit,
): () -> Unit
