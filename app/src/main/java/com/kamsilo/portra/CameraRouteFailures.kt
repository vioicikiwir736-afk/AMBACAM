package com.kamsilo.portra

import com.kamsilo.portra.camera.FocalOption
import com.kamsilo.portra.camera.FocalOptions
import com.kamsilo.portra.camera.RawLens

/** Automatic fallback cannot revisit a failed route until a new user attempt. */
internal class CameraRouteFailures {
    private val failedRoutes=mutableSetOf<String>()

    fun fallback(failed: FocalOption,confirmed: FocalOption?,entries: List<RawLens>): FocalOption? {
        val route=failed.lens?.route ?: return null
        failedRoutes+=route.key
        val available=entries.filter {it.route.key !in failedRoutes}
        val alias=FocalOptions.lenses(available.filter {it.route.lensId==route.lensId}).firstOrNull()
        return alias?.let {failed.copy(lens=it)} ?: confirmed?.takeIf {previous->
            available.any {it.route==previous.lens?.route}
        }
    }
    fun resetAttempts() {failedRoutes.clear()}
}
