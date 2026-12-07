package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0081\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\nR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0016\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/oplus/aiunit/vision/h2n;", "", "", "imageKey", "matchedTimeStyleId", "Lcom/oplus/aiunit/vision/k2n;", "timeState", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/oplus/aiunit/vision/k2n;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "getImageKey", "b", "getMatchedTimeStyleId", "c", "Lcom/oplus/aiunit/vision/k2n;", "getTimeState", "()Lcom/oplus/aiunit/vision/k2n;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.h2n, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class TemplateTimeRenderItemSnapshot {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @Nullable
    public final String imageKey;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @Nullable
    public final String matchedTimeStyleId;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final TemplateTimeStateSnapshot timeState;

    public TemplateTimeRenderItemSnapshot(@Nullable String str, @Nullable String str2, @NotNull TemplateTimeStateSnapshot timeState) {
        Intrinsics.checkNotNullParameter(timeState, "timeState");
        this.imageKey = str;
        this.matchedTimeStyleId = str2;
        this.timeState = timeState;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TemplateTimeRenderItemSnapshot)) {
            return false;
        }
        TemplateTimeRenderItemSnapshot templateTimeRenderItemSnapshot = (TemplateTimeRenderItemSnapshot) other;
        return Intrinsics.areEqual(this.imageKey, templateTimeRenderItemSnapshot.imageKey) && Intrinsics.areEqual(this.matchedTimeStyleId, templateTimeRenderItemSnapshot.matchedTimeStyleId) && Intrinsics.areEqual(this.timeState, templateTimeRenderItemSnapshot.timeState);
    }

    public int hashCode() {
        String str = this.imageKey;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.matchedTimeStyleId;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.timeState.hashCode();
    }

    @NotNull
    public String toString() {
        return "TemplateTimeRenderItemSnapshot(imageKey=" + this.imageKey + ", matchedTimeStyleId=" + this.matchedTimeStyleId + ", timeState=" + this.timeState + ")";
    }
}
