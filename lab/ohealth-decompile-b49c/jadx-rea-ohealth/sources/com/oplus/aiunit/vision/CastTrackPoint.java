package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0017\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0014\u001a\u00020\n2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0017\u001a\u0004\b\u001b\u0010\u0019R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u0016\u0010\u001eR\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001d\u001a\u0004\b\u001a\u0010\u001eR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\u0012R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b\u001c\u0010$¨\u0006%"}, d2 = {"Lcom/oplus/aiunit/vision/h13;", "", "", "seq", "timestampMs", "", "latitudeWgs84", "longitudeWgs84", "", "gpsStatus", "", "paused", "<init>", "(JJDDIZ)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "J", "d", "()J", "b", "getTimestampMs", "c", "D", "()D", "e", "I", "getGpsStatus", "f", "Z", "()Z", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCastTrackModels.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CastTrackModels.kt\ncom/heytap/sports/cast/track/CastTrackPoint\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,263:1\n1#2:264\n*E\n"})
/* renamed from: com.oplus.aiunit.vision.h13, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class CastTrackPoint {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final long seq;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final long timestampMs;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final double latitudeWgs84;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final double longitudeWgs84;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final int gpsStatus;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final boolean paused;

    public CastTrackPoint(long j, long j2, double d, double d2, int i, boolean z) {
        this.seq = j;
        this.timestampMs = j2;
        this.latitudeWgs84 = d;
        this.longitudeWgs84 = d2;
        this.gpsStatus = i;
        this.paused = z;
        if (j < 0) {
            throw new IllegalArgumentException("seq must be non-negative");
        }
        if (-90.0d > d || d > 90.0d) {
            throw new IllegalArgumentException("latitude must be WGS84 degrees");
        }
        if (-180.0d > d2 || d2 > 180.0d) {
            throw new IllegalArgumentException("longitude must be WGS84 degrees");
        }
    }

    /* renamed from: a, reason: from getter */
    public final double getLatitudeWgs84() {
        return this.latitudeWgs84;
    }

    /* renamed from: b, reason: from getter */
    public final double getLongitudeWgs84() {
        return this.longitudeWgs84;
    }

    /* renamed from: c, reason: from getter */
    public final boolean getPaused() {
        return this.paused;
    }

    /* renamed from: d, reason: from getter */
    public final long getSeq() {
        return this.seq;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CastTrackPoint)) {
            return false;
        }
        CastTrackPoint castTrackPoint = (CastTrackPoint) other;
        return this.seq == castTrackPoint.seq && this.timestampMs == castTrackPoint.timestampMs && Double.compare(this.latitudeWgs84, castTrackPoint.latitudeWgs84) == 0 && Double.compare(this.longitudeWgs84, castTrackPoint.longitudeWgs84) == 0 && this.gpsStatus == castTrackPoint.gpsStatus && this.paused == castTrackPoint.paused;
    }

    public int hashCode() {
        return (((((((((Long.hashCode(this.seq) * 31) + Long.hashCode(this.timestampMs)) * 31) + Double.hashCode(this.latitudeWgs84)) * 31) + Double.hashCode(this.longitudeWgs84)) * 31) + Integer.hashCode(this.gpsStatus)) * 31) + Boolean.hashCode(this.paused);
    }

    @NotNull
    public String toString() {
        return "CastTrackPoint(seq=" + this.seq + ", timestampMs=" + this.timestampMs + ", latitudeWgs84=" + this.latitudeWgs84 + ", longitudeWgs84=" + this.longitudeWgs84 + ", gpsStatus=" + this.gpsStatus + ", paused=" + this.paused + ")";
    }
}
