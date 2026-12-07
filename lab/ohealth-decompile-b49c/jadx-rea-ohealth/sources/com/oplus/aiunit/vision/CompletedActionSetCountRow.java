package com.oplus.aiunit.vision;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0012\u0010\u000b¨\u0006\u0013"}, d2 = {"Lcom/oplus/aiunit/vision/el3;", "", "", "actionId", "setCount", "<init>", "(II)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "b", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.el3, reason: from toString */
/* loaded from: classes8.dex */
public final /* data */ class CompletedActionSetCountRow {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final int actionId;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final int setCount;

    public CompletedActionSetCountRow(int i, int i2) {
        this.actionId = i;
        this.setCount = i2;
    }

    /* renamed from: a, reason: from getter */
    public final int getActionId() {
        return this.actionId;
    }

    /* renamed from: b, reason: from getter */
    public final int getSetCount() {
        return this.setCount;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CompletedActionSetCountRow)) {
            return false;
        }
        CompletedActionSetCountRow completedActionSetCountRow = (CompletedActionSetCountRow) other;
        return this.actionId == completedActionSetCountRow.actionId && this.setCount == completedActionSetCountRow.setCount;
    }

    public int hashCode() {
        return (Integer.hashCode(this.actionId) * 31) + Integer.hashCode(this.setCount);
    }

    @NotNull
    public String toString() {
        return "CompletedActionSetCountRow(actionId=" + this.actionId + ", setCount=" + this.setCount + ")";
    }
}
