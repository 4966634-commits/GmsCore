package com.heytap.health.menstrual.data;

import androidx.annotation.Keep;
import androidx.health.connect.client.records.Vo2MaxRecord;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005¨\u0006\u0011"}, d2 = {"Lcom/heytap/health/menstrual/data/PredictDaysBean;", "", "predictDays", "", "<init>", "(I)V", "getPredictDays", "()I", "setPredictDays", "component1", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "toString", "", "menstrual_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final /* data */ class PredictDaysBean {
    private int predictDays;

    public PredictDaysBean() {
        this(0, 1, null);
    }

    public static /* synthetic */ PredictDaysBean copy$default(PredictDaysBean predictDaysBean, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = predictDaysBean.predictDays;
        }
        return predictDaysBean.copy(i);
    }

    /* renamed from: component1, reason: from getter */
    public final int getPredictDays() {
        return this.predictDays;
    }

    @NotNull
    public final PredictDaysBean copy(int predictDays) {
        return new PredictDaysBean(predictDays);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof PredictDaysBean) && this.predictDays == ((PredictDaysBean) other).predictDays;
    }

    public final int getPredictDays() {
        return this.predictDays;
    }

    public int hashCode() {
        return Integer.hashCode(this.predictDays);
    }

    public final void setPredictDays(int i) {
        this.predictDays = i;
    }

    @NotNull
    public String toString() {
        return "PredictDaysBean(predictDays=" + this.predictDays + ")";
    }

    public PredictDaysBean(int i) {
        this.predictDays = i;
    }

    public /* synthetic */ PredictDaysBean(int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0 : i);
    }
}
