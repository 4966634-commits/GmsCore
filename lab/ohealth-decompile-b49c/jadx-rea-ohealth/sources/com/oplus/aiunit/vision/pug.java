package com.oplus.aiunit.vision;

import com.heytap.health.core.widget.charts.formatter.AxisValueFormatter;
import java.math.BigDecimal;
import java.math.RoundingMode;

/* loaded from: classes11.dex */
public class pug implements AxisValueFormatter {
    @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
    public String getAxisLabel(int i, double d) {
        return "\u202a" + d3d.b(new BigDecimal(d).setScale(1, RoundingMode.HALF_UP).doubleValue(), 1) + "H\u202c";
    }
}
