package com.heytap.sports.record.details.cards;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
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
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.res.ColorResources_androidKt;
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
import com.heytap.databaseengine.model.RunExtra;
import com.heytap.databaseengine.model.SportMetaData;
import com.heytap.sporthealth.blib.compose.composable.PieChartKt;
import com.heytap.sports.R$color;
import com.heytap.sports.R$plurals;
import com.heytap.sports.R$string;
import com.oplus.aiunit.vision.cwk;
import com.oplus.aiunit.vision.fwk;
import com.oplus.aiunit.vision.nk8;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\r\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0013\u0010\u0010\u001a\u00020\u0006*\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0012H\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u001a\u001a\u00020\u00152\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001f\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"Lcom/heytap/sports/record/details/cards/h;", "Lcom/heytap/sports/record/details/cards/e0;", "Lcom/heytap/databaseengine/model/SportMetaData;", "metaData", "<init>", "(Lcom/heytap/databaseengine/model/SportMetaData;)V", "", "G", "(Landroidx/compose/runtime/Composer;I)V", "Landroid/content/Context;", "context", "Landroid/view/View;", "cardView", "k", "(Landroid/content/Context;Landroid/view/View;)V", "Landroidx/compose/ui/platform/ComposeView;", "z", "(Landroidx/compose/ui/platform/ComposeView;)V", "", "kcal", "g", "", "I", "(IILandroidx/compose/runtime/Composer;I)Ljava/lang/String;", "", "value", "J", "(Landroid/content/Context;F)Ljava/lang/String;", "Lcom/heytap/databaseengine/model/RunExtra;", "t", "Lcom/heytap/databaseengine/model/RunExtra;", "runExtra", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBurnFatAnalysisCard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BurnFatAnalysisCard.kt\ncom/heytap/sports/record/details/cards/BurnFatAnalysisCard\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 8 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 9 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,181:1\n154#2:182\n154#2:183\n154#2:184\n154#2:220\n154#2:255\n154#2:256\n154#2:257\n154#2:304\n154#2:411\n154#2:412\n154#2:418\n154#2:424\n154#2:497\n154#2:498\n154#2:504\n87#3,6:185\n93#3:219\n86#3,7:375\n93#3:410\n97#3:417\n86#3,7:461\n93#3:496\n97#3:503\n97#3:519\n78#4,11:191\n78#4,11:226\n78#4,11:265\n91#4:297\n91#4:302\n78#4,11:310\n78#4,11:346\n78#4,11:382\n91#4:416\n91#4:422\n78#4,11:432\n78#4,11:468\n91#4:502\n91#4:508\n91#4:513\n91#4:518\n456#5,8:202\n464#5,3:216\n456#5,8:237\n464#5,3:251\n456#5,8:276\n464#5,3:290\n467#5,3:294\n467#5,3:299\n456#5,8:321\n464#5,3:335\n456#5,8:357\n464#5,3:371\n456#5,8:393\n464#5,3:407\n467#5,3:413\n467#5,3:419\n456#5,8:443\n464#5,3:457\n456#5,8:479\n464#5,3:493\n467#5,3:499\n467#5,3:505\n467#5,3:510\n467#5,3:515\n3737#6,6:210\n3737#6,6:245\n3737#6,6:284\n3737#6,6:329\n3737#6,6:365\n3737#6,6:401\n3737#6,6:451\n3737#6,6:487\n69#7,5:221\n74#7:254\n78#7:303\n73#8,7:258\n80#8:293\n84#8:298\n75#8,5:305\n80#8:338\n73#8,7:339\n80#8:374\n84#8:423\n73#8,7:425\n80#8:460\n84#8:509\n84#8:514\n77#9:520\n*S KotlinDebug\n*F\n+ 1 BurnFatAnalysisCard.kt\ncom/heytap/sports/record/details/cards/BurnFatAnalysisCard\n*L\n58#1:182\n61#1:183\n63#1:184\n76#1:220\n82#1:255\n83#1:256\n84#1:257\n111#1:304\n118#1:411\n119#1:412\n130#1:418\n136#1:424\n141#1:497\n142#1:498\n153#1:504\n54#1:185,6\n54#1:219\n115#1:375,7\n115#1:410\n115#1:417\n138#1:461,7\n138#1:496\n138#1:503\n54#1:519\n54#1:191,11\n76#1:226,11\n90#1:265,11\n90#1:297\n76#1:302\n110#1:310,11\n114#1:346,11\n115#1:382,11\n115#1:416\n114#1:422\n137#1:432,11\n138#1:468,11\n138#1:502\n137#1:508\n110#1:513\n54#1:518\n54#1:202,8\n54#1:216,3\n76#1:237,8\n76#1:251,3\n90#1:276,8\n90#1:290,3\n90#1:294,3\n76#1:299,3\n110#1:321,8\n110#1:335,3\n114#1:357,8\n114#1:371,3\n115#1:393,8\n115#1:407,3\n115#1:413,3\n114#1:419,3\n137#1:443,8\n137#1:457,3\n138#1:479,8\n138#1:493,3\n138#1:499,3\n137#1:505,3\n110#1:510,3\n54#1:515,3\n54#1:210,6\n76#1:245,6\n90#1:284,6\n110#1:329,6\n114#1:365,6\n115#1:401,6\n137#1:451,6\n138#1:487,6\n76#1:221,5\n76#1:254\n76#1:303\n90#1:258,7\n90#1:293\n90#1:298\n110#1:305,5\n110#1:338\n114#1:339,7\n114#1:374\n114#1:423\n137#1:425,7\n137#1:460\n137#1:509\n110#1:514\n169#1:520\n*E\n"})
/* loaded from: classes7.dex */
public final class h extends e0 {

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public final RunExtra runExtra;

