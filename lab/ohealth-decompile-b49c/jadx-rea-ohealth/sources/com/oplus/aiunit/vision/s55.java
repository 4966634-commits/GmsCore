package com.oplus.aiunit.vision;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.TextKt;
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
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.livedata.LiveDataAdapterKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.layout.IntrinsicMeasurable;
import androidx.compose.ui.layout.IntrinsicMeasureScope;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.res.ColorResources_androidKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.PlatformSpanStyle;
import androidx.compose.ui.text.PlatformTextStyle;
import androidx.compose.ui.text.SpanStyle;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextMeasurer;
import androidx.compose.ui.text.TextMeasurerHelperKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.LineHeightStyle;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.text.style.TextIndent;
import androidx.compose.ui.text.style.TextMotion;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.compose.ui.viewinterop.AndroidView_androidKt;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.highlight.Highlight;
import com.github.mikephil.charting.listener.ChartTouchListener;
import com.github.mikephil.charting.listener.OnChartValueSelectedListener;
import com.github.mikephil.charting.renderer.DataRenderer;
import com.heytap.databaseengine.model.physicalMental.PhysicalMentalStat;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import com.heytap.health.core.widget.charts.components.markerview.CommonMarkerView;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import com.heytap.health.core.widget.charts.data.TimeUnit;
import com.heytap.health.core.widget.charts.formatter.AxisValueFormatter;
import com.heytap.health.core.widget.charts.formatter.MarkerViewValueFormatter;
import com.heytap.health.hrv.constant.HrvStatusType;
import com.heytap.health.hrv.ui.chart.BaseChart;
import com.heytap.health.hrv.viewmodel.StressDataChartVM;
import com.heytap.health.watch.watchface.proto.Proto;
import com.oplus.aiunit.core.ConfigPackage;
import com.oplus.aiunit.vision.s55;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001aC\u0010\u0007\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0011\u0010\u0005\u001a\r\u0012\u0004\u0012\u00020\u00030\u0000¢\u0006\u0002\b\u00042\u0011\u0010\u0006\u001a\r\u0012\u0004\u0012\u00020\u00030\u0000¢\u0006\u0002\b\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\b\u001a\u0017\u0010\u000b\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a7\u0010\u0013\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\r2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0013\u0010\u0014\u001a3\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u00102\b\b\u0002\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0018\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u0015\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001f\u0010 \u001a#\u0010#\u001a\u00020\u001e2\u0012\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00030!H\u0007¢\u0006\u0004\b#\u0010$\u001a\u0017\u0010%\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u001eH\u0002¢\u0006\u0004\b%\u0010&¨\u0006'"}, d2 = {"Lkotlin/Function0;", "", "isMarkerVisible", "", "Landroidx/compose/runtime/Composable;", "header", "chart", CmcdData.STREAMING_FORMAT_HLS, "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "Lcom/heytap/health/hrv/viewmodel/StressDataChartVM;", "viewModel", "j", "(Lcom/heytap/health/hrv/viewmodel/StressDataChartVM;Landroidx/compose/runtime/Composer;I)V", "", "stressState", "value", "", DBHealthReviewPlan.TITLE, "showSummary", CmcdData.STREAM_TYPE_LIVE, "(IILjava/lang/String;ZLandroidx/compose/runtime/Composer;II)V", "description", "Landroidx/compose/ui/graphics/Color;", "valueColor", "descriptionColor", "Landroidx/compose/ui/text/AnnotatedString;", "u", "(Ljava/lang/String;Ljava/lang/String;JJ)Landroidx/compose/ui/text/AnnotatedString;", "Landroid/view/View;", "commonView", "Lcom/heytap/health/hrv/ui/chart/BaseChart;", "n", "(Landroid/view/View;)Lcom/heytap/health/hrv/ui/chart/BaseChart;", "Lkotlin/Function1;", "markerState", "r", "(Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)Lcom/heytap/health/hrv/ui/chart/BaseChart;", "o", "(Lcom/heytap/health/hrv/ui/chart/BaseChart;)V", "hrv_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDayChartView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DayChartView.kt\ncom/heytap/health/hrv/ui/item/DayChartViewKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 7 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 8 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 9 AnnotatedString.kt\nandroidx/compose/ui/text/AnnotatedStringKt\n+ 10 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,324:1\n1225#2,6:325\n1225#2,6:456\n1225#2,6:508\n1225#2,6:515\n1225#2,6:521\n75#3,14:331\n78#3,11:369\n91#3:401\n78#3,11:410\n91#3:442\n91#3:447\n78#3,11:462\n91#3:493\n456#4,8:345\n464#4,3:359\n456#4,8:380\n464#4,3:394\n467#4,3:398\n456#4,8:421\n464#4,3:435\n467#4,3:439\n467#4,3:444\n456#4,8:473\n464#4,6:487\n3737#5,6:353\n3737#5,6:388\n3737#5,6:429\n3737#5,6:481\n67#6,7:362\n74#6:397\n78#6:402\n67#6,7:403\n74#6:438\n78#6:443\n77#7:448\n77#7:507\n77#7:527\n774#8:449\n865#8,2:450\n1563#8:452\n1634#8,3:453\n1099#9:494\n928#9,6:495\n928#9,6:501\n154#10:514\n*S KotlinDebug\n*F\n+ 1 DayChartView.kt\ncom/heytap/health/hrv/ui/item/DayChartViewKt\n*L\n74#1:325,6\n146#1:456,6\n244#1:508,6\n256#1:515,6\n269#1:521,6\n71#1:331,14\n72#1:369,11\n72#1:401\n73#1:410,11\n73#1:442\n71#1:447\n133#1:462,11\n133#1:493\n71#1:345,8\n71#1:359,3\n72#1:380,8\n72#1:394,3\n72#1:398,3\n73#1:421,8\n73#1:435,3\n73#1:439,3\n71#1:444,3\n133#1:473,8\n133#1:487,6\n71#1:353,6\n72#1:388,6\n73#1:429,6\n133#1:481,6\n72#1:362,7\n72#1:397\n72#1:402\n73#1:403,7\n73#1:438\n73#1:443\n115#1:448\n242#1:507\n321#1:527\n118#1:449\n118#1:450,2\n119#1:452\n119#1:453,3\n194#1:494\n195#1:495,6\n198#1:501,6\n255#1:514\n*E\n"})
/* loaded from: classes10.dex */
public final class s55 {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nDayChartView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DayChartView.kt\ncom/heytap/health/hrv/ui/item/DayChartViewKt$StatusChartLayout$2$1\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,324:1\n174#2:325\n*S KotlinDebug\n*F\n+ 1 DayChartView.kt\ncom/heytap/health/hrv/ui/item/DayChartViewKt$StatusChartLayout$2$1\n*L\n78#1:325\n*E\n"})
    public static final class a implements MeasurePolicy {
        public final /* synthetic */ Function0<Boolean> a;

