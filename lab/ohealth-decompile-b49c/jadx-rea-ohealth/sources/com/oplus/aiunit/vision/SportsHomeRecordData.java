package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.TrackMetadataStat;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/oplus/aiunit/vision/n1l;", "", "", "currentTime", "", "Lcom/heytap/databaseengine/model/TrackMetadataStat;", "records", "<init>", "(JLjava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "J", "()J", "b", "Ljava/util/List;", "()Ljava/util/List;", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.n1l, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class SportsHomeRecordData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final long currentTime;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<TrackMetadataStat> records;

    public SportsHomeRecordData() {
        this(0L, null, 3, null);
    }

    /* renamed from: a, reason: from getter */
    public final long getCurrentTime() {
        return this.currentTime;
    }

    @NotNull
    public final List<TrackMetadataStat> b() {
        return this.records;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SportsHomeRecordData)) {
            return false;
        }
        SportsHomeRecordData sportsHomeRecordData = (SportsHomeRecordData) other;
        return this.currentTime == sportsHomeRecordData.currentTime && Intrinsics.areEqual(this.records, sportsHomeRecordData.records);
    }

    public int hashCode() {
        return (Long.hashCode(this.currentTime) * 31) + this.records.hashCode();
    }

    @NotNull
    public String toString() {
        return "SportsHomeRecordData(currentTime=" + this.currentTime + ", records=" + this.records + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SportsHomeRecordData(long j, @NotNull List<? extends TrackMetadataStat> records) {
        Intrinsics.checkNotNullParameter(records, "records");
        this.currentTime = j;
        this.records = records;
    }

    public /* synthetic */ SportsHomeRecordData(long j, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? System.currentTimeMillis() : j, (i & 2) != 0 ? CollectionsKt.emptyList() : list);
    }
}
