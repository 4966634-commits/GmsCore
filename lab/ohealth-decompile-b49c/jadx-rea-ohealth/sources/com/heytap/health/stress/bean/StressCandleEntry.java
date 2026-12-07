package com.heytap.health.stress.bean;

import androidx.health.connect.client.records.OvulationTestRecord;
import com.heytap.health.core.widget.charts.data.HealthCandleEntry;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0007\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/heytap/health/stress/bean/StressCandleEntry;", "Lcom/heytap/health/core/widget/charts/data/HealthCandleEntry;", "avgStress", "", "x", "", "low", OvulationTestRecord.Result.HIGH, "data", "", "<init>", "(IFFFLjava/lang/Object;)V", "getAvgStress", "()I", "setAvgStress", "(I)V", "stress_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class StressCandleEntry extends HealthCandleEntry {
    private int avgStress;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StressCandleEntry(int i, float f, float f2, float f3, @NotNull Object data) {
        super(f, f2, f3, data);
        Intrinsics.checkNotNullParameter(data, "data");
        this.avgStress = i;
    }

    public final int getAvgStress() {
        return this.avgStress;
    }

    public final void setAvgStress(int i) {
        this.avgStress = i;
    }
}
