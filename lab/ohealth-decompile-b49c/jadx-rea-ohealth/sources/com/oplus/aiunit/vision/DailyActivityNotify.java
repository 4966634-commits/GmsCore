package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0014\u001a\u0004\b\u0016\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0017\u0010\u0015R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0014\u001a\u0004\b\u0018\u0010\u0015¨\u0006\u0019"}, d2 = {"Lcom/oplus/aiunit/vision/os4;", "", "Lcom/oplus/aiunit/vision/oue;", "activityComplete", "activityPraise", "dailyReport", "weekReport", "<init>", "(Lcom/oplus/aiunit/vision/oue;Lcom/oplus/aiunit/vision/oue;Lcom/oplus/aiunit/vision/oue;Lcom/oplus/aiunit/vision/oue;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/oplus/aiunit/vision/oue;", "()Lcom/oplus/aiunit/vision/oue;", "b", "c", "d", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.os4, reason: from toString */
/* loaded from: classes11.dex */
public final /* data */ class DailyActivityNotify {
    public static final int e = PrefStruct.f;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final PrefStruct activityComplete;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @Nullable
    public final PrefStruct activityPraise;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final PrefStruct dailyReport;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final PrefStruct weekReport;

    public DailyActivityNotify(@NotNull PrefStruct activityComplete, @Nullable PrefStruct prefStruct, @NotNull PrefStruct dailyReport, @NotNull PrefStruct weekReport) {
        Intrinsics.checkNotNullParameter(activityComplete, "activityComplete");
        Intrinsics.checkNotNullParameter(dailyReport, "dailyReport");
        Intrinsics.checkNotNullParameter(weekReport, "weekReport");
        this.activityComplete = activityComplete;
        this.activityPraise = prefStruct;
        this.dailyReport = dailyReport;
        this.weekReport = weekReport;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final PrefStruct getActivityComplete() {
        return this.activityComplete;
    }

    @Nullable
    /* renamed from: b, reason: from getter */
    public final PrefStruct getActivityPraise() {
        return this.activityPraise;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final PrefStruct getDailyReport() {
        return this.dailyReport;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final PrefStruct getWeekReport() {
        return this.weekReport;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DailyActivityNotify)) {
            return false;
        }
        DailyActivityNotify dailyActivityNotify = (DailyActivityNotify) other;
        return Intrinsics.areEqual(this.activityComplete, dailyActivityNotify.activityComplete) && Intrinsics.areEqual(this.activityPraise, dailyActivityNotify.activityPraise) && Intrinsics.areEqual(this.dailyReport, dailyActivityNotify.dailyReport) && Intrinsics.areEqual(this.weekReport, dailyActivityNotify.weekReport);
    }

    public int hashCode() {
        int iHashCode = this.activityComplete.hashCode() * 31;
        PrefStruct prefStruct = this.activityPraise;
        return ((((iHashCode + (prefStruct == null ? 0 : prefStruct.hashCode())) * 31) + this.dailyReport.hashCode()) * 31) + this.weekReport.hashCode();
    }

    @NotNull
    public String toString() {
        return "DailyActivityNotify(activityComplete=" + this.activityComplete + ", activityPraise=" + this.activityPraise + ", dailyReport=" + this.dailyReport + ", weekReport=" + this.weekReport + ")";
    }
}
