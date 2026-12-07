package com.heytap.health.wrist_temperature.ui;

import android.content.Context;
import android.graphics.DashPathEffect;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.view.View;
import android.widget.TextView;
import androidx.camera.video.AudioStats;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.base.R$anim;
import com.heytap.health.base.R$id;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import com.heytap.health.core.widget.charts.data.TimeUnit;
import com.heytap.health.core.widget.charts.formatter.AxisValueFormatter;
import com.heytap.health.core.widget.charts.utils.UIUtil;
import com.heytap.health.health_base.R$color;
import com.heytap.health.wrist_temperature.R$layout;
import com.heytap.health.wrist_temperature.R$string;
import com.heytap.health.wrist_temperature.ui.WristTemperatureDescriptionActivity;
import com.heytap.health.wrist_temperature.view.WristTemperatureChart;
import com.oplus.aiunit.vision.a1o;
import com.oplus.aiunit.vision.iwp;
import com.oplus.aiunit.vision.op9;
import com.oplus.aiunit.vision.oth;
import com.oplus.aiunit.vision.pqc;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.Nullable;

@Route(path = "/wrist_temperature/WristTemperatureDescriptionActivity")
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0014¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u0004J\u001f\u0010\u000f\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J'\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0013\u0010\u001a\u001a\u00020\u0019*\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/heytap/health/wrist_temperature/ui/WristTemperatureDescriptionActivity;", "Lcom/heytap/health/base/base/BaseActivity;", "", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "finish", "Lcom/heytap/health/wrist_temperature/view/WristTemperatureChart;", "mChart", "Landroid/content/Context;", "context", "qa", "(Lcom/heytap/health/wrist_temperature/view/WristTemperatureChart;Landroid/content/Context;)V", "", "str1", "str2", "Landroid/widget/TextView;", "textView", "ta", "(Ljava/lang/String;Ljava/lang/String;Landroid/widget/TextView;)V", "Ljava/time/LocalDate;", "", "ua", "(Ljava/time/LocalDate;)J", "wrist_temperature_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class WristTemperatureDescriptionActivity extends BaseActivity {
    public static final String ra(WristTemperatureDescriptionActivity wristTemperatureDescriptionActivity, Context context, int i, double d) {
        double dFloor = d > AudioStats.AUDIO_AMPLITUDE_NONE ? Math.floor(d) : Math.ceil(d);
        if (d == AudioStats.AUDIO_AMPLITUDE_NONE) {
            return wristTemperatureDescriptionActivity.getString(R$string.health_wrist_temperature_base_line);
        }
        if (a1o.a.b()) {
            return iwp.INSTANCE.f((float) dFloor, context) + wristTemperatureDescriptionActivity.getString(R$string.health_wrist_temperature_unit_f);
        }
        return iwp.INSTANCE.f((float) dFloor, context) + wristTemperatureDescriptionActivity.getString(R$string.health_wrist_temperature_unit);
    }

    public static final String sa(WristTemperatureChart wristTemperatureChart, Context context, int i, double d) {
        return op9.a(context, (long) (d * wristTemperatureChart.getXAxisTimeUnit().getUnit()));
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
        overridePendingTransition(R$anim.lib_base_top_to_bottom_in, R$anim.lib_base_top_to_bottom_out);
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R$layout.health_wrist_activity_explanation);
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R$id.lib_base_toolbar);
        cOUIToolbar.setTitle(getString(R$string.health_wrist_temperature_description));
        initToolbar(this, cOUIToolbar, true);
        TextView textView = (TextView) findViewById(com.heytap.health.wrist_temperature.R$id.tv_in_baseline);
        TextView textView2 = (TextView) findViewById(com.heytap.health.wrist_temperature.R$id.tv_high_baseline);
        TextView textView3 = (TextView) findViewById(com.heytap.health.wrist_temperature.R$id.tv_low_baseline);
        WristTemperatureChart wristTemperatureChart = (WristTemperatureChart) findViewById(com.heytap.health.wrist_temperature.R$id.health_wrist_base_chart);
        Intrinsics.checkNotNull(wristTemperatureChart);
        qa(wristTemperatureChart, this);
        String string = a1o.a.b() ? getString(R$string.health_wrist_temperature_in_base_line_content_f) : getString(R$string.health_wrist_temperature_in_base_line_content);
        Intrinsics.checkNotNull(string);
        String string2 = getString(R$string.health_wrist_temperature_in_base_line);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        Intrinsics.checkNotNull(textView);
        ta(string2, string, textView);
        String string3 = getString(R$string.health_wrist_temperature_high_base_line);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        String string4 = getString(R$string.health_wrist_temperature_high_base_line_content);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        Intrinsics.checkNotNull(textView2);
        ta(string3, string4, textView2);
        String string5 = getString(R$string.health_wrist_temperature_low_base_line);
        Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
        String string6 = getString(R$string.health_wrist_temperature_low_base_line_content);
        Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
        Intrinsics.checkNotNull(textView3);
        ta(string5, string6, textView3);
        pqc.d().a("moduleid", -1).b();
    }

    public final void qa(final WristTemperatureChart mChart, final Context context) {
        mChart.getXAxis().setLabelCount(7);
        mChart.setXAxisTimeUnit(TimeUnit.DAY);
        mChart.setExtraXAxisSpace(0.5f);
        mChart.setExtraTopOffset(0.0f);
        mChart.setChartType(1);
        mChart.setIfIntercept(true);
        mChart.setDrawZeroGridLine(true);
        mChart.setYAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.gxp
            @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
            public final String getAxisLabel(int i, double d) {
                return WristTemperatureDescriptionActivity.ra(this.a, context, i, d);
            }
        });
        mChart.setXAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.hxp
            @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
            public final String getAxisLabel(int i, double d) {
                return WristTemperatureDescriptionActivity.sa(mChart, context, i, d);
            }
        });
        mChart.getAxisRight().setGridDashedLine(new DashPathEffect(new float[]{oth.a(context, 3.0f), oth.a(context, 3.0f)}, 0.0f));
        mChart.setGridLinePos(new float[]{0.0f, oth.e(context) - UIUtil.dip(context, 82.0f), (oth.e(context) / 2) - UIUtil.dip(context, 41.0f)});
        LocalDate localDateOf = LocalDate.of(2023, 1, 2);
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < 7; i++) {
            LocalDate localDatePlusDays = localDateOf.plusDays(i);
            Intrinsics.checkNotNullExpressionValue(localDatePlusDays, "plusDays(...)");
            arrayList.add(new TimeStampedData(ua(localDatePlusDays), 0.0f));
        }
        ((TimeStampedData) arrayList.get(0)).setY(0.5f);
        ((TimeStampedData) arrayList.get(1)).setY(0.0f);
        ((TimeStampedData) arrayList.get(2)).setY(1.8f);
        ((TimeStampedData) arrayList.get(3)).setY(-1.8f);
        ((TimeStampedData) arrayList.get(4)).setY(0.9f);
        ((TimeStampedData) arrayList.get(5)).setY(0.1f);
        ((TimeStampedData) arrayList.get(6)).setY(0.6f);
        mChart.setTimeXAxisMinimum(((TimeStampedData) arrayList.get(0)).getTimestamp());
        mChart.setTimeXAxisMaximum(((TimeStampedData) arrayList.get(arrayList.size() - 1)).getTimestamp());
        mChart.setVisibleXRange(7.0f, 7.0f);
        mChart.setEntryData(arrayList);
    }

    public final void ta(String str1, String str2, TextView textView) {
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(str2, Arrays.copyOf(new Object[]{str1}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(getColor(R$color.health_base_black_85alpha)), 0, str1.length(), 33);
        spannableStringBuilder.setSpan(new StyleSpan(1), 0, str1.length(), 33);
        textView.setText(spannableStringBuilder);
    }

    public final long ua(LocalDate localDate) {
        return localDate.atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli();
    }
}
