package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.time.LocalDate;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u000eR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0013\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/oplus/aiunit/vision/ji7;", "", "", "timeMillis", "", "hr", "Ljava/time/LocalDate;", "date", "<init>", "(JILjava/time/LocalDate;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "J", "c", "()J", "b", "I", "Ljava/time/LocalDate;", "()Ljava/time/LocalDate;", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.ji7, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class FatMaxTrendPoint {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final long timeMillis;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final int hr;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final LocalDate date;

    public FatMaxTrendPoint(long j, int i, @NotNull LocalDate date) {
        Intrinsics.checkNotNullParameter(date, "date");
        this.timeMillis = j;
        this.hr = i;
        this.date = date;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final LocalDate getDate() {
        return this.date;
    }

    /* renamed from: b, reason: from getter */
    public final int getHr() {
        return this.hr;
    }

    /* renamed from: c, reason: from getter */
    public final long getTimeMillis() {
        return this.timeMillis;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FatMaxTrendPoint)) {
            return false;
        }
        FatMaxTrendPoint fatMaxTrendPoint = (FatMaxTrendPoint) other;
        return this.timeMillis == fatMaxTrendPoint.timeMillis && this.hr == fatMaxTrendPoint.hr && Intrinsics.areEqual(this.date, fatMaxTrendPoint.date);
    }

    public int hashCode() {
        return (((Long.hashCode(this.timeMillis) * 31) + Integer.hashCode(this.hr)) * 31) + this.date.hashCode();
    }

    @NotNull
    public String toString() {
        return "FatMaxTrendPoint(timeMillis=" + this.timeMillis + ", hr=" + this.hr + ", date=" + this.date + ")";
    }
}
