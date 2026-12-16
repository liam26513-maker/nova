package it.manlio.nova.feature.home

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import kotlinx.coroutines.delay

private const val FREEZE_LINGER_MS = 300L

/**
 * Vero mentre sopra la Home c'è qualcosa ([covered]) e per la durata della chiusura: la Home sotto resta un'immagine già
 * pronta (`CompositingStrategy.Offscreen`) e la GPU del U6 non la ridisegna a ogni fotogramma.
 */
@Composable
internal fun rememberFrozen(covered: Boolean): Boolean {
    var frozen by remember { mutableStateOf(false) }
    LaunchedEffect(covered) {
        if (!covered) delay(FREEZE_LINGER_MS)
        frozen = covered
    }
    return frozen
}
