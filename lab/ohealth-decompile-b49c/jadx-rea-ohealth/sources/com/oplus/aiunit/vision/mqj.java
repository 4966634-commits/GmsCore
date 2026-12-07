package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.text.format.DateFormat;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.github.mikephil.charting.data.DataSet;
import com.github.mikephil.charting.data.LineData;
import com.github.mikephil.charting.data.LineDataSet;
import com.github.mikephil.charting.listener.ChartTouchListener;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.base.base.BaseFragment;
import com.heytap.health.base.livedata.OLiveData;
import com.heytap.health.base.view.dialog.BaseCOUIBottomSheetDialog;
import com.heytap.health.core.widget.charts.SnoreRoundChart;
import com.heytap.health.core.widget.charts.data.ChartScrollState;
import com.heytap.health.core.widget.charts.data.SnoreLevelData;
import com.heytap.health.core.widget.charts.data.TimeUnit;
import com.heytap.health.core.widget.charts.formatter.AxisValueFormatter;
import com.heytap.health.core.widget.charts.listener.SimpleChartGestureListener;
import com.heytap.health.core.widget.charts.listener.SnoreRoundChartTouchListener;
import com.heytap.health.core.widget.charts.renderer.BaseYAxisRenderer;
import com.heytap.health.core.widget.charts.utils.UIUtil;
import com.heytap.health.healthbase.view.HealthBubbleView;
import com.heytap.health.sleep.R$array;
import com.heytap.health.sleep.snore.week.viewmodel.SnoreRangeControlModel;
import com.heytap.health.sleep.snore.week.viewmodel.SnoreWeekViewModel;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.simpleframework.xml.strategy.Name;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0017\u0010\u000fJ\u000f\u0010\u0018\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0018\u0010\u000fJ\u000f\u0010\u0019\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010\u001f\u001a\u00020\r¢\u0006\u0004\b\u001f\u0010\u000fJ\r\u0010 \u001a\u00020\r¢\u0006\u0004\b \u0010\u000fJ\u0017\u0010#\u001a\u00020\r2\u0006\u0010\"\u001a\u00020!H\u0017¢\u0006\u0004\b#\u0010$J\r\u0010%\u001a\u00020\r¢\u0006\u0004\b%\u0010\u000fJ\r\u0010&\u001a\u00020\r¢\u0006\u0004\b&\u0010\u000fR\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010\u0015\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\"\u0010\b\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010\u0015\u001a\u0004\b-\u0010)\"\u0004\b.\u0010+R\u0014\u0010\t\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010\u0015R\u0014\u0010\n\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u0010\u0015R\u0018\u00104\u001a\u0004\u0018\u0001018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0018\u00108\u001a\u0004\u0018\u0001058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0018\u0010:\u001a\u0004\u0018\u0001018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u00103R\u0018\u0010<\u001a\u0004\u0018\u0001018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u00103R\u0018\u0010>\u001a\u0004\u0018\u0001018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u00103R\u0018\u0010A\u001a\u0004\u0018\u00010?8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010@R\u0018\u0010C\u001a\u0004\u0018\u00010?8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010@R\u0018\u0010G\u001a\u0004\u0018\u00010D8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u001e\u0010L\u001a\n\u0012\u0004\u0012\u00020I\u0018\u00010H8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010KR\u0018\u0010P\u001a\u0004\u0018\u00010M8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010OR\u0018\u0010\"\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010RR\u001e\u0010W\u001a\n\u0012\u0004\u0012\u00020T\u0018\u00010S8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010VR\u001e\u0010Y\u001a\n\u0012\u0004\u0012\u00020T\u0018\u00010S8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010VR\u001e\u0010[\u001a\n\u0012\u0004\u0012\u00020T\u0018\u00010S8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010VR\u001e\u0010]\u001a\n\u0012\u0004\u0012\u00020T\u0018\u00010S8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010VR\u0016\u0010_\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010\u0015R\u0016\u0010a\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010\u0015R\u001c\u0010f\u001a\b\u0012\u0004\u0012\u00020c0b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010eR\u0018\u0010j\u001a\u0004\u0018\u00010g8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bh\u0010iR\u0018\u0010l\u001a\u0004\u0018\u00010g8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bk\u0010i¨\u0006m"}, d2 = {"Lcom/oplus/aiunit/vision/mqj;", "Lcom/oplus/aiunit/vision/mpj;", "Lcom/heytap/health/base/base/BaseFragment;", "mFragment", "Landroid/view/ViewGroup;", "viewGroup", "", "borderStartTime", "borderEndTime", "chartLowestVisibleTime", "chartHighestVisibleTime", "<init>", "(Lcom/heytap/health/base/base/BaseFragment;Landroid/view/ViewGroup;JJJJ)V", "", "K", "()V", "", Name.LENGTH, "I", "(I)I", "firstRandomIndex", "J", "(II)I", UserInfo.SEX_OTHER, "P", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()I", "Landroid/view/View;", "view", "b", "(Landroid/view/View;)V", "N", "Q", "Lcom/oplus/aiunit/vision/npj;", "snoreRangeControlBean", TtmlNode.TAG_P, "(Lcom/oplus/aiunit/vision/npj;)V", "R", "H", "g", "getBorderStartTime", "()J", "setBorderStartTime", "(J)V", CmcdData.STREAMING_FORMAT_HLS, "getBorderEndTime", "setBorderEndTime", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "j", "Landroid/widget/TextView;", "k", "Landroid/widget/TextView;", "tvSnoreValue", "Lcom/heytap/health/core/widget/charts/SnoreRoundChart;", CmcdData.STREAM_TYPE_LIVE, "Lcom/heytap/health/core/widget/charts/SnoreRoundChart;", "snoreRoundChart", CmcdData.OBJECT_TYPE_MANIFEST, "tvSnoreRiskDesc1", "n", "tvSnoreRiskDesc2", "o", "tvSnoreRiskDesc3", "Lcom/heytap/health/healthbase/view/HealthBubbleView;", "Lcom/heytap/health/healthbase/view/HealthBubbleView;", "bubbleView", "q", "bubbleView2", "Lcom/heytap/health/sleep/snore/week/viewmodel/SnoreWeekViewModel;", "r", "Lcom/heytap/health/sleep/snore/week/viewmodel/SnoreWeekViewModel;", "viewModel", "", "Lcom/heytap/health/core/widget/charts/data/SnoreLevelData;", CmcdData.STREAMING_FORMAT_SS, "Ljava/util/List;", "dataList", "Lcom/heytap/health/core/widget/charts/listener/SnoreRoundChartTouchListener;", "t", "Lcom/heytap/health/core/widget/charts/listener/SnoreRoundChartTouchListener;", "chartTouchListener", "u", "Lcom/oplus/aiunit/vision/npj;", "", "", "v", "[Ljava/lang/String;", "snoreLevelNormalStrArray", "w", "snoreLevelLowStrArray", "x", "snoreLevelMediumStrArray", "y", "snoreLevelHighStrArray", "z", "lastStartTime", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "lastEndTime", "Landroidx/lifecycle/Observer;", "Lcom/oplus/aiunit/vision/zqj;", "B", "Landroidx/lifecycle/Observer;", "dataResultObserver", "Lcom/heytap/health/base/view/dialog/BaseCOUIBottomSheetDialog;", "C", "Lcom/heytap/health/base/view/dialog/BaseCOUIBottomSheetDialog;", "bottomSheetDialog", "D", "bottomSheetDialog2", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class mqj extends mpj {

    /* renamed from: A, reason: from kotlin metadata */
    public long lastEndTime;

    /* renamed from: B, reason: from kotlin metadata */
    @NotNull
    public Observer<zqj> dataResultObserver;

    /* renamed from: C, reason: from kotlin metadata */
    @Nullable
    public BaseCOUIBottomSheetDialog bottomSheetDialog;

    /* renamed from: D, reason: from kotlin metadata */
    @Nullable
    public BaseCOUIBottomSheetDialog bottomSheetDialog2;

    /* renamed from: g, reason: from kotlin metadata */
    public long borderStartTime;

    /* renamed from: h, reason: from kotlin metadata */
    public long borderEndTime;

    /* renamed from: i, reason: from kotlin metadata */
    public final long chartLowestVisibleTime;

    /* renamed from: j, reason: from kotlin metadata */
    public final long chartHighestVisibleTime;

    /* renamed from: k, reason: from kotlin metadata */
    @Nullable
    public TextView tvSnoreValue;

    /* renamed from: l, reason: from kotlin metadata */
    @Nullable
    public SnoreRoundChart snoreRoundChart;

    /* renamed from: m, reason: from kotlin metadata */
    @Nullable
    public TextView tvSnoreRiskDesc1;

    /* renamed from: n, reason: from kotlin metadata */
    @Nullable
    public TextView tvSnoreRiskDesc2;

    /* renamed from: o, reason: from kotlin metadata */
    @Nullable
    public TextView tvSnoreRiskDesc3;

    /* renamed from: p, reason: from kotlin metadata */
    @Nullable
    public HealthBubbleView bubbleView;

    /* renamed from: q, reason: from kotlin metadata */
    @Nullable
    public HealthBubbleView bubbleView2;

    /* renamed from: r, reason: from kotlin metadata */
    @Nullable
    public SnoreWeekViewModel viewModel;

    /* renamed from: s, reason: from kotlin metadata */
    @Nullable
    public List<SnoreLevelData> dataList;

    /* renamed from: t, reason: from kotlin metadata */
    @Nullable
    public SnoreRoundChartTouchListener chartTouchListener;

    /* renamed from: u, reason: from kotlin metadata */
    @Nullable
    public npj snoreRangeControlBean;

    /* renamed from: v, reason: from kotlin metadata */
    @Nullable
    public String[] snoreLevelNormalStrArray;

    /* renamed from: w, reason: from kotlin metadata */
    @Nullable
    public String[] snoreLevelLowStrArray;

    /* renamed from: x, reason: from kotlin metadata */
    @Nullable
    public String[] snoreLevelMediumStrArray;

    /* renamed from: y, reason: from kotlin metadata */
    @Nullable
    public String[] snoreLevelHighStrArray;

    /* renamed from: z, reason: from kotlin metadata */
    public long lastStartTime;

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/oplus/aiunit/vision/mqj$a", "Lcom/heytap/health/core/widget/charts/listener/SimpleChartGestureListener;", "Lcom/heytap/health/core/widget/charts/data/ChartScrollState;", "state", "", "onScrollStateChanged", "(Lcom/heytap/health/core/widget/charts/data/ChartScrollState;)V", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a extends SimpleChartGestureListener {
        public a() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.heytap.health.core.widget.charts.listener.SimpleChartGestureListener
        public void onScrollStateChanged(ChartScrollState state) {
            Intrinsics.checkNotNullParameter(state, "state");
            f2b.c(mqj.this.getTAG(), "onScrollStateChanged:" + state);
            if (state != ChartScrollState.IDLE) {
                return;
            }
            SnoreRoundChart snoreRoundChart = mqj.this.snoreRoundChart;
            Intrinsics.checkNotNull(snoreRoundChart);
            double lowestVisibleValueX = snoreRoundChart.getLowestVisibleValueX();
            Intrinsics.checkNotNull(mqj.this.snoreRoundChart);
            double visibleXOffset = lowestVisibleValueX + r10.getVisibleXOffset();
            SnoreRoundChart snoreRoundChart2 = mqj.this.snoreRoundChart;
            Intrinsics.checkNotNull(snoreRoundChart2);
            long unit = (long) (visibleXOffset * snoreRoundChart2.getXAxisTimeUnit().getUnit());
            SnoreRoundChart snoreRoundChart3 = mqj.this.snoreRoundChart;
            Intrinsics.checkNotNull(snoreRoundChart3);
            double highestVisibleValueX = snoreRoundChart3.getHighestVisibleValueX();
            SnoreRoundChart snoreRoundChart4 = mqj.this.snoreRoundChart;
            Intrinsics.checkNotNull(snoreRoundChart4);
            long unit2 = (long) (highestVisibleValueX * snoreRoundChart4.getXAxisTimeUnit().getUnit());
            long epochMilli = LocalDateTime.ofInstant(Instant.ofEpochMilli(unit), ZoneId.systemDefault()).toLocalDate().atStartOfDay().atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
            long epochMilli2 = LocalDateTime.ofInstant(Instant.ofEpochMilli(unit2), ZoneId.systemDefault()).toLocalDate().atStartOfDay().plusDays(1L).atZone(ZoneId.systemDefault()).toInstant().toEpochMilli() - 1000;
            if (mqj.this.lastStartTime == epochMilli && mqj.this.lastEndTime == epochMilli2) {
                return;
            }
            mqj.this.lastStartTime = epochMilli;
            mqj.this.lastEndTime = epochMilli2;
            SnoreRoundChart snoreRoundChart5 = mqj.this.snoreRoundChart;
            Intrinsics.checkNotNull(snoreRoundChart5);
            double dTimeStampToUnitDouble = snoreRoundChart5.getXAxisTimeUnit().timeStampToUnitDouble(epochMilli);
            SnoreRoundChart snoreRoundChart6 = mqj.this.snoreRoundChart;
            Intrinsics.checkNotNull(snoreRoundChart6);
            double xStart = dTimeStampToUnitDouble - snoreRoundChart6.getXStart();
            Intrinsics.checkNotNull(mqj.this.snoreRoundChart);
            double visibleXOffset2 = xStart - (r10.getVisibleXOffset() / 2);
            SnoreRoundChart snoreRoundChart7 = mqj.this.snoreRoundChart;
            Intrinsics.checkNotNull(snoreRoundChart7);
            T dataSetByIndex = ((LineData) snoreRoundChart7.getData()).getDataSetByIndex(0);
            Intrinsics.checkNotNull(dataSetByIndex, "null cannot be cast to non-null type com.github.mikephil.charting.data.LineDataSet");
            int entryIndex = ((LineDataSet) dataSetByIndex).getEntryIndex((float) visibleXOffset2, 0.0f, DataSet.Rounding.CLOSEST);
            List list = mqj.this.dataList;
            Intrinsics.checkNotNull(list);
            SnoreLevelData snoreLevelData = (SnoreLevelData) list.get(entryIndex);
            f2b.c(mqj.this.getTAG(), "item1:" + snoreLevelData);
            f2b.c(mqj.this.getTAG(), "onScrollStateChanged lowIndex:" + entryIndex);
            npj npjVar = mqj.this.snoreRangeControlBean;
            Intrinsics.checkNotNull(npjVar);
            npjVar.p(epochMilli);
            npj npjVar2 = mqj.this.snoreRangeControlBean;
            Intrinsics.checkNotNull(npjVar2);
            npjVar2.j(epochMilli2);
            npj npjVar3 = mqj.this.snoreRangeControlBean;
            Intrinsics.checkNotNull(npjVar3);
            npjVar3.m(LocalDateTime.ofInstant(Instant.ofEpochMilli(epochMilli), ZoneId.systemDefault()).toLocalDate().minusDays(7L).atStartOfDay().atZone(ZoneId.systemDefault()).toInstant().toEpochMilli());
            npj npjVar4 = mqj.this.snoreRangeControlBean;
            Intrinsics.checkNotNull(npjVar4);
            npjVar4.l(LocalDateTime.ofInstant(Instant.ofEpochMilli(epochMilli2), ZoneId.systemDefault()).toLocalDate().minusDays(7L).atStartOfDay().atZone(ZoneId.systemDefault()).toInstant().toEpochMilli());
            npj npjVar5 = mqj.this.snoreRangeControlBean;
            Intrinsics.checkNotNull(npjVar5);
            npjVar5.n(entryIndex);
            npj npjVar6 = mqj.this.snoreRangeControlBean;
            Intrinsics.checkNotNull(npjVar6);
            npjVar6.o(entryIndex + 6);
            npj npjVar7 = mqj.this.snoreRangeControlBean;
            Intrinsics.checkNotNull(npjVar7);
            npjVar7.k(entryIndex - 7);
            npj npjVar8 = mqj.this.snoreRangeControlBean;
            Intrinsics.checkNotNull(npjVar8);
            List<SnoreLevelData> list2 = mqj.this.dataList;
            Intrinsics.checkNotNull(list2);
            npjVar8.i(list2);
            npj npjVar9 = mqj.this.snoreRangeControlBean;
            Intrinsics.checkNotNull(npjVar9);
            if (npjVar9.getLeftIndex() < 0) {
                npj npjVar10 = mqj.this.snoreRangeControlBean;
                Intrinsics.checkNotNull(npjVar10);
                npjVar10.n(0);
            }
            npj npjVar11 = mqj.this.snoreRangeControlBean;
            Intrinsics.checkNotNull(npjVar11);
            if (npjVar11.getRightIndex() < 0) {
                npj npjVar12 = mqj.this.snoreRangeControlBean;
                Intrinsics.checkNotNull(npjVar12);
                npjVar12.o(0);
            }
            npj npjVar13 = mqj.this.snoreRangeControlBean;
            Intrinsics.checkNotNull(npjVar13);
            if (npjVar13.getLastRangeLeftIndex() < 0) {
                npj npjVar14 = mqj.this.snoreRangeControlBean;
                Intrinsics.checkNotNull(npjVar14);
                npjVar14.k(0);
            }
            SnoreRangeControlModel snoreRangeControlModel = mqj.this.getSnoreRangeControlModel();
            Intrinsics.checkNotNull(snoreRangeControlModel);
            npj npjVar15 = mqj.this.snoreRangeControlBean;
            Intrinsics.checkNotNull(npjVar15);
            snoreRangeControlModel.p(npjVar15);
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"com/oplus/aiunit/vision/mqj$b", "Lcom/oplus/aiunit/vision/mp9;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()V", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b implements mp9 {
        public b() {
        }

        @Override // com.oplus.aiunit.vision.mp9
        public void a() {
            hnh.m("health_sleep_share_preference").D("snore_spo2_complex_risk_bubble_tips", true);
            mqj.this.O();
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"com/oplus/aiunit/vision/mqj$c", "Lcom/oplus/aiunit/vision/mp9;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()V", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c implements mp9 {
        public c() {
        }

        @Override // com.oplus.aiunit.vision.mp9
        public void a() {
            hnh.m("health_sleep_share_preference").D("snore_spo2_complex_risk_bubble_tips2", true);
            mqj.this.P();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mqj(@NotNull BaseFragment mFragment, @NotNull ViewGroup viewGroup, long j, long j2, long j3, long j4) {
        super(mFragment, viewGroup);
        Intrinsics.checkNotNullParameter(mFragment, "mFragment");
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        this.borderStartTime = j;
        this.borderEndTime = j2;
        this.chartLowestVisibleTime = j3;
        this.chartHighestVisibleTime = j4;
        this.dataResultObserver = new Observer() { // from class: com.oplus.aiunit.vision.iqj
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                mqj.F(this.i, (zqj) obj);
            }
        };
    }

    public static final void F(final mqj mqjVar, zqj it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mqjVar.dataList = it.a();
        SnoreRoundChart snoreRoundChart = mqjVar.snoreRoundChart;
        if (snoreRoundChart != null) {
            Intrinsics.checkNotNull(snoreRoundChart);
            TimeUnit xAxisTimeUnit = snoreRoundChart.getXAxisTimeUnit();
            List<SnoreLevelData> list = mqjVar.dataList;
            Intrinsics.checkNotNull(list);
            snoreRoundChart.setXAxisMinimum(xAxisTimeUnit.timeStampToUnitDouble(list.get(0).getTimestamp()));
            SnoreRoundChart snoreRoundChart2 = mqjVar.snoreRoundChart;
            Intrinsics.checkNotNull(snoreRoundChart2);
            TimeUnit xAxisTimeUnit2 = snoreRoundChart2.getXAxisTimeUnit();
            List<SnoreLevelData> list2 = mqjVar.dataList;
            Intrinsics.checkNotNull(list2);
            List<SnoreLevelData> list3 = mqjVar.dataList;
            Intrinsics.checkNotNull(list3);
            snoreRoundChart.setXAxisMaximum(xAxisTimeUnit2.timeStampToUnitDouble(list2.get(list3.size() - 1).getTimestamp()));
            snoreRoundChart.setCircleRadius(13.0f);
            snoreRoundChart.setVisibleXRange(6.0f, 6.0f);
            SnoreRoundChart snoreRoundChart3 = mqjVar.snoreRoundChart;
            Intrinsics.checkNotNull(snoreRoundChart3);
            float fDip = UIUtil.dip(snoreRoundChart3.getContext(), 16.0f);
            SnoreRoundChart snoreRoundChart4 = mqjVar.snoreRoundChart;
            Intrinsics.checkNotNull(snoreRoundChart4);
            float fE = oth.e(snoreRoundChart4.getContext());
            SnoreRoundChart snoreRoundChart5 = mqjVar.snoreRoundChart;
            Intrinsics.checkNotNull(snoreRoundChart5);
            snoreRoundChart.setGridLinePos(new float[]{fDip, fE - UIUtil.dip(snoreRoundChart5.getContext(), 50.0f)});
            BaseYAxisRenderer.LinePosition linePosition = BaseYAxisRenderer.LinePosition.CUSTOM_DP;
            snoreRoundChart.setGridLineEndPos(linePosition, 16.0f);
            snoreRoundChart.setGridLineStartPos(linePosition, 16.0f);
            List<SnoreLevelData> list4 = mqjVar.dataList;
            Intrinsics.checkNotNull(list4);
            snoreRoundChart.setSnoreData(list4);
            snoreRoundChart.moveToDataX(mqjVar.chartLowestVisibleTime);
            snoreRoundChart.postDelayed(new Runnable() { // from class: com.oplus.aiunit.vision.lqj
                @Override // java.lang.Runnable
                public final void run() {
                    mqj.G(this.i);
                }
            }, 100L);
        }
        String tag = mqjVar.getTAG();
        List<SnoreLevelData> list5 = mqjVar.dataList;
        Intrinsics.checkNotNull(list5);
        f2b.c(tag, "dataResultObserver size:" + list5.size());
        npj npjVar = mqjVar.snoreRangeControlBean;
        Intrinsics.checkNotNull(npjVar);
        npjVar.p(mqjVar.chartLowestVisibleTime);
        npj npjVar2 = mqjVar.snoreRangeControlBean;
        Intrinsics.checkNotNull(npjVar2);
        npjVar2.j(mqjVar.chartHighestVisibleTime);
        npj npjVar3 = mqjVar.snoreRangeControlBean;
        Intrinsics.checkNotNull(npjVar3);
        npjVar3.m(LocalDateTime.ofInstant(Instant.ofEpochMilli(mqjVar.chartLowestVisibleTime), ZoneId.systemDefault()).toLocalDate().minusDays(7L).atStartOfDay().atZone(ZoneId.systemDefault()).toInstant().toEpochMilli());
        npj npjVar4 = mqjVar.snoreRangeControlBean;
        Intrinsics.checkNotNull(npjVar4);
        npjVar4.l(LocalDateTime.ofInstant(Instant.ofEpochMilli(mqjVar.chartHighestVisibleTime), ZoneId.systemDefault()).toLocalDate().minusDays(7L).atStartOfDay().atZone(ZoneId.systemDefault()).toInstant().toEpochMilli());
        int iM = (int) wv8.a.m(mqjVar.borderStartTime, mqjVar.chartLowestVisibleTime);
        f2b.c(mqjVar.getTAG(), "offsetDayNum:" + iM);
        Intrinsics.checkNotNull(mqjVar.dataList);
        if (iM > r0.size() - 7) {
            f2b.o(mqjVar.getTAG(), "time calculate error");
            List<SnoreLevelData> list6 = mqjVar.dataList;
            Intrinsics.checkNotNull(list6);
            iM = list6.size() - 7;
        }
        npj npjVar5 = mqjVar.snoreRangeControlBean;
        Intrinsics.checkNotNull(npjVar5);
        npjVar5.n(iM);
        npj npjVar6 = mqjVar.snoreRangeControlBean;
        Intrinsics.checkNotNull(npjVar6);
        npjVar6.o(iM + 6);
        npj npjVar7 = mqjVar.snoreRangeControlBean;
        Intrinsics.checkNotNull(npjVar7);
        Intrinsics.checkNotNull(mqjVar.snoreRangeControlBean);
        npjVar7.k(r0.getLeftIndex() - 7);
        npj npjVar8 = mqjVar.snoreRangeControlBean;
        Intrinsics.checkNotNull(npjVar8);
        List<SnoreLevelData> list7 = mqjVar.dataList;
        Intrinsics.checkNotNull(list7);
        npjVar8.i(list7);
        npj npjVar9 = mqjVar.snoreRangeControlBean;
        Intrinsics.checkNotNull(npjVar9);
        if (npjVar9.getLeftIndex() < 0) {
            npj npjVar10 = mqjVar.snoreRangeControlBean;
            Intrinsics.checkNotNull(npjVar10);
            npjVar10.n(0);
        }
        npj npjVar11 = mqjVar.snoreRangeControlBean;
        Intrinsics.checkNotNull(npjVar11);
        if (npjVar11.getRightIndex() < 0) {
            npj npjVar12 = mqjVar.snoreRangeControlBean;
            Intrinsics.checkNotNull(npjVar12);
            npjVar12.o(0);
        }
        npj npjVar13 = mqjVar.snoreRangeControlBean;
        Intrinsics.checkNotNull(npjVar13);
        if (npjVar13.getLastRangeLeftIndex() < 0) {
            npj npjVar14 = mqjVar.snoreRangeControlBean;
            Intrinsics.checkNotNull(npjVar14);
            npjVar14.k(0);
        }
        SnoreRangeControlModel snoreRangeControlModel = mqjVar.getSnoreRangeControlModel();
        Intrinsics.checkNotNull(snoreRangeControlModel);
        npj npjVar15 = mqjVar.snoreRangeControlBean;
        Intrinsics.checkNotNull(npjVar15);
        snoreRangeControlModel.p(npjVar15);
    }

    public static final void G(mqj mqjVar) {
        OLiveData<Boolean> oLiveDataO;
        SnoreRoundChart snoreRoundChart = mqjVar.snoreRoundChart;
        if (snoreRoundChart != null) {
            snoreRoundChart.setVisibility(0);
        }
        SnoreRangeControlModel snoreRangeControlModel = mqjVar.getSnoreRangeControlModel();
        if (snoreRangeControlModel == null || (oLiveDataO = snoreRangeControlModel.o()) == null) {
            return;
        }
        oLiveDataO.postValue(Boolean.FALSE);
    }

    public static final String L(mqj mqjVar, int i, double d) {
        SnoreRoundChart snoreRoundChart = mqjVar.snoreRoundChart;
        Intrinsics.checkNotNull(snoreRoundChart);
        long unit = (long) (d * snoreRoundChart.getXAxisTimeUnit().getUnit());
        if (i == 0) {
            return op9.d(unit, "MMMd").toString();
        }
        String string = op9.b(unit, System.currentTimeMillis()) ? mqjVar.getFragmentActivity().getString(com.heytap.health.base.R$string.lib_base_chart_today) : DateFormat.format("d", new Date(unit)).toString();
        Intrinsics.checkNotNull(string);
        return string;
    }

    public static final String M(mqj mqjVar, int i, double d) {
        return i != 1 ? i != 2 ? i != 3 ? mqjVar.getFragmentActivity().getString(com.heytap.health.sleep.R$string.health_sleep_snore_level_normal) : mqjVar.getFragmentActivity().getString(com.heytap.health.sleep.R$string.health_sleep_snore_level_hight) : mqjVar.getFragmentActivity().getString(com.heytap.health.sleep.R$string.health_sleep_snore_level_medium) : mqjVar.getFragmentActivity().getString(com.heytap.health.sleep.R$string.health_sleep_snore_level_low);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void O() {
        if (this.bottomSheetDialog == null) {
            View viewInflate = getFragmentActivity().getLayoutInflater().inflate(com.heytap.health.sleep.R$layout.health_sleep_snore_risk_bubble_tips_dialog, (ViewGroup) null);
            TextView textView = (TextView) viewInflate.findViewById(com.heytap.health.sleep.R$id.tv_tip1);
            TextView textView2 = (TextView) viewInflate.findViewById(com.heytap.health.sleep.R$id.tv_tip2);
            TextView textView3 = (TextView) viewInflate.findViewById(com.heytap.health.sleep.R$id.tv_tip3);
            textView.setText(getFragmentActivity().getString(com.heytap.health.sleep.R$string.health_sleep_snore_complex_risk_tips1));
            textView2.setText(getFragmentActivity().getString(com.heytap.health.sleep.R$string.health_sleep_snore_complex_risk_tips2));
            textView3.setVisibility(8);
            BaseCOUIBottomSheetDialog baseCOUIBottomSheetDialog = new BaseCOUIBottomSheetDialog(getFragmentActivity(), com.support.panel.R$style.DefaultBottomSheetDialog);
            this.bottomSheetDialog = baseCOUIBottomSheetDialog;
            Intrinsics.checkNotNull(baseCOUIBottomSheetDialog);
            baseCOUIBottomSheetDialog.setContentView(viewInflate);
            BaseCOUIBottomSheetDialog baseCOUIBottomSheetDialog2 = this.bottomSheetDialog;
            Intrinsics.checkNotNull(baseCOUIBottomSheetDialog2);
            baseCOUIBottomSheetDialog2.setTitle(com.heytap.health.sleep.R$string.health_sleep_snore_complex_risk_directions);
        }
        BaseCOUIBottomSheetDialog baseCOUIBottomSheetDialog3 = this.bottomSheetDialog;
        Intrinsics.checkNotNull(baseCOUIBottomSheetDialog3);
        baseCOUIBottomSheetDialog3.show();
    }

    public final void H() {
        SnoreRoundChartTouchListener snoreRoundChartTouchListener = this.chartTouchListener;
        Intrinsics.checkNotNull(snoreRoundChartTouchListener);
        snoreRoundChartTouchListener.scrollToNextPage(true);
    }

    public final int I(int length) {
        return (int) (Math.random() * length);
    }

    public final int J(int length, int firstRandomIndex) {
        int iRandom = (int) (Math.random() * length);
        return iRandom == firstRandomIndex ? J(length, firstRandomIndex) : iRandom;
    }

    public final void K() {
        BaseFragment fragment = getFragment();
        SnoreRoundChart snoreRoundChart = this.snoreRoundChart;
        Intrinsics.checkNotNull(snoreRoundChart);
        SnoreRoundChart snoreRoundChart2 = this.snoreRoundChart;
        Intrinsics.checkNotNull(snoreRoundChart2);
        this.chartTouchListener = new SnoreRoundChartTouchListener(fragment, snoreRoundChart, snoreRoundChart2.getViewPortHandler().getMatrixTouch(), 3.0f, 0);
        SnoreRoundChart snoreRoundChart3 = this.snoreRoundChart;
        if (snoreRoundChart3 != null) {
            snoreRoundChart3.initLifecycle(getFragment());
            TimeUnit timeUnit = TimeUnit.DAY;
            snoreRoundChart3.setXAxisTimeUnit(timeUnit);
            snoreRoundChart3.setOnChartGestureListener(new a());
            snoreRoundChart3.setXAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.jqj
                @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
                public final String getAxisLabel(int i, double d) {
                    return mqj.L(this.a, i, d);
                }
            });
            snoreRoundChart3.setYAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.kqj
                @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
                public final String getAxisLabel(int i, double d) {
                    return mqj.M(this.a, i, d);
                }
            });
            snoreRoundChart3.setMarker(null);
            snoreRoundChart3.setXAxisTimeUnit(timeUnit);
            snoreRoundChart3.setXAxisLabelCount(7);
            snoreRoundChart3.getXAxis().setGranularity(1.0f);
            snoreRoundChart3.getXAxis().setGranularityEnabled(true);
            snoreRoundChart3.setForceGranularity(true);
            snoreRoundChart3.setShowYAxisStartLine(false);
            snoreRoundChart3.getAxisRight().setYOffset(20.0f);
            snoreRoundChart3.setVisibleXOffset(1.0f);
            snoreRoundChart3.setOnTouchListener((ChartTouchListener) this.chartTouchListener);
            snoreRoundChart3.setUseDefaultLabelPosition(true);
            snoreRoundChart3.customOffsetsEnabled(true, false, true, false);
            snoreRoundChart3.setOffsets(16.0f, 0.0f, 50.0f, 0.0f);
        }
    }

    public final void N() {
        this.snoreRangeControlBean = new npj();
        this.viewModel = (SnoreWeekViewModel) new ViewModelProvider(getFragmentActivity()).get(SnoreWeekViewModel.class);
        SnoreRangeControlModel snoreRangeControlModel = getSnoreRangeControlModel();
        Intrinsics.checkNotNull(snoreRangeControlModel);
        snoreRangeControlModel.o().postValue(Boolean.TRUE);
        SnoreRoundChart snoreRoundChart = this.snoreRoundChart;
        Intrinsics.checkNotNull(snoreRoundChart);
        snoreRoundChart.setVisibility(4);
    }

    public final void P() {
        if (this.bottomSheetDialog2 == null) {
            View viewInflate = getFragmentActivity().getLayoutInflater().inflate(com.heytap.health.sleep.R$layout.health_sleep_snore_risk_bubble_tips_dialog, (ViewGroup) null);
            TextView textView = (TextView) viewInflate.findViewById(com.heytap.health.sleep.R$id.tv_tip1);
            TextView textView2 = (TextView) viewInflate.findViewById(com.heytap.health.sleep.R$id.tv_tip2);
            TextView textView3 = (TextView) viewInflate.findViewById(com.heytap.health.sleep.R$id.tv_tip3);
            textView.setText(getFragmentActivity().getString(com.heytap.health.sleep.R$string.health_sleep_snore_riak_week_bubble_explanation));
            textView2.setVisibility(8);
            textView3.setVisibility(8);
            BaseCOUIBottomSheetDialog baseCOUIBottomSheetDialog = new BaseCOUIBottomSheetDialog(getFragmentActivity(), com.support.panel.R$style.DefaultBottomSheetDialog);
            this.bottomSheetDialog2 = baseCOUIBottomSheetDialog;
            Intrinsics.checkNotNull(baseCOUIBottomSheetDialog);
            baseCOUIBottomSheetDialog.setContentView(viewInflate);
            BaseCOUIBottomSheetDialog baseCOUIBottomSheetDialog2 = this.bottomSheetDialog2;
            Intrinsics.checkNotNull(baseCOUIBottomSheetDialog2);
            baseCOUIBottomSheetDialog2.setTitle(getFragmentActivity().getString(com.heytap.health.sleep.R$string.health_sleep_snore_riak_week_bubble_title));
        }
        BaseCOUIBottomSheetDialog baseCOUIBottomSheetDialog3 = this.bottomSheetDialog2;
        Intrinsics.checkNotNull(baseCOUIBottomSheetDialog3);
        baseCOUIBottomSheetDialog3.show();
    }

    public final void Q() {
        SnoreWeekViewModel snoreWeekViewModel = this.viewModel;
        Intrinsics.checkNotNull(snoreWeekViewModel);
        snoreWeekViewModel.t(this.borderStartTime, this.borderEndTime).observe(getFragmentActivity(), this.dataResultObserver);
    }

    public final void R() {
        SnoreRoundChartTouchListener snoreRoundChartTouchListener = this.chartTouchListener;
        Intrinsics.checkNotNull(snoreRoundChartTouchListener);
        snoreRoundChartTouchListener.scrollToNextPage(false);
    }

    @Override // com.oplus.aiunit.vision.ow9
    public int a() {
        return com.heytap.health.sleep.R$layout.health_sleep_frg_snore_history_week_risk_view;
    }

    @Override // com.oplus.aiunit.vision.ow9
    public void b(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.tvSnoreValue = (TextView) view.findViewById(com.heytap.health.sleep.R$id.tv_snore_value);
        this.snoreRoundChart = (SnoreRoundChart) view.findViewById(com.heytap.health.sleep.R$id.snore_round_chart);
        this.tvSnoreRiskDesc1 = (TextView) view.findViewById(com.heytap.health.sleep.R$id.tv_snore_risk_desc1);
        this.tvSnoreRiskDesc2 = (TextView) view.findViewById(com.heytap.health.sleep.R$id.tv_snore_risk_desc2);
        this.tvSnoreRiskDesc3 = (TextView) view.findViewById(com.heytap.health.sleep.R$id.tv_snore_risk_desc3);
        this.snoreLevelNormalStrArray = getFragment().getResources().getStringArray(R$array.health_sleep_snore_level_normal_desc);
        this.snoreLevelLowStrArray = getFragment().getResources().getStringArray(R$array.health_sleep_snore_level_low_desc);
        this.snoreLevelMediumStrArray = getFragment().getResources().getStringArray(R$array.health_sleep_snore_level_medium_desc);
        this.snoreLevelHighStrArray = getFragment().getResources().getStringArray(R$array.health_sleep_snore_level_high_desc);
        this.bubbleView = (HealthBubbleView) view.findViewById(com.heytap.health.sleep.R$id.bubble_view);
        this.bubbleView2 = (HealthBubbleView) view.findViewById(com.heytap.health.sleep.R$id.bubble_view2);
        HealthBubbleView healthBubbleView = this.bubbleView;
        Intrinsics.checkNotNull(healthBubbleView);
        healthBubbleView.setOnBubbleClickListener(new b());
        HealthBubbleView healthBubbleView2 = this.bubbleView2;
        if (healthBubbleView2 != null) {
            healthBubbleView2.setOnBubbleClickListener(new c());
        }
        K();
        N();
    }

    @Override // com.oplus.aiunit.vision.mpj
    @SuppressLint({"SetTextI18n"})
    public void p(@NotNull npj snoreRangeControlBean) {
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(snoreRangeControlBean, "snoreRangeControlBean");
        super.p(snoreRangeControlBean);
        SnoreWeekViewModel snoreWeekViewModel = this.viewModel;
        Intrinsics.checkNotNull(snoreWeekViewModel);
        int leftIndex = snoreRangeControlBean.getLeftIndex();
        int rightIndex = snoreRangeControlBean.getRightIndex();
        List<SnoreLevelData> listA = snoreRangeControlBean.a();
        Intrinsics.checkNotNull(listA);
        int iR = snoreWeekViewModel.r(leftIndex, rightIndex, listA);
        if (iR == -3) {
            View childView = getChildView();
            if (childView != null) {
                childView.setVisibility(8);
                return;
            }
            return;
        }
        View childView2 = getChildView();
        if (childView2 != null) {
            childView2.setVisibility(0);
        }
        if (iR == 0) {
            TextView textView = this.tvSnoreValue;
            Intrinsics.checkNotNull(textView);
            textView.setText(getFragmentActivity().getString(com.heytap.health.sleep.R$string.health_sleep_snore_level_normal));
            TextView textView2 = this.tvSnoreRiskDesc1;
            Intrinsics.checkNotNull(textView2);
            textView2.setVisibility(0);
            TextView textView3 = this.tvSnoreRiskDesc2;
            Intrinsics.checkNotNull(textView3);
            textView3.setVisibility(8);
            TextView textView4 = this.tvSnoreRiskDesc3;
            Intrinsics.checkNotNull(textView4);
            textView4.setVisibility(8);
            TextView textView5 = this.tvSnoreRiskDesc1;
            Intrinsics.checkNotNull(textView5);
            String[] strArr = this.snoreLevelNormalStrArray;
            Intrinsics.checkNotNull(strArr);
            String[] strArr2 = this.snoreLevelNormalStrArray;
            Intrinsics.checkNotNull(strArr2);
            textView5.setText(strArr[I(strArr2.length)]);
        } else if (iR == 1) {
            TextView textView6 = this.tvSnoreValue;
            Intrinsics.checkNotNull(textView6);
            textView6.setText(getFragmentActivity().getString(com.heytap.health.sleep.R$string.health_sleep_low_isk));
            TextView textView7 = this.tvSnoreRiskDesc1;
            Intrinsics.checkNotNull(textView7);
            textView7.setVisibility(0);
            TextView textView8 = this.tvSnoreRiskDesc2;
            Intrinsics.checkNotNull(textView8);
            textView8.setVisibility(0);
            TextView textView9 = this.tvSnoreRiskDesc3;
            Intrinsics.checkNotNull(textView9);
            textView9.setVisibility(0);
            TextView textView10 = this.tvSnoreRiskDesc1;
            Intrinsics.checkNotNull(textView10);
            textView10.setText(getFragmentActivity().getString(com.heytap.health.sleep.R$string.health_sleep_snore_risk_level_low_title));
            String[] strArr3 = this.snoreLevelLowStrArray;
            Intrinsics.checkNotNull(strArr3);
            int I = I(strArr3.length);
            String[] strArr4 = this.snoreLevelLowStrArray;
            Intrinsics.checkNotNull(strArr4);
            int iJ = J(strArr4.length, I);
            TextView textView11 = this.tvSnoreRiskDesc2;
            Intrinsics.checkNotNull(textView11);
            String[] strArr5 = this.snoreLevelLowStrArray;
            Intrinsics.checkNotNull(strArr5);
            textView11.setText("·" + strArr5[I]);
            TextView textView12 = this.tvSnoreRiskDesc3;
            Intrinsics.checkNotNull(textView12);
            String[] strArr6 = this.snoreLevelLowStrArray;
            Intrinsics.checkNotNull(strArr6);
            textView12.setText("·" + strArr6[iJ]);
        } else if (iR == 2) {
            TextView textView13 = this.tvSnoreValue;
            Intrinsics.checkNotNull(textView13);
            textView13.setText(getFragmentActivity().getString(com.heytap.health.sleep.R$string.health_sleep_medium_misk));
            TextView textView14 = this.tvSnoreRiskDesc1;
            Intrinsics.checkNotNull(textView14);
            textView14.setVisibility(0);
            TextView textView15 = this.tvSnoreRiskDesc2;
            Intrinsics.checkNotNull(textView15);
            textView15.setVisibility(0);
            TextView textView16 = this.tvSnoreRiskDesc3;
            Intrinsics.checkNotNull(textView16);
            textView16.setVisibility(0);
            TextView textView17 = this.tvSnoreRiskDesc1;
            Intrinsics.checkNotNull(textView17);
            textView17.setText(getFragmentActivity().getString(com.heytap.health.sleep.R$string.health_sleep_snore_risk_level_medium_title));
            String[] strArr7 = this.snoreLevelMediumStrArray;
            Intrinsics.checkNotNull(strArr7);
            int I2 = I(strArr7.length);
            String[] strArr8 = this.snoreLevelMediumStrArray;
            Intrinsics.checkNotNull(strArr8);
            int iJ2 = J(strArr8.length, I2);
            TextView textView18 = this.tvSnoreRiskDesc2;
            Intrinsics.checkNotNull(textView18);
            String[] strArr9 = this.snoreLevelMediumStrArray;
            Intrinsics.checkNotNull(strArr9);
            textView18.setText("·" + strArr9[I2]);
            TextView textView19 = this.tvSnoreRiskDesc3;
            Intrinsics.checkNotNull(textView19);
            String[] strArr10 = this.snoreLevelMediumStrArray;
            Intrinsics.checkNotNull(strArr10);
            textView19.setText("·" + strArr10[iJ2]);
        } else if (iR != 3) {
            TextView textView20 = this.tvSnoreValue;
            Intrinsics.checkNotNull(textView20);
            textView20.setText(getFragmentActivity().getString(com.heytap.health.sleep.R$string.health_sleep_no_assessment));
            TextView textView21 = this.tvSnoreRiskDesc1;
            Intrinsics.checkNotNull(textView21);
            textView21.setVisibility(8);
            TextView textView22 = this.tvSnoreRiskDesc2;
            Intrinsics.checkNotNull(textView22);
            textView22.setVisibility(8);
            TextView textView23 = this.tvSnoreRiskDesc3;
            Intrinsics.checkNotNull(textView23);
            textView23.setVisibility(8);
        } else {
            TextView textView24 = this.tvSnoreValue;
            Intrinsics.checkNotNull(textView24);
            textView24.setText(getFragmentActivity().getString(com.heytap.health.sleep.R$string.health_sleep_high_misk));
            TextView textView25 = this.tvSnoreRiskDesc1;
            Intrinsics.checkNotNull(textView25);
            textView25.setVisibility(0);
            TextView textView26 = this.tvSnoreRiskDesc2;
            Intrinsics.checkNotNull(textView26);
            textView26.setVisibility(0);
            TextView textView27 = this.tvSnoreRiskDesc3;
            Intrinsics.checkNotNull(textView27);
            textView27.setVisibility(0);
            TextView textView28 = this.tvSnoreRiskDesc1;
            Intrinsics.checkNotNull(textView28);
            textView28.setText(getFragmentActivity().getString(com.heytap.health.sleep.R$string.health_sleep_snore_risk_level_high_title));
            String[] strArr11 = this.snoreLevelHighStrArray;
            Intrinsics.checkNotNull(strArr11);
            int I3 = I(strArr11.length);
            String[] strArr12 = this.snoreLevelHighStrArray;
            Intrinsics.checkNotNull(strArr12);
            int iJ3 = J(strArr12.length, I3);
            TextView textView29 = this.tvSnoreRiskDesc2;
            Intrinsics.checkNotNull(textView29);
            String[] strArr13 = this.snoreLevelHighStrArray;
            Intrinsics.checkNotNull(strArr13);
            textView29.setText("·" + strArr13[I3]);
            TextView textView30 = this.tvSnoreRiskDesc3;
            Intrinsics.checkNotNull(textView30);
            String[] strArr14 = this.snoreLevelHighStrArray;
            Intrinsics.checkNotNull(strArr14);
            textView30.setText("·" + strArr14[iJ3]);
        }
        int leftIndex2 = snoreRangeControlBean.getLeftIndex();
        int rightIndex2 = snoreRangeControlBean.getRightIndex();
        if (leftIndex2 <= rightIndex2) {
            int level = -1;
            z = false;
            z2 = false;
            while (true) {
                List<SnoreLevelData> listA2 = snoreRangeControlBean.a();
                Intrinsics.checkNotNull(listA2);
                SnoreLevelData snoreLevelData = listA2.get(leftIndex2);
                if (snoreLevelData.getLevel() >= 0) {
                    if (level < 0) {
                        level = snoreLevelData.getLevel();
                    } else if (level != snoreLevelData.getLevel()) {
                        z = true;
                        z2 = true;
                    }
                    z2 = true;
                }
                if (leftIndex2 == rightIndex2) {
                    break;
                } else {
                    leftIndex2++;
                }
            }
        } else {
            z = false;
            z2 = false;
        }
        boolean z3 = z && !hnh.m("health_sleep_share_preference").g("snore_spo2_complex_risk_bubble_tips2");
        if (z3) {
            HealthBubbleView healthBubbleView = this.bubbleView2;
            Intrinsics.checkNotNull(healthBubbleView);
            healthBubbleView.setVisibility(0);
        } else {
            HealthBubbleView healthBubbleView2 = this.bubbleView2;
            Intrinsics.checkNotNull(healthBubbleView2);
            healthBubbleView2.setVisibility(8);
        }
        if (!z2 || hnh.m("health_sleep_share_preference").g("snore_spo2_complex_risk_bubble_tips") || z3) {
            HealthBubbleView healthBubbleView3 = this.bubbleView;
            Intrinsics.checkNotNull(healthBubbleView3);
            healthBubbleView3.setVisibility(8);
        } else {
            HealthBubbleView healthBubbleView4 = this.bubbleView;
            Intrinsics.checkNotNull(healthBubbleView4);
            healthBubbleView4.setVisibility(0);
        }
    }
}
