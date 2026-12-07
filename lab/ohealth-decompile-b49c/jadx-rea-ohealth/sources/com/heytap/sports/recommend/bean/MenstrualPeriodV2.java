package com.heytap.sports.recommend.bean;

import androidx.annotation.Keep;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Keep
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\n¨\u0006\u0016"}, d2 = {"Lcom/heytap/sports/recommend/bean/MenstrualPeriodV2;", "", "type", "", "day", "<init>", "(II)V", "getType", "()I", "setType", "(I)V", "getDay", "setDay", "component1", "component2", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "toString", "", "recommend_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final /* data */ class MenstrualPeriodV2 {
    public static final int $stable = 8;
    private int day;
    private int type;

    public MenstrualPeriodV2(int i, int i2) {
        this.type = i;
        this.day = i2;
    }

    public static /* synthetic */ MenstrualPeriodV2 copy$default(MenstrualPeriodV2 menstrualPeriodV2, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = menstrualPeriodV2.type;
        }
        if ((i3 & 2) != 0) {
            i2 = menstrualPeriodV2.day;
        }
        return menstrualPeriodV2.copy(i, i2);
    }

    /* renamed from: component1, reason: from getter */
    public final int getType() {
        return this.type;
    }

    /* renamed from: component2, reason: from getter */
    public final int getDay() {
        return this.day;
    }

    @NotNull
    public final MenstrualPeriodV2 copy(int type, int day) {
        return new MenstrualPeriodV2(type, day);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MenstrualPeriodV2)) {
            return false;
        }
        MenstrualPeriodV2 menstrualPeriodV2 = (MenstrualPeriodV2) other;
        return this.type == menstrualPeriodV2.type && this.day == menstrualPeriodV2.day;
    }

    public final int getDay() {
        return this.day;
    }

    public final int getType() {
        return this.type;
    }

    public int hashCode() {
        return (Integer.hashCode(this.type) * 31) + Integer.hashCode(this.day);
    }

    public final void setDay(int i) {
        this.day = i;
    }

    public final void setType(int i) {
        this.type = i;
    }

    @NotNull
    public String toString() {
        return "MenstrualPeriodV2(type=" + this.type + ", day=" + this.day + ")";
    }
}
