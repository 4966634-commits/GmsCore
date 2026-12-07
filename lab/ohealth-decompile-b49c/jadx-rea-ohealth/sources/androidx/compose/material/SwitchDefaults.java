package androidx.compose.material;

import androidx.compose.runtime.Composable;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\n\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002Jv\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00062\b\b\u0002\u0010\u000b\u001a\u00020\u00062\b\b\u0002\u0010\f\u001a\u00020\t2\b\b\u0002\u0010\r\u001a\u00020\u00062\b\b\u0002\u0010\u000e\u001a\u00020\u00062\b\b\u0002\u0010\u000f\u001a\u00020\u00062\b\b\u0002\u0010\u0010\u001a\u00020\u0006H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0013"}, d2 = {"Landroidx/compose/material/SwitchDefaults;", "", "()V", "colors", "Landroidx/compose/material/SwitchColors;", "checkedThumbColor", "Landroidx/compose/ui/graphics/Color;", "checkedTrackColor", "checkedTrackAlpha", "", "uncheckedThumbColor", "uncheckedTrackColor", "uncheckedTrackAlpha", "disabledCheckedThumbColor", "disabledCheckedTrackColor", "disabledUncheckedThumbColor", "disabledUncheckedTrackColor", "colors-SQMK_m0", "(JJFJJFJJJJLandroidx/compose/runtime/Composer;III)Landroidx/compose/material/SwitchColors;", "material_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes.dex */
public final class SwitchDefaults {
    public static final int $stable = 0;

    @NotNull
    public static final SwitchDefaults INSTANCE = new SwitchDefaults();

    private SwitchDefaults() {
    }

    @Composable
    @NotNull
    /* renamed from: colors-SQMK_m0, reason: not valid java name */
    public final SwitchColors m1466colorsSQMK_m0(long j, long j2, float f, long j3, long j4, float f2, long j5, long j6, long j7, long j8, @Nullable Composer composer, int i, int i2, int i3) {
        float f3;
        long j9;
        long jM2104compositeOverOWjLjI;
        long j10;
        long jM2104compositeOverOWjLjI2;
        long j11;
        long jM2104compositeOverOWjLjI3;
        long j12;
        composer.startReplaceableGroup(-1032127534);
        long jM1278getSecondaryVariant0d7_KjU = (i3 & 1) != 0 ? MaterialTheme.INSTANCE.getColors(composer, 6).m1278getSecondaryVariant0d7_KjU() : j;
        long j13 = (i3 & 2) != 0 ? jM1278getSecondaryVariant0d7_KjU : j2;
        float f4 = (i3 & 4) != 0 ? 0.54f : f;
        long jM1279getSurface0d7_KjU = (i3 & 8) != 0 ? MaterialTheme.INSTANCE.getColors(composer, 6).m1279getSurface0d7_KjU() : j3;
        long jM1274getOnSurface0d7_KjU = (i3 & 16) != 0 ? MaterialTheme.INSTANCE.getColors(composer, 6).m1274getOnSurface0d7_KjU() : j4;
        float f5 = (i3 & 32) != 0 ? 0.38f : f2;
        if ((i3 & 64) != 0) {
            long j14 = jM1278getSecondaryVariant0d7_KjU;
            j9 = j14;
            f3 = f4;
            jM2104compositeOverOWjLjI = ColorKt.m2104compositeOverOWjLjI(Color.m2058copywmQWz5c$default(j14, ContentAlpha.INSTANCE.getDisabled(composer, 6), 0.0f, 0.0f, 0.0f, 14, null), MaterialTheme.INSTANCE.getColors(composer, 6).m1279getSurface0d7_KjU());
        } else {
            f3 = f4;
            j9 = jM1278getSecondaryVariant0d7_KjU;
            jM2104compositeOverOWjLjI = j5;
        }
        if ((i3 & 128) != 0) {
            j10 = jM2104compositeOverOWjLjI;
            jM2104compositeOverOWjLjI2 = ColorKt.m2104compositeOverOWjLjI(Color.m2058copywmQWz5c$default(j13, ContentAlpha.INSTANCE.getDisabled(composer, 6), 0.0f, 0.0f, 0.0f, 14, null), MaterialTheme.INSTANCE.getColors(composer, 6).m1279getSurface0d7_KjU());
        } else {
            j10 = jM2104compositeOverOWjLjI;
            jM2104compositeOverOWjLjI2 = j6;
        }
        if ((i3 & 256) != 0) {
            j11 = jM2104compositeOverOWjLjI2;
            jM2104compositeOverOWjLjI3 = ColorKt.m2104compositeOverOWjLjI(Color.m2058copywmQWz5c$default(jM1279getSurface0d7_KjU, ContentAlpha.INSTANCE.getDisabled(composer, 6), 0.0f, 0.0f, 0.0f, 14, null), MaterialTheme.INSTANCE.getColors(composer, 6).m1279getSurface0d7_KjU());
        } else {
            j11 = jM2104compositeOverOWjLjI2;
            jM2104compositeOverOWjLjI3 = j7;
        }
        long jM2104compositeOverOWjLjI4 = (i3 & 512) != 0 ? ColorKt.m2104compositeOverOWjLjI(Color.m2058copywmQWz5c$default(jM1274getOnSurface0d7_KjU, ContentAlpha.INSTANCE.getDisabled(composer, 6), 0.0f, 0.0f, 0.0f, 14, null), MaterialTheme.INSTANCE.getColors(composer, 6).m1279getSurface0d7_KjU()) : j8;
        if (ComposerKt.isTraceInProgress()) {
            j12 = jM2104compositeOverOWjLjI4;
            ComposerKt.traceEventStart(-1032127534, i, i2, "androidx.compose.material.SwitchDefaults.colors (Switch.kt:340)");
        } else {
            j12 = jM2104compositeOverOWjLjI4;
        }
        DefaultSwitchColors defaultSwitchColors = new DefaultSwitchColors(j9, Color.m2058copywmQWz5c$default(j13, f3, 0.0f, 0.0f, 0.0f, 14, null), jM1279getSurface0d7_KjU, Color.m2058copywmQWz5c$default(jM1274getOnSurface0d7_KjU, f5, 0.0f, 0.0f, 0.0f, 14, null), j10, Color.m2058copywmQWz5c$default(j11, f3, 0.0f, 0.0f, 0.0f, 14, null), jM2104compositeOverOWjLjI3, Color.m2058copywmQWz5c$default(j12, f5, 0.0f, 0.0f, 0.0f, 14, null), null);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceableGroup();
        return defaultSwitchColors;
    }
}
