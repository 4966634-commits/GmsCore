package com.heytap.health.core.widget.charts.data;

import com.github.mikephil.charting.data.CandleDataSet;
import com.github.mikephil.charting.data.CombinedData;
import com.github.mikephil.charting.data.LineDataSet;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/heytap/health/core/widget/charts/data/HealthLineCandleCombinedData;", "Lcom/github/mikephil/charting/data/CombinedData;", "lineDataSet", "Lcom/github/mikephil/charting/data/LineDataSet;", "candleDataSet", "Lcom/github/mikephil/charting/data/CandleDataSet;", "<init>", "(Lcom/github/mikephil/charting/data/LineDataSet;Lcom/github/mikephil/charting/data/CandleDataSet;)V", "getLineDataSet", "()Lcom/github/mikephil/charting/data/LineDataSet;", "setLineDataSet", "(Lcom/github/mikephil/charting/data/LineDataSet;)V", "getCandleDataSet", "()Lcom/github/mikephil/charting/data/CandleDataSet;", "setCandleDataSet", "(Lcom/github/mikephil/charting/data/CandleDataSet;)V", "lib_chart_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class HealthLineCandleCombinedData extends CombinedData {

    @Nullable
    private CandleDataSet candleDataSet;

    @Nullable
    private LineDataSet lineDataSet;

    /* JADX WARN: Multi-variable type inference failed */
    public HealthLineCandleCombinedData() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    @Nullable
    public final CandleDataSet getCandleDataSet() {
        return this.candleDataSet;
    }

    @Nullable
    public final LineDataSet getLineDataSet() {
        return this.lineDataSet;
    }

    public final void setCandleDataSet(@Nullable CandleDataSet candleDataSet) {
        this.candleDataSet = candleDataSet;
    }

    public final void setLineDataSet(@Nullable LineDataSet lineDataSet) {
        this.lineDataSet = lineDataSet;
    }

    public /* synthetic */ HealthLineCandleCombinedData(LineDataSet lineDataSet, CandleDataSet candleDataSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : lineDataSet, (i & 2) != 0 ? null : candleDataSet);
    }

    public HealthLineCandleCombinedData(@Nullable LineDataSet lineDataSet, @Nullable CandleDataSet candleDataSet) {
        this.lineDataSet = lineDataSet;
        this.candleDataSet = candleDataSet;
    }
}
