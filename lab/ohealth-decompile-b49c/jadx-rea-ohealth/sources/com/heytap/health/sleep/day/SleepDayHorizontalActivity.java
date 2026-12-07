package com.heytap.health.sleep.day;

import android.R;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.github.mikephil.charting.data.CombinedData;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.highlight.Highlight;
import com.github.mikephil.charting.renderer.YAxisRenderer;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.core.widget.charts.SleepCombinedChart;
import com.heytap.health.core.widget.charts.components.markerview.CommonMarkerView;
import com.heytap.health.core.widget.charts.data.ChartScrollState;
import com.heytap.health.core.widget.charts.data.SleepDailyEntry;
import com.heytap.health.core.widget.charts.data.SleepUnitData;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import com.heytap.health.core.widget.charts.formatter.AxisValueFormatter;
import com.heytap.health.core.widget.charts.formatter.MarkerViewValueFormatter;
import com.heytap.health.core.widget.charts.listener.SimpleChartGestureListener;
import com.heytap.health.core.widget.charts.renderer.LineCombinedChartYAxisRenderer;
import com.heytap.health.health.family.FamilyMoreDataDetailConfigBean;
import com.heytap.health.health_base.R$color;
import com.heytap.health.sleep.R$drawable;
import com.heytap.health.sleep.R$id;
import com.heytap.health.sleep.R$string;
import com.heytap.health.sleep.bean.SleepDayBean;
import com.heytap.health.sleep.databinding.HealthSleepActDayHorizontalBinding;
import com.heytap.health.sleep.day.SleepDayHorizontalActivity;
import com.heytap.health.sleep.day.viewmodel.SleepDayViewModel;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.j55;
import com.oplus.aiunit.vision.kui;
import com.oplus.aiunit.vision.nk8;
import com.oplus.aiunit.vision.pqc;
import com.oplus.aiunit.vision.wv8;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\u0004J\u000f\u0010\t\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\t\u0010\u0004J\u000f\u0010\n\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\n\u0010\u0004J\u0019\u0010\r\u001a\u00020\u00052\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0013\u0010\u0011J\u000f\u0010\u0014\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0014\u0010\u0011J\r\u0010\u0015\u001a\u00020\u0005¢\u0006\u0004\b\u0015\u0010\u0004J\u0019\u0010\u0018\u001a\u00020\u00052\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010\"\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b\"\u0010#J\u001f\u0010%\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010$\u001a\u00020\u000fH\u0002¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u0005H\u0002¢\u0006\u0004\b'\u0010\u0004R\u0014\u0010+\u001a\u00020(8\u0002X\u0082D¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010.\u001a\u00020\u001e8\u0002X\u0082D¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u00100\u001a\u00020\u001e8\u0002X\u0082D¢\u0006\u0006\n\u0004\b/\u0010-R$\u00104\u001a\u0010\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001e\u0018\u0001018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u00108\u001a\u0002058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0016\u0010:\u001a\u0002058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u00107R\u0016\u0010<\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010-R\u0018\u0010@\u001a\u0004\u0018\u00010=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\u0016\u0010C\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\u0018\u0010G\u001a\u0004\u0018\u00010D8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u0018\u0010K\u001a\u0004\u0018\u00010H8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010JR\u0018\u0010O\u001a\u0004\u0018\u00010L8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010NR\u0018\u0010R\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010QR\u0016\u0010S\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010BR\u0016\u0010U\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010BR\u0018\u0010Y\u001a\u0004\u0018\u00010V8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010XR\u0016\u0010]\u001a\u00020Z8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b[\u0010\\¨\u0006^"}, d2 = {"Lcom/heytap/health/sleep/day/SleepDayHorizontalActivity;", "Lcom/heytap/health/base/base/BaseActivity;", "Landroid/view/View$OnClickListener;", "<init>", "()V", "", "va", "Da", "initView", "za", "Ba", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "", "allowViewSizeControl", "()Z", "isNeedSetPortrait", "isNeedSetLandscape", "isNavigationBarColorTransparent", "Ga", "Landroid/view/View;", "v", "onClick", "(Landroid/view/View;)V", "Landroid/view/MotionEvent;", "motionEvent", "Fa", "(Landroid/view/MotionEvent;)V", "", "type", "Landroid/widget/TextView;", "view", "xa", "(ILandroid/widget/TextView;)V", "checked", "Ha", "(IZ)V", "ya", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Ljava/lang/String;", "TAG", "j", "I", "SPO2_TYPE", "k", "HEART_RATE_TYPE", "", CmcdData.STREAM_TYPE_LIVE, "Ljava/util/Map;", "sleepDrawModelMap", "", CmcdData.OBJECT_TYPE_MANIFEST, "J", "curDayStartTime", "n", "curDayEndTime", "o", "lineDrawModel", "Lcom/oplus/aiunit/vision/kui;", TtmlNode.TAG_P, "Lcom/oplus/aiunit/vision/kui;", "sleepAssembleBean", "q", "Z", "isIWatch", "Lcom/heytap/health/sleep/day/viewmodel/SleepDayViewModel;", "r", "Lcom/heytap/health/sleep/day/viewmodel/SleepDayViewModel;", "viewModel", "Lcom/coui/appcompat/toolbar/COUIToolbar;", CmcdData.STREAMING_FORMAT_SS, "Lcom/coui/appcompat/toolbar/COUIToolbar;", "toolbar", "Landroid/widget/LinearLayout;", "t", "Landroid/widget/LinearLayout;", "mLoadingLayout", "u", "Landroid/widget/TextView;", "tvSleepTitle", "noHeartRateData", "w", "noSpo2Data", "Lcom/heytap/health/health/family/FamilyMoreDataDetailConfigBean;", "x", "Lcom/heytap/health/health/family/FamilyMoreDataDetailConfigBean;", "familyDetailConfig", "Lcom/heytap/health/sleep/databinding/HealthSleepActDayHorizontalBinding;", "y", "Lcom/heytap/health/sleep/databinding/HealthSleepActDayHorizontalBinding;", "binding", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class SleepDayHorizontalActivity extends BaseActivity implements View.OnClickListener {

    /* renamed from: l, reason: from kotlin metadata */
    @Nullable
    public Map<Integer, Integer> sleepDrawModelMap;

    /* renamed from: m, reason: from kotlin metadata */
    public long curDayStartTime;

    /* renamed from: n, reason: from kotlin metadata */
    public long curDayEndTime;

    /* renamed from: o, reason: from kotlin metadata */
    public int lineDrawModel;

    /* renamed from: p, reason: from kotlin metadata */
    @Nullable
    public kui sleepAssembleBean;

    /* renamed from: q, reason: from kotlin metadata */
    public boolean isIWatch;

    /* renamed from: r, reason: from kotlin metadata */
    @Nullable
    public SleepDayViewModel viewModel;

    /* renamed from: s, reason: from kotlin metadata */
    @Nullable
    public COUIToolbar toolbar;

    /* renamed from: t, reason: from kotlin metadata */
    @Nullable
    public LinearLayout mLoadingLayout;

    /* renamed from: u, reason: from kotlin metadata */
    @Nullable
    public TextView tvSleepTitle;

    /* renamed from: x, reason: from kotlin metadata */
    @Nullable
    public FamilyMoreDataDetailConfigBean familyDetailConfig;

    /* renamed from: y, reason: from kotlin metadata */
    public HealthSleepActDayHorizontalBinding binding;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final String TAG = "SleepDayHorizontal";

    /* renamed from: j, reason: from kotlin metadata */
    public final int SPO2_TYPE = 6;

    /* renamed from: k, reason: from kotlin metadata */
    public final int HEART_RATE_TYPE = 7;

    /* renamed from: v, reason: from kotlin metadata */
    public boolean noHeartRateData = true;

    /* renamed from: w, reason: from kotlin metadata */
    public boolean noSpo2Data = true;

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000b\u0010\n¨\u0006\f"}, d2 = {"com/heytap/health/sleep/day/SleepDayHorizontalActivity$a", "Lcom/heytap/health/core/widget/charts/listener/SimpleChartGestureListener;", "Lcom/heytap/health/core/widget/charts/data/ChartScrollState;", "state", "", "onScrollStateChanged", "(Lcom/heytap/health/core/widget/charts/data/ChartScrollState;)V", "Landroid/view/MotionEvent;", "motionEvent", "onChartSingleTapped", "(Landroid/view/MotionEvent;)V", "onChartLongPressed", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a extends SimpleChartGestureListener {
        public a() {
        }

        @Override // com.heytap.health.core.widget.charts.listener.SimpleChartGestureListener, com.github.mikephil.charting.listener.OnChartGestureListener
        public void onChartLongPressed(MotionEvent motionEvent) {
            Intrinsics.checkNotNullParameter(motionEvent, "motionEvent");
            super.onChartLongPressed(motionEvent);
            SleepDayHorizontalActivity.this.Fa(motionEvent);
        }

        @Override // com.heytap.health.core.widget.charts.listener.SimpleChartGestureListener, com.github.mikephil.charting.listener.OnChartGestureListener
        public void onChartSingleTapped(MotionEvent motionEvent) {
            Intrinsics.checkNotNullParameter(motionEvent, "motionEvent");
            super.onChartSingleTapped(motionEvent);
            SleepDayHorizontalActivity.this.Fa(motionEvent);
        }

        @Override // com.heytap.health.core.widget.charts.listener.SimpleChartGestureListener
        public void onScrollStateChanged(ChartScrollState state) {
            Intrinsics.checkNotNullParameter(state, "state");
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"com/heytap/health/sleep/day/SleepDayHorizontalActivity$b", "Lcom/heytap/health/core/widget/charts/formatter/MarkerViewValueFormatter;", "Lcom/github/mikephil/charting/data/Entry;", "entry", "", "getTitleLabel", "(Lcom/github/mikephil/charting/data/Entry;)Ljava/lang/String;", "getContentLabel", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends MarkerViewValueFormatter {
        public b() {
        }

        @Override // com.heytap.health.core.widget.charts.formatter.MarkerViewValueFormatter
        public String getContentLabel(Entry entry) {
            Intrinsics.checkNotNullParameter(entry, "entry");
            if (!(entry.getData() instanceof SleepUnitData)) {
                return "";
            }
            Object data = entry.getData();
            Intrinsics.checkNotNull(data, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.data.SleepUnitData");
            SleepUnitData sleepUnitData = (SleepUnitData) data;
            StringBuilder sb = new StringBuilder();
            int type = sleepUnitData.getType();
            if (type == 1) {
                sb.append(SleepDayHorizontalActivity.this.getBaseContext().getString(R$string.health_sleep_deep));
            } else if (type == 2) {
                sb.append(SleepDayHorizontalActivity.this.getBaseContext().getString(R$string.health_sleep_light));
            } else if (type == 3) {
                sb.append(SleepDayHorizontalActivity.this.getBaseContext().getString(R$string.health_sleep_rem_full_name));
            } else if (type == 4) {
                sb.append(SleepDayHorizontalActivity.this.getBaseContext().getString(R$string.health_sleep_awake));
            }
            sb.append(j55.b(sleepUnitData.getDuration() / 60000));
            if (SleepDayHorizontalActivity.this.lineDrawModel == 1 && sleepUnitData.getHeartRateLowY() > 0.0f && sleepUnitData.getHeartRateHeightY() > 0.0f) {
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String string = SleepDayHorizontalActivity.this.getString(R$string.health_sleep_heart_rate_format);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                String str = String.format(string, Arrays.copyOf(new Object[]{String.valueOf((int) sleepUnitData.getHeartRateLowY()), String.valueOf((int) sleepUnitData.getHeartRateHeightY())}, 2));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                sb.append(str);
            } else if (SleepDayHorizontalActivity.this.lineDrawModel == 2 && sleepUnitData.getSpo2LowY() > 0.0f && sleepUnitData.getSpo2HeightY() > 0.0f) {
                StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
                String string2 = SleepDayHorizontalActivity.this.getString(R$string.health_sleep_spo2_format);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                String str2 = String.format(string2, Arrays.copyOf(new Object[]{String.valueOf((int) sleepUnitData.getSpo2LowY()), String.valueOf((int) sleepUnitData.getSpo2HeightY())}, 2));
                Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                sb.append(str2);
            }
            String string3 = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
            return string3;
        }

        @Override // com.heytap.health.core.widget.charts.formatter.MarkerViewValueFormatter
        public String getTitleLabel(Entry entry) {
            Intrinsics.checkNotNullParameter(entry, "entry");
            if (!(entry.getData() instanceof SleepUnitData)) {
                return "";
            }
            Object data = entry.getData();
            Intrinsics.checkNotNull(data, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.data.SleepUnitData");
            SleepUnitData sleepUnitData = (SleepUnitData) data;
            if (!sleepUnitData.isStageSleepEnd()) {
                f2b.c("SlidingSleepDailyChart", "no isStageSleepEnd");
                wv8 wv8Var = wv8.a;
                return wv8Var.x(sleepUnitData.getTimestamp(), "HH:mm") + "-" + wv8Var.x(sleepUnitData.getTimestamp() + sleepUnitData.getDuration(), "HH:mm");
            }
            f2b.c("SlidingSleepDailyChart", "isStageSleepEnd");
            long timestamp = sleepUnitData.getTimestamp() + sleepUnitData.getDuration();
            if (!SleepDayHorizontalActivity.this.isIWatch) {
                timestamp -= 60000;
            }
            wv8 wv8Var2 = wv8.a;
            return wv8Var2.x(sleepUnitData.getTimestamp(), "HH:mm") + "-" + wv8Var2.x(timestamp, "HH:mm");
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class c implements Observer, FunctionAdapter {
        public final /* synthetic */ Function1 i;

        public c(Function1 function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.i = function;
        }

        public final boolean equals(@Nullable Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        @NotNull
        public final Function<?> getFunctionDelegate() {
            return this.i;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.i.invoke(obj);
        }
    }

    public static final String Aa(SleepDayHorizontalActivity sleepDayHorizontalActivity, int i, double d) {
        SleepDayBean sleepDayData;
        SleepDayBean sleepDayData2;
        if (i == 0) {
            wv8 wv8Var = wv8.a;
            kui kuiVar = sleepDayHorizontalActivity.sleepAssembleBean;
            return wv8Var.x((kuiVar == null || (sleepDayData2 = kuiVar.getSleepDayData()) == null) ? sleepDayHorizontalActivity.curDayStartTime : sleepDayData2.getStartSleepTime(), "HH:mm");
        }
        long j = sleepDayHorizontalActivity.curDayEndTime;
        kui kuiVar2 = sleepDayHorizontalActivity.sleepAssembleBean;
        long endSleepTime = (kuiVar2 == null || (sleepDayData = kuiVar2.getSleepDayData()) == null) ? 0L : sleepDayData.getEndSleepTime();
        if (endSleepTime > 0) {
            j = !sleepDayHorizontalActivity.isIWatch ? endSleepTime - 60000 : endSleepTime;
        }
        return wv8.a.x(j, "HH:mm");
    }

    private final void Ba() {
        this.curDayStartTime = getIntent().getLongExtra("startTime", 0L);
        long longExtra = getIntent().getLongExtra("endTime", 0L);
        this.curDayEndTime = longExtra;
        if (this.curDayStartTime <= 0 || longExtra <= 0) {
            f2b.g(this.TAG, "parameter error!");
            finish();
            return;
        }
        LinearLayout linearLayout = this.mLoadingLayout;
        Intrinsics.checkNotNull(linearLayout);
        linearLayout.setVisibility(0);
        HealthSleepActDayHorizontalBinding healthSleepActDayHorizontalBinding = this.binding;
        if (healthSleepActDayHorizontalBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            healthSleepActDayHorizontalBinding = null;
        }
        healthSleepActDayHorizontalBinding.q.setVisibility(4);
        SleepDayViewModel sleepDayViewModel = (SleepDayViewModel) new ViewModelProvider(this).get(SleepDayViewModel.class);
        this.viewModel = sleepDayViewModel;
        Intrinsics.checkNotNull(sleepDayViewModel);
        sleepDayViewModel.C(this.curDayStartTime, this.curDayEndTime).observe(this, new c(new Function1() { // from class: com.oplus.aiunit.vision.x0j
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SleepDayHorizontalActivity.Ca(this.i, (kui) obj);
            }
        }));
    }

    public static final Unit Ca(SleepDayHorizontalActivity sleepDayHorizontalActivity, kui kuiVar) {
        LinearLayout linearLayout = sleepDayHorizontalActivity.mLoadingLayout;
        Intrinsics.checkNotNull(linearLayout);
        linearLayout.setVisibility(8);
        HealthSleepActDayHorizontalBinding healthSleepActDayHorizontalBinding = sleepDayHorizontalActivity.binding;
        if (healthSleepActDayHorizontalBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            healthSleepActDayHorizontalBinding = null;
        }
        boolean z = false;
        healthSleepActDayHorizontalBinding.q.setVisibility(0);
        sleepDayHorizontalActivity.sleepAssembleBean = kuiVar;
        SleepDayBean sleepDayData = kuiVar.getSleepDayData();
        if (sleepDayData != null && sleepDayData.isIWatch()) {
            z = true;
        }
        sleepDayHorizontalActivity.isIWatch = z;
        sleepDayHorizontalActivity.Ga();
        return Unit.INSTANCE;
    }

    private final void Da() {
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        String strT = hnh.m("health_common_sp_name").t("display_vertical_screen");
        if (strT == null || strT.length() == 0) {
            return;
        }
        DisplayMetrics displayMetrics2 = (DisplayMetrics) nk8.a(strT, DisplayMetrics.class);
        if (displayMetrics2 != null) {
            float f = displayMetrics2.density;
            if (f > 0.0f) {
                float f2 = displayMetrics.density;
                if (f2 > f) {
                    f2b.o(this.TAG, "restore portrait density " + f + " over landscape " + f2);
                    displayMetrics.density = displayMetrics2.density;
                    displayMetrics.densityDpi = displayMetrics2.densityDpi;
                    displayMetrics.scaledDensity = displayMetrics2.scaledDensity;
                    return;
                }
                f2b.o(this.TAG, "keep landscape density=" + f2 + " dpi=" + displayMetrics.densityDpi + ", portrait density=" + f + " dpi=" + displayMetrics2.densityDpi);
                return;
            }
        }
        f2b.o(this.TAG, "spDisplayMetrics is null");
    }

    public static final void Ea(SleepDayHorizontalActivity sleepDayHorizontalActivity) {
        sleepDayHorizontalActivity.va();
    }

    private final void initView() {
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R$id.lib_base_toolbar);
        this.toolbar = cOUIToolbar;
        Intrinsics.checkNotNull(cOUIToolbar);
        cOUIToolbar.setTitle(getString(R$string.health_sleep));
        COUIToolbar cOUIToolbar2 = this.toolbar;
        Intrinsics.checkNotNull(cOUIToolbar2);
        initToolbar(this, cOUIToolbar2, true);
        this.mLoadingLayout = (LinearLayout) findViewById(R$id.rank_loading_layout);
        this.tvSleepTitle = (TextView) findViewById(R$id.tv_sleep_title);
        HealthSleepActDayHorizontalBinding healthSleepActDayHorizontalBinding = this.binding;
        HealthSleepActDayHorizontalBinding healthSleepActDayHorizontalBinding2 = null;
        if (healthSleepActDayHorizontalBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            healthSleepActDayHorizontalBinding = null;
        }
        this.sleepDrawModelMap = healthSleepActDayHorizontalBinding.q.getSleepDrawModelMap();
        za();
        HealthSleepActDayHorizontalBinding healthSleepActDayHorizontalBinding3 = this.binding;
        if (healthSleepActDayHorizontalBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            healthSleepActDayHorizontalBinding3 = null;
        }
        healthSleepActDayHorizontalBinding3.j.setOnClickListener(this);
        HealthSleepActDayHorizontalBinding healthSleepActDayHorizontalBinding4 = this.binding;
        if (healthSleepActDayHorizontalBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            healthSleepActDayHorizontalBinding4 = null;
        }
        healthSleepActDayHorizontalBinding4.m.setOnClickListener(this);
        HealthSleepActDayHorizontalBinding healthSleepActDayHorizontalBinding5 = this.binding;
        if (healthSleepActDayHorizontalBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            healthSleepActDayHorizontalBinding5 = null;
        }
        healthSleepActDayHorizontalBinding5.p.setOnClickListener(this);
        HealthSleepActDayHorizontalBinding healthSleepActDayHorizontalBinding6 = this.binding;
        if (healthSleepActDayHorizontalBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            healthSleepActDayHorizontalBinding6 = null;
        }
        healthSleepActDayHorizontalBinding6.t.setOnClickListener(this);
        HealthSleepActDayHorizontalBinding healthSleepActDayHorizontalBinding7 = this.binding;
        if (healthSleepActDayHorizontalBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            healthSleepActDayHorizontalBinding7 = null;
        }
        healthSleepActDayHorizontalBinding7.k.setOnClickListener(this);
        HealthSleepActDayHorizontalBinding healthSleepActDayHorizontalBinding8 = this.binding;
        if (healthSleepActDayHorizontalBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            healthSleepActDayHorizontalBinding2 = healthSleepActDayHorizontalBinding8;
        }
        healthSleepActDayHorizontalBinding2.r.setOnClickListener(this);
    }

    private final void va() {
        View viewFindViewById = findViewById(R.id.content);
        ViewCompat.setOnApplyWindowInsetsListener(viewFindViewById, new OnApplyWindowInsetsListener() { // from class: com.oplus.aiunit.vision.w0j
            @Override // androidx.core.view.OnApplyWindowInsetsListener
            public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                return SleepDayHorizontalActivity.wa(this.i, view, windowInsetsCompat);
            }
        });
        ViewCompat.requestApplyInsets(viewFindViewById);
    }

    public static final WindowInsetsCompat wa(SleepDayHorizontalActivity sleepDayHorizontalActivity, View v, WindowInsetsCompat insets) {
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(insets, "insets");
        Insets insets2 = insets.getInsets(WindowInsetsCompat.Type.statusBars());
        Intrinsics.checkNotNullExpressionValue(insets2, "getInsets(...)");
        Insets insets3 = insets.getInsets(WindowInsetsCompat.Type.navigationBars());
        Intrinsics.checkNotNullExpressionValue(insets3, "getInsets(...)");
        Insets insets4 = insets.getInsets(WindowInsetsCompat.Type.systemGestures());
        Intrinsics.checkNotNullExpressionValue(insets4, "getInsets(...)");
        Insets insets5 = insets.getInsets(WindowInsetsCompat.Type.tappableElement());
        Intrinsics.checkNotNullExpressionValue(insets5, "getInsets(...)");
        int iMax = Math.max(insets3.bottom, Math.max(insets4.bottom, insets5.bottom));
        int paddingTop = v.getPaddingTop();
        v.setPadding(insets3.left, paddingTop, insets3.right, iMax);
        String str = sleepDayHorizontalActivity.TAG;
        int i = insets3.left;
        int i2 = insets3.right;
        int height = v.getHeight();
        HealthSleepActDayHorizontalBinding healthSleepActDayHorizontalBinding = sleepDayHorizontalActivity.binding;
        if (healthSleepActDayHorizontalBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            healthSleepActDayHorizontalBinding = null;
        }
        int height2 = healthSleepActDayHorizontalBinding.getRoot().getHeight();
        COUIToolbar cOUIToolbar = sleepDayHorizontalActivity.toolbar;
        Integer numValueOf = cOUIToolbar != null ? Integer.valueOf(cOUIToolbar.getTop()) : null;
        COUIToolbar cOUIToolbar2 = sleepDayHorizontalActivity.toolbar;
        Integer numValueOf2 = cOUIToolbar2 != null ? Integer.valueOf(cOUIToolbar2.getHeight()) : null;
        HealthSleepActDayHorizontalBinding healthSleepActDayHorizontalBinding2 = sleepDayHorizontalActivity.binding;
        if (healthSleepActDayHorizontalBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            healthSleepActDayHorizontalBinding2 = null;
        }
        int height3 = healthSleepActDayHorizontalBinding2.q.getHeight();
        HealthSleepActDayHorizontalBinding healthSleepActDayHorizontalBinding3 = sleepDayHorizontalActivity.binding;
        if (healthSleepActDayHorizontalBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            healthSleepActDayHorizontalBinding3 = null;
        }
        f2b.o(str, "applySafeSystemBarInsets contentPadding LTRB=[" + i + Consistents.CONTACT_DOS + paddingTop + Consistents.CONTACT_DOS + i2 + Consistents.CONTACT_DOS + iMax + "] statusBars=" + insets2 + " navBars=" + insets3 + " gestures=" + insets4 + " tappable=" + insets5 + " contentH=" + height + " rootH=" + height2 + " toolbarTop=" + numValueOf + " toolbarH=" + numValueOf2 + " chartH=" + height3 + " chartTop=" + healthSleepActDayHorizontalBinding3.q.getTop());
        return insets;
    }

    private final void za() {
        HealthSleepActDayHorizontalBinding healthSleepActDayHorizontalBinding = this.binding;
        HealthSleepActDayHorizontalBinding healthSleepActDayHorizontalBinding2 = null;
        if (healthSleepActDayHorizontalBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            healthSleepActDayHorizontalBinding = null;
        }
        healthSleepActDayHorizontalBinding.q.setOnChartGestureListener(new a());
        CommonMarkerView commonMarkerView = new CommonMarkerView(this, new b());
        HealthSleepActDayHorizontalBinding healthSleepActDayHorizontalBinding3 = this.binding;
        if (healthSleepActDayHorizontalBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            healthSleepActDayHorizontalBinding3 = null;
        }
        commonMarkerView.setChartView(healthSleepActDayHorizontalBinding3.q);
        HealthSleepActDayHorizontalBinding healthSleepActDayHorizontalBinding4 = this.binding;
        if (healthSleepActDayHorizontalBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            healthSleepActDayHorizontalBinding4 = null;
        }
        healthSleepActDayHorizontalBinding4.q.setMarker(commonMarkerView);
        HealthSleepActDayHorizontalBinding healthSleepActDayHorizontalBinding5 = this.binding;
        if (healthSleepActDayHorizontalBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            healthSleepActDayHorizontalBinding5 = null;
        }
        healthSleepActDayHorizontalBinding5.q.setHighlightPerDragEnabled(false);
        HealthSleepActDayHorizontalBinding healthSleepActDayHorizontalBinding6 = this.binding;
        if (healthSleepActDayHorizontalBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            healthSleepActDayHorizontalBinding6 = null;
        }
        healthSleepActDayHorizontalBinding6.q.customOffsetsEnabled(true);
        HealthSleepActDayHorizontalBinding healthSleepActDayHorizontalBinding7 = this.binding;
        if (healthSleepActDayHorizontalBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            healthSleepActDayHorizontalBinding7 = null;
        }
        healthSleepActDayHorizontalBinding7.q.setOffsets(0.0f, 55.0f, 34.0f, 40.0f);
        HealthSleepActDayHorizontalBinding healthSleepActDayHorizontalBinding8 = this.binding;
        if (healthSleepActDayHorizontalBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            healthSleepActDayHorizontalBinding8 = null;
        }
        healthSleepActDayHorizontalBinding8.q.getXAxis().setYOffset(8.0f);
        HealthSleepActDayHorizontalBinding healthSleepActDayHorizontalBinding9 = this.binding;
        if (healthSleepActDayHorizontalBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            healthSleepActDayHorizontalBinding9 = null;
        }
        YAxisRenderer rendererRightYAxis = healthSleepActDayHorizontalBinding9.q.getRendererRightYAxis();
        LineCombinedChartYAxisRenderer lineCombinedChartYAxisRenderer = rendererRightYAxis instanceof LineCombinedChartYAxisRenderer ? (LineCombinedChartYAxisRenderer) rendererRightYAxis : null;
        if (lineCombinedChartYAxisRenderer != null) {
            lineCombinedChartYAxisRenderer.setDrawZeroGridLine(true);
        }
        String str = this.TAG;
        HealthSleepActDayHorizontalBinding healthSleepActDayHorizontalBinding10 = this.binding;
        if (healthSleepActDayHorizontalBinding10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            healthSleepActDayHorizontalBinding10 = null;
        }
        float yOffset = healthSleepActDayHorizontalBinding10.q.getXAxis().getYOffset();
        HealthSleepActDayHorizontalBinding healthSleepActDayHorizontalBinding11 = this.binding;
        if (healthSleepActDayHorizontalBinding11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            healthSleepActDayHorizontalBinding11 = null;
        }
        f2b.o(str, "initChart offsets LTRB=[0,55,34,40] yOffset=" + yOffset + " chartH=" + healthSleepActDayHorizontalBinding11.q.getLayoutParams().height);
        HealthSleepActDayHorizontalBinding healthSleepActDayHorizontalBinding12 = this.binding;
        if (healthSleepActDayHorizontalBinding12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            healthSleepActDayHorizontalBinding2 = healthSleepActDayHorizontalBinding12;
        }
        healthSleepActDayHorizontalBinding2.q.setXAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.v0j
            @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
            public final String getAxisLabel(int i, double d) {
                return SleepDayHorizontalActivity.Aa(this.a, i, d);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Fa(MotionEvent motionEvent) {
        HealthSleepActDayHorizontalBinding healthSleepActDayHorizontalBinding = this.binding;
        HealthSleepActDayHorizontalBinding healthSleepActDayHorizontalBinding2 = null;
        if (healthSleepActDayHorizontalBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            healthSleepActDayHorizontalBinding = null;
        }
        if (healthSleepActDayHorizontalBinding.q.getData() != 0) {
            HealthSleepActDayHorizontalBinding healthSleepActDayHorizontalBinding3 = this.binding;
            if (healthSleepActDayHorizontalBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                healthSleepActDayHorizontalBinding3 = null;
            }
            Highlight highlightByTouchPoint = healthSleepActDayHorizontalBinding3.q.getHighlightByTouchPoint(motionEvent.getX(), motionEvent.getY());
            if (highlightByTouchPoint == null) {
                return;
            }
            HealthSleepActDayHorizontalBinding healthSleepActDayHorizontalBinding4 = this.binding;
            if (healthSleepActDayHorizontalBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                healthSleepActDayHorizontalBinding4 = null;
            }
            Entry entryForHighlight = ((CombinedData) healthSleepActDayHorizontalBinding4.q.getData()).getEntryForHighlight(highlightByTouchPoint);
            if (entryForHighlight == null) {
                return;
            }
            if (entryForHighlight instanceof SleepDailyEntry) {
                SleepDailyEntry sleepDailyEntry = (SleepDailyEntry) entryForHighlight;
                if (sleepDailyEntry.getData() != null) {
                    Object data = sleepDailyEntry.getData();
                    Intrinsics.checkNotNull(data, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.data.SleepUnitData");
                    SleepUnitData sleepUnitData = (SleepUnitData) data;
                    Map<Integer, Integer> map = this.sleepDrawModelMap;
                    if (map != null) {
                        Intrinsics.checkNotNull(map);
                        if (map.containsKey(Integer.valueOf(sleepUnitData.getType()))) {
                            Map<Integer, Integer> map2 = this.sleepDrawModelMap;
                            Intrinsics.checkNotNull(map2);
                            Integer num = map2.get(Integer.valueOf(sleepUnitData.getType()));
                            if (num != null && num.intValue() != 1) {
                                HealthSleepActDayHorizontalBinding healthSleepActDayHorizontalBinding5 = this.binding;
                                if (healthSleepActDayHorizontalBinding5 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                                } else {
                                    healthSleepActDayHorizontalBinding2 = healthSleepActDayHorizontalBinding5;
                                }
                                healthSleepActDayHorizontalBinding2.q.setHighlightPerTapEnabled(false);
                                return;
                            }
                        }
                    }
                }
            }
        }
        HealthSleepActDayHorizontalBinding healthSleepActDayHorizontalBinding6 = this.binding;
        if (healthSleepActDayHorizontalBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            healthSleepActDayHorizontalBinding2 = healthSleepActDayHorizontalBinding6;
        }
        healthSleepActDayHorizontalBinding2.q.setHighlightPerTapEnabled(true);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Ga() {
        ArrayList<TimeStampedData> arrayListE;
        ArrayList<TimeStampedData> arrayListA;
        kui kuiVar = this.sleepAssembleBean;
        Intrinsics.checkNotNull(kuiVar);
        boolean zIsEmpty = false;
        HealthSleepActDayHorizontalBinding healthSleepActDayHorizontalBinding = null;
        if (kuiVar.getSleepDayData() != null) {
            kui kuiVar2 = this.sleepAssembleBean;
            Intrinsics.checkNotNull(kuiVar2);
            SleepDayBean sleepDayData = kuiVar2.getSleepDayData();
            Intrinsics.checkNotNull(sleepDayData);
            if (sleepDayData.getTotalREMSleepTime() > 0) {
                HealthSleepActDayHorizontalBinding healthSleepActDayHorizontalBinding2 = this.binding;
                if (healthSleepActDayHorizontalBinding2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    healthSleepActDayHorizontalBinding2 = null;
                }
                healthSleepActDayHorizontalBinding2.p.setVisibility(0);
            } else {
                HealthSleepActDayHorizontalBinding healthSleepActDayHorizontalBinding3 = this.binding;
                if (healthSleepActDayHorizontalBinding3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    healthSleepActDayHorizontalBinding3 = null;
                }
                healthSleepActDayHorizontalBinding3.p.setVisibility(8);
            }
        }
        HealthSleepActDayHorizontalBinding healthSleepActDayHorizontalBinding4 = this.binding;
        if (healthSleepActDayHorizontalBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            healthSleepActDayHorizontalBinding4 = null;
        }
        SleepCombinedChart sleepCombinedChart = healthSleepActDayHorizontalBinding4.q;
        kui kuiVar3 = this.sleepAssembleBean;
        ArrayList<SleepUnitData> arrayListB = kuiVar3 != null ? kuiVar3.b() : null;
        kui kuiVar4 = this.sleepAssembleBean;
        ArrayList<TimeStampedData> arrayListA2 = kuiVar4 != null ? kuiVar4.a() : null;
        kui kuiVar5 = this.sleepAssembleBean;
        sleepCombinedChart.setChartData(arrayListB, arrayListA2, kuiVar5 != null ? kuiVar5.e() : null);
        HealthSleepActDayHorizontalBinding healthSleepActDayHorizontalBinding5 = this.binding;
        if (healthSleepActDayHorizontalBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            healthSleepActDayHorizontalBinding5 = null;
        }
        healthSleepActDayHorizontalBinding5.q.animateSleep();
        kui kuiVar6 = this.sleepAssembleBean;
        Intrinsics.checkNotNull(kuiVar6);
        if (kuiVar6.getSleepDayData() != null) {
            kui kuiVar7 = this.sleepAssembleBean;
            Intrinsics.checkNotNull(kuiVar7);
            SleepDayBean sleepDayData2 = kuiVar7.getSleepDayData();
            Intrinsics.checkNotNull(sleepDayData2);
            String strC = j55.c(sleepDayData2.getTotalSleepTime(), true);
            TextView textView = this.tvSleepTitle;
            if (textView != null) {
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String string = getString(R$string.health_sleep_total_suggest_time);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                String str = String.format(string, Arrays.copyOf(new Object[]{strC}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                textView.setText(str);
            }
        }
        kui kuiVar8 = this.sleepAssembleBean;
        this.noHeartRateData = (kuiVar8 == null || (arrayListA = kuiVar8.a()) == null) ? false : arrayListA.isEmpty();
        kui kuiVar9 = this.sleepAssembleBean;
        if (kuiVar9 != null && (arrayListE = kuiVar9.e()) != null) {
            zIsEmpty = arrayListE.isEmpty();
        }
        this.noSpo2Data = zIsEmpty;
        HealthSleepActDayHorizontalBinding healthSleepActDayHorizontalBinding6 = this.binding;
        if (healthSleepActDayHorizontalBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            healthSleepActDayHorizontalBinding6 = null;
        }
        healthSleepActDayHorizontalBinding6.k.setTextColor(this.noHeartRateData ? getColor(R$color.health_base_black_20alpha) : getColor(R$color.health_base_black_85alpha));
        HealthSleepActDayHorizontalBinding healthSleepActDayHorizontalBinding7 = this.binding;
        if (healthSleepActDayHorizontalBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            healthSleepActDayHorizontalBinding = healthSleepActDayHorizontalBinding7;
        }
        healthSleepActDayHorizontalBinding.r.setTextColor(this.noSpo2Data ? getColor(R$color.health_base_black_20alpha) : getColor(R$color.health_base_black_85alpha));
    }

    public final void Ha(int type, boolean checked) {
        if (type == 1) {
            pqc.a().a("moduleid", 4).a("position1", 3).a("position2", 1).a("element", Integer.valueOf(!checked ? 1 : 0)).b();
            return;
        }
        if (type == 2) {
            pqc.a().a("moduleid", 4).a("position1", 3).a("position2", 2).a("element", Integer.valueOf(!checked ? 1 : 0)).b();
            return;
        }
        if (type == 3) {
            pqc.a().a("moduleid", 4).a("position1", 3).a("position2", 3).a("element", Integer.valueOf(!checked ? 1 : 0)).b();
            return;
        }
        if (type == 4) {
            pqc.a().a("moduleid", 4).a("position1", 3).a("position2", 4).a("element", Integer.valueOf(!checked ? 1 : 0)).b();
        } else if (type == this.HEART_RATE_TYPE) {
            pqc.a().a("moduleid", 4).a("position1", 3).a("position2", 5).a("element", Integer.valueOf(!checked ? 1 : 0)).b();
        } else if (type == this.SPO2_TYPE) {
            pqc.a().a("moduleid", 4).a("position1", 3).a("position2", 6).a("element", Integer.valueOf(!checked ? 1 : 0)).b();
        }
    }

    @Override // com.heytap.health.base.base.BaseViewSizeControl
    public boolean allowViewSizeControl() {
        return false;
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.oplus.aiunit.vision.v31
    public boolean isNavigationBarColorTransparent() {
        return true;
    }

    @Override // com.oplus.aiunit.vision.u31
    public boolean isNeedSetLandscape() {
        return true;
    }

    @Override // com.oplus.aiunit.vision.u31
    public boolean isNeedSetPortrait() {
        return false;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@Nullable View v) {
        HealthSleepActDayHorizontalBinding healthSleepActDayHorizontalBinding = null;
        HealthSleepActDayHorizontalBinding healthSleepActDayHorizontalBinding2 = null;
        HealthSleepActDayHorizontalBinding healthSleepActDayHorizontalBinding3 = null;
        HealthSleepActDayHorizontalBinding healthSleepActDayHorizontalBinding4 = null;
        Integer numValueOf = v != null ? Integer.valueOf(v.getId()) : null;
        int i = R$id.deepSleep;
        if (numValueOf != null && numValueOf.intValue() == i) {
            HealthSleepActDayHorizontalBinding healthSleepActDayHorizontalBinding5 = this.binding;
            if (healthSleepActDayHorizontalBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                healthSleepActDayHorizontalBinding = healthSleepActDayHorizontalBinding5;
            }
            TextView deepSleep = healthSleepActDayHorizontalBinding.j;
            Intrinsics.checkNotNullExpressionValue(deepSleep, "deepSleep");
            xa(1, deepSleep);
            return;
        }
        int i2 = R$id.lightSleep;
        if (numValueOf != null && numValueOf.intValue() == i2) {
            HealthSleepActDayHorizontalBinding healthSleepActDayHorizontalBinding6 = this.binding;
            if (healthSleepActDayHorizontalBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                healthSleepActDayHorizontalBinding2 = healthSleepActDayHorizontalBinding6;
            }
            TextView lightSleep = healthSleepActDayHorizontalBinding2.m;
            Intrinsics.checkNotNullExpressionValue(lightSleep, "lightSleep");
            xa(2, lightSleep);
            return;
        }
        int i3 = R$id.remSleep;
        if (numValueOf != null && numValueOf.intValue() == i3) {
            HealthSleepActDayHorizontalBinding healthSleepActDayHorizontalBinding7 = this.binding;
            if (healthSleepActDayHorizontalBinding7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                healthSleepActDayHorizontalBinding3 = healthSleepActDayHorizontalBinding7;
            }
            TextView remSleep = healthSleepActDayHorizontalBinding3.p;
            Intrinsics.checkNotNullExpressionValue(remSleep, "remSleep");
            xa(3, remSleep);
            return;
        }
        int i4 = R$id.wakeSleep;
        if (numValueOf != null && numValueOf.intValue() == i4) {
            HealthSleepActDayHorizontalBinding healthSleepActDayHorizontalBinding8 = this.binding;
            if (healthSleepActDayHorizontalBinding8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                healthSleepActDayHorizontalBinding4 = healthSleepActDayHorizontalBinding8;
            }
            TextView wakeSleep = healthSleepActDayHorizontalBinding4.t;
            Intrinsics.checkNotNullExpressionValue(wakeSleep, "wakeSleep");
            xa(4, wakeSleep);
            return;
        }
        int i5 = R$id.heartRate;
        if (numValueOf != null && numValueOf.intValue() == i5) {
            if (this.noHeartRateData) {
                return;
            }
            if (this.lineDrawModel == 1) {
                this.lineDrawModel = 0;
                Ha(this.HEART_RATE_TYPE, false);
            } else {
                this.lineDrawModel = 1;
                Ha(this.HEART_RATE_TYPE, true);
            }
            HealthSleepActDayHorizontalBinding healthSleepActDayHorizontalBinding9 = this.binding;
            if (healthSleepActDayHorizontalBinding9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                healthSleepActDayHorizontalBinding9 = null;
            }
            healthSleepActDayHorizontalBinding9.q.setLineDrawModel(this.lineDrawModel);
            HealthSleepActDayHorizontalBinding healthSleepActDayHorizontalBinding10 = this.binding;
            if (healthSleepActDayHorizontalBinding10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                healthSleepActDayHorizontalBinding10 = null;
            }
            SleepCombinedChart sleepCombinedChart = healthSleepActDayHorizontalBinding10.q;
            kui kuiVar = this.sleepAssembleBean;
            ArrayList<SleepUnitData> arrayListB = kuiVar != null ? kuiVar.b() : null;
            kui kuiVar2 = this.sleepAssembleBean;
            ArrayList<TimeStampedData> arrayListA = kuiVar2 != null ? kuiVar2.a() : null;
            kui kuiVar3 = this.sleepAssembleBean;
            sleepCombinedChart.setChartData(arrayListB, arrayListA, kuiVar3 != null ? kuiVar3.e() : null);
            ya();
            return;
        }
        int i6 = R$id.spo2;
        if (numValueOf == null || numValueOf.intValue() != i6 || this.noSpo2Data) {
            return;
        }
        if (this.lineDrawModel == 2) {
            this.lineDrawModel = 0;
            Ha(this.SPO2_TYPE, false);
        } else {
            this.lineDrawModel = 2;
            Ha(this.SPO2_TYPE, true);
        }
        HealthSleepActDayHorizontalBinding healthSleepActDayHorizontalBinding11 = this.binding;
        if (healthSleepActDayHorizontalBinding11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            healthSleepActDayHorizontalBinding11 = null;
        }
        healthSleepActDayHorizontalBinding11.q.setLineDrawModel(this.lineDrawModel);
        HealthSleepActDayHorizontalBinding healthSleepActDayHorizontalBinding12 = this.binding;
        if (healthSleepActDayHorizontalBinding12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            healthSleepActDayHorizontalBinding12 = null;
        }
        SleepCombinedChart sleepCombinedChart2 = healthSleepActDayHorizontalBinding12.q;
        kui kuiVar4 = this.sleepAssembleBean;
        ArrayList<SleepUnitData> arrayListB2 = kuiVar4 != null ? kuiVar4.b() : null;
        kui kuiVar5 = this.sleepAssembleBean;
        ArrayList<TimeStampedData> arrayListA2 = kuiVar5 != null ? kuiVar5.a() : null;
        kui kuiVar6 = this.sleepAssembleBean;
        sleepCombinedChart2.setChartData(arrayListB2, arrayListA2, kuiVar6 != null ? kuiVar6.e() : null);
        ya();
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        WindowCompat.setDecorFitsSystemWindows(getWindow(), false);
        getWindow().setNavigationBarColor(0);
        super.onCreate(savedInstanceState);
        Da();
        this.familyDetailConfig = (FamilyMoreDataDetailConfigBean) getIntent().getSerializableExtra("ARGUMENT_MORE_DATA_DETAIL");
        HealthSleepActDayHorizontalBinding healthSleepActDayHorizontalBindingC = HealthSleepActDayHorizontalBinding.c(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(healthSleepActDayHorizontalBindingC, "inflate(...)");
        this.binding = healthSleepActDayHorizontalBindingC;
        HealthSleepActDayHorizontalBinding healthSleepActDayHorizontalBinding = null;
        if (healthSleepActDayHorizontalBindingC == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            healthSleepActDayHorizontalBindingC = null;
        }
        setContentView(healthSleepActDayHorizontalBindingC.getRoot());
        va();
        HealthSleepActDayHorizontalBinding healthSleepActDayHorizontalBinding2 = this.binding;
        if (healthSleepActDayHorizontalBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            healthSleepActDayHorizontalBinding = healthSleepActDayHorizontalBinding2;
        }
        healthSleepActDayHorizontalBinding.getRoot().post(new Runnable() { // from class: com.oplus.aiunit.vision.u0j
            @Override // java.lang.Runnable
            public final void run() {
                SleepDayHorizontalActivity.Ea(this.i);
            }
        });
        initView();
        Ba();
    }

    public final void xa(int type, TextView view) {
        Map<Integer, Integer> map = this.sleepDrawModelMap;
        Intrinsics.checkNotNull(map);
        if (map.containsKey(Integer.valueOf(type))) {
            Map<Integer, Integer> map2 = this.sleepDrawModelMap;
            Intrinsics.checkNotNull(map2);
            Integer num = map2.get(Integer.valueOf(type));
            if (num == null || num.intValue() == 1) {
                view.setBackgroundResource(R$drawable.health_sleep_bg_round_un_select);
                view.setTextColor(getColor(R$color.health_base_black_85alpha));
                Map<Integer, Integer> map3 = this.sleepDrawModelMap;
                Intrinsics.checkNotNull(map3);
                map3.put(Integer.valueOf(type), 0);
                Ha(type, false);
            } else {
                view.setBackgroundResource(R$drawable.health_sleep_bg_round_select);
                view.setTextColor(getColor(R$color.health_base_white));
                Map<Integer, Integer> map4 = this.sleepDrawModelMap;
                Intrinsics.checkNotNull(map4);
                map4.put(Integer.valueOf(type), 1);
                Ha(type, true);
            }
            HealthSleepActDayHorizontalBinding healthSleepActDayHorizontalBinding = this.binding;
            HealthSleepActDayHorizontalBinding healthSleepActDayHorizontalBinding2 = null;
            if (healthSleepActDayHorizontalBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                healthSleepActDayHorizontalBinding = null;
            }
            healthSleepActDayHorizontalBinding.q.highlightValues(null);
            HealthSleepActDayHorizontalBinding healthSleepActDayHorizontalBinding3 = this.binding;
            if (healthSleepActDayHorizontalBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                healthSleepActDayHorizontalBinding2 = healthSleepActDayHorizontalBinding3;
            }
            healthSleepActDayHorizontalBinding2.q.invalidate();
        }
    }

    public final void ya() {
        HealthSleepActDayHorizontalBinding healthSleepActDayHorizontalBinding = this.binding;
        HealthSleepActDayHorizontalBinding healthSleepActDayHorizontalBinding2 = null;
        if (healthSleepActDayHorizontalBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            healthSleepActDayHorizontalBinding = null;
        }
        TextView textView = healthSleepActDayHorizontalBinding.k;
        int i = R$drawable.health_sleep_bg_round_un_select;
        textView.setBackgroundResource(i);
        HealthSleepActDayHorizontalBinding healthSleepActDayHorizontalBinding3 = this.binding;
        if (healthSleepActDayHorizontalBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            healthSleepActDayHorizontalBinding3 = null;
        }
        healthSleepActDayHorizontalBinding3.k.setTextColor(this.noHeartRateData ? getColor(R$color.health_base_black_20alpha) : getColor(R$color.health_base_black_85alpha));
        HealthSleepActDayHorizontalBinding healthSleepActDayHorizontalBinding4 = this.binding;
        if (healthSleepActDayHorizontalBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            healthSleepActDayHorizontalBinding4 = null;
        }
        healthSleepActDayHorizontalBinding4.r.setBackgroundResource(i);
        HealthSleepActDayHorizontalBinding healthSleepActDayHorizontalBinding5 = this.binding;
        if (healthSleepActDayHorizontalBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            healthSleepActDayHorizontalBinding5 = null;
        }
        healthSleepActDayHorizontalBinding5.r.setTextColor(this.noSpo2Data ? getColor(R$color.health_base_black_20alpha) : getColor(R$color.health_base_black_85alpha));
        int i2 = this.lineDrawModel;
        if (i2 == 1) {
            HealthSleepActDayHorizontalBinding healthSleepActDayHorizontalBinding6 = this.binding;
            if (healthSleepActDayHorizontalBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                healthSleepActDayHorizontalBinding6 = null;
            }
            healthSleepActDayHorizontalBinding6.k.setBackgroundResource(R$drawable.health_sleep_bg_round_select);
            HealthSleepActDayHorizontalBinding healthSleepActDayHorizontalBinding7 = this.binding;
            if (healthSleepActDayHorizontalBinding7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                healthSleepActDayHorizontalBinding2 = healthSleepActDayHorizontalBinding7;
            }
            healthSleepActDayHorizontalBinding2.k.setTextColor(getColor(R$color.health_base_white));
            return;
        }
        if (i2 == 2) {
            HealthSleepActDayHorizontalBinding healthSleepActDayHorizontalBinding8 = this.binding;
            if (healthSleepActDayHorizontalBinding8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                healthSleepActDayHorizontalBinding8 = null;
            }
            healthSleepActDayHorizontalBinding8.r.setBackgroundResource(R$drawable.health_sleep_bg_round_select);
            HealthSleepActDayHorizontalBinding healthSleepActDayHorizontalBinding9 = this.binding;
            if (healthSleepActDayHorizontalBinding9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                healthSleepActDayHorizontalBinding2 = healthSleepActDayHorizontalBinding9;
            }
            healthSleepActDayHorizontalBinding2.r.setTextColor(getColor(R$color.health_base_white));
        }
    }
}
