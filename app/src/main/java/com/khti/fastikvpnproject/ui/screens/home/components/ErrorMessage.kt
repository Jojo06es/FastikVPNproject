package com.khti.fastikvpnproject.ui.screens.home.components

import androidx.annotation.StringRes
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import com.khti.fastikvpnproject.R
import com.khti.fastikvpnproject.core.constants.AnimationConstants
import com.khti.fastikvpnproject.core.constants.Dimens
import com.khti.fastikvpnproject.core.model.VpnError
import com.khti.fastikvpnproject.core.theme.FastikTheme

// Сообщение об ошибке под таймером. Появляется только когда ошибка есть,
// поэтому внешний вид экрана без ошибок не меняется.
@Composable
fun ErrorMessage(
    error: VpnError?,
    modifier: Modifier = Modifier
) {
    AnimatedContent(
        targetState = error,
        transitionSpec = {
            fadeIn(tween(AnimationConstants.FADE_MS)) togetherWith
                    fadeOut(tween(AnimationConstants.FADE_MS))
        },
        modifier = modifier,
        label = "vpnError"
    ) { current ->
        if (current != null) {
            Text(
                text = stringResource(errorTextRes(current)),
                style = MaterialTheme.typography.bodyMedium,
                color = FastikTheme.colors.error,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(horizontal = Dimens.ScreenPadding)
            )
        }
    }
}

// Выбирает текст для каждой ошибки.
// when по enum без ветки else: если добавить новую ошибку в VpnError и забыть про неё здесь,
// проект не соберётся. Это защита от забытых случаев.
@StringRes
private fun errorTextRes(error: VpnError): Int = when (error) {
    VpnError.INVALID_SERVER_LINK -> R.string.error_invalid_link
    VpnError.TUNNEL_NOT_CREATED -> R.string.error_tunnel
    VpnError.CORE_START_FAILED -> R.string.error_core
    VpnError.SERVER_UNREACHABLE -> R.string.error_server_unreachable
    VpnError.UNKNOWN -> R.string.error_unknown
}
