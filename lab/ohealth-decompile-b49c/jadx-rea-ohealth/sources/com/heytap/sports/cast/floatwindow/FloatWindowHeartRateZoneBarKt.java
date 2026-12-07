package com.heytap.sports.cast.floatwindow;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimatableKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxWithConstraintsKt;
import androidx.compose.foundation.layout.BoxWithConstraintsScope;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntOffsetKt;
import androidx.media3.exoplayer.RendererCapabilities;
import com.heytap.sports.cast.data.HeartRateZoneHelper;
import com.heytap.sports.cast.floatwindow.FloatWindowHeartRateZoneBarKt;
import com.heytap.sports.cast.floatwindow.FloatWindowHrZoneColorPolicy;
import com.oplus.aiunit.vision.WatchSportDisplayData;
import com.oplus.aiunit.vision.mz7;
import com.oplus.aiunit.vision.n08;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a)\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/oplus/aiunit/vision/o3p;", "data", "Lcom/heytap/sports/cast/floatwindow/FloatWindowHrZoneColorPolicy$Mode;", "colorMode", "Landroidx/compose/ui/Modifier;", "modifier", "", "d", "(Lcom/oplus/aiunit/vision/o3p;Lcom/heytap/sports/cast/floatwindow/FloatWindowHrZoneColorPolicy$Mode;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "sport_cast_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFloatWindowHeartRateZoneBar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FloatWindowHeartRateZoneBar.kt\ncom/heytap/sports/cast/floatwindow/FloatWindowHeartRateZoneBarKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n+ 8 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 9 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,112:1\n1225#2,6:113\n1225#2,6:119\n1225#2,6:166\n154#3:125\n154#3:157\n154#3:158\n154#3:172\n91#4,2:126\n93#4:156\n97#4:163\n78#5,11:128\n91#5:162\n456#6,8:139\n464#6,3:153\n467#6,3:159\n3737#7,6:147\n77#8:164\n1#9:165\n*S KotlinDebug\n*F\n+ 1 FloatWindowHeartRateZoneBar.kt\ncom/heytap/sports/cast/floatwindow/FloatWindowHeartRateZoneBarKt\n*L\n48#1:113,6\n49#1:119,6\n104#1:166,6\n68#1:125\n72#1:157\n76#1:158\n106#1:172\n66#1:126,2\n66#1:156\n66#1:163\n66#1:128,11\n66#1:162\n66#1:139,8\n66#1:153,3\n66#1:159,3\n66#1:147,6\n95#1:164\n*E\n"})
/* loaded from: classes7.dex */
public final class FloatWindowHeartRateZoneBarKt {
    /* JADX WARN: Removed duplicated region for block: B:34:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:66:? A[RETURN, SYNTHETIC] */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void d(@NotNull final WatchSportDisplayData data, @NotNull final FloatWindowHrZoneColorPolicy.Mode colorMode, @Nullable Modifier modifier, @Nullable Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        int iIntValue;
        final int iF;
        final boolean zN;
        float fC;
        Object objRememberedValue;
        Composer.Companion companion;
        Animatable animatable;
        boolean zChanged;
        Object objRememberedValue2;
        Animatable animatable2;
        Composer composer2;
        final Modifier modifier3;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(colorMode, "colorMode");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1683804941);
        if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(data) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(colorMode.ordinal()) ? 32 : 16;
        }
        int i4 = i2 & 4;
        if (i4 == 0) {
            if ((i & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
                modifier2 = modifier;
                i3 |= composerStartRestartGroup.changed(modifier2) ? 256 : 128;
            }
            if ((i3 & 147) == 146 || !composerStartRestartGroup.getSkipping()) {
                Modifier modifier4 = i4 == 0 ? Modifier.INSTANCE : modifier2;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1683804941, i3, -1, "com.heytap.sports.cast.floatwindow.FloatWindowHeartRateZoneBar (FloatWindowHeartRateZoneBar.kt:34)");
                }
                Integer intOrNull = StringsKt.toIntOrNull(data.getHeartRate());
                iIntValue = intOrNull == null ? intOrNull.intValue() : 0;
                HeartRateZoneHelper heartRateZoneHelper = HeartRateZoneHelper.a;
                final int iJ = heartRateZoneHelper.j(data);
                iF = heartRateZoneHelper.f(data);
                float fH = heartRateZoneHelper.h(data);
                zN = heartRateZoneHelper.n(iIntValue, data, colorMode != FloatWindowHrZoneColorPolicy.Mode.COURSE_FAT_BURN);
                n08 n08Var = n08.a;
                fC = n08Var.c(iJ, iF, fH);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                companion = Composer.INSTANCE;
                if (objRememberedValue == companion.getEmpty()) {
                    objRememberedValue = AnimatableKt.Animatable$default(fC, 0.0f, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                animatable = (Animatable) objRememberedValue;
                Float fValueOf = Float.valueOf(fC);
                Integer numValueOf = Integer.valueOf(iJ);
                zChanged = composerStartRestartGroup.changed(zN) | composerStartRestartGroup.changed(iIntValue) | composerStartRestartGroup.changed(iF) | composerStartRestartGroup.changedInstance(animatable) | composerStartRestartGroup.changed(fC);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (!zChanged || objRememberedValue2 == companion.getEmpty()) {
                    animatable2 = animatable;
                    FloatWindowHeartRateZoneBarKt$FloatWindowHeartRateZoneBar$1$1 floatWindowHeartRateZoneBarKt$FloatWindowHeartRateZoneBar$1$1 = new FloatWindowHeartRateZoneBarKt$FloatWindowHeartRateZoneBar$1$1(zN, iIntValue, iF, animatable2, fC, null);
                    composerStartRestartGroup.updateRememberedValue(floatWindowHeartRateZoneBarKt$FloatWindowHeartRateZoneBar$1$1);
                    objRememberedValue2 = floatWindowHeartRateZoneBarKt$FloatWindowHeartRateZoneBar$1$1;
                } else {
                    animatable2 = animatable;
                }
                EffectsKt.LaunchedEffect(fValueOf, numValueOf, (Function2) objRememberedValue2, composerStartRestartGroup, 0);
                final float fFloatValue = ((Number) animatable2.getValue()).floatValue();
                final int iB = n08Var.b(fFloatValue, iJ);
                Modifier modifierM589height3ABfNKs = SizeKt.m589height3ABfNKs(modifier4, mz7.j());
                Alignment centerStart = Alignment.INSTANCE.getCenterStart();
                final int i5 = iIntValue;
                ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(2076148937, true, new Function3() { // from class: com.oplus.aiunit.vision.k08
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return FloatWindowHeartRateZoneBarKt.e(zN, iF, i5, iJ, fFloatValue, iB, colorMode, (BoxWithConstraintsScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composerStartRestartGroup, 54);
                composer2 = composerStartRestartGroup;
                BoxWithConstraintsKt.BoxWithConstraints(modifierM589height3ABfNKs, centerStart, false, composableLambdaRememberComposableLambda, composer2, 3120, 4);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier3 = modifier4;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                modifier3 = modifier2;
                composer2 = composerStartRestartGroup;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup == null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.l08
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return FloatWindowHeartRateZoneBarKt.g(data, colorMode, modifier3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
                return;
            }
            return;
        }
        i3 |= RendererCapabilities.DECODER_SUPPORT_MASK;
        modifier2 = modifier;
        if ((i3 & 147) == 146) {
            if (i4 == 0) {
            }
            if (ComposerKt.isTraceInProgress()) {
            }
            Integer intOrNull2 = StringsKt.toIntOrNull(data.getHeartRate());
            if (intOrNull2 == null) {
            }
            HeartRateZoneHelper heartRateZoneHelper2 = HeartRateZoneHelper.a;
            final int iJ2 = heartRateZoneHelper2.j(data);
            iF = heartRateZoneHelper2.f(data);
            float fH2 = heartRateZoneHelper2.h(data);
            zN = heartRateZoneHelper2.n(iIntValue, data, colorMode != FloatWindowHrZoneColorPolicy.Mode.COURSE_FAT_BURN);
            n08 n08Var2 = n08.a;
            fC = n08Var2.c(iJ2, iF, fH2);
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            companion = Composer.INSTANCE;
            if (objRememberedValue == companion.getEmpty()) {
            }
            animatable = (Animatable) objRememberedValue;
            Float fValueOf2 = Float.valueOf(fC);
            Integer numValueOf2 = Integer.valueOf(iJ2);
            zChanged = composerStartRestartGroup.changed(zN) | composerStartRestartGroup.changed(iIntValue) | composerStartRestartGroup.changed(iF) | composerStartRestartGroup.changedInstance(animatable) | composerStartRestartGroup.changed(fC);
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChanged) {
                animatable2 = animatable;
                FloatWindowHeartRateZoneBarKt$FloatWindowHeartRateZoneBar$1$1 floatWindowHeartRateZoneBarKt$FloatWindowHeartRateZoneBar$1$12 = new FloatWindowHeartRateZoneBarKt$FloatWindowHeartRateZoneBar$1$1(zN, iIntValue, iF, animatable2, fC, null);
                composerStartRestartGroup.updateRememberedValue(floatWindowHeartRateZoneBarKt$FloatWindowHeartRateZoneBar$1$12);
                objRememberedValue2 = floatWindowHeartRateZoneBarKt$FloatWindowHeartRateZoneBar$1$12;
                EffectsKt.LaunchedEffect(fValueOf2, numValueOf2, (Function2) objRememberedValue2, composerStartRestartGroup, 0);
                final float fFloatValue2 = ((Number) animatable2.getValue()).floatValue();
                final int iB2 = n08Var2.b(fFloatValue2, iJ2);
                Modifier modifierM589height3ABfNKs2 = SizeKt.m589height3ABfNKs(modifier4, mz7.j());
                Alignment centerStart2 = Alignment.INSTANCE.getCenterStart();
                final int i52 = iIntValue;
                ComposableLambda composableLambdaRememberComposableLambda2 = ComposableLambdaKt.rememberComposableLambda(2076148937, true, new Function3() { // from class: com.oplus.aiunit.vision.k08
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return FloatWindowHeartRateZoneBarKt.e(zN, iF, i52, iJ2, fFloatValue2, iB2, colorMode, (BoxWithConstraintsScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composerStartRestartGroup, 54);
                composer2 = composerStartRestartGroup;
                BoxWithConstraintsKt.BoxWithConstraints(modifierM589height3ABfNKs2, centerStart2, false, composableLambdaRememberComposableLambda2, composer2, 3120, 4);
                if (ComposerKt.isTraceInProgress()) {
                }
                modifier3 = modifier4;
            }
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit e(boolean z, int i, int i2, int i3, float f, int i4, FloatWindowHrZoneColorPolicy.Mode mode, BoxWithConstraintsScope BoxWithConstraints, Composer composer, int i5) {
        int i6;
        boolean z2;
        Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
        if ((i5 & 6) == 0) {
            i6 = i5 | (composer.changed(BoxWithConstraints) ? 4 : 2);
        } else {
            i6 = i5;
        }
        if ((i6 & 19) == 18 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2076148937, i6, -1, "com.heytap.sports.cast.floatwindow.FloatWindowHeartRateZoneBar.<anonymous> (FloatWindowHeartRateZoneBar.kt:65)");
            }
            Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
            float f2 = 2;
            Arrangement.HorizontalOrVertical horizontalOrVerticalM463spacedBy0680j_4 = Arrangement.INSTANCE.m463spacedBy0680j_4(Dp.m4370constructorimpl(f2));
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            composer.startReplaceableGroup(693286680);
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM463spacedBy0680j_4, centerVertically, composer, 54);
            composer.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierFillMaxSize$default);
            if (composer.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor);
            } else {
                composer.useNode();
            }
            Composer composerM1583constructorimpl = Updater.m1583constructorimpl(composer);
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRowMeasurePolicy, companion.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer)), composer, 0);
            composer.startReplaceableGroup(2058660585);
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            composer.startReplaceGroup(-640376668);
            int i7 = 0;
            while (i7 < i3) {
                float fM4370constructorimpl = Dp.m4370constructorimpl(3);
                RoundedCornerShape roundedCornerShapeM825RoundedCornerShapea9UjIt4$default = i7 == 0 ? RoundedCornerShapeKt.m825RoundedCornerShapea9UjIt4$default(fM4370constructorimpl, 0.0f, 0.0f, fM4370constructorimpl, 6, null) : i7 == i3 + (-1) ? RoundedCornerShapeKt.m825RoundedCornerShapea9UjIt4$default(0.0f, fM4370constructorimpl, fM4370constructorimpl, 0.0f, 9, null) : RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl(0));
                if (z && i >= 0 && i2 > 0) {
                    if (i7 == i4) {
                        z2 = true;
                    }
                    BoxKt.Box(BackgroundKt.m202backgroundbw27NRU$default(ClipKt.clip(SizeKt.m589height3ABfNKs(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), mz7.k()), roundedCornerShapeM825RoundedCornerShapea9UjIt4$default), FloatWindowHrZoneColorPolicy.a.c(mode, i7, !z2), null, 2, null), composer, 0);
                    i7++;
                }
                z2 = false;
                BoxKt.Box(BackgroundKt.m202backgroundbw27NRU$default(ClipKt.clip(SizeKt.m589height3ABfNKs(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), mz7.k()), roundedCornerShapeM825RoundedCornerShapea9UjIt4$default), FloatWindowHrZoneColorPolicy.a.c(mode, i7, !z2), null, 2, null), composer, 0);
                i7++;
            }
            composer.endReplaceGroup();
            composer.endReplaceableGroup();
            composer.endNode();
            composer.endReplaceableGroup();
            composer.endReplaceableGroup();
            if (!z || i < 0 || i2 <= 0 || i3 <= 0) {
                composer.startReplaceGroup(-1273788423);
            } else {
                composer.startReplaceGroup(-1269724385);
                Density density = (Density) composer.consume(CompositionLocalsKt.getLocalDensity());
                float fMo305toPx0680j_4 = density.mo305toPx0680j_4(mz7.x());
                float fMo305toPx0680j_42 = density.mo305toPx0680j_4(mz7.w());
                final float fCoerceIn = RangesKt.coerceIn((Constraints.m4326getMaxWidthimpl(BoxWithConstraints.mo490getConstraintsmsEJaDk()) * f) - (fMo305toPx0680j_4 / 2.0f), 0.0f, RangesKt.coerceAtLeast(Constraints.m4326getMaxWidthimpl(BoxWithConstraints.mo490getConstraintsmsEJaDk()) - fMo305toPx0680j_4, 0.0f));
                final float fCoerceAtLeast = RangesKt.coerceAtLeast((Constraints.m4325getMaxHeightimpl(BoxWithConstraints.mo490getConstraintsmsEJaDk()) - fMo305toPx0680j_42) / 2.0f, 0.0f);
                Modifier.Companion companion2 = Modifier.INSTANCE;
                boolean zChanged = composer.changed(fCoerceIn) | composer.changed(fCoerceAtLeast);
                Object objRememberedValue = composer.rememberedValue();
                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function1() { // from class: com.oplus.aiunit.vision.m08
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return FloatWindowHeartRateZoneBarKt.f(fCoerceIn, fCoerceAtLeast, (Density) obj);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                BoxKt.Box(BackgroundKt.m202backgroundbw27NRU$default(ClipKt.clip(SizeKt.m605sizeVpY3zN4(OffsetKt.offset(companion2, (Function1) objRememberedValue), mz7.x(), mz7.w()), RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl(f2))), Color.INSTANCE.m2096getWhite0d7_KjU(), null, 2, null), composer, 0);
            }
            composer.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final IntOffset f(float f, float f2, Density offset) {
        Intrinsics.checkNotNullParameter(offset, "$this$offset");
        return IntOffset.m4489boximpl(IntOffsetKt.IntOffset(MathKt.roundToInt(f), MathKt.roundToInt(f2)));
    }

    public static final Unit g(WatchSportDisplayData watchSportDisplayData, FloatWindowHrZoneColorPolicy.Mode mode, Modifier modifier, int i, int i2, Composer composer, int i3) {
        d(watchSportDisplayData, mode, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }
}
