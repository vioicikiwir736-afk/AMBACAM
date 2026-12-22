package com.kamsilo.portra

import androidx.compose.material3.ColorScheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.ui.graphics.Color

/** AMBACAM darkroom palette: safelight black, warm cream and leather brown. */
internal object Darkroom {
    val Black=Color(0xff0A0806)
    val Panel=Color(0xff17110D)
    val PanelRaised=Color(0xff231A14)
    val Brown=Color(0xff3A2B20)
    val Copper=Color(0xffB07A4F)
    val Cream=Color(0xffEFE3CC)
    val CreamWarm=Color(0xffE6CFA3)
    val Muted=Color(0xffA39683)
    val Outline=Color(0xff4A382A)

    val colorScheme: ColorScheme=darkColorScheme(
        primary=CreamWarm,onPrimary=Black,
        primaryContainer=Brown,onPrimaryContainer=Cream,
        secondary=Copper,onSecondary=Black,
        secondaryContainer=Brown,onSecondaryContainer=Cream,
        tertiary=Copper,onTertiary=Black,
        background=Black,onBackground=Cream,
        surface=Panel,onSurface=Cream,
        surfaceVariant=PanelRaised,onSurfaceVariant=Muted,
        outline=Outline,outlineVariant=Brown
    )
}
