package com.heytap.sporthealth.blib.weiget;

import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.OutlinedTextFieldKt;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.CornerRadiusKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.geometry.RectKt;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.AndroidPaint_androidKt;
import androidx.compose.ui.graphics.AndroidPath_androidKt;
import androidx.compose.ui.graphics.BlendMode;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.StrokeCap;
import androidx.compose.ui.graphics.StrokeJoin;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.Stroke;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.res.ColorResources_androidKt;
import androidx.compose.ui.unit.Dp;
import androidx.media3.exoplayer.RendererCapabilities;
import com.heytap.databaseengineservice.db.table.phycialmental.DBPhysicalMentalAchievement;
import com.heytap.health.ui.R$color;
import com.heytap.sporthealth.blib.weiget.BatteryIconViewKt;
import com.oplus.aiunit.vision.slot.picture.DupInputSlot;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\u001a)\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001aC\u0010\u0011\u001a\u00020\u0006*\u00020\t2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0011\u0010\u0012\u001aK\u0010\u0018\u001a\u00020\u0006*\u00020\t2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"", DBPhysicalMentalAchievement.LEVEL, "", "isCharging", "Landroidx/compose/ui/Modifier;", "modifier", "", "c", "(FZLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "Landroidx/compose/ui/graphics/Color;", "color", "fx", "fy", "fw", "fh", "padding", "g", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;JFFFFF)V", "ox", "oy", "bodyW", "batH", OutlinedTextFieldKt.BorderId, "f", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;JFFFFFF)V", "lib_ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBatteryIconView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BatteryIconView.kt\ncom/heytap/sporthealth/blib/weiget/BatteryIconViewKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,224:1\n154#2:225\n154#2:226\n154#2:227\n154#2:274\n154#2:315\n154#2:356\n154#2:397\n154#2:398\n68#3,6:228\n74#3:262\n78#3:273\n68#3,6:275\n74#3:309\n78#3:314\n68#3,6:316\n74#3:350\n78#3:355\n68#3,6:357\n74#3:391\n78#3:396\n78#4,11:234\n91#4:272\n78#4,11:281\n91#4:313\n78#4,11:322\n91#4:354\n78#4,11:363\n91#4:395\n456#5,8:245\n464#5,3:259\n467#5,3:269\n456#5,8:292\n464#5,3:306\n467#5,3:310\n456#5,8:333\n464#5,3:347\n467#5,3:351\n456#5,8:374\n464#5,3:388\n467#5,3:392\n3737#6,6:253\n3737#6,6:300\n3737#6,6:341\n3737#6,6:382\n1116#7,6:263\n*S KotlinDebug\n*F\n+ 1 BatteryIconView.kt\ncom/heytap/sporthealth/blib/weiget/BatteryIconViewKt\n*L\n50#1:225\n51#1:226\n52#1:227\n201#1:274\n211#1:315\n221#1:356\n108#1:397\n110#1:398\n48#1:228,6\n48#1:262\n48#1:273\n199#1:275,6\n199#1:309\n199#1:314\n209#1:316,6\n209#1:350\n209#1:355\n219#1:357,6\n219#1:391\n219#1:396\n48#1:234,11\n48#1:272\n199#1:281,11\n199#1:313\n209#1:322,11\n209#1:354\n219#1:363,11\n219#1:395\n48#1:245,8\n48#1:259,3\n48#1:269,3\n199#1:292,8\n199#1:306,3\n199#1:310,3\n209#1:333,8\n209#1:347,3\n209#1:351,3\n219#1:374,8\n219#1:388,3\n219#1:392,3\n48#1:253,6\n199#1:300,6\n209#1:341,6\n219#1:382,6\n57#1:263,6\n*E\n"})
/* loaded from: classes10.dex */
public final class BatteryIconViewKt {
    /* JADX WARN: Removed duplicated region for block: B:35:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:74:? A[RETURN, SYNTHETIC] */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void c(final float f, final boolean z, @Nullable Modifier modifier, @Nullable Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        final float fCoerceIn;
        final long jColorResource;
        int currentCompositeKeyHash;
        Composer composerM1583constructorimpl;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash;
        boolean zChanged;
        Object objRememberedValue;
        final Modifier modifier3;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Composer composerStartRestartGroup = composer.startRestartGroup(1329489146);
        if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(f) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(z) ? 32 : 16;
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
                    ComposerKt.traceEventStart(1329489146, i3, -1, "com.heytap.sporthealth.blib.weiget.BatteryIcon (BatteryIconView.kt:43)");
                }
                fCoerceIn = RangesKt.coerceIn(f, 0.0f, 1.0f);
                jColorResource = ColorResources_androidKt.colorResource(R$color.lib_ui_device_battery, composerStartRestartGroup, 0);
                Modifier modifierM555paddingVpY3zN4 = PaddingKt.m555paddingVpY3zN4(SizeKt.m589height3ABfNKs(SizeKt.m608width3ABfNKs(Modifier.INSTANCE, Dp.m4370constructorimpl(26)), Dp.m4370constructorimpl(16)), Dp.m4370constructorimpl(1), Dp.m4370constructorimpl(2));
                composerStartRestartGroup.startReplaceableGroup(733328855);
                MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false, composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                Function0<ComposeUiNode> constructor = companion.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierM555paddingVpY3zN4);
                if (composerStartRestartGroup.getApplier() == null) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.useNode();
                } else {
                    composerStartRestartGroup.createNode(constructor);
                }
                composerM1583constructorimpl = Updater.m1583constructorimpl(composerStartRestartGroup);
                Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRememberBoxMeasurePolicy, companion.getSetMeasurePolicy());
                Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion.getSetResolvedCompositionLocals());
                setCompositeKeyHash = companion.getSetCompositeKeyHash();
                if (!composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                    composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(2058660585);
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(modifier4, 0.0f, 1, null);
                composerStartRestartGroup.startReplaceableGroup(-1224400529);
                zChanged = ((i3 & 112) != 32) | ((i3 & 14) == 4) | composerStartRestartGroup.changed(jColorResource) | composerStartRestartGroup.changed(fCoerceIn);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    Function1 function1 = new Function1() { // from class: com.oplus.aiunit.vision.kj1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return BatteryIconViewKt.d(z, f, jColorResource, fCoerceIn, (DrawScope) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(function1);
                    objRememberedValue = function1;
                }
                composerStartRestartGroup.endReplaceableGroup();
                CanvasKt.Canvas(modifierFillMaxSize$default, (Function1) objRememberedValue, composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endNode();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endReplaceableGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier3 = modifier4;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                modifier3 = modifier2;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup == null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.lj1
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return BatteryIconViewKt.e(f, z, modifier3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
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
            fCoerceIn = RangesKt.coerceIn(f, 0.0f, 1.0f);
            jColorResource = ColorResources_androidKt.colorResource(R$color.lib_ui_device_battery, composerStartRestartGroup, 0);
            Modifier modifierM555paddingVpY3zN42 = PaddingKt.m555paddingVpY3zN4(SizeKt.m589height3ABfNKs(SizeKt.m608width3ABfNKs(Modifier.INSTANCE, Dp.m4370constructorimpl(26)), Dp.m4370constructorimpl(16)), Dp.m4370constructorimpl(1), Dp.m4370constructorimpl(2));
            composerStartRestartGroup.startReplaceableGroup(733328855);
            MeasurePolicy measurePolicyRememberBoxMeasurePolicy2 = BoxKt.rememberBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false, composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor2 = companion2.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifierM555paddingVpY3zN42);
            if (composerStartRestartGroup.getApplier() == null) {
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
            }
            composerM1583constructorimpl = Updater.m1583constructorimpl(composerStartRestartGroup);
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRememberBoxMeasurePolicy2, companion2.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap2, companion2.getSetResolvedCompositionLocals());
            setCompositeKeyHash = companion2.getSetCompositeKeyHash();
            if (!composerM1583constructorimpl.getInserting()) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(2058660585);
                BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                Modifier modifierFillMaxSize$default2 = SizeKt.fillMaxSize$default(modifier4, 0.0f, 1, null);
                composerStartRestartGroup.startReplaceableGroup(-1224400529);
                zChanged = ((i3 & 112) != 32) | ((i3 & 14) == 4) | composerStartRestartGroup.changed(jColorResource) | composerStartRestartGroup.changed(fCoerceIn);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!zChanged) {
                    Function1 function12 = new Function1() { // from class: com.oplus.aiunit.vision.kj1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return BatteryIconViewKt.d(z, f, jColorResource, fCoerceIn, (DrawScope) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(function12);
                    objRememberedValue = function12;
                    composerStartRestartGroup.endReplaceableGroup();
                    CanvasKt.Canvas(modifierFillMaxSize$default2, (Function1) objRememberedValue, composerStartRestartGroup, 0);
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endNode();
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endReplaceableGroup();
                    if (ComposerKt.isTraceInProgress()) {
                    }
                    modifier3 = modifier4;
                }
            }
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x013c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Unit d(boolean z, float f, long j, float f2, DrawScope Canvas) {
        long jColor;
        long j2;
        float f3;
        DrawScope drawScope;
        float f4;
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        float fM1887getWidthimpl = Size.m1887getWidthimpl(Canvas.mo2602getSizeNHjbRc());
        float fM1884getHeightimpl = Size.m1884getHeightimpl(Canvas.mo2602getSizeNHjbRc());
        float f5 = fM1887getWidthimpl * 0.935f;
        float f6 = fM1884getHeightimpl * 0.08f;
        float f7 = fM1884getHeightimpl * 0.27f;
        float f8 = 0.13f * fM1884getHeightimpl;
        float f9 = (fM1887getWidthimpl * 0.065f) + f6;
        float f10 = 0.37f * fM1884getHeightimpl;
        float f11 = (f5 + 0.0f) - f6;
        float f12 = ((fM1884getHeightimpl - f10) / 2.0f) + 0.0f;
        if (z) {
            j2 = 4278242321L;
        } else {
            if (f > 0.2f) {
                jColor = j;
                DrawScope.m2599drawRoundRectuAw5IA$default(Canvas, j, OffsetKt.Offset(f11, f12), androidx.compose.ui.geometry.SizeKt.Size(f9, f10), CornerRadiusKt.CornerRadius$default(f8, 0.0f, 2, null), null, 0.0f, null, 0, 240, null);
                Canvas.getDrawContext().getCanvas().saveLayer(RectKt.m1858Recttz77jQw(Offset.INSTANCE.m1834getZeroF1C5BW0(), Canvas.mo2602getSizeNHjbRc()), AndroidPaint_androidKt.Paint());
                float f13 = f6 / 2.0f;
                float f14 = f13 + 0.0f;
                DrawScope.m2599drawRoundRectuAw5IA$default(Canvas, j, OffsetKt.Offset(f14, f14), androidx.compose.ui.geometry.SizeKt.Size(f5 - f6, fM1884getHeightimpl - f6), CornerRadiusKt.CornerRadius$default(RangesKt.coerceAtLeast(f7 - f13, 0.0f), 0.0f, 2, null), new Stroke(f6, 0.0f, 0, 0, null, 30, null), 0.0f, null, 0, 224, null);
                float f15 = f6 + f6;
                float f16 = f15 + 0.0f;
                float f17 = 2 * f15;
                float f18 = f5 - f17;
                float f19 = fM1884getHeightimpl - f17;
                float fCoerceAtLeast = RangesKt.coerceAtLeast(f7 - f15, 0.0f);
                f3 = f18 * f2;
                if (f3 <= 0.0f) {
                    long jOffset = OffsetKt.Offset(f16, f16);
                    long jSize = androidx.compose.ui.geometry.SizeKt.Size(f3, f19);
                    long jCornerRadius$default = CornerRadiusKt.CornerRadius$default(fCoerceAtLeast, 0.0f, 2, null);
                    drawScope = Canvas;
                    f4 = f16;
                    DrawScope.m2599drawRoundRectuAw5IA$default(drawScope, jColor, jOffset, jSize, jCornerRadius$default, null, 0.0f, null, 0, 240, null);
                } else {
                    drawScope = Canvas;
                    f4 = f16;
                }
                if (!z) {
                    g(drawScope, j, f4, 0.0f, f18, fM1884getHeightimpl, drawScope.mo305toPx0680j_4(Dp.m4370constructorimpl(1)));
                } else if (f <= 0.0f) {
                    f(drawScope, j, 0.0f, 0.0f, f5, fM1884getHeightimpl, f6, drawScope.mo305toPx0680j_4(Dp.m4370constructorimpl(1)));
                }
                Canvas.getDrawContext().getCanvas().restore();
                return Unit.INSTANCE;
            }
            j2 = 4293606191L;
        }
        jColor = ColorKt.Color(j2);
        DrawScope.m2599drawRoundRectuAw5IA$default(Canvas, j, OffsetKt.Offset(f11, f12), androidx.compose.ui.geometry.SizeKt.Size(f9, f10), CornerRadiusKt.CornerRadius$default(f8, 0.0f, 2, null), null, 0.0f, null, 0, 240, null);
        Canvas.getDrawContext().getCanvas().saveLayer(RectKt.m1858Recttz77jQw(Offset.INSTANCE.m1834getZeroF1C5BW0(), Canvas.mo2602getSizeNHjbRc()), AndroidPaint_androidKt.Paint());
        float f132 = f6 / 2.0f;
        float f142 = f132 + 0.0f;
        DrawScope.m2599drawRoundRectuAw5IA$default(Canvas, j, OffsetKt.Offset(f142, f142), androidx.compose.ui.geometry.SizeKt.Size(f5 - f6, fM1884getHeightimpl - f6), CornerRadiusKt.CornerRadius$default(RangesKt.coerceAtLeast(f7 - f132, 0.0f), 0.0f, 2, null), new Stroke(f6, 0.0f, 0, 0, null, 30, null), 0.0f, null, 0, 224, null);
        float f152 = f6 + f6;
        float f162 = f152 + 0.0f;
        float f172 = 2 * f152;
        float f182 = f5 - f172;
        float f192 = fM1884getHeightimpl - f172;
        float fCoerceAtLeast2 = RangesKt.coerceAtLeast(f7 - f152, 0.0f);
        f3 = f182 * f2;
        if (f3 <= 0.0f) {
        }
        if (!z) {
        }
        Canvas.getDrawContext().getCanvas().restore();
        return Unit.INSTANCE;
    }

    public static final Unit e(float f, boolean z, Modifier modifier, int i, int i2, Composer composer, int i3) {
        c(f, z, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final void f(DrawScope drawScope, long j, float f, float f2, float f3, float f4, float f5, float f6) {
        long jOffset = OffsetKt.Offset(f - f5, f2 - f5);
        long jOffset2 = OffsetKt.Offset(f + f3 + f5, f2 + f4 + f5);
        StrokeCap.Companion companion = StrokeCap.INSTANCE;
        DrawScope.m2589drawLineNGM6Ib0$default(drawScope, j, jOffset, jOffset2, f5 + (2 * f6), companion.m2411getRoundKaPHkGw(), null, 0.0f, null, BlendMode.INSTANCE.m1974getClear0nO6VwU(), 224, null);
        DrawScope.m2589drawLineNGM6Ib0$default(drawScope, j, jOffset, jOffset2, f5, companion.m2411getRoundKaPHkGw(), null, 0.0f, null, 0, DupInputSlot.DupOptions.DEFAULT_COMPRESS_TARGET_WIDTH, null);
    }

    public static final void g(DrawScope drawScope, long j, float f, float f2, float f3, float f4, float f5) {
        float f6 = 0.5833333f * f4;
        float f7 = f + ((f3 - f6) / 2.0f);
        Path Path = AndroidPath_androidKt.Path();
        Path.moveTo(h(f7, f6, 3.08272f), i(f2, f4, 0.06923f));
        Path.cubicTo(h(f7, f6, 3.13217f), i(f2, f4, -0.04508f), h(f7, f6, 3.30244f), i(f2, f4, -0.00954f), h(f7, f6, 3.30244f), i(f2, f4, 0.11513f));
        Path.lineTo(h(f7, f6, 3.30244f), i(f2, f4, 4.31239f));
        Path.lineTo(h(f7, f6, 6.49385f), i(f2, f4, 4.31239f));
        Path.cubicTo(h(f7, f6, 6.57533f), i(f2, f4, 4.31271f), h(f7, f6, 6.6304f), i(f2, f4, 4.39518f), h(f7, f6, 6.59932f), i(f2, f4, 4.4706f));
        Path.lineTo(h(f7, f6, 3.52315f), i(f2, f4, 11.9286f));
        Path.cubicTo(h(f7, f6, 3.47508f), i(f2, f4, 12.0446f), h(f7, f6, 3.30244f), i(f2, f4, 12.0103f), h(f7, f6, 3.30244f), i(f2, f4, 11.8847f));
        Path.lineTo(h(f7, f6, 3.30244f), i(f2, f4, 7.37001f));
        Path.lineTo(h(f7, f6, 0.11494f), i(f2, f4, 7.37001f));
        Path.cubicTo(h(f7, f6, 0.03245f), i(f2, f4, 7.37001f), h(f7, f6, -0.02314f), i(f2, f4, 7.28563f), h(f7, f6, 0.00948f), i(f2, f4, 7.20986f));
        Path.close();
        BlendMode.Companion companion = BlendMode.INSTANCE;
        DrawScope.m2593drawPathLG529CI$default(drawScope, Path, j, 0.0f, null, null, companion.m1974getClear0nO6VwU(), 28, null);
        DrawScope.m2593drawPathLG529CI$default(drawScope, Path, j, 0.0f, new Stroke(f5 * 2, 0.0f, 0, StrokeJoin.INSTANCE.m2422getRoundLxFBmk8(), null, 22, null), null, companion.m1974getClear0nO6VwU(), 20, null);
        DrawScope.m2593drawPathLG529CI$default(drawScope, Path, j, 0.0f, null, null, 0, 60, null);
    }

    public static final float h(float f, float f2, float f3) {
        return f + ((f3 / 7.0f) * f2);
    }

    public static final float i(float f, float f2, float f3) {
        return f + ((f3 / 12.0f) * f2);
    }
}
