package id.buaja.sainggik.feature.splash

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import id.buaja.sainggik.core.designsystem.theme.SainggikTheme
import id.buaja.sainggik.feature.splash.contract.SplashState
import org.jetbrains.compose.resources.painterResource
import sainggik.shared.generated.resources.Res
import sainggik.shared.generated.resources.app_icon

@Composable
internal fun SplashScreen(
    state: SplashState,
    modifier: Modifier = Modifier
) {
    Scaffold(
        modifier = modifier,
        containerColor = SainggikTheme.colors.primary,
        contentWindowInsets = WindowInsets()
    ) { paddingValues ->
        SplashContent(
            modifier = Modifier
                .fillMaxSize()
                .padding(
                    paddingValues = paddingValues
                )
                .padding(
                    horizontal = SainggikTheme.spacing.gutterLg,
                    vertical = SainggikTheme.spacing.gutterXl
                ),
            state = state
        )
    }
}

@Composable
private fun SplashContent(
    state: SplashState,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        BrandHeader(
            modifier = Modifier
                .weight(1f),
        )

        AppVersion(
            version = state.versionApp
        )
    }
}

@Composable
private fun BrandHeader(
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(
            space = SainggikTheme.spacing.gutterLg,
            alignment = Alignment.CenterVertically
        )
    ) {
        AppLogoBadge()

        BrandTagline()
    }
}

@Composable
private fun AppLogoBadge(
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .size(96.dp)
            .background(
                color = SainggikTheme.colors.onPrimary,
                shape = SainggikTheme.shapes.extraLarge
            ),
        contentAlignment = Alignment.Center
    ) {
        Image(
            modifier = Modifier
                .size(80.dp),
            painter = painterResource(Res.drawable.app_icon),
            contentDescription = null
        )
    }
}

@Composable
private fun BrandTagline(
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(
            space = SainggikTheme.spacing.gutterXs
        ),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Sainggik",
            style = SainggikTheme.typography.displayLargeMobile,
            color = SainggikTheme.colors.onPrimaryContainer
        )

        Text(
            text = "Atur Uang Lebih Tenang",
            style = SainggikTheme.typography.bodyMedium,
            color = SainggikTheme.colors.onPrimaryContainer
        )
    }
}

@Composable
private fun AppVersion(
    version: String,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .navigationBarsPadding()
            .padding(
                bottom = SainggikTheme.spacing.gutterLg
            )
    ) {
        Text(
            text = version,
            style = SainggikTheme.typography.monoSmall,
            color = SainggikTheme.colors.onPrimaryContainer
        )
    }
}

@Preview
@Composable
private fun SplashScreenPreview() {
    SainggikTheme {
        SplashScreen(
            state = SplashState(
                versionApp = "v1.0.0"
            )
        )
    }
}