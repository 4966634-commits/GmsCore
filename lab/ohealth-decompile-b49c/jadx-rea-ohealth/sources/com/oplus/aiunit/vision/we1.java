package com.oplus.aiunit.vision;

import android.content.Context;
import android.view.MotionEvent;
import android.view.ViewGroup;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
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
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.runtime.livedata.LiveDataAdapterKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.res.ColorResources_androidKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.viewinterop.AndroidView_androidKt;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.coui.appcompat.panel.COUIBottomSheetDialogFragment;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.highlight.Highlight;
import com.github.mikephil.charting.listener.ChartTouchListener;
import com.github.mikephil.charting.listener.OnChartValueSelectedListener;
import com.github.mikephil.charting.renderer.DataRenderer;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengine.model.physicalMental.PhysicalMentalStat;
import com.heytap.health.base.base.BaseFragment;
import com.heytap.health.core.widget.charts.data.ChartScrollState;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import com.heytap.health.core.widget.charts.formatter.AxisValueFormatter;
import com.heytap.health.core.widget.charts.listener.SimpleChartGestureListener;
import com.heytap.health.core.widget.charts.utils.UIUtil;
import com.heytap.health.hrv.constant.HrvConstant;
import com.heytap.health.hrv.constant.HrvStatusType;
import com.heytap.health.hrv.ui.chart.BaseChart;
import com.heytap.health.hrv.ui.chart.HChartTouchListener;
import com.heytap.health.hrv.ui.item.CalendarPanelFragment;
import com.heytap.health.hrv.util.ChartType;
import com.heytap.health.hrv.viewmodel.StressStatAnalyzeVM;
import com.heytap.health.hrv.viewmodel.StressStatChartVM;
import com.heytap.health.watch.watchface.proto.Proto;
import com.oplus.aiunit.vision.gm8;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.temporal.TemporalAdjuster;
import java.time.temporal.TemporalAdjusters;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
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
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b'\u0018\u0000 N2\u00020\u0001:\u0001+B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\u0007\u0010\bJ%\u0010\u000e\u001a\u00020\u00062\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\r\u001a\u00020\fH\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u0017\u0010\bJ!\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\n0\u00182\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u001d\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\u0014¢\u0006\u0004\b\u001e\u0010\u001fJ\u001d\u0010!\u001a\u00020\u00102\u0006\u0010 \u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b!\u0010\"J\u0015\u0010#\u001a\u00020\u00102\u0006\u0010 \u001a\u00020\u0014¢\u0006\u0004\b#\u0010$J\u0017\u0010'\u001a\u00020\u00062\u0006\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\u0006H\u0004¢\u0006\u0004\b)\u0010*R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\"\u00103\u001a\u00020\u00128\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R,\u0010:\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020%05048\u0004X\u0084\u0004¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R\u001a\u0010<\u001a\b\u0012\u0004\u0012\u00020%048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u00107R(\u0010C\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR\u0017\u0010I\u001a\u00020D8\u0006¢\u0006\f\n\u0004\bE\u0010F\u001a\u0004\bG\u0010HR\u0014\u0010M\u001a\u00020J8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010L¨\u0006O"}, d2 = {"Lcom/oplus/aiunit/vision/we1;", "Lcom/oplus/aiunit/vision/xw9;", "Lcom/heytap/health/base/base/BaseFragment;", "fragment", "<init>", "(Lcom/heytap/health/base/base/BaseFragment;)V", "", CmcdData.STREAM_TYPE_LIVE, "(Landroidx/compose/runtime/Composer;I)V", "", "Lcom/heytap/health/core/widget/charts/data/TimeStampedData;", "list", "Lcom/heytap/health/hrv/util/ChartType;", "chartType", CmcdData.STREAMING_FORMAT_SS, "(Ljava/util/List;Lcom/heytap/health/hrv/util/ChartType;Landroidx/compose/runtime/Composer;I)V", "", "x", "Lcom/heytap/health/hrv/ui/chart/BaseChart;", "chart", "", "M", "(FLcom/heytap/health/hrv/ui/chart/BaseChart;)J", "n", "", "Lcom/heytap/databaseengine/model/physicalMental/PhysicalMentalStat;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "(Ljava/util/List;)Ljava/util/List;", "startTime", "endTime", "L", "(JJ)V", "time", "J", "(JLcom/heytap/health/hrv/ui/chart/BaseChart;)F", "K", "(J)F", "", TtmlNode.LEFT, UserInfo.SEX_FEMALE, "(Z)V", "H", "()V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/health/base/base/BaseFragment;", "b", "Lcom/heytap/health/hrv/ui/chart/BaseChart;", "B", "()Lcom/heytap/health/hrv/ui/chart/BaseChart;", "G", "(Lcom/heytap/health/hrv/ui/chart/BaseChart;)V", "mChart", "Landroidx/compose/runtime/MutableState;", "Lkotlin/Pair;", "c", "Landroidx/compose/runtime/MutableState;", "C", "()Landroidx/compose/runtime/MutableState;", "mDateStepPair", "d", "mMarkerShowState", "e", "Ljava/util/List;", "D", "()Ljava/util/List;", "setMStampedDatas", "(Ljava/util/List;)V", "mStampedDatas", "Lcom/heytap/health/hrv/viewmodel/StressStatChartVM;", "f", "Lcom/heytap/health/hrv/viewmodel/StressStatChartVM;", ExifInterface.LONGITUDE_EAST, "()Lcom/heytap/health/hrv/viewmodel/StressStatChartVM;", "mViewModel", "Lcom/heytap/health/hrv/viewmodel/StressStatAnalyzeVM;", "g", "Lcom/heytap/health/hrv/viewmodel/StressStatAnalyzeVM;", "mStatFragmentVM", CmcdData.STREAMING_FORMAT_HLS, "hrv_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBaseStatChart.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseStatChart.kt\ncom/heytap/health/hrv/ui/chart/BaseStatChart\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 8 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 9 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,366:1\n154#2:367\n154#2:417\n74#3,6:368\n80#3:402\n84#3:413\n78#4,11:374\n91#4:412\n456#5,8:385\n464#5,3:399\n467#5,3:409\n3737#6,6:393\n1225#7,6:403\n1225#7,6:418\n1225#7,6:424\n1869#8,2:414\n77#9:416\n*S KotlinDebug\n*F\n+ 1 BaseStatChart.kt\ncom/heytap/health/hrv/ui/chart/BaseStatChart\n*L\n97#1:367\n147#1:417\n92#1:368,6\n92#1:402\n92#1:413\n92#1:374,11\n92#1:412\n92#1:385,8\n92#1:399,3\n92#1:409,3\n92#1:393,6\n100#1:403,6\n148#1:418,6\n156#1:424,6\n128#1:414,2\n144#1:416\n*E\n"})
/* loaded from: classes10.dex */
public abstract class we1 implements xw9 {
    public static final int i = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final BaseFragment fragment;

    /* renamed from: b, reason: from kotlin metadata */
    public BaseChart mChart;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final MutableState<Pair<Boolean, Boolean>> mDateStepPair;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final MutableState<Boolean> mMarkerShowState;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public List<TimeStampedData> mStampedDatas;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final StressStatChartVM mViewModel;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final StressStatAnalyzeVM mStatFragmentVM;

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"com/oplus/aiunit/vision/we1$b", "Lcom/github/mikephil/charting/listener/OnChartValueSelectedListener;", "Lcom/github/mikephil/charting/data/Entry;", "e", "Lcom/github/mikephil/charting/highlight/Highlight;", CmcdData.STREAMING_FORMAT_HLS, "", "onValueSelected", "(Lcom/github/mikephil/charting/data/Entry;Lcom/github/mikephil/charting/highlight/Highlight;)V", "onNothingSelected", "()V", "hrv_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b implements OnChartValueSelectedListener {
        public b() {
        }

        @Override // com.github.mikephil.charting.listener.OnChartValueSelectedListener
        public void onNothingSelected() {
            we1.this.mMarkerShowState.setValue(Boolean.FALSE);
        }

        @Override // com.github.mikephil.charting.listener.OnChartValueSelectedListener
        public void onValueSelected(Entry e, Highlight h) {
            Intrinsics.checkNotNullParameter(e, "e");
            Intrinsics.checkNotNullParameter(h, "h");
            we1.this.mMarkerShowState.setValue(Boolean.TRUE);
        }
    }

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000b\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\u000b\u0010\n¨\u0006\f"}, d2 = {"com/oplus/aiunit/vision/we1$c", "Lcom/heytap/health/core/widget/charts/listener/SimpleChartGestureListener;", "Lcom/heytap/health/core/widget/charts/data/ChartScrollState;", "state", "", "onScrollStateChanged", "(Lcom/heytap/health/core/widget/charts/data/ChartScrollState;)V", "Landroid/view/MotionEvent;", "motionEvent", "onChartSingleTapped", "(Landroid/view/MotionEvent;)V", "onChartLongPressed", "hrv_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nBaseStatChart.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseStatChart.kt\ncom/heytap/health/hrv/ui/chart/BaseStatChart$LineChartAndroidView$2$1$3\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,366:1\n1#2:367\n*E\n"})
    public static final class c extends SimpleChartGestureListener {
        public final /* synthetic */ BaseChart a;
        public final /* synthetic */ ChartType b;
        public final /* synthetic */ we1 c;
        public final /* synthetic */ List<TimeStampedData> d;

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

        public c(BaseChart baseChart, ChartType chartType, we1 we1Var, List<TimeStampedData> list) {
            this.a = baseChart;
            this.b = chartType;
            this.c = we1Var;
            this.d = list;
        }

        @Override // com.heytap.health.core.widget.charts.listener.SimpleChartGestureListener, com.github.mikephil.charting.listener.OnChartGestureListener
        public void onChartLongPressed(MotionEvent motionEvent) {
            Entry entryByTouchPoint;
            if (motionEvent == null || (entryByTouchPoint = this.a.getEntryByTouchPoint(motionEvent.getX(), motionEvent.getY())) == null) {
                return;
            }
            if (((int) entryByTouchPoint.getY()) == 0) {
                this.a.setHighlightPerTapEnabled(false);
                this.c.mMarkerShowState.setValue(Boolean.FALSE);
            } else {
                this.a.setHighlightPerTapEnabled(true);
                this.c.mMarkerShowState.setValue(Boolean.TRUE);
                super.onChartLongPressed(motionEvent);
            }
        }

        @Override // com.heytap.health.core.widget.charts.listener.SimpleChartGestureListener, com.github.mikephil.charting.listener.OnChartGestureListener
        public void onChartSingleTapped(MotionEvent motionEvent) {
            Intrinsics.checkNotNullParameter(motionEvent, "motionEvent");
            Entry entryByTouchPoint = this.a.getEntryByTouchPoint(motionEvent.getX(), motionEvent.getY());
            if (entryByTouchPoint == null) {
                return;
            }
            float fCeil = (float) Math.ceil(this.a.getLowestVisibleX());
            float fFloor = (float) Math.floor(this.a.getHighestVisibleX());
            f2b.c("BaseStatChart", "onChartSingleTapped entry:" + entryByTouchPoint + " ,low:" + fCeil + ", high:" + fFloor + ", xStart:" + this.a.getXStart());
            if (((int) entryByTouchPoint.getY()) == 0 || entryByTouchPoint.getX() > fFloor || entryByTouchPoint.getX() < fCeil) {
                this.a.highlightValue(null);
                this.c.mMarkerShowState.setValue(Boolean.FALSE);
            } else {
                Highlight highlight = new Highlight(entryByTouchPoint.getX(), entryByTouchPoint.getY(), 0);
                highlight.setDataIndex(0);
                this.a.highlightValue(highlight, false);
                this.c.mMarkerShowState.setValue(Boolean.TRUE);
            }
            this.a.setHighlightPerTapEnabled(false);
        }

        @Override // com.heytap.health.core.widget.charts.listener.SimpleChartGestureListener
        public void onScrollStateChanged(ChartScrollState state) {
            long timestamp;
            long jM;
            Intrinsics.checkNotNullParameter(state, "state");
            if (state != ChartScrollState.IDLE) {
                return;
            }
            ChartTouchListener onTouchListener = this.a.getOnTouchListener();
            Intrinsics.checkNotNull(onTouchListener, "null cannot be cast to non-null type com.heytap.health.hrv.ui.chart.HChartTouchListener");
            HChartTouchListener hChartTouchListener = (HChartTouchListener) onTouchListener;
            List<TimeStampedData> list = this.d;
            float lowX = hChartTouchListener.getLowX() >= 0.0f ? hChartTouchListener.getLowX() : 0.0f;
            int size = hChartTouchListener.getIndex() < 0 ? 0 : hChartTouchListener.getIndex() >= list.size() ? list.size() - 12 : hChartTouchListener.getIndex();
            int i = a.$EnumSwitchMapping$0[this.b.ordinal()];
            if (i == 1) {
                long timestamp2 = this.c.D().get(size).getTimestamp();
                timestamp = this.c.D().get(Math.min(size + 11, this.c.D().size() - 1)).getTimestamp();
                jM = timestamp2;
            } else if (i != 2) {
                jM = this.c.M(this.a.getExtraXAxisSpace() + lowX, this.a);
                timestamp = this.c.M(lowX + this.a.getExtraXAxisSpace() + 6, this.a);
            } else {
                jM = this.c.M(this.a.getExtraXAxisSpace() + lowX, this.a);
                timestamp = this.c.M(lowX + this.a.getExtraXAxisSpace() + 30, this.a);
            }
            long jMax = Math.max(jM, ((TimeStampedData) CollectionsKt.first((List) this.c.D())).getTimestamp());
            long jMin = Math.min(timestamp, ((TimeStampedData) CollectionsKt.last((List) this.c.D())).getTimestamp());
            if (this.b == ChartType.WEEK) {
                jMax = Math.min(jMax, ((TimeStampedData) CollectionsKt.last((List) this.c.D())).getTimestamp() - 518400000);
            }
            if (this.b == ChartType.MONTH) {
                LocalDate localDateMinusDays = z45.t(((TimeStampedData) CollectionsKt.last((List) this.c.D())).getTimestamp()).minusDays(30L);
                Intrinsics.checkNotNullExpressionValue(localDateMinusDays, "minusDays(...)");
                jMax = Math.min(jMax, z45.x(localDateMinusDays));
            }
            this.c.mStatFragmentVM.H(new Pair<>(Long.valueOf(jMax), Long.valueOf(jMin)));
            this.a.highlightValue(null);
            this.c.mMarkerShowState.setValue(Boolean.FALSE);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class d {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ChartType.values().length];
            try {
                iArr[ChartType.DAY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ChartType.WEEK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ChartType.MONTH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ChartType.YEAR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public we1(@NotNull BaseFragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.fragment = fragment;
        Boolean bool = Boolean.TRUE;
        this.mDateStepPair = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(new Pair(bool, bool), null, 2, null);
        this.mMarkerShowState = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, null, 2, null);
        TimeStampedData timeStampedData = new TimeStampedData();
        timeStampedData.setTimestamp(System.currentTimeMillis());
        timeStampedData.setY(0.0f);
        timeStampedData.setHeartRateType(HrvStatusType.DEFAULT.getType());
        Unit unit = Unit.INSTANCE;
        this.mStampedDatas = CollectionsKt.mutableListOf(timeStampedData);
        FragmentActivity fragmentActivityRequireActivity = fragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        this.mViewModel = (StressStatChartVM) new ViewModelProvider(fragmentActivityRequireActivity).get(StressStatChartVM.class);
        this.mStatFragmentVM = (StressStatAnalyzeVM) new ViewModelProvider(fragment).get(StressStatAnalyzeVM.class);
    }

    public static final Unit I(we1 we1Var, COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment, LocalDate selectDate) {
        Intrinsics.checkNotNullParameter(selectDate, "selectDate");
        ChartType chartTypeType = we1Var.type();
        int[] iArr = d.$EnumSwitchMapping$0;
        int i2 = iArr[chartTypeType.ordinal()];
        LocalDate localDateWith = i2 != 2 ? i2 != 3 ? i2 != 4 ? selectDate.with((TemporalAdjuster) DayOfWeek.SUNDAY) : selectDate.with(TemporalAdjusters.lastDayOfYear()) : selectDate.plusDays(31L) : selectDate.with((TemporalAdjuster) DayOfWeek.SUNDAY);
        int i3 = iArr[we1Var.type().ordinal()];
        LocalDate localDateMinusWeeks = i3 != 2 ? i3 != 3 ? i3 != 4 ? localDateWith.minusWeeks(1L) : selectDate.with(TemporalAdjusters.firstDayOfYear()) : z45.o(selectDate) : localDateWith.with((TemporalAdjuster) DayOfWeek.MONDAY);
        we1Var.B().highlightValue((Highlight) null, true);
        StressStatAnalyzeVM stressStatAnalyzeVM = we1Var.mStatFragmentVM;
        gm8.Companion companion = gm8.INSTANCE;
        Intrinsics.checkNotNull(localDateMinusWeeks);
        Long lValueOf = Long.valueOf(companion.k(localDateMinusWeeks));
        Intrinsics.checkNotNull(localDateWith);
        stressStatAnalyzeVM.H(new Pair<>(lValueOf, Long.valueOf(companion.k(localDateWith))));
        cOUIBottomSheetDialogFragment.dismiss();
        return Unit.INSTANCE;
    }

    public static final Unit m(we1 we1Var, int i2, Composer composer, int i3) {
        we1Var.l(composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    public static final boolean o(we1 we1Var) {
        return we1Var.mMarkerShowState.getValue().booleanValue();
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit p(we1 we1Var, Composer composer, int i2) {
        if ((i2 & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1626329695, i2, -1, "com.heytap.health.hrv.ui.chart.BaseStatChart.ChartView.<anonymous>.<anonymous> (BaseStatChart.kt:100)");
            }
            we1Var.l(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit q(we1 we1Var, Composer composer, int i2) {
        if ((i2 & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1890026720, i2, -1, "com.heytap.health.hrv.ui.chart.BaseStatChart.ChartView.<anonymous>.<anonymous> (BaseStatChart.kt:102)");
            }
            we1Var.s(we1Var.mStampedDatas, we1Var.type(), composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit r(we1 we1Var, int i2, Composer composer, int i3) {
        we1Var.n(composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    public static final BaseChart t(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        BaseChart baseChart = new BaseChart(ctx);
        baseChart.k();
        baseChart.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        return baseChart;
    }

    public static final Unit u(we1 we1Var, Context context, List list, ChartType chartType, BaseChart chart) {
        Intrinsics.checkNotNullParameter(chart, "chart");
        we1Var.G(chart);
        chart.setYAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.ve1
            @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
            public final String getAxisLabel(int i2, double d2) {
                return we1.v(i2, d2);
            }
        });
        chart.setDrawZeroGridLine(false);
        chart.getXAxis().setLabelCount(7);
        chart.getXAxis().setDrawGridLines(false);
        chart.getAxisRight().setDrawGridLines(false);
        chart.setChartType(1);
        chart.setIfIntercept(true);
        HrvConstant hrvConstant = HrvConstant.a;
        List<Integer> listA = hrvConstant.a();
        chart.setBaseLines(hrvConstant.a());
        chart.setYAxisRightValues(new float[]{0.0f, listA.get(2).intValue(), listA.get(1).intValue(), listA.get(0).intValue(), 100.0f});
        DataRenderer renderer = chart.getRenderer();
        Intrinsics.checkNotNull(renderer, "null cannot be cast to non-null type com.heytap.health.hrv.ui.chart.ChartRenderer");
        ((b53) renderer).setXCutInterval(0.0f);
        chart.setGridLinePos(new float[]{0.0f, oth.e(context) - UIUtil.dip(context, 67.0f), (oth.e(context) / 2) - UIUtil.dip(context, 33.0f)});
        BaseChart.n(chart, list, 0.0f, 2, null);
        chart.setOnChartValueSelectedListener(we1Var.new b());
        chart.setOnChartGestureListener(new c(chart, chartType, we1Var, list));
        we1Var.a(chart);
        return Unit.INSTANCE;
    }

    public static final String v(int i2, double d2) {
        return c3d.h((int) d2);
    }

    public static final Unit w(we1 we1Var, List list, ChartType chartType, int i2, Composer composer, int i3) {
        we1Var.s(list, chartType, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    @NotNull
    public final List<TimeStampedData> A(@NotNull List<PhysicalMentalStat> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        ArrayList arrayList = new ArrayList();
        for (PhysicalMentalStat physicalMentalStat : list) {
            TimeStampedData timeStampedData = new TimeStampedData(h55.a(physicalMentalStat.getDate()), physicalMentalStat.getAvgStress());
            timeStampedData.setHeartRateType(physicalMentalStat.getStressState());
            arrayList.add(timeStampedData);
        }
        return arrayList;
    }

    @NotNull
    public final BaseChart B() {
        BaseChart baseChart = this.mChart;
        if (baseChart != null) {
            return baseChart;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mChart");
        return null;
    }

    @NotNull
    public final MutableState<Pair<Boolean, Boolean>> C() {
        return this.mDateStepPair;
    }

    @NotNull
    public final List<TimeStampedData> D() {
        return this.mStampedDatas;
    }

    @NotNull
    /* renamed from: E, reason: from getter */
    public final StressStatChartVM getMViewModel() {
        return this.mViewModel;
    }

    public void F(boolean left) {
        ChartTouchListener onTouchListener = B().getOnTouchListener();
        if (onTouchListener instanceof HChartTouchListener) {
            ((HChartTouchListener) onTouchListener).scrollToNextPage(left);
        }
    }

    public final void G(@NotNull BaseChart baseChart) {
        Intrinsics.checkNotNullParameter(baseChart, "<set-?>");
        this.mChart = baseChart;
    }

    public final void H() {
        final COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment = new COUIBottomSheetDialogFragment();
        TimeStampedData timeStampedData = (TimeStampedData) CollectionsKt.firstOrNull((List) this.mStampedDatas);
        if (timeStampedData == null) {
            return;
        }
        long timestamp = timeStampedData.getTimestamp();
        Pair<Long, Long> value = this.mStatFragmentVM.E().getValue();
        if (value != null) {
            cOUIBottomSheetDialogFragment.setMainPanelFragment(new CalendarPanelFragment(gm8.INSTANCE.g(Math.max(value.getFirst().longValue(), timestamp)), Long.valueOf(timestamp), new Function1() { // from class: com.oplus.aiunit.vision.fe1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return we1.I(this.i, cOUIBottomSheetDialogFragment, (LocalDate) obj);
                }
            }));
            cOUIBottomSheetDialogFragment.show(this.fragment.getChildFragmentManager(), type().name());
        }
    }

    public final float J(long time, @NotNull BaseChart chart) {
        Intrinsics.checkNotNullParameter(chart, "chart");
        return (float) (((time / chart.getXAxisTimeUnit().getUnit()) - chart.getXStart()) - chart.getExtraXAxisSpace());
    }

    public final float K(long time) {
        if (this.mStampedDatas.isEmpty()) {
            return 0.0f;
        }
        int size = this.mStampedDatas.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (time <= this.mStampedDatas.get(i2).getTimestamp()) {
                return i2 - B().getExtraXAxisSpace();
            }
        }
        return 0.0f;
    }

    public final void L(long startTime, long endTime) {
        this.mDateStepPair.setValue(new Pair<>(Boolean.valueOf(!this.mStampedDatas.isEmpty() && startTime > this.mStampedDatas.get(0).getTimestamp()), Boolean.valueOf(endTime < ((TimeStampedData) CollectionsKt.last((List) this.mStampedDatas)).getTimestamp())));
    }

    public final long M(float x, BaseChart chart) {
        return (long) ((x + chart.getXStart()) * chart.getXAxisTimeUnit().getUnit());
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public final void l(Composer composer, final int i2) {
        int i3;
        String strStringResource;
        Composer composerStartRestartGroup = composer.startRestartGroup(1195945468);
        if ((i2 & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(this) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i3 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1195945468, i3, -1, "com.heytap.health.hrv.ui.chart.BaseStatChart.AvgStress (BaseStatChart.kt:112)");
            }
            AnalyzeData analyzeData = (AnalyzeData) LiveDataAdapterKt.observeAsState(this.mStatFragmentVM.C(), composerStartRestartGroup, 0).getValue();
            Integer numValueOf = analyzeData != null ? Integer.valueOf(analyzeData.getCurrentStressAvg()) : null;
            int iB = uk9.b(numValueOf);
            int i4 = d.$EnumSwitchMapping$0[type().ordinal()];
            if (i4 == 1) {
                composerStartRestartGroup.startReplaceGroup(-1747631842);
                strStringResource = StringResources_androidKt.stringResource(com.heytap.health.hrv.R$string.health_hrv_achiev_avg_vitality_today, composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceGroup();
            } else if (i4 == 2) {
                composerStartRestartGroup.startReplaceGroup(-1747628734);
                strStringResource = StringResources_androidKt.stringResource(com.heytap.health.hrv.R$string.health_hrv_avg_comprehensive_status_week, composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceGroup();
            } else if (i4 == 3) {
                composerStartRestartGroup.startReplaceGroup(-1747625469);
                strStringResource = StringResources_androidKt.stringResource(com.heytap.health.hrv.R$string.health_hrv_avg_comprehensive_status_month, composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                if (i4 != 4) {
                    composerStartRestartGroup.startReplaceGroup(-1747632891);
                    composerStartRestartGroup.endReplaceGroup();
                    throw new NoWhenBranchMatchedException();
                }
                composerStartRestartGroup.startReplaceGroup(-1747622206);
                strStringResource = StringResources_androidKt.stringResource(com.heytap.health.hrv.R$string.health_hrv_avg_comprehensive_status_year, composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceGroup();
            }
            s55.l(iB, numValueOf != null ? numValueOf.intValue() : 0, strStringResource, false, composerStartRestartGroup, 0, 8);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.pe1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return we1.m(this.i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public final void n(@Nullable Composer composer, final int i2) {
        int i3;
        Composer composerStartRestartGroup = composer.startRestartGroup(1750904415);
        if ((i2 & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(this) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i3 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1750904415, i3, -1, "com.heytap.health.hrv.ui.chart.BaseStatChart.ChartView (BaseStatChart.kt:90)");
            }
            float f = 16;
            Modifier modifierM558paddingqDBjuR0$default = PaddingKt.m558paddingqDBjuR0$default(dv0.c(BackgroundKt.m202backgroundbw27NRU$default(Modifier.INSTANCE, ColorResources_androidKt.colorResource(com.heytap.health.base.R$color.lib_base_card_white_bg, composerStartRestartGroup, 0), null, 2, null)), Dp.m4370constructorimpl(f), Dp.m4370constructorimpl(3), Dp.m4370constructorimpl(f), 0.0f, 8, null);
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion.getConstructor();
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
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyColumnMeasurePolicy, companion.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(this);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.oplus.aiunit.vision.he1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Boolean.valueOf(we1.o(this.i));
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            s55.h((Function0) objRememberedValue, ComposableLambdaKt.rememberComposableLambda(1626329695, true, new Function2() { // from class: com.oplus.aiunit.vision.je1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return we1.p(this.i, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(1890026720, true, new Function2() { // from class: com.oplus.aiunit.vision.le1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return we1.q(this.i, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 432);
            dq3.n(composerStartRestartGroup, 0);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.ne1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return we1.r(this.i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public final void s(final List<TimeStampedData> list, final ChartType chartType, Composer composer, final int i2) {
        int i3;
        Composer composerStartRestartGroup = composer.startRestartGroup(544594380);
        if ((i2 & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(list) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(chartType.ordinal()) ? 32 : 16;
        }
        if ((i2 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(this) ? 256 : 128;
        }
        if ((i3 & 147) == 146 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(544594380, i3, -1, "com.heytap.health.hrv.ui.chart.BaseStatChart.LineChartAndroidView (BaseStatChart.kt:142)");
            }
            final Context context = (Context) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalContext());
            Modifier modifierM589height3ABfNKs = SizeKt.m589height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m4370constructorimpl(Proto.SyncEventMessage.OUTFIT_WF_VERSION_FIELD_NUMBER));
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion = Composer.INSTANCE;
            if (objRememberedValue == companion.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.oplus.aiunit.vision.re1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return we1.t((Context) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            Function1 function1 = (Function1) objRememberedValue;
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(this) | composerStartRestartGroup.changedInstance(context) | composerStartRestartGroup.changedInstance(list) | ((i3 & 112) == 32);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue2 == companion.getEmpty()) {
                objRememberedValue2 = new Function1() { // from class: com.oplus.aiunit.vision.te1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return we1.u(this.i, context, list, chartType, (BaseChart) obj);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.ue1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return we1.w(this.i, list, chartType, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
