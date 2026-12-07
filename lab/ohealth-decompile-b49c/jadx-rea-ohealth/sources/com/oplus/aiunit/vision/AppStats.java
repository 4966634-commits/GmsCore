package com.oplus.aiunit.vision;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengineservice.db.table.datacollection.DBDataCollection;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u001a\b\u0086\b\u0018\u00002\u00020\u0001BU\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0004\u0012\b\b\u0002\u0010\t\u001a\u00020\u0004\u0012\b\b\u0002\u0010\n\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0004\u0012\b\b\u0002\u0010\f\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u0010\"\u0004\b\u001a\u0010\u001bR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b\"\u0010\u0012\"\u0004\b$\u0010%R\"\u0010\b\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010\u001d\u001a\u0004\b\u0017\u0010\u001f\"\u0004\b'\u0010!R\"\u0010\t\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001d\u001a\u0004\b&\u0010\u001f\"\u0004\b(\u0010!R\"\u0010\n\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010#\u001a\u0004\b)\u0010\u0012\"\u0004\b*\u0010%R\"\u0010\u000b\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010\u001d\u001a\u0004\b+\u0010\u001f\"\u0004\b,\u0010!R\"\u0010\f\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010\u001d\u001a\u0004\b\u001c\u0010\u001f\"\u0004\b-\u0010!¨\u0006."}, d2 = {"Lcom/oplus/aiunit/vision/wi0;", "", "", "packageName", "", "totalTimeUsed", "", DBDataCollection.COUNT, "beginTime", "endTime", "bucketType", "transformTime", "bucketTime", "<init>", "(Ljava/lang/String;JIJJIJJ)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "e", CmcdData.STREAM_TYPE_LIVE, "(Ljava/lang/String;)V", "b", "J", "f", "()J", CmcdData.OBJECT_TYPE_MANIFEST, "(J)V", "c", "I", "j", "(I)V", "d", "g", "k", "getBucketType", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "getTransformTime", "setTransformTime", CmcdData.STREAMING_FORMAT_HLS, "usagecalculate_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.wi0, reason: from toString */
/* loaded from: classes12.dex */
public final /* data */ class AppStats {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public String packageName;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public long totalTimeUsed;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public int count;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public long beginTime;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public long endTime;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public int bucketType;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public long transformTime;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public long bucketTime;

    public AppStats(@NotNull String packageName, long j, int i, long j2, long j3, int i2, long j4, long j5) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        this.packageName = packageName;
        this.totalTimeUsed = j;
        this.count = i;
        this.beginTime = j2;
        this.endTime = j3;
        this.bucketType = i2;
        this.transformTime = j4;
        this.bucketTime = j5;
    }

    /* renamed from: a, reason: from getter */
    public final long getBeginTime() {
        return this.beginTime;
    }

    /* renamed from: b, reason: from getter */
    public final long getBucketTime() {
        return this.bucketTime;
    }

    /* renamed from: c, reason: from getter */
    public final int getCount() {
        return this.count;
    }

    /* renamed from: d, reason: from getter */
    public final long getEndTime() {
        return this.endTime;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String getPackageName() {
        return this.packageName;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AppStats)) {
            return false;
        }
        AppStats appStats = (AppStats) other;
        return Intrinsics.areEqual(this.packageName, appStats.packageName) && this.totalTimeUsed == appStats.totalTimeUsed && this.count == appStats.count && this.beginTime == appStats.beginTime && this.endTime == appStats.endTime && this.bucketType == appStats.bucketType && this.transformTime == appStats.transformTime && this.bucketTime == appStats.bucketTime;
    }

    /* renamed from: f, reason: from getter */
    public final long getTotalTimeUsed() {
        return this.totalTimeUsed;
    }

    public final void g(long j) {
        this.beginTime = j;
    }

    public final void h(long j) {
        this.bucketTime = j;
    }

    public int hashCode() {
        return (((((((((((((this.packageName.hashCode() * 31) + Long.hashCode(this.totalTimeUsed)) * 31) + Integer.hashCode(this.count)) * 31) + Long.hashCode(this.beginTime)) * 31) + Long.hashCode(this.endTime)) * 31) + Integer.hashCode(this.bucketType)) * 31) + Long.hashCode(this.transformTime)) * 31) + Long.hashCode(this.bucketTime);
    }

    public final void i(int i) {
        this.bucketType = i;
    }

    public final void j(int i) {
        this.count = i;
    }

    public final void k(long j) {
        this.endTime = j;
    }

    public final void l(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.packageName = str;
    }

    public final void m(long j) {
        this.totalTimeUsed = j;
    }

    @NotNull
    public String toString() {
        return "AppStats(packageName=" + ((Object) e4e.f(this.packageName)) + ", totalTimeUsed=" + this.totalTimeUsed + ", count=" + this.count + ", beginTime=" + this.beginTime + ", endTime=" + this.endTime + ", bucketType=" + this.bucketType + ", transformTime=" + this.transformTime + ", bucketTime=" + this.bucketTime + ')';
    }

    public /* synthetic */ AppStats(String str, long j, int i, long j2, long j3, int i2, long j4, long j5, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i3 & 2) != 0 ? 0L : j, (i3 & 4) != 0 ? 0 : i, (i3 & 8) != 0 ? 0L : j2, (i3 & 16) != 0 ? 0L : j3, (i3 & 32) != 0 ? 1 : i2, (i3 & 64) != 0 ? 0L : j4, (i3 & 128) != 0 ? 0L : j5);
    }
}
