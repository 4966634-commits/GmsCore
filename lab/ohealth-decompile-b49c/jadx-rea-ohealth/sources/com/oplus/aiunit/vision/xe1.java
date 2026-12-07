package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.DashPathEffect;
import android.view.MotionEvent;
import android.view.ViewGroup;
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
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.runtime.livedata.LiveDataAdapterKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.res.ColorResources_androidKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.PlatformSpanStyle;
import androidx.compose.ui.text.SpanStyle;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.compose.ui.viewinterop.AndroidView_androidKt;
import androidx.core.content.ContextCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.coui.appcompat.panel.COUIBottomSheetDialogFragment;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.components.YAxis;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.highlight.Highlight;
import com.github.mikephil.charting.listener.ChartTouchListener;
import com.github.mikephil.charting.listener.OnChartValueSelectedListener;
import com.github.mikephil.charting.renderer.XAxisRenderer;
import com.heytap.databaseengine.model.sunshine.SunshineStat;
import com.heytap.health.base.base.BaseFragment;
import com.heytap.health.core.widget.charts.data.ChartScrollState;
import com.heytap.health.core.widget.charts.data.HealthGradientColor;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import com.heytap.health.core.widget.charts.formatter.AxisValueFormatter;
import com.heytap.health.core.widget.charts.listener.SimpleChartGestureListener;
import com.heytap.health.core.widget.charts.renderer.HealthXAxisRenderer;
import com.heytap.health.core.widget.charts.utils.UIUtil;
import com.heytap.health.health.family.FamilyMoreDataDetailConfigBean;
import com.heytap.health.protocol.fitness.FitnessProto$FitnessCmdId;
import com.heytap.health.sunshine.ui.chart.BaseChart;
import com.heytap.health.sunshine.ui.chart.HChartTouchListener;
import com.heytap.health.sunshine.ui.view.SunshineCalendarPanelFragment;
import com.heytap.health.sunshine.util.ChartType;
import com.heytap.health.sunshine.viewmodel.SunshineStatAnalyzeVM;
import com.heytap.health.sunshine.viewmodel.SunshineStatChartVM;
import com.oplus.aiunit.core.ConfigPackage;
import java.time.LocalDate;
import java.time.chrono.ChronoLocalDate;
import java.time.temporal.TemporalAdjusters;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b'\u0018\u0000 \f2\u00020\u0001:\u00012B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\f\u001a\u00020\u000b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0003¢\u0006\u0004\b\f\u0010\rJ%\u0010\u0013\u001a\u00020\u000b2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u0012\u001a\u00020\u0011H\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u000bH\u0001¢\u0006\u0004\b\u0015\u0010\u0016J!\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00172\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u001d\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001b¢\u0006\u0004\b\u001e\u0010\u001fJ\u001d\u0010 \u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001b¢\u0006\u0004\b \u0010\u001fJ\u001d\u0010%\u001a\u00020$2\u0006\u0010!\u001a\u00020\u001b2\u0006\u0010#\u001a\u00020\"¢\u0006\u0004\b%\u0010&J\u0015\u0010'\u001a\u00020$2\u0006\u0010!\u001a\u00020\u001b¢\u0006\u0004\b'\u0010(J\u0017\u0010*\u001a\u00020\u000b2\u0006\u0010)\u001a\u00020\tH\u0016¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\u000bH\u0004¢\u0006\u0004\b,\u0010-R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\"\u00108\u001a\u00020\"8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\"\u0010>\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010+R,\u0010D\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0?0\b8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\bB\u0010CR\u001a\u0010F\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010AR(\u0010M\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bG\u0010H\u001a\u0004\bI\u0010J\"\u0004\bK\u0010LR\u0017\u0010S\u001a\u00020N8\u0006¢\u0006\f\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010RR\u0014\u0010W\u001a\u00020T8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010V¨\u0006X"}, d2 = {"Lcom/oplus/aiunit/vision/xe1;", "Lcom/oplus/aiunit/vision/ww9;", "Lcom/heytap/health/base/base/BaseFragment;", "fragment", "Lcom/heytap/health/health/family/FamilyMoreDataDetailConfigBean;", "familyConfig", "<init>", "(Lcom/heytap/health/base/base/BaseFragment;Lcom/heytap/health/health/family/FamilyMoreDataDetailConfigBean;)V", "Landroidx/compose/runtime/MutableState;", "", "showState", "", "j", "(Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/Composer;I)V", "", "Lcom/heytap/health/core/widget/charts/data/TimeStampedData;", "list", "Lcom/heytap/health/sunshine/util/ChartType;", "chartType", "o", "(Ljava/util/List;Lcom/heytap/health/sunshine/util/ChartType;Landroidx/compose/runtime/Composer;I)V", "n", "(Landroidx/compose/runtime/Composer;I)V", "", "Lcom/heytap/databaseengine/model/sunshine/SunshineStat;", "v", "(Ljava/util/List;)Ljava/util/List;", "", "startTime", "endTime", "J", "(JJ)V", "I", "time", "Lcom/heytap/health/sunshine/ui/chart/BaseChart;", "chart", "", "G", "(JLcom/heytap/health/sunshine/ui/chart/BaseChart;)F", "H", "(J)F", TtmlNode.LEFT, "B", "(Z)V", ExifInterface.LONGITUDE_EAST, "()V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/health/base/base/BaseFragment;", "b", "Lcom/heytap/health/health/family/FamilyMoreDataDetailConfigBean;", "c", "Lcom/heytap/health/sunshine/ui/chart/BaseChart;", "x", "()Lcom/heytap/health/sunshine/ui/chart/BaseChart;", "D", "(Lcom/heytap/health/sunshine/ui/chart/BaseChart;)V", "mChart", "d", "Z", "w", "()Z", "C", "initedTime", "Lkotlin/Pair;", "e", "Landroidx/compose/runtime/MutableState;", "y", "()Landroidx/compose/runtime/MutableState;", "mDateStepPair", "f", "mMarkerShowState", "g", "Ljava/util/List;", "z", "()Ljava/util/List;", "setMStampedDatas", "(Ljava/util/List;)V", "mStampedDatas", "Lcom/heytap/health/sunshine/viewmodel/SunshineStatChartVM;", CmcdData.STREAMING_FORMAT_HLS, "Lcom/heytap/health/sunshine/viewmodel/SunshineStatChartVM;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "()Lcom/heytap/health/sunshine/viewmodel/SunshineStatChartVM;", "mViewModel", "Lcom/heytap/health/sunshine/viewmodel/SunshineStatAnalyzeVM;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/heytap/health/sunshine/viewmodel/SunshineStatAnalyzeVM;", "mStatFragmentVM", "sunshine_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBaseStatChart.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseStatChart.kt\ncom/heytap/health/sunshine/ui/chart/BaseStatChart\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 8 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 9 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 10 AnnotatedString.kt\nandroidx/compose/ui/text/AnnotatedStringKt\n+ 11 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 12 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 13 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,399:1\n154#2:400\n154#2:598\n74#3,6:401\n80#3:435\n84#3:481\n73#3,7:488\n80#3:523\n84#3:594\n78#4,11:407\n78#4,11:443\n91#4:475\n91#4:480\n78#4,11:495\n78#4,11:531\n91#4:588\n91#4:593\n456#5,8:418\n464#5,3:432\n456#5,8:454\n464#5,3:468\n467#5,3:472\n467#5,3:477\n456#5,8:506\n464#5,3:520\n456#5,8:542\n464#5,3:556\n467#5,3:585\n467#5,3:590\n3737#6,6:426\n3737#6,6:462\n3737#6,6:514\n3737#6,6:550\n67#7,7:436\n74#7:471\n78#7:476\n1225#8,6:482\n1225#8,6:599\n1225#8,6:605\n86#9,7:524\n93#9:559\n97#9:589\n1099#10:560\n928#10,6:561\n928#10,6:567\n928#10,6:573\n928#10,6:579\n1869#11,2:595\n774#11:611\n865#11,2:612\n1193#11,2:615\n1267#11,4:617\n1193#11,2:621\n1267#11,4:623\n77#12:597\n1#13:614\n*S KotlinDebug\n*F\n+ 1 BaseStatChart.kt\ncom/heytap/health/sunshine/ui/chart/BaseStatChart\n*L\n94#1:400\n193#1:598\n90#1:401,6\n90#1:435\n90#1:481\n112#1:488,7\n112#1:523\n112#1:594\n90#1:407,11\n96#1:443,11\n96#1:475\n90#1:480\n112#1:495,11\n118#1:531,11\n118#1:588\n112#1:593\n90#1:418,8\n90#1:432,3\n96#1:454,8\n96#1:468,3\n96#1:472,3\n90#1:477,3\n112#1:506,8\n112#1:520,3\n118#1:542,8\n118#1:556,3\n118#1:585,3\n112#1:590,3\n90#1:426,6\n96#1:462,6\n112#1:514,6\n118#1:550,6\n96#1:436,7\n96#1:471\n96#1:476\n105#1:482,6\n194#1:599,6\n199#1:605,6\n118#1:524,7\n118#1:559\n118#1:589\n128#1:560\n130#1:561,6\n137#1:567,6\n144#1:573,6\n151#1:579,6\n167#1:595,2\n309#1:611\n309#1:612,2\n350#1:615,2\n350#1:617,4\n355#1:621,2\n355#1:623,4\n191#1:597\n*E\n"})
/* loaded from: classes11.dex */
public abstract class xe1 implements ww9 {
    public static final int k = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final BaseFragment fragment;

