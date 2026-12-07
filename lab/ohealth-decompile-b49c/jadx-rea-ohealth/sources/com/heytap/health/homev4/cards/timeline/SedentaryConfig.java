package com.heytap.health.homev4.cards.timeline;

import androidx.annotation.Keep;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Keep
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/heytap/health/homev4/cards/timeline/SedentaryConfig;", "", "keepTimeLeast", "", "startMinute", "endMinute", "<init>", "(III)V", "getKeepTimeLeast", "()I", "getStartMinute", "getEndMinute", "component1", "component2", "component3", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "toString", "", "home_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final /* data */ class SedentaryConfig {
    public static final int $stable = 0;
    private final int endMinute;
    private final int keepTimeLeast;
    private final int startMinute;

    public SedentaryConfig(int i, int i2, int i3) {
        this.keepTimeLeast = i;
        this.startMinute = i2;
        this.endMinute = i3;
    }

    public static /* synthetic */ SedentaryConfig copy$default(SedentaryConfig sedentaryConfig, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = sedentaryConfig.keepTimeLeast;
        }
        if ((i4 & 2) != 0) {
            i2 = sedentaryConfig.startMinute;
        }
        if ((i4 & 4) != 0) {
            i3 = sedentaryConfig.endMinute;
        }
        return sedentaryConfig.copy(i, i2, i3);
    }

    /* renamed from: component1, reason: from getter */
    public final int getKeepTimeLeast() {
        return this.keepTimeLeast;
    }

    /* renamed from: component2, reason: from getter */
    public final int getStartMinute() {
        return this.startMinute;
    }

    /* renamed from: component3, reason: from getter */
    public final int getEndMinute() {
        return this.endMinute;
    }

    @NotNull
    public final SedentaryConfig copy(int keepTimeLeast, int startMinute, int endMinute) {
        return new SedentaryConfig(keepTimeLeast, startMinute, endMinute);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SedentaryConfig)) {
            return false;
        }
        SedentaryConfig sedentaryConfig = (SedentaryConfig) other;
        return this.keepTimeLeast == sedentaryConfig.keepTimeLeast && this.startMinute == sedentaryConfig.startMinute && this.endMinute == sedentaryConfig.endMinute;
    }

    public final int getEndMinute() {
        return this.endMinute;
    }

    public final int getKeepTimeLeast() {
        return this.keepTimeLeast;
    }

    public final int getStartMinute() {
        return this.startMinute;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.keepTimeLeast) * 31) + Integer.hashCode(this.startMinute)) * 31) + Integer.hashCode(this.endMinute);
    }

    @NotNull
    public String toString() {
        return "SedentaryConfig(keepTimeLeast=" + this.keepTimeLeast + ", startMinute=" + this.startMinute + ", endMinute=" + this.endMinute + ")";
    }
}
