package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0014\u001a\u0004\b\u0016\u0010\u000bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/oplus/aiunit/vision/nab;", "", "", "imageKey", "matchedTimeStyleId", "reasonCode", "", "confidence", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "b", "c", "d", "Ljava/lang/Float;", "getConfidence", "()Ljava/lang/Float;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.nab, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class MatchedTimeStyleItem {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String imageKey;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String matchedTimeStyleId;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @Nullable
    public final String reasonCode;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @Nullable
    public final Float confidence;

    public MatchedTimeStyleItem(@NotNull String imageKey, @NotNull String matchedTimeStyleId, @Nullable String str, @Nullable Float f) {
        Intrinsics.checkNotNullParameter(imageKey, "imageKey");
        Intrinsics.checkNotNullParameter(matchedTimeStyleId, "matchedTimeStyleId");
        this.imageKey = imageKey;
        this.matchedTimeStyleId = matchedTimeStyleId;
        this.reasonCode = str;
        this.confidence = f;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getImageKey() {
        return this.imageKey;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getMatchedTimeStyleId() {
        return this.matchedTimeStyleId;
    }

    @Nullable
    /* renamed from: c, reason: from getter */
    public final String getReasonCode() {
        return this.reasonCode;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MatchedTimeStyleItem)) {
            return false;
        }
        MatchedTimeStyleItem matchedTimeStyleItem = (MatchedTimeStyleItem) other;
        return Intrinsics.areEqual(this.imageKey, matchedTimeStyleItem.imageKey) && Intrinsics.areEqual(this.matchedTimeStyleId, matchedTimeStyleItem.matchedTimeStyleId) && Intrinsics.areEqual(this.reasonCode, matchedTimeStyleItem.reasonCode) && Intrinsics.areEqual((Object) this.confidence, (Object) matchedTimeStyleItem.confidence);
    }

    public int hashCode() {
        int iHashCode = ((this.imageKey.hashCode() * 31) + this.matchedTimeStyleId.hashCode()) * 31;
        String str = this.reasonCode;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Float f = this.confidence;
        return iHashCode2 + (f != null ? f.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "MatchedTimeStyleItem(imageKey=" + this.imageKey + ", matchedTimeStyleId=" + this.matchedTimeStyleId + ", reasonCode=" + this.reasonCode + ", confidence=" + this.confidence + ")";
    }
}
