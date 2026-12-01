package dev.emoritz.grosh.ui.compose.fields

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.VectorConverter
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.keyframes
import androidx.compose.animation.core.snap
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsFocusedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.text.BasicSecureTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.input.InputTransformation
import androidx.compose.foundation.text.input.KeyboardActionHandler
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.foundation.text.input.TextObfuscationMode
import androidx.compose.foundation.text.input.clearText
import androidx.compose.foundation.text.input.placeCursorAtEnd
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.semantics.LiveRegionMode
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.error
import androidx.compose.ui.semantics.liveRegion
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import dev.emoritz.grosh.ui.theme.GroshTheme
import dev.emoritz.grosh.ui.theme.dimensions.GroshDimensions
import dev.emoritz.grosh.ui.theme.shapes.GroshShapes
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.flow.drop
import kotlin.time.Duration.Companion.milliseconds

private const val PIN_LENGTH = 4
private const val INVALID_PIN_MESSAGE = "PIN must contain at most four ASCII digits"

private const val PIN_ERROR_OFFSET_ANIMATION_LABEL = "PIN error offset"
private const val PIN_ERROR_SHAKE_DURATION_MILLIS = 300

private const val PIN_ERROR_CLEAR_DELAY_MILLIS = 700L
private const val PIN_ERROR_FADE_DURATION_MILLIS = 400
private const val PIN_ERROR_OPACITY_ANIMATION_LABEL = "PIN error opacity"
private const val PIN_ERROR_RESERVED_LINE_COUNT = 2

private const val PIN_DOT_SCALE_ANIMATION_LABEL = "PIN dot scale"

/**
 * Four-cell PIN input with a native numeric password keyboard and masked digits.
 * [state] belongs to the caller and must contain at most four ASCII digits.
 * [onComplete] receives complete values after edits; validation belongs to the caller.
 * Initial complete values and focus/selection changes do not invoke [onComplete].
 * Cell taps open the keyboard without selection gestures; the cursor remains at the PIN's end.
 * A nonblank [errorText] marks an error. Editing the PIN or resetting the message dismisses it.
 * An enabled error clears the unchanged PIN after 700 ms and fades out its message.
 * Two reserved message lines keep the layout stable, with longer messages ellipsized.
 * [errorEventId] must change for each rejected attempt, including repeats of the same error.
 * Each enabled error event restarts one 300 ms shake from rest and triggers rejection haptics.
 * Initial focus and keyboard dismissal belong to the screen through the supplied [modifier].
 */
