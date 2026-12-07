package com.oplus.aiunit.vision;

import androidx.compose.foundation.BackgroundKt;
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
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.livedata.LiveDataAdapterKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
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
import androidx.lifecycle.LiveData;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.physicalMental.PhysicalMentalAchievement;
import com.heytap.health.hrv.constant.HrvConstant;
import com.oplus.aiunit.core.ConfigPackage;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.YearMonth;
import java.time.ZoneId;
import java.time.chrono.ChronoLocalDate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.internal.ProgressionUtilKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0007\u001a9\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u001e\u0010\u0007\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00030\u0002H\u0007¢\u0006\u0004\b\t\u0010\n\u001aK\u0010\u0010\u001a\u00020\b2\u001a\u0010\u000b\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0018\u00010\u00032\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u001f\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0003¢\u0006\u0004\b\u0016\u0010\u0017\u001a9\u0010\u0018\u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u001e\u0010\u0007\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00030\u0002H\u0007¢\u0006\u0004\b\u0018\u0010\n\u001a-\u0010\u001d\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u00122\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u0005H\u0003¢\u0006\u0004\b\u001d\u0010\u001e\u001a!\u0010 \u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u00122\b\b\u0002\u0010\u001f\u001a\u00020\u001bH\u0003¢\u0006\u0004\b \u0010!¨\u0006\""}, d2 = {"Ljava/time/YearMonth;", "yearMonth", "Landroidx/lifecycle/LiveData;", "", "Ljava/time/LocalDate;", "", "Lcom/heytap/databaseengine/model/physicalMental/PhysicalMentalAchievement;", "mapToDateLD", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Ljava/time/YearMonth;Landroidx/lifecycle/LiveData;Landroidx/compose/runtime/Composer;II)V", "mapToDate", "firstDayOfWeek", "lastDayOfWeek", "", "lastDayOfMonthTime", "q", "(Ljava/util/Map;Ljava/time/LocalDate;Ljava/time/LocalDate;JLjava/time/YearMonth;Landroidx/compose/runtime/Composer;I)V", "", "textId", "Landroidx/compose/ui/Modifier;", "modifier", "u", "(ILandroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)V", "n", "titleId", "colorId", "", "reachDays", CmcdData.STREAM_TYPE_LIVE, "(IILjava/util/List;Landroidx/compose/runtime/Composer;I)V", "reached", CmcdData.STREAMING_FORMAT_SS, "(IZLandroidx/compose/runtime/Composer;II)V", "hrv_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAchievementMonthView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AchievementMonthView.kt\ncom/heytap/health/hrv/ui/achievement/AchievementMonthViewKt\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 8 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 9 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 10 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 11 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 12 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 13 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,511:1\n188#2,3:512\n74#3,6:515\n80#3:549\n84#3:634\n74#3,6:671\n80#3:705\n84#3:718\n74#3,6:725\n80#3:759\n84#3:771\n74#3,6:772\n80#3:806\n84#3:939\n78#4,11:521\n78#4,11:557\n91#4:589\n78#4,11:594\n91#4:628\n91#4:633\n78#4,11:642\n78#4,11:677\n91#4:717\n91#4:722\n78#4,11:731\n91#4:770\n78#4,11:778\n78#4,11:814\n78#4,11:851\n91#4:886\n91#4:891\n78#4,11:899\n91#4:933\n91#4:938\n456#5,8:532\n464#5,3:546\n456#5,8:568\n464#5,3:582\n467#5,3:586\n456#5,8:605\n464#5,3:619\n467#5,3:625\n467#5,3:630\n456#5,8:653\n464#5,3:667\n456#5,8:688\n464#5,3:702\n467#5,3:714\n467#5,3:719\n456#5,8:742\n464#5,3:756\n467#5,3:767\n456#5,8:789\n464#5,3:803\n456#5,8:825\n464#5,3:839\n456#5,8:862\n464#5,3:876\n467#5,3:883\n467#5,3:888\n456#5,8:910\n464#5,3:924\n467#5,3:930\n467#5,3:935\n3737#6,6:540\n3737#6,6:576\n3737#6,6:613\n3737#6,6:661\n3737#6,6:696\n3737#6,6:750\n3737#6,6:797\n3737#6,6:833\n3737#6,6:870\n3737#6,6:918\n86#7,7:550\n93#7:585\n97#7:590\n91#7,2:592\n93#7:622\n97#7:629\n86#7,7:635\n93#7:670\n97#7:723\n86#7,7:807\n93#7:842\n97#7:892\n88#7,5:894\n93#7:927\n97#7:934\n154#8:591\n154#8:623\n154#8:624\n154#8:706\n154#8:707\n154#8:708\n154#8:709\n154#8:710\n154#8:711\n154#8:712\n154#8:713\n154#8:724\n154#8:760\n154#8:843\n154#8:844\n154#8:893\n154#8:940\n154#8:941\n154#8:942\n1225#9,6:761\n1225#9,6:958\n68#10,6:845\n74#10:879\n78#10:887\n774#11:880\n865#11,2:881\n1869#11,2:928\n1491#11:944\n1516#11,3:945\n1519#11,3:955\n77#12:943\n382#13,7:948\n*S KotlinDebug\n*F\n+ 1 AchievementMonthView.kt\ncom/heytap/health/hrv/ui/achievement/AchievementMonthViewKt\n*L\n102#1:512,3\n106#1:515,6\n106#1:549\n106#1:634\n179#1:671,6\n179#1:705\n179#1:718\n280#1:725,6\n280#1:759\n280#1:771\n396#1:772,6\n396#1:806\n396#1:939\n106#1:521,11\n109#1:557,11\n109#1:589\n128#1:594,11\n128#1:628\n106#1:633\n164#1:642,11\n179#1:677,11\n179#1:717\n164#1:722\n280#1:731,11\n280#1:770\n396#1:778,11\n399#1:814,11\n409#1:851,11\n409#1:886\n399#1:891\n434#1:899,11\n434#1:933\n396#1:938\n106#1:532,8\n106#1:546,3\n109#1:568,8\n109#1:582,3\n109#1:586,3\n128#1:605,8\n128#1:619,3\n128#1:625,3\n106#1:630,3\n164#1:653,8\n164#1:667,3\n179#1:688,8\n179#1:702,3\n179#1:714,3\n164#1:719,3\n280#1:742,8\n280#1:756,3\n280#1:767,3\n396#1:789,8\n396#1:803,3\n399#1:825,8\n399#1:839,3\n409#1:862,8\n409#1:876,3\n409#1:883,3\n399#1:888,3\n434#1:910,8\n434#1:924,3\n434#1:930,3\n396#1:935,3\n106#1:540,6\n109#1:576,6\n128#1:613,6\n164#1:661,6\n179#1:696,6\n280#1:750,6\n396#1:797,6\n399#1:833,6\n409#1:870,6\n434#1:918,6\n109#1:550,7\n109#1:585\n109#1:590\n128#1:592,2\n128#1:622\n128#1:629\n164#1:635,7\n164#1:670\n164#1:723\n399#1:807,7\n399#1:842\n399#1:892\n434#1:894,5\n434#1:927\n434#1:934\n129#1:591\n135#1:623\n143#1:624\n201#1:706\n209#1:707\n216#1:708\n217#1:709\n223#1:710\n229#1:711\n236#1:712\n237#1:713\n281#1:724\n288#1:760\n413#1:843\n415#1:844\n437#1:893\n461#1:940\n462#1:941\n465#1:942\n296#1:761,6\n505#1:958,6\n409#1:845,6\n409#1:879\n409#1:887\n417#1:880\n417#1:881,2\n440#1:928,2\n499#1:944\n499#1:945,3\n499#1:955,3\n473#1:943\n499#1:948,7\n*E\n"})
/* loaded from: classes10.dex */
public final class gr {
    /* JADX WARN: Removed duplicated region for block: B:108:0x040b  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0424  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x02df  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void i(@Nullable YearMonth yearMonth, @NotNull final LiveData<Map<LocalDate, List<PhysicalMentalAchievement>>> mapToDateLD, @Nullable Composer composer, final int i, final int i2) {
        final YearMonth yearMonthNow;
        int i3;
        Map map;
        PhysicalMentalAchievement physicalMentalAchievement;
        boolean z;
        int currentCompositeKeyHash;
        Composer composerM1583constructorimpl;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash;
        int currentCompositeKeyHash2;
        Composer composerM1583constructorimpl2;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Function2<? super Composer, ? super Integer, Unit> function2;
        Intrinsics.checkNotNullParameter(mapToDateLD, "mapToDateLD");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1801315982);
        if ((i & 6) == 0) {
            if ((i2 & 1) == 0) {
                yearMonthNow = yearMonth;
                int i4 = composerStartRestartGroup.changedInstance(yearMonthNow) ? 4 : 2;
                i3 = i4 | i;
            } else {
                yearMonthNow = yearMonth;
            }
            i3 = i4 | i;
        } else {
            yearMonthNow = yearMonth;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(mapToDateLD) ? 32 : 16;
        }
        if ((i3 & 19) != 18 || !composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) == 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                if ((i2 & 1) != 0) {
                    yearMonthNow = YearMonth.now();
                    Intrinsics.checkNotNullExpressionValue(yearMonthNow, "now(...)");
                    i3 &= -15;
                }
                final YearMonth yearMonth2 = yearMonthNow;
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1801315982, i3, -1, "com.heytap.health.hrv.ui.achievement.Calendar (AchievementMonthView.kt:85)");
                }
                LocalDate localDateAtDay = yearMonth2.atDay(1);
                LocalDate localDateAtEndOfMonth = yearMonth2.atEndOfMonth();
                long epochMilli = LocalDateTime.of(localDateAtEndOfMonth, LocalTime.MAX).atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
                LocalDate localDateMinusDays = localDateAtDay.minusDays(localDateAtDay.getDayOfWeek() != DayOfWeek.SUNDAY ? 0 : localDateAtDay.getDayOfWeek().getValue());
                LocalDate localDatePlusDays = localDateAtEndOfMonth.plusDays((7 - localDateAtEndOfMonth.getDayOfWeek().getValue()) + 1);
                map = (Map) LiveDataAdapterKt.observeAsState(mapToDateLD, composerStartRestartGroup, (i3 >> 3) & 14).getValue();
                if (map != null) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup == null) {
                        return;
                    } else {
                        function2 = new Function2() { // from class: com.oplus.aiunit.vision.ar
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return gr.j(yearMonth2, mapToDateLD, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        };
                    }
                } else if (map.isEmpty()) {
                    z = false;
                    Modifier.Companion companion = Modifier.INSTANCE;
                    Modifier modifierP = dq3.p(companion);
                    composerStartRestartGroup.startReplaceableGroup(-483455358);
                    Arrangement arrangement = Arrangement.INSTANCE;
                    Arrangement.Vertical top = arrangement.getTop();
                    Alignment.Companion companion2 = Alignment.INSTANCE;
                    MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(top, companion2.getStart(), composerStartRestartGroup, 0);
                    composerStartRestartGroup.startReplaceableGroup(-1323940314);
                    currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                    Function0<ComposeUiNode> constructor = companion3.getConstructor();
                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierP);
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
                    Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyColumnMeasurePolicy, companion3.getSetMeasurePolicy());
                    Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion3.getSetResolvedCompositionLocals());
                    setCompositeKeyHash = companion3.getSetCompositeKeyHash();
                    if (!composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                        composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                    composerStartRestartGroup.startReplaceableGroup(2058660585);
                    ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                    composerStartRestartGroup.startReplaceableGroup(693286680);
                    MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(arrangement.getStart(), companion2.getTop(), composerStartRestartGroup, 0);
                    composerStartRestartGroup.startReplaceableGroup(-1323940314);
                    currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Function0<ComposeUiNode> constructor2 = companion3.getConstructor();
                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(companion);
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
                    Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyRowMeasurePolicy, companion3.getSetMeasurePolicy());
                    Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap2, companion3.getSetResolvedCompositionLocals());
                    setCompositeKeyHash2 = companion3.getSetCompositeKeyHash();
                    if (!composerM1583constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                        composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                        composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                    }
                    function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                    composerStartRestartGroup.startReplaceableGroup(2058660585);
                    RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                    u(com.heytap.health.base.R$string.lib_base_date_sunday, RowScope.weight$default(rowScopeInstance, companion, 1.0f, false, 2, null), composerStartRestartGroup, 0);
                    u(com.heytap.health.base.R$string.lib_base_date_monday, RowScope.weight$default(rowScopeInstance, companion, 1.0f, false, 2, null), composerStartRestartGroup, 0);
                    u(com.heytap.health.base.R$string.lib_base_date_tuesday, RowScope.weight$default(rowScopeInstance, companion, 1.0f, false, 2, null), composerStartRestartGroup, 0);
                    u(com.heytap.health.base.R$string.lib_base_date_wednesday, RowScope.weight$default(rowScopeInstance, companion, 1.0f, false, 2, null), composerStartRestartGroup, 0);
                    u(com.heytap.health.base.R$string.lib_base_date_thursday, RowScope.weight$default(rowScopeInstance, companion, 1.0f, false, 2, null), composerStartRestartGroup, 0);
                    u(com.heytap.health.base.R$string.lib_base_date_friday, RowScope.weight$default(rowScopeInstance, companion, 1.0f, false, 2, null), composerStartRestartGroup, 0);
                    u(com.heytap.health.base.R$string.lib_base_date_saturday, RowScope.weight$default(rowScopeInstance, companion, 1.0f, false, 2, null), composerStartRestartGroup, 0);
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endNode();
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endReplaceableGroup();
                    Intrinsics.checkNotNull(localDateMinusDays);
                    Intrinsics.checkNotNull(localDatePlusDays);
                    q(map, localDateMinusDays, localDatePlusDays, epochMilli, yearMonth2, composerStartRestartGroup, (i3 << 12) & 57344);
                    if (z) {
                        composerStartRestartGroup.startReplaceGroup(-742539002);
                    } else {
                        composerStartRestartGroup.startReplaceGroup(-737299909);
                        float f = 8;
                        Modifier modifierM558paddingqDBjuR0$default = PaddingKt.m558paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), 0.0f, Dp.m4370constructorimpl(f), 0.0f, 0.0f, 13, null);
                        Arrangement.HorizontalOrVertical center = arrangement.getCenter();
                        Alignment.Vertical centerVertically = companion2.getCenterVertically();
                        composerStartRestartGroup.startReplaceableGroup(693286680);
                        MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(center, centerVertically, composerStartRestartGroup, 54);
                        composerStartRestartGroup.startReplaceableGroup(-1323940314);
                        int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                        CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Function0<ComposeUiNode> constructor3 = companion3.getConstructor();
                        Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf3 = LayoutKt.modifierMaterializerOf(modifierM558paddingqDBjuR0$default);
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
                        Updater.m1590setimpl(composerM1583constructorimpl3, measurePolicyRowMeasurePolicy2, companion3.getSetMeasurePolicy());
                        Updater.m1590setimpl(composerM1583constructorimpl3, currentCompositionLocalMap3, companion3.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = companion3.getSetCompositeKeyHash();
                        if (composerM1583constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                            composerM1583constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                            composerM1583constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                        }
                        function3ModifierMaterializerOf3.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                        composerStartRestartGroup.startReplaceableGroup(2058660585);
                        BoxKt.Box(BackgroundKt.m201backgroundbw27NRU(SizeKt.m603size3ABfNKs(companion, Dp.m4370constructorimpl(f)), ColorResources_androidKt.colorResource(com.heytap.health.health_base.R$color.health_base_black_26alpha, composerStartRestartGroup, 0), RoundedCornerShapeKt.getCircleShape()), composerStartRestartGroup, 0);
                        String string = jf8.a().getString(com.heytap.health.hrv.R$string.health_hrv_jump_over);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        TextKt.m1514Text4IGK_g(string, PaddingKt.m558paddingqDBjuR0$default(companion, Dp.m4370constructorimpl(6), 0.0f, 0.0f, 0.0f, 14, null), ColorResources_androidKt.colorResource(com.heytap.health.health_base.R$color.health_base_black_55alpha, composerStartRestartGroup, 0), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, 3120, 0, 131056);
                        composerStartRestartGroup = composerStartRestartGroup;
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
                    yearMonthNow = yearMonth2;
                } else {
                    for (Map.Entry entry : map.entrySet()) {
                        LocalDate localDate = (LocalDate) entry.getKey();
                        List list = (List) entry.getValue();
                        if (Intrinsics.areEqual(YearMonth.from(localDate), yearMonth2) && (physicalMentalAchievement = (PhysicalMentalAchievement) CollectionsKt.firstOrNull(list)) != null && z35.h(physicalMentalAchievement)) {
                            z = true;
                            break;
                        }
                    }
                    z = false;
                    Modifier.Companion companion4 = Modifier.INSTANCE;
                    Modifier modifierP2 = dq3.p(companion4);
                    composerStartRestartGroup.startReplaceableGroup(-483455358);
                    Arrangement arrangement2 = Arrangement.INSTANCE;
                    Arrangement.Vertical top2 = arrangement2.getTop();
                    Alignment.Companion companion22 = Alignment.INSTANCE;
                    MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(top2, companion22.getStart(), composerStartRestartGroup, 0);
                    composerStartRestartGroup.startReplaceableGroup(-1323940314);
                    currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap4 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    ComposeUiNode.Companion companion32 = ComposeUiNode.INSTANCE;
                    Function0<ComposeUiNode> constructor4 = companion32.getConstructor();
                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf4 = LayoutKt.modifierMaterializerOf(modifierP2);
                    if (composerStartRestartGroup.getApplier() == null) {
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                    }
                    composerM1583constructorimpl = Updater.m1583constructorimpl(composerStartRestartGroup);
                    Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyColumnMeasurePolicy2, companion32.getSetMeasurePolicy());
                    Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap4, companion32.getSetResolvedCompositionLocals());
                    setCompositeKeyHash = companion32.getSetCompositeKeyHash();
                    if (!composerM1583constructorimpl.getInserting()) {
                        composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        function3ModifierMaterializerOf4.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                        composerStartRestartGroup.startReplaceableGroup(2058660585);
                        ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                        composerStartRestartGroup.startReplaceableGroup(693286680);
                        MeasurePolicy measurePolicyRowMeasurePolicy3 = RowKt.rowMeasurePolicy(arrangement2.getStart(), companion22.getTop(), composerStartRestartGroup, 0);
                        composerStartRestartGroup.startReplaceableGroup(-1323940314);
                        currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                        CompositionLocalMap currentCompositionLocalMap22 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Function0<ComposeUiNode> constructor22 = companion32.getConstructor();
                        Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf22 = LayoutKt.modifierMaterializerOf(companion4);
                        if (composerStartRestartGroup.getApplier() == null) {
                        }
                        composerStartRestartGroup.startReusableNode();
                        if (composerStartRestartGroup.getInserting()) {
                        }
                        composerM1583constructorimpl2 = Updater.m1583constructorimpl(composerStartRestartGroup);
                        Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyRowMeasurePolicy3, companion32.getSetMeasurePolicy());
                        Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap22, companion32.getSetResolvedCompositionLocals());
                        setCompositeKeyHash2 = companion32.getSetCompositeKeyHash();
                        if (!composerM1583constructorimpl2.getInserting()) {
                            composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                            composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                            function3ModifierMaterializerOf22.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                            composerStartRestartGroup.startReplaceableGroup(2058660585);
                            RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                            u(com.heytap.health.base.R$string.lib_base_date_sunday, RowScope.weight$default(rowScopeInstance2, companion4, 1.0f, false, 2, null), composerStartRestartGroup, 0);
                            u(com.heytap.health.base.R$string.lib_base_date_monday, RowScope.weight$default(rowScopeInstance2, companion4, 1.0f, false, 2, null), composerStartRestartGroup, 0);
                            u(com.heytap.health.base.R$string.lib_base_date_tuesday, RowScope.weight$default(rowScopeInstance2, companion4, 1.0f, false, 2, null), composerStartRestartGroup, 0);
                            u(com.heytap.health.base.R$string.lib_base_date_wednesday, RowScope.weight$default(rowScopeInstance2, companion4, 1.0f, false, 2, null), composerStartRestartGroup, 0);
                            u(com.heytap.health.base.R$string.lib_base_date_thursday, RowScope.weight$default(rowScopeInstance2, companion4, 1.0f, false, 2, null), composerStartRestartGroup, 0);
                            u(com.heytap.health.base.R$string.lib_base_date_friday, RowScope.weight$default(rowScopeInstance2, companion4, 1.0f, false, 2, null), composerStartRestartGroup, 0);
                            u(com.heytap.health.base.R$string.lib_base_date_saturday, RowScope.weight$default(rowScopeInstance2, companion4, 1.0f, false, 2, null), composerStartRestartGroup, 0);
                            composerStartRestartGroup.endReplaceableGroup();
                            composerStartRestartGroup.endNode();
                            composerStartRestartGroup.endReplaceableGroup();
                            composerStartRestartGroup.endReplaceableGroup();
                            Intrinsics.checkNotNull(localDateMinusDays);
                            Intrinsics.checkNotNull(localDatePlusDays);
                            q(map, localDateMinusDays, localDatePlusDays, epochMilli, yearMonth2, composerStartRestartGroup, (i3 << 12) & 57344);
                            if (z) {
                            }
                            composerStartRestartGroup.endReplaceGroup();
                            composerStartRestartGroup.endReplaceableGroup();
                            composerStartRestartGroup.endNode();
                            composerStartRestartGroup.endReplaceableGroup();
                            composerStartRestartGroup.endReplaceableGroup();
                            if (ComposerKt.isTraceInProgress()) {
                            }
                            yearMonthNow = yearMonth2;
                        }
                    }
                }
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                if ((i2 & 1) != 0) {
                    i3 &= -15;
                }
                final YearMonth yearMonth22 = yearMonthNow;
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                }
                LocalDate localDateAtDay2 = yearMonth22.atDay(1);
                LocalDate localDateAtEndOfMonth2 = yearMonth22.atEndOfMonth();
                long epochMilli2 = LocalDateTime.of(localDateAtEndOfMonth2, LocalTime.MAX).atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
                LocalDate localDateMinusDays2 = localDateAtDay2.minusDays(localDateAtDay2.getDayOfWeek() != DayOfWeek.SUNDAY ? 0 : localDateAtDay2.getDayOfWeek().getValue());
                LocalDate localDatePlusDays2 = localDateAtEndOfMonth2.plusDays((7 - localDateAtEndOfMonth2.getDayOfWeek().getValue()) + 1);
                map = (Map) LiveDataAdapterKt.observeAsState(mapToDateLD, composerStartRestartGroup, (i3 >> 3) & 14).getValue();
                if (map != null) {
                }
            }
            scopeUpdateScopeEndRestartGroup.updateScope(function2);
        }
        composerStartRestartGroup.skipToGroupEnd();
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            function2 = new Function2() { // from class: com.oplus.aiunit.vision.br
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return gr.k(yearMonthNow, mapToDateLD, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            };
            scopeUpdateScopeEndRestartGroup.updateScope(function2);
        }
    }

    public static final Unit j(YearMonth yearMonth, LiveData liveData, int i, int i2, Composer composer, int i3) {
        i(yearMonth, liveData, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final Unit k(YearMonth yearMonth, LiveData liveData, int i, int i2, Composer composer, int i3) {
        i(yearMonth, liveData, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void l(final int i, final int i2, final List<Boolean> list, Composer composer, final int i3) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-2131866182);
        int i4 = (i3 & 6) == 0 ? (composerStartRestartGroup.changed(i) ? 4 : 2) | i3 : i3;
        if ((i3 & 48) == 0) {
            i4 |= composerStartRestartGroup.changed(i2) ? 32 : 16;
        }
        if ((i3 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i4 |= composerStartRestartGroup.changedInstance(list) ? 256 : 128;
        }
        if ((i4 & 147) == 146 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2131866182, i4, -1, "com.heytap.health.hrv.ui.achievement.CheckItem (AchievementMonthView.kt:394)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierP = dq3.p(companion);
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            Arrangement arrangement = Arrangement.INSTANCE;
            Arrangement.Vertical top = arrangement.getTop();
            Alignment.Companion companion2 = Alignment.INSTANCE;
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(top, companion2.getStart(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierP);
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
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyColumnMeasurePolicy, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            Alignment.Vertical centerVertically = companion2.getCenterVertically();
            composerStartRestartGroup.startReplaceableGroup(693286680);
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(arrangement.getStart(), centerVertically, composerStartRestartGroup, 48);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor2 = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(companion);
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
            Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyRowMeasurePolicy, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap2, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(i, composerStartRestartGroup, i4 & 14), RowScope.weight$default(RowScopeInstance.INSTANCE, companion, 1.0f, false, 2, null), ColorResources_androidKt.colorResource(com.heytap.health.health_base.R$color.health_base_black_90alpha, composerStartRestartGroup, 0), TextUnitKt.getSp(16), (FontStyle) null, FontWeight.INSTANCE.getW500(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, 199680, 0, 131024);
            int i5 = (i4 >> 3) & 14;
            float f = 12;
            Modifier modifierM555paddingVpY3zN4 = PaddingKt.m555paddingVpY3zN4(BackgroundKt.m201backgroundbw27NRU(companion, Color.m2058copywmQWz5c$default(ColorResources_androidKt.colorResource(i2, composerStartRestartGroup, i5), 0.15f, 0.0f, 0.0f, 0.0f, 14, null), RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl(16))), Dp.m4370constructorimpl(f), Dp.m4370constructorimpl(4));
            composerStartRestartGroup.startReplaceableGroup(733328855);
            MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(companion2.getTopStart(), false, composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor3 = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf3 = LayoutKt.modifierMaterializerOf(modifierM555paddingVpY3zN4);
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
            List<Boolean> list2 = list;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list2) {
                if (((Boolean) obj).booleanValue()) {
                    arrayList.add(obj);
                }
            }
            int size = arrayList.size();
            String strE = xt7.e(com.heytap.health.hrv.R$plurals.health_hrv_achiev_reached_day, size, c3d.h(size));
            Intrinsics.checkNotNull(strE);
            TextKt.m1514Text4IGK_g(strE, (Modifier) null, ColorResources_androidKt.colorResource(i2, composerStartRestartGroup, i5), TextUnitKt.getSp(14), (FontStyle) null, FontWeight.INSTANCE.getW700(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, 199680, 0, 131026);
            composerStartRestartGroup = composerStartRestartGroup;
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            Modifier modifierM558paddingqDBjuR0$default = PaddingKt.m558paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m4370constructorimpl(f), 0.0f, 0.0f, 13, null);
            Arrangement.HorizontalOrVertical spaceBetween = Arrangement.INSTANCE.getSpaceBetween();
            composerStartRestartGroup.startReplaceableGroup(693286680);
            MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(spaceBetween, Alignment.INSTANCE.getTop(), composerStartRestartGroup, 6);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash4 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap4 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion4 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor4 = companion4.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf4 = LayoutKt.modifierMaterializerOf(modifierM558paddingqDBjuR0$default);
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
            Updater.m1590setimpl(composerM1583constructorimpl4, measurePolicyRowMeasurePolicy2, companion4.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl4, currentCompositionLocalMap4, companion4.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = companion4.getSetCompositeKeyHash();
            if (composerM1583constructorimpl4.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl4.rememberedValue(), Integer.valueOf(currentCompositeKeyHash4))) {
                composerM1583constructorimpl4.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash4));
                composerM1583constructorimpl4.apply(Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash4);
            }
            function3ModifierMaterializerOf4.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            composerStartRestartGroup.startReplaceGroup(-1033852127);
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                s(i2, ((Boolean) it.next()).booleanValue(), composerStartRestartGroup, i5, 0);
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
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.dr
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return gr.m(i, i2, list, i3, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    public static final Unit m(int i, int i2, List list, int i3, Composer composer, int i4) {
        l(i, i2, list, composer, RecomposeScopeImplKt.updateChangedFlags(i3 | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01e7  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void n(@Nullable YearMonth yearMonth, @NotNull final LiveData<Map<LocalDate, List<PhysicalMentalAchievement>>> mapToDateLD, @Nullable Composer composer, final int i, final int i2) {
        final YearMonth yearMonthNow;
        int i3;
        int currentCompositeKeyHash;
        Composer composerM1583constructorimpl;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash;
        Map<LocalDate, List<PhysicalMentalAchievement>> value;
        YearMonth yearMonth2;
        boolean z;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        Intrinsics.checkNotNullParameter(mapToDateLD, "mapToDateLD");
        Composer composerStartRestartGroup = composer.startRestartGroup(-417922210);
        int currentMarker = composerStartRestartGroup.getCurrentMarker();
        if ((i & 6) == 0) {
            if ((i2 & 1) == 0) {
                yearMonthNow = yearMonth;
                int i9 = composerStartRestartGroup.changedInstance(yearMonthNow) ? 4 : 2;
                i3 = i9 | i;
            } else {
                yearMonthNow = yearMonth;
            }
            i3 = i9 | i;
        } else {
            yearMonthNow = yearMonth;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(mapToDateLD) ? 32 : 16;
        }
        if ((i3 & 19) == 18 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) == 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                if ((i2 & 1) != 0) {
                    yearMonthNow = YearMonth.now();
                    Intrinsics.checkNotNullExpressionValue(yearMonthNow, "now(...)");
                    i3 &= -15;
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-417922210, i3, -1, "com.heytap.health.hrv.ui.achievement.CheckList (AchievementMonthView.kt:278)");
                }
                Modifier.Companion companion = Modifier.INSTANCE;
                Modifier modifierM558paddingqDBjuR0$default = PaddingKt.m558paddingqDBjuR0$default(companion, 0.0f, Dp.m4370constructorimpl(24), 0.0f, Dp.m4370constructorimpl(20), 5, null);
                composerStartRestartGroup.startReplaceableGroup(-483455358);
                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                Function0<ComposeUiNode> constructor = companion2.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierM558paddingqDBjuR0$default);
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
                Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyColumnMeasurePolicy, companion2.getSetMeasurePolicy());
                Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion2.getSetResolvedCompositionLocals());
                setCompositeKeyHash = companion2.getSetCompositeKeyHash();
                if (!composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                    composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(2058660585);
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                composerStartRestartGroup.startReplaceGroup(13157586);
                int i10 = i3;
                final YearMonth yearMonth3 = yearMonthNow;
                TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(com.heytap.health.hrv.R$string.health_hrv_achiev_month_medal, composerStartRestartGroup, 0), PaddingKt.m558paddingqDBjuR0$default(companion, Dp.m4370constructorimpl(32), 0.0f, 0.0f, 0.0f, 14, null), ColorResources_androidKt.colorResource(com.heytap.health.health_base.R$color.health_base_black_90alpha, composerStartRestartGroup, 0), TextUnitKt.getSp(16), (FontStyle) null, FontWeight.INSTANCE.getW500(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, 199728, 0, 131024);
                composerStartRestartGroup = composerStartRestartGroup;
                LocalDate localDateAtDay = yearMonth3.atDay(1);
                LocalDate localDateAtEndOfMonth = yearMonth3.atEndOfMonth();
                value = mapToDateLD.getValue();
                if (value != null) {
                    composerStartRestartGroup.endToMarker(currentMarker);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.yq
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return gr.o(yearMonth3, mapToDateLD, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                State stateObserveAsState = LiveDataAdapterKt.observeAsState(mapToDateLD, composerStartRestartGroup, (i10 >> 3) & 14);
                if (composerStartRestartGroup.rememberedValue() == Composer.INSTANCE.getEmpty()) {
                    composerStartRestartGroup.updateRememberedValue(stateObserveAsState);
                }
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                ArrayList arrayList5 = new ArrayList();
                long epochDay = localDateAtDay.toEpochDay();
                long epochDay2 = localDateAtEndOfMonth.toEpochDay();
                if (epochDay <= epochDay2) {
                    boolean z2 = false;
                    while (true) {
                        yearMonth2 = yearMonth3;
                        List<PhysicalMentalAchievement> orDefault = value.getOrDefault(LocalDate.ofEpochDay(epochDay), null);
                        List<PhysicalMentalAchievement> list = orDefault;
                        if (list == null || list.isEmpty()) {
                            Boolean bool = Boolean.FALSE;
                            arrayList.add(bool);
                            arrayList2.add(bool);
                            arrayList3.add(bool);
                            arrayList4.add(bool);
                            arrayList5.add(bool);
                        } else {
                            PhysicalMentalAchievement physicalMentalAchievement = orDefault.get(0);
                            if (z35.f(physicalMentalAchievement)) {
                                z2 = true;
                            }
                            arrayList.add(Boolean.valueOf(z35.b(physicalMentalAchievement)));
                            arrayList4.add(Boolean.valueOf(z35.c(physicalMentalAchievement)));
                            arrayList2.add(Boolean.valueOf(z35.p(physicalMentalAchievement)));
                            arrayList3.add(Boolean.valueOf(z35.n(physicalMentalAchievement)));
                            arrayList5.add(Boolean.valueOf(z35.d(physicalMentalAchievement)));
                        }
                        if (epochDay == epochDay2) {
                            break;
                        }
                        epochDay++;
                        yearMonth3 = yearMonth2;
                    }
                    z = z2;
                } else {
                    yearMonth2 = yearMonth3;
                    z = false;
                }
                if (z) {
                    i4 = com.heytap.health.hrv.R$string.health_hrv_good_mood;
                    i5 = com.heytap.health.hrv.R$string.health_hrv_good_sleep;
                    i6 = com.heytap.health.hrv.R$string.health_hrv_moderate_exercise;
                    i7 = com.heytap.health.hrv.R$string.health_hrv_reduce_sitting;
                    i8 = com.heytap.health.hrv.R$string.health_hrv_improve_stress;
                } else {
                    i4 = com.heytap.health.hrv.R$string.health_hrv_achiev_physical_mental;
                    i5 = com.heytap.health.hrv.R$string.health_hrv_achiev_sleep;
                    i6 = com.heytap.health.hrv.R$string.health_hrv_achiev_step;
                    i7 = com.heytap.health.hrv.R$string.health_hrv_achiev_active;
                    i8 = com.heytap.health.hrv.R$string.health_hrv_achiev_breath_v1;
                }
                l(i4, com.heytap.health.hrv.R$color.health_hrv_ach_status, arrayList, composerStartRestartGroup, 0);
                l(i6, com.heytap.health.hrv.R$color.health_hrv_color_16DA4A, arrayList2, composerStartRestartGroup, 0);
                l(i7, com.heytap.health.hrv.R$color.health_hrv_color_01B3FF, arrayList3, composerStartRestartGroup, 0);
                l(i5, com.heytap.health.hrv.R$color.health_hrv_ach_sleep, arrayList4, composerStartRestartGroup, 0);
                l(i8, com.heytap.health.hrv.R$color.health_hrv_color_0066FF, arrayList5, composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endNode();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endReplaceableGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                yearMonthNow = yearMonth2;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                if ((i2 & 1) != 0) {
                    i3 &= -15;
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                }
                Modifier.Companion companion3 = Modifier.INSTANCE;
                Modifier modifierM558paddingqDBjuR0$default2 = PaddingKt.m558paddingqDBjuR0$default(companion3, 0.0f, Dp.m4370constructorimpl(24), 0.0f, Dp.m4370constructorimpl(20), 5, null);
                composerStartRestartGroup.startReplaceableGroup(-483455358);
                MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                ComposeUiNode.Companion companion22 = ComposeUiNode.INSTANCE;
                Function0<ComposeUiNode> constructor2 = companion22.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifierM558paddingqDBjuR0$default2);
                if (composerStartRestartGroup.getApplier() == null) {
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                }
                composerM1583constructorimpl = Updater.m1583constructorimpl(composerStartRestartGroup);
                Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyColumnMeasurePolicy2, companion22.getSetMeasurePolicy());
                Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap2, companion22.getSetResolvedCompositionLocals());
                setCompositeKeyHash = companion22.getSetCompositeKeyHash();
                if (!composerM1583constructorimpl.getInserting()) {
                    composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                    composerStartRestartGroup.startReplaceableGroup(2058660585);
                    ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                    composerStartRestartGroup.startReplaceGroup(13157586);
                    int i102 = i3;
                    final YearMonth yearMonth32 = yearMonthNow;
                    TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(com.heytap.health.hrv.R$string.health_hrv_achiev_month_medal, composerStartRestartGroup, 0), PaddingKt.m558paddingqDBjuR0$default(companion3, Dp.m4370constructorimpl(32), 0.0f, 0.0f, 0.0f, 14, null), ColorResources_androidKt.colorResource(com.heytap.health.health_base.R$color.health_base_black_90alpha, composerStartRestartGroup, 0), TextUnitKt.getSp(16), (FontStyle) null, FontWeight.INSTANCE.getW500(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, 199728, 0, 131024);
                    composerStartRestartGroup = composerStartRestartGroup;
                    LocalDate localDateAtDay2 = yearMonth32.atDay(1);
                    LocalDate localDateAtEndOfMonth2 = yearMonth32.atEndOfMonth();
                    value = mapToDateLD.getValue();
                    if (value != null) {
                    }
                }
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup2 != null) {
            scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.zq
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return gr.p(yearMonthNow, mapToDateLD, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit o(YearMonth yearMonth, LiveData liveData, int i, int i2, Composer composer, int i3) {
        n(yearMonth, liveData, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final Unit p(YearMonth yearMonth, LiveData liveData, int i, int i2, Composer composer, int i3) {
        n(yearMonth, liveData, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void q(final Map<LocalDate, ? extends List<PhysicalMentalAchievement>> map, final LocalDate localDate, final LocalDate localDate2, final long j, final YearMonth yearMonth, Composer composer, final int i) {
        LocalDate localDate3;
        LocalDate localDate4;
        YearMonth yearMonth2;
        RowScopeInstance rowScopeInstance;
        int i2;
        char c;
        long jColor;
        String strH;
        LocalDate localDate5;
        LocalDate localDate6;
        int i3;
        Modifier.Companion companion;
        List<PhysicalMentalAchievement> orDefault;
        long j2 = j;
        Composer composerStartRestartGroup = composer.startRestartGroup(669990138);
        int i4 = (i & 6) == 0 ? (composerStartRestartGroup.changedInstance(map) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            localDate3 = localDate;
            i4 |= composerStartRestartGroup.changedInstance(localDate3) ? 32 : 16;
        } else {
            localDate3 = localDate;
        }
        if ((i & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            localDate4 = localDate2;
            i4 |= composerStartRestartGroup.changedInstance(localDate4) ? 256 : 128;
        } else {
            localDate4 = localDate2;
        }
        if ((i & ConfigPackage.FRAME_SIZE_4) == 0) {
            i4 |= composerStartRestartGroup.changed(j2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            yearMonth2 = yearMonth;
            i4 |= composerStartRestartGroup.changedInstance(yearMonth2) ? 16384 : 8192;
        } else {
            yearMonth2 = yearMonth;
        }
        if ((i4 & 9363) == 9362 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(669990138, i4, -1, "com.heytap.health.hrv.ui.achievement.ContentDateView (AchievementMonthView.kt:158)");
            }
            int i5 = h55.i(System.currentTimeMillis());
            LocalDate localDateA = gm8.INSTANCE.a();
            long epochDay = localDate3.toEpochDay();
            long progressionLastElement = ProgressionUtilKt.getProgressionLastElement(epochDay, localDate4.toEpochDay(), 7L);
            if (epochDay <= progressionLastElement) {
                long j3 = epochDay;
                while (true) {
                    LocalDate localDateOfEpochDay = LocalDate.ofEpochDay(j3);
                    composerStartRestartGroup.startReplaceableGroup(693286680);
                    Modifier.Companion companion2 = Modifier.INSTANCE;
                    MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composerStartRestartGroup, 0);
                    composerStartRestartGroup.startReplaceableGroup(-1323940314);
                    int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    int i6 = 0;
                    CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                    Function0<ComposeUiNode> constructor = companion3.getConstructor();
                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(companion2);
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
                    RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                    composerStartRestartGroup.startReplaceGroup(-1957512724);
                    long j4 = 0;
                    for (int i7 = 0; i7 < 7; i7 = i2 + 1) {
                        LocalDate localDatePlusDays = localDateOfEpochDay.plusDays(i7);
                        PhysicalMentalAchievement physicalMentalAchievement = null;
                        if (map != null && (orDefault = map.getOrDefault(localDatePlusDays, null)) != null) {
                            physicalMentalAchievement = (PhysicalMentalAchievement) CollectionsKt.firstOrNull((List) orDefault);
                        }
                        if (LocalDateTime.of(localDatePlusDays, LocalTime.MAX).atZone(ZoneId.systemDefault()).toInstant().toEpochMilli() > j2 && j4 != j3) {
                            i2 = i7;
                            localDate6 = localDateA;
                            localDate5 = localDateOfEpochDay;
                            rowScopeInstance = rowScopeInstance2;
                            i3 = i6;
                            c = 43753;
                            composerStartRestartGroup.startReplaceGroup(-560175646);
                            composerStartRestartGroup.endReplaceGroup();
                        } else {
                            composerStartRestartGroup.startReplaceGroup(-552839558);
                            Modifier.Companion companion4 = Modifier.INSTANCE;
                            Modifier modifierWeight$default = RowScope.weight$default(rowScopeInstance2, companion4, 1.0f, false, 2, null);
                            rowScopeInstance = rowScopeInstance2;
                            Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
                            PhysicalMentalAchievement physicalMentalAchievement2 = physicalMentalAchievement;
                            composerStartRestartGroup.startReplaceableGroup(-483455358);
                            i2 = i7;
                            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally, composerStartRestartGroup, 48);
                            composerStartRestartGroup.startReplaceableGroup(-1323940314);
                            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, i6);
                            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                            ComposeUiNode.Companion companion5 = ComposeUiNode.INSTANCE;
                            Function0<ComposeUiNode> constructor2 = companion5.getConstructor();
                            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifierWeight$default);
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
                            Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyColumnMeasurePolicy, companion5.getSetMeasurePolicy());
                            Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap2, companion5.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = companion5.getSetCompositeKeyHash();
                            if (composerM1583constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                                composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                                composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                            }
                            function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                            c = 43753;
                            composerStartRestartGroup.startReplaceableGroup(2058660585);
                            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                            boolean z = localDatePlusDays.getMonth() == yearMonth2.getMonth();
                            if (localDateA.compareTo((ChronoLocalDate) localDatePlusDays) > 0) {
                                composerStartRestartGroup.startReplaceGroup(1028143876);
                                jColor = ColorResources_androidKt.colorResource(com.heytap.health.health_base.R$color.health_base_black_90alpha, composerStartRestartGroup, 0);
                                composerStartRestartGroup.endReplaceGroup();
                            } else if (localDateA.compareTo((ChronoLocalDate) localDatePlusDays) < 0) {
                                composerStartRestartGroup.startReplaceGroup(1028320452);
                                jColor = ColorResources_androidKt.colorResource(com.heytap.health.health_base.R$color.health_base_black_30alpha, composerStartRestartGroup, 0);
                                composerStartRestartGroup.endReplaceGroup();
                            } else {
                                composerStartRestartGroup.startReplaceGroup(1028462246);
                                composerStartRestartGroup.endReplaceGroup();
                                jColor = ColorKt.Color(4293037614L);
                            }
                            if (Intrinsics.areEqual(localDatePlusDays, localDateA)) {
                                composerStartRestartGroup.startReplaceGroup(1028609961);
                                strH = StringResources_androidKt.stringResource(com.heytap.health.base.R$string.lib_base_today_short_text, composerStartRestartGroup, 0);
                                composerStartRestartGroup.endReplaceGroup();
                            } else {
                                composerStartRestartGroup.startReplaceGroup(1028747632);
                                composerStartRestartGroup.endReplaceGroup();
                                strH = c3d.h(localDatePlusDays.getDayOfMonth());
                            }
                            if (!z) {
                                strH = "";
                            }
                            int iM4262getCentere0LSkKk = TextAlign.INSTANCE.m4262getCentere0LSkKk();
                            long sp = TextUnitKt.getSp(12);
                            Modifier modifierM558paddingqDBjuR0$default = PaddingKt.m558paddingqDBjuR0$default(companion4, 0.0f, Dp.m4370constructorimpl(8), 0.0f, 0.0f, 13, null);
                            TextAlign textAlignM4255boximpl = TextAlign.m4255boximpl(iM4262getCentere0LSkKk);
                            Composer composer2 = composerStartRestartGroup;
                            localDate5 = localDateOfEpochDay;
                            localDate6 = localDateA;
                            TextKt.m1514Text4IGK_g(strH, modifierM558paddingqDBjuR0$default, jColor, sp, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, textAlignM4255boximpl, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 3120, 0, 130544);
                            composerStartRestartGroup = composer2;
                            if (z) {
                                composerStartRestartGroup.startReplaceGroup(1029302718);
                                if (physicalMentalAchievement2 == null || z35.e(physicalMentalAchievement2) || (physicalMentalAchievement2.getDate() == i5 && LocalDateTime.now().getHour() < 22)) {
                                    companion = companion4;
                                    composerStartRestartGroup.startReplaceGroup(1029423742);
                                    ImageKt.Image(PainterResources_androidKt.painterResource(com.heytap.health.hrv.R$drawable.health_hrv_ach_empty_icon, composerStartRestartGroup, 0), "", PaddingKt.m558paddingqDBjuR0$default(companion, 0.0f, Dp.m4370constructorimpl(4), 0.0f, 0.0f, 13, null), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composerStartRestartGroup, 432, 120);
                                    composerStartRestartGroup.endReplaceGroup();
                                } else if (physicalMentalAchievement2.getLevel() == HrvConstant.AchievementLevel.NORMAL.getValue()) {
                                    composerStartRestartGroup.startReplaceGroup(1029829470);
                                    companion = companion4;
                                    ImageKt.Image(PainterResources_androidKt.painterResource(com.heytap.health.hrv.R$drawable.health_hrv_normal_star_icon, composerStartRestartGroup, 0), "", SizeKt.m603size3ABfNKs(PaddingKt.m558paddingqDBjuR0$default(companion, 0.0f, Dp.m4370constructorimpl(4), 0.0f, 0.0f, 13, null), Dp.m4370constructorimpl(26)), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composerStartRestartGroup, 432, 120);
                                    composerStartRestartGroup.endReplaceGroup();
                                } else {
                                    companion = companion4;
                                    if (physicalMentalAchievement2.getLevel() == HrvConstant.AchievementLevel.PERFECT.getValue()) {
                                        composerStartRestartGroup.startReplaceGroup(1030325563);
                                        ImageKt.Image(PainterResources_androidKt.painterResource(com.heytap.health.hrv.R$drawable.health_hrv_perfect_star_icon, composerStartRestartGroup, 0), "", PaddingKt.m558paddingqDBjuR0$default(companion, 0.0f, Dp.m4370constructorimpl(4), 0.0f, 0.0f, 13, null), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composerStartRestartGroup, 432, 120);
                                        composerStartRestartGroup.endReplaceGroup();
                                    } else {
                                        composerStartRestartGroup.startReplaceGroup(1030668702);
                                        ImageKt.Image(PainterResources_androidKt.painterResource(com.heytap.health.hrv.R$drawable.health_hrv_good_star_icon, composerStartRestartGroup, 0), "", PaddingKt.m558paddingqDBjuR0$default(companion, 0.0f, Dp.m4370constructorimpl(4), 0.0f, 0.0f, 13, null), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composerStartRestartGroup, 432, 120);
                                        composerStartRestartGroup.endReplaceGroup();
                                    }
                                }
                                i3 = 0;
                                BoxKt.Box(BackgroundKt.m201backgroundbw27NRU(SizeKt.m603size3ABfNKs(PaddingKt.m558paddingqDBjuR0$default(companion, 0.0f, Dp.m4370constructorimpl(4), 0.0f, 0.0f, 13, null), Dp.m4370constructorimpl(6)), ColorResources_androidKt.colorResource(physicalMentalAchievement2 != null && z35.h(physicalMentalAchievement2) ? com.heytap.health.health_base.R$color.health_base_black_26alpha : com.heytap.health.hrv.R$color.health_hrv_color_transparent, composerStartRestartGroup, 0), RoundedCornerShapeKt.getCircleShape()), composerStartRestartGroup, 0);
                            } else {
                                i3 = 0;
                                composerStartRestartGroup.startReplaceGroup(1020569615);
                            }
                            composerStartRestartGroup.endReplaceGroup();
                            composerStartRestartGroup.endReplaceableGroup();
                            composerStartRestartGroup.endNode();
                            composerStartRestartGroup.endReplaceableGroup();
                            composerStartRestartGroup.endReplaceableGroup();
                            composerStartRestartGroup.endReplaceGroup();
                            j4 = j3;
                        }
                        yearMonth2 = yearMonth;
                        localDateA = localDate6;
                        localDateOfEpochDay = localDate5;
                        i6 = i3;
                        rowScopeInstance2 = rowScopeInstance;
                        j2 = j;
                    }
                    LocalDate localDate7 = localDateA;
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endNode();
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endReplaceableGroup();
                    if (j3 == progressionLastElement) {
                        break;
                    }
                    j3 += 7;
                    j2 = j;
                    yearMonth2 = yearMonth;
                    localDateA = localDate7;
                }
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.cr
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return gr.r(map, localDate, localDate2, j, yearMonth, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit r(Map map, LocalDate localDate, LocalDate localDate2, long j, YearMonth yearMonth, int i, Composer composer, int i2) {
        q(map, localDate, localDate2, j, yearMonth, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void s(final int i, final boolean z, Composer composer, final int i2, final int i3) {
        int i4;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1580240952);
        if ((i2 & 6) == 0) {
            i4 = (composerStartRestartGroup.changed(i) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        int i5 = i3 & 2;
        if (i5 != 0) {
            i4 |= 48;
        } else if ((i2 & 48) == 0) {
            i4 |= composerStartRestartGroup.changed(z) ? 32 : 16;
        }
        if ((i4 & 19) == 18 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (i5 != 0) {
                z = false;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1580240952, i4, -1, "com.heytap.health.hrv.ui.achievement.ReachStandard (AchievementMonthView.kt:453)");
            }
            BoxKt.Box(BackgroundKt.m201backgroundbw27NRU(SizeKt.m589height3ABfNKs(SizeKt.m608width3ABfNKs(Modifier.INSTANCE, Dp.m4370constructorimpl(6)), Dp.m4370constructorimpl(16)), ColorResources_androidKt.colorResource(z ? i : com.heytap.health.hrv.R$color.health_hrv_ach_progress_background, composerStartRestartGroup, 0), RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl(12))), composerStartRestartGroup, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.fr
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return gr.t(i, z, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit t(int i, boolean z, int i2, int i3, Composer composer, int i4) {
        s(i, z, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void u(final int i, final Modifier modifier, Composer composer, final int i2) {
        int i3;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(147528536);
        if ((i2 & 6) == 0) {
            i3 = i2 | (composerStartRestartGroup.changed(i) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(modifier) ? 32 : 16;
        }
        if ((i3 & 19) == 18 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(147528536, i3, -1, "com.heytap.health.hrv.ui.achievement.WeekDayText (AchievementMonthView.kt:260)");
            }
            composer2 = composerStartRestartGroup;
            TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(i, composerStartRestartGroup, i3 & 14), modifier, ColorResources_androidKt.colorResource(com.heytap.health.health_base.R$color.health_base_black_55alpha, composerStartRestartGroup, 0), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m4255boximpl(TextAlign.INSTANCE.m4262getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, (i3 & 112) | ConfigPackage.FRAME_SIZE_4, 0, 130544);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.er
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return gr.v(i, modifier, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit v(int i, Modifier modifier, int i2, Composer composer, int i3) {
        u(i, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }
}
