package dev.emoritz.grosh.ui.compose.dialogs

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.BasicAlertDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.window.DialogProperties
import dev.emoritz.grosh.ui.compose.buttons.DestructiveButtonComponent
import dev.emoritz.grosh.ui.compose.buttons.PrimaryButtonComponent
import dev.emoritz.grosh.ui.compose.buttons.TextButtonComponent
import dev.emoritz.grosh.ui.theme.GroshTheme
import dev.emoritz.grosh.ui.theme.dimensions.GroshDimensions
import dev.emoritz.grosh.ui.theme.shapes.GroshShapes

private const val DIALOG_ENTER_DURATION_MILLIS = 250
private const val DIALOG_ENTER_INITIAL_SCALE = 0.95f

/**
 * Modal dialog with stacked confirmation and cancel actions and optional supporting content.
 * [onDismissRequest] receives cancellation from the button, Back, or an allowed outside tap.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DialogComponent(
    title: String,
    confirmText: String,
    cancelText: String,
    onConfirm: () -> Unit,
    onDismissRequest: () -> Unit,
    modifier: Modifier = Modifier,
    message: String? = null,
    isDestructive: Boolean = false,
    isConfirmEnabled: Boolean = true,
    shouldDismissOnOutsideClick: Boolean = true,
    content: @Composable ColumnScope.() -> Unit = {}
) {
    val enterProgress = remember { Animatable(0f) }
    val panelModifier = Modifier.graphicsLayer {
        val progress = enterProgress.value
        val scale = DIALOG_ENTER_INITIAL_SCALE + (1f - DIALOG_ENTER_INITIAL_SCALE) * progress
        alpha = progress
        scaleX = scale
        scaleY = scale
    }

    LaunchedEffect(enterProgress) {
        enterProgress.animateTo(1f, tween(durationMillis = DIALOG_ENTER_DURATION_MILLIS))
    }

    BasicAlertDialog(
        onDismissRequest = onDismissRequest,
        modifier = modifier
            .safeDrawingPadding()
            .padding(GroshDimensions.contentPadding)
            .widthIn(max = GroshDimensions.dialogMaxWidth)
            .fillMaxWidth(),
        properties = DialogProperties(
            dismissOnClickOutside = shouldDismissOnOutsideClick,
            usePlatformDefaultWidth = false,
            decorFitsSystemWindows = false
        )
    ) {
        DialogContentComponent(
            title = title,
            confirmText = confirmText,
            cancelText = cancelText,
            onConfirm = onConfirm,
            onCancel = onDismissRequest,
            modifier = panelModifier,
            message = message,
            isDestructive = isDestructive,
            isConfirmEnabled = isConfirmEnabled,
            content = content
        )
    }
}

/**
 * Shared dialog surface with scrollable content and full-width actions.
 */
@Composable
private fun DialogContentComponent(
    title: String,
    confirmText: String,
    cancelText: String,
    onConfirm: () -> Unit,
    onCancel: () -> Unit,
    modifier: Modifier = Modifier,
    message: String? = null,
    isDestructive: Boolean = false,
    isConfirmEnabled: Boolean = true,
    content: @Composable ColumnScope.() -> Unit = {}
) {
    val colors = GroshTheme.colors

    Surface(
        modifier = modifier,
        shape = GroshShapes.extraLarge,
        color = colors.dialogBackground,
        contentColor = colors.primaryText
    ) {
        Column(
            modifier = Modifier
                .verticalScroll(rememberScrollState())
                .padding(GroshDimensions.dialogContentPadding),
            verticalArrangement = Arrangement.spacedBy(GroshDimensions.contentPadding)
        ) {
            Text(text = title, style = MaterialTheme.typography.titleLarge)

            if (message != null) {
                Text(
                    text = message,
                    color = colors.secondaryText,
                    style = MaterialTheme.typography.bodyMedium
                )
            }

            content()

            Column(verticalArrangement = Arrangement.spacedBy(GroshDimensions.spacingUnit)) {
                if (isDestructive) {
                    DestructiveButtonComponent(
                        text = confirmText,
                        onClick = onConfirm,
                        modifier = Modifier.fillMaxWidth(),
                        isEnabled = isConfirmEnabled
                    )
                } else {
                    PrimaryButtonComponent(
                        text = confirmText,
                        onClick = onConfirm,
                        modifier = Modifier.fillMaxWidth(),
                        isEnabled = isConfirmEnabled,
                        minHeight = GroshDimensions.minimumTouchTargetSize
                    )
                }

                TextButtonComponent(
                    text = cancelText,
                    onClick = onCancel,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }
    }
}