    /* renamed from: b, reason: from kotlin metadata */
    @Nullable
    public final FamilyMoreDataDetailConfigBean familyConfig;

    /* renamed from: c, reason: from kotlin metadata */
    public BaseChart mChart;

    /* renamed from: d, reason: from kotlin metadata */
    public boolean initedTime;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final MutableState<Pair<Boolean, Boolean>> mDateStepPair;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final MutableState<Boolean> mMarkerShowState;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public List<TimeStampedData> mStampedDatas;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final SunshineStatChartVM mViewModel;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final SunshineStatAnalyzeVM mStatFragmentVM;

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"com/oplus/aiunit/vision/xe1$a", "Lcom/github/mikephil/charting/listener/OnChartValueSelectedListener;", "Lcom/github/mikephil/charting/data/Entry;", "e", "Lcom/github/mikephil/charting/highlight/Highlight;", CmcdData.STREAMING_FORMAT_HLS, "", "onValueSelected", "(Lcom/github/mikephil/charting/data/Entry;Lcom/github/mikephil/charting/highlight/Highlight;)V", "onNothingSelected", "()V", "sunshine_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a implements OnChartValueSelectedListener {
        public a() {
        }

        @Override // com.github.mikephil.charting.listener.OnChartValueSelectedListener
        public void onNothingSelected() {
            xe1.this.mMarkerShowState.setValue(Boolean.FALSE);
        }

