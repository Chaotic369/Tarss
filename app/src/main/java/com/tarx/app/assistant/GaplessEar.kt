package com.tarx.app.assistant

import kotlinx.coroutines.CoroutineScope

/**
 * The on-device streaming ear (sherpa-onnx) has been removed from this build.
 * This stub keeps the same API so the rest of the app compiles unchanged: [available] is always false,
 * so the app uses the cloud ear (Gemini transcribe) or Android's own recogniser instead.
 */
class GaplessEar(
    @Suppress("UNUSED_PARAMETER") scope: CoroutineScope,
    @Suppress("UNUSED_PARAMETER") onPartial: (String) -> Unit,
    @Suppress("UNUSED_PARAMETER") onEnd: (String) -> Unit,
    @Suppress("UNUSED_PARAMETER") onLevel: (Float) -> Unit,
    private val onFail: () -> Unit,
    @Suppress("UNUSED_PARAMETER") muted: () -> Boolean = { false },
) {
    companion object {
        const val ENDPOINT_SEC = 0.3f
        fun available(@Suppress("UNUSED_PARAMETER") profile: LocalModel.Profile?): Boolean = false
    }

    @Volatile var running = false; private set

    fun start(@Suppress("UNUSED_PARAMETER") profile: LocalModel.Profile) { onFail() }

    fun stop() { running = false }
}
