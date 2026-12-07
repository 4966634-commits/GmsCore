package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.TrackMetadataStat;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0019\b\u0087\b\u0018\u00002\u00020\u0001B]\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0018\u0010\n\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\t0\b0\u0007\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u0015R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001b\u001a\u0004\b\u001a\u0010\u0015R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R4\u0010\n\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\t0\b0\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b\u001d\u0010$\"\u0004\b%\u0010&R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u001c\u0010'\u001a\u0004\b\u001e\u0010(R$\u0010\r\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R$\u0010\u000e\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010'\u001a\u0004\b\"\u0010(\"\u0004\b.\u0010/¨\u00060"}, d2 = {"Lcom/oplus/aiunit/vision/lpk;", "", "", "sportMode", "cardType", "", "startTime", "", "Lkotlin/Pair;", "", "dataList", "lastTotalValue", "Lcom/heytap/databaseengine/model/TrackMetadataStat;", "bestRecord", "runAvgTimeData", "<init>", "(IIJLjava/util/List;Ljava/lang/Double;Lcom/heytap/databaseengine/model/TrackMetadataStat;Ljava/lang/Double;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "e", "b", "c", "J", "f", "()J", "d", "Ljava/util/List;", "()Ljava/util/List;", CmcdData.STREAMING_FORMAT_HLS, "(Ljava/util/List;)V", "Ljava/lang/Double;", "()Ljava/lang/Double;", "Lcom/heytap/databaseengine/model/TrackMetadataStat;", "getBestRecord", "()Lcom/heytap/databaseengine/model/TrackMetadataStat;", "g", "(Lcom/heytap/databaseengine/model/TrackMetadataStat;)V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Ljava/lang/Double;)V", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.lpk, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class SportStatCardBean {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final int sportMode;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final int cardType;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final long startTime;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public List<Pair<Long, Double>> dataList;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @Nullable
    public final Double lastTotalValue;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @Nullable
    public TrackMetadataStat bestRecord;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @Nullable
    public Double runAvgTimeData;

    public SportStatCardBean(int i, int i2, long j, @NotNull List<Pair<Long, Double>> dataList, @Nullable Double d, @Nullable TrackMetadataStat trackMetadataStat, @Nullable Double d2) {
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        this.sportMode = i;
        this.cardType = i2;
        this.startTime = j;
        this.dataList = dataList;
        this.lastTotalValue = d;
        this.bestRecord = trackMetadataStat;
        this.runAvgTimeData = d2;
    }

    /* renamed from: a, reason: from getter */
    public final int getCardType() {
        return this.cardType;
    }

    @NotNull
    public final List<Pair<Long, Double>> b() {
        return this.dataList;
    }

    @Nullable
    /* renamed from: c, reason: from getter */
    public final Double getLastTotalValue() {
        return this.lastTotalValue;
    }

    @Nullable
    /* renamed from: d, reason: from getter */
    public final Double getRunAvgTimeData() {
        return this.runAvgTimeData;
    }

    /* renamed from: e, reason: from getter */
    public final int getSportMode() {
        return this.sportMode;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SportStatCardBean)) {
            return false;
        }
        SportStatCardBean sportStatCardBean = (SportStatCardBean) other;
        return this.sportMode == sportStatCardBean.sportMode && this.cardType == sportStatCardBean.cardType && this.startTime == sportStatCardBean.startTime && Intrinsics.areEqual(this.dataList, sportStatCardBean.dataList) && Intrinsics.areEqual((Object) this.lastTotalValue, (Object) sportStatCardBean.lastTotalValue) && Intrinsics.areEqual(this.bestRecord, sportStatCardBean.bestRecord) && Intrinsics.areEqual((Object) this.runAvgTimeData, (Object) sportStatCardBean.runAvgTimeData);
    }

    /* renamed from: f, reason: from getter */
    public final long getStartTime() {
        return this.startTime;
    }

    public final void g(@Nullable TrackMetadataStat trackMetadataStat) {
        this.bestRecord = trackMetadataStat;
    }

    public final void h(@NotNull List<Pair<Long, Double>> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.dataList = list;
    }

    public int hashCode() {
        int iHashCode = ((((((Integer.hashCode(this.sportMode) * 31) + Integer.hashCode(this.cardType)) * 31) + Long.hashCode(this.startTime)) * 31) + this.dataList.hashCode()) * 31;
        Double d = this.lastTotalValue;
        int iHashCode2 = (iHashCode + (d == null ? 0 : d.hashCode())) * 31;
        TrackMetadataStat trackMetadataStat = this.bestRecord;
        int iHashCode3 = (iHashCode2 + (trackMetadataStat == null ? 0 : trackMetadataStat.hashCode())) * 31;
        Double d2 = this.runAvgTimeData;
        return iHashCode3 + (d2 != null ? d2.hashCode() : 0);
    }

    public final void i(@Nullable Double d) {
        this.runAvgTimeData = d;
    }

    @NotNull
    public String toString() {
        return "SportStatCardBean(sportMode=" + this.sportMode + ", cardType=" + this.cardType + ", startTime=" + this.startTime + ", dataList=" + this.dataList + ", lastTotalValue=" + this.lastTotalValue + ", bestRecord=" + this.bestRecord + ", runAvgTimeData=" + this.runAvgTimeData + ")";
    }

    public /* synthetic */ SportStatCardBean(int i, int i2, long j, List list, Double d, TrackMetadataStat trackMetadataStat, Double d2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, i2, j, list, (i3 & 16) != 0 ? null : d, (i3 & 32) != 0 ? null : trackMetadataStat, (i3 & 64) != 0 ? null : d2);
    }
}
