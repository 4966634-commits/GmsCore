package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.graphics.Color;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0015\u001a\u0004\b\u0017\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0015\u001a\u0004\b\u0014\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0015\u001a\u0004\b\u0019\u0010\fR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0018\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/oplus/aiunit/vision/a3e;", "", "", "lapNum", "duration", "distance", "lapPace", "Landroidx/compose/ui/graphics/Color;", "itemColor", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/graphics/Color;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "d", "b", "c", "e", "Landroidx/compose/ui/graphics/Color;", "()Landroidx/compose/ui/graphics/Color;", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.a3e, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class PaceSingleLapData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String lapNum;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String duration;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String distance;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String lapPace;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @Nullable
    public final Color itemColor;

    public /* synthetic */ PaceSingleLapData(String str, String str2, String str3, String str4, Color color, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, color);
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getDistance() {
        return this.distance;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getDuration() {
        return this.duration;
    }

    @Nullable
    /* renamed from: c, reason: from getter */
    public final Color getItemColor() {
        return this.itemColor;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getLapNum() {
        return this.lapNum;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String getLapPace() {
        return this.lapPace;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaceSingleLapData)) {
            return false;
        }
        PaceSingleLapData paceSingleLapData = (PaceSingleLapData) other;
        return Intrinsics.areEqual(this.lapNum, paceSingleLapData.lapNum) && Intrinsics.areEqual(this.duration, paceSingleLapData.duration) && Intrinsics.areEqual(this.distance, paceSingleLapData.distance) && Intrinsics.areEqual(this.lapPace, paceSingleLapData.lapPace) && Intrinsics.areEqual(this.itemColor, paceSingleLapData.itemColor);
    }

    public int hashCode() {
        int iHashCode = ((((((this.lapNum.hashCode() * 31) + this.duration.hashCode()) * 31) + this.distance.hashCode()) * 31) + this.lapPace.hashCode()) * 31;
        Color color = this.itemColor;
        return iHashCode + (color == null ? 0 : Color.m2066hashCodeimpl(color.m2069unboximpl()));
    }

    @NotNull
    public String toString() {
        return "PaceSingleLapData(lapNum=" + this.lapNum + ", duration=" + this.duration + ", distance=" + this.distance + ", lapPace=" + this.lapPace + ", itemColor=" + this.itemColor + ")";
    }

    public PaceSingleLapData(String lapNum, String duration, String distance, String lapPace, Color color) {
        Intrinsics.checkNotNullParameter(lapNum, "lapNum");
        Intrinsics.checkNotNullParameter(duration, "duration");
        Intrinsics.checkNotNullParameter(distance, "distance");
        Intrinsics.checkNotNullParameter(lapPace, "lapPace");
        this.lapNum = lapNum;
        this.duration = duration;
        this.distance = distance;
        this.lapPace = lapPace;
        this.itemColor = color;
    }

    public /* synthetic */ PaceSingleLapData(String str, String str2, String str3, String str4, Color color, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i & 4) != 0 ? "" : str3, str4, (i & 16) != 0 ? null : color, null);
    }
}
