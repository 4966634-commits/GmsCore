package com.airbnb.lottie.compose;

import android.graphics.Matrix;
import androidx.annotation.FloatRange;
import androidx.camera.video.AudioStats;
import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.AndroidCanvas_androidKt;
import androidx.compose.ui.graphics.Canvas;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.ScaleFactor;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntSizeKt;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.RenderMode;
import com.heytap.health.core.widget.charts.RecordCombinedLineChart;
import com.oplus.aiunit.vision.d5b;
import com.oplus.aiunit.vision.t9o;
import com.oplus.aiunit.vision.w3b;
import com.oplus.aiunit.vision.x3b;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u008d\u0001\u0010\u0016\u001a\u00020\u00152\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u00072\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0014\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0089\u0001\u0010\u0018\u001a\u00020\u00152\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\b\u0001\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u00072\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0014\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u0018\u0010\u0019\u001a³\u0001\u0010!\u001a\u00020\u00152\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u001a\u001a\u00020\u00072\b\b\u0002\u0010\u001b\u001a\u00020\u00072\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\b\b\u0002\u0010\u001e\u001a\u00020\u00032\b\b\u0002\u0010 \u001a\u00020\u001f2\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u00072\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0014\u001a\u00020\u0007H\u0007¢\u0006\u0004\b!\u0010\"\u001a\"\u0010'\u001a\u00020&*\u00020#2\u0006\u0010%\u001a\u00020$H\u0082\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b'\u0010(\u0082\u0002\u000b\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001¨\u0006)"}, d2 = {"Lcom/oplus/aiunit/vision/x3b;", "composition", "Lkotlin/Function0;", "", "progress", "Landroidx/compose/ui/Modifier;", "modifier", "", "outlineMasksAndMattes", "applyOpacityToLayers", "enableMergePaths", "Lcom/airbnb/lottie/RenderMode;", "renderMode", "maintainOriginalImageBounds", "Lcom/oplus/aiunit/vision/d5b;", "dynamicProperties", "Landroidx/compose/ui/Alignment;", "alignment", "Landroidx/compose/ui/layout/ContentScale;", "contentScale", "clipToCompositionBounds", "", "c", "(Lcom/oplus/aiunit/vision/x3b;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZZZLcom/airbnb/lottie/RenderMode;ZLcom/oplus/aiunit/vision/d5b;Landroidx/compose/ui/Alignment;Landroidx/compose/ui/layout/ContentScale;ZLandroidx/compose/runtime/Composer;III)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/x3b;FLandroidx/compose/ui/Modifier;ZZZLcom/airbnb/lottie/RenderMode;ZLcom/oplus/aiunit/vision/d5b;Landroidx/compose/ui/Alignment;Landroidx/compose/ui/layout/ContentScale;ZLandroidx/compose/runtime/Composer;III)V", "isPlaying", "restartOnPlay", "Lcom/oplus/aiunit/vision/w3b;", "clipSpec", RecordCombinedLineChart.KEY_SPEED, "", "iterations", "b", "(Lcom/oplus/aiunit/vision/x3b;Landroidx/compose/ui/Modifier;ZZLcom/oplus/aiunit/vision/w3b;FIZZZLcom/airbnb/lottie/RenderMode;ZLcom/oplus/aiunit/vision/d5b;Landroidx/compose/ui/Alignment;Landroidx/compose/ui/layout/ContentScale;ZLandroidx/compose/runtime/Composer;III)V", "Landroidx/compose/ui/geometry/Size;", "Landroidx/compose/ui/layout/ScaleFactor;", "scale", "Landroidx/compose/ui/unit/IntSize;", "k", "(JJ)J", "lottie-compose_release"}, k = 2, mv = {1, 6, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class LottieAnimationKt {
    @Deprecated(message = "Pass progress as a lambda instead of a float. This overload will be removed in the next release.")
    @Composable
    public static final void a(@Nullable final x3b x3bVar, @FloatRange(from = AudioStats.AUDIO_AMPLITUDE_NONE, to = 1.0d) float f, @Nullable Modifier modifier, boolean z, boolean z2, boolean z3, @Nullable RenderMode renderMode, boolean z4, @Nullable d5b d5bVar, @Nullable Alignment alignment, @Nullable ContentScale contentScale, boolean z5, @Nullable Composer composer, final int i, final int i2, final int i3) {
        final float f2;
        Composer composerStartRestartGroup = composer.startRestartGroup(185153286);
        Modifier modifier2 = (i3 & 4) != 0 ? Modifier.INSTANCE : modifier;
        boolean z6 = (i3 & 8) != 0 ? false : z;
        boolean z7 = (i3 & 16) != 0 ? false : z2;
        boolean z8 = (i3 & 32) != 0 ? false : z3;
        RenderMode renderMode2 = (i3 & 64) != 0 ? RenderMode.AUTOMATIC : renderMode;
        boolean z9 = (i3 & 128) != 0 ? false : z4;
        d5b d5bVar2 = (i3 & 256) != 0 ? null : d5bVar;
        Alignment center = (i3 & 512) != 0 ? Alignment.INSTANCE.getCenter() : alignment;
        ContentScale fit = (i3 & 1024) != 0 ? ContentScale.INSTANCE.getFit() : contentScale;
        boolean z10 = (i3 & 2048) != 0 ? true : z5;
        Float fValueOf = Float.valueOf(f);
        composerStartRestartGroup.startReplaceableGroup(-3686930);
        boolean zChanged = composerStartRestartGroup.changed(fValueOf);
        Object objRememberedValue = composerStartRestartGroup.rememberedValue();
        if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
            f2 = f;
            objRememberedValue = new Function0<Float>() { // from class: com.airbnb.lottie.compose.LottieAnimationKt$LottieAnimation$4$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final Float invoke() {
                    return Float.valueOf(f2);
                }
            };
            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
        } else {
            f2 = f;
        }
        composerStartRestartGroup.endReplaceableGroup();
        c(x3bVar, (Function0) objRememberedValue, modifier2, z6, z7, z8, renderMode2, z9, d5bVar2, center, fit, z10, composerStartRestartGroup, (i & 896) | 134217736 | (i & 7168) | (57344 & i) | (458752 & i) | (3670016 & i) | (29360128 & i) | (1879048192 & i), i2 & 126, 0);
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
            return;
        }
        final Modifier modifier3 = modifier2;
        final boolean z11 = z6;
        final boolean z12 = z7;
        final boolean z13 = z8;
        final RenderMode renderMode3 = renderMode2;
        final boolean z14 = z9;
        final d5b d5bVar3 = d5bVar2;
        final Alignment alignment2 = center;
        final ContentScale contentScale2 = fit;
        final boolean z15 = z10;
        final float f3 = f2;
        scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.airbnb.lottie.compose.LottieAnimationKt$LottieAnimation$5
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                invoke(composer2, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(@Nullable Composer composer2, int i4) {
                LottieAnimationKt.a(x3bVar, f3, modifier3, z11, z12, z13, renderMode3, z14, d5bVar3, alignment2, contentScale2, z15, composer2, i | 1, i2, i3);
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x0177 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0178  */
    @Composable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void b(@Nullable final x3b x3bVar, @Nullable Modifier modifier, boolean z, boolean z2, @Nullable w3b w3bVar, float f, int i, boolean z3, boolean z4, boolean z5, @Nullable RenderMode renderMode, boolean z6, @Nullable d5b d5bVar, @Nullable Alignment alignment, @Nullable ContentScale contentScale, boolean z7, @Nullable Composer composer, final int i2, final int i3, final int i4) {
        boolean z8;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Composer composerStartRestartGroup = composer.startRestartGroup(185154444);
        Modifier modifier2 = (i4 & 2) != 0 ? Modifier.INSTANCE : modifier;
        boolean z9 = (i4 & 4) != 0 ? true : z;
        boolean z10 = (i4 & 8) != 0 ? true : z2;
        w3b w3bVar2 = (i4 & 16) != 0 ? null : w3bVar;
        float f2 = (i4 & 32) != 0 ? 1.0f : f;
        int i5 = (i4 & 64) != 0 ? 1 : i;
        boolean z11 = (i4 & 128) != 0 ? false : z3;
        boolean z12 = (i4 & 256) != 0 ? false : z4;
        boolean z13 = (i4 & 512) != 0 ? false : z5;
        RenderMode renderMode2 = (i4 & 1024) != 0 ? RenderMode.AUTOMATIC : renderMode;
        boolean z14 = (i4 & 2048) == 0 ? z6 : false;
        d5b d5bVar2 = (i4 & 4096) == 0 ? d5bVar : null;
        Alignment center = (i4 & 8192) != 0 ? Alignment.INSTANCE.getCenter() : alignment;
        ContentScale fit = (i4 & 16384) != 0 ? ContentScale.INSTANCE.getFit() : contentScale;
        final boolean z15 = (i4 & 32768) != 0 ? true : z7;
        int i6 = i2 >> 3;
        final boolean z16 = z10;
        final w3b w3bVar3 = w3bVar2;
        final float f3 = f2;
        final int i7 = i5;
        final LottieAnimationState lottieAnimationStateC = AnimateLottieCompositionAsStateKt.c(x3bVar, z9, z16, w3bVar3, f3, i7, null, false, composerStartRestartGroup, (i6 & 458752) | (i6 & 112) | 8 | (i6 & 896) | (i6 & 7168) | (i6 & 57344), 192);
        final Modifier modifier3 = modifier2;
        final ContentScale contentScale2 = fit;
        final d5b d5bVar3 = d5bVar2;
        composerStartRestartGroup.startReplaceableGroup(-3686930);
        boolean zChanged = composerStartRestartGroup.changed(lottieAnimationStateC);
        Object objRememberedValue = composerStartRestartGroup.rememberedValue();
        if (!zChanged) {
            z8 = z9;
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
            }
            composerStartRestartGroup.endReplaceableGroup();
            int i8 = i2 >> 12;
            int i9 = ((i2 << 3) & 896) | 134217736 | (i8 & 7168) | (i8 & 57344) | (i8 & 458752);
            int i10 = i3 << 18;
            final boolean z17 = z11;
            final boolean z18 = z14;
            final boolean z19 = z12;
            final boolean z20 = z13;
            final RenderMode renderMode3 = renderMode2;
            final Alignment alignment2 = center;
            c(x3bVar, (Function0) objRememberedValue, modifier3, z17, z19, z20, renderMode3, z18, d5bVar3, alignment2, contentScale2, z15, composerStartRestartGroup, i9 | (i10 & 3670016) | (i10 & 29360128) | (i10 & 1879048192), (i3 >> 12) & 126, 0);
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                return;
            }
            final boolean z21 = z8;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.airbnb.lottie.compose.LottieAnimationKt$LottieAnimation$7
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    invoke(composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(@Nullable Composer composer2, int i11) {
                    LottieAnimationKt.b(x3bVar, modifier3, z21, z16, w3bVar3, f3, i7, z17, z19, z20, renderMode3, z18, d5bVar3, alignment2, contentScale2, z15, composer2, i2 | 1, i3, i4);
                }
            });
            return;
        }
        z8 = z9;
        objRememberedValue = new Function0<Float>() { // from class: com.airbnb.lottie.compose.LottieAnimationKt$LottieAnimation$6$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Float invoke() {
                return Float.valueOf(LottieAnimationKt.f(lottieAnimationStateC));
            }
        };
        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
        composerStartRestartGroup.endReplaceableGroup();
        int i82 = i2 >> 12;
        int i92 = ((i2 << 3) & 896) | 134217736 | (i82 & 7168) | (i82 & 57344) | (i82 & 458752);
        int i102 = i3 << 18;
        final boolean z172 = z11;
        final boolean z182 = z14;
        final boolean z192 = z12;
        final boolean z202 = z13;
        final RenderMode renderMode32 = renderMode2;
        final Alignment alignment22 = center;
        c(x3bVar, (Function0) objRememberedValue, modifier3, z172, z192, z202, renderMode32, z182, d5bVar3, alignment22, contentScale2, z15, composerStartRestartGroup, i92 | (i102 & 3670016) | (i102 & 29360128) | (i102 & 1879048192), (i3 >> 12) & 126, 0);
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
        }
    }

    @Composable
    public static final void c(@Nullable final x3b x3bVar, @NotNull final Function0<Float> progress, @Nullable Modifier modifier, boolean z, boolean z2, boolean z3, @Nullable RenderMode renderMode, boolean z4, @Nullable d5b d5bVar, @Nullable Alignment alignment, @Nullable ContentScale contentScale, boolean z5, @Nullable Composer composer, final int i, final int i2, final int i3) {
        Composer composer2;
        Intrinsics.checkNotNullParameter(progress, "progress");
        Composer composerStartRestartGroup = composer.startRestartGroup(185150517);
        final Modifier modifier2 = (i3 & 4) != 0 ? Modifier.INSTANCE : modifier;
        final boolean z6 = (i3 & 8) != 0 ? false : z;
        final boolean z7 = (i3 & 16) != 0 ? false : z2;
        final boolean z8 = (i3 & 32) != 0 ? false : z3;
        final RenderMode renderMode2 = (i3 & 64) != 0 ? RenderMode.AUTOMATIC : renderMode;
        final boolean z9 = (i3 & 128) != 0 ? false : z4;
        final d5b d5bVar2 = (i3 & 256) != 0 ? null : d5bVar;
        final Alignment center = (i3 & 512) != 0 ? Alignment.INSTANCE.getCenter() : alignment;
        final ContentScale fit = (i3 & 1024) != 0 ? ContentScale.INSTANCE.getFit() : contentScale;
        final boolean z10 = (i3 & 2048) != 0 ? true : z5;
        composerStartRestartGroup.startReplaceableGroup(-3687241);
        Object objRememberedValue = composerStartRestartGroup.rememberedValue();
        Composer.Companion companion = Composer.INSTANCE;
        if (objRememberedValue == companion.getEmpty()) {
            objRememberedValue = new LottieDrawable();
            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
        }
        composerStartRestartGroup.endReplaceableGroup();
        final LottieDrawable lottieDrawable = (LottieDrawable) objRememberedValue;
        composerStartRestartGroup.startReplaceableGroup(-3687241);
        Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
        if (objRememberedValue2 == companion.getEmpty()) {
            objRememberedValue2 = new Matrix();
            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
        }
        composerStartRestartGroup.endReplaceableGroup();
        final Matrix matrix = (Matrix) objRememberedValue2;
        composerStartRestartGroup.startReplaceableGroup(-3687241);
        Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
        if (objRememberedValue3 == companion.getEmpty()) {
            objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
            composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
        }
        composerStartRestartGroup.endReplaceableGroup();
        final MutableState mutableState = (MutableState) objRememberedValue3;
        composerStartRestartGroup.startReplaceableGroup(185151250);
        if (x3bVar == null || x3bVar.d() == 0.0f) {
            final d5b d5bVar3 = d5bVar2;
            final boolean z11 = z6;
            composerStartRestartGroup.endReplaceableGroup();
            ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup == null) {
                composer2 = composerStartRestartGroup;
            } else {
                composer2 = composerStartRestartGroup;
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.airbnb.lottie.compose.LottieAnimationKt$LottieAnimation$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                        invoke(composer3, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(@Nullable Composer composer3, int i4) {
                        LottieAnimationKt.c(x3bVar, progress, modifier2, z11, z7, z8, renderMode2, z9, d5bVar3, center, fit, z10, composer3, i | 1, i2, i3);
                    }
                });
            }
            BoxKt.Box(modifier2, composer2, (i >> 6) & 14);
            return;
        }
        composerStartRestartGroup.endReplaceableGroup();
        float fE = t9o.e();
        final boolean z12 = z7;
        final boolean z13 = z8;
        final RenderMode renderMode3 = renderMode2;
        final boolean z14 = z9;
        final Alignment alignment2 = center;
        final ContentScale contentScale2 = fit;
        final boolean z15 = z10;
        final d5b d5bVar4 = d5bVar2;
        final boolean z16 = z6;
        CanvasKt.Canvas(SizeKt.m605sizeVpY3zN4(modifier2, Dp.m4370constructorimpl(x3bVar.b().width() / fE), Dp.m4370constructorimpl(x3bVar.b().height() / fE)), new Function1<DrawScope, Unit>() { // from class: com.airbnb.lottie.compose.LottieAnimationKt$LottieAnimation$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DrawScope drawScope) {
                invoke2(drawScope);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull DrawScope Canvas) {
                Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
                x3b x3bVar2 = x3bVar;
                ContentScale contentScale3 = contentScale2;
                Alignment alignment3 = alignment2;
                Matrix matrix2 = matrix;
                LottieDrawable lottieDrawable2 = lottieDrawable;
                boolean z17 = z13;
                RenderMode renderMode4 = renderMode3;
                d5b d5bVar5 = d5bVar2;
                boolean z18 = z6;
                boolean z19 = z12;
                boolean z20 = z14;
                boolean z21 = z15;
                Function0<Float> function0 = progress;
                MutableState<d5b> mutableState2 = mutableState;
                Canvas canvas = Canvas.getDrawContext().getCanvas();
                long jSize = androidx.compose.ui.geometry.SizeKt.Size(x3bVar2.b().width(), x3bVar2.b().height());
                long jIntSize = IntSizeKt.IntSize(MathKt.roundToInt(Size.m1887getWidthimpl(Canvas.mo2602getSizeNHjbRc())), MathKt.roundToInt(Size.m1884getHeightimpl(Canvas.mo2602getSizeNHjbRc())));
                long jMo3314computeScaleFactorH7hwNQA = contentScale3.mo3314computeScaleFactorH7hwNQA(jSize, Canvas.mo2602getSizeNHjbRc());
                long jMo1695alignKFBX0sM = alignment3.mo1695alignKFBX0sM(LottieAnimationKt.k(jSize, jMo3314computeScaleFactorH7hwNQA), jIntSize, Canvas.getLayoutDirection());
                matrix2.reset();
                matrix2.preTranslate(IntOffset.m4498getXimpl(jMo1695alignKFBX0sM), IntOffset.m4499getYimpl(jMo1695alignKFBX0sM));
                matrix2.preScale(ScaleFactor.m3394getScaleXimpl(jMo3314computeScaleFactorH7hwNQA), ScaleFactor.m3395getScaleYimpl(jMo3314computeScaleFactorH7hwNQA));
                lottieDrawable2.D(z17);
                lottieDrawable2.Q0(renderMode4);
                lottieDrawable2.v0(x3bVar2);
                if (d5bVar5 != LottieAnimationKt.d(mutableState2)) {
                    d5b d5bVarD = LottieAnimationKt.d(mutableState2);
                    if (d5bVarD != null) {
                        d5bVarD.b(lottieDrawable2);
                    }
                    if (d5bVar5 != null) {
                        d5bVar5.a(lottieDrawable2);
                    }
                    LottieAnimationKt.e(mutableState2, d5bVar5);
                }
                lottieDrawable2.N0(z18);
                lottieDrawable2.r0(z19);
                lottieDrawable2.D0(z20);
                lottieDrawable2.u0(z21);
                lottieDrawable2.P0(function0.invoke().floatValue());
                lottieDrawable2.setBounds(0, 0, x3bVar2.b().width(), x3bVar2.b().height());
                lottieDrawable2.A(AndroidCanvas_androidKt.getNativeCanvas(canvas), matrix2);
            }
        }, composerStartRestartGroup, 0);
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup2 == null) {
            return;
        }
        scopeUpdateScopeEndRestartGroup2.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.airbnb.lottie.compose.LottieAnimationKt$LottieAnimation$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                invoke(composer3, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(@Nullable Composer composer3, int i4) {
                LottieAnimationKt.c(x3bVar, progress, modifier2, z16, z7, z8, renderMode2, z9, d5bVar4, center, fit, z10, composer3, i | 1, i2, i3);
            }
        });
    }

    public static final d5b d(MutableState<d5b> mutableState) {
        return mutableState.getValue();
    }

    public static final void e(MutableState<d5b> mutableState, d5b d5bVar) {
        mutableState.setValue(d5bVar);
    }

    public static final float f(LottieAnimationState lottieAnimationState) {
        return lottieAnimationState.getValue().floatValue();
    }

    public static final long k(long j, long j2) {
        return IntSizeKt.IntSize((int) (Size.m1887getWidthimpl(j) * ScaleFactor.m3394getScaleXimpl(j2)), (int) (Size.m1884getHeightimpl(j) * ScaleFactor.m3395getScaleYimpl(j2)));
    }
}
