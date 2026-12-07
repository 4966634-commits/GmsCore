package com.heytap.health.sleep.disturb.ui;

import android.annotation.SuppressLint;
import android.graphics.DashPathEffect;
import android.graphics.Matrix;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.content.ContextCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.github.mikephil.charting.charts.BarLineChartBase;
import com.github.mikephil.charting.data.BarLineScatterCandleBubbleData;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.highlight.Highlight;
import com.github.mikephil.charting.interfaces.datasets.IBarLineScatterCandleBubbleDataSet;
import com.github.mikephil.charting.listener.ChartTouchListener;
import com.github.mikephil.charting.listener.OnChartValueSelectedListener;
import com.github.mikephil.charting.renderer.XAxisRenderer;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.base.base.BaseFragment;
import com.heytap.health.base.view.recyclercard.RecyclerCardController;
import com.heytap.health.core.widget.charts.components.markerview.CommonMarkerView;
import com.heytap.health.core.widget.charts.data.ChartScrollState;
import com.heytap.health.core.widget.charts.data.TimeUnit;
import com.heytap.health.core.widget.charts.formatter.AxisValueFormatter;
import com.heytap.health.core.widget.charts.formatter.MarkerViewValueFormatter;
import com.heytap.health.core.widget.charts.listener.HealthBarChartTouchListener;
import com.heytap.health.core.widget.charts.listener.HealthChartInterceptListener;
import com.heytap.health.core.widget.charts.listener.SimpleChartGestureListener;
import com.heytap.health.core.widget.charts.renderer.BaseYAxisRenderer;
import com.heytap.health.core.widget.charts.renderer.LineCombinedXAxisRenderer;
import com.heytap.health.core.widget.charts.utils.UIUtil;
import com.heytap.health.health_base.R$color;
import com.heytap.health.sleep.R$layout;
import com.heytap.health.sleep.R$string;
import com.heytap.health.sleep.databinding.HealthSleepFragmentDisturbWeekBinding;
import com.heytap.health.sleep.disturb.bean.DisturbBarData;
import com.heytap.health.sleep.disturb.bean.DisturbCombinedData;
import com.heytap.health.sleep.disturb.bean.RankItem;
import com.heytap.health.sleep.disturb.ui.DisturbWeekFragment;
import com.heytap.health.sleep.disturb.ui.card.RankCard;
import com.heytap.health.sleep.disturb.ui.card.TendencyCard;
import com.heytap.health.sleep.disturb.ui.card.TypeCard;
import com.heytap.health.sleep.disturb.view.DisturbBarChart;
import com.heytap.health.sleep.disturb.viewmodel.DisturbWeekViewModel;
import com.oplus.aiunit.vision.DisturbWeekBean;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fd6;
import com.oplus.aiunit.vision.h55;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.op9;
import com.oplus.aiunit.vision.oth;
import com.oplus.aiunit.vision.pqc;
import com.oplus.aiunit.vision.vgp;
import com.oplus.aiunit.vision.wv8;
import java.time.DayOfWeek;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.temporal.TemporalAdjuster;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0007\u0018\u00002\u00020\u0001:\u0005`abcdB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u0015\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\u0003J\u0017\u0010\u000e\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0010\u0010\u0003J\u001f\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0011H\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0014¢\u0006\u0004\b\u0017\u0010\u0018J+\u0010 \u001a\u00020\u001f2\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\"\u0010\u0003J\u0019\u0010$\u001a\u00020\u00042\b\u0010#\u001a\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u0004H\u0016¢\u0006\u0004\b&\u0010\u0003R\u0016\u0010*\u001a\u00020'8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010.\u001a\u00020+8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b,\u0010-R\u0016\u00102\u001a\u00020/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0016\u00105\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0016\u00107\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00104R\u0016\u00109\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00104R\u0016\u0010;\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u00104R\u0016\u0010=\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u00104R\u0018\u0010A\u001a\u0004\u0018\u00010>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u0016\u0010C\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u00104R\u0016\u0010E\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u00104R\u001a\u0010I\u001a\b\u0012\u0004\u0012\u00020\f0F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010HR\u001a\u0010K\u001a\b\u0012\u0004\u0012\u00020/0F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010HR\u001a\u0010M\u001a\b\u0012\u0004\u0012\u00020\u00160F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010HR \u0010P\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020N0\u00070F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010HR \u0010R\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020N0\u00070F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010HR\u001a\u0010U\u001a\b\u0012\u0004\u0012\u00020S0F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010HR\u0018\u0010Y\u001a\u0004\u0018\u00010V8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010XR\u0016\u0010\\\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010[R\u0014\u0010_\u001a\u00020V8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b]\u0010^¨\u0006e"}, d2 = {"Lcom/heytap/health/sleep/disturb/ui/DisturbWeekFragment;", "Lcom/heytap/health/base/base/BaseFragment;", "<init>", "()V", "", "L0", "Q0", "", "Lcom/heytap/health/sleep/disturb/ui/card/a;", "I0", "()Ljava/util/List;", "b1", "Lcom/oplus/aiunit/vision/lf6;", "weekBean", "X0", "(Lcom/oplus/aiunit/vision/lf6;)V", "T0", "", "startTime", "endTime", "U0", "(JJ)V", "", "h0", "()I", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", TtmlNode.RUBY_CONTAINER, "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onDestroyView", "view", "initView", "(Landroid/view/View;)V", "initData", "Lcom/heytap/health/sleep/disturb/viewmodel/DisturbWeekViewModel;", "n", "Lcom/heytap/health/sleep/disturb/viewmodel/DisturbWeekViewModel;", "viewModel", "Lcom/heytap/health/base/view/recyclercard/RecyclerCardController;", "o", "Lcom/heytap/health/base/view/recyclercard/RecyclerCardController;", "controller", "", TtmlNode.TAG_P, "Z", "isEmpty", "q", "J", "lastStartTime", "r", "lastEndTime", CmcdData.STREAMING_FORMAT_SS, "borderStartTime", "t", "borderEndTime", "u", "currentDayTime", "Lcom/heytap/health/sleep/disturb/ui/DisturbWeekFragment$c;", "v", "Lcom/heytap/health/sleep/disturb/ui/DisturbWeekFragment$c;", "chartTouchListener", "w", "chartLowestVisibleDefaultTime", "x", "chartHighestVisibleDefaultTime", "Landroidx/lifecycle/Observer;", "y", "Landroidx/lifecycle/Observer;", "weekBeanObserver", "z", "updateChartObserver", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "averageDurationObserver", "Lcom/heytap/health/sleep/disturb/bean/RankItem;", "B", "typeCardDataObserver", "C", "appRankCardDataObserver", "Lcom/heytap/health/sleep/disturb/bean/DisturbCombinedData;", "D", "tendencyDataObserver", "Lcom/heytap/health/sleep/databinding/HealthSleepFragmentDisturbWeekBinding;", ExifInterface.LONGITUDE_EAST, "Lcom/heytap/health/sleep/databinding/HealthSleepFragmentDisturbWeekBinding;", "_binding", UserInfo.SEX_FEMALE, "I", "chartSelectedX", "H0", "()Lcom/heytap/health/sleep/databinding/HealthSleepFragmentDisturbWeekBinding;", "binding", "d", "e", "c", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "b", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDisturbWeekFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DisturbWeekFragment.kt\ncom/heytap/health/sleep/disturb/ui/DisturbWeekFragment\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,517:1\n1869#2,2:518\n1869#2,2:520\n1869#2,2:522\n1869#2,2:524\n1869#2,2:526\n*S KotlinDebug\n*F\n+ 1 DisturbWeekFragment.kt\ncom/heytap/health/sleep/disturb/ui/DisturbWeekFragment\n*L\n325#1:518,2\n445#1:520,2\n120#1:522,2\n126#1:524,2\n132#1:526,2\n*E\n"})
/* loaded from: classes11.dex */
public final class DisturbWeekFragment extends BaseFragment {

    /* renamed from: E, reason: from kotlin metadata */
    @Nullable
    public HealthSleepFragmentDisturbWeekBinding _binding;

    /* renamed from: n, reason: from kotlin metadata */
    public DisturbWeekViewModel viewModel;

    /* renamed from: o, reason: from kotlin metadata */
    public RecyclerCardController controller;

    /* renamed from: p, reason: from kotlin metadata */
    public boolean isEmpty;

    /* renamed from: q, reason: from kotlin metadata */
    public long lastStartTime;

    /* renamed from: r, reason: from kotlin metadata */
    public long lastEndTime;

    /* renamed from: s, reason: from kotlin metadata */
    public long borderStartTime;

    /* renamed from: t, reason: from kotlin metadata */
    public long borderEndTime;

    /* renamed from: u, reason: from kotlin metadata */
    public long currentDayTime;

    /* renamed from: v, reason: from kotlin metadata */
    @Nullable
    public c chartTouchListener;

    /* renamed from: w, reason: from kotlin metadata */
    public long chartLowestVisibleDefaultTime;

    /* renamed from: x, reason: from kotlin metadata */
    public long chartHighestVisibleDefaultTime;

    /* renamed from: y, reason: from kotlin metadata */
    @NotNull
    public final Observer<DisturbWeekBean> weekBeanObserver = new Observer() { // from class: com.oplus.aiunit.vision.mf6
        @Override // androidx.lifecycle.Observer
        public final void onChanged(Object obj) {
            DisturbWeekFragment.c1(this.i, (DisturbWeekBean) obj);
        }
    };

    /* renamed from: z, reason: from kotlin metadata */
    @NotNull
    public final Observer<Boolean> updateChartObserver = new Observer() { // from class: com.oplus.aiunit.vision.of6
        @Override // androidx.lifecycle.Observer
        public final void onChanged(Object obj) {
            DisturbWeekFragment.Z0(this.i, ((Boolean) obj).booleanValue());
        }
    };

    /* renamed from: A, reason: from kotlin metadata */
    @NotNull
    public final Observer<Integer> averageDurationObserver = new Observer() { // from class: com.oplus.aiunit.vision.pf6
        @Override // androidx.lifecycle.Observer
        public final void onChanged(Object obj) {
            DisturbWeekFragment.G0(this.i, ((Integer) obj).intValue());
        }
    };

    /* renamed from: B, reason: from kotlin metadata */
    @NotNull
    public final Observer<List<RankItem>> typeCardDataObserver = new Observer() { // from class: com.oplus.aiunit.vision.qf6
        @Override // androidx.lifecycle.Observer
        public final void onChanged(Object obj) {
            DisturbWeekFragment.W0(this.i, (List) obj);
        }
    };

    /* renamed from: C, reason: from kotlin metadata */
    @NotNull
    public final Observer<List<RankItem>> appRankCardDataObserver = new Observer() { // from class: com.oplus.aiunit.vision.rf6
        @Override // androidx.lifecycle.Observer
        public final void onChanged(Object obj) {
            DisturbWeekFragment.F0(this.i, (List) obj);
        }
    };

    /* renamed from: D, reason: from kotlin metadata */
    @NotNull
    public final Observer<DisturbCombinedData> tendencyDataObserver = new Observer() { // from class: com.oplus.aiunit.vision.sf6
        @Override // androidx.lifecycle.Observer
        public final void onChanged(Object obj) {
            DisturbWeekFragment.V0(this.i, (DisturbCombinedData) obj);
        }
    };

    /* renamed from: F, reason: from kotlin metadata */
    public int chartSelectedX = -1;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/heytap/health/sleep/disturb/ui/DisturbWeekFragment$a;", "Lcom/heytap/health/core/widget/charts/listener/SimpleChartGestureListener;", "<init>", "(Lcom/heytap/health/sleep/disturb/ui/DisturbWeekFragment;)V", "Lcom/heytap/health/core/widget/charts/data/ChartScrollState;", "state", "", "onScrollStateChanged", "(Lcom/heytap/health/core/widget/charts/data/ChartScrollState;)V", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class a extends SimpleChartGestureListener {
        public a() {
        }

        @Override // com.heytap.health.core.widget.charts.listener.SimpleChartGestureListener
        public void onScrollStateChanged(@NotNull ChartScrollState state) {
            Intrinsics.checkNotNullParameter(state, "state");
            if (!DisturbWeekFragment.this.isEmpty && state == ChartScrollState.IDLE) {
                DisturbWeekFragment.this.T0();
            }
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\t\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Lcom/heytap/health/sleep/disturb/ui/DisturbWeekFragment$b;", "Lcom/heytap/health/core/widget/charts/formatter/MarkerViewValueFormatter;", "<init>", "()V", "Lcom/github/mikephil/charting/data/Entry;", "entry", "", "getTitleLabel", "(Lcom/github/mikephil/charting/data/Entry;)Ljava/lang/String;", "getContentLabel", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends MarkerViewValueFormatter {
        @Override // com.heytap.health.core.widget.charts.formatter.MarkerViewValueFormatter
        @NotNull
        public String getContentLabel(@Nullable Entry entry) {
            if (entry == null || !(entry.getData() instanceof DisturbBarData)) {
                return "";
            }
            Object data = entry.getData();
            Intrinsics.checkNotNull(data, "null cannot be cast to non-null type com.heytap.health.sleep.disturb.bean.DisturbBarData");
            DisturbBarData disturbBarData = (DisturbBarData) data;
            List<Integer> durations = disturbBarData.getDurations();
            Intrinsics.checkNotNullExpressionValue(durations, "getDurations(...)");
            if (durations.isEmpty()) {
                String strB = fd6.b(0);
                Intrinsics.checkNotNull(strB);
                return strB;
            }
            String string = jf8.a().getString(R$string.health_sleep_disturb_usage_mark);
            Integer num = disturbBarData.getDurations().get(0);
            Intrinsics.checkNotNullExpressionValue(num, "get(...)");
            return string + fd6.b(num.intValue());
        }

        @Override // com.heytap.health.core.widget.charts.formatter.MarkerViewValueFormatter
        @NotNull
        public String getTitleLabel(@Nullable Entry entry) {
            if (entry == null || !(entry.getData() instanceof DisturbBarData)) {
                return "";
            }
            Object data = entry.getData();
            Intrinsics.checkNotNull(data, "null cannot be cast to non-null type com.heytap.health.sleep.disturb.bean.DisturbBarData");
            String strD = op9.d(((DisturbBarData) data).getTimestamp(), "yyyyMMMd");
            Intrinsics.checkNotNullExpressionValue(strD, "localeDateFormat(...)");
            return strD;
        }
    }

    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001BM\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012 \u0010\b\u001a\u001c\u0012\u0016\b\u0001\u0012\u0012\u0012\u000e\b\u0001\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00070\u00060\u0005\u0018\u00010\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u0013\u0010\u0012J\u0015\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/heytap/health/sleep/disturb/ui/DisturbWeekFragment$c;", "Lcom/heytap/health/core/widget/charts/listener/HealthBarChartTouchListener;", "Landroidx/lifecycle/LifecycleOwner;", "owner", "Lcom/github/mikephil/charting/charts/BarLineChartBase;", "Lcom/github/mikephil/charting/data/BarLineScatterCandleBubbleData;", "Lcom/github/mikephil/charting/interfaces/datasets/IBarLineScatterCandleBubbleDataSet;", "Lcom/github/mikephil/charting/data/Entry;", "chart", "Landroid/graphics/Matrix;", "touchMatrix", "", "dragTriggerDistance", "Lcom/heytap/health/core/widget/charts/listener/HealthChartInterceptListener;", "chartInterceptListener", "<init>", "(Landroidx/lifecycle/LifecycleOwner;Lcom/github/mikephil/charting/charts/BarLineChartBase;Landroid/graphics/Matrix;FLcom/heytap/health/core/widget/charts/listener/HealthChartInterceptListener;)V", "getScrollPage", "()F", "getAdjustStopPosition", "", TtmlNode.LEFT, "", "scrollToNextPage", "(Z)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Z)F", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c extends HealthBarChartTouchListener {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(@Nullable LifecycleOwner lifecycleOwner, @Nullable BarLineChartBase<? extends BarLineScatterCandleBubbleData<? extends IBarLineScatterCandleBubbleDataSet<? extends Entry>>> barLineChartBase, @Nullable Matrix matrix, float f, @NotNull HealthChartInterceptListener chartInterceptListener) {
            super(lifecycleOwner, barLineChartBase, matrix, f, chartInterceptListener);
            Intrinsics.checkNotNullParameter(chartInterceptListener, "chartInterceptListener");
            this.slowIsAdjustStopPosition = true;
        }

        public final float a(boolean scrollToNextPage) {
            long epochMilli;
            LocalDate localDateWith;
            T t = this.mChart;
            if (!(t instanceof DisturbBarChart)) {
                return 0.0f;
            }
            Intrinsics.checkNotNull(t, "null cannot be cast to non-null type com.heytap.health.sleep.disturb.view.DisturbBarChart");
            DisturbBarChart disturbBarChart = (DisturbBarChart) t;
            LocalDate localDate = LocalDateTime.ofInstant(Instant.ofEpochMilli((long) ((disturbBarChart.getLowestVisibleX() + disturbBarChart.getXAxisOffset() + disturbBarChart.getBarWidth()) * disturbBarChart.getXAxisTimeUnit().getUnit())), ZoneId.systemDefault()).toLocalDate();
            if (scrollToNextPage) {
                if (this.scrollDirection == this.SCROLL_DIRECTION_RIGHT) {
                    long epochMilli2 = localDate.atStartOfDay().atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
                    DayOfWeek dayOfWeek = DayOfWeek.MONDAY;
                    localDateWith = epochMilli2 == localDate.with((TemporalAdjuster) dayOfWeek).atStartOfDay().atZone(ZoneId.systemDefault()).toInstant().toEpochMilli() ? localDate.minusDays(7L).with((TemporalAdjuster) dayOfWeek) : localDate.with((TemporalAdjuster) dayOfWeek);
                } else {
                    localDateWith = localDate.plusDays(7L).with((TemporalAdjuster) DayOfWeek.MONDAY);
                }
                epochMilli = localDateWith.atStartOfDay().atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
            } else {
                epochMilli = localDate.atStartOfDay().atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
            }
            return (float) ((disturbBarChart.getXAxisTimeUnit().timeStampToUnitDouble(epochMilli) - (disturbBarChart.getBarWidth() / 2)) - disturbBarChart.getXAxisOffset());
        }

        @Override // com.heytap.health.core.widget.charts.listener.HealthBarChartTouchListener
        public float getAdjustStopPosition() {
            return a(false);
        }

        @Override // com.heytap.health.core.widget.charts.listener.HealthBarChartTouchListener
        public float getScrollPage() {
            return a(true);
        }

        public final void scrollToNextPage(boolean left) {
            this.scrollDirection = left ? this.SCROLL_DIRECTION_LEFT : this.SCROLL_DIRECTION_RIGHT;
            scrollToNextPage(this.duration);
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/heytap/health/sleep/disturb/ui/DisturbWeekFragment$d;", "Lcom/heytap/health/core/widget/charts/formatter/AxisValueFormatter;", "Lcom/heytap/health/sleep/disturb/view/DisturbBarChart;", "chart", "<init>", "(Lcom/heytap/health/sleep/disturb/ui/DisturbWeekFragment;Lcom/heytap/health/sleep/disturb/view/DisturbBarChart;)V", "", "visibleIndex", "", "value", "", "getAxisLabel", "(ID)Ljava/lang/String;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/health/sleep/disturb/view/DisturbBarChart;", "getChart", "()Lcom/heytap/health/sleep/disturb/view/DisturbBarChart;", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class d implements AxisValueFormatter {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final DisturbBarChart chart;
        public final /* synthetic */ DisturbWeekFragment b;

        public d(@NotNull DisturbWeekFragment disturbWeekFragment, DisturbBarChart chart) {
            Intrinsics.checkNotNullParameter(chart, "chart");
            this.b = disturbWeekFragment;
            this.chart = chart;
        }

        @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
        @NotNull
        public String getAxisLabel(int visibleIndex, double value) {
            long unit = (long) (value * this.chart.getXAxisTimeUnit().getUnit());
            if (!op9.b(unit, System.currentTimeMillis())) {
                return vgp.e(unit);
            }
            String string = this.b.getString(com.heytap.health.base.R$string.lib_base_chart_today);
            Intrinsics.checkNotNull(string);
            return string;
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/heytap/health/sleep/disturb/ui/DisturbWeekFragment$e;", "Lcom/heytap/health/core/widget/charts/formatter/AxisValueFormatter;", "<init>", "(Lcom/heytap/health/sleep/disturb/ui/DisturbWeekFragment;)V", "", "visibleIndex", "", "value", "", "getAxisLabel", "(ID)Ljava/lang/String;", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class e implements AxisValueFormatter {
        public e() {
        }

        @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
        @NotNull
        public String getAxisLabel(int visibleIndex, double value) {
            if (visibleIndex <= 0) {
                return "";
            }
            String strC = fd6.c((int) value);
            Intrinsics.checkNotNullExpressionValue(strC, "getDurationHourDecimal(...)");
            return strC;
        }
    }

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J#\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"com/heytap/health/sleep/disturb/ui/DisturbWeekFragment$f", "Lcom/github/mikephil/charting/listener/OnChartValueSelectedListener;", "Lcom/github/mikephil/charting/data/Entry;", "e", "Lcom/github/mikephil/charting/highlight/Highlight;", CmcdData.STREAMING_FORMAT_HLS, "", "onValueSelected", "(Lcom/github/mikephil/charting/data/Entry;Lcom/github/mikephil/charting/highlight/Highlight;)V", "onNothingSelected", "()V", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class f implements OnChartValueSelectedListener {
        public f() {
        }

        @Override // com.github.mikephil.charting.listener.OnChartValueSelectedListener
        public void onNothingSelected() {
            DisturbWeekFragment.this.chartSelectedX = -1;
            DisturbWeekFragment.this.b1();
        }

        @Override // com.github.mikephil.charting.listener.OnChartValueSelectedListener
        public void onValueSelected(Entry e, Highlight h) {
            DisturbWeekFragment.this.chartSelectedX = MathKt.roundToInt(e != null ? e.getX() : -1.0f);
            f2b.c("BreathRateActivity", "onValueSelected chartSelectedX=" + DisturbWeekFragment.this.chartSelectedX);
            DisturbWeekFragment.this.b1();
        }
    }

    public static final void F0(DisturbWeekFragment disturbWeekFragment, List appRankList) {
        Intrinsics.checkNotNullParameter(appRankList, "appRankList");
        RecyclerCardController recyclerCardController = disturbWeekFragment.controller;
        if (recyclerCardController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("controller");
            recyclerCardController = null;
        }
        List<com.heytap.health.base.view.recyclercard.a> listK = recyclerCardController.k();
        Intrinsics.checkNotNullExpressionValue(listK, "getCardList(...)");
        for (com.heytap.health.base.view.recyclercard.a aVar : listK) {
            if (aVar instanceof RankCard) {
                ((RankCard) aVar).q(appRankList);
            }
        }
    }

    public static final void G0(DisturbWeekFragment disturbWeekFragment, int i) {
        if (i > 0) {
            disturbWeekFragment.H0().q.setTextSize(1, 14.0f);
            disturbWeekFragment.H0().q.setText(fd6.f(i, 34.0f, 0));
            disturbWeekFragment.H0().j.showLimitLine(i, disturbWeekFragment.getResources().getString(R$string.health_sleep_disturb_average), ContextCompat.getColor(disturbWeekFragment.H0().j.getContext(), R$color.health_base_black_85alpha));
        } else {
            disturbWeekFragment.H0().q.setTextSize(1, 20.0f);
            disturbWeekFragment.H0().q.setText(disturbWeekFragment.getString(com.heytap.health.health_base.R$string.health_base_no_data));
            disturbWeekFragment.H0().j.getAxisRight().removeAllLimitLines();
            disturbWeekFragment.H0().j.invalidate();
        }
    }

    private final List<com.heytap.health.sleep.disturb.ui.card.a> I0() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new RankCard(this.lastStartTime, this.lastEndTime, 1));
        arrayList.add(new TendencyCard(TendencyCard.Type.FALL_SLEEP));
        arrayList.add(new TendencyCard(TendencyCard.Type.DURATION));
        return arrayList;
    }

    private final void L0() {
        this.chartTouchListener = new c(this, H0().j, H0().j.getViewPortHandler().getMatrixTouch(), 3.0f, new HealthChartInterceptListener() { // from class: com.oplus.aiunit.vision.wf6
            @Override // com.heytap.health.core.widget.charts.listener.HealthChartInterceptListener
            public final void onVerticalIntercept() {
                DisturbWeekFragment.M0(this.a);
            }
        });
        final DisturbBarChart disturbBarChart = H0().j;
        disturbBarChart.setStyle(DisturbBarChart.Style.WEEK);
        disturbBarChart.setXAxisLabelCount(7);
        disturbBarChart.setShowYAxisStartLine(true);
        disturbBarChart.setShowYAxisEndLine(true);
        disturbBarChart.setShowBarRoundTop(false);
        disturbBarChart.getAxisRight().setYOffset(10.0f);
        disturbBarChart.getAxisLeft().setYOffset(10.0f);
        disturbBarChart.getAxisRight().setXOffset(6.0f);
        disturbBarChart.setUseDefaultLabelPosition(true);
        disturbBarChart.setYLabelsIndent(true);
        disturbBarChart.enableSkipBarWidthOffset();
        disturbBarChart.getXAxis().setGridDashedLine(new DashPathEffect(new float[]{UIUtil.dip(disturbBarChart.getContext(), 3.67f), UIUtil.dip(disturbBarChart.getContext(), 3.67f)}, 0.0f));
        disturbBarChart.getAxisLeft().setGridDashedLine(new DashPathEffect(new float[]{UIUtil.dip(disturbBarChart.getContext(), 3.67f), UIUtil.dip(disturbBarChart.getContext(), 3.67f)}, 0.0f));
        disturbBarChart.getAxisRight().setGridDashedLine(new DashPathEffect(new float[]{UIUtil.dip(disturbBarChart.getContext(), 3.67f), UIUtil.dip(disturbBarChart.getContext(), 3.67f)}, 0.0f));
        disturbBarChart.setXAxisTimeUnit(TimeUnit.DAY);
        disturbBarChart.setRadius(0.0f);
        disturbBarChart.setBarWidth(0.4f);
        disturbBarChart.getXAxis().setGranularity(1.0f);
        disturbBarChart.setExtraTopOffset(55.0f);
        disturbBarChart.setHighlightFullBarEnabled(true);
        Intrinsics.checkNotNull(disturbBarChart);
        disturbBarChart.setXAxisValueFormatter(new d(this, disturbBarChart));
        disturbBarChart.setYAxisValueFormatter(new e());
        c cVar = this.chartTouchListener;
        Intrinsics.checkNotNull(cVar);
        disturbBarChart.setOnTouchListener((ChartTouchListener) cVar);
        BaseYAxisRenderer.LinePosition linePosition = BaseYAxisRenderer.LinePosition.CUSTOM_DP;
        disturbBarChart.setGridLineEndPos(linePosition, 16.0f);
        disturbBarChart.setGridLineStartPos(linePosition, 0.0f);
        disturbBarChart.setOnChartGestureListener(new a());
        disturbBarChart.setMarker(new CommonMarkerView(requireContext(), new b()));
        disturbBarChart.setOffsets(12.0f, 0.0f, 54.0f, 0.0f);
        disturbBarChart.post(new Runnable() { // from class: com.oplus.aiunit.vision.nf6
            @Override // java.lang.Runnable
            public final void run() {
                DisturbWeekFragment.P0(disturbBarChart, this);
            }
        });
        disturbBarChart.setOnChartValueSelectedListener(new f());
    }

    public static final void M0(DisturbWeekFragment disturbWeekFragment) {
        disturbWeekFragment.H0().j.getParent().requestDisallowInterceptTouchEvent(false);
    }

    public static final void P0(DisturbBarChart disturbBarChart, DisturbWeekFragment disturbWeekFragment) {
        if (disturbBarChart.getRendererXAxis() instanceof LineCombinedXAxisRenderer) {
            float[] fArr = {0.0f, disturbWeekFragment.H0().j.getWidth() - oth.a(disturbBarChart.getContext(), 54.0f)};
            float[] fArr2 = {0.0f, disturbWeekFragment.H0().j.getWidth()};
            XAxisRenderer rendererXAxis = disturbBarChart.getRendererXAxis();
            Intrinsics.checkNotNull(rendererXAxis, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.renderer.LineCombinedXAxisRenderer");
            ((LineCombinedXAxisRenderer) rendererXAxis).setGridLinePos(fArr);
            XAxisRenderer rendererXAxis2 = disturbBarChart.getRendererXAxis();
            Intrinsics.checkNotNull(rendererXAxis2, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.renderer.LineCombinedXAxisRenderer");
            ((LineCombinedXAxisRenderer) rendererXAxis2).setAxisLineStartEndPos(fArr2);
        }
    }

    private final void Q0() {
        H0().p.m(getContext(), H0().o);
    }

    public static final void R0(DisturbWeekFragment disturbWeekFragment, View view) {
        c cVar = disturbWeekFragment.chartTouchListener;
        Intrinsics.checkNotNull(cVar);
        cVar.scrollToNextPage(false);
        pqc.a().a("moduleid", 3).a("position1", 1).b();
    }

    public static final void S0(DisturbWeekFragment disturbWeekFragment, View view) {
        c cVar = disturbWeekFragment.chartTouchListener;
        Intrinsics.checkNotNull(cVar);
        cVar.scrollToNextPage(true);
        pqc.a().a("moduleid", 3).a("position1", 2).b();
    }

    @SuppressLint({"SetTextI18n"})
    private final void U0(long startTime, long endTime) {
        H0().r.setText(op9.d(startTime, "MMMd") + "-" + op9.d(endTime, "MMMd"));
        if (LocalDateTime.ofInstant(Instant.ofEpochMilli(startTime), ZoneId.systemDefault()).toLocalDate().getYear() == LocalDateTime.ofInstant(Instant.ofEpochMilli(System.currentTimeMillis()), ZoneId.systemDefault()).toLocalDate().getYear()) {
            H0().r.setText(op9.d(startTime, "MMMd") + "-" + op9.d(endTime, "MMMd"));
        } else {
            H0().r.setText(op9.d(startTime, "yyyMMMd") + "-" + op9.d(endTime, "yyyMMMd"));
        }
        H0().k.setVisibility(startTime <= this.borderStartTime ? 8 : 0);
        H0().l.setVisibility(endTime >= this.borderEndTime ? 8 : 0);
    }

    public static final void V0(DisturbWeekFragment disturbWeekFragment, DisturbCombinedData combinedData) {
        Intrinsics.checkNotNullParameter(combinedData, "combinedData");
        RecyclerCardController recyclerCardController = disturbWeekFragment.controller;
        if (recyclerCardController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("controller");
            recyclerCardController = null;
        }
        List<com.heytap.health.base.view.recyclercard.a> listK = recyclerCardController.k();
        Intrinsics.checkNotNullExpressionValue(listK, "getCardList(...)");
        for (com.heytap.health.base.view.recyclercard.a aVar : listK) {
            if (aVar instanceof TendencyCard) {
                ((TendencyCard) aVar).s(combinedData);
            }
        }
    }

    public static final void W0(DisturbWeekFragment disturbWeekFragment, List typeRankList) {
        Intrinsics.checkNotNullParameter(typeRankList, "typeRankList");
        RecyclerCardController recyclerCardController = disturbWeekFragment.controller;
        if (recyclerCardController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("controller");
            recyclerCardController = null;
        }
        List<com.heytap.health.base.view.recyclercard.a> listK = recyclerCardController.k();
        Intrinsics.checkNotNullExpressionValue(listK, "getCardList(...)");
        for (com.heytap.health.base.view.recyclercard.a aVar : listK) {
            if (aVar instanceof TypeCard) {
                ((TypeCard) aVar).o(typeRankList);
            }
        }
    }

    public static final void Z0(final DisturbWeekFragment disturbWeekFragment, boolean z) {
        if (z) {
            disturbWeekFragment.H0().j.l(disturbWeekFragment.chartLowestVisibleDefaultTime, disturbWeekFragment.chartHighestVisibleDefaultTime);
            disturbWeekFragment.H0().j.moveToDataX(disturbWeekFragment.H0().j.getXAxisTimeUnit().timeStampToUnitDouble(disturbWeekFragment.chartLowestVisibleDefaultTime) - (disturbWeekFragment.H0().j.getBarWidth() / 2));
            disturbWeekFragment.H0().j.postDelayed(new Runnable() { // from class: com.oplus.aiunit.vision.vf6
                @Override // java.lang.Runnable
                public final void run() {
                    DisturbWeekFragment.a1(this.i);
                }
            }, 100L);
        }
    }

    public static final void a1(DisturbWeekFragment disturbWeekFragment) {
        disturbWeekFragment.H0().j.setVisibility(0);
        disturbWeekFragment.H0().m.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b1() {
        DisturbBarChart chartUsageWeek = H0().j;
        Intrinsics.checkNotNullExpressionValue(chartUsageWeek, "chartUsageWeek");
        float fCeil = (float) Math.ceil(chartUsageWeek.getLowestVisibleX());
        float fFloor = (float) Math.floor(chartUsageWeek.getHighestVisibleX());
        f2b.c("DisturbWeekFragment", "updateRangeValueVisible low=" + fCeil + "; high=" + fFloor + "; chartSelectedX=" + this.chartSelectedX + " ");
        int i = this.chartSelectedX;
        boolean z = i >= 0 && ((float) i) >= fCeil && ((float) i) <= fFloor;
        float alpha = H0().q.getAlpha();
        float f2 = z ? 0.0f : 1.0f;
        if (alpha == f2) {
            return;
        }
        H0().s.setAlpha(f2);
        H0().q.setAlpha(f2);
    }

    public static final void c1(DisturbWeekFragment disturbWeekFragment, DisturbWeekBean it) {
        Intrinsics.checkNotNullParameter(it, "it");
        disturbWeekFragment.X0(it);
    }

    public final HealthSleepFragmentDisturbWeekBinding H0() {
        HealthSleepFragmentDisturbWeekBinding healthSleepFragmentDisturbWeekBinding = this._binding;
        Intrinsics.checkNotNull(healthSleepFragmentDisturbWeekBinding);
        return healthSleepFragmentDisturbWeekBinding;
    }

    public final void T0() {
        long lowestVisibleValueX = (long) ((H0().j.getLowestVisibleValueX() + H0().j.getBarWidth()) * H0().j.getXAxisTimeUnit().getUnit());
        long highestVisibleValueX = (long) (H0().j.getHighestVisibleValueX() * H0().j.getXAxisTimeUnit().getUnit());
        long epochMilli = LocalDateTime.ofInstant(Instant.ofEpochMilli(lowestVisibleValueX), ZoneId.systemDefault()).toLocalDate().atStartOfDay().atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
        long epochMilli2 = LocalDateTime.ofInstant(Instant.ofEpochMilli(highestVisibleValueX), ZoneId.systemDefault()).toLocalDate().atStartOfDay().plusDays(1L).atZone(ZoneId.systemDefault()).toInstant().toEpochMilli() - 1;
        if (this.lastStartTime == epochMilli && this.lastEndTime == epochMilli2) {
            return;
        }
        this.lastStartTime = epochMilli;
        this.lastEndTime = epochMilli2;
        U0(epochMilli, epochMilli2);
        b1();
        DisturbWeekViewModel disturbWeekViewModel = this.viewModel;
        RecyclerCardController recyclerCardController = null;
        if (disturbWeekViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            disturbWeekViewModel = null;
        }
        disturbWeekViewModel.I(epochMilli, epochMilli2);
        H0().j.l(epochMilli, epochMilli2);
        RecyclerCardController recyclerCardController2 = this.controller;
        if (recyclerCardController2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("controller");
        } else {
            recyclerCardController = recyclerCardController2;
        }
        List<com.heytap.health.base.view.recyclercard.a> listK = recyclerCardController.k();
        Intrinsics.checkNotNullExpressionValue(listK, "getCardList(...)");
        for (com.heytap.health.base.view.recyclercard.a aVar : listK) {
            if (aVar instanceof RankCard) {
                ((RankCard) aVar).r(epochMilli, epochMilli2);
            }
        }
        if (this.lastStartTime > this.borderStartTime) {
            H0().k.setVisibility(0);
            H0().k.setClickable(true);
        } else {
            H0().k.setVisibility(4);
            H0().k.setClickable(false);
        }
        if (this.lastEndTime < this.borderEndTime) {
            H0().l.setVisibility(0);
            H0().l.setClickable(true);
        } else {
            H0().l.setVisibility(4);
            H0().l.setClickable(false);
        }
    }

    public final void X0(DisturbWeekBean weekBean) {
        boolean showEmptyChart = weekBean.getShowEmptyChart();
        this.isEmpty = showEmptyChart;
        if (showEmptyChart) {
            H0().k.setVisibility(4);
            H0().k.setClickable(false);
            H0().l.setVisibility(4);
            H0().l.setClickable(false);
        }
        this.borderStartTime = weekBean.getChartStartTime();
        DisturbBarChart disturbBarChart = H0().j;
        disturbBarChart.setTimeXAxisMinimum(disturbBarChart.getXAxisTimeUnit().timeStampToUnitDouble(this.borderStartTime));
        disturbBarChart.setTimeXAxisMaximum(disturbBarChart.getXAxisTimeUnit().timeStampToUnitDouble(this.borderEndTime));
        disturbBarChart.moveToDataX(disturbBarChart.getXAxisTimeUnit().timeStampToUnitDouble(this.borderEndTime) - (H0().j.getBarWidth() / 2));
        disturbBarChart.setVisibleXRange(6.0f, 6.0f);
        disturbBarChart.setDisturbBarData(weekBean.a());
        DisturbWeekViewModel disturbWeekViewModel = this.viewModel;
        RecyclerCardController recyclerCardController = null;
        if (disturbWeekViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            disturbWeekViewModel = null;
        }
        disturbWeekViewModel.I(this.chartLowestVisibleDefaultTime, this.chartHighestVisibleDefaultTime);
        U0(this.chartLowestVisibleDefaultTime, this.chartHighestVisibleDefaultTime);
        RecyclerCardController recyclerCardController2 = this.controller;
        if (recyclerCardController2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("controller");
        } else {
            recyclerCardController = recyclerCardController2;
        }
        List<com.heytap.health.base.view.recyclercard.a> listK = recyclerCardController.k();
        Intrinsics.checkNotNullExpressionValue(listK, "getCardList(...)");
        for (com.heytap.health.base.view.recyclercard.a aVar : listK) {
            if (aVar instanceof RankCard) {
                ((RankCard) aVar).r(this.chartLowestVisibleDefaultTime, this.chartHighestVisibleDefaultTime);
            }
        }
    }

    @Override // com.heytap.health.base.base.BaseFragment
    /* renamed from: h0 */
    public int getAndroidx.media3.extractor.text.ttml.TtmlNode.TAG_LAYOUT java.lang.String() {
        return R$layout.health_sleep_fragment_disturb_week;
    }

    @Override // com.heytap.health.base.base.BaseFragment
    public void initData() {
        this.borderStartTime = requireActivity().getIntent().getLongExtra("border_start_time", System.currentTimeMillis());
        this.borderEndTime = requireActivity().getIntent().getLongExtra("border_end_time", System.currentTimeMillis());
        this.currentDayTime = requireActivity().getIntent().getLongExtra("current_day_time", System.currentTimeMillis());
        this.borderStartTime = h55.r(this.borderStartTime);
        long jL = h55.l(this.borderEndTime);
        this.borderEndTime = jL;
        long epochMilli = LocalDateTime.ofInstant(Instant.ofEpochMilli(jL), ZoneId.systemDefault()).toLocalDate().minusDays(6L).atStartOfDay().atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
        wv8 wv8Var = wv8.a;
        long jB = wv8Var.b(wv8Var.n(this.currentDayTime));
        this.chartLowestVisibleDefaultTime = jB;
        if (jB > epochMilli) {
            this.chartLowestVisibleDefaultTime = epochMilli;
        }
        ZoneId zoneIdSystemDefault = ZoneId.systemDefault();
        this.chartHighestVisibleDefaultTime = LocalDateTime.of(LocalDateTime.ofInstant(Instant.ofEpochMilli(this.chartLowestVisibleDefaultTime), zoneIdSystemDefault).toLocalDate().plusDays(6L), LocalTime.MAX).atZone(zoneIdSystemDefault).toInstant().toEpochMilli();
        DisturbWeekViewModel disturbWeekViewModel = this.viewModel;
        if (disturbWeekViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            disturbWeekViewModel = null;
        }
        disturbWeekViewModel.K(this.borderStartTime, this.borderEndTime);
    }

    @Override // com.heytap.health.base.base.BaseFragment
    public void initView(@Nullable View view) {
        DisturbWeekViewModel disturbWeekViewModel = (DisturbWeekViewModel) new ViewModelProvider(this).get(DisturbWeekViewModel.class);
        this.viewModel = disturbWeekViewModel;
        DisturbWeekViewModel disturbWeekViewModel2 = null;
        if (disturbWeekViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            disturbWeekViewModel = null;
        }
        disturbWeekViewModel.U().observe(this, this.weekBeanObserver);
        DisturbWeekViewModel disturbWeekViewModel3 = this.viewModel;
        if (disturbWeekViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            disturbWeekViewModel3 = null;
        }
        disturbWeekViewModel3.P().observe(this, this.averageDurationObserver);
        DisturbWeekViewModel disturbWeekViewModel4 = this.viewModel;
        if (disturbWeekViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            disturbWeekViewModel4 = null;
        }
        disturbWeekViewModel4.T().observe(this, this.typeCardDataObserver);
        DisturbWeekViewModel disturbWeekViewModel5 = this.viewModel;
        if (disturbWeekViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            disturbWeekViewModel5 = null;
        }
        disturbWeekViewModel5.O().observe(this, this.appRankCardDataObserver);
        DisturbWeekViewModel disturbWeekViewModel6 = this.viewModel;
        if (disturbWeekViewModel6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            disturbWeekViewModel2 = disturbWeekViewModel6;
        }
        disturbWeekViewModel2.R().observe(this, this.tendencyDataObserver);
        H0().j.getUpdateChartLiveData().observe(this, this.updateChartObserver);
        L0();
        H0().n.setLayoutManager(new LinearLayoutManager(getContext()) { // from class: com.heytap.health.sleep.disturb.ui.DisturbWeekFragment.initView.1
            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public boolean canScrollVertically() {
                return false;
            }
        });
        RecyclerCardController recyclerCardController = new RecyclerCardController(requireContext(), H0().n);
        this.controller = recyclerCardController;
        recyclerCardController.j(I0());
        H0().k.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.tf6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                DisturbWeekFragment.R0(this.i, view2);
            }
        });
        H0().l.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.uf6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                DisturbWeekFragment.S0(this.i, view2);
            }
        });
        Q0();
    }

    @Override // com.heytap.health.base.base.BaseFragment, androidx.fragment.app.Fragment
    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this._binding = HealthSleepFragmentDisturbWeekBinding.c(inflater, container, false);
        LinearLayout root = H0().getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // com.heytap.health.base.base.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this._binding = null;
    }
}
