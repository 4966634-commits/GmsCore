package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/oplus/aiunit/vision/kzk;", "", "", "currentTime", "", "", "dateList", "<init>", "(JLjava/util/List;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "J", "()J", "b", "Ljava/util/List;", "()Ljava/util/List;", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.kzk, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class SportsHomeCalendarData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final long currentTime;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Integer> dateList;

    public SportsHomeCalendarData() {
        this(0L, null, 3, null);
    }

    /* renamed from: a, reason: from getter */
    public final long getCurrentTime() {
        return this.currentTime;
    }

    @NotNull
    public final List<Integer> b() {
        return this.dateList;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SportsHomeCalendarData)) {
            return false;
        }
        SportsHomeCalendarData sportsHomeCalendarData = (SportsHomeCalendarData) other;
        return this.currentTime == sportsHomeCalendarData.currentTime && Intrinsics.areEqual(this.dateList, sportsHomeCalendarData.dateList);
    }

    public int hashCode() {
        return (Long.hashCode(this.currentTime) * 31) + this.dateList.hashCode();
    }

    @NotNull
    public String toString() {
        return "SportsHomeCalendarData(currentTime=" + this.currentTime + ", dateList=" + this.dateList + ")";
    }

    public SportsHomeCalendarData(long j, @NotNull List<Integer> dateList) {
        Intrinsics.checkNotNullParameter(dateList, "dateList");
        this.currentTime = j;
        this.dateList = dateList;
    }

    public /* synthetic */ SportsHomeCalendarData(long j, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? System.currentTimeMillis() : j, (i & 2) != 0 ? CollectionsKt.emptyList() : list);
    }
}
