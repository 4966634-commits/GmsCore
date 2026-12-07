package com.oplus.aiunit.vision;

import android.content.Context;
import android.text.format.DateUtils;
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
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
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
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import com.heytap.databaseengineservice.db.table.healtharchives.DBIndicatorStat;
import com.heytap.sporthealth.blib.compose.chart.ChartComposeKt;
import com.heytap.sporthealth.blib.compose.chart.ChartScrollDirection;
import com.heytap.sports.fatmax.FatMaxTrendPage;
import com.oplus.aiunit.core.ConfigPackage;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.YearMonth;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a-\u0010\b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\b\u0010\t\u001a)\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000e\u001a\u00020\nH\u0003¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u001f\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0013\u0010\u0014\u001a)\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00150\u00172\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0004H\u0002¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/heytap/sports/fatmax/FatMaxTrendPage;", "page", "Ljava/time/LocalDate;", "anchorDate", "", "Lcom/oplus/aiunit/vision/ji7;", "chartPoints", "", "j", "(Lcom/heytap/sports/fatmax/FatMaxTrendPage;Ljava/time/LocalDate;Ljava/util/List;Landroidx/compose/runtime/Composer;I)V", "", DBHealthReviewPlan.TITLE, "", "value", DBIndicatorStat.UNIT, CmcdData.STREAMING_FORMAT_HLS, "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V", "anchor", "Lcom/oplus/aiunit/vision/c53;", "r", "(Lcom/heytap/sports/fatmax/FatMaxTrendPage;Ljava/time/LocalDate;)Lcom/oplus/aiunit/vision/c53;", "", "values", "Lkotlin/Pair;", "q", "(Ljava/util/List;)Lkotlin/Pair;", "sport_impl_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFatMaxTrendChart.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FatMaxTrendChart.kt\ncom/heytap/sports/fatmax/FatMaxTrendChartKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 6 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 7 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 8 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 9 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 10 Composer.kt\nandroidx/compose/runtime/Updater\n+ 11 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 12 Row.kt\nandroidx/compose/foundation/layout/RowKt\n*L\n1#1,317:1\n1225#2,6:318\n1225#2,3:324\n1228#2,3:331\n1225#2,6:334\n1225#2,3:340\n1228#2,3:348\n1225#2,3:351\n1228#2,3:367\n1225#2,6:370\n1225#2,6:376\n1225#2,6:458\n1225#2,6:464\n1225#2,6:470\n1563#3:327\n1634#3,3:328\n1563#3:343\n1634#3,3:344\n1056#3:347\n1617#3,9:354\n1869#3:363\n1870#3:365\n1626#3:366\n1#4:364\n77#5:382\n154#6:383\n154#6:419\n154#6:455\n154#6:456\n154#6:457\n154#6:486\n154#6:558\n68#7,6:384\n74#7:418\n78#7:485\n78#8,11:390\n78#8,11:426\n91#8:479\n91#8:484\n78#8,11:493\n78#8,11:529\n91#8:562\n91#8:567\n456#9,8:401\n464#9,3:415\n456#9,8:437\n464#9,3:451\n467#9,3:476\n467#9,3:481\n456#9,8:504\n464#9,3:518\n456#9,8:540\n464#9,3:554\n467#9,3:559\n467#9,3:564\n3737#10,6:409\n3737#10,6:445\n3737#10,6:512\n3737#10,6:548\n74#11,6:420\n80#11:454\n84#11:480\n74#11,6:487\n80#11:521\n84#11:568\n86#12,7:522\n93#12:557\n97#12:563\n*S KotlinDebug\n*F\n+ 1 FatMaxTrendChart.kt\ncom/heytap/sports/fatmax/FatMaxTrendChartKt\n*L\n54#1:318,6\n55#1:324,3\n55#1:331,3\n80#1:334,6\n82#1:340,3\n82#1:348,3\n93#1:351,3\n93#1:367,3\n99#1:370,6\n114#1:376,6\n169#1:458,6\n176#1:464,6\n223#1:470,6\n57#1:327\n57#1:328,3\n83#1:343\n83#1:344,3\n90#1:347\n95#1:354,9\n95#1:363\n95#1:365\n95#1:366\n95#1:364\n141#1:382\n145#1:383\n148#1:419\n160#1:455\n161#1:456\n228#1:457\n243#1:486\n265#1:558\n142#1:384,6\n142#1:418\n142#1:485\n142#1:390,11\n148#1:426,11\n148#1:479\n142#1:484\n243#1:493,11\n251#1:529,11\n251#1:562\n243#1:567\n142#1:401,8\n142#1:415,3\n148#1:437,8\n148#1:451,3\n148#1:476,3\n142#1:481,3\n243#1:504,8\n243#1:518,3\n251#1:540,8\n251#1:554,3\n251#1:559,3\n243#1:564,3\n142#1:409,6\n148#1:445,6\n243#1:512,6\n251#1:548,6\n148#1:420,6\n148#1:454\n148#1:480\n243#1:487,6\n243#1:521\n243#1:568\n251#1:522,7\n251#1:557\n251#1:563\n*E\n"})
/* loaded from: classes7.dex */
public final class rh7 {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 FatMaxTrendChart.kt\ncom/heytap/sports/fatmax/FatMaxTrendChartKt\n*L\n1#1,328:1\n90#2:329\n*E\n"})
    public static final class a<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(Long.valueOf(((ChartXY) t).getX()), Long.valueOf(((ChartXY) t2).getX()));
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class b {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[FatMaxTrendPage.values().length];
            try {
                iArr[FatMaxTrendPage.DAY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FatMaxTrendPage.WEEK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[FatMaxTrendPage.MONTH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[FatMaxTrendPage.YEAR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void h(final String str, final Integer num, String str2, Composer composer, final int i) {
        int i2;
        String string;
        Composer composer2;
        final String str3;
        Composer composerStartRestartGroup = composer.startRestartGroup(-443944593);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(num) ? 32 : 16;
        }
        if ((i & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i2 |= composerStartRestartGroup.changed(str2) ? 256 : 128;
        }
        if ((i2 & 147) == 146 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            str3 = str2;
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-443944593, i2, -1, "com.heytap.sports.fatmax.FatMaxChartDesc (FatMaxTrendChart.kt:241)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM558paddingqDBjuR0$default = PaddingKt.m558paddingqDBjuR0$default(companion, Dp.m4370constructorimpl(16), Dp.m4370constructorimpl(18), 0.0f, 0.0f, 12, null);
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
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierM558paddingqDBjuR0$default);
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
            FontWeight.Companion companion4 = FontWeight.INSTANCE;
            int i3 = i2;
            TextKt.m1514Text4IGK_g(str, (Modifier) null, ColorResources_androidKt.colorResource(com.heytap.health.base.R$color.lib_base_black_55alpha, composerStartRestartGroup, 0), TextUnitKt.getSp(14), (FontStyle) null, companion4.getW400(), wyk.e(0, 1, null), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, (i3 & 14) | 199680, 0, 130962);
            composerStartRestartGroup.startReplaceableGroup(693286680);
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(arrangement.getStart(), companion2.getTop(), composerStartRestartGroup, 0);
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
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            if (num == null || (string = num.toString()) == null) {
                string = "--";
            }
            String str4 = string;
            FontWeight w500 = companion4.getW500();
            long sp = TextUnitKt.getSp(34);
            int i4 = com.heytap.health.base.R$color.lib_base_black_90alpha;
            TextKt.m1514Text4IGK_g(str4, (Modifier) null, ColorResources_androidKt.colorResource(i4, composerStartRestartGroup, 0), sp, (FontStyle) null, w500, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, 199680, 0, 131026);
            if (num != null) {
                composerStartRestartGroup.startReplaceGroup(1432868611);
                str3 = str2;
                TextKt.m1514Text4IGK_g(str3, rowScopeInstance.align(PaddingKt.m558paddingqDBjuR0$default(companion, Dp.m4370constructorimpl(2), 0.0f, 0.0f, Dp.m4370constructorimpl(6), 6, null), companion2.getBottom()), ColorResources_androidKt.colorResource(i4, composerStartRestartGroup, 0), TextUnitKt.getSp(14), (FontStyle) null, companion4.getW500(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, ((i3 >> 6) & 14) | 199680, 0, 131024);
                composer2 = composerStartRestartGroup;
            } else {
                composer2 = composerStartRestartGroup;
                str3 = str2;
                composer2.startReplaceGroup(1422279693);
            }
            composer2.endReplaceGroup();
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.qh7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return rh7.i(str, num, str3, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit i(String str, Integer num, String str2, int i, Composer composer, int i2) {
        h(str, num, str2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void j(@NotNull FatMaxTrendPage fatMaxTrendPage, @NotNull final LocalDate anchorDate, @NotNull final List<FatMaxTrendPoint> chartPoints, @Nullable Composer composer, final int i) {
        int i2;
        int i3;
        boolean z;
        MutableState mutableState;
        List list;
        long timeMillis;
        long jN;
        Object chartDrawableData;
        Integer num;
        ChartDrawableData chartDrawableData2;
        ChartWindow chartWindow;
        Object objEmptyList;
        Pair pair;
        int i4;
        int i5;
        String str;
        Composer composer2;
        final FatMaxTrendPage page = fatMaxTrendPage;
        Intrinsics.checkNotNullParameter(page, "page");
        Intrinsics.checkNotNullParameter(anchorDate, "anchorDate");
        Intrinsics.checkNotNullParameter(chartPoints, "chartPoints");
        Composer composerStartRestartGroup = composer.startRestartGroup(1081137180);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(page.ordinal()) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(anchorDate) ? 32 : 16;
        }
        if ((i & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(chartPoints) ? 256 : 128;
        }
        if ((i2 & 147) == 146 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1081137180, i2, -1, "com.heytap.sports.fatmax.FatMaxTrendChart (FatMaxTrendChart.kt:52)");
            }
            int i6 = i2 & 14;
            boolean zChanged = (i6 == 4) | composerStartRestartGroup.changed(anchorDate);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = r(fatMaxTrendPage, anchorDate);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            ChartWindow chartWindow2 = (ChartWindow) objRememberedValue;
            boolean zChanged2 = composerStartRestartGroup.changed(chartPoints);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                if (chartPoints.isEmpty()) {
                    objRememberedValue2 = null;
                } else {
                    List<FatMaxTrendPoint> list2 = chartPoints;
                    ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                    Iterator<T> it = list2.iterator();
                    while (it.hasNext()) {
                        arrayList.add(Integer.valueOf(((FatMaxTrendPoint) it.next()).getHr()));
                    }
                    objRememberedValue2 = Integer.valueOf(MathKt.roundToInt(CollectionsKt.averageOfInt(arrayList)));
                }
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            Integer num2 = (Integer) objRememberedValue2;
            int i7 = b.$EnumSwitchMapping$0[page.ordinal()];
            if (i7 == 1) {
                i3 = com.heytap.sports.R$string.sports_fat_max_chart_desc_day;
            } else if (i7 == 2) {
                i3 = com.heytap.sports.R$string.sports_fat_max_chart_desc_week_avg;
            } else if (i7 == 3) {
                i3 = com.heytap.sports.R$string.sports_fat_max_chart_desc_month_avg;
            } else {
                if (i7 != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                i3 = com.heytap.sports.R$string.sports_fat_max_chart_desc_year_avg;
            }
            final String strStringResource = StringResources_androidKt.stringResource(com.heytap.sports.R$string.sports_running_avg_hr_unit, composerStartRestartGroup, 0);
            final String strStringResource2 = StringResources_androidKt.stringResource(com.heytap.sports.R$string.sports_fat_max, composerStartRestartGroup, 0);
            List listListOf = CollectionsKt.listOf((Object[]) new String[]{StringResources_androidKt.stringResource(com.heytap.health.base.R$string.lib_base_date_monday, composerStartRestartGroup, 0), StringResources_androidKt.stringResource(com.heytap.health.base.R$string.lib_base_date_tuesday, composerStartRestartGroup, 0), StringResources_androidKt.stringResource(com.heytap.health.base.R$string.lib_base_date_wednesday, composerStartRestartGroup, 0), StringResources_androidKt.stringResource(com.heytap.health.base.R$string.lib_base_date_thursday, composerStartRestartGroup, 0), StringResources_androidKt.stringResource(com.heytap.health.base.R$string.lib_base_date_friday, composerStartRestartGroup, 0), StringResources_androidKt.stringResource(com.heytap.health.base.R$string.lib_base_date_saturday, composerStartRestartGroup, 0), StringResources_androidKt.stringResource(com.heytap.health.base.R$string.lib_base_date_sunday, composerStartRestartGroup, 0)});
            final String strStringResource3 = StringResources_androidKt.stringResource(com.heytap.sports.R$string.sports_fat_max_today, composerStartRestartGroup, 0);
            final String strStringResource4 = StringResources_androidKt.stringResource(com.heytap.sports.R$string.sports_fat_max_chart_x_label_0h, composerStartRestartGroup, 0);
            boolean zAreEqual = Intrinsics.areEqual(Locale.CHINA.getLanguage(), bra.c());
            final LocalDate localDateNow = LocalDate.now();
            int i8 = i3;
            boolean zChanged3 = (i6 == 4) | composerStartRestartGroup.changed(anchorDate);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (zChanged3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                z = zAreEqual;
                objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(-1, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            } else {
                z = zAreEqual;
            }
            MutableState mutableState2 = (MutableState) objRememberedValue3;
            boolean zChanged4 = composerStartRestartGroup.changed(chartPoints) | (i6 == 4);
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (zChanged4 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                List<FatMaxTrendPoint> list3 = chartPoints;
                mutableState = mutableState2;
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
                Iterator it2 = list3.iterator();
                while (it2.hasNext()) {
                    FatMaxTrendPoint fatMaxTrendPoint = (FatMaxTrendPoint) it2.next();
                    int i9 = b.$EnumSwitchMapping$0[page.ordinal()];
                    Iterator it3 = it2;
                    if (i9 != 1) {
                        if (i9 != 4) {
                            jN = z45.n(fatMaxTrendPoint.getDate());
                        } else {
                            LocalDate localDateWithDayOfMonth = fatMaxTrendPoint.getDate().withDayOfMonth(15);
                            Intrinsics.checkNotNullExpressionValue(localDateWithDayOfMonth, "withDayOfMonth(...)");
                            jN = z45.n(localDateWithDayOfMonth);
                        }
                        timeMillis = jN + 43200000;
                    } else {
                        timeMillis = fatMaxTrendPoint.getTimeMillis();
                    }
                    arrayList2.add(new ChartXY(timeMillis, Float.valueOf(fatMaxTrendPoint.getHr())));
                    it2 = it3;
                    listListOf = listListOf;
                }
                list = listListOf;
                objRememberedValue4 = CollectionsKt.sortedWith(arrayList2, new a());
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            } else {
                mutableState = mutableState2;
                list = listListOf;
            }
            List list4 = (List) objRememberedValue4;
            boolean zChanged5 = composerStartRestartGroup.changed(list4) | composerStartRestartGroup.changed(num2);
            Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (zChanged5 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                ArrayList arrayList3 = new ArrayList();
                Iterator it4 = list4.iterator();
                while (it4.hasNext()) {
                    Float y = ((ChartXY) it4.next()).getY();
                    if (y != null) {
                        arrayList3.add(y);
                    }
                }
                objRememberedValue5 = q(CollectionsKt.plus((Collection) arrayList3, (Iterable) CollectionsKt.listOfNotNull(num2 != null ? Float.valueOf(num2.intValue()) : null)));
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            Pair pair2 = (Pair) objRememberedValue5;
            boolean zChanged6 = composerStartRestartGroup.changed(list4) | composerStartRestartGroup.changed(pair2);
            Object objRememberedValue6 = composerStartRestartGroup.rememberedValue();
            if (zChanged6 || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                if (list4.isEmpty()) {
                    chartDrawableData = null;
                } else {
                    chartDrawableData = new ChartDrawableData(4294928184L, 2.0f, page == FatMaxTrendPage.YEAR ? 0.0f : 4.0f, 1.0f, 16777215L, list4, 0L, pair2, new Function1() { // from class: com.oplus.aiunit.vision.kh7
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return rh7.k(((Float) obj).floatValue());
                        }
                    }, null, false, null, 2624, null);
                }
                composerStartRestartGroup.updateRememberedValue(chartDrawableData);
                objRememberedValue6 = chartDrawableData;
            }
            ChartDrawableData chartDrawableData3 = (ChartDrawableData) objRememberedValue6;
            boolean zChanged7 = composerStartRestartGroup.changed(num2) | composerStartRestartGroup.changed(chartWindow2) | composerStartRestartGroup.changed(pair2) | composerStartRestartGroup.changed(list4) | (i6 == 4);
            Object objRememberedValue7 = composerStartRestartGroup.rememberedValue();
            if (zChanged7 || objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                if (num2 != null) {
                    final int iIntValue = num2.intValue();
                    if (page != FatMaxTrendPage.YEAR) {
                        pair = TuplesKt.to(Long.valueOf(chartWindow2.getStartMs()), Long.valueOf(chartWindow2.getEndMs()));
                    } else if (list4.isEmpty()) {
                        objRememberedValue7 = CollectionsKt.emptyList();
                        num = num2;
                        chartDrawableData2 = chartDrawableData3;
                        chartWindow = chartWindow2;
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                    } else {
                        pair = TuplesKt.to(Long.valueOf(((ChartXY) CollectionsKt.first(list4)).getX()), Long.valueOf(((ChartXY) CollectionsKt.last(list4)).getX()));
                    }
                    num = num2;
                    chartDrawableData2 = chartDrawableData3;
                    chartWindow = chartWindow2;
                    float f = iIntValue;
                    objEmptyList = CollectionsKt.listOf(new ChartDrawableData(2164221752L, 1.0f, 0.0f, 0.0f, 16777215L, CollectionsKt.listOf((Object[]) new ChartXY[]{new ChartXY(((Number) pair.component1()).longValue(), Float.valueOf(f)), new ChartXY(((Number) pair.component2()).longValue(), Float.valueOf(f))}), 0L, pair2, new Function1() { // from class: com.oplus.aiunit.vision.lh7
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return rh7.l(iIntValue, ((Float) obj).floatValue());
                        }
                    }, TuplesKt.to(Float.valueOf(4.0f), Float.valueOf(4.0f)), false, 2164221752L, 1088, null));
                } else {
                    num = num2;
                    chartDrawableData2 = chartDrawableData3;
                    chartWindow = chartWindow2;
                    objEmptyList = CollectionsKt.emptyList();
                }
                objRememberedValue7 = objEmptyList;
                composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
            } else {
                num = num2;
                chartDrawableData2 = chartDrawableData3;
                chartWindow = chartWindow2;
            }
            List list5 = (List) objRememberedValue7;
            final Context context = (Context) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalContext());
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM202backgroundbw27NRU$default = BackgroundKt.m202backgroundbw27NRU$default(SizeKt.m589height3ABfNKs(SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), Dp.m4370constructorimpl(y6a.PRIORITY_HIGH_20)), ColorResources_androidKt.colorResource(com.heytap.health.base.R$color.lib_base_card_white_bg, composerStartRestartGroup, 0), null, 2, null);
            composerStartRestartGroup.startReplaceableGroup(733328855);
            Alignment.Companion companion2 = Alignment.INSTANCE;
            MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(companion2.getTopStart(), false, composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierM202backgroundbw27NRU$default);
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
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRememberBoxMeasurePolicy, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            Modifier modifierM556paddingVpY3zN4$default = PaddingKt.m556paddingVpY3zN4$default(companion, Dp.m4370constructorimpl(16), 0.0f, 2, null);
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), companion2.getStart(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor2 = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifierM556paddingVpY3zN4$default);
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
            Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyColumnMeasurePolicy, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap2, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            int[] iArr = b.$EnumSwitchMapping$0;
            int i10 = iArr[page.ordinal()];
            if (i10 == 1) {
                i4 = 0;
                i5 = 4;
            } else if (i10 == 2) {
                i5 = 7;
                i4 = 0;
            } else if (i10 == 3) {
                i4 = 0;
                i5 = 10;
            } else {
                if (i10 != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                i4 = 0;
                i5 = 1;
            }
            float fM4370constructorimpl = Dp.m4370constructorimpl(i4);
            float fM4370constructorimpl2 = Dp.m4370constructorimpl(30);
            MutableState mutableState3 = page == FatMaxTrendPage.DAY ? null : mutableState;
            Pair pair3 = TuplesKt.to(Long.valueOf(chartWindow.getStartMs()), Long.valueOf(chartWindow.getEndMs()));
            final boolean z2 = z;
            long jA = chartWindow.a();
            long startMs = chartWindow.getStartMs();
            int i11 = iArr[page.ordinal()];
            long j = i11 != 1 ? i11 != 4 ? 43200000L : 1209600000L : 1800000L;
            long j2 = iArr[fatMaxTrendPage.ordinal()] == 1 ? 3600000L : 86400000L;
            float fM4370constructorimpl3 = Dp.m4370constructorimpl(12);
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(context) | composerStartRestartGroup.changed(strStringResource2) | composerStartRestartGroup.changed(strStringResource);
            Object objRememberedValue8 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue8 = new Function3() { // from class: com.oplus.aiunit.vision.mh7
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return rh7.m(context, strStringResource2, strStringResource, ((Long) obj).longValue(), ((Float) obj2).floatValue(), ((Float) obj3).floatValue());
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
            }
            Function3 function3 = (Function3) objRememberedValue8;
            final List list6 = list;
            boolean zChangedInstance2 = composerStartRestartGroup.changedInstance(anchorDate) | (i6 == 4) | composerStartRestartGroup.changed(strStringResource4) | composerStartRestartGroup.changedInstance(localDateNow) | composerStartRestartGroup.changed(strStringResource3) | composerStartRestartGroup.changed(list6) | composerStartRestartGroup.changedInstance(context) | composerStartRestartGroup.changed(z2);
            Object objRememberedValue9 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance2 || objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                str = strStringResource;
                page = fatMaxTrendPage;
                Object obj = new Function1() { // from class: com.oplus.aiunit.vision.nh7
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return rh7.n(page, anchorDate, strStringResource4, localDateNow, strStringResource3, list6, context, z2, ((Long) obj2).longValue());
                    }
                };
                composerStartRestartGroup.updateRememberedValue(obj);
                objRememberedValue9 = obj;
            } else {
                page = fatMaxTrendPage;
                str = strStringResource;
            }
            Function1 function1 = (Function1) objRememberedValue9;
            final MutableState mutableState4 = mutableState;
            final ChartWindow chartWindow3 = chartWindow;
            boolean zChanged8 = composerStartRestartGroup.changed(mutableState4) | composerStartRestartGroup.changed(chartWindow3);
            Object objRememberedValue10 = composerStartRestartGroup.rememberedValue();
            if (zChanged8 || objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue10 = new Function2() { // from class: com.oplus.aiunit.vision.oh7
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return Long.valueOf(rh7.o(mutableState4, chartWindow3, ((Long) obj2).longValue(), (ChartScrollDirection) obj3));
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
            }
            String str2 = str;
            Integer num3 = num;
            ChartComposeKt.i(0.0f, null, chartDrawableData2, null, list5, 1, i5, fM4370constructorimpl, fM4370constructorimpl2, true, mutableState3, function3, 97.0f, pair3, jA, startMs, null, j, j2, function1, null, null, (Function2) objRememberedValue10, fM4370constructorimpl3, composerStartRestartGroup, (ChartDrawableData.m << 6) | 918749232, RendererCapabilities.DECODER_SUPPORT_MASK, ConfigPackage.FRAME_SIZE_4, 3211273);
            composer2 = composerStartRestartGroup;
            composer2.endReplaceableGroup();
            composer2.endNode();
            composer2.endReplaceableGroup();
            composer2.endReplaceableGroup();
            if (((Number) mutableState4.getValue()).intValue() == -1) {
                composer2.startReplaceGroup(-752829631);
                h(StringResources_androidKt.stringResource(i8, composer2, 0), num3, str2, composer2, 0);
            } else {
                composer2.startReplaceGroup(-762530740);
            }
            composer2.endReplaceGroup();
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.ph7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return rh7.p(page, anchorDate, chartPoints, i, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    public static final String k(float f) {
        return String.valueOf((int) f);
    }

    public static final String l(int i, float f) {
        return String.valueOf(i);
    }

    public static final List m(Context context, String str, String str2, long j, float f, float f2) {
        return CollectionsKt.listOfNotNull((Object[]) new String[]{DateUtils.formatDateTime(context, j, 8), str + ":" + (f2 > 0.0f ? Integer.valueOf((int) f2) : "--") + " " + str2});
    }

    public static final String n(FatMaxTrendPage fatMaxTrendPage, LocalDate localDate, String str, LocalDate localDate2, String str2, List list, Context context, boolean z, long j) {
        LocalDateTime localDateTimeU = z45.u(j);
        int i = b.$EnumSwitchMapping$0[fatMaxTrendPage.ordinal()];
        if (i == 1) {
            int hour = localDateTimeU.getHour();
            return hour != 0 ? (hour == 6 || hour == 12 || hour == 18) ? String.valueOf(localDateTimeU.getHour()) : "" : localDate.getDayOfMonth() == localDateTimeU.getDayOfMonth() ? str : "24";
        }
        if (i == 2) {
            return Intrinsics.areEqual(localDateTimeU.toLocalDate(), localDate2) ? str2 : (String) list.get((localDateTimeU.getDayOfWeek().getValue() - 1) % 7);
        }
        if (i == 3) {
            int dayOfMonth = localDateTimeU.getDayOfMonth();
            if (localDate.getMonthValue() != localDateTimeU.getMonthValue()) {
                return "";
            }
            if (dayOfMonth != 1) {
                return (dayOfMonth + (-1)) % 3 == 0 ? String.valueOf(dayOfMonth) : "";
            }
            String dateTime = DateUtils.formatDateTime(context, j, 65544);
            Intrinsics.checkNotNull(dateTime);
            return dateTime;
        }
        if (i != 4) {
            throw new NoWhenBranchMatchedException();
        }
        if (localDateTimeU.getDayOfMonth() != 15) {
            return "";
        }
        if (localDateTimeU.getMonthValue() != 1 || !z) {
            return String.valueOf(localDateTimeU.getMonthValue());
        }
        String strD = op9.d(j, "MMM");
        Intrinsics.checkNotNull(strD);
        return strD;
    }

    public static final long o(MutableState mutableState, ChartWindow chartWindow, long j, ChartScrollDirection chartScrollDirection) {
        Intrinsics.checkNotNullParameter(chartScrollDirection, "<unused var>");
        mutableState.setValue(-1);
        return chartWindow.getStartMs();
    }

    public static final Unit p(FatMaxTrendPage fatMaxTrendPage, LocalDate localDate, List list, int i, Composer composer, int i2) {
        j(fatMaxTrendPage, localDate, list, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final Pair<Float, Float> q(List<Float> list) {
        if (list.isEmpty()) {
            return TuplesKt.to(Float.valueOf(0.0f), Float.valueOf(100.0f));
        }
        List<Float> list2 = list;
        Float fMinOrNull = CollectionsKt.minOrNull((Iterable<? extends Float>) list2);
        float fFloatValue = fMinOrNull != null ? fMinOrNull.floatValue() : 0.0f;
        Float fMaxOrNull = CollectionsKt.maxOrNull((Iterable<? extends Float>) list2);
        float fFloatValue2 = fMaxOrNull != null ? fMaxOrNull.floatValue() : 100.0f;
        if (fFloatValue == fFloatValue2) {
            fFloatValue = RangesKt.coerceAtLeast(fFloatValue - 10.0f, 0.0f);
            fFloatValue2 += 10.0f;
        }
        float f = 0.1f * fFloatValue2;
        float f2 = fFloatValue - f;
        float f3 = 10;
        float fFloor = f2 % f3 < 0.001f ? ((int) r0) * 10.0f : ((float) Math.floor(f2 / f3)) * f3;
        float f4 = fFloor >= 0.0f ? fFloor : 0.0f;
        float f5 = fFloatValue2 + f;
        float fCeil = f5 % f3 < 0.001f ? ((int) r1) * 10.0f : ((float) Math.ceil(f5 / f3)) * f3;
        if (fCeil <= f4) {
            fCeil = f4 + 10.0f;
        }
        return TuplesKt.to(Float.valueOf(f4), Float.valueOf(fCeil));
    }

    public static final ChartWindow r(FatMaxTrendPage fatMaxTrendPage, LocalDate localDate) {
        int i = b.$EnumSwitchMapping$0[fatMaxTrendPage.ordinal()];
        if (i == 1) {
            long jN = z45.n(localDate);
            return new ChartWindow(jN, 86400000 + jN);
        }
        if (i == 2) {
            LocalDate localDateK = z45.k(localDate);
            Intrinsics.checkNotNullExpressionValue(localDateK, "mondayOfWeek(...)");
            long jN2 = z45.n(localDateK);
            return new ChartWindow(jN2, 604800000 + jN2);
        }
        if (i == 3) {
            LocalDate localDateWithDayOfMonth = localDate.withDayOfMonth(1);
            Intrinsics.checkNotNullExpressionValue(localDateWithDayOfMonth, "withDayOfMonth(...)");
            long jN3 = z45.n(localDateWithDayOfMonth);
            return new ChartWindow(jN3, (YearMonth.from(localDate).lengthOfMonth() * 86400000) + jN3);
        }
        if (i != 4) {
            throw new NoWhenBranchMatchedException();
        }
        LocalDate localDateOf = LocalDate.of(localDate.getYear(), 1, 1);
        Intrinsics.checkNotNullExpressionValue(localDateOf, "of(...)");
        long jN4 = z45.n(localDateOf);
        LocalDate localDateOf2 = LocalDate.of(localDate.getYear() + 1, 1, 1);
        Intrinsics.checkNotNullExpressionValue(localDateOf2, "of(...)");
        return new ChartWindow(jN4, z45.n(localDateOf2));
    }
}
