package com.heytap.health.sleep.snore;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.base.R$id;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.base.view.dialog.BaseCOUIBottomSheetDialog;
import com.heytap.health.core.widget.charts.BloodSnoreLineChart;
import com.heytap.health.sleep.R$layout;
import com.heytap.health.sleep.R$string;
import com.heytap.health.sleep.bean.SleepBloodDayBean;
import com.heytap.health.sleep.snore.SnoreBreatheActivity;
import com.heytap.health.sleep.snore.viewmodel.SnoreViewModel;
import com.oplus.aiunit.vision.c3d;
import com.oplus.aiunit.vision.f09;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.op9;
import com.oplus.aiunit.vision.t0j;
import com.support.panel.R$style;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u0003J\u000f\u0010\b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\u0003J\u0019\u0010\u000b\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0018\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0016\u0010\u001a\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u0017R\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0018\u0010\"\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0018\u0010&\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0018\u0010(\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010!R\u0018\u0010*\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010!R\u0018\u0010,\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010!R\u0016\u0010.\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010\u0013R\u0018\u00102\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101¨\u00063"}, d2 = {"Lcom/heytap/health/sleep/snore/SnoreBreatheActivity;", "Lcom/heytap/health/base/base/BaseActivity;", "<init>", "()V", "", "initView", "qa", "sa", "va", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Lcom/heytap/health/sleep/bean/SleepBloodDayBean;", "sleepBloodDayBean", "ua", "(Lcom/heytap/health/sleep/bean/SleepBloodDayBean;)V", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Ljava/lang/String;", "TAG", "", "j", "J", "curDayStartTime", "k", "curDayEndTime", "Landroid/widget/LinearLayout;", CmcdData.STREAM_TYPE_LIVE, "Landroid/widget/LinearLayout;", "mLoadingLayout", "Landroid/widget/TextView;", CmcdData.OBJECT_TYPE_MANIFEST, "Landroid/widget/TextView;", "tvChartSpo2", "Lcom/heytap/health/core/widget/charts/BloodSnoreLineChart;", "n", "Lcom/heytap/health/core/widget/charts/BloodSnoreLineChart;", "bloodSnoreLineChart", "o", "tvBloodStartTime", TtmlNode.TAG_P, "tvBloodEndTime", "q", "tvAverageSpo2Value", "r", "spo2Str", "Lcom/heytap/health/base/view/dialog/BaseCOUIBottomSheetDialog;", CmcdData.STREAMING_FORMAT_SS, "Lcom/heytap/health/base/view/dialog/BaseCOUIBottomSheetDialog;", "COUIBottomSheetDialog", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class SnoreBreatheActivity extends BaseActivity {

    /* renamed from: j, reason: from kotlin metadata */
    public long curDayStartTime;

    /* renamed from: k, reason: from kotlin metadata */
    public long curDayEndTime;

    /* renamed from: l, reason: from kotlin metadata */
    @Nullable
    public LinearLayout mLoadingLayout;

    /* renamed from: m, reason: from kotlin metadata */
    @Nullable
    public TextView tvChartSpo2;

    /* renamed from: n, reason: from kotlin metadata */
    @Nullable
    public BloodSnoreLineChart bloodSnoreLineChart;

    /* renamed from: o, reason: from kotlin metadata */
    @Nullable
    public TextView tvBloodStartTime;

    /* renamed from: p, reason: from kotlin metadata */
    @Nullable
    public TextView tvBloodEndTime;

    /* renamed from: q, reason: from kotlin metadata */
    @Nullable
    public TextView tvAverageSpo2Value;

    /* renamed from: s, reason: from kotlin metadata */
    @Nullable
    public BaseCOUIBottomSheetDialog COUIBottomSheetDialog;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final String TAG = "SnoreBreatheActivity";

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public String spo2Str = "--%";

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class a implements Observer, FunctionAdapter {
        public final /* synthetic */ Function1 i;

        public a(Function1 function) {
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

    private final void initView() {
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R$id.lib_base_toolbar);
        cOUIToolbar.setTitle(getString(R$string.health_sleep_spo2));
        initToolbar(this, cOUIToolbar, true);
        LinearLayout linearLayout = (LinearLayout) findViewById(com.heytap.health.sleep.R$id.rank_loading_layout);
        this.mLoadingLayout = linearLayout;
        if (linearLayout != null) {
            linearLayout.setVisibility(0);
        }
        this.tvChartSpo2 = (TextView) findViewById(com.heytap.health.sleep.R$id.tv_chart_spo2);
        this.bloodSnoreLineChart = (BloodSnoreLineChart) findViewById(com.heytap.health.sleep.R$id.blood_ox_line_chart);
        new t0j(this).g(this.bloodSnoreLineChart);
        this.tvBloodStartTime = (TextView) findViewById(com.heytap.health.sleep.R$id.tv_blood_start_time);
        this.tvBloodEndTime = (TextView) findViewById(com.heytap.health.sleep.R$id.tv_blood_end_time);
        this.tvAverageSpo2Value = (TextView) findViewById(com.heytap.health.sleep.R$id.tv_average_spo2_value);
        findViewById(com.heytap.health.sleep.R$id.rv_sleep_spo).setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.gij
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SnoreBreatheActivity.ra(this.i, view);
            }
        });
    }

    private final void qa() {
        this.curDayStartTime = getIntent().getLongExtra("startTime", 0L);
        long longExtra = getIntent().getLongExtra("endTime", 0L);
        this.curDayEndTime = longExtra;
        if (this.curDayStartTime <= 0 || longExtra <= 0) {
            f2b.g(this.TAG, "parameter error!");
            finish();
        }
    }

    public static final void ra(SnoreBreatheActivity snoreBreatheActivity, View view) {
        snoreBreatheActivity.va();
    }

    private final void sa() {
        ((SnoreViewModel) new ViewModelProvider(this).get(SnoreViewModel.class)).p(this.curDayStartTime, this.curDayEndTime - 1).observe(this, new a(new Function1() { // from class: com.oplus.aiunit.vision.hij
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SnoreBreatheActivity.ta(this.i, (SleepBloodDayBean) obj);
            }
        }));
    }

    public static final Unit ta(SnoreBreatheActivity snoreBreatheActivity, SleepBloodDayBean sleepBloodDayBean) {
        Intrinsics.checkNotNullParameter(sleepBloodDayBean, "sleepBloodDayBean");
        LinearLayout linearLayout = snoreBreatheActivity.mLoadingLayout;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
        snoreBreatheActivity.ua(sleepBloodDayBean);
        return Unit.INSTANCE;
    }

    private final void va() {
        BaseCOUIBottomSheetDialog baseCOUIBottomSheetDialog = this.COUIBottomSheetDialog;
        if (baseCOUIBottomSheetDialog != null) {
            Intrinsics.checkNotNull(baseCOUIBottomSheetDialog);
            if (baseCOUIBottomSheetDialog.isShowing()) {
                BaseCOUIBottomSheetDialog baseCOUIBottomSheetDialog2 = this.COUIBottomSheetDialog;
                Intrinsics.checkNotNull(baseCOUIBottomSheetDialog2);
                baseCOUIBottomSheetDialog2.dismiss();
            }
        }
        View viewInflate = getLayoutInflater().inflate(R$layout.health_sleep_day_analyze_dialog, (ViewGroup) null);
        TextView textView = (TextView) viewInflate.findViewById(com.heytap.health.sleep.R$id.tv_time);
        TextView textView2 = (TextView) viewInflate.findViewById(com.heytap.health.sleep.R$id.tv_status);
        TextView textView3 = (TextView) viewInflate.findViewById(com.heytap.health.sleep.R$id.tv_tip1);
        TextView textView4 = (TextView) viewInflate.findViewById(com.heytap.health.sleep.R$id.tv_tip2);
        BaseCOUIBottomSheetDialog baseCOUIBottomSheetDialog3 = new BaseCOUIBottomSheetDialog(this, R$style.DefaultBottomSheetDialog);
        this.COUIBottomSheetDialog = baseCOUIBottomSheetDialog3;
        Intrinsics.checkNotNull(baseCOUIBottomSheetDialog3);
        baseCOUIBottomSheetDialog3.setContentView(viewInflate);
        BaseCOUIBottomSheetDialog baseCOUIBottomSheetDialog4 = this.COUIBottomSheetDialog;
        Intrinsics.checkNotNull(baseCOUIBottomSheetDialog4);
        baseCOUIBottomSheetDialog4.setTitle(R$string.health_sleep_spo2_average_value);
        textView.setText(f09.a(this.spo2Str, 34.0f, 0, "%", 0));
        textView3.setText(R$string.health_sleep_spo2_average_value_suggest_v1);
        textView2.setVisibility(8);
        textView4.setVisibility(8);
        BaseCOUIBottomSheetDialog baseCOUIBottomSheetDialog5 = this.COUIBottomSheetDialog;
        Intrinsics.checkNotNull(baseCOUIBottomSheetDialog5);
        baseCOUIBottomSheetDialog5.show();
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R$layout.health_sleep_act_snore_breathe);
        initView();
        qa();
        sa();
    }

    public final void ua(SleepBloodDayBean sleepBloodDayBean) {
        if (sleepBloodDayBean.getBloodOxDataList().size() <= 0) {
            this.spo2Str = "--%";
        } else {
            TextView textView = this.tvChartSpo2;
            if (textView != null) {
                textView.setVisibility(0);
            }
            BloodSnoreLineChart bloodSnoreLineChart = this.bloodSnoreLineChart;
            if (bloodSnoreLineChart != null) {
                bloodSnoreLineChart.setVisibility(0);
            }
            TextView textView2 = this.tvBloodStartTime;
            if (textView2 != null) {
                textView2.setVisibility(0);
            }
            TextView textView3 = this.tvBloodEndTime;
            if (textView3 != null) {
                textView3.setVisibility(0);
            }
            this.spo2Str = c3d.f(sleepBloodDayBean.getAverageBlood());
            long timestamp = sleepBloodDayBean.getBloodOxDataList().get(0).getTimestamp();
            long timestamp2 = sleepBloodDayBean.getBloodOxDataList().get(sleepBloodDayBean.getBloodOxDataList().size() - 1).getTimestamp();
            TextView textView4 = this.tvBloodStartTime;
            Intrinsics.checkNotNull(textView4);
            textView4.setText(op9.d(timestamp, "MMMdd HH:mm"));
            TextView textView5 = this.tvBloodEndTime;
            Intrinsics.checkNotNull(textView5);
            textView5.setText(op9.d(timestamp2, "MMMdd HH:mm"));
            LocalDateTime localDateTimeOfInstant = LocalDateTime.ofInstant(Instant.ofEpochMilli(timestamp), ZoneId.systemDefault());
            float hour = (localDateTimeOfInstant.getHour() * 60) + localDateTimeOfInstant.getMinute();
            BloodSnoreLineChart bloodSnoreLineChart2 = this.bloodSnoreLineChart;
            Intrinsics.checkNotNull(bloodSnoreLineChart2);
            bloodSnoreLineChart2.setXMinuteOffset(hour);
            BloodSnoreLineChart bloodSnoreLineChart3 = this.bloodSnoreLineChart;
            Intrinsics.checkNotNull(bloodSnoreLineChart3);
            BloodSnoreLineChart bloodSnoreLineChart4 = this.bloodSnoreLineChart;
            Intrinsics.checkNotNull(bloodSnoreLineChart4);
            bloodSnoreLineChart3.setTimeXAxisMinimum(bloodSnoreLineChart4.getXAxisTimeUnit().timeStampToUnitDouble(timestamp));
            BloodSnoreLineChart bloodSnoreLineChart5 = this.bloodSnoreLineChart;
            Intrinsics.checkNotNull(bloodSnoreLineChart5);
            BloodSnoreLineChart bloodSnoreLineChart6 = this.bloodSnoreLineChart;
            Intrinsics.checkNotNull(bloodSnoreLineChart6);
            bloodSnoreLineChart5.setTimeXAxisMaximum(bloodSnoreLineChart6.getXAxisTimeUnit().timeStampToUnitDouble(timestamp2));
            BloodSnoreLineChart bloodSnoreLineChart7 = this.bloodSnoreLineChart;
            Intrinsics.checkNotNull(bloodSnoreLineChart7);
            bloodSnoreLineChart7.setData(sleepBloodDayBean.getBloodOxDataList(), null);
        }
        String str = getString(R$string.health_sleep_spo2_average_value) + "  " + this.spo2Str;
        TextView textView6 = this.tvAverageSpo2Value;
        Intrinsics.checkNotNull(textView6);
        textView6.setText(str);
    }
}
