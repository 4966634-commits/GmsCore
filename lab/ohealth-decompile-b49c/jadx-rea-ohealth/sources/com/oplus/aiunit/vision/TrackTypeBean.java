package com.oplus.aiunit.vision;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0010\u0010\t¨\u0006\u0014"}, d2 = {"Lcom/oplus/aiunit/vision/wrn;", "", "", "trackType", "", "systemProperty", "<init>", "(ILjava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "b", "Ljava/lang/String;", "core-statistics_release"}, k = 1, mv = {1, 4, 0})
/* renamed from: com.oplus.aiunit.vision.wrn, reason: from toString */
/* loaded from: classes12.dex */
public final /* data */ class TrackTypeBean {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final int trackType;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String systemProperty;

    public TrackTypeBean(int i, @NotNull String systemProperty) {
        Intrinsics.checkParameterIsNotNull(systemProperty, "systemProperty");
        this.trackType = i;
        this.systemProperty = systemProperty;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getSystemProperty() {
        return this.systemProperty;
    }

    /* renamed from: b, reason: from getter */
    public final int getTrackType() {
        return this.trackType;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TrackTypeBean)) {
            return false;
        }
        TrackTypeBean trackTypeBean = (TrackTypeBean) other;
        return this.trackType == trackTypeBean.trackType && Intrinsics.areEqual(this.systemProperty, trackTypeBean.systemProperty);
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.trackType) * 31;
        String str = this.systemProperty;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "TrackTypeBean(trackType=" + this.trackType + ", systemProperty=" + this.systemProperty + ")";
    }

    public /* synthetic */ TrackTypeBean(int i, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, (i2 & 2) != 0 ? "" : str);
    }
}
