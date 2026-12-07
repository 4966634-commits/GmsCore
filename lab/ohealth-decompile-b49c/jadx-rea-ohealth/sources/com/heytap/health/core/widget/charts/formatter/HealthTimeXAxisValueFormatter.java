package com.heytap.health.core.widget.charts.formatter;

import android.text.format.DateFormat;
import androidx.annotation.NonNull;
import com.github.mikephil.charting.components.AxisBase;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;

/* loaded from: classes10.dex */
public abstract class HealthTimeXAxisValueFormatter<T> extends com.github.mikephil.charting.formatter.ValueFormatter {
    private static final String FIRST_DAY_LABEL_PATTERN = "MMMd";
    private static final String FIRST_MONTH_LABEL_PATTERN = "MMM";
    private Calendar calendar = Calendar.getInstance();
    private List<T> data;
    private Style style;

    public enum Style {
        WEEK,
        MONTH,
        YEAR
    }

    public HealthTimeXAxisValueFormatter(@NonNull Style style, List<T> list) {
        this.data = list;
        this.style = style;
    }

    @Override // com.github.mikephil.charting.formatter.ValueFormatter
    public String getAxisLabel(float f, AxisBase axisBase) {
        int i = (int) f;
        List<T> list = this.data;
        if (list == null || list.isEmpty() || i < 0 || i >= this.data.size()) {
            return super.getAxisLabel(f, axisBase);
        }
        T t = this.data.get(i);
        if (t == null) {
            return super.getAxisLabel(f, axisBase);
        }
        int i2 = 0;
        while (true) {
            float[] fArr = axisBase.mEntries;
            if (i2 >= fArr.length) {
                i2 = -1;
                break;
            }
            if (fArr[i2] == f) {
                break;
            }
            i2++;
        }
        if (i2 == 0) {
            Style style = Style.WEEK;
            Style style2 = this.style;
            return DateFormat.format(DateFormat.getBestDateTimePattern(Locale.getDefault(), (style == style2 || Style.MONTH == style2) ? FIRST_DAY_LABEL_PATTERN : FIRST_MONTH_LABEL_PATTERN), new Date(getTimestamp(t))).toString();
        }
        Calendar calendar = Calendar.getInstance();
        this.calendar = calendar;
        calendar.setTimeInMillis(getTimestamp(t));
        Style style3 = Style.WEEK;
        Style style4 = this.style;
        return (style3 == style4 || Style.MONTH == style4) ? String.valueOf(this.calendar.get(5)) : String.valueOf(this.calendar.get(2) + 1);
    }

    public abstract long getTimestamp(T t);
}
