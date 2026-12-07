package com.oplus.aiunit.vision;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.protobuf.ByteString;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0012\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/oplus/aiunit/vision/kz9;", "", "", "time", "Lcom/google/protobuf/ByteString;", "data", "<init>", "(JLcom/google/protobuf/ByteString;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "J", "b", "()J", "Lcom/google/protobuf/ByteString;", "()Lcom/google/protobuf/ByteString;", "device_notification_impl2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.kz9, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class IconCache {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final long time;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final ByteString data;

    public IconCache(long j, @NotNull ByteString data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.time = j;
        this.data = data;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ByteString getData() {
        return this.data;
    }

    /* renamed from: b, reason: from getter */
    public final long getTime() {
        return this.time;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IconCache)) {
            return false;
        }
        IconCache iconCache = (IconCache) other;
        return this.time == iconCache.time && Intrinsics.areEqual(this.data, iconCache.data);
    }

    public int hashCode() {
        return (Long.hashCode(this.time) * 31) + this.data.hashCode();
    }

    @NotNull
    public String toString() {
        return "IconCache(time=" + this.time + ", data=" + this.data + ")";
    }
}
