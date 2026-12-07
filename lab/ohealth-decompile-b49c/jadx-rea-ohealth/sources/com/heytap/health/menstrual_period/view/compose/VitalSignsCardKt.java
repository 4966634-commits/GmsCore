package com.heytap.health.menstrual_period.view.compose;

import android.content.Context;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.TextKt;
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
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.res.ColorResources_androidKt;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.base.R$drawable;
import com.heytap.health.menstrual_period.R$color;
import com.heytap.health.menstrual_period.R$string;
import com.heytap.health.menstrual_period.view.compose.VitalSignsCardKt;
import com.heytap.health.menstrual_period.viewmodel.CycleViewModel;
import com.oplus.aiunit.core.ConfigPackage;
import com.oplus.aiunit.vision.z45;
import com.oplus.aiunit.vision.zb2;
import com.support.appcompat.R$attr;
import java.time.LocalDate;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\u001aU\u0010\t\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\t\u0010\n\"\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r\"\u0014\u0010\u0010\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\r\"\u0014\u0010\u0012\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\r\"\u0014\u0010\u0014\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\r\"\u0014\u0010\u0016\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\r\"\u0014\u0010\u0017\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\r\"\u0014\u0010\u0019\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\r¨\u0006\u001c²\u0006\f\u0010\u001b\u001a\u00020\u001a8\nX\u008a\u0084\u0002"}, d2 = {"Lcom/heytap/health/menstrual_period/viewmodel/CycleViewModel;", "cycleViewModel", "", "wristTemperatureValue", "Lkotlin/Function0;", "", "onTemperatureClick", "onTipClick", "onInfoClick", "f", "(Lcom/heytap/health/menstrual_period/viewmodel/CycleViewModel;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/ui/unit/Dp;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, UserInfo.SEX_FEMALE, "CARD_CORNER_RADIUS", "b", "ROW_HEIGHT", "c", "DIVIDER_HEIGHT", "d", "TIP_CORNER_RADIUS", "e", "INFO_ICON_SIZE", "ARROW_WIDTH", "g", "ARROW_HEIGHT", "", "shouldShow", "menstrual_period_impl_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nVitalSignsCard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VitalSignsCard.kt\ncom/heytap/health/menstrual_period/view/compose/VitalSignsCardKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 8 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 9 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 10 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 11 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,207:1\n154#2:208\n154#2:363\n154#2:386\n154#2:387\n154#2:455\n154#2:478\n154#2:479\n164#2:480\n154#2:481\n154#2:482\n154#2:483\n154#2:484\n74#3,6:209\n80#3:243\n84#3:476\n78#4,11:215\n78#4,11:250\n91#4:288\n78#4,11:298\n78#4,11:334\n91#4:367\n91#4:372\n78#4,11:394\n78#4,11:425\n91#4:465\n91#4:470\n91#4:475\n456#5,8:226\n464#5,3:240\n456#5,8:261\n464#5,3:275\n467#5,3:285\n456#5,8:309\n464#5,3:323\n456#5,8:345\n464#5,3:359\n467#5,3:364\n467#5,3:369\n456#5,8:405\n464#5,3:419\n456#5,8:436\n464#5,3:450\n467#5,3:462\n467#5,3:467\n467#5,3:472\n3737#6,6:234\n3737#6,6:269\n3737#6,6:317\n3737#6,6:353\n3737#6,6:413\n3737#6,6:444\n87#7,6:244\n93#7:278\n97#7:289\n91#7,2:296\n93#7:326\n86#7,7:327\n93#7:362\n97#7:368\n97#7:373\n91#7,2:423\n93#7:453\n97#7:466\n1225#8,6:279\n1225#8,6:290\n1225#8,6:374\n1225#8,6:380\n1225#8,6:456\n68#9,6:388\n74#9:422\n78#9:471\n77#10:454\n81#11:477\n*S KotlinDebug\n*F\n+ 1 VitalSignsCard.kt\ncom/heytap/health/menstrual_period/view/compose/VitalSignsCardKt\n*L\n76#1:208\n143#1:363\n166#1:386\n171#1:387\n198#1:455\n39#1:478\n41#1:479\n43#1:480\n45#1:481\n47#1:482\n49#1:483\n50#1:484\n70#1:209,6\n70#1:243\n70#1:476\n70#1:215,11\n78#1:250,11\n78#1:288\n107#1:298,11\n127#1:334,11\n127#1:367\n107#1:372\n163#1:394,11\n173#1:425,11\n173#1:465\n163#1:470\n70#1:475\n70#1:226,8\n70#1:240,3\n78#1:261,8\n78#1:275,3\n78#1:285,3\n107#1:309,8\n107#1:323,3\n127#1:345,8\n127#1:359,3\n127#1:364,3\n107#1:369,3\n163#1:405,8\n163#1:419,3\n173#1:436,8\n173#1:450,3\n173#1:462,3\n163#1:467,3\n70#1:472,3\n70#1:234,6\n78#1:269,6\n107#1:317,6\n127#1:353,6\n163#1:413,6\n173#1:444,6\n78#1:244,6\n78#1:278\n78#1:289\n107#1:296,2\n107#1:326\n127#1:327,7\n127#1:362\n127#1:368\n107#1:373\n173#1:423,2\n173#1:453\n173#1:466\n97#1:279,6\n113#1:290,6\n151#1:374,6\n156#1:380,6\n199#1:456,6\n163#1:388,6\n163#1:422\n163#1:471\n186#1:454\n151#1:477\n*E\n"})
/* loaded from: classes10.dex */
public final class VitalSignsCardKt {
    public static final float a;
    public static final float f;
    public static final float b = Dp.m4370constructorimpl(48);
    public static final float c = Dp.m4370constructorimpl((float) 0.33d);
    public static final float d = Dp.m4370constructorimpl(8);
    public static final float e = Dp.m4370constructorimpl(24);
    public static final float g = Dp.m4370constructorimpl(20);

    static {
        float f2 = 12;
        a = Dp.m4370constructorimpl(f2);
        f = Dp.m4370constructorimpl(f2);
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x02fd  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0342  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0381  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x03c3  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x03cf  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x03d3  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0400  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x04b0  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x04bc  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x04c0  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x04ed  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0583  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x05c5  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x05f2  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0601  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0631  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0645  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x08ae  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x08c9  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x08d7  */
    /* JADX WARN: Removed duplicated region for block: B:207:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x02a1  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void f(@NotNull final CycleViewModel cycleViewModel, @NotNull final String wristTemperatureValue, @Nullable Function0<Unit> function0, @Nullable Function0<Unit> function02, @Nullable Function0<Unit> function03, @Nullable Composer composer, final int i, final int i2) {
        int i3;
        Function0<Unit> function04;
        int i4;
        Function0<Unit> function05;
        int i5;
        Function0<Unit> function06;
        final Function0<Unit> function07;
        int currentCompositeKeyHash;
        Composer composerM1583constructorimpl;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash;
        int currentCompositeKeyHash2;
        Composer composerM1583constructorimpl2;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2;
        final Function0<Unit> function08;
        Modifier.Companion companion;
        RowScopeInstance rowScopeInstance;
        Modifier.Companion companion2;
        Modifier modifierM236clickableXHw0xAI$default;
        int currentCompositeKeyHash3;
        Composer composerM1583constructorimpl3;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3;
        int currentCompositeKeyHash4;
        Composer composerM1583constructorimpl4;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4;
        RowScopeInstance rowScopeInstance2;
        Object objRememberedValue;
        Composer.Companion companion3;
        final CycleViewModel cycleViewModel2;
        State state;
        boolean zChangedInstance;
        Object objRememberedValue2;
        Object obj;
        final Function0<Unit> function09;
        final Function0<Unit> function010;
        final Function0<Unit> function011;
        final Function0<Unit> function012;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(cycleViewModel, "cycleViewModel");
        Intrinsics.checkNotNullParameter(wristTemperatureValue, "wristTemperatureValue");
        Composer composerStartRestartGroup = composer.startRestartGroup(-347047075);
        if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(cycleViewModel) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(wristTemperatureValue) ? 32 : 16;
        }
        int i6 = i2 & 4;
        if (i6 != 0) {
            i3 |= RendererCapabilities.DECODER_SUPPORT_MASK;
        } else {
            if ((i & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
                function04 = function0;
                i3 |= composerStartRestartGroup.changedInstance(function04) ? 256 : 128;
            }
            i4 = i2 & 8;
            if (i4 == 0) {
                i3 |= ConfigPackage.FRAME_SIZE_4;
            } else {
                if ((i & ConfigPackage.FRAME_SIZE_4) == 0) {
                    function05 = function02;
                    i3 |= composerStartRestartGroup.changedInstance(function05) ? 2048 : 1024;
                }
                i5 = i2 & 16;
                if (i5 == 0) {
                    if ((i & 24576) == 0) {
                        function06 = function03;
                        i3 |= composerStartRestartGroup.changedInstance(function06) ? 16384 : 8192;
                    }
                    if ((i3 & 9363) == 9362 || !composerStartRestartGroup.getSkipping()) {
                        if (i6 != 0) {
                            function04 = null;
                        }
                        if (i4 != 0) {
                            function05 = null;
                        }
                        if (i5 != 0) {
                            function06 = null;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-347047075, i3, -1, "com.heytap.health.menstrual_period.view.compose.VitalSignsCard (VitalSignsCard.kt:68)");
                        }
                        Modifier.Companion companion4 = Modifier.INSTANCE;
                        function07 = function04;
                        float f2 = 16;
                        Modifier modifierM555paddingVpY3zN4 = PaddingKt.m555paddingVpY3zN4(BackgroundKt.m201backgroundbw27NRU(companion4, ColorResources_androidKt.colorResource(R$color.menstrual_common_bg, composerStartRestartGroup, 0), RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(a)), Dp.m4370constructorimpl(f2), Dp.m4370constructorimpl(6));
                        composerStartRestartGroup.startReplaceableGroup(-483455358);
                        Arrangement arrangement = Arrangement.INSTANCE;
                        Arrangement.Vertical top = arrangement.getTop();
                        Alignment.Companion companion5 = Alignment.INSTANCE;
                        MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(top, companion5.getStart(), composerStartRestartGroup, 0);
                        composerStartRestartGroup.startReplaceableGroup(-1323940314);
                        currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                        CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        ComposeUiNode.Companion companion6 = ComposeUiNode.INSTANCE;
                        Function0<ComposeUiNode> constructor = companion6.getConstructor();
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
                        Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyColumnMeasurePolicy, companion6.getSetMeasurePolicy());
                        Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion6.getSetResolvedCompositionLocals());
                        setCompositeKeyHash = companion6.getSetCompositeKeyHash();
                        if (!composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                            composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        }
                        function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                        composerStartRestartGroup.startReplaceableGroup(2058660585);
                        ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                        Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(companion4, 0.0f, 1, null);
                        int i7 = i3;
                        float f3 = b;
                        Modifier modifierM589height3ABfNKs = SizeKt.m589height3ABfNKs(modifierFillMaxWidth$default, f3);
                        Alignment.Vertical centerVertically = companion5.getCenterVertically();
                        composerStartRestartGroup.startReplaceableGroup(693286680);
                        MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(arrangement.getStart(), centerVertically, composerStartRestartGroup, 48);
                        composerStartRestartGroup.startReplaceableGroup(-1323940314);
                        currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                        CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Function0<ComposeUiNode> constructor2 = companion6.getConstructor();
                        Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifierM589height3ABfNKs);
                        if (composerStartRestartGroup.getApplier() == null) {
                            ComposablesKt.invalidApplier();
                        }
                        composerStartRestartGroup.startReusableNode();
                        if (composerStartRestartGroup.getInserting()) {
                            composerStartRestartGroup.useNode();
                        } else {
                            composerStartRestartGroup.createNode(constructor2);
                        }
                        composerM1583constructorimpl2 = Updater.m1583constructorimpl(composerStartRestartGroup);
                        Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyRowMeasurePolicy, companion6.getSetMeasurePolicy());
                        Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap2, companion6.getSetResolvedCompositionLocals());
                        setCompositeKeyHash2 = companion6.getSetCompositeKeyHash();
                        if (!composerM1583constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                            composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                            composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                        }
                        function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                        composerStartRestartGroup.startReplaceableGroup(2058660585);
                        RowScopeInstance rowScopeInstance3 = RowScopeInstance.INSTANCE;
                        String strStringResource = StringResources_androidKt.stringResource(R$string.health_menstrual_period_vital_signs_data, composerStartRestartGroup, 0);
                        int i8 = R$color.menstrual_90_E6000000;
                        function08 = function06;
                        long jColorResource = ColorResources_androidKt.colorResource(i8, composerStartRestartGroup, 0);
                        FontWeight.Companion companion7 = FontWeight.INSTANCE;
                        TextKt.m1514Text4IGK_g(strStringResource, (Modifier) null, jColorResource, TextUnitKt.getSp(16), (FontStyle) null, companion7.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, 199680, 0, 131026);
                        SpacerKt.Spacer(RowScope.weight$default(rowScopeInstance3, companion4, 1.0f, false, 2, null), composerStartRestartGroup, 0);
                        if (function08 == null) {
                            composerStartRestartGroup.startReplaceGroup(1927196117);
                            Painter painterPainterResource = PainterResources_androidKt.painterResource(R$drawable.lib_base_menu_information, composerStartRestartGroup, 0);
                            Modifier modifierM603size3ABfNKs = SizeKt.m603size3ABfNKs(companion4, e);
                            boolean z = (57344 & i7) == 16384;
                            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                            if (z || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue3 = new Function0() { // from class: com.oplus.aiunit.vision.hmo
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return VitalSignsCardKt.h(function08);
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                            }
                            rowScopeInstance = rowScopeInstance3;
                            companion = companion4;
                            ImageKt.Image(painterPainterResource, (String) null, ClickableKt.m236clickableXHw0xAI$default(modifierM603size3ABfNKs, false, null, null, (Function0) objRememberedValue3, 7, null), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composerStartRestartGroup, 48, 120);
                        } else {
                            companion = companion4;
                            rowScopeInstance = rowScopeInstance3;
                            composerStartRestartGroup.startReplaceGroup(1923936095);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        composerStartRestartGroup.endReplaceableGroup();
                        composerStartRestartGroup.endNode();
                        composerStartRestartGroup.endReplaceableGroup();
                        composerStartRestartGroup.endReplaceableGroup();
                        BoxKt.Box(BackgroundKt.m202backgroundbw27NRU$default(SizeKt.m589height3ABfNKs(SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), c), ColorResources_androidKt.colorResource(R$color.menstrual_10_1A000000, composerStartRestartGroup, 0), null, 2, null), composerStartRestartGroup, 0);
                        Modifier modifierM589height3ABfNKs2 = SizeKt.m589height3ABfNKs(SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), f3);
                        if (function07 == null) {
                            composerStartRestartGroup.startReplaceGroup(2000602137);
                            boolean z2 = (i7 & 896) == 256;
                            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                            if (z2 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue4 = new Function0() { // from class: com.oplus.aiunit.vision.imo
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return VitalSignsCardKt.i(function07);
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                            }
                            Modifier.Companion companion8 = companion;
                            modifierM236clickableXHw0xAI$default = ClickableKt.m236clickableXHw0xAI$default(companion8, false, null, null, (Function0) objRememberedValue4, 7, null);
                            companion2 = companion8;
                            composerStartRestartGroup.endReplaceGroup();
                        } else {
                            companion2 = companion;
                            composerStartRestartGroup.startReplaceGroup(2000704003);
                            composerStartRestartGroup.endReplaceGroup();
                            modifierM236clickableXHw0xAI$default = companion2;
                        }
                        Modifier modifierThen = modifierM589height3ABfNKs2.then(modifierM236clickableXHw0xAI$default);
                        Arrangement.HorizontalOrVertical spaceBetween = arrangement.getSpaceBetween();
                        Alignment.Vertical centerVertically2 = companion5.getCenterVertically();
                        composerStartRestartGroup.startReplaceableGroup(693286680);
                        MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(spaceBetween, centerVertically2, composerStartRestartGroup, 54);
                        composerStartRestartGroup.startReplaceableGroup(-1323940314);
                        currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                        CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Function0<ComposeUiNode> constructor3 = companion6.getConstructor();
                        Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf3 = LayoutKt.modifierMaterializerOf(modifierThen);
                        if (composerStartRestartGroup.getApplier() == null) {
                            ComposablesKt.invalidApplier();
                        }
                        composerStartRestartGroup.startReusableNode();
                        if (composerStartRestartGroup.getInserting()) {
                            composerStartRestartGroup.useNode();
                        } else {
                            composerStartRestartGroup.createNode(constructor3);
                        }
                        composerM1583constructorimpl3 = Updater.m1583constructorimpl(composerStartRestartGroup);
                        Updater.m1590setimpl(composerM1583constructorimpl3, measurePolicyRowMeasurePolicy2, companion6.getSetMeasurePolicy());
                        Updater.m1590setimpl(composerM1583constructorimpl3, currentCompositionLocalMap3, companion6.getSetResolvedCompositionLocals());
                        setCompositeKeyHash3 = companion6.getSetCompositeKeyHash();
                        if (!composerM1583constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                            composerM1583constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                            composerM1583constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                        }
                        function3ModifierMaterializerOf3.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                        composerStartRestartGroup.startReplaceableGroup(2058660585);
                        Modifier.Companion companion9 = companion2;
                        TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(R$string.health_menstrual_period_wrist_temperature, composerStartRestartGroup, 0), (Modifier) null, ColorResources_androidKt.colorResource(i8, composerStartRestartGroup, 0), TextUnitKt.getSp(14), (FontStyle) null, companion7.getW400(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, 199680, 0, 131026);
                        Alignment.Vertical centerVertically3 = companion5.getCenterVertically();
                        composerStartRestartGroup.startReplaceableGroup(693286680);
                        MeasurePolicy measurePolicyRowMeasurePolicy3 = RowKt.rowMeasurePolicy(arrangement.getStart(), centerVertically3, composerStartRestartGroup, 48);
                        composerStartRestartGroup.startReplaceableGroup(-1323940314);
                        currentCompositeKeyHash4 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                        CompositionLocalMap currentCompositionLocalMap4 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Function0<ComposeUiNode> constructor4 = companion6.getConstructor();
                        Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf4 = LayoutKt.modifierMaterializerOf(companion9);
                        if (composerStartRestartGroup.getApplier() == null) {
                            ComposablesKt.invalidApplier();
                        }
                        composerStartRestartGroup.startReusableNode();
                        if (composerStartRestartGroup.getInserting()) {
                            composerStartRestartGroup.useNode();
                        } else {
                            composerStartRestartGroup.createNode(constructor4);
                        }
                        composerM1583constructorimpl4 = Updater.m1583constructorimpl(composerStartRestartGroup);
                        Updater.m1590setimpl(composerM1583constructorimpl4, measurePolicyRowMeasurePolicy3, companion6.getSetMeasurePolicy());
                        Updater.m1590setimpl(composerM1583constructorimpl4, currentCompositionLocalMap4, companion6.getSetResolvedCompositionLocals());
                        setCompositeKeyHash4 = companion6.getSetCompositeKeyHash();
                        if (!composerM1583constructorimpl4.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl4.rememberedValue(), Integer.valueOf(currentCompositeKeyHash4))) {
                            composerM1583constructorimpl4.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash4));
                            composerM1583constructorimpl4.apply(Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash4);
                        }
                        function3ModifierMaterializerOf4.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                        composerStartRestartGroup.startReplaceableGroup(2058660585);
                        Function0<Unit> function013 = function05;
                        RowScopeInstance rowScopeInstance4 = rowScopeInstance;
                        TextKt.m1514Text4IGK_g(wristTemperatureValue, rowScopeInstance.align(companion9, companion5.getCenterVertically()), ColorResources_androidKt.colorResource(i8, composerStartRestartGroup, 0), TextUnitKt.getSp(16), (FontStyle) null, companion7.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, ((i7 >> 3) & 14) | 199680, 0, 131024);
                        composerStartRestartGroup = composerStartRestartGroup;
                        if (function07 == null) {
                            composerStartRestartGroup.startReplaceGroup(-1528853704);
                            rowScopeInstance2 = rowScopeInstance4;
                            ImageKt.Image(PainterResources_androidKt.painterResource(R$drawable.lib_base_right_arrow, composerStartRestartGroup, 0), (String) null, rowScopeInstance2.align(PaddingKt.m558paddingqDBjuR0$default(SizeKt.m605sizeVpY3zN4(companion9, f, g), Dp.m4370constructorimpl(4), 0.0f, 0.0f, 0.0f, 14, null), companion5.getCenterVertically()), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composerStartRestartGroup, 48, 120);
                        } else {
                            rowScopeInstance2 = rowScopeInstance4;
                            composerStartRestartGroup.startReplaceGroup(-1533928838);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        composerStartRestartGroup.endReplaceableGroup();
                        composerStartRestartGroup.endNode();
                        composerStartRestartGroup.endReplaceableGroup();
                        composerStartRestartGroup.endReplaceableGroup();
                        composerStartRestartGroup.endReplaceableGroup();
                        composerStartRestartGroup.endNode();
                        composerStartRestartGroup.endReplaceableGroup();
                        composerStartRestartGroup.endReplaceableGroup();
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        companion3 = Composer.INSTANCE;
                        if (objRememberedValue != companion3.getEmpty()) {
                            cycleViewModel2 = cycleViewModel;
                            objRememberedValue = SnapshotStateKt.derivedStateOf(new Function0() { // from class: com.oplus.aiunit.vision.jmo
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Boolean.valueOf(VitalSignsCardKt.j(cycleViewModel2));
                                }
                            });
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            cycleViewModel2 = cycleViewModel;
                        }
                        state = (State) objRememberedValue;
                        LocalDate localDateNow = LocalDate.now();
                        Intrinsics.checkNotNullExpressionValue(localDateNow, "now(...)");
                        int iS = z45.s(localDateNow);
                        Boolean boolValueOf = Boolean.valueOf(k(state));
                        Integer numValueOf = Integer.valueOf(iS);
                        zChangedInstance = composerStartRestartGroup.changedInstance(cycleViewModel2);
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (!zChangedInstance || objRememberedValue2 == companion3.getEmpty()) {
                            obj = null;
                            objRememberedValue2 = new VitalSignsCardKt$VitalSignsCard$1$4$1(cycleViewModel2, state, null);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        } else {
                            obj = null;
                        }
                        EffectsKt.LaunchedEffect(boolValueOf, numValueOf, (Function2) objRememberedValue2, composerStartRestartGroup, 0);
                        if (k(state)) {
                            function09 = function013;
                            composerStartRestartGroup.startReplaceGroup(1996586459);
                        } else {
                            composerStartRestartGroup.startReplaceGroup(2002681400);
                            float f4 = 12;
                            Modifier modifierM555paddingVpY3zN42 = PaddingKt.m555paddingVpY3zN4(BackgroundKt.m201backgroundbw27NRU(PaddingKt.m558paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(companion9, 0.0f, 1, obj), 0.0f, Dp.m4370constructorimpl(f4), 0.0f, Dp.m4370constructorimpl(f2), 5, null), ColorResources_androidKt.colorResource(com.heytap.health.health_base.R$color.health_base_bubble_bg, composerStartRestartGroup, 0), RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(d)), Dp.m4370constructorimpl(f4), Dp.m4370constructorimpl(10));
                            composerStartRestartGroup.startReplaceableGroup(733328855);
                            MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(companion5.getTopStart(), false, composerStartRestartGroup, 0);
                            composerStartRestartGroup.startReplaceableGroup(-1323940314);
                            int currentCompositeKeyHash5 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                            CompositionLocalMap currentCompositionLocalMap5 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                            Function0<ComposeUiNode> constructor5 = companion6.getConstructor();
                            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf5 = LayoutKt.modifierMaterializerOf(modifierM555paddingVpY3zN42);
                            if (composerStartRestartGroup.getApplier() == null) {
                                ComposablesKt.invalidApplier();
                            }
                            composerStartRestartGroup.startReusableNode();
                            if (composerStartRestartGroup.getInserting()) {
                                composerStartRestartGroup.createNode(constructor5);
                            } else {
                                composerStartRestartGroup.useNode();
                            }
                            Composer composerM1583constructorimpl5 = Updater.m1583constructorimpl(composerStartRestartGroup);
                            Updater.m1590setimpl(composerM1583constructorimpl5, measurePolicyRememberBoxMeasurePolicy, companion6.getSetMeasurePolicy());
                            Updater.m1590setimpl(composerM1583constructorimpl5, currentCompositionLocalMap5, companion6.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = companion6.getSetCompositeKeyHash();
                            if (composerM1583constructorimpl5.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl5.rememberedValue(), Integer.valueOf(currentCompositeKeyHash5))) {
                                composerM1583constructorimpl5.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash5));
                                composerM1583constructorimpl5.apply(Integer.valueOf(currentCompositeKeyHash5), setCompositeKeyHash5);
                            }
                            function3ModifierMaterializerOf5.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                            composerStartRestartGroup.startReplaceableGroup(2058660585);
                            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                            Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(companion9, 0.0f, 1, obj);
                            Arrangement.HorizontalOrVertical spaceBetween2 = arrangement.getSpaceBetween();
                            Alignment.Vertical centerVertically4 = companion5.getCenterVertically();
                            composerStartRestartGroup.startReplaceableGroup(693286680);
                            MeasurePolicy measurePolicyRowMeasurePolicy4 = RowKt.rowMeasurePolicy(spaceBetween2, centerVertically4, composerStartRestartGroup, 54);
                            composerStartRestartGroup.startReplaceableGroup(-1323940314);
                            int currentCompositeKeyHash6 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                            CompositionLocalMap currentCompositionLocalMap6 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                            Function0<ComposeUiNode> constructor6 = companion6.getConstructor();
                            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf6 = LayoutKt.modifierMaterializerOf(modifierFillMaxWidth$default2);
                            if (composerStartRestartGroup.getApplier() == null) {
                                ComposablesKt.invalidApplier();
                            }
                            composerStartRestartGroup.startReusableNode();
                            if (composerStartRestartGroup.getInserting()) {
                                composerStartRestartGroup.createNode(constructor6);
                            } else {
                                composerStartRestartGroup.useNode();
                            }
                            Composer composerM1583constructorimpl6 = Updater.m1583constructorimpl(composerStartRestartGroup);
                            Updater.m1590setimpl(composerM1583constructorimpl6, measurePolicyRowMeasurePolicy4, companion6.getSetMeasurePolicy());
                            Updater.m1590setimpl(composerM1583constructorimpl6, currentCompositionLocalMap6, companion6.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash6 = companion6.getSetCompositeKeyHash();
                            if (composerM1583constructorimpl6.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl6.rememberedValue(), Integer.valueOf(currentCompositeKeyHash6))) {
                                composerM1583constructorimpl6.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash6));
                                composerM1583constructorimpl6.apply(Integer.valueOf(currentCompositeKeyHash6), setCompositeKeyHash6);
                            }
                            function3ModifierMaterializerOf6.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                            composerStartRestartGroup.startReplaceableGroup(2058660585);
                            TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(R$string.health_menstrual_period_wrist_temperature_tip, composerStartRestartGroup, 0), RowScope.weight$default(rowScopeInstance2, companion9, 1.0f, false, 2, null), ColorResources_androidKt.colorResource(i8, composerStartRestartGroup, 0), TextUnitKt.getSp(14), (FontStyle) null, companion7.getW400(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, 199680, 0, 131024);
                            composerStartRestartGroup = composerStartRestartGroup;
                            function09 = function013;
                            if (function09 != null) {
                                composerStartRestartGroup.startReplaceGroup(1276684543);
                                Context context = (Context) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalContext());
                                String strStringResource2 = StringResources_androidKt.stringResource(R$string.health_menstrual_period_view, composerStartRestartGroup, 0);
                                long jColor = ColorKt.Color(zb2.a(context, R$attr.couiColorPrimary));
                                long sp = TextUnitKt.getSp(14);
                                FontWeight medium = companion7.getMedium();
                                Modifier modifierM558paddingqDBjuR0$default = PaddingKt.m558paddingqDBjuR0$default(companion9, Dp.m4370constructorimpl(8), 0.0f, 0.0f, 0.0f, 14, null);
                                boolean z3 = (i7 & 7168) == 2048;
                                Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                                if (z3 || objRememberedValue5 == companion3.getEmpty()) {
                                    objRememberedValue5 = new Function0() { // from class: com.oplus.aiunit.vision.kmo
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return VitalSignsCardKt.g(function09);
                                        }
                                    };
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                                }
                                TextKt.m1514Text4IGK_g(strStringResource2, ClickableKt.m236clickableXHw0xAI$default(modifierM558paddingqDBjuR0$default, false, null, null, (Function0) objRememberedValue5, 7, null), jColor, sp, (FontStyle) null, medium, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, 199680, 0, 131024);
                                composerStartRestartGroup = composerStartRestartGroup;
                            } else {
                                composerStartRestartGroup.startReplaceGroup(1269522272);
                            }
                            composerStartRestartGroup.endReplaceGroup();
                            composerStartRestartGroup.endReplaceableGroup();
                            composerStartRestartGroup.endNode();
                            composerStartRestartGroup.endReplaceableGroup();
                            composerStartRestartGroup.endReplaceableGroup();
                            composerStartRestartGroup.endReplaceableGroup();
                            composerStartRestartGroup.endNode();
                            composerStartRestartGroup.endReplaceableGroup();
                            composerStartRestartGroup.endReplaceableGroup();
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        composerStartRestartGroup.endReplaceableGroup();
                        composerStartRestartGroup.endNode();
                        composerStartRestartGroup.endReplaceableGroup();
                        composerStartRestartGroup.endReplaceableGroup();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        function010 = function09;
                        function011 = function07;
                        function012 = function08;
                    } else {
                        composerStartRestartGroup.skipToGroupEnd();
                        function010 = function05;
                        function012 = function06;
                        function011 = function04;
                    }
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup == null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.lmo
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj2, Object obj3) {
                                return VitalSignsCardKt.l(cycleViewModel, wristTemperatureValue, function011, function010, function012, i, i2, (Composer) obj2, ((Integer) obj3).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                i3 |= 24576;
                function06 = function03;
                if ((i3 & 9363) == 9362) {
                    if (i6 != 0) {
                    }
                    if (i4 != 0) {
                    }
                    if (i5 != 0) {
                    }
                    if (ComposerKt.isTraceInProgress()) {
                    }
                    Modifier.Companion companion42 = Modifier.INSTANCE;
                    function07 = function04;
                    float f22 = 16;
                    Modifier modifierM555paddingVpY3zN43 = PaddingKt.m555paddingVpY3zN4(BackgroundKt.m201backgroundbw27NRU(companion42, ColorResources_androidKt.colorResource(R$color.menstrual_common_bg, composerStartRestartGroup, 0), RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(a)), Dp.m4370constructorimpl(f22), Dp.m4370constructorimpl(6));
                    composerStartRestartGroup.startReplaceableGroup(-483455358);
                    Arrangement arrangement2 = Arrangement.INSTANCE;
                    Arrangement.Vertical top2 = arrangement2.getTop();
                    Alignment.Companion companion52 = Alignment.INSTANCE;
                    MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(top2, companion52.getStart(), composerStartRestartGroup, 0);
                    composerStartRestartGroup.startReplaceableGroup(-1323940314);
                    currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap7 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    ComposeUiNode.Companion companion62 = ComposeUiNode.INSTANCE;
                    Function0<ComposeUiNode> constructor7 = companion62.getConstructor();
                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf7 = LayoutKt.modifierMaterializerOf(modifierM555paddingVpY3zN43);
                    if (composerStartRestartGroup.getApplier() == null) {
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                    }
                    composerM1583constructorimpl = Updater.m1583constructorimpl(composerStartRestartGroup);
                    Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyColumnMeasurePolicy2, companion62.getSetMeasurePolicy());
                    Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap7, companion62.getSetResolvedCompositionLocals());
                    setCompositeKeyHash = companion62.getSetCompositeKeyHash();
                    if (!composerM1583constructorimpl.getInserting()) {
                        composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        function3ModifierMaterializerOf7.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                        composerStartRestartGroup.startReplaceableGroup(2058660585);
                        ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                        Modifier modifierFillMaxWidth$default3 = SizeKt.fillMaxWidth$default(companion42, 0.0f, 1, null);
                        int i72 = i3;
                        float f32 = b;
                        Modifier modifierM589height3ABfNKs3 = SizeKt.m589height3ABfNKs(modifierFillMaxWidth$default3, f32);
                        Alignment.Vertical centerVertically5 = companion52.getCenterVertically();
                        composerStartRestartGroup.startReplaceableGroup(693286680);
                        MeasurePolicy measurePolicyRowMeasurePolicy5 = RowKt.rowMeasurePolicy(arrangement2.getStart(), centerVertically5, composerStartRestartGroup, 48);
                        composerStartRestartGroup.startReplaceableGroup(-1323940314);
                        currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                        CompositionLocalMap currentCompositionLocalMap22 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Function0<ComposeUiNode> constructor22 = companion62.getConstructor();
                        Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf22 = LayoutKt.modifierMaterializerOf(modifierM589height3ABfNKs3);
                        if (composerStartRestartGroup.getApplier() == null) {
                        }
                        composerStartRestartGroup.startReusableNode();
                        if (composerStartRestartGroup.getInserting()) {
                        }
                        composerM1583constructorimpl2 = Updater.m1583constructorimpl(composerStartRestartGroup);
                        Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyRowMeasurePolicy5, companion62.getSetMeasurePolicy());
                        Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap22, companion62.getSetResolvedCompositionLocals());
                        setCompositeKeyHash2 = companion62.getSetCompositeKeyHash();
                        if (!composerM1583constructorimpl2.getInserting()) {
                            composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                            composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                            function3ModifierMaterializerOf22.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                            composerStartRestartGroup.startReplaceableGroup(2058660585);
                            RowScopeInstance rowScopeInstance32 = RowScopeInstance.INSTANCE;
                            String strStringResource3 = StringResources_androidKt.stringResource(R$string.health_menstrual_period_vital_signs_data, composerStartRestartGroup, 0);
                            int i82 = R$color.menstrual_90_E6000000;
                            function08 = function06;
                            long jColorResource2 = ColorResources_androidKt.colorResource(i82, composerStartRestartGroup, 0);
                            FontWeight.Companion companion72 = FontWeight.INSTANCE;
                            TextKt.m1514Text4IGK_g(strStringResource3, (Modifier) null, jColorResource2, TextUnitKt.getSp(16), (FontStyle) null, companion72.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, 199680, 0, 131026);
                            SpacerKt.Spacer(RowScope.weight$default(rowScopeInstance32, companion42, 1.0f, false, 2, null), composerStartRestartGroup, 0);
                            if (function08 == null) {
                            }
                            composerStartRestartGroup.endReplaceGroup();
                            composerStartRestartGroup.endReplaceableGroup();
                            composerStartRestartGroup.endNode();
                            composerStartRestartGroup.endReplaceableGroup();
                            composerStartRestartGroup.endReplaceableGroup();
                            BoxKt.Box(BackgroundKt.m202backgroundbw27NRU$default(SizeKt.m589height3ABfNKs(SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), c), ColorResources_androidKt.colorResource(R$color.menstrual_10_1A000000, composerStartRestartGroup, 0), null, 2, null), composerStartRestartGroup, 0);
                            Modifier modifierM589height3ABfNKs22 = SizeKt.m589height3ABfNKs(SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), f32);
                            if (function07 == null) {
                            }
                            Modifier modifierThen2 = modifierM589height3ABfNKs22.then(modifierM236clickableXHw0xAI$default);
                            Arrangement.HorizontalOrVertical spaceBetween3 = arrangement2.getSpaceBetween();
                            Alignment.Vertical centerVertically22 = companion52.getCenterVertically();
                            composerStartRestartGroup.startReplaceableGroup(693286680);
                            MeasurePolicy measurePolicyRowMeasurePolicy22 = RowKt.rowMeasurePolicy(spaceBetween3, centerVertically22, composerStartRestartGroup, 54);
                            composerStartRestartGroup.startReplaceableGroup(-1323940314);
                            currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                            CompositionLocalMap currentCompositionLocalMap32 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                            Function0<ComposeUiNode> constructor32 = companion62.getConstructor();
                            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf32 = LayoutKt.modifierMaterializerOf(modifierThen2);
                            if (composerStartRestartGroup.getApplier() == null) {
                            }
                            composerStartRestartGroup.startReusableNode();
                            if (composerStartRestartGroup.getInserting()) {
                            }
                            composerM1583constructorimpl3 = Updater.m1583constructorimpl(composerStartRestartGroup);
                            Updater.m1590setimpl(composerM1583constructorimpl3, measurePolicyRowMeasurePolicy22, companion62.getSetMeasurePolicy());
                            Updater.m1590setimpl(composerM1583constructorimpl3, currentCompositionLocalMap32, companion62.getSetResolvedCompositionLocals());
                            setCompositeKeyHash3 = companion62.getSetCompositeKeyHash();
                            if (!composerM1583constructorimpl3.getInserting()) {
                                composerM1583constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                                composerM1583constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                                function3ModifierMaterializerOf32.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                                composerStartRestartGroup.startReplaceableGroup(2058660585);
                                Modifier.Companion companion92 = companion2;
                                TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(R$string.health_menstrual_period_wrist_temperature, composerStartRestartGroup, 0), (Modifier) null, ColorResources_androidKt.colorResource(i82, composerStartRestartGroup, 0), TextUnitKt.getSp(14), (FontStyle) null, companion72.getW400(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, 199680, 0, 131026);
                                Alignment.Vertical centerVertically32 = companion52.getCenterVertically();
                                composerStartRestartGroup.startReplaceableGroup(693286680);
                                MeasurePolicy measurePolicyRowMeasurePolicy32 = RowKt.rowMeasurePolicy(arrangement2.getStart(), centerVertically32, composerStartRestartGroup, 48);
                                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                                currentCompositeKeyHash4 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                                CompositionLocalMap currentCompositionLocalMap42 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                                Function0<ComposeUiNode> constructor42 = companion62.getConstructor();
                                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf42 = LayoutKt.modifierMaterializerOf(companion92);
                                if (composerStartRestartGroup.getApplier() == null) {
                                }
                                composerStartRestartGroup.startReusableNode();
                                if (composerStartRestartGroup.getInserting()) {
                                }
                                composerM1583constructorimpl4 = Updater.m1583constructorimpl(composerStartRestartGroup);
                                Updater.m1590setimpl(composerM1583constructorimpl4, measurePolicyRowMeasurePolicy32, companion62.getSetMeasurePolicy());
                                Updater.m1590setimpl(composerM1583constructorimpl4, currentCompositionLocalMap42, companion62.getSetResolvedCompositionLocals());
                                setCompositeKeyHash4 = companion62.getSetCompositeKeyHash();
                                if (!composerM1583constructorimpl4.getInserting()) {
                                    composerM1583constructorimpl4.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash4));
                                    composerM1583constructorimpl4.apply(Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash4);
                                    function3ModifierMaterializerOf42.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                                    composerStartRestartGroup.startReplaceableGroup(2058660585);
                                    Function0<Unit> function0132 = function05;
                                    RowScopeInstance rowScopeInstance42 = rowScopeInstance;
                                    TextKt.m1514Text4IGK_g(wristTemperatureValue, rowScopeInstance.align(companion92, companion52.getCenterVertically()), ColorResources_androidKt.colorResource(i82, composerStartRestartGroup, 0), TextUnitKt.getSp(16), (FontStyle) null, companion72.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, ((i72 >> 3) & 14) | 199680, 0, 131024);
                                    composerStartRestartGroup = composerStartRestartGroup;
                                    if (function07 == null) {
                                    }
                                    composerStartRestartGroup.endReplaceGroup();
                                    composerStartRestartGroup.endReplaceableGroup();
                                    composerStartRestartGroup.endNode();
                                    composerStartRestartGroup.endReplaceableGroup();
                                    composerStartRestartGroup.endReplaceableGroup();
                                    composerStartRestartGroup.endReplaceableGroup();
                                    composerStartRestartGroup.endNode();
                                    composerStartRestartGroup.endReplaceableGroup();
                                    composerStartRestartGroup.endReplaceableGroup();
                                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                                    companion3 = Composer.INSTANCE;
                                    if (objRememberedValue != companion3.getEmpty()) {
                                    }
                                    state = (State) objRememberedValue;
                                    LocalDate localDateNow2 = LocalDate.now();
                                    Intrinsics.checkNotNullExpressionValue(localDateNow2, "now(...)");
                                    int iS2 = z45.s(localDateNow2);
                                    Boolean boolValueOf2 = Boolean.valueOf(k(state));
                                    Integer numValueOf2 = Integer.valueOf(iS2);
                                    zChangedInstance = composerStartRestartGroup.changedInstance(cycleViewModel2);
                                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                                    if (zChangedInstance) {
                                        obj = null;
                                        objRememberedValue2 = new VitalSignsCardKt$VitalSignsCard$1$4$1(cycleViewModel2, state, null);
                                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                                        EffectsKt.LaunchedEffect(boolValueOf2, numValueOf2, (Function2) objRememberedValue2, composerStartRestartGroup, 0);
                                        if (k(state)) {
                                        }
                                        composerStartRestartGroup.endReplaceGroup();
                                        composerStartRestartGroup.endReplaceableGroup();
                                        composerStartRestartGroup.endNode();
                                        composerStartRestartGroup.endReplaceableGroup();
                                        composerStartRestartGroup.endReplaceableGroup();
                                        if (ComposerKt.isTraceInProgress()) {
                                        }
                                        function010 = function09;
                                        function011 = function07;
                                        function012 = function08;
                                    }
                                }
                            }
                        }
                    }
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup == null) {
                }
            }
            function05 = function02;
            i5 = i2 & 16;
            if (i5 == 0) {
            }
            function06 = function03;
            if ((i3 & 9363) == 9362) {
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup == null) {
            }
        }
        function04 = function0;
        i4 = i2 & 8;
        if (i4 == 0) {
        }
        function05 = function02;
        i5 = i2 & 16;
        if (i5 == 0) {
        }
        function06 = function03;
        if ((i3 & 9363) == 9362) {
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
        }
    }

    public static final Unit g(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    public static final Unit h(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    public static final Unit i(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    public static final boolean j(CycleViewModel cycleViewModel) {
        return cycleViewModel.s0().getValue().booleanValue();
    }

    public static final boolean k(State<Boolean> state) {
        return state.getValue().booleanValue();
    }

    public static final Unit l(CycleViewModel cycleViewModel, String str, Function0 function0, Function0 function02, Function0 function03, int i, int i2, Composer composer, int i3) {
        f(cycleViewModel, str, function0, function02, function03, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }
}
