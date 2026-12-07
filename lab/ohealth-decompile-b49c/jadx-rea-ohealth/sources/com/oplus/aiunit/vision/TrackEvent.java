package com.oplus.aiunit.vision;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\b\u0080\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u000fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0011\u001a\u0004\b\u0014\u0010\u000f¨\u0006\u0015"}, d2 = {"Lcom/oplus/aiunit/vision/kpn;", "", "", "eventGroup", "eventId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "getEventGroup", "b", "getEventId", "core-statistics_release"}, k = 1, mv = {1, 4, 0})
/* renamed from: com.oplus.aiunit.vision.kpn, reason: from toString */
/* loaded from: classes12.dex */
public final /* data */ class TrackEvent {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String eventGroup;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String eventId;

    public TrackEvent(@NotNull String eventGroup, @NotNull String eventId) {
        Intrinsics.checkParameterIsNotNull(eventGroup, "eventGroup");
        Intrinsics.checkParameterIsNotNull(eventId, "eventId");
        this.eventGroup = eventGroup;
        this.eventId = eventId;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(TrackEvent.class, other != null ? other.getClass() : null)) {
            return false;
        }
        String str = this.eventGroup;
        if (other == null) {
            throw new TypeCastException("null cannot be cast to non-null type com.oplus.nearx.track.internal.model.TrackEvent");
        }
        TrackEvent trackEvent = (TrackEvent) other;
        return Intrinsics.areEqual(str, trackEvent.eventGroup) && Intrinsics.areEqual(this.eventId, trackEvent.eventId);
    }

    public int hashCode() {
        return (this.eventGroup.hashCode() * 31) + this.eventId.hashCode();
    }

    @NotNull
    public String toString() {
        return "TrackEvent(eventGroup=" + this.eventGroup + ", eventId=" + this.eventId + ")";
    }
}
