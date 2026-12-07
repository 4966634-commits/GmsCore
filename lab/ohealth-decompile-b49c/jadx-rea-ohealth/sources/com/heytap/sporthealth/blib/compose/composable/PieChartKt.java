package com.heytap.sporthealth.blib.compose.composable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.Log;
import android.util.Range;
import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.CubicBezierEasing;
import androidx.compose.animation.core.FloatTweenSpec;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.DarkThemeKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.CornerRadiusKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.geometry.SizeKt;
import androidx.compose.ui.graphics.AndroidCanvas_androidKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.PathEffect;
import androidx.compose.ui.graphics.StrokeCap;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.Fill;
import androidx.compose.ui.graphics.drawscope.Stroke;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.google.android.libraries.wear.companion.watchfaces.editor.LiveWatchFaceEditor;
import com.heytap.sporthealth.blib.compose.composable.PieChartKt;
import com.oplus.aiunit.core.ConfigPackage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000X\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u001a±\u0001\u0010\u0019\u001a\u00020\u00172 \u0010\u0005\u001a\u001c\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001\u0018\u00010\u00002\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000f2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00112\u0006\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00032\b\b\u0002\u0010\u0015\u001a\u00020\u00062\u0016\b\u0002\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0016H\u0007¢\u0006\u0004\b\u0019\u0010\u001a\u001ag\u0010\u001d\u001a\u00020\u00172\u001a\u0010\u0005\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u001b\u0018\u00010\u00002\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00032\b\b\u0002\u0010\u0015\u001a\u00020\u00062\b\b\u0002\u0010\u001c\u001a\u00020\fH\u0007¢\u0006\u0004\b\u001d\u0010\u001e\u001a'\u0010!\u001a\u00020\u00172\u0006\u0010\u001f\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u0003H\u0007¢\u0006\u0004\b!\u0010\"\u001a;\u0010)\u001a\u00020\u000f2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00020\u00002\u0006\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020\u00022\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00020'H\u0002¢\u0006\u0004\b)\u0010*¨\u0006/²\u0006\u000e\u0010+\u001a\u00020\u000f8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010,\u001a\u00020\f8\n@\nX\u008a\u008e\u0002²\u0006\f\u0010-\u001a\u00020\u00028\nX\u008a\u0084\u0002²\u0006\f\u0010.\u001a\u00020\u00028\nX\u008a\u0084\u0002²\u0006\u000e\u0010,\u001a\u00020\f8\n@\nX\u008a\u008e\u0002²\u0006\f\u0010-\u001a\u00020\u00028\nX\u008a\u0084\u0002²\u0006\u000e\u0010,\u001a\u00020\f8\n@\nX\u008a\u008e\u0002²\u0006\f\u0010-\u001a\u00020\u00028\nX\u008a\u0084\u0002"}, d2 = {"", "Lkotlin/Triple;", "", "Landroidx/compose/ui/graphics/Color;", "", "dataList", "Landroidx/compose/ui/unit/Dp;", "radiusDp", "strokeWidthDp", "piePaddingDp", "outStrokeDp", "outStrokePaddingDp", "", "showLabel", "tagLineStrokeDp", "", "parentWidthPx", "Landroidx/compose/runtime/MutableState;", "selectIndex", "bgColor", "emptyDataColor", "contentPadding", "Lkotlin/Function1;", "", "clickPositionCallback", "o", "(Ljava/util/List;FFFFFZFILandroidx/compose/runtime/MutableState;JJFLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;III)V", "Lkotlin/Pair;", "needAnimation", TtmlNode.TAG_P, "(Ljava/util/List;FFFJJFZLandroidx/compose/runtime/Composer;II)V", "size", "color", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(FFJLandroidx/compose/runtime/Composer;I)V", "angles", "", "touchAngle", "distance", "Landroid/util/Range;", "distanceRange", "H", "(Ljava/util/List;DFLandroid/util/Range;)I", "showSelectIndex", TtmlNode.START, "sweepPre", "alphaPre", "lib_ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPieChart.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PieChart.kt\ncom/heytap/sporthealth/blib/compose/composable/PieChartKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 5 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 6 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 7 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 8 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 9 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n*L\n1#1,452:1\n154#2:453\n154#2:486\n154#2:509\n154#2:563\n164#2:564\n154#2:566\n774#3:454\n865#3,2:455\n1563#3:461\n1634#3,3:462\n1563#3:468\n1634#3,3:469\n1563#3:472\n1634#3,3:473\n1563#3:476\n1634#3,3:477\n774#3:510\n865#3,2:511\n1563#3:514\n1634#3,3:515\n1563#3:518\n1634#3,3:519\n92#4:457\n51#4:494\n92#4:495\n51#4:496\n92#4:513\n92#4:531\n75#4:539\n1116#5,3:458\n1119#5,3:465\n1116#5,6:488\n1116#5,6:497\n1116#5,6:503\n1116#5,6:525\n1116#5,6:532\n1116#5,6:541\n1116#5,6:547\n74#6:480\n74#6:482\n74#6:483\n74#6:484\n74#6:485\n74#6:487\n74#6:522\n74#6:523\n74#6:524\n74#6:538\n74#6:540\n1#7:481\n81#8:553\n107#8,2:554\n81#8:556\n107#8,2:557\n81#8:559\n81#8:560\n81#8:569\n107#8,2:570\n81#8:572\n81#8:577\n107#8,2:578\n81#8:580\n121#9,2:561\n246#9:565\n123#9,2:567\n121#9,4:573\n121#9,4:581\n*S KotlinDebug\n*F\n+ 1 PieChart.kt\ncom/heytap/sporthealth/blib/compose/composable/PieChartKt\n*L\n79#1:453\n111#1:486\n314#1:509\n221#1:563\n239#1:564\n251#1:566\n87#1:454\n87#1:455,2\n94#1:461\n94#1:462,3\n95#1:468\n95#1:469,3\n96#1:472\n96#1:473,3\n100#1:476\n100#1:477,3\n320#1:510\n320#1:511,2\n326#1:514\n326#1:515,3\n327#1:518\n327#1:519,3\n90#1:457\n132#1:494\n132#1:495\n134#1:496\n322#1:513\n350#1:531\n405#1:539\n94#1:458,3\n94#1:465,3\n117#1:488,6\n135#1:497,6\n166#1:503,6\n341#1:525,6\n353#1:532,6\n409#1:541,6\n418#1:547,6\n104#1:480\n106#1:482\n108#1:483\n109#1:484\n111#1:485\n113#1:487\n334#1:522\n336#1:523\n338#1:524\n405#1:538\n407#1:540\n114#1:553\n114#1:554,2\n117#1:556\n117#1:557,2\n119#1:559\n124#1:560\n341#1:569\n341#1:570,2\n343#1:572\n409#1:577\n409#1:578,2\n411#1:580\n167#1:561,2\n241#1:565\n167#1:567,2\n354#1:573,4\n419#1:581,4\n*E\n"})
/* loaded from: classes10.dex */
public final class PieChartKt {
    public static final void A(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    public static final float B(State<Float> state) {
        return state.getValue().floatValue();
    }

    public static final float C(State<Float> state) {
        return state.getValue().floatValue();
    }

    public static final Unit D(float f, List list, float f2, float f3, List list2, float f4, float f5, float f6, long j, boolean z, int i, float f7, float f8, long j2, float f9, MutableState mutableState, State state, MutableState mutableState2, State state2, boolean z2, List list3, DrawScope drawScope) {
        float f10;
        Object obj;
        float f11 = f2;
        int i2 = i;
        DrawScope Canvas = drawScope;
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        Canvas.getDrawContext().getTransform().translate(f, f);
        A(mutableState, true);
        Iterator it = list.iterator();
        float f12 = 0.0f;
        Object obj2 = null;
        int i3 = 0;
        float f13 = 0.0f;
        Offset offset = null;
        while (it.hasNext()) {
            int i4 = i3 + 1;
            float fFloatValue = ((Number) it.next()).floatValue();
            float f14 = (fFloatValue / f11) * 360.0f;
            Log.d("draw", "startAngle=" + f13 + " ; sweepAngle:" + f14 + "  p:" + fFloatValue + "  sum:" + f11);
            float f15 = (float) 2;
            float f16 = f - (f3 / f15);
            long jM2069unboximpl = ((Color) list2.get(i3)).m2069unboximpl();
            float fB = (B(state) * f13) + f4;
            float fB2 = B(state) * f14;
            float f17 = -f16;
            long jOffset = OffsetKt.Offset(f17, f17);
            float f18 = f16 * f15;
            long jSize = SizeKt.Size(f18, f18);
            StrokeCap.Companion companion = StrokeCap.INSTANCE;
            int i5 = i3;
            float f19 = f13;
            float f20 = f12;
            DrawScope.m2582drawArcyD3GUKo$default(Canvas, jM2069unboximpl, fB, fB2, false, jOffset, jSize, 0.0f, new Stroke(f3, 20.0f, companion.m2410getButtKaPHkGw(), 0, null, 24, null), null, 0, 832, null);
            if (x(mutableState2) == i5) {
                float f21 = f + f5 + (f6 / f15);
                float f22 = -f21;
                float f23 = f21 * f15;
                Canvas = drawScope;
                DrawScope.m2582drawArcyD3GUKo$default(Canvas, j, f19 + f4, f14, false, OffsetKt.Offset(f22, f22), SizeKt.Size(f23, f23), C(state2), new Stroke(f6, 4.0f, companion.m2410getButtKaPHkGw(), 0, null, 24, null), null, 0, 768, null);
            } else {
                Canvas = drawScope;
            }
            if (!z || list.size() <= 1) {
                f10 = f20;
                obj = null;
                f13 = f19 + f14;
                f11 = f2;
                Canvas = drawScope;
                f12 = f10;
                i3 = i4;
                obj2 = obj;
                i2 = i;
            } else {
                float f24 = f + f5 + f6;
                double d = (float) ((((f19 + f4) + (f14 / f15)) * 3.141592653589793d) / 180.0f);
                float fCos = ((float) Math.cos(d)) * f24;
                float fSin = f24 * ((float) Math.sin(d));
                float f25 = (fCos > f20 ? i2 : -i2) / 2.0f;
                if (offset == null || Math.abs(Offset.m1819getYimpl(offset.getPackedValue()) - fSin) >= Canvas.mo305toPx0680j_4(Dp.m4370constructorimpl(25)) || Offset.m1818getXimpl(offset.getPackedValue()) * fCos <= f20) {
                    DrawScope.m2589drawLineNGM6Ib0$default(Canvas, ((Color) list2.get(i5)).m2069unboximpl(), OffsetKt.Offset(fCos, fSin), OffsetKt.Offset(f25, fSin), Canvas.mo305toPx0680j_4(f7), companion.m2410getButtKaPHkGw(), PathEffect.INSTANCE.cornerPathEffect(f), C(state2), null, 0, RendererCapabilities.DECODER_SUPPORT_MASK, null);
                    Offset offsetM1807boximpl = Offset.m1807boximpl(OffsetKt.Offset(fCos, fSin));
                    float f26 = f8 / f15;
                    long jOffset2 = OffsetKt.Offset(f25 + f26, (fSin - f26) - Canvas.mo305toPx0680j_4(Dp.m4370constructorimpl((float) 9.5d)));
                    Canvas nativeCanvas = AndroidCanvas_androidKt.getNativeCanvas(Canvas.getDrawContext().getCanvas());
                    Paint paint = new Paint();
                    paint.setTextSize(Canvas.mo304toPxR2X_6o(TextUnitKt.getSp(12)));
                    paint.setColor(android.graphics.Color.parseColor(z2 ? "#99FFFFFF" : "#99000000"));
                    paint.setTextAlign(Paint.Align.CENTER);
                    float fMeasureText = paint.measureText((String) list3.get(i5));
                    if (fCos > f20) {
                        jOffset2 = Offset.m1822minusMKHz9U(jOffset2, OffsetKt.Offset(Canvas.mo305toPx0680j_4(Dp.m4370constructorimpl(10)) + fMeasureText, f20));
                    }
                    paint.setAlpha((int) (C(state2) * 255));
                    nativeCanvas.drawText((String) list3.get(i5), Offset.m1818getXimpl(jOffset2) + f8 + (fMeasureText / f15), Offset.m1819getYimpl(jOffset2) + f26, paint);
                    f10 = 0.0f;
                    obj = null;
                    DrawScope.m2599drawRoundRectuAw5IA$default(Canvas, ((Color) list2.get(i5)).m2069unboximpl(), Offset.m1822minusMKHz9U(jOffset2, OffsetKt.Offset(f26, f26)), SizeKt.Size(f8, f8), CornerRadiusKt.CornerRadius$default(f26, 0.0f, 2, null), Fill.INSTANCE, C(state2), null, 0, 192, null);
                    offset = offsetM1807boximpl;
                    f13 = f19 + f14;
                    f11 = f2;
                    Canvas = drawScope;
                    f12 = f10;
                    i3 = i4;
                    obj2 = obj;
                    i2 = i;
                } else {
                    f13 = f19 + f14;
                    f11 = f2;
                    f12 = f20;
                    i3 = i4;
                    obj2 = null;
                }
            }
        }
        float f27 = f12;
        float f28 = 180.0f;
        if (list.size() > 1) {
            Iterator it2 = list.iterator();
            float f29 = f27;
            while (it2.hasNext()) {
                float fFloatValue2 = (((Number) it2.next()).floatValue() / f2) * 360.0f;
                double dB = (float) (((f4 + (B(state) * f29)) * 3.141592653589793d) / f28);
                float f30 = f - f3;
                DrawScope.m2589drawLineNGM6Ib0$default(drawScope, j2, OffsetKt.Offset(((float) Math.cos(dB)) * f, ((float) Math.sin(dB)) * f), OffsetKt.Offset(((float) Math.cos(dB)) * f30, ((float) Math.sin(dB)) * f30), f9, StrokeCap.INSTANCE.m2410getButtKaPHkGw(), PathEffect.INSTANCE.cornerPathEffect(f), 0.0f, null, 0, 448, null);
                f29 += fFloatValue2;
                f28 = f28;
            }
        }
        float f31 = -f;
        drawScope.getDrawContext().getTransform().translate(f31, f31);
        return Unit.INSTANCE;
    }

    public static final Unit E(List list, float f, float f2, float f3, float f4, float f5, boolean z, float f6, int i, MutableState mutableState, long j, long j2, float f7, Function1 function1, int i2, int i3, int i4, Composer composer, int i5) {
        o(list, f, f2, f3, f4, f5, z, f6, i, mutableState, j, j2, f7, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), RecomposeScopeImplKt.updateChangedFlags(i3), i4);
        return Unit.INSTANCE;
    }

