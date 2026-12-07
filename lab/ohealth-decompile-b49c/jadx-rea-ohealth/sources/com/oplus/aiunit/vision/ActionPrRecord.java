package com.oplus.aiunit.vision;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0010\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0011\u001a\u00020\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0014\u001a\u0004\b\u0019\u0010\u000fR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0014\u001a\u0004\b\u001a\u0010\u000fR\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0015\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/oplus/aiunit/vision/tr;", "", "", "actionId", "", "hasTrainedOnce", "bestReps", "bestWeightKgX100", "bestDurationSec", "<init>", "(IZIII)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "b", "Z", "e", "()Z", "c", "d", "device_data_sync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.tr, reason: from toString */
/* loaded from: classes8.dex */
public final /* data */ class ActionPrRecord {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final int actionId;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final boolean hasTrainedOnce;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final int bestReps;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final int bestWeightKgX100;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final int bestDurationSec;

    public ActionPrRecord(int i, boolean z, int i2, int i3, int i4) {
        this.actionId = i;
        this.hasTrainedOnce = z;
        this.bestReps = i2;
        this.bestWeightKgX100 = i3;
        this.bestDurationSec = i4;
    }

    /* renamed from: a, reason: from getter */
    public final int getActionId() {
        return this.actionId;
    }

    /* renamed from: b, reason: from getter */
    public final int getBestDurationSec() {
        return this.bestDurationSec;
    }

    /* renamed from: c, reason: from getter */
    public final int getBestReps() {
        return this.bestReps;
    }

    /* renamed from: d, reason: from getter */
    public final int getBestWeightKgX100() {
        return this.bestWeightKgX100;
    }

    /* renamed from: e, reason: from getter */
    public final boolean getHasTrainedOnce() {
        return this.hasTrainedOnce;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ActionPrRecord)) {
            return false;
        }
        ActionPrRecord actionPrRecord = (ActionPrRecord) other;
        return this.actionId == actionPrRecord.actionId && this.hasTrainedOnce == actionPrRecord.hasTrainedOnce && this.bestReps == actionPrRecord.bestReps && this.bestWeightKgX100 == actionPrRecord.bestWeightKgX100 && this.bestDurationSec == actionPrRecord.bestDurationSec;
    }

    public int hashCode() {
        return (((((((Integer.hashCode(this.actionId) * 31) + Boolean.hashCode(this.hasTrainedOnce)) * 31) + Integer.hashCode(this.bestReps)) * 31) + Integer.hashCode(this.bestWeightKgX100)) * 31) + Integer.hashCode(this.bestDurationSec);
    }

    @NotNull
    public String toString() {
        return "ActionPrRecord(actionId=" + this.actionId + ", hasTrainedOnce=" + this.hasTrainedOnce + ", bestReps=" + this.bestReps + ", bestWeightKgX100=" + this.bestWeightKgX100 + ", bestDurationSec=" + this.bestDurationSec + ")";
    }

    public /* synthetic */ ActionPrRecord(int i, boolean z, int i2, int i3, int i4, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, (i5 & 2) != 0 ? false : z, (i5 & 4) != 0 ? 0 : i2, (i5 & 8) != 0 ? 0 : i3, (i5 & 16) != 0 ? 0 : i4);
    }
}
