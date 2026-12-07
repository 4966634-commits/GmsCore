package com.oplus.aiunit.vision;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/oplus/aiunit/vision/wr;", "", "", "updatedAtMillis", "", "Lcom/oplus/aiunit/vision/tr;", "records", "<init>", "(JLjava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "J", "b", "()J", "Ljava/util/List;", "()Ljava/util/List;", "device_data_sync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.wr, reason: from toString */
/* loaded from: classes8.dex */
public final /* data */ class ActionPrSnapshotBundle {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final long updatedAtMillis;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<ActionPrRecord> records;

    public ActionPrSnapshotBundle(long j, @NotNull List<ActionPrRecord> records) {
        Intrinsics.checkNotNullParameter(records, "records");
        this.updatedAtMillis = j;
        this.records = records;
    }

    @NotNull
    public final List<ActionPrRecord> a() {
        return this.records;
    }

    /* renamed from: b, reason: from getter */
    public final long getUpdatedAtMillis() {
        return this.updatedAtMillis;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ActionPrSnapshotBundle)) {
            return false;
        }
        ActionPrSnapshotBundle actionPrSnapshotBundle = (ActionPrSnapshotBundle) other;
        return this.updatedAtMillis == actionPrSnapshotBundle.updatedAtMillis && Intrinsics.areEqual(this.records, actionPrSnapshotBundle.records);
    }

    public int hashCode() {
        return (Long.hashCode(this.updatedAtMillis) * 31) + this.records.hashCode();
    }

    @NotNull
    public String toString() {
        return "ActionPrSnapshotBundle(updatedAtMillis=" + this.updatedAtMillis + ", records=" + this.records + ")";
    }
}
