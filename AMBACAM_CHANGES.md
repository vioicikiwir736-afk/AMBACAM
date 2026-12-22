# AMBACAM — modifications to FILCamera (GPL-3.0 §5(a) notice)

AMBACAM is a modified version of **FILCamera** (https://github.com/c52e/FILCamera, GPL-3.0-only).
Modified on 2026-12-20. Original copyright, license and attribution notices are retained
(`LICENSE`, `THIRD_PARTY_NOTICES.md`, per-file headers such as "FILCamera adaptation" in
`app/native/**`, `app/model-data/**`, `licenses/**`). The modified work remains GPL-3.0-only
and the complete corresponding source is this repository.

## What changed
- **Identity**: app name `AMBACAM`; application ID / namespace `com.kamsilo.portra`
  (debug: `com.kamsilo.portra.debug`); Kotlin packages moved from `io.github.c52e.filcamera*`
  to `com.kamsilo.portra*` in every module; JNI symbol names in `app/native/bridge.cpp` and
  `raw-vulkan/native/*.cpp` renamed to match; `FILCameraApplication` -> `AMBACAMApplication`.
- **Visible strings**: EXIF Software tag, export file stem (`AMBACAM_<time>`), gallery folder
  (`Pictures/AMBACAM/`), diagnostics headers/zip names, tool/CI artifact names.
- **UI theme**: new `AmbacamTheme.kt` (`Darkroom` palette: black, warm cream, brown/copper);
  Material color scheme, panels, header wordmark (serif) and Android window themes updated.
- **Launcher icon / splash**: adaptive icon (with monochrome layer), Android 12+ system splash and a
  cold-start window for Android 10-11. Artwork source: `app/artwork/ambacam-icon.svg`.
- **Preset**: the default film `kodak_portra_400` is now *displayed* as **Kodak AMBACAM 400**.
  Only the label changed — the engine profile, model data and hashes are untouched, so this
  preset renders with the same data as the upstream "Kodak Portra 400" profile.
- **Version**: versionName `1.0.0`, versionCode `1`.

## Deliberately NOT changed
- Film engine, spectral/LUT model data, shaders, RAW/Vulkan pipeline, Camera2 code paths.
- Internal native library name `libfilcamera_film.so` (bound to the build-integrity chain).
- Release signing: no keystore is shipped; supply your own (see `docs/BUILD.md`).
