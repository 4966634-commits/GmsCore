package com.heytap.health.sunshine.ui.compose;

import androidx.camera.video.AudioStats;
import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.geometry.RectKt;
import androidx.compose.ui.graphics.AndroidPath_androidKt;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.ClipOp;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.StrokeCap;
import androidx.compose.ui.graphics.drawscope.DrawContext;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.Stroke;
import androidx.compose.ui.unit.Dp;
import androidx.media3.common.C;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.sunshine.ui.compose.RoundProgressViewKt;
import com.oplus.aiunit.core.ConfigPackage;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000$\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\u001a3\u0010\b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0007¢\u0006\u0004\b\b\u0010\t\u001a\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u000b\u0010\f¨\u0006\u000e²\u0006\f\u0010\r\u001a\u00020\u00008\nX\u008a\u0084\u0002"}, d2 = {"", "progress", "Landroidx/compose/ui/graphics/Color;", "progressColor", TtmlNode.ATTR_TTS_BACKGROUND_COLOR, "Landroidx/compose/ui/graphics/Brush;", "progressBrush", "", "c", "(FJJLandroidx/compose/ui/graphics/Brush;Landroidx/compose/runtime/Composer;II)V", "", CmcdData.STREAMING_FORMAT_HLS, "(F)J", "animatedSweepAngle", "sunshine_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRoundProgressView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RoundProgressView.kt\ncom/heytap/health/sunshine/ui/compose/RoundProgressViewKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 5 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n*L\n1#1,178:1\n1225#2,6:179\n1225#2,6:185\n1225#2,6:191\n1225#2,6:199\n154#3:197\n154#3:198\n81#4:205\n238#5:206\n262#5,8:207\n238#5:215\n262#5,8:216\n141#5:224\n262#5,8:225\n215#5,8:233\n262#5,11:241\n270#5,3:252\n270#5,3:255\n270#5,3:258\n141#5:261\n262#5,11:262\n*S KotlinDebug\n*F\n+ 1 RoundProgressView.kt\ncom/heytap/health/sunshine/ui/compose/RoundProgressViewKt\n*L\n44#1:179,6\n45#1:185,6\n47#1:191,6\n63#1:199,6\n61#1:197\n62#1:198\n56#1:205\n99#1:206\n99#1:207,8\n108#1:215\n108#1:216,8\n120#1:224\n120#1:225,8\n121#1:233,8\n121#1:241,11\n120#1:252,3\n108#1:255,3\n99#1:258,3\n140#1:261\n140#1:262,11\n*E\n"})
/* loaded from: classes11.dex */
public final class RoundProgressViewKt {
    /* JADX WARN: Removed duplicated region for block: B:41:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:90:? A[RETURN, SYNTHETIC] */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void c(final float f, final long j, final long j2, @Nullable Brush brush, @Nullable Composer composer, final int i, final int i2) {
        int i3;
        Brush brush2;
        Brush brush3;
        Object objRememberedValue;
        Composer.Companion companion;
        MutableState mutableState;
        Object objRememberedValue2;
        MutableState mutableState2;
        boolean z;
        Object objRememberedValue3;
        final float f2;
        final State<Float> stateAnimateFloatAsState;
        final float fM4370constructorimpl;
        final float fM4370constructorimpl2;
        boolean zChanged;
        Object objRememberedValue4;
        final Brush brush4;
        final Brush brush5;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Composer composerStartRestartGroup = composer.startRestartGroup(-605480663);
        if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(f) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(j) ? 32 : 16;
        }
        if ((i & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i3 |= composerStartRestartGroup.changed(j2) ? 256 : 128;
        }
        int i4 = i2 & 8;
        if (i4 == 0) {
            if ((i & ConfigPackage.FRAME_SIZE_4) == 0) {
                brush2 = brush;
                i3 |= composerStartRestartGroup.changed(brush2) ? 2048 : 1024;
            }
            if ((i3 & 1171) == 1170 || !composerStartRestartGroup.getSkipping()) {
                brush3 = i4 == 0 ? null : brush2;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-605480663, i3, -1, "com.heytap.health.sunshine.ui.compose.RoundProgressBarCompose (RoundProgressView.kt:39)");
                }
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                companion = Composer.INSTANCE;
                if (objRememberedValue == companion.getEmpty()) {
                    objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Float.valueOf(0.0f), null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                mutableState = (MutableState) objRememberedValue;
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == companion.getEmpty()) {
                    objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(0L, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                mutableState2 = (MutableState) objRememberedValue2;
                Float fValueOf = Float.valueOf(f);
                int i5 = i3 & 14;
                z = i5 != 4;
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                f2 = 360.0f;
                if (!z || objRememberedValue3 == companion.getEmpty()) {
                    objRememberedValue3 = new RoundProgressViewKt$RoundProgressBarCompose$1$1(f, mutableState, 360.0f, mutableState2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                EffectsKt.LaunchedEffect(fValueOf, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) objRememberedValue3, composerStartRestartGroup, i5);
                stateAnimateFloatAsState = AnimateAsStateKt.animateFloatAsState(((Number) mutableState.getValue()).floatValue(), AnimationSpecKt.tween$default((int) ((Number) mutableState2.getValue()).longValue(), 0, null, 6, null), 0.0f, null, null, composerStartRestartGroup, 0, 28);
                fM4370constructorimpl = Dp.m4370constructorimpl(20);
                fM4370constructorimpl2 = Dp.m4370constructorimpl(210);
                Modifier modifierM603size3ABfNKs = SizeKt.m603size3ABfNKs(Modifier.INSTANCE, fM4370constructorimpl2);
                zChanged = composerStartRestartGroup.changed(stateAnimateFloatAsState) | ((i3 & 7168) != 2048) | ((i3 & 896) != 256) | ((i3 & 112) == 32);
                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (!zChanged || objRememberedValue4 == companion.getEmpty()) {
                    final float f3 = 270.0f;
                    brush4 = brush3;
                    Function1 function1 = new Function1() { // from class: com.oplus.aiunit.vision.f6h
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return RoundProgressViewKt.d(fM4370constructorimpl2, fM4370constructorimpl, brush4, f2, f3, j2, j, stateAnimateFloatAsState, (DrawScope) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(function1);
                    objRememberedValue4 = function1;
                } else {
                    brush4 = brush3;
                }
                CanvasKt.Canvas(modifierM603size3ABfNKs, (Function1) objRememberedValue4, composerStartRestartGroup, 6);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                brush5 = brush4;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                brush5 = brush2;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup == null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.g6h
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return RoundProgressViewKt.e(f, j, j2, brush5, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
                return;
            }
            return;
        }
        i3 |= ConfigPackage.FRAME_SIZE_4;
        brush2 = brush;
        if ((i3 & 1171) == 1170) {
            if (i4 == 0) {
            }
            if (ComposerKt.isTraceInProgress()) {
            }
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            companion = Composer.INSTANCE;
            if (objRememberedValue == companion.getEmpty()) {
            }
            mutableState = (MutableState) objRememberedValue;
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == companion.getEmpty()) {
            }
            mutableState2 = (MutableState) objRememberedValue2;
            Float fValueOf2 = Float.valueOf(f);
            int i52 = i3 & 14;
            if (i52 != 4) {
            }
            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            f2 = 360.0f;
            if (!z) {
                objRememberedValue3 = new RoundProgressViewKt$RoundProgressBarCompose$1$1(f, mutableState, 360.0f, mutableState2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                EffectsKt.LaunchedEffect(fValueOf2, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) objRememberedValue3, composerStartRestartGroup, i52);
                stateAnimateFloatAsState = AnimateAsStateKt.animateFloatAsState(((Number) mutableState.getValue()).floatValue(), AnimationSpecKt.tween$default((int) ((Number) mutableState2.getValue()).longValue(), 0, null, 6, null), 0.0f, null, null, composerStartRestartGroup, 0, 28);
                fM4370constructorimpl = Dp.m4370constructorimpl(20);
                fM4370constructorimpl2 = Dp.m4370constructorimpl(210);
                Modifier modifierM603size3ABfNKs2 = SizeKt.m603size3ABfNKs(Modifier.INSTANCE, fM4370constructorimpl2);
                zChanged = composerStartRestartGroup.changed(stateAnimateFloatAsState) | ((i3 & 7168) != 2048) | ((i3 & 896) != 256) | ((i3 & 112) == 32);
                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (zChanged) {
                    final float f32 = 270.0f;
                    brush4 = brush3;
                    Function1 function12 = new Function1() { // from class: com.oplus.aiunit.vision.f6h
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return RoundProgressViewKt.d(fM4370constructorimpl2, fM4370constructorimpl, brush4, f2, f32, j2, j, stateAnimateFloatAsState, (DrawScope) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(function12);
                    objRememberedValue4 = function12;
                    CanvasKt.Canvas(modifierM603size3ABfNKs2, (Function1) objRememberedValue4, composerStartRestartGroup, 6);
                    if (ComposerKt.isTraceInProgress()) {
                    }
                    brush5 = brush4;
                }
            }
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
        }
    }

    public static final Unit d(float f, float f2, Brush brush, float f3, float f4, long j, long j2, State state, DrawScope Canvas) {
        float f5;
        float f6;
        float f7;
        long j3;
        float f8;
        long j4;
        long j5;
        DrawContext drawContext;
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        float fMo305toPx0680j_4 = Canvas.mo305toPx0680j_4(f) - Canvas.mo305toPx0680j_4(f2);
        float f9 = 2;
        float fMo305toPx0680j_42 = Canvas.mo305toPx0680j_4(f) / f9;
        long jOffset = OffsetKt.Offset(fMo305toPx0680j_42, fMo305toPx0680j_42);
        if (brush == null || f(state) < f3) {
            f5 = fMo305toPx0680j_4;
            f6 = fMo305toPx0680j_42;
            f7 = f9;
            j3 = jOffset;
            DrawScope.m2582drawArcyD3GUKo$default(Canvas, f(state) < f3 ? j : j2, f4, f3, false, OffsetKt.Offset(Canvas.mo305toPx0680j_4(f2) / f7, Canvas.mo305toPx0680j_4(f2) / f7), androidx.compose.ui.geometry.SizeKt.Size(f5, f5), 0.0f, new Stroke(Canvas.mo305toPx0680j_4(f2), 0.0f, StrokeCap.INSTANCE.m2411getRoundKaPHkGw(), 0, null, 26, null), null, 0, 832, null);
        } else {
            f5 = fMo305toPx0680j_4;
            f6 = fMo305toPx0680j_42;
            j3 = jOffset;
            f7 = f9;
            DrawScope.m2581drawArcillE91I$default(Canvas, brush, f4, f3, false, OffsetKt.Offset(Canvas.mo305toPx0680j_4(f2) / f9, Canvas.mo305toPx0680j_4(f2) / f9), androidx.compose.ui.geometry.SizeKt.Size(fMo305toPx0680j_4, fMo305toPx0680j_4), 0.0f, new Stroke(Canvas.mo305toPx0680j_4(f2), 0.0f, StrokeCap.INSTANCE.m2411getRoundKaPHkGw(), 0, null, 26, null), null, 0, 832, null);
        }
        Path Path = AndroidPath_androidKt.Path();
        float f10 = f6;
        long j6 = j3;
        Path.addOval(RectKt.m1857Rect3MmeM6k(j6, f10 - Canvas.mo305toPx0680j_4(f2)));
        if (f(state) > f3) {
            ClipOp.Companion companion = ClipOp.INSTANCE;
            int iM2047getDifferencertfAjoo = companion.m2047getDifferencertfAjoo();
            DrawContext drawContext2 = Canvas.getDrawContext();
            long jMo2527getSizeNHjbRc = drawContext2.mo2527getSizeNHjbRc();
            drawContext2.getCanvas().save();
            drawContext2.getTransform().mo2529clipPathmtrdDE(Path, iM2047getDifferencertfAjoo);
            Path Path2 = AndroidPath_androidKt.Path();
            Path2.addOval(RectKt.m1857Rect3MmeM6k(j6, f10));
            int iM2048getIntersectrtfAjoo = companion.m2048getIntersectrtfAjoo();
            DrawContext drawContext3 = Canvas.getDrawContext();
            long jMo2527getSizeNHjbRc2 = drawContext3.mo2527getSizeNHjbRc();
            drawContext3.getCanvas().save();
            drawContext3.getTransform().mo2529clipPathmtrdDE(Path2, iM2048getIntersectrtfAjoo);
            float f11 = f4 + (f(state) % f3);
            long jOffset2 = OffsetKt.Offset(Canvas.mo305toPx0680j_4(f) - (Canvas.mo305toPx0680j_4(f2) / f7), Canvas.mo305toPx0680j_4(f) / f7);
            float fMo305toPx0680j_43 = Canvas.mo305toPx0680j_4(f2) * 0.75f;
            Brush.Companion companion2 = Brush.INSTANCE;
            Color.Companion companion3 = Color.INSTANCE;
            Brush brushM2012radialGradientP_VxKs$default = Brush.Companion.m2012radialGradientP_VxKs$default(companion2, CollectionsKt.listOf((Object[]) new Color[]{Color.m2049boximpl(companion3.m2088getDarkGray0d7_KjU()), Color.m2049boximpl(companion3.m2094getTransparent0d7_KjU())}), jOffset2, fMo305toPx0680j_43, 0, 8, (Object) null);
            DrawContext drawContext4 = Canvas.getDrawContext();
            long jMo2527getSizeNHjbRc3 = drawContext4.mo2527getSizeNHjbRc();
            drawContext4.getCanvas().save();
            drawContext4.getTransform().mo2533rotateUv8p0NA(f11, j6);
            float fM1818getXimpl = Offset.m1818getXimpl(jOffset2) - fMo305toPx0680j_43;
            float fM1819getYimpl = Offset.m1819getYimpl(jOffset2);
            float fM1818getXimpl2 = Offset.m1818getXimpl(jOffset2) + fMo305toPx0680j_43;
            float fM1819getYimpl2 = Offset.m1819getYimpl(jOffset2) + fMo305toPx0680j_43;
            int iM2048getIntersectrtfAjoo2 = companion.m2048getIntersectrtfAjoo();
            DrawContext drawContext5 = Canvas.getDrawContext();
            long jMo2527getSizeNHjbRc4 = drawContext5.mo2527getSizeNHjbRc();
            drawContext5.getCanvas().save();
            drawContext5.getTransform().mo2530clipRectN_I0leg(fM1818getXimpl, fM1819getYimpl, fM1818getXimpl2, fM1819getYimpl2, iM2048getIntersectrtfAjoo2);
            f8 = f5;
            j4 = j6;
            DrawScope.m2583drawCircleV9BoPsw$default(Canvas, brushM2012radialGradientP_VxKs$default, fMo305toPx0680j_43, jOffset2, 0.0f, null, null, 0, 120, null);
            drawContext5.getCanvas().restore();
            drawContext5.mo2528setSizeuvyYCjk(jMo2527getSizeNHjbRc4);
            drawContext4.getCanvas().restore();
            drawContext4.mo2528setSizeuvyYCjk(jMo2527getSizeNHjbRc3);
            drawContext3.getCanvas().restore();
            drawContext3.mo2528setSizeuvyYCjk(jMo2527getSizeNHjbRc2);
            drawContext2.getCanvas().restore();
            drawContext2.mo2528setSizeuvyYCjk(jMo2527getSizeNHjbRc);
        } else {
            f8 = f5;
            j4 = j6;
        }
        float fMax = f(state) > f3 ? Math.max(f(state) % f3, 1.0f) : f(state) % f3;
        DrawContext drawContext6 = Canvas.getDrawContext();
        long jMo2527getSizeNHjbRc5 = drawContext6.mo2527getSizeNHjbRc();
        drawContext6.getCanvas().save();
        drawContext6.getTransform().mo2533rotateUv8p0NA(f4, j4);
        if (brush != null) {
            float f12 = f8;
            j5 = jMo2527getSizeNHjbRc5;
            DrawScope.m2581drawArcillE91I$default(Canvas, brush, 0.0f, fMax, false, OffsetKt.Offset(Canvas.mo305toPx0680j_4(f2) / f7, Canvas.mo305toPx0680j_4(f2) / f7), androidx.compose.ui.geometry.SizeKt.Size(f12, f12), 0.0f, new Stroke(Canvas.mo305toPx0680j_4(f2), 0.0f, StrokeCap.INSTANCE.m2411getRoundKaPHkGw(), 0, null, 26, null), null, 0, 832, null);
            drawContext = drawContext6;
        } else {
            j5 = jMo2527getSizeNHjbRc5;
            float f13 = f8;
            drawContext = drawContext6;
            DrawScope.m2582drawArcyD3GUKo$default(Canvas, j2, 0.0f, fMax, false, OffsetKt.Offset(Canvas.mo305toPx0680j_4(f2) / f7, Canvas.mo305toPx0680j_4(f2) / f7), androidx.compose.ui.geometry.SizeKt.Size(f13, f13), 0.0f, new Stroke(Canvas.mo305toPx0680j_4(f2), 0.0f, StrokeCap.INSTANCE.m2411getRoundKaPHkGw(), 0, null, 26, null), null, 0, 832, null);
        }
        drawContext.getCanvas().restore();
        drawContext.mo2528setSizeuvyYCjk(j5);
        return Unit.INSTANCE;
    }

    public static final Unit e(float f, long j, long j2, Brush brush, int i, int i2, Composer composer, int i3) {
        c(f, j, j2, brush, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final float f(State<Float> state) {
        return state.getValue().floatValue();
    }

    public static final long h(float f) {
        double d = f;
        long j = (AudioStats.AUDIO_AMPLITUDE_NONE > d || d > 1.0d) ? d > 1.0d ? (long) (f * 600.0f) : 0L : 600L;
        return j > C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS ? C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS : j;
    }
}
