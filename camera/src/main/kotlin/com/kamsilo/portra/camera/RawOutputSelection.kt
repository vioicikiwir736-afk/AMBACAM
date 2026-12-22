package com.kamsilo.portra.camera

import com.kamsilo.portra.imaging.RawLimits

/** Call after rejecting modes whose sensor coordinates/calibration are incompatible. */
internal fun <T> smallestRawOutput(sizes: List<T>, dimensions: (T) -> Pair<Int,Int>): T? =
    sizes.filter {size->dimensions(size).let {(w,h)->RawLimits.supports(w,h)}}
        .minByOrNull {size->dimensions(size).let {(w,h)->w.toLong()*h}}