    public static final int H(List<Float> list, double d, float f, Range<Float> range) {
        Log.d("getPositionFromAngle", "touchAngle=" + d + "; anglesSize=" + list.size());
        if (!range.contains((Range<Float>) Float.valueOf(f))) {
            Log.d("getPositionFromAngle", "outside range distance=" + f + "; range=" + range);
            return -1;
        }
        Iterator<T> it = list.iterator();
        float f2 = 0.0f;
        int i = 0;
        while (it.hasNext()) {
            int i2 = i + 1;
            float fFloatValue = ((Number) it.next()).floatValue();
            Log.d("getPositionFromAngle", "index=" + i + "; angle=" + fFloatValue);
            f2 += fFloatValue;
            if (d <= f2) {
                return i;
            }
            i = i2;
        }
        return -1;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void i(final float f, final float f2, final long j, @Nullable Composer composer, final int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1898019080);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(f) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(f2) ? 32 : 16;
        }
        if ((i & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i2 |= composerStartRestartGroup.changed(j) ? 256 : 128;
        }
        if ((i2 & 147) == 146 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1898019080, i2, -1, "com.heytap.sporthealth.blib.compose.composable.EmptyPieChart (PieChart.kt:401)");
            }
            final float fMo305toPx0680j_4 = ((Density) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalDensity())).mo305toPx0680j_4(Dp.m4370constructorimpl(f / 2));
            final float fMo305toPx0680j_42 = ((Density) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalDensity())).mo305toPx0680j_4(f2);
            composerStartRestartGroup.startReplaceableGroup(1849434622);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion = Composer.INSTANCE;
            if (objRememberedValue == companion.getEmpty()) {
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            final MutableState mutableState = (MutableState) objRememberedValue;
            composerStartRestartGroup.endReplaceableGroup();
            final State<Float> stateAnimateFloatAsState = AnimateAsStateKt.animateFloatAsState(j(mutableState) ? 1.0f : 0.0f, new FloatTweenSpec(800, 0, null, 6, null), 0.0f, null, null, composerStartRestartGroup, FloatTweenSpec.$stable << 3, 28);
            Modifier modifierM603size3ABfNKs = androidx.compose.foundation.layout.SizeKt.m603size3ABfNKs(Modifier.INSTANCE, f);
            composerStartRestartGroup.startReplaceableGroup(-1224400529);
            final float f3 = -90.0f;
            boolean zChanged = ((i2 & 896) == 256) | composerStartRestartGroup.changed(fMo305toPx0680j_4) | composerStartRestartGroup.changed(fMo305toPx0680j_42) | composerStartRestartGroup.changed(-90.0f) | composerStartRestartGroup.changed(stateAnimateFloatAsState);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue2 == companion.getEmpty()) {
                Function1 function1 = new Function1() { // from class: com.oplus.aiunit.vision.zne
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return PieChartKt.m(fMo305toPx0680j_4, fMo305toPx0680j_42, j, f3, mutableState, stateAnimateFloatAsState, (DrawScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(function1);
                objRememberedValue2 = function1;
            }
            composerStartRestartGroup.endReplaceableGroup();
            CanvasKt.Canvas(modifierM603size3ABfNKs, (Function1) objRememberedValue2, composerStartRestartGroup, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.aoe
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PieChartKt.n(f, f2, j, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final boolean j(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    public static final void k(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    public static final float l(State<Float> state) {
        return state.getValue().floatValue();
    }

    public static final Unit m(float f, float f2, long j, float f3, MutableState mutableState, State state, DrawScope Canvas) {
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        Canvas.getDrawContext().getTransform().translate(f, f);
        k(mutableState, true);
        float f4 = 2;
        float f5 = f - (f2 / f4);
        float f6 = -f5;
        float f7 = f5 * f4;
        DrawScope.m2582drawArcyD3GUKo$default(Canvas, j, f3, LiveWatchFaceEditor.DEFAULT_PREVIEW_SIZE * l(state), false, OffsetKt.Offset(f6, f6), SizeKt.Size(f7, f7), 0.0f, new Stroke(f2, 20.0f, StrokeCap.INSTANCE.m2410getButtKaPHkGw(), 0, null, 24, null), null, 0, 832, null);
        float f8 = -f;
        Canvas.getDrawContext().getTransform().translate(f8, f8);
        return Unit.INSTANCE;
    }

    public static final Unit n(float f, float f2, long j, int i, Composer composer, int i2) {
        i(f, f2, j, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void o(@Nullable final List<Triple<Float, Color, String>> list, final float f, final float f2, final float f3, final float f4, final float f5, final boolean z, final float f6, final int i, @NotNull final MutableState<Integer> selectIndex, final long j, final long j2, float f7, @Nullable Function1<? super Integer, Unit> function1, @Nullable Composer composer, final int i2, final int i3, final int i4) {
        int i5;
        int i6;
        Function1<? super Integer, Unit> function12;
        int i7;
        int i8;
        float f8;
        List listEmptyList;
        float f9;
        State<Float> state;
        float f10;
        State<Float> state2;
        Composer composer2;
        boolean z2;
        State<Float> state3;
        float f11;
        long j3;
        final float f12;
        int i9;
        Function1<? super Integer, Unit> function13;
        float f13;
        float f14;
        Modifier modifier;
        final float f15;
        final Function1<? super Integer, Unit> function14;
        Function2<? super Composer, ? super Integer, Unit> function2;
        ScopeUpdateScope scopeUpdateScope;
        Intrinsics.checkNotNullParameter(selectIndex, "selectIndex");
        Composer composerStartRestartGroup = composer.startRestartGroup(1107873687);
        int i10 = (i2 & 6) == 0 ? (composerStartRestartGroup.changedInstance(list) ? 4 : 2) | i2 : i2;
        if ((i2 & 48) == 0) {
            i10 |= composerStartRestartGroup.changed(f) ? 32 : 16;
        }
        if ((i2 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i10 |= composerStartRestartGroup.changed(f2) ? 256 : 128;
        }
        if ((i2 & ConfigPackage.FRAME_SIZE_4) == 0) {
            i10 |= composerStartRestartGroup.changed(f3) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i10 |= composerStartRestartGroup.changed(f4) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i10 |= composerStartRestartGroup.changed(f5) ? 131072 : 65536;
        }
        if ((1572864 & i2) == 0) {
            i10 |= composerStartRestartGroup.changed(z) ? 1048576 : 524288;
        }
        if ((i2 & 12582912) == 0) {
            i10 |= composerStartRestartGroup.changed(f6) ? 8388608 : 4194304;
        }
        if ((i2 & 100663296) == 0) {
            i10 |= composerStartRestartGroup.changed(i) ? 67108864 : 33554432;
        }
        if ((i2 & 805306368) == 0) {
            i10 |= composerStartRestartGroup.changed(selectIndex) ? 536870912 : 268435456;
        }
        int i11 = (i3 & 6) == 0 ? i3 | (composerStartRestartGroup.changed(j) ? 4 : 2) : i3;
        int i12 = i10;
        if ((i3 & 48) == 0) {
            i11 |= composerStartRestartGroup.changed(j2) ? 32 : 16;
        }
        int i13 = i11;
        int i14 = i4 & 4096;
        if (i14 != 0) {
            i5 = i13 | RendererCapabilities.DECODER_SUPPORT_MASK;
        } else {
            int i15 = i13;
            if ((i3 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
                i15 |= composerStartRestartGroup.changed(f7) ? 256 : 128;
            }
            i5 = i15;
        }
        int i16 = i4 & 8192;
        if (i16 != 0) {
            i6 = i5 | ConfigPackage.FRAME_SIZE_4;
        } else {
            int i17 = i5;
            if ((i3 & ConfigPackage.FRAME_SIZE_4) == 0) {
                i17 |= composerStartRestartGroup.changedInstance(function1) ? 2048 : 1024;
            }
            i6 = i17;
        }
        if ((i12 & 306783379) == 306783378 && (i6 & 1171) == 1170 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            f15 = f7;
            function14 = function1;
        } else {
            int i18 = 0;
            float fM4370constructorimpl = i14 != 0 ? Dp.m4370constructorimpl(0) : f7;
            Function1<? super Integer, Unit> function15 = i16 != 0 ? null : function1;
            if (ComposerKt.isTraceInProgress()) {
                function12 = function15;
                i7 = i12;
                ComposerKt.traceEventStart(1107873687, i7, i6, "com.heytap.sporthealth.blib.compose.composable.PieChart (PieChart.kt:80)");
                i18 = 0;
            } else {
                function12 = function15;
                i7 = i12;
            }
            boolean zIsSystemInDarkTheme = DarkThemeKt.isSystemInDarkTheme(composerStartRestartGroup, i18);
            if (list != null) {
                f8 = 0.0f;
                listEmptyList = new ArrayList();
                for (Object obj : list) {
                    int i19 = i7;
                    if (((Number) ((Triple) obj).getFirst()).floatValue() > 0.0f) {
                        listEmptyList.add(obj);
                    }
                    i7 = i19;
                }
                i8 = i7;
            } else {
                i8 = i7;
                f8 = 0.0f;
                listEmptyList = CollectionsKt.emptyList();
            }
            if (listEmptyList.isEmpty()) {
                composerStartRestartGroup.startReplaceableGroup(2136965333);
                Log.d("PieChart", "dataList is empty return()");
                i(Dp.m4370constructorimpl(2 * f), f2, j2, composerStartRestartGroup, ((i8 >> 3) & 112) | ((i6 << 3) & 896));
                composerStartRestartGroup.endReplaceableGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final float f16 = fM4370constructorimpl;
                    final Function1<? super Integer, Unit> function16 = function12;
                    function2 = new Function2() { // from class: com.oplus.aiunit.vision.wne
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            return PieChartKt.w(list, f, f2, f3, f4, f5, z, f6, i, selectIndex, j, j2, f16, function16, i2, i3, i4, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    };
                    scopeUpdateScope = scopeUpdateScopeEndRestartGroup;
                    scopeUpdateScope.updateScope(function2);
                }
                return;
            }
            float f17 = fM4370constructorimpl;
            Function1<? super Integer, Unit> function17 = function12;
            composerStartRestartGroup.startReplaceableGroup(2133889451);
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.startReplaceableGroup(1849434622);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                List list2 = listEmptyList;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    arrayList.add(Float.valueOf(((Number) ((Triple) it.next()).getFirst()).floatValue()));
                }
                composerStartRestartGroup.updateRememberedValue(arrayList);
                objRememberedValue = arrayList;
            }
            List list3 = (List) objRememberedValue;
            composerStartRestartGroup.endReplaceableGroup();
            List list4 = listEmptyList;
            final ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list4, 10));
            Iterator it2 = list4.iterator();
            while (it2.hasNext()) {
                arrayList2.add(Color.m2049boximpl(((Color) ((Triple) it2.next()).getSecond()).m2069unboximpl()));
            }
            final ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list4, 10));
            Iterator it3 = list4.iterator();
            while (it3.hasNext()) {
                arrayList3.add((String) ((Triple) it3.next()).getThird());
            }
            List list5 = list3;
            final float fSumOfFloat = CollectionsKt.sumOfFloat(list5);
            ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list5, 10));
            Iterator it4 = list5.iterator();
            while (it4.hasNext()) {
                arrayList4.add(Float.valueOf((((Number) it4.next()).floatValue() / fSumOfFloat) * 360.0f));
            }
            float fMo305toPx0680j_4 = ((Density) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalDensity())).mo305toPx0680j_4(f);
            float fMo305toPx0680j_42 = ((Density) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalDensity())).mo305toPx0680j_4(f2);
            final float fMo305toPx0680j_43 = ((Density) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalDensity())).mo305toPx0680j_4(f4);
            final float fMo305toPx0680j_44 = ((Density) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalDensity())).mo305toPx0680j_4(f5);
            long jM2069unboximpl = ((Color) CollectionsKt.first((List) arrayList2)).m2069unboximpl();
            float f18 = 2;
            long jM2058copywmQWz5c$default = Color.m2058copywmQWz5c$default(jM2069unboximpl, Color.m2061getAlphaimpl(jM2069unboximpl) / f18, 0.0f, 0.0f, 0.0f, 14, null);
            float fMo305toPx0680j_45 = ((Density) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalDensity())).mo305toPx0680j_4(Dp.m4370constructorimpl(6));
            float fMo305toPx0680j_46 = ((Density) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalDensity())).mo305toPx0680j_4(f3);
            composerStartRestartGroup.startReplaceableGroup(1849434622);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion = Composer.INSTANCE;
            if (objRememberedValue2 == companion.getEmpty()) {
                f9 = fMo305toPx0680j_46;
                objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            } else {
                f9 = fMo305toPx0680j_46;
            }
            final MutableState mutableState = (MutableState) objRememberedValue2;
            composerStartRestartGroup.endReplaceableGroup();
            final float f19 = f9;
            List list6 = list3;
            State<Float> stateAnimateFloatAsState = AnimateAsStateKt.animateFloatAsState(z(mutableState) ? 1.0f : f8, AnimationSpecKt.tween$default(750, 0, new CubicBezierEasing(0.2f, f8, 0.2f, 1.0f), 2, null), 0.0f, null, null, composerStartRestartGroup, 48, 28);
            if (z(mutableState)) {
                state = stateAnimateFloatAsState;
                f10 = 1.0f;
            } else {
                state = stateAnimateFloatAsState;
                f10 = 0.0f;
            }
            State<Float> state4 = state;
            State<Float> stateAnimateFloatAsState2 = AnimateAsStateKt.animateFloatAsState(f10, AnimationSpecKt.tween(500, 500, new CubicBezierEasing(0.2f, 0.0f, 0.2f, 1.0f)), 0.0f, null, null, composerStartRestartGroup, 48, 28);
            Log.d("PieChart", "onRecompose()");
            Modifier modifierM554padding3ABfNKs = PaddingKt.m554padding3ABfNKs(BackgroundKt.m202backgroundbw27NRU$default(androidx.compose.foundation.layout.SizeKt.m603size3ABfNKs(Modifier.INSTANCE, Dp.m4370constructorimpl(Dp.m4370constructorimpl(Dp.m4370constructorimpl(f + f4) + f3) * f18)), j, null, 2, null), Dp.m4370constructorimpl(Dp.m4370constructorimpl(f4 + f3) + f17));
            Unit unit = Unit.INSTANCE;
            composerStartRestartGroup.startReplaceableGroup(-1224400529);
            int i20 = i8 & 1879048192;
            boolean zChanged = composerStartRestartGroup.changed(fMo305toPx0680j_4) | composerStartRestartGroup.changed(-90.0f) | composerStartRestartGroup.changedInstance(arrayList4) | composerStartRestartGroup.changed(fMo305toPx0680j_42) | composerStartRestartGroup.changedInstance(list6) | (i20 == 536870912) | ((i6 & 7168) == 2048);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue3 == companion.getEmpty()) {
                state2 = stateAnimateFloatAsState2;
                composer2 = composerStartRestartGroup;
                z2 = zIsSystemInDarkTheme;
                state3 = state4;
                f11 = fMo305toPx0680j_45;
                j3 = jM2058copywmQWz5c$default;
                f12 = fMo305toPx0680j_42;
                i9 = i6;
                PieChartKt$PieChart$5$1 pieChartKt$PieChart$5$1 = new PieChartKt$PieChart$5$1(fMo305toPx0680j_4, -90.0f, arrayList4, f12, list6, function17, selectIndex, null);
                function13 = function17;
                f13 = -90.0f;
                f14 = fMo305toPx0680j_4;
                list6 = list6;
                composer2.updateRememberedValue(pieChartKt$PieChart$5$1);
                objRememberedValue3 = pieChartKt$PieChart$5$1;
            } else {
                state2 = stateAnimateFloatAsState2;
                composer2 = composerStartRestartGroup;
                f12 = fMo305toPx0680j_42;
                z2 = zIsSystemInDarkTheme;
                state3 = state4;
                f11 = fMo305toPx0680j_45;
                j3 = jM2058copywmQWz5c$default;
                f13 = -90.0f;
                function13 = function17;
                i9 = i6;
                f14 = fMo305toPx0680j_4;
            }
            composer2.endReplaceableGroup();
            Modifier modifierPointerInput = SuspendingPointerInputFilterKt.pointerInput(modifierM554padding3ABfNKs, unit, (Function2<? super PointerInputScope, ? super Continuation<? super Unit>, ? extends Object>) objRememberedValue3);
            composer2.startReplaceableGroup(-1224400529);
            final long j4 = j3;
            boolean zChanged2 = composer2.changed(f14) | composer2.changedInstance(list6) | composer2.changed(fSumOfFloat) | composer2.changed(f12) | composer2.changedInstance(arrayList2) | composer2.changed(state3) | composer2.changed(f13) | (i20 == 536870912) | composer2.changed(fMo305toPx0680j_44) | composer2.changed(fMo305toPx0680j_43) | composer2.changed(state2) | composer2.changed(j4) | ((i8 & 3670016) == 1048576) | ((i8 & 234881024) == 67108864) | ((i8 & 29360128) == 8388608);
            final float f20 = f11;
            final boolean z3 = z2;
            final List list7 = list6;
            boolean zChanged3 = ((i9 & 14) == 4) | zChanged2 | composer2.changed(f20) | composer2.changed(z3) | composer2.changedInstance(arrayList3) | composer2.changed(f19);
            Object objRememberedValue4 = composer2.rememberedValue();
            if (zChanged3 || objRememberedValue4 == companion.getEmpty()) {
                final float f21 = f14;
                final State<Float> state5 = state3;
                final State<Float> state6 = state2;
                modifier = modifierPointerInput;
                final float f22 = -90.0f;
                Function1 function18 = new Function1() { // from class: com.oplus.aiunit.vision.xne
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return PieChartKt.D(f21, list7, fSumOfFloat, f12, arrayList2, f22, fMo305toPx0680j_44, fMo305toPx0680j_43, j4, z, i, f6, f20, j, f19, mutableState, state5, selectIndex, state6, z3, arrayList3, (DrawScope) obj2);
                    }
                };
                composerStartRestartGroup = composer2;
                composerStartRestartGroup.updateRememberedValue(function18);
                objRememberedValue4 = function18;
            } else {
                composerStartRestartGroup = composer2;
                modifier = modifierPointerInput;
            }
            composerStartRestartGroup.endReplaceableGroup();
            CanvasKt.Canvas(modifier, (Function1) objRememberedValue4, composerStartRestartGroup, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            f15 = f17;
            function14 = function13;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup2 != null) {
            function2 = new Function2() { // from class: com.oplus.aiunit.vision.yne
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return PieChartKt.E(list, f, f2, f3, f4, f5, z, f6, i, selectIndex, j, j2, f15, function14, i2, i3, i4, (Composer) obj2, ((Integer) obj3).intValue());
                }
            };
            scopeUpdateScope = scopeUpdateScopeEndRestartGroup2;
            scopeUpdateScope.updateScope(function2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0309  */
    /* JADX WARN: Removed duplicated region for block: B:140:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x012a  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void p(@Nullable final List<Pair<Float, Color>> list, final float f, final float f2, final float f3, final long j, final long j2, float f4, boolean z, @Nullable Composer composer, final int i, final int i2) {
        float f5;
        int i3;
        boolean z2;
        List listEmptyList;
        int i4;
        float f6;
        final float f7;
        final boolean z3;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1493802876);
        int i5 = (i & 6) == 0 ? (composerStartRestartGroup.changedInstance(list) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i5 |= composerStartRestartGroup.changed(f) ? 32 : 16;
        }
        if ((i & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i5 |= composerStartRestartGroup.changed(f2) ? 256 : 128;
        }
        if ((i & ConfigPackage.FRAME_SIZE_4) == 0) {
            i5 |= composerStartRestartGroup.changed(f3) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i5 |= composerStartRestartGroup.changed(j) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i5 |= composerStartRestartGroup.changed(j2) ? 131072 : 65536;
        }
        int i6 = i2 & 64;
        if (i6 == 0) {
            if ((1572864 & i) == 0) {
                f5 = f4;
                i5 |= composerStartRestartGroup.changed(f5) ? 1048576 : 524288;
            }
            i3 = i2 & 128;
            if (i3 == 0) {
                i5 |= 12582912;
                z2 = z;
            } else {
                z2 = z;
                if ((i & 12582912) == 0) {
                    i5 |= composerStartRestartGroup.changed(z2) ? 8388608 : 4194304;
                }
            }
            if ((i5 & 4793491) == 4793490 || !composerStartRestartGroup.getSkipping()) {
                float fM4370constructorimpl = i6 == 0 ? Dp.m4370constructorimpl(0) : f5;
                boolean z4 = i3 == 0 ? true : z2;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1493802876, i5, -1, "com.heytap.sporthealth.blib.compose.composable.PieChartWithStatic (PieChart.kt:315)");
                }
                if (list == null) {
                    listEmptyList = new ArrayList();
                    for (Object obj : list) {
                        if (((Number) ((Pair) obj).getFirst()).floatValue() > 0.0f) {
                            listEmptyList.add(obj);
                        }
                    }
                } else {
                    listEmptyList = CollectionsKt.emptyList();
                }
                if (!listEmptyList.isEmpty()) {
                    composerStartRestartGroup.startReplaceableGroup(-1724912448);
                    i(Dp.m4370constructorimpl(2 * f), f2, j2, composerStartRestartGroup, ((i5 >> 3) & 112) | ((i5 >> 9) & 896));
                    composerStartRestartGroup.endReplaceableGroup();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup2 != null) {
                        final boolean z5 = z4;
                        final float f8 = fM4370constructorimpl;
                        scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.boe
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj2, Object obj3) {
                                return PieChartKt.q(list, f, f2, f3, j, j2, f8, z5, i, i2, (Composer) obj2, ((Integer) obj3).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                composerStartRestartGroup.startReplaceableGroup(-1737786562);
                composerStartRestartGroup.endReplaceableGroup();
                List list2 = listEmptyList;
                final ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    arrayList.add(Float.valueOf(((Number) ((Pair) it.next()).getFirst()).floatValue()));
                }
                final ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                Iterator it2 = list2.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(Color.m2049boximpl(((Color) ((Pair) it2.next()).getSecond()).m2069unboximpl()));
                }
                final float fSumOfFloat = CollectionsKt.sumOfFloat(arrayList);
                final float fMo305toPx0680j_4 = ((Density) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalDensity())).mo305toPx0680j_4(f);
                final float fMo305toPx0680j_42 = ((Density) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalDensity())).mo305toPx0680j_4(f2);
                final float fMo305toPx0680j_43 = ((Density) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalDensity())).mo305toPx0680j_4(f3);
                composerStartRestartGroup.startReplaceableGroup(1849434622);
                Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                Composer.Companion companion = Composer.INSTANCE;
                if (objRememberedValue == companion.getEmpty()) {
                    objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(!z4), null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                final MutableState mutableState = (MutableState) objRememberedValue;
                composerStartRestartGroup.endReplaceableGroup();
                if (r(mutableState)) {
                    i4 = i5;
                    f6 = 1.0f;
                } else {
                    i4 = i5;
                    f6 = 0.0f;
                }
                final State<Float> stateAnimateFloatAsState = AnimateAsStateKt.animateFloatAsState(f6, AnimationSpecKt.tween$default(750, 0, new CubicBezierEasing(0.2f, 0.0f, 0.2f, 1.0f), 2, null), 0.0f, null, null, composerStartRestartGroup, 48, 28);
                composerStartRestartGroup = composerStartRestartGroup;
                Modifier modifierM554padding3ABfNKs = PaddingKt.m554padding3ABfNKs(BackgroundKt.m202backgroundbw27NRU$default(androidx.compose.foundation.layout.SizeKt.m603size3ABfNKs(Modifier.INSTANCE, Dp.m4370constructorimpl(2 * f)), j, null, 2, null), fM4370constructorimpl);
                composerStartRestartGroup.startReplaceableGroup(-1224400529);
                boolean zChanged = composerStartRestartGroup.changed(fMo305toPx0680j_4) | composerStartRestartGroup.changedInstance(arrayList) | composerStartRestartGroup.changed(fSumOfFloat) | composerStartRestartGroup.changed(fMo305toPx0680j_42) | composerStartRestartGroup.changedInstance(arrayList2) | composerStartRestartGroup.changed(stateAnimateFloatAsState) | composerStartRestartGroup.changed(-90.0f) | ((i4 & 57344) == 16384) | composerStartRestartGroup.changed(fMo305toPx0680j_43);
                Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (zChanged || objRememberedValue2 == companion.getEmpty()) {
                    final float f9 = -90.0f;
                    objRememberedValue2 = new Function1() { // from class: com.oplus.aiunit.vision.coe
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return PieChartKt.u(fMo305toPx0680j_4, arrayList, fSumOfFloat, fMo305toPx0680j_42, arrayList2, f9, j, fMo305toPx0680j_43, mutableState, stateAnimateFloatAsState, (DrawScope) obj2);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                composerStartRestartGroup.endReplaceableGroup();
                CanvasKt.Canvas(modifierM554padding3ABfNKs, (Function1) objRememberedValue2, composerStartRestartGroup, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                f7 = fM4370constructorimpl;
                z3 = z4;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                z3 = z2;
                f7 = f5;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup == null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.doe
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return PieChartKt.v(list, f, f2, f3, j, j2, f7, z3, i, i2, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                });
                return;
            }
            return;
        }
        i5 |= 1572864;
        f5 = f4;
        i3 = i2 & 128;
        if (i3 == 0) {
        }
        if ((i5 & 4793491) == 4793490) {
            if (i6 == 0) {
            }
            if (i3 == 0) {
            }
            if (ComposerKt.isTraceInProgress()) {
            }
            if (list == null) {
            }
            if (!listEmptyList.isEmpty()) {
            }
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
        }
    }

    public static final Unit q(List list, float f, float f2, float f3, long j, long j2, float f4, boolean z, int i, int i2, Composer composer, int i3) {
        p(list, f, f2, f3, j, j2, f4, z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final boolean r(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    public static final void s(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    public static final float t(State<Float> state) {
        return state.getValue().floatValue();
    }

    public static final Unit u(float f, List list, float f2, float f3, List list2, float f4, long j, float f5, MutableState mutableState, State state, DrawScope drawScope) {
        DrawScope Canvas = drawScope;
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        Canvas.getDrawContext().getTransform().translate(f, f);
        s(mutableState, true);
        Iterator it = list.iterator();
        float f6 = 0.0f;
        int i = 0;
        float f7 = 0.0f;
        while (it.hasNext()) {
            float fFloatValue = (((Number) it.next()).floatValue() / f2) * 360.0f;
            float f8 = 2;
            float f9 = f - (f3 / f8);
            float f10 = -f9;
            float f11 = f9 * f8;
            DrawScope.m2582drawArcyD3GUKo$default(Canvas, ((Color) list2.get(i)).m2069unboximpl(), (t(state) * f7) + f4, t(state) * fFloatValue, false, OffsetKt.Offset(f10, f10), SizeKt.Size(f11, f11), 0.0f, new Stroke(f3, 20.0f, StrokeCap.INSTANCE.m2410getButtKaPHkGw(), 0, null, 24, null), null, 0, 832, null);
            f7 += fFloatValue;
            Canvas = drawScope;
            i++;
        }
        if (list.size() > 1) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                float fFloatValue2 = (((Number) it2.next()).floatValue() / f2) * 360.0f;
                double dT = (float) (((f4 + (t(state) * f6)) * 3.141592653589793d) / 180.0f);
                float f12 = f - f3;
                DrawScope.m2589drawLineNGM6Ib0$default(drawScope, j, OffsetKt.Offset(((float) Math.cos(dT)) * f, ((float) Math.sin(dT)) * f), OffsetKt.Offset(((float) Math.cos(dT)) * f12, ((float) Math.sin(dT)) * f12), f5, StrokeCap.INSTANCE.m2410getButtKaPHkGw(), PathEffect.INSTANCE.cornerPathEffect(f), 0.0f, null, 0, 448, null);
                f6 += fFloatValue2;
            }
        }
        float f13 = -f;
        drawScope.getDrawContext().getTransform().translate(f13, f13);
        return Unit.INSTANCE;
    }

    public static final Unit v(List list, float f, float f2, float f3, long j, long j2, float f4, boolean z, int i, int i2, Composer composer, int i3) {
        p(list, f, f2, f3, j, j2, f4, z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final Unit w(List list, float f, float f2, float f3, float f4, float f5, boolean z, float f6, int i, MutableState mutableState, long j, long j2, float f7, Function1 function1, int i2, int i3, int i4, Composer composer, int i5) {
        o(list, f, f2, f3, f4, f5, z, f6, i, mutableState, j, j2, f7, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), RecomposeScopeImplKt.updateChangedFlags(i3), i4);
        return Unit.INSTANCE;
    }

    public static final int x(MutableState<Integer> mutableState) {
        return mutableState.getValue().intValue();
    }

    public static final void y(MutableState<Integer> mutableState, int i) {
        mutableState.setValue(Integer.valueOf(i));
    }

    public static final boolean z(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }
}