@Composable
fun PinInputComponent(
    state: TextFieldState,
    onComplete: (String) -> Unit,
    modifier: Modifier = Modifier,
    isEnabled: Boolean = true,
    errorText: String? = null,
    errorEventId: Long = 0L,
    keyboardOptions: KeyboardOptions = KeyboardOptions(imeAction = ImeAction.Done),
    onKeyboardAction: KeyboardActionHandler? = null,
    interactionSource: MutableInteractionSource? = null
) {
    val pin = state.text
    require(isValidPin(pin)) { INVALID_PIN_MESSAGE }

    val fieldInteractionSource = interactionSource ?: remember { MutableInteractionSource() }
    val isFocused by fieldInteractionSource.collectIsFocusedAsState()
    val focusedIndex = state.selection.end.coerceAtMost(PIN_LENGTH - 1)
    val currentOnComplete by rememberUpdatedState(onComplete)
    val focusRequester = remember { FocusRequester() }
    val keyboardController = LocalSoftwareKeyboardController.current

    val errorPin = remember(state, errorText, errorEventId) { pin.toString() }
    var isErrorDismissed by remember(state, errorText, errorEventId) { mutableStateOf(false) }
    var retainedErrorText by remember(state) { mutableStateOf(errorText.orEmpty()) }
    val hasError = errorText.isNullOrBlank().not() && isErrorDismissed.not() &&
        pin.toString() == errorPin
    val displayedErrorText = if (hasError) errorText.orEmpty() else retainedErrorText

    val errorOpacity by animateFloatAsState(
        targetValue = if (hasError) 1f else 0f,
        animationSpec = if (hasError) snap() else tween(PIN_ERROR_FADE_DURATION_MILLIS),
        label = PIN_ERROR_OPACITY_ANIMATION_LABEL
    )

    val inputTransformation = remember {
        InputTransformation {
            if (isValidPin(asCharSequence()).not()) {
                revertAllChanges()
            }

            placeCursorAtEnd()
        }
    }
    val pinKeyboardOptions = keyboardOptions.copy(
        keyboardType = KeyboardType.NumberPassword,
        autoCorrectEnabled = false
    )

    val colors = GroshTheme.colors
    val errorColor = if (isEnabled) colors.error else colors.secondaryText
    val hapticFeedback = LocalHapticFeedback.current
    val errorOffset = remember {
        Animatable(
            initialValue = 0.dp,
            typeConverter = Dp.VectorConverter,
            label = PIN_ERROR_OFFSET_ANIMATION_LABEL
        )
    }

    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(GroshDimensions.listContentPadding)
    ) {
        BasicSecureTextField(
            state = state,
            modifier = Modifier
                .focusRequester(focusRequester)
                .graphicsLayer { translationX = errorOffset.value.toPx() }
                .semantics {
                    if (hasError) {
                        error(errorText)
                        liveRegion = LiveRegionMode.Polite
                    }
                },
            enabled = isEnabled,
            inputTransformation = inputTransformation,
            keyboardOptions = pinKeyboardOptions,
            onKeyboardAction = onKeyboardAction,
            interactionSource = fieldInteractionSource,
            cursorBrush = SolidColor(Color.Unspecified),
            textObfuscationMode = TextObfuscationMode.Hidden,
            decorator = { innerTextField ->
                Box {
                    // The native editor retains input, focus, paste, and password semantics.
                    Box(modifier = Modifier.matchParentSize().alpha(0f)) {
                        innerTextField()
                    }

                    Row(
                        modifier = Modifier.pointerInput(state, isEnabled, keyboardController) {
                            // Consume taps and long presses before the native selection gestures.
                            detectTapGestures(
                                onLongPress = {},
                                onTap = {
                                    if (isEnabled) {
                                        state.edit { placeCursorAtEnd() }
                                        focusRequester.requestFocus()
                                        keyboardController?.show()
                                    }
                                }
                            )
                        },
                        horizontalArrangement = Arrangement.spacedBy(
                            GroshDimensions.listContentPadding
                        )
                    ) {
                        repeat(PIN_LENGTH) { index ->
                            PinCellComponent(
                                isFilled = index < pin.length,
                                isFocused = isEnabled && isFocused && index == focusedIndex,
                                hasError = hasError,
                                isEnabled = isEnabled
                            )
                        }
                    }
                }
            }
        )

        Text(
            text = displayedErrorText,
            // The input owns the single accessible error announcement.
            modifier = Modifier
                .graphicsLayer { alpha = errorOpacity }
                .clearAndSetSemantics {},
            color = errorColor,
            style = MaterialTheme.typography.bodySmall,
            textAlign = TextAlign.Center,
            minLines = PIN_ERROR_RESERVED_LINE_COUNT,
            maxLines = PIN_ERROR_RESERVED_LINE_COUNT,
            overflow = TextOverflow.Ellipsis
        )
    }

    LaunchedEffect(state, isEnabled) {
        if (isEnabled) {
            snapshotFlow { state.text.toString() }
                .drop(1)
                .collect { value ->
                    if (value.length == PIN_LENGTH) {
                        currentOnComplete(value)
                    }
                }
        }
    }

    LaunchedEffect(state, errorText, errorEventId) {
        if (errorText.isNullOrBlank().not()) {
            retainedErrorText = errorText

            snapshotFlow { state.text.toString() }
                .collect { value ->
                    if (value != errorPin) {
                        isErrorDismissed = true
                    }
                }
        }
    }

    LaunchedEffect(state, errorText, errorEventId, hasError, isEnabled) {
        if (isEnabled && hasError) {
            delay(PIN_ERROR_CLEAR_DELAY_MILLIS.milliseconds)

            if (state.text.toString() == errorPin) {
                isErrorDismissed = true
                state.clearText()
            }
        }
    }

    // A new event cancels the previous effect before resetting the same Animatable to rest.
    LaunchedEffect(state, errorText, errorEventId, hasError, isEnabled) {
        errorOffset.snapTo(0.dp)

        if (isEnabled && hasError) {
            hapticFeedback.performHapticFeedback(HapticFeedbackType.Reject)
            errorOffset.animateTo(
                targetValue = 0.dp,
                animationSpec = keyframes {
                    durationMillis = PIN_ERROR_SHAKE_DURATION_MILLIS
                    0.dp at 0
                    -GroshDimensions.pinErrorShakeDistance at 60
                    GroshDimensions.pinErrorShakeDistance at 120
                    -GroshDimensions.pinErrorSettleDistance at 180
                    GroshDimensions.pinErrorSettleDistance at 240
                    0.dp at PIN_ERROR_SHAKE_DURATION_MILLIS
                }
            )
        }
    }
}

/**
 * Square outlined PIN cell with a masked dot and caller-owned focus, error, and enabled states.
 * Visual focus belongs to the containing input; this cell is not a separate focus target.
 * Only [isFilled] is needed for masking, so the cell never receives the actual PIN digit.
 */
@Composable
private fun PinCellComponent(
    isFilled: Boolean,
    modifier: Modifier = Modifier,
    isFocused: Boolean = false,
    hasError: Boolean = false,
    isEnabled: Boolean = true
) {
    val colors = OutlinedTextFieldDefaults.colors()
    val borderColor = when {
        isEnabled.not() -> colors.disabledIndicatorColor
        hasError -> colors.errorIndicatorColor
        isFocused -> colors.focusedIndicatorColor
        else -> colors.unfocusedIndicatorColor
    }
    val dotColor = when {
        isEnabled.not() -> colors.disabledTextColor
        hasError -> colors.errorTextColor
        else -> colors.unfocusedTextColor
    }
    val borderWidth = if (isEnabled && (isFocused || hasError)) {
        GroshDimensions.emphasizedBorderWidth
    } else {
        GroshDimensions.borderWidth
    }

    val dotScale by animateFloatAsState(
        targetValue = if (isFilled) 1f else 0f,
        animationSpec = if (isFilled) {
            spring(
                dampingRatio = Spring.DampingRatioLowBouncy,
                stiffness = Spring.StiffnessMedium
            )
        } else {
            snap()
        },
        label = PIN_DOT_SCALE_ANIMATION_LABEL
    )

    Box(
        modifier = modifier
            .size(GroshDimensions.controlMinHeight)
            .border(width = borderWidth, color = borderColor, shape = GroshShapes.medium),
        contentAlignment = Alignment.Center
    ) {
        Box(
            modifier = Modifier
                .size(GroshDimensions.pinDotSize)
                .graphicsLayer {
                    val scale = dotScale.coerceAtLeast(0f)
                    scaleX = scale
                    scaleY = scale
                    alpha = scale.coerceAtMost(1f)
                }
                .background(color = dotColor, shape = GroshShapes.full)
        )
    }
}

private fun isValidPin(value: CharSequence): Boolean {
    return value.length <= PIN_LENGTH && value.all { it in '0'..'9' }
}