        public a(Function0<Boolean> function0) {
            this.a = function0;
        }

        public static final Unit b(Placeable placeable, int i, Function0 function0, Placeable placeable2, Placeable.PlacementScope layout) {
            Intrinsics.checkNotNullParameter(layout, "$this$layout");
            Placeable.PlacementScope.placeRelative$default(layout, placeable, 0, i, 0.0f, 4, null);
            if (!((Boolean) function0.invoke()).booleanValue()) {
                Placeable.PlacementScope.placeRelative$default(layout, placeable2, 0, 0, 0.0f, 4, null);
            }
            return Unit.INSTANCE;
        }

        @Override // androidx.compose.ui.layout.MeasurePolicy
        public int maxIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, List<? extends IntrinsicMeasurable> list, int i) {
            return super.maxIntrinsicHeight(intrinsicMeasureScope, list, i);
        }

        @Override // androidx.compose.ui.layout.MeasurePolicy
        public int maxIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, List<? extends IntrinsicMeasurable> list, int i) {
            return super.maxIntrinsicWidth(intrinsicMeasureScope, list, i);
        }

        @Override // androidx.compose.ui.layout.MeasurePolicy
        /* renamed from: measure-3p2s80s */
        public final MeasureResult mo31measure3p2s80s(MeasureScope Layout, List<? extends Measurable> measurables, long j) {
            Intrinsics.checkNotNullParameter(Layout, "$this$Layout");
            Intrinsics.checkNotNullParameter(measurables, "measurables");
            long jM4317copyZbe2FdA$default = Constraints.m4317copyZbe2FdA$default(j, 0, 0, 0, 0, 11, null);
            final Placeable placeableMo3323measureBRTryo0 = measurables.get(0).mo3323measureBRTryo0(jM4317copyZbe2FdA$default);
            final Placeable placeableMo3323measureBRTryo02 = measurables.get(1).mo3323measureBRTryo0(jM4317copyZbe2FdA$default);
            final int iCoerceAtLeast = RangesKt.coerceAtLeast(placeableMo3323measureBRTryo0.getHeight() - Layout.mo299roundToPx0680j_4(Dp.m4370constructorimpl(81.0f)), 0);
            int iM4339constrainHeightK40F9xA = ConstraintsKt.m4339constrainHeightK40F9xA(j, placeableMo3323measureBRTryo02.getHeight() + iCoerceAtLeast);
            int width = placeableMo3323measureBRTryo02.getWidth();
            final Function0<Boolean> function0 = this.a;
            return MeasureScope.layout$default(Layout, width, iM4339constrainHeightK40F9xA, null, new Function1() { // from class: com.oplus.aiunit.vision.r55
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return s55.a.b(placeableMo3323measureBRTryo02, iCoerceAtLeast, function0, placeableMo3323measureBRTryo0, (Placeable.PlacementScope) obj);
                }
            }, 4, null);
        }

        @Override // androidx.compose.ui.layout.MeasurePolicy
        public int minIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, List<? extends IntrinsicMeasurable> list, int i) {
            return super.minIntrinsicHeight(intrinsicMeasureScope, list, i);
        }

        @Override // androidx.compose.ui.layout.MeasurePolicy
        public int minIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, List<? extends IntrinsicMeasurable> list, int i) {
            return super.minIntrinsicWidth(intrinsicMeasureScope, list, i);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nDayChartView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DayChartView.kt\ncom/heytap/health/hrv/ui/item/DayChartViewKt$StatusValueAct$1$1\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,324:1\n154#2:325\n154#2:326\n1563#3:327\n1634#3,3:328\n1969#3,14:331\n1969#3,14:345\n1563#3:359\n1634#3,3:360\n1#4:363\n*S KotlinDebug\n*F\n+ 1 DayChartView.kt\ncom/heytap/health/hrv/ui/item/DayChartViewKt$StatusValueAct$1$1\n*L\n151#1:325\n153#1:326\n162#1:327\n162#1:328,3\n163#1:331,14\n165#1:345,14\n178#1:359\n178#1:360,3\n*E\n"})
    public static final class b implements MeasurePolicy {
        public final /* synthetic */ TextMeasurer a;
        public final /* synthetic */ String b;
        public final /* synthetic */ TextStyle c;
        public final /* synthetic */ TextStyle d;
        public final /* synthetic */ AnnotatedString e;
        public final /* synthetic */ TextStyle f;
        public final /* synthetic */ TextStyle g;
        public final /* synthetic */ List<String> h;
        public final /* synthetic */ boolean i;
        public final /* synthetic */ boolean j;

        public b(TextMeasurer textMeasurer, String str, TextStyle textStyle, TextStyle textStyle2, AnnotatedString annotatedString, TextStyle textStyle3, TextStyle textStyle4, List<String> list, boolean z, boolean z2) {
            this.a = textMeasurer;
            this.b = str;
            this.c = textStyle;
            this.d = textStyle2;
            this.e = annotatedString;
            this.f = textStyle3;
            this.g = textStyle4;
            this.h = list;
            this.i = z;
            this.j = z2;
        }

        public static final Unit b(boolean z, List list, boolean z2, int i, int i2, Placeable.PlacementScope layout) {
            Intrinsics.checkNotNullParameter(layout, "$this$layout");
            if (z) {
                Placeable.PlacementScope.placeRelative$default(layout, (Placeable) list.get(0), 0, 0, 0.0f, 4, null);
                Placeable.PlacementScope.placeRelative$default(layout, (Placeable) list.get(1), 0, z2 ? i : i2, 0.0f, 4, null);
            }
            return Unit.INSTANCE;
        }

        @Override // androidx.compose.ui.layout.MeasurePolicy
        public int maxIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, List<? extends IntrinsicMeasurable> list, int i) {
            return super.maxIntrinsicHeight(intrinsicMeasureScope, list, i);
        }

        @Override // androidx.compose.ui.layout.MeasurePolicy
        public int maxIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, List<? extends IntrinsicMeasurable> list, int i) {
            return super.maxIntrinsicWidth(intrinsicMeasureScope, list, i);
        }

        @Override // androidx.compose.ui.layout.MeasurePolicy
        /* renamed from: measure-3p2s80s */
        public final MeasureResult mo31measure3p2s80s(MeasureScope Layout, List<? extends Measurable> measurables, long j) {
            Integer num;
            Intrinsics.checkNotNullParameter(Layout, "$this$Layout");
            Intrinsics.checkNotNullParameter(measurables, "measurables");
            long jConstraints$default = ConstraintsKt.Constraints$default(0, Constraints.m4326getMaxWidthimpl(j), 0, 0, 13, null);
            TextLayoutResult textLayoutResultM3846measurewNUYSr0$default = TextMeasurer.m3846measurewNUYSr0$default(this.a, this.b, this.c, 0, false, 0, jConstraints$default, null, null, null, false, 988, null);
            TextLayoutResult textLayoutResultM3846measurewNUYSr0$default2 = TextMeasurer.m3846measurewNUYSr0$default(this.a, this.b, this.d, 0, false, 0, jConstraints$default, null, null, null, false, 988, null);
            TextLayoutResult textLayoutResultM3847measurexDpz5zY$default = TextMeasurer.m3847measurexDpz5zY$default(this.a, this.e, this.f, 0, false, 0, null, jConstraints$default, null, null, null, false, 1980, null);
            final int iM4539getHeightimpl = IntSize.m4539getHeightimpl(textLayoutResultM3846measurewNUYSr0$default.getSize()) + Layout.mo299roundToPx0680j_4(Dp.m4370constructorimpl(4));
            int iMo299roundToPx0680j_4 = Layout.mo299roundToPx0680j_4(Dp.m4370constructorimpl(16));
            if (textLayoutResultM3846measurewNUYSr0$default2.getLineCount() > 1 || Layout.getFontScale() > 1.0f) {
                iMo299roundToPx0680j_4 = Math.max(iMo299roundToPx0680j_4, IntSize.m4539getHeightimpl(textLayoutResultM3846measurewNUYSr0$default2.getSize()));
            }
            TextStyle textStyleM3884copyp1EtxEg$default = TextStyle.m3884copyp1EtxEg$default(this.g, 0L, TextUnitKt.getSp(34), FontWeight.INSTANCE.getW500(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777209, null);
            IntRange intRange = new IntRange(0, 9);
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRange, 10));
            Iterator<Integer> it = intRange.iterator();
            while (it.hasNext()) {
                arrayList.add(c3d.h(((IntIterator) it).nextInt()));
            }
            TextMeasurer textMeasurer = this.a;
            Iterator it2 = arrayList.iterator();
            if (!it2.hasNext()) {
                throw new NoSuchElementException();
            }
            Object next = it2.next();
            if (it2.hasNext()) {
                int iM4540getWidthimpl = IntSize.m4540getWidthimpl(TextMeasurer.m3846measurewNUYSr0$default(textMeasurer, (String) next, textStyleM3884copyp1EtxEg$default, 0, false, 0, 0L, null, null, null, false, 1020, null).getSize());
                do {
                    Object next2 = it2.next();
                    int iM4540getWidthimpl2 = IntSize.m4540getWidthimpl(TextMeasurer.m3846measurewNUYSr0$default(textMeasurer, (String) next2, textStyleM3884copyp1EtxEg$default, 0, false, 0, 0L, null, null, null, false, 1020, null).getSize());
                    if (iM4540getWidthimpl < iM4540getWidthimpl2) {
                        next = next2;
                        iM4540getWidthimpl = iM4540getWidthimpl2;
                    }
                } while (it2.hasNext());
            }
            List listListOf = CollectionsKt.listOf((Object[]) new String[]{c3d.h(100), StringsKt.repeat((String) next, 2)});
            TextMeasurer textMeasurer2 = this.a;
            Iterator it3 = listListOf.iterator();
            if (!it3.hasNext()) {
                throw new NoSuchElementException();
            }
            Object next3 = it3.next();
            if (it3.hasNext()) {
                int iM4540getWidthimpl3 = IntSize.m4540getWidthimpl(TextMeasurer.m3846measurewNUYSr0$default(textMeasurer2, (String) next3, textStyleM3884copyp1EtxEg$default, 0, false, 0, 0L, null, null, null, false, 1020, null).getSize());
                do {
                    Object next4 = it3.next();
                    int iM4540getWidthimpl4 = IntSize.m4540getWidthimpl(TextMeasurer.m3846measurewNUYSr0$default(textMeasurer2, (String) next4, textStyleM3884copyp1EtxEg$default, 0, false, 0, 0L, null, null, null, false, 1020, null).getSize());
                    if (iM4540getWidthimpl3 < iM4540getWidthimpl4) {
                        next3 = next4;
                        iM4540getWidthimpl3 = iM4540getWidthimpl4;
                    }
                } while (it3.hasNext());
            }
            String str = (String) next3;
            List<String> list = this.h;
            TextMeasurer textMeasurer3 = this.a;
            TextStyle textStyle = this.g;
            Iterator<T> it4 = list.iterator();
            if (!it4.hasNext()) {
                throw new NoSuchElementException();
            }
            String str2 = str;
            long j2 = jConstraints$default;
            int iM4539getHeightimpl2 = IntSize.m4539getHeightimpl(TextMeasurer.m3847measurexDpz5zY$default(textMeasurer3, s55.v(str, (String) it4.next(), 0L, 0L, 12, null), textStyle, 0, false, 0, null, jConstraints$default, null, null, null, false, 1980, null).getSize());
            while (it4.hasNext()) {
                String str3 = str2;
                str2 = str3;
                int i = iM4539getHeightimpl2;
                long j3 = j2;
                TextStyle textStyle2 = textStyle;
                iM4539getHeightimpl2 = IntSize.m4539getHeightimpl(TextMeasurer.m3847measurexDpz5zY$default(textMeasurer3, s55.v(str3, (String) it4.next(), 0L, 0L, 12, null), textStyle, 0, false, 0, null, j3, null, null, null, false, 1980, null).getSize());
                if (i >= iM4539getHeightimpl2) {
                    iM4539getHeightimpl2 = i;
                }
                j2 = j3;
                textStyle = textStyle2;
            }
            long j4 = j2;
            int iMax = Math.max(IntSize.m4539getHeightimpl(textLayoutResultM3847measurexDpz5zY$default.getSize()) + iM4539getHeightimpl, Math.max(IntSize.m4539getHeightimpl(textLayoutResultM3846measurewNUYSr0$default2.getSize()), iMo299roundToPx0680j_4 + iM4539getHeightimpl2));
            List<? extends Measurable> list2 = measurables;
            final ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            Iterator<T> it5 = list2.iterator();
            while (it5.hasNext()) {
                arrayList2.add(((Measurable) it5.next()).mo3323measureBRTryo0(j4));
            }
            Iterator it6 = arrayList2.iterator();
            if (it6.hasNext()) {
                Integer numValueOf = Integer.valueOf(((Placeable) it6.next()).getWidth());
                while (it6.hasNext()) {
                    Integer numValueOf2 = Integer.valueOf(((Placeable) it6.next()).getWidth());
                    if (numValueOf.compareTo(numValueOf2) < 0) {
                        numValueOf = numValueOf2;
                    }
                }
                num = numValueOf;
            } else {
                num = null;
            }
            int iM4340constrainWidthK40F9xA = ConstraintsKt.m4340constrainWidthK40F9xA(j, num != null ? num.intValue() : 0);
            int iM4339constrainHeightK40F9xA = ConstraintsKt.m4339constrainHeightK40F9xA(j, iMax);
            final boolean z = this.i;
            final boolean z2 = this.j;
            final int i2 = iMo299roundToPx0680j_4;
            return MeasureScope.layout$default(Layout, iM4340constrainWidthK40F9xA, iM4339constrainHeightK40F9xA, null, new Function1() { // from class: com.oplus.aiunit.vision.t55
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return s55.b.b(z, arrayList2, z2, iM4539getHeightimpl, i2, (Placeable.PlacementScope) obj);
                }
            }, 4, null);
        }

        @Override // androidx.compose.ui.layout.MeasurePolicy
        public int minIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, List<? extends IntrinsicMeasurable> list, int i) {
            return super.minIntrinsicHeight(intrinsicMeasureScope, list, i);
        }

        @Override // androidx.compose.ui.layout.MeasurePolicy
        public int minIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, List<? extends IntrinsicMeasurable> list, int i) {
            return super.minIntrinsicWidth(intrinsicMeasureScope, list, i);
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"com/oplus/aiunit/vision/s55$c", "Lcom/heytap/health/core/widget/charts/formatter/MarkerViewValueFormatter;", "Lcom/github/mikephil/charting/data/Entry;", "entry", "", "getTitleLabel", "(Lcom/github/mikephil/charting/data/Entry;)Ljava/lang/String;", "getContentLabel", "hrv_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c extends MarkerViewValueFormatter {
        @Override // com.heytap.health.core.widget.charts.formatter.MarkerViewValueFormatter
        public String getContentLabel(Entry entry) {
            Intrinsics.checkNotNullParameter(entry, "entry");
            Object data = entry.getData();
            Intrinsics.checkNotNull(data, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.data.TimeStampedData");
            TimeStampedData timeStampedData = (TimeStampedData) data;
            return uk9.a(timeStampedData.getHeartRateType()) + " " + c3d.h((int) timeStampedData.getY());
        }

        @Override // com.heytap.health.core.widget.charts.formatter.MarkerViewValueFormatter
        public String getTitleLabel(Entry entry) {
            Intrinsics.checkNotNullParameter(entry, "entry");
            if (!(entry.getData() instanceof TimeStampedData)) {
                return "anything";
            }
            Object data = entry.getData();
            Intrinsics.checkNotNull(data, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.data.TimeStampedData");
            String strD = op9.d(((TimeStampedData) data).getTimestamp(), "HH:mm");
            Intrinsics.checkNotNull(strD);
            return strD;
        }
    }

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"com/oplus/aiunit/vision/s55$d", "Lcom/github/mikephil/charting/listener/OnChartValueSelectedListener;", "Lcom/github/mikephil/charting/data/Entry;", "e", "Lcom/github/mikephil/charting/highlight/Highlight;", CmcdData.STREAMING_FORMAT_HLS, "", "onValueSelected", "(Lcom/github/mikephil/charting/data/Entry;Lcom/github/mikephil/charting/highlight/Highlight;)V", "onNothingSelected", "()V", "hrv_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class d implements OnChartValueSelectedListener {
        public final /* synthetic */ State<Function1<Boolean, Unit>> a;

        /* JADX WARN: Multi-variable type inference failed */
        public d(State<? extends Function1<? super Boolean, Unit>> state) {
            this.a = state;
        }

        @Override // com.github.mikephil.charting.listener.OnChartValueSelectedListener
        public void onNothingSelected() {
            this.a.getValue().invoke(Boolean.FALSE);
        }

        @Override // com.github.mikephil.charting.listener.OnChartValueSelectedListener
        public void onValueSelected(Entry e, Highlight h) {
            Intrinsics.checkNotNullParameter(e, "e");
            Intrinsics.checkNotNullParameter(h, "h");
            this.a.getValue().invoke(Boolean.TRUE);
        }
    }

    @Composable
    @ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    public static final void h(@NotNull final Function0<Boolean> isMarkerVisible, @NotNull final Function2<? super Composer, ? super Integer, Unit> header, @NotNull final Function2<? super Composer, ? super Integer, Unit> chart, @Nullable Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(isMarkerVisible, "isMarkerVisible");
        Intrinsics.checkNotNullParameter(header, "header");
        Intrinsics.checkNotNullParameter(chart, "chart");
        Composer composerStartRestartGroup = composer.startRestartGroup(1393207188);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(isMarkerVisible) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(header) ? 32 : 16;
        }
        if ((i & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(chart) ? 256 : 128;
        }
        if ((i2 & 147) == 146 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1393207188, i2, -1, "com.heytap.health.hrv.ui.item.StatusChartLayout (DayChartView.kt:69)");
            }
            boolean z = (i2 & 14) == 4;
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (z || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new a(isMarkerVisible);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            MeasurePolicy measurePolicy = (MeasurePolicy) objRememberedValue;
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            Modifier.Companion companion = Modifier.INSTANCE;
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion2.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(companion);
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
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicy, companion2.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion2.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion2.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            composerStartRestartGroup.startReplaceableGroup(733328855);
            Alignment.Companion companion3 = Alignment.INSTANCE;
            MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(companion3.getTopStart(), false, composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor2 = companion2.getConstructor();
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
            Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyRememberBoxMeasurePolicy, companion2.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap2, companion2.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = companion2.getSetCompositeKeyHash();
            if (composerM1583constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            header.invoke(composerStartRestartGroup, Integer.valueOf((i2 >> 3) & 14));
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.startReplaceableGroup(733328855);
            MeasurePolicy measurePolicyRememberBoxMeasurePolicy2 = BoxKt.rememberBoxMeasurePolicy(companion3.getTopStart(), false, composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor3 = companion2.getConstructor();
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
            Updater.m1590setimpl(composerM1583constructorimpl3, measurePolicyRememberBoxMeasurePolicy2, companion2.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl3, currentCompositionLocalMap3, companion2.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = companion2.getSetCompositeKeyHash();
            if (composerM1583constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                composerM1583constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                composerM1583constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
            }
            function3ModifierMaterializerOf3.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            chart.invoke(composerStartRestartGroup, Integer.valueOf((i2 >> 6) & 14));
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.m55
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return s55.i(isMarkerVisible, header, chart, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit i(Function0 function0, Function2 function2, Function2 function22, int i, Composer composer, int i2) {
        h(function0, function2, function22, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void j(@NotNull final StressDataChartVM viewModel, @Nullable Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Composer composerStartRestartGroup = composer.startRestartGroup(1516379902);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(viewModel) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1516379902, i2, -1, "com.heytap.health.hrv.ui.item.StatusValue (DayChartView.kt:91)");
            }
            PhysicalMentalStat physicalMentalStat = (PhysicalMentalStat) LiveDataAdapterKt.observeAsState(viewModel.B(), composerStartRestartGroup, 0).getValue();
            l(physicalMentalStat != null ? physicalMentalStat.getStressState() : HrvStatusType.DEFAULT.getType(), physicalMentalStat != null ? physicalMentalStat.getAvgStress() : 0, StringResources_androidKt.stringResource(com.heytap.health.hrv.R$string.health_hrv_achiev_avg_vitality_today, composerStartRestartGroup, 0), physicalMentalStat != null, composerStartRestartGroup, 0, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.n55
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return s55.k(viewModel, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit k(StressDataChartVM stressDataChartVM, int i, Composer composer, int i2) {
        j(stressDataChartVM, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0263  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x028b  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x02f1  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x02fd  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0301  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x032e  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0354  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x03c0  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x03d8  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x03e6  */
    /* JADX WARN: Removed duplicated region for block: B:152:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x019e A[LOOP:1: B:80:0x0198->B:82:0x019e, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0232  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void l(int i, int i2, @Nullable String str, boolean z, @Nullable Composer composer, final int i3, final int i4) {
        int i5;
        int i6;
        int i7;
        int i8;
        String str2;
        int i9;
        boolean z2;
        int i10;
        String str3;
        boolean z3;
        boolean z4;
        AnnotatedString annotatedString;
        TextStyle textStyle;
        TextStyle textStyleM3884copyp1EtxEg$default;
        TextStyle textStyleM3884copyp1EtxEg$default2;
        TextStyle textStyle2;
        TextMeasurer textMeasurerRememberTextMeasurer;
        Iterator<HrvStatusType> it;
        ArrayList arrayList;
        Iterator it2;
        long jColorResource;
        AnnotatedString annotatedString2;
        boolean zChanged;
        Object objRememberedValue;
        TextStyle textStyle3;
        TextStyle textStyle4;
        TextStyle textStyle5;
        boolean z5;
        boolean z6;
        TextStyle textStyle6;
        int currentCompositeKeyHash;
        Composer composerM1583constructorimpl;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash;
        Composer composer2;
        String str4;
        final String str5;
        final int i11;
        final boolean z7;
        final int i12;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1967586804);
        int i13 = i4 & 1;
        if (i13 != 0) {
            i6 = i3 | 6;
            i5 = i;
        } else if ((i3 & 6) == 0) {
            i5 = i;
            i6 = (composerStartRestartGroup.changed(i5) ? 4 : 2) | i3;
        } else {
            i5 = i;
            i6 = i3;
        }
        int i14 = i4 & 2;
        if (i14 != 0) {
            i6 |= 48;
        } else {
            if ((i3 & 48) == 0) {
                i7 = i2;
                i6 |= composerStartRestartGroup.changed(i7) ? 32 : 16;
            }
            i8 = i4 & 4;
            if (i8 == 0) {
                i6 |= RendererCapabilities.DECODER_SUPPORT_MASK;
            } else {
                if ((i3 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
                    str2 = str;
                    i6 |= composerStartRestartGroup.changed(str2) ? 256 : 128;
                }
                i9 = i4 & 8;
                if (i9 == 0) {
                    if ((i3 & ConfigPackage.FRAME_SIZE_4) == 0) {
                        z2 = z;
                        i6 |= composerStartRestartGroup.changed(z2) ? 2048 : 1024;
                    }
                    if ((i6 & 1171) == 1170 || !composerStartRestartGroup.getSkipping()) {
                        i10 = i13 == 0 ? 3 : i5;
                        int i15 = i14 == 0 ? 75 : i7;
                        str3 = i8 == 0 ? "" : str2;
                        z3 = i9 == 0 ? true : z2;
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1967586804, i6, -1, "com.heytap.health.hrv.ui.item.StatusValueAct (DayChartView.kt:107)");
                        }
                        z4 = i10 != HrvStatusType.DEFAULT.getType();
                        long jColorResource2 = ColorResources_androidKt.colorResource(com.heytap.health.base.R$color.lib_base_black_85alpha, composerStartRestartGroup, 0);
                        annotatedString = new AnnotatedString(StringResources_androidKt.stringResource(com.heytap.health.hrv.R$string.health_hrv_status_no_data, composerStartRestartGroup, 0), null, null, 6, null);
                        textStyle = new TextStyle(0L, TextUnitKt.getSp(14), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, new PlatformTextStyle(true), (LineHeightStyle) null, 0, 0, (TextMotion) null, 16252925, (DefaultConstructorMarker) null);
                        textStyleM3884copyp1EtxEg$default = TextStyle.m3884copyp1EtxEg$default(textStyle, 0L, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, new PlatformTextStyle(false), null, 0, 0, null, 16252927, null);
                        textStyleM3884copyp1EtxEg$default2 = TextStyle.m3884copyp1EtxEg$default(textStyle, 0L, TextUnitKt.getSp(20), FontWeight.INSTANCE.getMedium(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777209, null);
                        textStyle2 = (TextStyle) composerStartRestartGroup.consume(TextKt.getLocalTextStyle());
                        int i16 = i15;
                        textMeasurerRememberTextMeasurer = TextMeasurerHelperKt.rememberTextMeasurer(24, composerStartRestartGroup, 6, 0);
                        EnumEntries<HrvStatusType> entries = HrvStatusType.getEntries();
                        ArrayList arrayList2 = new ArrayList();
                        it = entries.iterator();
                        while (it.hasNext()) {
                            HrvStatusType next = it.next();
                            Iterator<HrvStatusType> it3 = it;
                            long j = jColorResource2;
                            if (next != HrvStatusType.DEFAULT) {
                                arrayList2.add(next);
                            }
                            it = it3;
                            jColorResource2 = j;
                        }
                        long j2 = jColorResource2;
                        arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
                        it2 = arrayList2.iterator();
                        while (it2.hasNext()) {
                            arrayList.add(uk9.a(((HrvStatusType) it2.next()).getType()));
                        }
                        if (i10 != HrvStatusType.GOOD.getType()) {
                            composerStartRestartGroup.startReplaceGroup(-1065275261);
                            jColorResource = ColorResources_androidKt.colorResource(com.heytap.health.hrv.R$color.health_hrv_stress_excellent, composerStartRestartGroup, 0);
                            composerStartRestartGroup.endReplaceGroup();
                        } else if (i10 == HrvStatusType.RELAX.getType()) {
                            composerStartRestartGroup.startReplaceGroup(-1065272322);
                            jColorResource = ColorResources_androidKt.colorResource(com.heytap.health.hrv.R$color.health_hrv_stress_good, composerStartRestartGroup, 0);
                            composerStartRestartGroup.endReplaceGroup();
                        } else if (i10 == HrvStatusType.NORMAL.getType()) {
                            composerStartRestartGroup.startReplaceGroup(-1065269504);
                            jColorResource = ColorResources_androidKt.colorResource(com.heytap.health.hrv.R$color.health_hrv_stress_normal, composerStartRestartGroup, 0);
                            composerStartRestartGroup.endReplaceGroup();
                        } else if (i10 == HrvStatusType.REST.getType()) {
                            composerStartRestartGroup.startReplaceGroup(-1065266690);
                            jColorResource = ColorResources_androidKt.colorResource(com.heytap.health.hrv.R$color.health_hrv_stress_over, composerStartRestartGroup, 0);
                            composerStartRestartGroup.endReplaceGroup();
                        } else {
                            composerStartRestartGroup.startReplaceGroup(-1065264543);
                            jColorResource = ColorResources_androidKt.colorResource(com.heytap.health.hrv.R$color.health_hrv_stress_default, composerStartRestartGroup, 0);
                            composerStartRestartGroup.endReplaceGroup();
                        }
                        long j3 = jColorResource;
                        if (z4) {
                            composerStartRestartGroup.startReplaceGroup(-1065260928);
                            AnnotatedString annotatedStringU = u(c3d.h(i16), uk9.a(i10), ColorResources_androidKt.colorResource(com.heytap.health.health_base.R$color.health_base_black_90alpha, composerStartRestartGroup, 0), j3);
                            composerStartRestartGroup.endReplaceGroup();
                            annotatedString2 = annotatedStringU;
                        } else {
                            composerStartRestartGroup.startReplaceGroup(-1065261611);
                            composerStartRestartGroup.endReplaceGroup();
                            annotatedString2 = annotatedString;
                        }
                        Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                        zChanged = composerStartRestartGroup.changed(textMeasurerRememberTextMeasurer) | ((i6 & 896) != 256) | composerStartRestartGroup.changed(textStyle) | composerStartRestartGroup.changed(textStyleM3884copyp1EtxEg$default) | composerStartRestartGroup.changed(annotatedString) | composerStartRestartGroup.changed(textStyleM3884copyp1EtxEg$default2) | composerStartRestartGroup.changed(textStyle2) | composerStartRestartGroup.changedInstance(arrayList) | ((i6 & 7168) != 2048) | composerStartRestartGroup.changed(z4);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            textStyle3 = textStyleM3884copyp1EtxEg$default;
                            boolean z8 = z4;
                            b bVar = new b(textMeasurerRememberTextMeasurer, str3, textStyle, textStyle3, annotatedString, textStyleM3884copyp1EtxEg$default2, textStyle2, arrayList, z3, z8);
                            textStyle4 = textStyleM3884copyp1EtxEg$default2;
                            textStyle5 = textStyle2;
                            z5 = z3;
                            z6 = z8;
                            textStyle6 = textStyle;
                            composerStartRestartGroup.updateRememberedValue(bVar);
                            objRememberedValue = bVar;
                        } else {
                            z6 = z4;
                            textStyle5 = textStyle2;
                            textStyle6 = textStyle;
                            textStyle3 = textStyleM3884copyp1EtxEg$default;
                            textStyle4 = textStyleM3884copyp1EtxEg$default2;
                            z5 = z3;
                        }
                        MeasurePolicy measurePolicy = (MeasurePolicy) objRememberedValue;
                        composerStartRestartGroup.startReplaceableGroup(-1323940314);
                        currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                        CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                        Function0<ComposeUiNode> constructor = companion.getConstructor();
                        Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierFillMaxWidth$default);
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
                        Updater.m1590setimpl(composerM1583constructorimpl, measurePolicy, companion.getSetMeasurePolicy());
                        Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion.getSetResolvedCompositionLocals());
                        setCompositeKeyHash = companion.getSetCompositeKeyHash();
                        if (!composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                            composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        }
                        function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                        composerStartRestartGroup.startReplaceableGroup(2058660585);
                        if (z5) {
                            composer2 = composerStartRestartGroup;
                            str4 = str3;
                            composer2.startReplaceGroup(1780189375);
                        } else {
                            composerStartRestartGroup.startReplaceGroup(1786243954);
                            String str6 = str3;
                            TextKt.m1514Text4IGK_g(str6, (Modifier) null, j2, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, z6 ? textStyle6 : textStyle3, composerStartRestartGroup, (i6 >> 6) & 14, 0, 65530);
                            str4 = str6;
                            TextKt.m1515TextIbK3jfQ(annotatedString2, null, j2, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, z6 ? textStyle4 : textStyle5, composerStartRestartGroup, 0, 0, 131066);
                            composer2 = composerStartRestartGroup;
                        }
                        composer2.endReplaceGroup();
                        composer2.endReplaceableGroup();
                        composer2.endNode();
                        composer2.endReplaceableGroup();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        str5 = str4;
                        i11 = i10;
                        z7 = z5;
                        i12 = i16;
                    } else {
                        composerStartRestartGroup.skipToGroupEnd();
                        composer2 = composerStartRestartGroup;
                        i11 = i5;
                        i12 = i7;
                        str5 = str2;
                        z7 = z2;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup == null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.q55
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return s55.m(i11, i12, str5, z7, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                i6 |= ConfigPackage.FRAME_SIZE_4;
                z2 = z;
                if ((i6 & 1171) == 1170) {
                    if (i13 == 0) {
                    }
                    if (i14 == 0) {
                    }
                    if (i8 == 0) {
                    }
                    if (i9 == 0) {
                    }
                    if (ComposerKt.isTraceInProgress()) {
                    }
                    if (i10 != HrvStatusType.DEFAULT.getType()) {
                    }
                    long jColorResource22 = ColorResources_androidKt.colorResource(com.heytap.health.base.R$color.lib_base_black_85alpha, composerStartRestartGroup, 0);
                    annotatedString = new AnnotatedString(StringResources_androidKt.stringResource(com.heytap.health.hrv.R$string.health_hrv_status_no_data, composerStartRestartGroup, 0), null, null, 6, null);
                    textStyle = new TextStyle(0L, TextUnitKt.getSp(14), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, new PlatformTextStyle(true), (LineHeightStyle) null, 0, 0, (TextMotion) null, 16252925, (DefaultConstructorMarker) null);
                    textStyleM3884copyp1EtxEg$default = TextStyle.m3884copyp1EtxEg$default(textStyle, 0L, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, new PlatformTextStyle(false), null, 0, 0, null, 16252927, null);
                    textStyleM3884copyp1EtxEg$default2 = TextStyle.m3884copyp1EtxEg$default(textStyle, 0L, TextUnitKt.getSp(20), FontWeight.INSTANCE.getMedium(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777209, null);
                    textStyle2 = (TextStyle) composerStartRestartGroup.consume(TextKt.getLocalTextStyle());
                    int i162 = i15;
                    textMeasurerRememberTextMeasurer = TextMeasurerHelperKt.rememberTextMeasurer(24, composerStartRestartGroup, 6, 0);
                    EnumEntries<HrvStatusType> entries2 = HrvStatusType.getEntries();
                    ArrayList arrayList22 = new ArrayList();
                    it = entries2.iterator();
                    while (it.hasNext()) {
                    }
                    long j22 = jColorResource22;
                    arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList22, 10));
                    it2 = arrayList22.iterator();
                    while (it2.hasNext()) {
                    }
                    if (i10 != HrvStatusType.GOOD.getType()) {
                    }
                    long j32 = jColorResource;
                    if (z4) {
                    }
                    Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                    zChanged = composerStartRestartGroup.changed(textMeasurerRememberTextMeasurer) | ((i6 & 896) != 256) | composerStartRestartGroup.changed(textStyle) | composerStartRestartGroup.changed(textStyleM3884copyp1EtxEg$default) | composerStartRestartGroup.changed(annotatedString) | composerStartRestartGroup.changed(textStyleM3884copyp1EtxEg$default2) | composerStartRestartGroup.changed(textStyle2) | composerStartRestartGroup.changedInstance(arrayList) | ((i6 & 7168) != 2048) | composerStartRestartGroup.changed(z4);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (zChanged) {
                        textStyle3 = textStyleM3884copyp1EtxEg$default;
                        boolean z82 = z4;
                        b bVar2 = new b(textMeasurerRememberTextMeasurer, str3, textStyle, textStyle3, annotatedString, textStyleM3884copyp1EtxEg$default2, textStyle2, arrayList, z3, z82);
                        textStyle4 = textStyleM3884copyp1EtxEg$default2;
                        textStyle5 = textStyle2;
                        z5 = z3;
                        z6 = z82;
                        textStyle6 = textStyle;
                        composerStartRestartGroup.updateRememberedValue(bVar2);
                        objRememberedValue = bVar2;
                        MeasurePolicy measurePolicy2 = (MeasurePolicy) objRememberedValue;
                        composerStartRestartGroup.startReplaceableGroup(-1323940314);
                        currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                        CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                        Function0<ComposeUiNode> constructor2 = companion2.getConstructor();
                        Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifierFillMaxWidth$default2);
                        if (composerStartRestartGroup.getApplier() == null) {
                        }
                        composerStartRestartGroup.startReusableNode();
                        if (composerStartRestartGroup.getInserting()) {
                        }
                        composerM1583constructorimpl = Updater.m1583constructorimpl(composerStartRestartGroup);
                        Updater.m1590setimpl(composerM1583constructorimpl, measurePolicy2, companion2.getSetMeasurePolicy());
                        Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap2, companion2.getSetResolvedCompositionLocals());
                        setCompositeKeyHash = companion2.getSetCompositeKeyHash();
                        if (!composerM1583constructorimpl.getInserting()) {
                            composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                            function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                            composerStartRestartGroup.startReplaceableGroup(2058660585);
                            if (z5) {
                            }
                            composer2.endReplaceGroup();
                            composer2.endReplaceableGroup();
                            composer2.endNode();
                            composer2.endReplaceableGroup();
                            if (ComposerKt.isTraceInProgress()) {
                            }
                            str5 = str4;
                            i11 = i10;
                            z7 = z5;
                            i12 = i162;
                        }
                    }
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup == null) {
                }
            }
            str2 = str;
            i9 = i4 & 8;
            if (i9 == 0) {
            }
            z2 = z;
            if ((i6 & 1171) == 1170) {
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup == null) {
            }
        }
        i7 = i2;
        i8 = i4 & 4;
        if (i8 == 0) {
        }
        str2 = str;
        i9 = i4 & 8;
        if (i9 == 0) {
        }
        z2 = z;
        if ((i6 & 1171) == 1170) {
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
        }
    }

    public static final Unit m(int i, int i2, String str, boolean z, int i3, int i4, Composer composer, int i5) {
        l(i, i2, str, z, composer, RecomposeScopeImplKt.updateChangedFlags(i3 | 1), i4);
        return Unit.INSTANCE;
    }

    @NotNull
    public static final BaseChart n(@NotNull View commonView) {
        Intrinsics.checkNotNullParameter(commonView, "commonView");
        LinearLayout linearLayout = (LinearLayout) commonView.findViewById(com.heytap.health.hrv.R$id.hrv_card_chart);
        BaseChart baseChart = new BaseChart(commonView.getContext());
        baseChart.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        o(baseChart);
        baseChart.setLineStrokeWidth(4.0f);
        baseChart.setCircleStrokeRadius(1.5f);
        baseChart.setCircleStrokeHoleRadius(2.0f);
        baseChart.setExtraTopOffset(0.0f);
        baseChart.getXAxis().setEnabled(false);
        baseChart.getAxisRight().setEnabled(false);
        baseChart.getXAxis().setGranularity(1.0f);
        baseChart.setOnTouchListener((ChartTouchListener) null);
        TimeStampedData timeStampedData = new TimeStampedData();
        timeStampedData.setTimestamp(System.currentTimeMillis());
        timeStampedData.setY(0.0f);
        timeStampedData.setHeartRateType(HrvStatusType.DEFAULT.getType());
        List<? extends TimeStampedData> listListOf = CollectionsKt.listOf(timeStampedData);
        baseChart.setTimeXAxisMinimum(((TimeStampedData) CollectionsKt.first((List) listListOf)).getTimestamp());
        baseChart.setTimeXAxisMaximum(((TimeStampedData) CollectionsKt.last((List) listListOf)).getTimestamp());
        baseChart.setEntryData(listListOf);
        linearLayout.addView(baseChart);
        return baseChart;
    }

    public static final void o(BaseChart baseChart) {
        baseChart.setYAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.k55
            @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
            public final String getAxisLabel(int i, double d2) {
                return s55.p(i, d2);
            }
        });
        baseChart.setDrawZeroGridLine(false);
        baseChart.getXAxis().setLabelCount(5);
        baseChart.setExtraSpace(15.0f);
        baseChart.setLineStrokeWidth(6.0f);
        baseChart.setCircleStrokeRadius(2.0f);
        baseChart.setCircleStrokeHoleRadius(3.0f);
        baseChart.setXAxisTimeUnit(TimeUnit.MINUTE);
        baseChart.getXAxis().setDrawGridLines(false);
        baseChart.getAxisRight().setDrawGridLines(false);
        baseChart.setChartType(0);
        DataRenderer renderer = baseChart.getRenderer();
        Intrinsics.checkNotNull(renderer, "null cannot be cast to non-null type com.heytap.health.hrv.ui.chart.ChartRenderer");
        ((b53) renderer).setXCutInterval(210.0f);
        CommonMarkerView commonMarkerView = new CommonMarkerView(baseChart.getContext(), new c());
        baseChart.setMarker(commonMarkerView);
        commonMarkerView.setChartView(baseChart);
        baseChart.setXAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.l55
            @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
            public final String getAxisLabel(int i, double d2) {
                return s55.q(i, d2);
            }
        });
    }

    public static final String p(int i, double d2) {
        return c3d.h((int) d2);
    }

    public static final String q(int i, double d2) {
        return c3d.h(i * 6);
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    @NotNull
    public static final BaseChart r(@NotNull Function1<? super Boolean, Unit> markerState, @Nullable Composer composer, int i) {
        Intrinsics.checkNotNullParameter(markerState, "markerState");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1507515422, i, -1, "com.heytap.health.hrv.ui.item.lineChartAndroidView (DayChartView.kt:240)");
        }
        Context context = (Context) composer.consume(AndroidCompositionLocals_androidKt.getLocalContext());
        final State stateRememberUpdatedState = SnapshotStateKt.rememberUpdatedState(markerState, composer, i & 14);
        Object objRememberedValue = composer.rememberedValue();
        Composer.Companion companion = Composer.INSTANCE;
        Object obj = objRememberedValue;
        if (objRememberedValue == companion.getEmpty()) {
            BaseChart baseChart = new BaseChart(context);
            baseChart.k();
            baseChart.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
            composer.updateRememberedValue(baseChart);
            obj = baseChart;
        }
        final BaseChart baseChart2 = (BaseChart) obj;
        Modifier modifierM589height3ABfNKs = SizeKt.m589height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m4370constructorimpl(Proto.SyncEventMessage.OUTFIT_WF_VERSION_FIELD_NUMBER));
        boolean zChangedInstance = composer.changedInstance(baseChart2) | composer.changed(stateRememberUpdatedState);
        Object objRememberedValue2 = composer.rememberedValue();
        if (zChangedInstance || objRememberedValue2 == companion.getEmpty()) {
            objRememberedValue2 = new Function1() { // from class: com.oplus.aiunit.vision.o55
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return s55.s(baseChart2, stateRememberUpdatedState, (Context) obj2);
                }
            };
            composer.updateRememberedValue(objRememberedValue2);
        }
        Function1 function1 = (Function1) objRememberedValue2;
        Object objRememberedValue3 = composer.rememberedValue();
        if (objRememberedValue3 == companion.getEmpty()) {
            objRememberedValue3 = new Function1() { // from class: com.oplus.aiunit.vision.p55
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return s55.t((BaseChart) obj2);
                }
            };
            composer.updateRememberedValue(objRememberedValue3);
        }
        AndroidView_androidKt.AndroidView(function1, modifierM589height3ABfNKs, (Function1) objRememberedValue3, composer, 432, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return baseChart2;
    }

    public static final BaseChart s(BaseChart baseChart, State state, Context it) {
        Intrinsics.checkNotNullParameter(it, "it");
        o(baseChart);
        baseChart.setOnChartValueSelectedListener(new d(state));
        return baseChart;
    }

    public static final Unit t(BaseChart chart) {
        Intrinsics.checkNotNullParameter(chart, "chart");
        chart.invalidate();
        return Unit.INSTANCE;
    }

    public static final AnnotatedString u(String str, String str2, long j, long j2) {
        AnnotatedString.Builder builder = new AnnotatedString.Builder(0, 1, null);
        int iPushStyle = builder.pushStyle(new SpanStyle(j, TextUnitKt.getSp(34), FontWeight.INSTANCE.getW500(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 65528, (DefaultConstructorMarker) null));
        try {
            builder.append(str);
            Unit unit = Unit.INSTANCE;
            builder.pop(iPushStyle);
            iPushStyle = builder.pushStyle(new SpanStyle(j2, TextUnitKt.getSp(14), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 65532, (DefaultConstructorMarker) null));
            try {
                builder.append(" ");
                builder.append(str2);
                builder.pop(iPushStyle);
                return builder.toAnnotatedString();
            } finally {
            }
        } finally {
        }
    }

    public static /* synthetic */ AnnotatedString v(String str, String str2, long j, long j2, int i, Object obj) {
        if ((i & 4) != 0) {
            j = Color.INSTANCE.m2095getUnspecified0d7_KjU();
        }
        long j3 = j;
        if ((i & 8) != 0) {
            j2 = Color.INSTANCE.m2095getUnspecified0d7_KjU();
        }
        return u(str, str2, j3, j2);
    }
}
