package com.heytap.health.sleep.day;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.github.mikephil.charting.data.Entry;
import com.heytap.health.base.R$color;
import com.heytap.health.base.R$id;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.core.widget.charts.components.markerview.CommonMarkerView;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import com.heytap.health.core.widget.charts.formatter.AxisValueFormatter;
import com.heytap.health.core.widget.charts.formatter.MarkerViewValueFormatter;
import com.heytap.health.health_base.R$menu;
import com.heytap.health.sleep.R$string;
import com.heytap.health.sleep.databinding.HealthSleepActEnvNoiseBinding;
import com.heytap.health.sleep.day.SleepEnvNoiseActivity;
import com.heytap.health.sleep.day.viewmodel.SnoreEnvNoiseViewModel;
import com.heytap.health.sleep.description.SleepEnvironNoiseDescriptionActivity;
import com.heytap.health.sleep.view.SnoreEnvNoiseChart;
import com.oplus.aiunit.vision.c3d;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.hkj;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.i55;
import com.oplus.aiunit.vision.op9;
import com.oplus.aiunit.vision.wv8;
import java.util.Arrays;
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
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 $2\u00020\u0001:\u0001%B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u0007\u0010\u0003J\u0019\u0010\n\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0016\u0010\u001a\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001c\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u0019R\u0016\u0010 \u001a\u00020\u001d8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0016\u0010#\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006&"}, d2 = {"Lcom/heytap/health/sleep/day/SleepEnvNoiseActivity;", "Lcom/heytap/health/base/base/BaseActivity;", "<init>", "()V", "", "initView", "ta", "wa", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "", "isFullScreen", "()Z", "Landroid/view/Menu;", "menu", "onCreateOptionsMenu", "(Landroid/view/Menu;)Z", "Landroid/view/MenuItem;", "item", "onOptionsItemSelected", "(Landroid/view/MenuItem;)Z", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "J", "sleepStartTime", "j", "sleepEndTime", "Lcom/heytap/health/sleep/databinding/HealthSleepActEnvNoiseBinding;", "k", "Lcom/heytap/health/sleep/databinding/HealthSleepActEnvNoiseBinding;", "binding", CmcdData.STREAM_TYPE_LIVE, "Z", "isOpenSnoring", CmcdData.OBJECT_TYPE_MANIFEST, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class SleepEnvNoiseActivity extends BaseActivity {
    public static final int n = 8;

    /* renamed from: i, reason: from kotlin metadata */
    public long sleepStartTime;

    /* renamed from: j, reason: from kotlin metadata */
    public long sleepEndTime;

    /* renamed from: k, reason: from kotlin metadata */
    public HealthSleepActEnvNoiseBinding binding;

    /* renamed from: l, reason: from kotlin metadata */
    public boolean isOpenSnoring;

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"com/heytap/health/sleep/day/SleepEnvNoiseActivity$b", "Lcom/heytap/health/core/widget/charts/formatter/MarkerViewValueFormatter;", "Lcom/github/mikephil/charting/data/Entry;", "entry", "", "getTitleLabel", "(Lcom/github/mikephil/charting/data/Entry;)Ljava/lang/String;", "getContentLabel", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends MarkerViewValueFormatter {
        public b() {
        }

        @Override // com.heytap.health.core.widget.charts.formatter.MarkerViewValueFormatter
        public String getContentLabel(Entry entry) {
            Intrinsics.checkNotNullParameter(entry, "entry");
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String string = SleepEnvNoiseActivity.this.getString(R$string.health_sleep_snore_db_unit);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String str = String.format(string, Arrays.copyOf(new Object[]{Integer.valueOf((int) entry.getY())}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }

        @Override // com.heytap.health.core.widget.charts.formatter.MarkerViewValueFormatter
        public String getTitleLabel(Entry entry) {
            Intrinsics.checkNotNullParameter(entry, "entry");
            if (!(entry.getData() instanceof TimeStampedData)) {
                return "";
            }
            Object data = entry.getData();
            Intrinsics.checkNotNull(data, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.data.TimeStampedData");
            return wv8.a.x(((TimeStampedData) data).getTimestamp(), "MMMd HH:mm");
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

    private final void initView() {
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R$id.lib_base_toolbar);
        cOUIToolbar.setBackgroundColor(getColor(R$color.lib_base_card_white_bg));
        cOUIToolbar.setTitle(getString(R$string.health_sleep_environ_noise));
        initToolbar(this, cOUIToolbar, true);
        HealthSleepActEnvNoiseBinding healthSleepActEnvNoiseBinding = this.binding;
        HealthSleepActEnvNoiseBinding healthSleepActEnvNoiseBinding2 = null;
        if (healthSleepActEnvNoiseBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            healthSleepActEnvNoiseBinding = null;
        }
        healthSleepActEnvNoiseBinding.k.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.j3j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SleepEnvNoiseActivity.ya(this.i, view);
            }
        });
        if (hnh.m("health_sleep_share_preference").g("sleep_env_noise_about_tip")) {
            HealthSleepActEnvNoiseBinding healthSleepActEnvNoiseBinding3 = this.binding;
            if (healthSleepActEnvNoiseBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                healthSleepActEnvNoiseBinding3 = null;
            }
            healthSleepActEnvNoiseBinding3.l.setVisibility(8);
        } else {
            HealthSleepActEnvNoiseBinding healthSleepActEnvNoiseBinding4 = this.binding;
            if (healthSleepActEnvNoiseBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                healthSleepActEnvNoiseBinding4 = null;
            }
            healthSleepActEnvNoiseBinding4.l.setVisibility(0);
        }
        HealthSleepActEnvNoiseBinding healthSleepActEnvNoiseBinding5 = this.binding;
        if (healthSleepActEnvNoiseBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            healthSleepActEnvNoiseBinding2 = healthSleepActEnvNoiseBinding5;
        }
        healthSleepActEnvNoiseBinding2.o.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.k3j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SleepEnvNoiseActivity.za(this.i, view);
            }
        });
        ta();
    }

    private final void ta() {
        HealthSleepActEnvNoiseBinding healthSleepActEnvNoiseBinding = this.binding;
        HealthSleepActEnvNoiseBinding healthSleepActEnvNoiseBinding2 = null;
        if (healthSleepActEnvNoiseBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            healthSleepActEnvNoiseBinding = null;
        }
        SnoreEnvNoiseChart snoreEnvNoiseChart = healthSleepActEnvNoiseBinding.j;
        snoreEnvNoiseChart.setYAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.l3j
            @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
            public final String getAxisLabel(int i, double d) {
                return SleepEnvNoiseActivity.ua(i, d);
            }
        });
        snoreEnvNoiseChart.setXAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.m3j
            @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
            public final String getAxisLabel(int i, double d) {
                return SleepEnvNoiseActivity.va(this.a, i, d);
            }
        });
        snoreEnvNoiseChart.setHighlightPerDragEnabled(false);
        snoreEnvNoiseChart.setHighlightPerTapEnabled(true);
        CommonMarkerView commonMarkerView = new CommonMarkerView(this, new b());
        HealthSleepActEnvNoiseBinding healthSleepActEnvNoiseBinding3 = this.binding;
        if (healthSleepActEnvNoiseBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            healthSleepActEnvNoiseBinding3 = null;
        }
        commonMarkerView.setChartView(healthSleepActEnvNoiseBinding3.j);
        HealthSleepActEnvNoiseBinding healthSleepActEnvNoiseBinding4 = this.binding;
        if (healthSleepActEnvNoiseBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            healthSleepActEnvNoiseBinding2 = healthSleepActEnvNoiseBinding4;
        }
        healthSleepActEnvNoiseBinding2.j.setMarker(commonMarkerView);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String ua(int i, double d) {
        return String.valueOf(d);
    }

    public static final String va(SleepEnvNoiseActivity sleepEnvNoiseActivity, int i, double d) {
        HealthSleepActEnvNoiseBinding healthSleepActEnvNoiseBinding = sleepEnvNoiseActivity.binding;
        HealthSleepActEnvNoiseBinding healthSleepActEnvNoiseBinding2 = null;
        if (healthSleepActEnvNoiseBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            healthSleepActEnvNoiseBinding = null;
        }
        long unit = (long) (d * healthSleepActEnvNoiseBinding.j.getXAxisTimeUnit().getUnit());
        if (i != 0) {
            String strA = i55.a(unit, "H");
            HealthSleepActEnvNoiseBinding healthSleepActEnvNoiseBinding3 = sleepEnvNoiseActivity.binding;
            if (healthSleepActEnvNoiseBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                healthSleepActEnvNoiseBinding2 = healthSleepActEnvNoiseBinding3;
            }
            return (i == healthSleepActEnvNoiseBinding2.j.getXAxis().getLabelCount() + (-1) && Intrinsics.areEqual(strA, "0")) ? "24" : strA;
        }
        if (!op9.b(unit, System.currentTimeMillis())) {
            return op9.d(unit, "d HH");
        }
        return sleepEnvNoiseActivity.getString(com.heytap.health.base.R$string.lib_base_chart_today) + op9.d(unit, "HH");
    }

    @SuppressLint({"SetTextI18n"})
    private final void wa() {
        this.sleepStartTime = getIntent().getLongExtra("startTime", 0L);
        this.sleepEndTime = getIntent().getLongExtra("endTime", 0L);
        this.isOpenSnoring = getIntent().getBooleanExtra("isOpenSnoring", false);
        if (this.sleepStartTime <= 0 || this.sleepEndTime <= 0) {
            f2b.g("BreathRateActivity", "parameter error!");
            finish();
            return;
        }
        HealthSleepActEnvNoiseBinding healthSleepActEnvNoiseBinding = this.binding;
        HealthSleepActEnvNoiseBinding healthSleepActEnvNoiseBinding2 = null;
        if (healthSleepActEnvNoiseBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            healthSleepActEnvNoiseBinding = null;
        }
        TextView textView = healthSleepActEnvNoiseBinding.q;
        wv8 wv8Var = wv8.a;
        textView.setText(wv8Var.x(this.sleepStartTime, "MMMd HH:mm"));
        HealthSleepActEnvNoiseBinding healthSleepActEnvNoiseBinding3 = this.binding;
        if (healthSleepActEnvNoiseBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            healthSleepActEnvNoiseBinding3 = null;
        }
        healthSleepActEnvNoiseBinding3.n.setText(wv8Var.x(this.sleepEndTime - 60000, "MMMd HH:mm"));
        HealthSleepActEnvNoiseBinding healthSleepActEnvNoiseBinding4 = this.binding;
        if (healthSleepActEnvNoiseBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            healthSleepActEnvNoiseBinding4 = null;
        }
        SnoreEnvNoiseChart snoreEnvNoiseChart = healthSleepActEnvNoiseBinding4.j;
        HealthSleepActEnvNoiseBinding healthSleepActEnvNoiseBinding5 = this.binding;
        if (healthSleepActEnvNoiseBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            healthSleepActEnvNoiseBinding5 = null;
        }
        snoreEnvNoiseChart.setTimeXAxisMinimum(healthSleepActEnvNoiseBinding5.j.getXAxisTimeUnit().timeStampToUnitDouble(this.sleepStartTime));
        HealthSleepActEnvNoiseBinding healthSleepActEnvNoiseBinding6 = this.binding;
        if (healthSleepActEnvNoiseBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            healthSleepActEnvNoiseBinding6 = null;
        }
        SnoreEnvNoiseChart snoreEnvNoiseChart2 = healthSleepActEnvNoiseBinding6.j;
        HealthSleepActEnvNoiseBinding healthSleepActEnvNoiseBinding7 = this.binding;
        if (healthSleepActEnvNoiseBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            healthSleepActEnvNoiseBinding7 = null;
        }
        snoreEnvNoiseChart2.setTimeXAxisMaximum(healthSleepActEnvNoiseBinding7.j.getXAxisTimeUnit().timeStampToUnitDouble(this.sleepEndTime));
        HealthSleepActEnvNoiseBinding healthSleepActEnvNoiseBinding8 = this.binding;
        if (healthSleepActEnvNoiseBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            healthSleepActEnvNoiseBinding8 = null;
        }
        healthSleepActEnvNoiseBinding8.m.setVisibility(0);
        HealthSleepActEnvNoiseBinding healthSleepActEnvNoiseBinding9 = this.binding;
        if (healthSleepActEnvNoiseBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            healthSleepActEnvNoiseBinding2 = healthSleepActEnvNoiseBinding9;
        }
        healthSleepActEnvNoiseBinding2.j.setVisibility(4);
        SnoreEnvNoiseViewModel.r((SnoreEnvNoiseViewModel) new ViewModelProvider(this).get(SnoreEnvNoiseViewModel.class), this.sleepStartTime, this.sleepEndTime, null, 4, null).observe(this, new c(new Function1() { // from class: com.oplus.aiunit.vision.i3j
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SleepEnvNoiseActivity.xa(this.i, (hkj) obj);
            }
        }));
    }

    public static final Unit xa(SleepEnvNoiseActivity sleepEnvNoiseActivity, hkj hkjVar) {
        HealthSleepActEnvNoiseBinding healthSleepActEnvNoiseBinding = sleepEnvNoiseActivity.binding;
        HealthSleepActEnvNoiseBinding healthSleepActEnvNoiseBinding2 = null;
        if (healthSleepActEnvNoiseBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            healthSleepActEnvNoiseBinding = null;
        }
        healthSleepActEnvNoiseBinding.m.setVisibility(8);
        HealthSleepActEnvNoiseBinding healthSleepActEnvNoiseBinding3 = sleepEnvNoiseActivity.binding;
        if (healthSleepActEnvNoiseBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            healthSleepActEnvNoiseBinding3 = null;
        }
        healthSleepActEnvNoiseBinding3.j.setVisibility(0);
        if (hkjVar.getMinValue() > 0 || hkjVar.getMaxValue() > 0) {
            HealthSleepActEnvNoiseBinding healthSleepActEnvNoiseBinding4 = sleepEnvNoiseActivity.binding;
            if (healthSleepActEnvNoiseBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                healthSleepActEnvNoiseBinding4 = null;
            }
            healthSleepActEnvNoiseBinding4.p.setText(c3d.c(hkjVar.getMinValue(), hkjVar.getMaxValue()));
            HealthSleepActEnvNoiseBinding healthSleepActEnvNoiseBinding5 = sleepEnvNoiseActivity.binding;
            if (healthSleepActEnvNoiseBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                healthSleepActEnvNoiseBinding5 = null;
            }
            healthSleepActEnvNoiseBinding5.p.setVisibility(0);
            HealthSleepActEnvNoiseBinding healthSleepActEnvNoiseBinding6 = sleepEnvNoiseActivity.binding;
            if (healthSleepActEnvNoiseBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                healthSleepActEnvNoiseBinding6 = null;
            }
            healthSleepActEnvNoiseBinding6.s.setVisibility(0);
            HealthSleepActEnvNoiseBinding healthSleepActEnvNoiseBinding7 = sleepEnvNoiseActivity.binding;
            if (healthSleepActEnvNoiseBinding7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                healthSleepActEnvNoiseBinding7 = null;
            }
            healthSleepActEnvNoiseBinding7.r.setVisibility(8);
        } else if (sleepEnvNoiseActivity.isOpenSnoring) {
            HealthSleepActEnvNoiseBinding healthSleepActEnvNoiseBinding8 = sleepEnvNoiseActivity.binding;
            if (healthSleepActEnvNoiseBinding8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                healthSleepActEnvNoiseBinding8 = null;
            }
            healthSleepActEnvNoiseBinding8.p.setText("--");
            HealthSleepActEnvNoiseBinding healthSleepActEnvNoiseBinding9 = sleepEnvNoiseActivity.binding;
            if (healthSleepActEnvNoiseBinding9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                healthSleepActEnvNoiseBinding9 = null;
            }
            healthSleepActEnvNoiseBinding9.p.setVisibility(0);
            HealthSleepActEnvNoiseBinding healthSleepActEnvNoiseBinding10 = sleepEnvNoiseActivity.binding;
            if (healthSleepActEnvNoiseBinding10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                healthSleepActEnvNoiseBinding10 = null;
            }
            healthSleepActEnvNoiseBinding10.s.setVisibility(0);
            HealthSleepActEnvNoiseBinding healthSleepActEnvNoiseBinding11 = sleepEnvNoiseActivity.binding;
            if (healthSleepActEnvNoiseBinding11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                healthSleepActEnvNoiseBinding11 = null;
            }
            healthSleepActEnvNoiseBinding11.r.setVisibility(8);
        } else {
            HealthSleepActEnvNoiseBinding healthSleepActEnvNoiseBinding12 = sleepEnvNoiseActivity.binding;
            if (healthSleepActEnvNoiseBinding12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                healthSleepActEnvNoiseBinding12 = null;
            }
            healthSleepActEnvNoiseBinding12.p.setVisibility(8);
            HealthSleepActEnvNoiseBinding healthSleepActEnvNoiseBinding13 = sleepEnvNoiseActivity.binding;
            if (healthSleepActEnvNoiseBinding13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                healthSleepActEnvNoiseBinding13 = null;
            }
            healthSleepActEnvNoiseBinding13.s.setVisibility(8);
            HealthSleepActEnvNoiseBinding healthSleepActEnvNoiseBinding14 = sleepEnvNoiseActivity.binding;
            if (healthSleepActEnvNoiseBinding14 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                healthSleepActEnvNoiseBinding14 = null;
            }
            healthSleepActEnvNoiseBinding14.r.setVisibility(0);
        }
        HealthSleepActEnvNoiseBinding healthSleepActEnvNoiseBinding15 = sleepEnvNoiseActivity.binding;
        if (healthSleepActEnvNoiseBinding15 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            healthSleepActEnvNoiseBinding2 = healthSleepActEnvNoiseBinding15;
        }
        healthSleepActEnvNoiseBinding2.j.setData(hkjVar.a());
        return Unit.INSTANCE;
    }

    public static final void ya(SleepEnvNoiseActivity sleepEnvNoiseActivity, View view) {
        hnh.m("health_sleep_share_preference").D("sleep_env_noise_about_tip", true);
        HealthSleepActEnvNoiseBinding healthSleepActEnvNoiseBinding = sleepEnvNoiseActivity.binding;
        if (healthSleepActEnvNoiseBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            healthSleepActEnvNoiseBinding = null;
        }
        healthSleepActEnvNoiseBinding.l.setVisibility(8);
    }

    public static final void za(SleepEnvNoiseActivity sleepEnvNoiseActivity, View view) {
        sleepEnvNoiseActivity.startActivity(new Intent(sleepEnvNoiseActivity, (Class<?>) SleepEnvironNoiseDescriptionActivity.class));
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
        HealthSleepActEnvNoiseBinding healthSleepActEnvNoiseBindingC = HealthSleepActEnvNoiseBinding.c(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(healthSleepActEnvNoiseBindingC, "inflate(...)");
        this.binding = healthSleepActEnvNoiseBindingC;
        if (healthSleepActEnvNoiseBindingC == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            healthSleepActEnvNoiseBindingC = null;
        }
        setContentView(healthSleepActEnvNoiseBindingC.getRoot());
        initView();
        wa();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(@NotNull Menu menu) {
        Intrinsics.checkNotNullParameter(menu, "menu");
        getMenuInflater().inflate(R$menu.health_base_menu_icon_description, menu);
        return super.onCreateOptionsMenu(menu);
    }

    @Override // com.heytap.health.base.base.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(@NotNull MenuItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.getItemId() == com.heytap.health.health_base.R$id.description) {
            startActivity(new Intent(this, (Class<?>) SleepEnvironNoiseDescriptionActivity.class));
        }
        return super.onOptionsItemSelected(item);
    }
}
