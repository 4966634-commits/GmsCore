package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0017\u0010\u0015R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0012\u0010\u000bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u0016\u0010\u0015¨\u0006\u0019"}, d2 = {"Lcom/oplus/aiunit/vision/q1p;", "", "", "labelColorArgb", "iconResourceId", "", "captionAbove", "captionColorArgb", "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/Integer;", "d", "()Ljava/lang/Integer;", "b", "c", "Ljava/lang/String;", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.q1p, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class WatchRealtimeMetricDecoration {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @Nullable
    public final Integer labelColorArgb;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @Nullable
    public final Integer iconResourceId;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @Nullable
    public final String captionAbove;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @Nullable
    public final Integer captionColorArgb;

    public WatchRealtimeMetricDecoration() {
        this(null, null, null, null, 15, null);
    }

    @Nullable
    /* renamed from: a, reason: from getter */
    public final String getCaptionAbove() {
        return this.captionAbove;
    }

    @Nullable
    /* renamed from: b, reason: from getter */
    public final Integer getCaptionColorArgb() {
        return this.captionColorArgb;
    }

    @Nullable
    /* renamed from: c, reason: from getter */
    public final Integer getIconResourceId() {
        return this.iconResourceId;
    }

    @Nullable
    /* renamed from: d, reason: from getter */
    public final Integer getLabelColorArgb() {
        return this.labelColorArgb;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WatchRealtimeMetricDecoration)) {
            return false;
        }
        WatchRealtimeMetricDecoration watchRealtimeMetricDecoration = (WatchRealtimeMetricDecoration) other;
        return Intrinsics.areEqual(this.labelColorArgb, watchRealtimeMetricDecoration.labelColorArgb) && Intrinsics.areEqual(this.iconResourceId, watchRealtimeMetricDecoration.iconResourceId) && Intrinsics.areEqual(this.captionAbove, watchRealtimeMetricDecoration.captionAbove) && Intrinsics.areEqual(this.captionColorArgb, watchRealtimeMetricDecoration.captionColorArgb);
    }

    public int hashCode() {
        Integer num = this.labelColorArgb;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.iconResourceId;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.captionAbove;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Integer num3 = this.captionColorArgb;
        return iHashCode3 + (num3 != null ? num3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "WatchRealtimeMetricDecoration(labelColorArgb=" + this.labelColorArgb + ", iconResourceId=" + this.iconResourceId + ", captionAbove=" + this.captionAbove + ", captionColorArgb=" + this.captionColorArgb + ")";
    }

    public WatchRealtimeMetricDecoration(@Nullable Integer num, @Nullable Integer num2, @Nullable String str, @Nullable Integer num3) {
        this.labelColorArgb = num;
        this.iconResourceId = num2;
        this.captionAbove = str;
        this.captionColorArgb = num3;
    }

    public /* synthetic */ WatchRealtimeMetricDecoration(Integer num, Integer num2, String str, Integer num3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : num, (i & 2) != 0 ? null : num2, (i & 4) != 0 ? null : str, (i & 8) != 0 ? null : num3);
    }
}
