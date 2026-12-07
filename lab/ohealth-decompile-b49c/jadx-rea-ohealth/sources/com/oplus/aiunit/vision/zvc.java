package com.oplus.aiunit.vision;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.BoxWithConstraintsKt;
import androidx.compose.foundation.layout.BoxWithConstraintsScope;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.IntrinsicKt;
import androidx.compose.foundation.layout.IntrinsicSize;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableInferredTarget;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.unit.Dp;
import androidx.media3.exoplayer.RendererCapabilities;
import com.heytap.databaseengineservice.db.table.datacollection.DataCollection;
import com.oplus.aiunit.core.ConfigPackage;
import com.oplus.aiunit.vision.svc;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u001aV\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\u0017\u0010\r\u001a\u0013\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0002\b\fH\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001aR\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0017\u0010\r\u001a\u0013\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0002\b\fH\u0003¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/oplus/aiunit/vision/svc;", "cells", "", "itemCount", "Landroidx/compose/ui/unit/Dp;", "contentPadding", "Landroidx/compose/ui/Modifier;", "modifier", "", "rowWrapMaxHeight", "Lkotlin/Function1;", "", "Landroidx/compose/runtime/Composable;", DataCollection.CONTENT, "f", "(Lcom/oplus/aiunit/vision/svc;IFLandroidx/compose/ui/Modifier;ZLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "columns", "d", "(IIFLandroidx/compose/ui/Modifier;ZLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "lib_ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNonlazyGrid.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NonlazyGrid.kt\ncom/heytap/sporthealth/blib/compose/composable/NonlazyGridKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 8 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 9 Dp.kt\nandroidx/compose/ui/unit/Dp\n*L\n1#1,143:1\n154#2:144\n74#3,6:145\n80#3:179\n84#3:264\n78#4,11:151\n78#4,11:186\n78#4,11:221\n91#4:253\n91#4:258\n91#4:263\n456#5,8:162\n464#5,3:176\n456#5,8:197\n464#5,3:211\n456#5,8:232\n464#5,3:246\n467#5,3:250\n467#5,3:255\n467#5,3:260\n3737#6,6:170\n3737#6,6:205\n3737#6,6:240\n87#7,6:180\n93#7:214\n97#7:259\n68#8,6:215\n74#8:249\n78#8:254\n81#9:265\n*S KotlinDebug\n*F\n+ 1 NonlazyGrid.kt\ncom/heytap/sporthealth/blib/compose/composable/NonlazyGridKt\n*L\n40#1:144\n85#1:145,6\n85#1:179\n85#1:264\n85#1:151,11\n100#1:186,11\n107#1:221,11\n107#1:253\n100#1:258\n85#1:263\n85#1:162,8\n85#1:176,3\n100#1:197,8\n100#1:211,3\n107#1:232,8\n107#1:246,3\n107#1:250,3\n100#1:255,3\n85#1:260,3\n85#1:170,6\n100#1:205,6\n107#1:240,6\n100#1:180,6\n100#1:214\n100#1:259\n107#1:215,6\n107#1:249\n107#1:254\n57#1:265\n*E\n"})
/* loaded from: classes10.dex */
public final class zvc {
    /* JADX WARN: Removed duplicated region for block: B:124:0x037c  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0386  */
    /* JADX WARN: Removed duplicated region for block: B:132:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x017d  */
    @Composable
    @ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void d(final int i, final int i2, final float f, Modifier modifier, final boolean z, final Function3<? super Integer, ? super Composer, ? super Integer, Unit> function3, Composer composer, final int i3, final int i4) {
        int i5;
        Modifier modifier2;
        int currentCompositeKeyHash;
        Composer composerM1583constructorimpl;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash;
        int i6;
        int i7;
        int i8;
        final Modifier modifier3;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        int i9 = i;
        boolean z2 = z;
        Composer composerStartRestartGroup = composer.startRestartGroup(-138135487);
        if ((i3 & 6) == 0) {
            i5 = (composerStartRestartGroup.changed(i9) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        if ((i3 & 48) == 0) {
            i5 |= composerStartRestartGroup.changed(i2) ? 32 : 16;
        }
        if ((i3 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i5 |= composerStartRestartGroup.changed(f) ? 256 : 128;
        }
        int i10 = i4 & 8;
        if (i10 == 0) {
            if ((i3 & ConfigPackage.FRAME_SIZE_4) == 0) {
                modifier2 = modifier;
                i5 |= composerStartRestartGroup.changed(modifier2) ? 2048 : 1024;
            }
            if ((i3 & 24576) == 0) {
                i5 |= composerStartRestartGroup.changed(z2) ? 16384 : 8192;
            }
            if ((196608 & i3) == 0) {
                i5 |= composerStartRestartGroup.changedInstance(function3) ? 131072 : 65536;
            }
            if ((74899 & i5) == 74898 || !composerStartRestartGroup.getSkipping()) {
                Modifier modifier4 = i10 == 0 ? Modifier.INSTANCE : modifier2;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-138135487, i5, -1, "com.heytap.sporthealth.blib.compose.composable.InnerNonLazyGrid (NonlazyGrid.kt:83)");
                }
                composerStartRestartGroup.startReplaceableGroup(-483455358);
                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                int i11 = 1;
                Function0<ComposeUiNode> constructor = companion.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifier4);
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
                int i12 = 0;
                Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyColumnMeasurePolicy, companion.getSetMeasurePolicy());
                Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion.getSetResolvedCompositionLocals());
                setCompositeKeyHash = companion.getSetCompositeKeyHash();
                if (!composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                    composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(2058660585);
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                i6 = i2 / i9;
                i7 = i2 % i9;
                if (i7 + ((((i7 ^ i9) & ((-i7) | i7)) >> 31) & i9) > 0) {
                    i6++;
                }
                f2b.c("InnerNonLazyGrid", "columns = " + i9 + "; rows=" + i6);
                composerStartRestartGroup.startReplaceableGroup(-806189031);
                i8 = 0;
                while (i8 < i6) {
                    int i13 = i8 * i9;
                    Modifier modifierHeight = z2 ? IntrinsicKt.height(Modifier.INSTANCE, IntrinsicSize.Max) : Modifier.INSTANCE;
                    composerStartRestartGroup.startReplaceableGroup(693286680);
                    int i14 = i6;
                    int i15 = i12;
                    MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composerStartRestartGroup, i15);
                    composerStartRestartGroup.startReplaceableGroup(-1323940314);
                    int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, i15);
                    CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                    Function0<ComposeUiNode> constructor2 = companion2.getConstructor();
                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifierHeight);
                    if (composerStartRestartGroup.getApplier() == null) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(constructor2);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    Composer composerM1583constructorimpl2 = Updater.m1583constructorimpl(composerStartRestartGroup);
                    Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyRowMeasurePolicy, companion2.getSetMeasurePolicy());
                    Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap2, companion2.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = companion2.getSetCompositeKeyHash();
                    if (composerM1583constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                        composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                        composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                    }
                    function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                    composerStartRestartGroup.startReplaceableGroup(2058660585);
                    RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                    composerStartRestartGroup.startReplaceableGroup(1246716987);
                    int i16 = 0;
                    while (i16 < i9) {
                        int i17 = i13 + i16;
                        if (i16 <= 0 || f <= 0.0f) {
                            composerStartRestartGroup.startReplaceableGroup(-9727555);
                        } else {
                            composerStartRestartGroup.startReplaceableGroup(-6315044);
                            SpacerKt.Spacer(SizeKt.m608width3ABfNKs(Modifier.INSTANCE, f), composerStartRestartGroup, 0);
                        }
                        composerStartRestartGroup.endReplaceableGroup();
                        Modifier modifierWeight$default = RowScope.weight$default(rowScopeInstance, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, i11, null), 1.0f, false, 2, null);
                        composerStartRestartGroup.startReplaceableGroup(733328855);
                        MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false, composerStartRestartGroup, 0);
                        composerStartRestartGroup.startReplaceableGroup(-1323940314);
                        int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                        CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                        Function0<ComposeUiNode> constructor3 = companion3.getConstructor();
                        Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf3 = LayoutKt.modifierMaterializerOf(modifierWeight$default);
                        if (composerStartRestartGroup.getApplier() == null) {
                            ComposablesKt.invalidApplier();
                        }
                        composerStartRestartGroup.startReusableNode();
                        if (composerStartRestartGroup.getInserting()) {
                            composerStartRestartGroup.createNode(constructor3);
                        } else {
                            composerStartRestartGroup.useNode();
                        }
                        Composer composerM1583constructorimpl3 = Updater.m1583constructorimpl(composerStartRestartGroup);
                        Updater.m1590setimpl(composerM1583constructorimpl3, measurePolicyRememberBoxMeasurePolicy, companion3.getSetMeasurePolicy());
                        Updater.m1590setimpl(composerM1583constructorimpl3, currentCompositionLocalMap3, companion3.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = companion3.getSetCompositeKeyHash();
                        if (composerM1583constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                            composerM1583constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                            composerM1583constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                        }
                        function3ModifierMaterializerOf3.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                        composerStartRestartGroup.startReplaceableGroup(2058660585);
                        BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                        f2b.c("InnerNonLazyGrid", "Box()  index=" + i17);
                        if (i17 < i2) {
                            composerStartRestartGroup.startReplaceableGroup(-1015986209);
                            function3.invoke(Integer.valueOf(i17), composerStartRestartGroup, Integer.valueOf((i5 >> 12) & 112));
                        } else {
                            composerStartRestartGroup.startReplaceableGroup(-1019794683);
                        }
                        composerStartRestartGroup.endReplaceableGroup();
                        composerStartRestartGroup.endReplaceableGroup();
                        composerStartRestartGroup.endNode();
                        composerStartRestartGroup.endReplaceableGroup();
                        composerStartRestartGroup.endReplaceableGroup();
                        i11 = 1;
                        i16++;
                        i9 = i;
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endNode();
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endReplaceableGroup();
                    i8++;
                    z2 = z;
                    i12 = 0;
                    i6 = i14;
                    i9 = i;
                }
                composerStartRestartGroup.endReplaceableGroup();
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
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.yvc
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return zvc.e(i, i2, f, modifier3, z, function3, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
                return;
            }
            return;
        }
        i5 |= ConfigPackage.FRAME_SIZE_4;
        modifier2 = modifier;
        if ((i3 & 24576) == 0) {
        }
        if ((196608 & i3) == 0) {
        }
        if ((74899 & i5) == 74898) {
            if (i10 == 0) {
            }
            if (ComposerKt.isTraceInProgress()) {
            }
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap4 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion4 = ComposeUiNode.INSTANCE;
            int i112 = 1;
            Function0<ComposeUiNode> constructor4 = companion4.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf4 = LayoutKt.modifierMaterializerOf(modifier4);
            if (composerStartRestartGroup.getApplier() == null) {
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
            }
            composerM1583constructorimpl = Updater.m1583constructorimpl(composerStartRestartGroup);
            int i122 = 0;
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyColumnMeasurePolicy2, companion4.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap4, companion4.getSetResolvedCompositionLocals());
            setCompositeKeyHash = companion4.getSetCompositeKeyHash();
            if (!composerM1583constructorimpl.getInserting()) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                function3ModifierMaterializerOf4.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(2058660585);
                ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                i6 = i2 / i9;
                i7 = i2 % i9;
                if (i7 + ((((i7 ^ i9) & ((-i7) | i7)) >> 31) & i9) > 0) {
                }
                f2b.c("InnerNonLazyGrid", "columns = " + i9 + "; rows=" + i6);
                composerStartRestartGroup.startReplaceableGroup(-806189031);
                i8 = 0;
                while (i8 < i6) {
                }
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endNode();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endReplaceableGroup();
                if (ComposerKt.isTraceInProgress()) {
                }
                modifier3 = modifier4;
            }
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
        }
    }

    public static final Unit e(int i, int i2, float f, Modifier modifier, boolean z, Function3 function3, int i3, int i4, Composer composer, int i5) {
        d(i, i2, f, modifier, z, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i3 | 1), i4);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:92:? A[RETURN, SYNTHETIC] */
    @Composable
    @ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void f(@NotNull final svc cells, final int i, float f, @Nullable Modifier modifier, boolean z, @NotNull final Function3<? super Integer, ? super Composer, ? super Integer, Unit> content, @Nullable Composer composer, final int i2, final int i3) {
        int i4;
        float f2;
        int i5;
        Modifier modifier2;
        int i6;
        boolean z2;
        float f3;
        Modifier modifier3;
        final float f4;
        final Modifier modifier4;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(cells, "cells");
        Intrinsics.checkNotNullParameter(content, "content");
        Composer composerStartRestartGroup = composer.startRestartGroup(934816180);
        if ((i2 & 6) == 0) {
            i4 = (composerStartRestartGroup.changed(cells) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= composerStartRestartGroup.changed(i) ? 32 : 16;
        }
        int i7 = i3 & 4;
        if (i7 != 0) {
            i4 |= RendererCapabilities.DECODER_SUPPORT_MASK;
        } else {
            if ((i2 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
                f2 = f;
                i4 |= composerStartRestartGroup.changed(f2) ? 256 : 128;
            }
            i5 = i3 & 8;
            if (i5 == 0) {
                i4 |= ConfigPackage.FRAME_SIZE_4;
            } else {
                if ((i2 & ConfigPackage.FRAME_SIZE_4) == 0) {
                    modifier2 = modifier;
                    i4 |= composerStartRestartGroup.changed(modifier2) ? 2048 : 1024;
                }
                i6 = i3 & 16;
                if (i6 == 0) {
                    if ((i2 & 24576) == 0) {
                        z2 = z;
                        i4 |= composerStartRestartGroup.changed(z2) ? 16384 : 8192;
                    }
                    if ((196608 & i2) == 0) {
                        i4 |= composerStartRestartGroup.changedInstance(content) ? 131072 : 65536;
                    }
                    if ((74899 & i4) == 74898 || !composerStartRestartGroup.getSkipping()) {
                        float fM4370constructorimpl = i7 == 0 ? Dp.m4370constructorimpl(0) : f2;
                        Modifier modifier5 = i5 == 0 ? Modifier.INSTANCE : modifier2;
                        if (i6 != 0) {
                            z2 = false;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(934816180, i4, -1, "com.heytap.sporthealth.blib.compose.composable.NonLazyGrid (NonlazyGrid.kt:43)");
                        }
                        if (cells instanceof svc.b) {
                            final float f5 = fM4370constructorimpl;
                            final Modifier modifier6 = modifier5;
                            final boolean z3 = z2;
                            if (!(cells instanceof svc.a)) {
                                composerStartRestartGroup.startReplaceableGroup(710192452);
                                composerStartRestartGroup.endReplaceableGroup();
                                throw new NoWhenBranchMatchedException();
                            }
                            composerStartRestartGroup.startReplaceableGroup(710202211);
                            Modifier.Companion companion = Modifier.INSTANCE;
                            f3 = f5;
                            modifier3 = modifier6;
                            z2 = z3;
                            ComposableLambda composableLambda = ComposableLambdaKt.composableLambda(composerStartRestartGroup, -4534243, true, new Function3() { // from class: com.oplus.aiunit.vision.wvc
                                @Override // kotlin.jvm.functions.Function3
                                public final Object invoke(Object obj, Object obj2, Object obj3) {
                                    return zvc.g(cells, i, f5, modifier6, z3, content, (BoxWithConstraintsScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                                }
                            });
                            composerStartRestartGroup = composerStartRestartGroup;
                            BoxWithConstraintsKt.BoxWithConstraints(companion, null, false, composableLambda, composerStartRestartGroup, 3078, 6);
                            composerStartRestartGroup.endReplaceableGroup();
                        } else {
                            composerStartRestartGroup.startReplaceableGroup(541161340);
                            float f6 = fM4370constructorimpl;
                            Modifier modifier7 = modifier5;
                            d(((svc.b) cells).getCount(), i, f6, modifier7, z2, content, composerStartRestartGroup, 524272 & i4, 0);
                            composerStartRestartGroup.endReplaceableGroup();
                            f3 = f6;
                            modifier3 = modifier7;
                            composerStartRestartGroup = composerStartRestartGroup;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        f4 = f3;
                        modifier4 = modifier3;
                    } else {
                        composerStartRestartGroup.skipToGroupEnd();
                        f4 = f2;
                        modifier4 = modifier2;
                    }
                    Composer composer2 = composerStartRestartGroup;
                    final boolean z4 = z2;
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup == null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.xvc
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return zvc.h(cells, i, f4, modifier4, z4, content, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                i4 |= 24576;
                z2 = z;
                if ((196608 & i2) == 0) {
                }
                if ((74899 & i4) == 74898) {
                    if (i7 == 0) {
                    }
                    if (i5 == 0) {
                    }
                    if (i6 != 0) {
                    }
                    if (ComposerKt.isTraceInProgress()) {
                    }
                    if (cells instanceof svc.b) {
                    }
                    if (ComposerKt.isTraceInProgress()) {
                    }
                    f4 = f3;
                    modifier4 = modifier3;
                }
                Composer composer22 = composerStartRestartGroup;
                final boolean z42 = z2;
                scopeUpdateScopeEndRestartGroup = composer22.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup == null) {
                }
            }
            modifier2 = modifier;
            i6 = i3 & 16;
            if (i6 == 0) {
            }
            z2 = z;
            if ((196608 & i2) == 0) {
            }
            if ((74899 & i4) == 74898) {
            }
            Composer composer222 = composerStartRestartGroup;
            final boolean z422 = z2;
            scopeUpdateScopeEndRestartGroup = composer222.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup == null) {
            }
        }
        f2 = f;
        i5 = i3 & 8;
        if (i5 == 0) {
        }
        modifier2 = modifier;
        i6 = i3 & 16;
        if (i6 == 0) {
        }
        z2 = z;
        if ((196608 & i2) == 0) {
        }
        if ((74899 & i4) == 74898) {
        }
        Composer composer2222 = composerStartRestartGroup;
        final boolean z4222 = z2;
        scopeUpdateScopeEndRestartGroup = composer2222.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit g(svc svcVar, int i, float f, Modifier modifier, boolean z, Function3 function3, BoxWithConstraintsScope BoxWithConstraints, Composer composer, int i2) {
        int i3;
        Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
        if ((i2 & 6) == 0) {
            i3 = i2 | (composer.changed(BoxWithConstraints) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if ((i3 & 19) == 18 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-4534243, i3, -1, "com.heytap.sporthealth.blib.compose.composable.NonLazyGrid.<anonymous> (NonlazyGrid.kt:56)");
            }
            svc.a aVar = (svc.a) svcVar;
            int iMax = Math.max((int) (BoxWithConstraints.mo492getMaxWidthD9Ej5fM() / aVar.getMinSize()), 1);
            f2b.c("NonLazyGrid", "nColumns=" + iMax + "; maxWidth=" + Dp.m4381toStringimpl(BoxWithConstraints.mo492getMaxWidthD9Ej5fM()) + "; cells.minSize=" + Dp.m4381toStringimpl(aVar.getMinSize()));
            d(iMax, i, f, modifier, z, function3, composer, 0, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit h(svc svcVar, int i, float f, Modifier modifier, boolean z, Function3 function3, int i2, int i3, Composer composer, int i4) {
        f(svcVar, i, f, modifier, z, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
        return Unit.INSTANCE;
    }
}
