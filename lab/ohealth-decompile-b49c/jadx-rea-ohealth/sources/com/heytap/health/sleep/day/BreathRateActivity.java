package com.heytap.health.sleep.day;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.github.mikephil.charting.data.CandleData;
import com.github.mikephil.charting.data.CandleDataSet;
import com.github.mikephil.charting.data.Entry;
import com.heytap.health.base.R$color;
import com.heytap.health.base.R$drawable;
import com.heytap.health.base.R$id;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.core.widget.charts.components.markerview.CommonMarkerView;
import com.heytap.health.core.widget.charts.data.HealthCandleEntry;
import com.heytap.health.core.widget.charts.data.TimeStampedCandleEntry;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import com.heytap.health.core.widget.charts.formatter.AxisValueFormatter;
import com.heytap.health.core.widget.charts.formatter.MarkerViewValueFormatter;
import com.heytap.health.health_base.R$menu;
import com.heytap.health.sleep.R$string;
import com.heytap.health.sleep.databinding.HealthSleepActBreathRateBinding;
import com.heytap.health.sleep.day.BreathRateActivity;
import com.heytap.health.sleep.day.viewmodel.BreathRateViewModel;
import com.heytap.health.sleep.description.SleepBreathRateDescriptionActivity;
import com.heytap.health.sleep.view.BreathRateChart;
import com.oplus.aiunit.vision.bc6;
import com.oplus.aiunit.vision.c3d;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.i55;
import com.oplus.aiunit.vision.op9;
import com.oplus.aiunit.vision.p02;
import com.oplus.aiunit.vision.pqc;
import com.oplus.aiunit.vision.zg3;
import com.platform.account.webview.constant.Constants;
import java.util.Arrays;
import java.util.List;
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
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u0007\u0010\u0003J\u0019\u0010\n\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0017\u0010\u0003R\u0016\u0010\u001b\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001d\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001aR\u0016\u0010!\u001a\u00020\u001e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006\""}, d2 = {"Lcom/heytap/health/sleep/day/BreathRateActivity;", "Lcom/heytap/health/base/base/BaseActivity;", "<init>", "()V", "", "initView", "ta", "wa", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "", "isFullScreen", "()Z", "Landroid/view/Menu;", "menu", "onCreateOptionsMenu", "(Landroid/view/Menu;)Z", "Landroid/view/MenuItem;", "item", "onOptionsItemSelected", "(Landroid/view/MenuItem;)Z", Constants.JS_ACTION_ON_RESUME, "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "J", "sleepStartTime", "j", "sleepEndTime", "Lcom/heytap/health/sleep/databinding/HealthSleepActBreathRateBinding;", "k", "Lcom/heytap/health/sleep/databinding/HealthSleepActBreathRateBinding;", "binding", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class BreathRateActivity extends BaseActivity {

    /* renamed from: i, reason: from kotlin metadata */
    public long sleepStartTime;

    /* renamed from: j, reason: from kotlin metadata */
    public long sleepEndTime;

    /* renamed from: k, reason: from kotlin metadata */
    public HealthSleepActBreathRateBinding binding;

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"com/heytap/health/sleep/day/BreathRateActivity$a", "Lcom/heytap/health/core/widget/charts/formatter/MarkerViewValueFormatter;", "Lcom/github/mikephil/charting/data/Entry;", "entry", "", "getTitleLabel", "(Lcom/github/mikephil/charting/data/Entry;)Ljava/lang/String;", "getContentLabel", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a extends MarkerViewValueFormatter {
        public final /* synthetic */ String a;
        public final /* synthetic */ String b;

        public a(String str, String str2) {
            this.a = str;
            this.b = str2;
        }

        @Override // com.heytap.health.core.widget.charts.formatter.MarkerViewValueFormatter
        public String getContentLabel(Entry entry) {
            Intrinsics.checkNotNullParameter(entry, "entry");
            if (!(entry instanceof HealthCandleEntry)) {
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String str = String.format(this.b, Arrays.copyOf(new Object[]{Integer.valueOf((int) entry.getY())}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                return str;
            }
            StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
            HealthCandleEntry healthCandleEntry = (HealthCandleEntry) entry;
            String str2 = String.format(this.a, Arrays.copyOf(new Object[]{String.valueOf(healthCandleEntry.getLow()), String.valueOf(healthCandleEntry.getHigh())}, 2));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            return str2;
        }

        @Override // com.heytap.health.core.widget.charts.formatter.MarkerViewValueFormatter
        public String getTitleLabel(Entry entry) {
            Intrinsics.checkNotNullParameter(entry, "entry");
            if (entry.getData() instanceof TimeStampedData) {
                Object data = entry.getData();
                Intrinsics.checkNotNull(data, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.data.TimeStampedData");
                String strD = op9.d(((TimeStampedData) data).getTimestamp(), "MMMd HH:mm");
                Intrinsics.checkNotNullExpressionValue(strD, "localeDateFormat(...)");
                return strD;
            }
            if (!(entry.getData() instanceof TimeStampedCandleEntry)) {
                return "";
            }
            Object data2 = entry.getData();
            Intrinsics.checkNotNull(data2, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.data.TimeStampedCandleEntry");
            TimeStampedCandleEntry timeStampedCandleEntry = (TimeStampedCandleEntry) data2;
            return op9.d(timeStampedCandleEntry.getTimestamp(), "MMMd HH:mm") + "-" + op9.d(timeStampedCandleEntry.getEndTimestamp(), "HH:mm");
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class b implements Observer, FunctionAdapter {
        public final /* synthetic */ Function1 i;

        public b(Function1 function) {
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
        cOUIToolbar.setBackgroundColor(getColor(R$color.lib_base_card_white_bg));
        cOUIToolbar.setTitle(getString(R$string.health_sleep_breath_rate));
        initToolbar(this, cOUIToolbar, true);
        HealthSleepActBreathRateBinding healthSleepActBreathRateBinding = this.binding;
        HealthSleepActBreathRateBinding healthSleepActBreathRateBinding2 = null;
        if (healthSleepActBreathRateBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            healthSleepActBreathRateBinding = null;
        }
        healthSleepActBreathRateBinding.k.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.l02
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BreathRateActivity.ya(this.i, view);
            }
        });
        if (hnh.m("health_sleep_share_preference").g("sleep_breath_rate_about_tip")) {
            HealthSleepActBreathRateBinding healthSleepActBreathRateBinding3 = this.binding;
            if (healthSleepActBreathRateBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                healthSleepActBreathRateBinding3 = null;
            }
            healthSleepActBreathRateBinding3.l.setVisibility(8);
        } else {
            HealthSleepActBreathRateBinding healthSleepActBreathRateBinding4 = this.binding;
            if (healthSleepActBreathRateBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                healthSleepActBreathRateBinding4 = null;
            }
            healthSleepActBreathRateBinding4.l.setVisibility(0);
        }
        HealthSleepActBreathRateBinding healthSleepActBreathRateBinding5 = this.binding;
        if (healthSleepActBreathRateBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            healthSleepActBreathRateBinding5 = null;
        }
        healthSleepActBreathRateBinding5.o.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.m02
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BreathRateActivity.za(this.i, view);
            }
        });
        HealthSleepActBreathRateBinding healthSleepActBreathRateBinding6 = this.binding;
        if (healthSleepActBreathRateBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            healthSleepActBreathRateBinding2 = healthSleepActBreathRateBinding6;
        }
        healthSleepActBreathRateBinding2.o.setTextColor(zg3.a(this));
        ta();
    }

    private final void ta() {
        HealthSleepActBreathRateBinding healthSleepActBreathRateBinding = this.binding;
        HealthSleepActBreathRateBinding healthSleepActBreathRateBinding2 = null;
        if (healthSleepActBreathRateBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            healthSleepActBreathRateBinding = null;
        }
        BreathRateChart breathRateChart = healthSleepActBreathRateBinding.j;
        breathRateChart.setYAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.n02
            @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
            public final String getAxisLabel(int i, double d) {
                return BreathRateActivity.ua(i, d);
            }
        });
        breathRateChart.setXAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.o02
            @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
            public final String getAxisLabel(int i, double d) {
                return BreathRateActivity.va(this.a, i, d);
            }
        });
        breathRateChart.setHighlightPerDragEnabled(false);
        breathRateChart.setHighlightPerTapEnabled(true);
        breathRateChart.setBarWidth(0.57f);
        String string = getString(R$string.health_sleep_charts_line_marker_content_format);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = getString(R$string.health_sleep_max_to_min_frequency);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        CommonMarkerView commonMarkerView = new CommonMarkerView(this, new a(string2, string));
        HealthSleepActBreathRateBinding healthSleepActBreathRateBinding3 = this.binding;
        if (healthSleepActBreathRateBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            healthSleepActBreathRateBinding3 = null;
        }
        commonMarkerView.setChartView(healthSleepActBreathRateBinding3.j);
        HealthSleepActBreathRateBinding healthSleepActBreathRateBinding4 = this.binding;
        if (healthSleepActBreathRateBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            healthSleepActBreathRateBinding2 = healthSleepActBreathRateBinding4;
        }
        healthSleepActBreathRateBinding2.j.setMarker(commonMarkerView);
    }

    public static final String ua(int i, double d) {
        return String.valueOf(d);
    }

    public static final String va(BreathRateActivity breathRateActivity, int i, double d) {
        HealthSleepActBreathRateBinding healthSleepActBreathRateBinding = breathRateActivity.binding;
        HealthSleepActBreathRateBinding healthSleepActBreathRateBinding2 = null;
        if (healthSleepActBreathRateBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            healthSleepActBreathRateBinding = null;
        }
        long unit = (long) (d * healthSleepActBreathRateBinding.j.getXAxisTimeUnit().getUnit());
        if (i != 0) {
            String strA = i55.a(unit, "H");
            HealthSleepActBreathRateBinding healthSleepActBreathRateBinding3 = breathRateActivity.binding;
            if (healthSleepActBreathRateBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                healthSleepActBreathRateBinding2 = healthSleepActBreathRateBinding3;
            }
            return (i == healthSleepActBreathRateBinding2.j.getXAxis().getLabelCount() + (-1) && Intrinsics.areEqual(strA, "0")) ? "24" : strA;
        }
        if (!op9.b(unit, System.currentTimeMillis())) {
            return op9.d(unit, "d HH");
        }
        return breathRateActivity.getString(com.heytap.health.base.R$string.lib_base_chart_today) + op9.d(unit, "HH");
    }

    @SuppressLint({"SetTextI18n"})
    private final void wa() {
        this.sleepStartTime = getIntent().getLongExtra("startTime", 0L);
        long longExtra = getIntent().getLongExtra("endTime", 0L);
        this.sleepEndTime = longExtra;
        if (this.sleepStartTime <= 0 || longExtra <= 0) {
            f2b.g("BreathRateActivity", "parameter error!");
            finish();
            return;
        }
        HealthSleepActBreathRateBinding healthSleepActBreathRateBinding = this.binding;
        HealthSleepActBreathRateBinding healthSleepActBreathRateBinding2 = null;
        if (healthSleepActBreathRateBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            healthSleepActBreathRateBinding = null;
        }
        healthSleepActBreathRateBinding.q.setText(op9.d(this.sleepStartTime, "MMMd HH:mm"));
        HealthSleepActBreathRateBinding healthSleepActBreathRateBinding3 = this.binding;
        if (healthSleepActBreathRateBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            healthSleepActBreathRateBinding3 = null;
        }
        healthSleepActBreathRateBinding3.n.setText(op9.d(this.sleepEndTime, "MMMd HH:mm"));
        HealthSleepActBreathRateBinding healthSleepActBreathRateBinding4 = this.binding;
        if (healthSleepActBreathRateBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            healthSleepActBreathRateBinding4 = null;
        }
        BreathRateChart breathRateChart = healthSleepActBreathRateBinding4.j;
        HealthSleepActBreathRateBinding healthSleepActBreathRateBinding5 = this.binding;
        if (healthSleepActBreathRateBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            healthSleepActBreathRateBinding5 = null;
        }
        breathRateChart.setXAxisMinimum(healthSleepActBreathRateBinding5.j.getXAxisTimeUnit().timeStampToUnitDouble(this.sleepStartTime));
        HealthSleepActBreathRateBinding healthSleepActBreathRateBinding6 = this.binding;
        if (healthSleepActBreathRateBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            healthSleepActBreathRateBinding6 = null;
        }
        BreathRateChart breathRateChart2 = healthSleepActBreathRateBinding6.j;
        HealthSleepActBreathRateBinding healthSleepActBreathRateBinding7 = this.binding;
        if (healthSleepActBreathRateBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            healthSleepActBreathRateBinding7 = null;
        }
        breathRateChart2.setXAxisMaximum(healthSleepActBreathRateBinding7.j.getXAxisTimeUnit().timeStampToUnitDouble(this.sleepEndTime));
        HealthSleepActBreathRateBinding healthSleepActBreathRateBinding8 = this.binding;
        if (healthSleepActBreathRateBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            healthSleepActBreathRateBinding8 = null;
        }
        healthSleepActBreathRateBinding8.m.setVisibility(0);
        HealthSleepActBreathRateBinding healthSleepActBreathRateBinding9 = this.binding;
        if (healthSleepActBreathRateBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            healthSleepActBreathRateBinding2 = healthSleepActBreathRateBinding9;
        }
        healthSleepActBreathRateBinding2.j.setVisibility(4);
        ((BreathRateViewModel) new ViewModelProvider(this).get(BreathRateViewModel.class)).o(this.sleepStartTime, this.sleepEndTime).observe(this, new b(new Function1() { // from class: com.oplus.aiunit.vision.k02
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BreathRateActivity.xa(this.i, (p02) obj);
            }
        }));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit xa(BreathRateActivity breathRateActivity, p02 p02Var) {
        List<TimeStampedCandleEntry> listA = p02Var.a();
        Intrinsics.checkNotNull(listA);
        f2b.c("BreathRateActivity", "queryBreathRateData call back:" + listA.size());
        HealthSleepActBreathRateBinding healthSleepActBreathRateBinding = breathRateActivity.binding;
        HealthSleepActBreathRateBinding healthSleepActBreathRateBinding2 = null;
        if (healthSleepActBreathRateBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            healthSleepActBreathRateBinding = null;
        }
        healthSleepActBreathRateBinding.m.setVisibility(8);
        HealthSleepActBreathRateBinding healthSleepActBreathRateBinding3 = breathRateActivity.binding;
        if (healthSleepActBreathRateBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            healthSleepActBreathRateBinding3 = null;
        }
        healthSleepActBreathRateBinding3.j.setVisibility(0);
        if (p02Var.getMinValue() > 0.0f || p02Var.getMaxValue() > 0.0f) {
            HealthSleepActBreathRateBinding healthSleepActBreathRateBinding4 = breathRateActivity.binding;
            if (healthSleepActBreathRateBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                healthSleepActBreathRateBinding4 = null;
            }
            healthSleepActBreathRateBinding4.p.setText(c3d.b(p02Var.getMinValue(), p02Var.getMaxValue()));
        }
        HealthSleepActBreathRateBinding healthSleepActBreathRateBinding5 = breathRateActivity.binding;
        if (healthSleepActBreathRateBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            healthSleepActBreathRateBinding5 = null;
        }
        healthSleepActBreathRateBinding5.j.setData(p02Var.a());
        HealthSleepActBreathRateBinding healthSleepActBreathRateBinding6 = breathRateActivity.binding;
        if (healthSleepActBreathRateBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            healthSleepActBreathRateBinding2 = healthSleepActBreathRateBinding6;
        }
        T dataSetByIndex = ((CandleData) healthSleepActBreathRateBinding2.j.getData()).getDataSetByIndex(0);
        Intrinsics.checkNotNull(dataSetByIndex, "null cannot be cast to non-null type com.github.mikephil.charting.data.CandleDataSet");
        ((CandleDataSet) dataSetByIndex).setShowCandleBar(true);
        return Unit.INSTANCE;
    }

    public static final void ya(BreathRateActivity breathRateActivity, View view) {
        hnh.m("health_sleep_share_preference").D("sleep_breath_rate_about_tip", true);
        HealthSleepActBreathRateBinding healthSleepActBreathRateBinding = breathRateActivity.binding;
        if (healthSleepActBreathRateBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            healthSleepActBreathRateBinding = null;
        }
        healthSleepActBreathRateBinding.l.setVisibility(8);
        pqc.a().a("moduleid", 3).a("position1", 1).b();
    }

    public static final void za(BreathRateActivity breathRateActivity, View view) {
        pqc.a().a("moduleid", 3).a("position1", 2).b();
        breathRateActivity.startActivity(new Intent(breathRateActivity, (Class<?>) SleepBreathRateDescriptionActivity.class));
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.oplus.aiunit.vision.v31
    public boolean isFullScreen() {
        return true;
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        HealthSleepActBreathRateBinding healthSleepActBreathRateBindingC = HealthSleepActBreathRateBinding.c(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(healthSleepActBreathRateBindingC, "inflate(...)");
        this.binding = healthSleepActBreathRateBindingC;
        if (healthSleepActBreathRateBindingC == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            healthSleepActBreathRateBindingC = null;
        }
        setContentView(healthSleepActBreathRateBindingC.getRoot());
        initView();
        wa();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(@NotNull Menu menu) {
        Intrinsics.checkNotNullParameter(menu, "menu");
        getMenuInflater().inflate(R$menu.health_base_menu_icon_description, menu);
        bc6.b(menu.findItem(com.heytap.health.sleep.R$id.description), R$drawable.lib_base_menu_information_xiaomi);
        return super.onCreateOptionsMenu(menu);
    }

    @Override // com.heytap.health.base.base.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(@NotNull MenuItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.getItemId() == com.heytap.health.health_base.R$id.description) {
            pqc.a().a("moduleid", 1).a("position1", 1).b();
            startActivity(new Intent(this, (Class<?>) SleepBreathRateDescriptionActivity.class));
        }
        return super.onOptionsItemSelected(item);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        pqc.d().a("moduleid", -1).b();
    }
}
