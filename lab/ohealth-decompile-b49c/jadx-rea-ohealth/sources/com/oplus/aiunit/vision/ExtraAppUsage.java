package com.oplus.aiunit.vision;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.offline.DownloadService;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u000b\"\u0004\b\u0014\u0010\u0015R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\r\"\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lcom/oplus/aiunit/vision/tc7;", "", "", "packageName", "", "timeStamp", "", DownloadService.KEY_FOREGROUND, "<init>", "(Ljava/lang/String;JI)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "setPackageName", "(Ljava/lang/String;)V", "b", "J", "()J", "setTimeStamp", "(J)V", "c", "I", "getForeground", "setForeground", "(I)V", "usagecalculate_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.tc7, reason: from toString */
/* loaded from: classes12.dex */
public final /* data */ class ExtraAppUsage {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public String packageName;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public long timeStamp;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public int foreground;

    public ExtraAppUsage(@NotNull String packageName, long j, int i) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        this.packageName = packageName;
        this.timeStamp = j;
        this.foreground = i;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getPackageName() {
        return this.packageName;
    }

    /* renamed from: b, reason: from getter */
    public final long getTimeStamp() {
        return this.timeStamp;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExtraAppUsage)) {
            return false;
        }
        ExtraAppUsage extraAppUsage = (ExtraAppUsage) other;
        return Intrinsics.areEqual(this.packageName, extraAppUsage.packageName) && this.timeStamp == extraAppUsage.timeStamp && this.foreground == extraAppUsage.foreground;
    }

    public int hashCode() {
        return (((this.packageName.hashCode() * 31) + Long.hashCode(this.timeStamp)) * 31) + Integer.hashCode(this.foreground);
    }

    @NotNull
    public String toString() {
        return "ExtraAppUsage(packageName=" + ((Object) e4e.f(this.packageName)) + ", timeStamp=" + this.timeStamp + ", foreground=" + this.foreground + ')';
    }
}
