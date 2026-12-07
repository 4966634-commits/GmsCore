package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.annotation.NonNull;
import com.github.mikephil.charting.data.Entry;
import com.heytap.health.core.widget.charts.data.SleepBarData;
import com.heytap.health.core.widget.charts.formatter.MarkerViewValueFormatter;

/* loaded from: classes11.dex */
public class a7j extends MarkerViewValueFormatter {
    public final String a;
    public final String b;
    public String c = "yyyMMMd";

    public a7j(@NonNull Context context) {
        this.a = context.getString(com.heytap.health.sleep.R$string.health_sleep_charts_unit_hour);
        this.b = context.getString(com.heytap.health.sleep.R$string.health_sleep_charts_unit_minute);
    }

    public final SleepBarData a(Entry entry) {
        Object data = entry.getData();
        if (data instanceof SleepBarData) {
            return (SleepBarData) data;
        }
        return null;
    }

    public void b(String str) {
        this.c = str;
    }

    @Override // com.heytap.health.core.widget.charts.formatter.MarkerViewValueFormatter
    public String getContentLabel(Entry entry) {
        SleepBarData sleepBarDataA = a(entry);
        if (sleepBarDataA == null) {
            return "";
        }
        long deepSleep = ((sleepBarDataA.getDeepSleep() + sleepBarDataA.getLightSleep()) + sleepBarDataA.getEyeMovement()) / 60000;
        long j = deepSleep / 60;
        long j2 = deepSleep % 60;
        if (j > 0) {
            return j + this.a + j2 + this.b;
        }
        if (j2 <= 0) {
            return "--" + this.b;
        }
        return j2 + this.b;
    }

    @Override // com.heytap.health.core.widget.charts.formatter.MarkerViewValueFormatter
    public String getTitleLabel(Entry entry) {
        SleepBarData sleepBarDataA = a(entry);
        return sleepBarDataA == null ? "" : wv8.a.x(sleepBarDataA.getTimestamp(), this.c);
    }
}
