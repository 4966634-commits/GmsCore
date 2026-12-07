package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00028\u0000¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00028\u00008\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0012\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/oplus/aiunit/vision/vok;", ExifInterface.GPS_DIRECTION_TRUE, "", "", "sessionId", "payload", "<init>", "(JLjava/lang/Object;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "J", "b", "()J", "Ljava/lang/Object;", "()Ljava/lang/Object;", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.vok, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class SportSessionEnvelope<T> {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final long sessionId;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final T payload;

    public SportSessionEnvelope(long j, T t) {
        this.sessionId = j;
        this.payload = t;
    }

    public final T a() {
        return this.payload;
    }

    /* renamed from: b, reason: from getter */
    public final long getSessionId() {
        return this.sessionId;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SportSessionEnvelope)) {
            return false;
        }
        SportSessionEnvelope sportSessionEnvelope = (SportSessionEnvelope) other;
        return this.sessionId == sportSessionEnvelope.sessionId && Intrinsics.areEqual(this.payload, sportSessionEnvelope.payload);
    }

    public int hashCode() {
        int iHashCode = Long.hashCode(this.sessionId) * 31;
        T t = this.payload;
        return iHashCode + (t == null ? 0 : t.hashCode());
    }

    @NotNull
    public String toString() {
        return "SportSessionEnvelope(sessionId=" + this.sessionId + ", payload=" + this.payload + ")";
    }
}
