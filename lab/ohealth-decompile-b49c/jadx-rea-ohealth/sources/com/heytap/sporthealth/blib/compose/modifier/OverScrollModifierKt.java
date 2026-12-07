package com.heytap.sporthealth.blib.compose.modifier;

import androidx.compose.runtime.Composable;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Stable;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher;
import androidx.compose.ui.input.nestedscroll.NestedScrollModifierKt;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.sporthealth.blib.compose.modifier.OverScrollModifierKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000,\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\u001a)\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a·\u0001\u0010\u0014\u001a\u00020\u0006*\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u000728\b\u0002\u0010\f\u001a2\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u0001\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u0002\u0012\u0004\u0012\u00020\u00000\t2\b\b\u0002\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u000e\u001a\u00020\u00002%\b\u0002\u0010\u0012\u001a\u001f\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u000f2%\b\u0002\u0010\u0013\u001a\u001f\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u000f¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0017²\u0006\u000e\u0010\u0016\u001a\u00020\u00008\n@\nX\u008a\u008e\u0002"}, d2 = {"", "currentOffset", "newOffset", TtmlNode.TAG_P, CmcdData.OBJECT_TYPE_MANIFEST, "(FFF)F", "Landroidx/compose/ui/Modifier;", "", "nestedScrollToParent", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "scrollEasing", "springStiff", "springDamp", "Lkotlin/Function1;", TypedValues.CycleType.S_WAVE_OFFSET, "", "offsetChange", "totalOffsetChange", "f", "(Landroidx/compose/ui/Modifier;ZLkotlin/jvm/functions/Function2;FFLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/Modifier;", "overscrollY", "lib_ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOverScrollModifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OverScrollModifier.kt\ncom/heytap/sporthealth/blib/compose/modifier/OverScrollModifierKt\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,202:1\n81#2:203\n107#2,2:204\n1116#3,6:206\n1116#3,6:212\n1116#3,6:218\n1116#3,6:224\n1116#3,6:230\n*S KotlinDebug\n*F\n+ 1 OverScrollModifier.kt\ncom/heytap/sporthealth/blib/compose/modifier/OverScrollModifierKt\n*L\n85#1:203\n85#1:204,2\n82#1:206,6\n84#1:212,6\n85#1:218,6\n87#1:224,6\n201#1:230,6\n*E\n"})
/* loaded from: classes10.dex */
public final class OverScrollModifierKt {
    @NotNull
    public static final Modifier f(@NotNull Modifier modifier, final boolean z, @NotNull final Function2<? super Float, ? super Float, Float> scrollEasing, final float f, final float f2, @Nullable final Function1<? super Float, Unit> function1, @Nullable final Function1<? super Float, Unit> function12) {
        Intrinsics.checkNotNullParameter(modifier, "<this>");
        Intrinsics.checkNotNullParameter(scrollEasing, "scrollEasing");
        return ComposedModifierKt.composed$default(modifier, null, new Function3() { // from class: com.oplus.aiunit.vision.vxd
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return OverScrollModifierKt.i(z, f, f2, function1, function12, scrollEasing, (Modifier) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }, 1, null);
    }

    public static /* synthetic */ Modifier g(Modifier modifier, boolean z, Function2 function2, float f, float f2, Function1 function1, Function1 function12, int i, Object obj) {
        Function1 function13;
        Function1 function14;
        float f3;
        float f4;
        boolean z2;
        Function2 function22;
        Modifier modifier2;
        if ((i & 1) != 0) {
            z = true;
        }
        if ((i & 2) != 0) {
            function2 = new Function2() { // from class: com.oplus.aiunit.vision.uxd
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return Float.valueOf(OverScrollModifierKt.h(((Float) obj2).floatValue(), ((Float) obj3).floatValue()));
                }
            };
        }
        if ((i & 4) != 0) {
            f = 250.0f;
        }
        if ((i & 8) != 0) {
            f2 = 1.0f;
        }
        if ((i & 16) != 0) {
            function1 = null;
        }
        if ((i & 32) != 0) {
            function13 = null;
            f4 = f2;
            function14 = function1;
            function22 = function2;
            f3 = f;
            modifier2 = modifier;
            z2 = z;
        } else {
            function13 = function12;
            function14 = function1;
            f3 = f;
            f4 = f2;
            z2 = z;
            function22 = function2;
            modifier2 = modifier;
        }
        return f(modifier2, z2, function22, f3, f4, function14, function13);
    }

    @Stable
    public static final float h(float f, float f2) {
        return n(f, f2, 0.0f, 4, null);
    }

    @Composable
    public static final Modifier i(boolean z, float f, float f2, Function1 function1, Function1 function12, Function2 function2, Modifier composed, Composer composer, int i) {
        Object overScrollModifierKt$overScrollVertical$2$nestedConnection$1$1;
        final MutableState mutableState;
        Intrinsics.checkNotNullParameter(composed, "$this$composed");
        composer.startReplaceableGroup(2049718151);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(2049718151, i, -1, "com.heytap.sporthealth.blib.compose.modifier.overScrollVertical.<anonymous> (OverScrollModifier.kt:81)");
        }
        composer.startReplaceableGroup(-1746271574);
        boolean zChanged = composer.changed(z) | composer.changed(f) | composer.changed(f2);
        Object objRememberedValue = composer.rememberedValue();
        if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = Long.valueOf(System.currentTimeMillis());
            composer.updateRememberedValue(objRememberedValue);
        }
        long jLongValue = ((Number) objRememberedValue).longValue();
        composer.endReplaceableGroup();
        composer.startReplaceableGroup(5004770);
        boolean zChanged2 = composer.changed(jLongValue);
        Object objRememberedValue2 = composer.rememberedValue();
        if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue2 = new NestedScrollDispatcher();
            composer.updateRememberedValue(objRememberedValue2);
        }
        NestedScrollDispatcher nestedScrollDispatcher = (NestedScrollDispatcher) objRememberedValue2;
        composer.endReplaceableGroup();
        composer.startReplaceableGroup(5004770);
        boolean zChanged3 = composer.changed(jLongValue);
        Object objRememberedValue3 = composer.rememberedValue();
        if (zChanged3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Float.valueOf(0.0f), null, 2, null);
            composer.updateRememberedValue(objRememberedValue3);
        }
        MutableState mutableState2 = (MutableState) objRememberedValue3;
        composer.endReplaceableGroup();
        composer.startReplaceableGroup(5004770);
        boolean zChanged4 = composer.changed(jLongValue);
        Object objRememberedValue4 = composer.rememberedValue();
        if (zChanged4 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
            mutableState = mutableState2;
            overScrollModifierKt$overScrollVertical$2$nestedConnection$1$1 = new OverScrollModifierKt$overScrollVertical$2$nestedConnection$1$1(mutableState, function1, function12, nestedScrollDispatcher, z, function2, f2, f);
            composer.updateRememberedValue(overScrollModifierKt$overScrollVertical$2$nestedConnection$1$1);
        } else {
            overScrollModifierKt$overScrollVertical$2$nestedConnection$1$1 = objRememberedValue4;
            mutableState = mutableState2;
        }
        composer.endReplaceableGroup();
        Modifier modifierNestedScroll = NestedScrollModifierKt.nestedScroll(ClipKt.clipToBounds(composed), (OverScrollModifierKt$overScrollVertical$2$nestedConnection$1$1) overScrollModifierKt$overScrollVertical$2$nestedConnection$1$1, nestedScrollDispatcher);
        composer.startReplaceableGroup(5004770);
        boolean zChanged5 = composer.changed(mutableState);
        Object objRememberedValue5 = composer.rememberedValue();
        if (zChanged5 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue5 = new Function1() { // from class: com.oplus.aiunit.vision.wxd
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return OverScrollModifierKt.l(mutableState, (GraphicsLayerScope) obj);
                }
            };
            composer.updateRememberedValue(objRememberedValue5);
        }
        composer.endReplaceableGroup();
        Modifier modifierGraphicsLayer = GraphicsLayerModifierKt.graphicsLayer(modifierNestedScroll, (Function1) objRememberedValue5);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceableGroup();
        return modifierGraphicsLayer;
    }

    public static final float j(MutableState<Float> mutableState) {
        return mutableState.getValue().floatValue();
    }

    public static final void k(MutableState<Float> mutableState, float f) {
        mutableState.setValue(Float.valueOf(f));
    }

    public static final Unit l(MutableState mutableState, GraphicsLayerScope graphicsLayer) {
        Intrinsics.checkNotNullParameter(graphicsLayer, "$this$graphicsLayer");
        graphicsLayer.setTranslationY(j(mutableState));
        return Unit.INSTANCE;
    }

    @Stable
    public static final float m(float f, float f2, float f3) {
        return Math.signum(f) == Math.signum(f2) ? f + (f2 * RangesKt.coerceIn(f3 / ((float) Math.sqrt(RangesKt.coerceAtLeast(Math.abs((f2 / 2) + f), Float.MIN_VALUE) * f3)), Float.MIN_VALUE, 1.0f)) : f + f2;
    }

    public static /* synthetic */ float n(float f, float f2, float f3, int i, Object obj) {
        if ((i & 4) != 0) {
            f3 = 35.0f;
        }
        return m(f, f2, f3);
    }
}
