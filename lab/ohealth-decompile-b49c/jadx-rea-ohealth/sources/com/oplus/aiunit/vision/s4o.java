package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\n\"\u0004\b\u0015\u0010\u0016R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR$\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0017\u001a\u0004\b\u0012\u0010\u0019\"\u0004\b\u001c\u0010\u001b¨\u0006\u001d"}, d2 = {"Lcom/oplus/aiunit/vision/s4o;", "", "", "packageName", "", "startTime", "duration", "<init>", "(Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "b", "setPackageName", "(Ljava/lang/String;)V", "Ljava/lang/Long;", "c", "()Ljava/lang/Long;", "setStartTime", "(Ljava/lang/Long;)V", "d", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final /* data */ class s4o {

    /* renamed from: a, reason: from kotlin metadata */
    @Nullable
    public String packageName;

    /* renamed from: b, reason: from kotlin metadata */
    @Nullable
    public Long startTime;

    /* renamed from: c, reason: from kotlin metadata */
    @Nullable
    public Long duration;

    public s4o(@Nullable String str, @Nullable Long l, @Nullable Long l2) {
        this.packageName = str;
        this.startTime = l;
        this.duration = l2;
    }

    @Nullable
    /* renamed from: a, reason: from getter */
    public final Long getDuration() {
        return this.duration;
    }

    @Nullable
    /* renamed from: b, reason: from getter */
    public final String getPackageName() {
        return this.packageName;
    }

    @Nullable
    /* renamed from: c, reason: from getter */
    public final Long getStartTime() {
        return this.startTime;
    }

    public final void d(@Nullable Long l) {
        this.duration = l;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof s4o)) {
            return false;
        }
        s4o s4oVar = (s4o) other;
        return Intrinsics.areEqual(this.packageName, s4oVar.packageName) && Intrinsics.areEqual(this.startTime, s4oVar.startTime) && Intrinsics.areEqual(this.duration, s4oVar.duration);
    }

    public int hashCode() {
        String str = this.packageName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Long l = this.startTime;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.duration;
        return iHashCode2 + (l2 != null ? l2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String str = this.packageName;
        Long l = this.startTime;
        return "Usage(packageName=" + str + ", startTime=" + l + ", :" + wv8.a.x(l != null ? l.longValue() : 0L, "yyy-MMM-dd HH:mm:ss") + " ,duration=" + this.duration + ")";
    }
}
