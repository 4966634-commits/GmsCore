package com.oplus.aiunit.vision;

import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.DividerKt;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.unit.Dp;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.oplus.aiunit.core.ConfigPackage;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a7\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Landroidx/compose/ui/unit/Dp;", TtmlNode.START, "top", TtmlNode.END, "bottom", "", "b", "(FFFFLandroidx/compose/runtime/Composer;II)V", "menstrual_period_impl_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCycleDateTip.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CycleDateTip.kt\ncom/heytap/health/menstrual_period/view/compose/CycleDateTipKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,42:1\n154#2:43\n164#2:44\n*S KotlinDebug\n*F\n+ 1 CycleDateTip.kt\ncom/heytap/health/menstrual_period/view/compose/CycleDateTipKt\n*L\n33#1:43\n35#1:44\n*E\n"})
/* loaded from: classes10.dex */
public final class mj4 {
    /* JADX WARN: Removed duplicated region for block: B:36:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:74:? A[RETURN, SYNTHETIC] */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void b(float f, float f2, float f3, float f4, @Nullable Composer composer, final int i, final int i2) {
        int i3;
        float f5;
        int i4;
        float f6;
        final float fM4370constructorimpl;
        final float fM4370constructorimpl2;
        final float f7;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1117982459);
        int i5 = i2 & 1;
        if (i5 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(f) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i6 = i2 & 2;
        if (i6 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(f2) ? 32 : 16;
        }
        int i7 = i2 & 4;
        if (i7 != 0) {
            i3 |= RendererCapabilities.DECODER_SUPPORT_MASK;
        } else {
            if ((i & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
                f5 = f3;
                i3 |= composerStartRestartGroup.changed(f5) ? 256 : 128;
            }
            i4 = i2 & 8;
            if (i4 != 0) {
                if ((i & ConfigPackage.FRAME_SIZE_4) == 0) {
                    f6 = f4;
                    i3 |= composerStartRestartGroup.changed(f6) ? 2048 : 1024;
                }
                if ((i3 & 1171) == 1170 && composerStartRestartGroup.getSkipping()) {
                    composerStartRestartGroup.skipToGroupEnd();
                    f7 = f2;
                    fM4370constructorimpl = f5;
                    fM4370constructorimpl2 = f6;
                } else {
                    if (i5 != 0) {
                        f = Dp.m4370constructorimpl(16);
                    }
                    float fM4370constructorimpl3 = i6 == 0 ? Dp.m4370constructorimpl(11) : f2;
                    fM4370constructorimpl = i7 == 0 ? Dp.m4370constructorimpl(16) : f5;
                    fM4370constructorimpl2 = i4 == 0 ? Dp.m4370constructorimpl(15) : f6;
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1117982459, i3, -1, "com.heytap.health.menstrual_period.view.compose.commonDividerLine (CycleDateTip.kt:32)");
                    }
                    DividerKt.m1316DivideroMI9zvI(PaddingKt.m557paddingqDBjuR0(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), f, fM4370constructorimpl3, fM4370constructorimpl, fM4370constructorimpl2), ColorKt.Color(w0h.e(com.heytap.health.menstrual_period.R$color.menstrual_10_1A000000)), Dp.m4370constructorimpl((float) 0.33d), 0.0f, composerStartRestartGroup, RendererCapabilities.DECODER_SUPPORT_MASK, 8);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    f7 = fM4370constructorimpl3;
                }
                final float f8 = f;
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.lj4
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return mj4.c(f8, f7, fM4370constructorimpl, fM4370constructorimpl2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            i3 |= ConfigPackage.FRAME_SIZE_4;
            f6 = f4;
            if ((i3 & 1171) == 1170) {
                if (i5 != 0) {
                }
                if (i6 == 0) {
                }
                if (i7 == 0) {
                }
                if (i4 == 0) {
                }
                if (ComposerKt.isTraceInProgress()) {
                }
                DividerKt.m1316DivideroMI9zvI(PaddingKt.m557paddingqDBjuR0(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), f, fM4370constructorimpl3, fM4370constructorimpl, fM4370constructorimpl2), ColorKt.Color(w0h.e(com.heytap.health.menstrual_period.R$color.menstrual_10_1A000000)), Dp.m4370constructorimpl((float) 0.33d), 0.0f, composerStartRestartGroup, RendererCapabilities.DECODER_SUPPORT_MASK, 8);
                if (ComposerKt.isTraceInProgress()) {
                }
                f7 = fM4370constructorimpl3;
            }
            final float f82 = f;
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
            }
        }
        f5 = f3;
        i4 = i2 & 8;
        if (i4 != 0) {
        }
        f6 = f4;
        if ((i3 & 1171) == 1170) {
        }
        final float f822 = f;
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
        }
    }

    public static final Unit c(float f, float f2, float f3, float f4, int i, int i2, Composer composer, int i3) {
        b(f, f2, f3, f4, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }
}