        @Override // com.github.mikephil.charting.listener.OnChartValueSelectedListener
        public void onValueSelected(Entry e, Highlight h) {
            Intrinsics.checkNotNullParameter(e, "e");
            Intrinsics.checkNotNullParameter(h, "h");
            xe1.this.mMarkerShowState.setValue(Boolean.TRUE);
        }
    }

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000b\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\u000b\u0010\n¨\u0006\f"}, d2 = {"com/oplus/aiunit/vision/xe1$b", "Lcom/heytap/health/core/widget/charts/listener/SimpleChartGestureListener;", "Lcom/heytap/health/core/widget/charts/data/ChartScrollState;", "state", "", "onScrollStateChanged", "(Lcom/heytap/health/core/widget/charts/data/ChartScrollState;)V", "Landroid/view/MotionEvent;", "motionEvent", "onChartSingleTapped", "(Landroid/view/MotionEvent;)V", "onChartLongPressed", "sunshine_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nBaseStatChart.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseStatChart.kt\ncom/heytap/health/sunshine/ui/chart/BaseStatChart$LineChartAndroidView$2$1$5\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,399:1\n1#2:400\n*E\n"})
    public static final class b extends SimpleChartGestureListener {
        public final /* synthetic */ BaseChart b;
        public final /* synthetic */ ChartType c;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final /* synthetic */ class a {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[ChartType.values().length];
                try {
                    iArr[ChartType.YEAR.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[ChartType.MONTH.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public b(BaseChart baseChart, ChartType chartType) {
            this.b = baseChart;
            this.c = chartType;
        }

        @Override // com.heytap.health.core.widget.charts.listener.SimpleChartGestureListener, com.github.mikephil.charting.listener.OnChartGestureListener
        public void onChartLongPressed(MotionEvent motionEvent) {
            Entry entryByTouchPoint;
            if (motionEvent == null || (entryByTouchPoint = this.b.getEntryByTouchPoint(motionEvent.getX(), motionEvent.getY())) == null) {
                return;
            }
            if (((int) entryByTouchPoint.getY()) == 0) {
                this.b.setHighlightPerTapEnabled(false);
                xe1.this.mMarkerShowState.setValue(Boolean.FALSE);
            } else {
                this.b.setHighlightPerTapEnabled(true);
                xe1.this.mMarkerShowState.setValue(Boolean.TRUE);
                super.onChartLongPressed(motionEvent);
            }
        }

        @Override // com.heytap.health.core.widget.charts.listener.SimpleChartGestureListener, com.github.mikephil.charting.listener.OnChartGestureListener
        public void onChartSingleTapped(MotionEvent motionEvent) {
            Intrinsics.checkNotNullParameter(motionEvent, "motionEvent");
            Entry entryByTouchPoint = this.b.getEntryByTouchPoint(motionEvent.getX(), motionEvent.getY());
            if (entryByTouchPoint == null) {
                return;
            }
            float fCeil = (float) Math.ceil(this.b.getLowestVisibleX());
            float fFloor = (float) Math.floor(this.b.getHighestVisibleX());
            f2b.c("BaseStatChart", "onChartSingleTapped entry:" + entryByTouchPoint + " ,low:" + fCeil + ", high:" + fFloor + ", xStart:" + this.b.getXStart());
            if (((int) entryByTouchPoint.getY()) == 0 || entryByTouchPoint.getX() > fFloor || entryByTouchPoint.getX() < fCeil) {
                this.b.highlightValue(null);
                xe1.this.mMarkerShowState.setValue(Boolean.FALSE);
            } else {
                Highlight highlight = new Highlight(entryByTouchPoint.getX(), entryByTouchPoint.getY(), 0);
                highlight.setDataIndex(0);
                this.b.highlightValue(highlight, false);
                xe1.this.mMarkerShowState.setValue(Boolean.TRUE);
            }
            this.b.setHighlightPerTapEnabled(false);
        }

        @Override // com.heytap.health.core.widget.charts.listener.SimpleChartGestureListener
        public void onScrollStateChanged(ChartScrollState state) {
            Intrinsics.checkNotNullParameter(state, "state");
            if (state == ChartScrollState.IDLE && !xe1.this.z().isEmpty()) {
                ChartTouchListener onTouchListener = this.b.getOnTouchListener();
                Intrinsics.checkNotNull(onTouchListener, "null cannot be cast to non-null type com.heytap.health.sunshine.ui.chart.HChartTouchListener");
                HChartTouchListener hChartTouchListener = (HChartTouchListener) onTouchListener;
                int i = a.$EnumSwitchMapping$0[this.c.ordinal()];
                int i2 = i != 1 ? i != 2 ? 7 : 31 : 12;
                int iCoerceIn = RangesKt.coerceIn(hChartTouchListener.getIndex(), 0, RangesKt.coerceAtLeast(xe1.this.z().size() - i2, 0));
                int iCoerceAtMost = RangesKt.coerceAtMost((i2 + iCoerceIn) - 1, CollectionsKt.getLastIndex(xe1.this.z()));
                long timestamp = xe1.this.z().get(iCoerceIn).getTimestamp();
                long timestamp2 = xe1.this.z().get(iCoerceAtMost).getTimestamp();
                hChartTouchListener.f(iCoerceIn);
                hChartTouchListener.g(iCoerceIn - this.b.getExtraXAxisSpace());
                xe1.this.mStatFragmentVM.K(new Pair<>(Long.valueOf(timestamp), Long.valueOf(timestamp2)));
                this.b.highlightValue(null);
                xe1.this.mMarkerShowState.setValue(Boolean.FALSE);
            }
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class d {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ChartType.values().length];
            try {
                iArr[ChartType.WEEK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ChartType.MONTH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ChartType.YEAR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public xe1(@NotNull BaseFragment fragment, @Nullable FamilyMoreDataDetailConfigBean familyMoreDataDetailConfigBean) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.fragment = fragment;
        this.familyConfig = familyMoreDataDetailConfigBean;
        Boolean bool = Boolean.TRUE;
        this.mDateStepPair = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(new Pair(bool, bool), null, 2, null);
        this.mMarkerShowState = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, null, 2, null);
        TimeStampedData timeStampedData = new TimeStampedData();
        timeStampedData.setTimestamp(System.currentTimeMillis());
        timeStampedData.setY(0.0f);
        timeStampedData.setHeartRateType(0);
        Unit unit = Unit.INSTANCE;
        this.mStampedDatas = CollectionsKt.mutableListOf(timeStampedData);
        FragmentActivity fragmentActivityRequireActivity = fragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        this.mViewModel = (SunshineStatChartVM) new ViewModelProvider(fragmentActivityRequireActivity).get(SunshineStatChartVM.class);
        this.mStatFragmentVM = (SunshineStatAnalyzeVM) new ViewModelProvider(fragment).get(SunshineStatAnalyzeVM.class);
    }

    public static final Unit F(xe1 xe1Var, COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment, LocalDate selectDate) {
        Intrinsics.checkNotNullParameter(selectDate, "selectDate");
        Pair<LocalDate, LocalDate> pairA = xtl.a.a(selectDate, z45.t(((TimeStampedData) CollectionsKt.first((List) xe1Var.mStampedDatas)).getTimestamp()), z45.t(((TimeStampedData) CollectionsKt.last((List) xe1Var.mStampedDatas)).getTimestamp()));
        ChartType chartTypeType = xe1Var.type();
        int[] iArr = d.$EnumSwitchMapping$0;
        int i = iArr[chartTypeType.ordinal()];
        LocalDate localDateWith = i != 1 ? i != 2 ? i != 3 ? selectDate : selectDate.with(TemporalAdjusters.lastDayOfYear()) : selectDate.with(TemporalAdjusters.lastDayOfMonth()) : pairA.getSecond();
        int i2 = iArr[xe1Var.type().ordinal()];
        if (i2 == 1) {
            selectDate = pairA.getFirst();
        } else if (i2 == 2) {
            selectDate = z45.o(selectDate);
        } else if (i2 == 3) {
            selectDate = selectDate.with(TemporalAdjusters.firstDayOfYear());
        }
        xe1Var.x().highlightValue((Highlight) null, true);
        SunshineStatAnalyzeVM sunshineStatAnalyzeVM = xe1Var.mStatFragmentVM;
        Intrinsics.checkNotNull(selectDate);
        Long lValueOf = Long.valueOf(z45.n(selectDate));
        Intrinsics.checkNotNull(localDateWith);
        sunshineStatAnalyzeVM.K(new Pair<>(lValueOf, Long.valueOf(z45.n(localDateWith))));
        cOUIBottomSheetDialogFragment.dismiss();
        return Unit.INSTANCE;
    }

    public static final Unit k(xe1 xe1Var, MutableState mutableState, int i, Composer composer, int i2) {
        xe1Var.j(mutableState, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final Unit l(xe1 xe1Var, MutableState mutableState, int i, Composer composer, int i2) {
        xe1Var.j(mutableState, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final Unit m(xe1 xe1Var, int i, Composer composer, int i2) {
        xe1Var.n(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final BaseChart p(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        BaseChart baseChart = new BaseChart(ctx);
        baseChart.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        return baseChart;
    }

    public static final Unit q(xe1 xe1Var, Context context, List list, ChartType chartType, BaseChart chart) {
        Intrinsics.checkNotNullParameter(chart, "chart");
        xe1Var.D(chart);
        chart.setYAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.se1
            @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
            public final String getAxisLabel(int i, double d2) {
                return xe1.r(i, d2);
            }
        });
        chart.setDrawZeroGridLine(true);
        chart.getXAxis().setLabelCount(7);
        DashPathEffect dashPathEffect = new DashPathEffect(new float[]{UIUtil.dip(context, 3.67f), UIUtil.dip(context, 3.67f)}, 0.0f);
        XAxis xAxis = chart.getXAxis();
        xAxis.setDrawAxisLine(true);
        xAxis.setAxisLineColor(context.getColor(com.heytap.health.base.R$color.lib_base_color_nx_transparence));
        xAxis.setGranularity(1.0f);
        xAxis.setYOffset(8.0f);
        xAxis.setDrawGridLines(true);
        xAxis.setGridDashedLine(dashPathEffect);
        xAxis.setGridLineWidth(0.6f);
        xAxis.setGridColor(ml0.o(context) ? context.getColor(com.heytap.health.lib_chart.R$color.lib_core_charts_grid_line_night) : context.getColor(com.heytap.health.lib_chart.R$color.lib_core_charts_grid_line));
        if (chart.getRendererXAxis() instanceof HealthXAxisRenderer) {
            XAxisRenderer rendererXAxis = chart.getRendererXAxis();
            Intrinsics.checkNotNull(rendererXAxis, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.renderer.HealthXAxisRenderer");
            ((HealthXAxisRenderer) rendererXAxis).setForceGranularity(true);
            float fA = oth.a(context, 294.0f);
            XAxisRenderer rendererXAxis2 = chart.getRendererXAxis();
            Intrinsics.checkNotNull(rendererXAxis2, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.renderer.HealthXAxisRenderer");
            ((HealthXAxisRenderer) rendererXAxis2).setGridLinePos(new float[]{0.3f, fA});
            XAxisRenderer rendererXAxis3 = chart.getRendererXAxis();
            Intrinsics.checkNotNull(rendererXAxis3, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.renderer.HealthXAxisRenderer");
            ((HealthXAxisRenderer) rendererXAxis3).enableFormatXLabelFromLowX();
        }
        YAxis axisRight = chart.getAxisRight();
        axisRight.setAxisMaximum(100.0f);
        axisRight.setXOffset(17.0f);
        axisRight.setDrawGridLines(true);
        axisRight.setGridDashedLine(dashPathEffect);
        axisRight.setGridLineWidth(0.6f);
        axisRight.setGridColor(ml0.o(context) ? context.getColor(com.heytap.health.lib_chart.R$color.lib_core_charts_grid_line_night) : context.getColor(com.heytap.health.lib_chart.R$color.lib_core_charts_grid_line));
        chart.setChartType(1);
        chart.setIfIntercept(true);
        chart.setGridLinePos(new float[]{0.0f, oth.e(context) - UIUtil.dip(context, 67.0f)});
        BaseChart.f(chart, list, 0.0f, 2, null);
        chart.setOnChartValueSelectedListener(xe1Var.new a());
        chart.setOnChartGestureListener(xe1Var.new b(chart, chartType));
        xe1Var.a(chart);
        return Unit.INSTANCE;
    }

    public static final String r(int i, double d2) {
        return c3d.h((int) d2);
    }

    public static final Unit s(xe1 xe1Var, List list, ChartType chartType, int i, Composer composer, int i2) {
        xe1Var.o(list, chartType, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    @NotNull
    /* renamed from: A, reason: from getter */
    public final SunshineStatChartVM getMViewModel() {
        return this.mViewModel;
    }

    public void B(boolean left) {
        ChartTouchListener onTouchListener = x().getOnTouchListener();
        if (onTouchListener instanceof HChartTouchListener) {
            ((HChartTouchListener) onTouchListener).scrollToNextPage(left);
        }
    }

    public final void C(boolean z) {
        this.initedTime = z;
    }

    public final void D(@NotNull BaseChart baseChart) {
        Intrinsics.checkNotNullParameter(baseChart, "<set-?>");
        this.mChart = baseChart;
    }

    public final void E() {
        LinkedHashMap linkedHashMap;
        List<SunshineStat> value = this.mViewModel.A().getValue();
        List<SunshineStat> list = value;
        if (list == null || list.isEmpty()) {
            List<TimeStampedData> list2 = this.mStampedDatas;
            linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list2, 10)), 16));
            for (TimeStampedData timeStampedData : list2) {
                LocalDate localDateT = z45.t(timeStampedData.getTimestamp());
                float f = 0.0f;
                if (timeStampedData.getY() > 0.0f) {
                    f = 1.0f;
                }
                Pair pair = TuplesKt.to(localDateT, Float.valueOf(f));
                linkedHashMap.put(pair.getFirst(), pair.getSecond());
            }
        } else {
            List<SunshineStat> list3 = value;
            linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list3, 10)), 16));
            Iterator<T> it = list3.iterator();
            while (it.hasNext()) {
                Pair pair2 = TuplesKt.to(z45.t(h55.a(((SunshineStat) it.next()).getDate())), Float.valueOf(r1.getTotalDuration() / RangesKt.coerceAtLeast(r1.getTargetDuration(), 1.0f)));
                linkedHashMap.put(pair2.getFirst(), pair2.getSecond());
            }
        }
        LinkedHashMap linkedHashMap2 = linkedHashMap;
        final COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment = new COUIBottomSheetDialogFragment();
        TimeStampedData timeStampedData2 = (TimeStampedData) CollectionsKt.firstOrNull((List) this.mStampedDatas);
        if (timeStampedData2 == null) {
            return;
        }
        long timestamp = timeStampedData2.getTimestamp();
        Pair<Long, Long> value2 = this.mStatFragmentVM.H().getValue();
        if (value2 != null) {
            cOUIBottomSheetDialogFragment.setMainPanelFragment(new SunshineCalendarPanelFragment(z45.t(Math.max(value2.getFirst().longValue(), timestamp)), Long.valueOf(timestamp), linkedHashMap2, w0h.e(com.heytap.health.sunshine.R$color.health_sunshine_FF266BF5), new Function1() { // from class: com.oplus.aiunit.vision.ee1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return xe1.F(this.i, cOUIBottomSheetDialogFragment, (LocalDate) obj);
                }
            }));
            cOUIBottomSheetDialogFragment.show(this.fragment.getChildFragmentManager(), type().name());
        }
    }

    public final float G(long time, @NotNull BaseChart chart) {
        Intrinsics.checkNotNullParameter(chart, "chart");
        return (float) (((time / chart.getXAxisTimeUnit().getUnit()) - chart.getXStart()) - chart.getExtraXAxisSpace());
    }

    public final float H(long time) {
        if (this.mStampedDatas.isEmpty()) {
            return 0.0f;
        }
        int size = this.mStampedDatas.size();
        for (int i = 0; i < size; i++) {
            if (time <= this.mStampedDatas.get(i).getTimestamp()) {
                return i - x().getExtraXAxisSpace();
            }
        }
        return 0.0f;
    }

    public final void I(long startTime, long endTime) {
        TimeStampedData timeStampedData = (TimeStampedData) CollectionsKt.firstOrNull((List) this.mStampedDatas);
        LocalDate localDateT = timeStampedData != null ? z45.t(timeStampedData.getTimestamp()) : null;
        TimeStampedData timeStampedData2 = (TimeStampedData) CollectionsKt.lastOrNull((List) this.mStampedDatas);
        LocalDate localDateT2 = timeStampedData2 != null ? z45.t(timeStampedData2.getTimestamp()) : null;
        boolean z = false;
        boolean z2 = localDateT != null && z45.t(startTime).compareTo((ChronoLocalDate) localDateT) > 0;
        if (localDateT2 != null && z45.t(endTime).compareTo((ChronoLocalDate) localDateT2) < 0) {
            z = true;
        }
        this.mDateStepPair.setValue(new Pair<>(Boolean.valueOf(z2), Boolean.valueOf(z)));
        ChartTouchListener onTouchListener = x().getOnTouchListener();
        HChartTouchListener hChartTouchListener = onTouchListener instanceof HChartTouchListener ? (HChartTouchListener) onTouchListener : null;
        if (hChartTouchListener != null) {
            hChartTouchListener.e(z2);
            hChartTouchListener.d(z);
        }
    }

    public final void J(long startTime, long endTime) {
        Float fValueOf;
        List<TimeStampedData> list = this.mStampedDatas;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            long timestamp = ((TimeStampedData) obj).getTimestamp();
            if (startTime <= timestamp && timestamp <= endTime) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            float y = ((TimeStampedData) it.next()).getY();
            while (it.hasNext()) {
                y = Math.max(y, ((TimeStampedData) it.next()).getY());
            }
            fValueOf = Float.valueOf(y);
        } else {
            fValueOf = null;
        }
        float fFloatValue = fValueOf != null ? fValueOf.floatValue() : 20.0f;
        float f = fFloatValue > 0.0f ? fFloatValue % 10.0f == 0.0f ? fFloatValue : 10.0f * ((((int) fFloatValue) / 10) + 1) : 20.0f;
        x().setYAxisRightValues(new float[]{0.0f, f / 2, f});
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public final void j(final MutableState<Boolean> mutableState, Composer composer, final int i) {
        int i2;
        int iPushStyle;
        Composer composer2;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Function2<? super Composer, ? super Integer, Unit> function2;
        Composer composerStartRestartGroup = composer.startRestartGroup(754494642);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(mutableState) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(this) ? 32 : 16;
        }
        if ((i2 & 19) == 18 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(754494642, i2, -1, "com.heytap.health.sunshine.ui.chart.BaseStatChart.AvgStress (BaseStatChart.kt:103)");
            }
            if (composerStartRestartGroup.rememberedValue() == Composer.INSTANCE.getEmpty()) {
                composerStartRestartGroup.updateRememberedValue(mutableState);
            }
            if (mutableState.getValue().booleanValue()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    function2 = new Function2() { // from class: com.oplus.aiunit.vision.oe1
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return xe1.l(this.i, mutableState, i, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    };
                    scopeUpdateScopeEndRestartGroup.updateScope(function2);
                }
                return;
            }
            String strStringResource = StringResources_androidKt.stringResource(com.heytap.health.sunshine.R$string.health_sunshine_avg_comprehensive_status_day, composerStartRestartGroup, 0);
            AnalyzeData analyzeData = (AnalyzeData) LiveDataAdapterKt.observeAsState(this.mStatFragmentVM.G(), composerStartRestartGroup, 0).getValue();
            int avgDuration = analyzeData != null ? analyzeData.getAvgDuration() : Integer.MIN_VALUE;
            int i3 = avgDuration / 60;
            int i4 = avgDuration % 60;
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            Modifier.Companion companion = Modifier.INSTANCE;
            Arrangement arrangement = Arrangement.INSTANCE;
            Arrangement.Vertical top = arrangement.getTop();
            Alignment.Companion companion2 = Alignment.INSTANCE;
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(top, companion2.getStart(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion3.getConstructor();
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
            int i5 = avgDuration;
            TextKt.m1514Text4IGK_g(strStringResource, (Modifier) null, ColorResources_androidKt.colorResource(com.heytap.health.base.R$color.lib_base_8A000000, composerStartRestartGroup, 0), TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, ConfigPackage.FRAME_SIZE_4, 0, 131058);
            Alignment.Vertical bottom = companion2.getBottom();
            composerStartRestartGroup.startReplaceableGroup(693286680);
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(arrangement.getStart(), bottom, composerStartRestartGroup, 48);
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
            if (i5 == Integer.MIN_VALUE) {
                composerStartRestartGroup.startReplaceGroup(-932137389);
                composer2 = composerStartRestartGroup;
                TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(com.heytap.health.health_base.R$string.health_base_no_data, composerStartRestartGroup, 0), (Modifier) null, ColorResources_androidKt.colorResource(com.heytap.health.health_base.R$color.health_base_black_90alpha, composerStartRestartGroup, 0), TextUnitKt.getSp(20), (FontStyle) null, FontWeight.INSTANCE.getW500(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 199680, 0, 131026);
                composer2.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(-931700072);
                composerStartRestartGroup.startReplaceGroup(-999884377);
                AnnotatedString.Builder builder = new AnnotatedString.Builder(0, 1, null);
                if (i3 > 0) {
                    composerStartRestartGroup.startReplaceGroup(539141791);
                    int i6 = com.heytap.health.health_base.R$color.health_base_black_90alpha;
                    iPushStyle = builder.pushStyle(new SpanStyle(ColorResources_androidKt.colorResource(i6, composerStartRestartGroup, 0), TextUnitKt.getSp(34), FontWeight.INSTANCE.getW500(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 65528, (DefaultConstructorMarker) null));
                    try {
                        builder.append(c3d.h(i3));
                        Unit unit = Unit.INSTANCE;
                        builder.pop(iPushStyle);
                        iPushStyle = builder.pushStyle(new SpanStyle(ColorResources_androidKt.colorResource(i6, composerStartRestartGroup, 0), TextUnitKt.getSp(14), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 65532, (DefaultConstructorMarker) null));
                        try {
                            builder.append(StringResources_androidKt.stringResource(com.heytap.health.sunshine.R$string.health_sunshine_hour, composerStartRestartGroup, 0));
                        } finally {
                        }
                    } finally {
                    }
                } else {
                    composerStartRestartGroup.startReplaceGroup(533289766);
                }
                composerStartRestartGroup.endReplaceGroup();
                int i7 = com.heytap.health.health_base.R$color.health_base_black_90alpha;
                iPushStyle = builder.pushStyle(new SpanStyle(ColorResources_androidKt.colorResource(i7, composerStartRestartGroup, 0), TextUnitKt.getSp(34), FontWeight.INSTANCE.getW500(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 65528, (DefaultConstructorMarker) null));
                try {
                    builder.append(c3d.h(i4));
                    Unit unit2 = Unit.INSTANCE;
                    builder.pop(iPushStyle);
                    composerStartRestartGroup.startReplaceGroup(-999839980);
                    iPushStyle = builder.pushStyle(new SpanStyle(ColorResources_androidKt.colorResource(i7, composerStartRestartGroup, 0), TextUnitKt.getSp(14), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 65532, (DefaultConstructorMarker) null));
                    try {
                        builder.append(StringResources_androidKt.stringResource(com.heytap.health.sunshine.R$string.health_sunshine_minute, composerStartRestartGroup, 0));
                        builder.pop(iPushStyle);
                        composerStartRestartGroup.endReplaceGroup();
                        AnnotatedString annotatedString = builder.toAnnotatedString();
                        composerStartRestartGroup.endReplaceGroup();
                        TextKt.m1515TextIbK3jfQ(annotatedString, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, null, composerStartRestartGroup, 0, 0, 262142);
                        composer2 = composerStartRestartGroup;
                        composer2.endReplaceGroup();
                    } finally {
                    }
                } finally {
                }
            }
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
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            function2 = new Function2() { // from class: com.oplus.aiunit.vision.qe1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return xe1.k(this.i, mutableState, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            };
            scopeUpdateScopeEndRestartGroup.updateScope(function2);
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public final void n(@Nullable Composer composer, final int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-920712262);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(this) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-920712262, i2, -1, "com.heytap.health.sunshine.ui.chart.BaseStatChart.ChartView (BaseStatChart.kt:88)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            float f = 16;
            Modifier modifierM557paddingqDBjuR0 = PaddingKt.m557paddingqDBjuR0(dv0.c(BackgroundKt.m202backgroundbw27NRU$default(companion, ColorResources_androidKt.colorResource(com.heytap.health.base.R$color.lib_base_card_white_bg, composerStartRestartGroup, 0), null, 2, null)), Dp.m4370constructorimpl(f), Dp.m4370constructorimpl(10), Dp.m4370constructorimpl(f), Dp.m4370constructorimpl(18));
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            Arrangement.Vertical top = Arrangement.INSTANCE.getTop();
            Alignment.Companion companion2 = Alignment.INSTANCE;
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(top, companion2.getStart(), composerStartRestartGroup, 0);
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
            composerStartRestartGroup.startReplaceableGroup(733328855);
            MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(companion2.getTopStart(), false, composerStartRestartGroup, 0);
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
            j(this.mMarkerShowState, composerStartRestartGroup, (i2 << 3) & 112);
            o(this.mStampedDatas, type(), composerStartRestartGroup, (i2 << 6) & 896);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.ge1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return xe1.m(this.i, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public final void o(final List<TimeStampedData> list, final ChartType chartType, Composer composer, final int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(1393097837);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(list) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(chartType.ordinal()) ? 32 : 16;
        }
        if ((i & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(this) ? 256 : 128;
        }
        if ((i2 & 147) == 146 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1393097837, i2, -1, "com.heytap.health.sunshine.ui.chart.BaseStatChart.LineChartAndroidView (BaseStatChart.kt:189)");
            }
            final Context context = (Context) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalContext());
            Modifier modifierM589height3ABfNKs = SizeKt.m589height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m4370constructorimpl(FitnessProto$FitnessCmdId.CMD_MCU_SETTINGS_COMMON_DATA_VALUE));
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion = Composer.INSTANCE;
            if (objRememberedValue == companion.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.oplus.aiunit.vision.ie1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return xe1.p((Context) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            Function1 function1 = (Function1) objRememberedValue;
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(this) | composerStartRestartGroup.changedInstance(context) | composerStartRestartGroup.changedInstance(list) | ((i2 & 112) == 32);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue2 == companion.getEmpty()) {
                objRememberedValue2 = new Function1() { // from class: com.oplus.aiunit.vision.ke1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return xe1.q(this.i, context, list, chartType, (BaseChart) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            AndroidView_androidKt.AndroidView(function1, modifierM589height3ABfNKs, (Function1) objRememberedValue2, composerStartRestartGroup, 54, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.me1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return xe1.s(this.i, list, chartType, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @NotNull
    public final List<TimeStampedData> v(@NotNull List<SunshineStat> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        ArrayList arrayList = new ArrayList();
        Context contextRequireContext = this.fragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        for (SunshineStat sunshineStat : list) {
            TimeStampedData timeStampedData = new TimeStampedData(h55.a(sunshineStat.getDate()), sunshineStat.getTotalDuration());
            timeStampedData.setHeartRateType(sunshineStat.getSunshineType());
            if (type() == ChartType.YEAR || sunshineStat.getTotalDuration() >= sunshineStat.getTargetDuration()) {
                timeStampedData.setGradientColor(new HealthGradientColor(ContextCompat.getColor(contextRequireContext, com.heytap.health.sunshine.R$color.health_sunshine_chart_bar_bottom), ContextCompat.getColor(contextRequireContext, com.heytap.health.sunshine.R$color.health_sunshine_chart_bar_top)));
            } else {
                timeStampedData.setGradientColor(new HealthGradientColor(ContextCompat.getColor(contextRequireContext, com.heytap.health.sunshine.R$color.health_sunshine_chart_bar_bottom_not_reach), ContextCompat.getColor(contextRequireContext, com.heytap.health.sunshine.R$color.health_sunshine_chart_bar_top_not_reach)));
            }
            arrayList.add(timeStampedData);
        }
        return arrayList;
    }

    /* renamed from: w, reason: from getter */
    public final boolean getInitedTime() {
        return this.initedTime;
    }

    @NotNull
    public final BaseChart x() {
        BaseChart baseChart = this.mChart;
        if (baseChart != null) {
            return baseChart;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mChart");
        return null;
    }

    @NotNull
    public final MutableState<Pair<Boolean, Boolean>> y() {
        return this.mDateStepPair;
    }

    @NotNull
    public final List<TimeStampedData> z() {
        return this.mStampedDatas;
    }
}