    public h(@NotNull SportMetaData metaData) {
        Intrinsics.checkNotNullParameter(metaData, "metaData");
        RunExtra runExtra = (RunExtra) nk8.a(metaData.getRunExtra(), RunExtra.class);
        this.runExtra = runExtra == null ? new RunExtra(0, 0, 0, 0, 0.0f, 0, 0, 0, 0, 0, 0, 0, 0, 0.0f, 0, 0, null, 0, 0, 0, 0, 0, 0, null, null, null, null, 0, 0, 0.0f, 0, 0, 0, 0, null, 0, 0, null, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0L, 0L, 0, 0.0f, 0.0f, null, 0, 0, 0, 0, 0, 0, 0, null, null, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, null, null, 0, 0, 0, 0, 0, 0, 0, 0, 0L, null, null, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0L, 0, 0, 0, 0L, 0L, 0L, 0, 0, 0, 0, 0, 0, 0, 0, 0, null, null, 0, 0, 0, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0L, 0L, 0L, 0L, 0L, 0L, 0L, null, null, null, null, null, null, null, -1, -1, -1, -1, -1, 8388607, null) : runExtra;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    private final void G(Composer composer, final int i) throws Resources.NotFoundException {
        int i2;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(1882337206);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(this) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1882337206, i2, -1, "com.heytap.sports.record.details.cards.BurnFatAnalysisCard.ComposeContent (BurnFatAnalysisCard.kt:52)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            float f = 16;
            float f2 = 12;
            Modifier modifierM558paddingqDBjuR0$default = PaddingKt.m558paddingqDBjuR0$default(SizeKt.wrapContentHeight$default(SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), null, false, 3, null), Dp.m4370constructorimpl(f), Dp.m4370constructorimpl(f2), Dp.m4370constructorimpl(f), 0.0f, 8, null);
            int i3 = R$color.sports_record_detail_card;
            float f3 = 14;
            Modifier modifierM557paddingqDBjuR0 = PaddingKt.m557paddingqDBjuR0(BackgroundKt.m201backgroundbw27NRU(modifierM558paddingqDBjuR0$default, ColorResources_androidKt.colorResource(i3, composerStartRestartGroup, 0), RoundedCornerShapeKt.m824RoundedCornerShapea9UjIt4(Dp.m4370constructorimpl(f3), Dp.m4370constructorimpl(f3), Dp.m4370constructorimpl(f3), Dp.m4370constructorimpl(f3))), Dp.m4370constructorimpl(30), Dp.m4370constructorimpl(f), Dp.m4370constructorimpl(20), Dp.m4370constructorimpl(f));
            Alignment.Companion companion2 = Alignment.INSTANCE;
            Alignment.Vertical centerVertically = companion2.getCenterVertically();
            composerStartRestartGroup.startReplaceableGroup(693286680);
            Arrangement arrangement = Arrangement.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(arrangement.getStart(), centerVertically, composerStartRestartGroup, 48);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierM557paddingqDBjuR0);
            if (composerStartRestartGroup.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM1583constructorimpl = Updater.m1583constructorimpl(composerStartRestartGroup);
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRowMeasurePolicy, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            long jColorResource = ColorResources_androidKt.colorResource(com.heytap.health.ui.R$color.lib_ui_black, composerStartRestartGroup, 0);
            int iE = fwk.e(this.runExtra.getTotalCal());
            int iE2 = fwk.e((int) this.runExtra.getFatBurningCal());
            int fatBurning = this.runExtra.getFatBurning();
            int i4 = i2;
            int iE3 = fwk.e((int) this.runExtra.getSugarConsumptionCal());
            int sugarConsumption = this.runExtra.getSugarConsumption();
            long jColor = ColorKt.Color(4294947328L);
            long jColor2 = ColorKt.Color(4294928184L);
            Modifier modifierM603size3ABfNKs = SizeKt.m603size3ABfNKs(companion, Dp.m4370constructorimpl(120));
            Alignment center = companion2.getCenter();
            composerStartRestartGroup.startReplaceableGroup(733328855);
            MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(center, false, composerStartRestartGroup, 6);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor2 = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifierM603size3ABfNKs);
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
            Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyRememberBoxMeasurePolicy, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap2, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            PieChartKt.p(CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to(Float.valueOf(iE2), Color.m2049boximpl(jColor)), TuplesKt.to(Float.valueOf(iE3), Color.m2049boximpl(jColor2))}), Dp.m4370constructorimpl(60), Dp.m4370constructorimpl(18), Dp.m4370constructorimpl(2), ColorResources_androidKt.colorResource(i3, composerStartRestartGroup, 0), Color.INSTANCE.m2094getTransparent0d7_KjU(), 0.0f, false, composerStartRestartGroup, 12783024, 64);
            Arrangement.HorizontalOrVertical center2 = arrangement.getCenter();
            Alignment.Horizontal centerHorizontally = companion2.getCenterHorizontally();
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(center2, centerHorizontally, composerStartRestartGroup, 54);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor3 = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf3 = LayoutKt.modifierMaterializerOf(companion);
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
            Updater.m1590setimpl(composerM1583constructorimpl3, measurePolicyColumnMeasurePolicy, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl3, currentCompositionLocalMap3, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                composerM1583constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                composerM1583constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
            }
            function3ModifierMaterializerOf3.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            TextKt.m1514Text4IGK_g(iE + cwk.INSTANCE.b(iE), (Modifier) companion, jColorResource, TextUnitKt.getSp(18), (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, 199728, 0, 131024);
            TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(R$string.sports_record_total_consumption, composerStartRestartGroup, 0), (Modifier) companion, jColorResource, TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, 3120, 0, 131056);
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            Modifier modifierM558paddingqDBjuR0$default2 = PaddingKt.m558paddingqDBjuR0$default(companion, Dp.m4370constructorimpl(f), 0.0f, 0.0f, 0.0f, 14, null);
            Arrangement.HorizontalOrVertical center3 = arrangement.getCenter();
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(center3, companion2.getStart(), composerStartRestartGroup, 6);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash4 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap4 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor4 = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf4 = LayoutKt.modifierMaterializerOf(modifierM558paddingqDBjuR0$default2);
            if (composerStartRestartGroup.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor4);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM1583constructorimpl4 = Updater.m1583constructorimpl(composerStartRestartGroup);
            Updater.m1590setimpl(composerM1583constructorimpl4, measurePolicyColumnMeasurePolicy2, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl4, currentCompositionLocalMap4, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl4.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl4.rememberedValue(), Integer.valueOf(currentCompositeKeyHash4))) {
                composerM1583constructorimpl4.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash4));
                composerM1583constructorimpl4.apply(Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash4);
            }
            function3ModifierMaterializerOf4.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            MeasurePolicy measurePolicyColumnMeasurePolicy3 = ColumnKt.columnMeasurePolicy(arrangement.getTop(), companion2.getStart(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash5 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap5 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor5 = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf5 = LayoutKt.modifierMaterializerOf(companion);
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
            Updater.m1590setimpl(composerM1583constructorimpl5, measurePolicyColumnMeasurePolicy3, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl5, currentCompositionLocalMap5, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl5.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl5.rememberedValue(), Integer.valueOf(currentCompositeKeyHash5))) {
                composerM1583constructorimpl5.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash5));
                composerM1583constructorimpl5.apply(Integer.valueOf(currentCompositeKeyHash5), setCompositeKeyHash5);
            }
            function3ModifierMaterializerOf5.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            Alignment.Vertical centerVertically2 = companion2.getCenterVertically();
            composerStartRestartGroup.startReplaceableGroup(693286680);
            MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(arrangement.getStart(), centerVertically2, composerStartRestartGroup, 48);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash6 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap6 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor6 = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf6 = LayoutKt.modifierMaterializerOf(companion);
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
            Updater.m1590setimpl(composerM1583constructorimpl6, measurePolicyRowMeasurePolicy2, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl6, currentCompositionLocalMap6, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash6 = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl6.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl6.rememberedValue(), Integer.valueOf(currentCompositeKeyHash6))) {
                composerM1583constructorimpl6.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash6));
                composerM1583constructorimpl6.apply(Integer.valueOf(currentCompositeKeyHash6), setCompositeKeyHash6);
            }
            function3ModifierMaterializerOf6.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            float f4 = 6;
            BoxKt.Box(BackgroundKt.m201backgroundbw27NRU(SizeKt.m603size3ABfNKs(PaddingKt.m558paddingqDBjuR0$default(companion, 0.0f, 0.0f, Dp.m4370constructorimpl(f4), 0.0f, 11, null), Dp.m4370constructorimpl(f4)), jColor, RoundedCornerShapeKt.getCircleShape()), composerStartRestartGroup, 0);
            TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(R$string.sports_advanced_burn_fat_consumption_fat_consume, composerStartRestartGroup, 0), (Modifier) companion, Color.m2058copywmQWz5c$default(jColorResource, 0.54f, 0.0f, 0.0f, 0.0f, 14, null), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, 3120, 0, 131056);
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            Modifier modifierM558paddingqDBjuR0$default3 = PaddingKt.m558paddingqDBjuR0$default(companion, Dp.m4370constructorimpl(f2), 0.0f, 0.0f, 0.0f, 14, null);
            int i5 = (i4 << 6) & 896;
            TextKt.m1514Text4IGK_g(I(iE2, fatBurning, composerStartRestartGroup, i5), modifierM558paddingqDBjuR0$default3, Color.m2058copywmQWz5c$default(jColorResource, 0.54f, 0.0f, 0.0f, 0.0f, 14, null), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, 3120, 0, 131056);
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            SpacerKt.Spacer(SizeKt.m589height3ABfNKs(companion, Dp.m4370constructorimpl(f)), composerStartRestartGroup, 6);
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            MeasurePolicy measurePolicyColumnMeasurePolicy4 = ColumnKt.columnMeasurePolicy(arrangement.getTop(), companion2.getStart(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash7 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap7 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor7 = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf7 = LayoutKt.modifierMaterializerOf(companion);
            if (composerStartRestartGroup.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor7);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM1583constructorimpl7 = Updater.m1583constructorimpl(composerStartRestartGroup);
            Updater.m1590setimpl(composerM1583constructorimpl7, measurePolicyColumnMeasurePolicy4, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl7, currentCompositionLocalMap7, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash7 = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl7.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl7.rememberedValue(), Integer.valueOf(currentCompositeKeyHash7))) {
                composerM1583constructorimpl7.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash7));
                composerM1583constructorimpl7.apply(Integer.valueOf(currentCompositeKeyHash7), setCompositeKeyHash7);
            }
            function3ModifierMaterializerOf7.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            Alignment.Vertical centerVertically3 = companion2.getCenterVertically();
            composerStartRestartGroup.startReplaceableGroup(693286680);
            MeasurePolicy measurePolicyRowMeasurePolicy3 = RowKt.rowMeasurePolicy(arrangement.getStart(), centerVertically3, composerStartRestartGroup, 48);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash8 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap8 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor8 = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf8 = LayoutKt.modifierMaterializerOf(companion);
            if (composerStartRestartGroup.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor8);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM1583constructorimpl8 = Updater.m1583constructorimpl(composerStartRestartGroup);
            Updater.m1590setimpl(composerM1583constructorimpl8, measurePolicyRowMeasurePolicy3, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl8, currentCompositionLocalMap8, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash8 = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl8.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl8.rememberedValue(), Integer.valueOf(currentCompositeKeyHash8))) {
                composerM1583constructorimpl8.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash8));
                composerM1583constructorimpl8.apply(Integer.valueOf(currentCompositeKeyHash8), setCompositeKeyHash8);
            }
            function3ModifierMaterializerOf8.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            BoxKt.Box(BackgroundKt.m201backgroundbw27NRU(SizeKt.m603size3ABfNKs(PaddingKt.m558paddingqDBjuR0$default(companion, 0.0f, 0.0f, Dp.m4370constructorimpl(f4), 0.0f, 11, null), Dp.m4370constructorimpl(f4)), jColor2, RoundedCornerShapeKt.getCircleShape()), composerStartRestartGroup, 0);
            TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(R$string.sports_advanced_burn_fat_consumption_sugar_consume, composerStartRestartGroup, 0), (Modifier) companion, Color.m2058copywmQWz5c$default(jColorResource, 0.54f, 0.0f, 0.0f, 0.0f, 14, null), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, 3120, 0, 131056);
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            composer2 = composerStartRestartGroup;
            TextKt.m1514Text4IGK_g(I(iE3, sugarConsumption, composerStartRestartGroup, i5), PaddingKt.m558paddingqDBjuR0$default(companion, Dp.m4370constructorimpl(f2), 0.0f, 0.0f, 0.0f, 14, null), Color.m2058copywmQWz5c$default(jColorResource, 0.54f, 0.0f, 0.0f, 0.0f, 14, null), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 3120, 0, 131056);
            composer2.endReplaceableGroup();
            composer2.endNode();
            composer2.endReplaceableGroup();
            composer2.endReplaceableGroup();
            composer2.endReplaceableGroup();
            composer2.endNode();
            composer2.endReplaceableGroup();
            composer2.endReplaceableGroup();
            composer2.endReplaceableGroup();
            composer2.endNode();
            composer2.endReplaceableGroup();
            composer2.endReplaceableGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.l42
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return com.heytap.sports.record.details.cards.h.H(this.i, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit H(h hVar, int i, Composer composer, int i2) throws Resources.NotFoundException {
        hVar.G(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit K(h hVar, Composer composer, int i) throws Resources.NotFoundException {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(186572522, i, -1, "com.heytap.sports.record.details.cards.BurnFatAnalysisCard.initCompose.<anonymous> (BurnFatAnalysisCard.kt:49)");
            }
            hVar.G(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    @Composable
    public final String I(int i, int i2, Composer composer, int i3) throws Resources.NotFoundException {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-146256087, i3, -1, "com.heytap.sports.record.details.cards.BurnFatAnalysisCard.getConsumeUnitString (BurnFatAnalysisCard.kt:166)");
        }
        String str = i + " " + cwk.INSTANCE.b(i) + " (" + J((Context) composer.consume(AndroidCompositionLocals_androidKt.getLocalContext()), (i2 / 10) / 10.0f) + ")";
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return str;
    }

    public final String J(Context context, float value) {
        String quantityString;
        Resources resources = context.getResources();
        return (resources == null || (quantityString = resources.getQuantityString(R$plurals.sports_record_weight_g, (int) value, Float.valueOf(value))) == null) ? "" : quantityString;
    }

    @Override // com.heytap.sports.record.details.cards.e0, com.heytap.health.base.view.recyclercard.a
    public void k(@Nullable Context context, @Nullable View cardView) {
        super.k(context, cardView);
    }

    @Override // com.heytap.sports.record.details.cards.e0
    public void z(@NotNull ComposeView composeView) {
        Intrinsics.checkNotNullParameter(composeView, "<this>");
        composeView.setContent(ComposableLambdaKt.composableLambdaInstance(186572522, true, new Function2() { // from class: com.oplus.aiunit.vision.k42
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return com.heytap.sports.record.details.cards.h.K(this.i, (Composer) obj, ((Integer) obj2).intValue());
            }
        }));
    }
}
