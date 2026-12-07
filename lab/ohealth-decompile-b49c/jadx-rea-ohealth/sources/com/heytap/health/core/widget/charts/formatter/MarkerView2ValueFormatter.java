package com.heytap.health.core.widget.charts.formatter;

import com.github.mikephil.charting.data.Entry;

/* loaded from: classes10.dex */
public abstract class MarkerView2ValueFormatter extends com.github.mikephil.charting.formatter.ValueFormatter {
    public abstract String getLeftTitleLabel(Entry entry);

    public abstract String getLeftValueLabel(Entry entry);

    public abstract String getRightTitleLabel(Entry entry);

    public abstract String getRightValueLabel(Entry entry);

    public abstract String getTitleLabel(Entry entry);
}
