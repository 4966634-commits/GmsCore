package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.UserInfo;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0016\u001a\u0004\b\u0019\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0016\u001a\u0004\b\u001b\u0010\u0018R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0016\u001a\u0004\b\u001d\u0010\u0018R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0016\u001a\u0004\b\u0015\u0010\u0018R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0016\u001a\u0004\b \u0010\u0018¨\u0006!"}, d2 = {"Lcom/oplus/aiunit/vision/drf;", "", "", "mapHeightDp", "dataSectionHeightDp", "dataSectionBottomOffsetDp", "mapFadeHeightDp", "gpsTopDp", "gpsBottomMarginDp", "<init>", "(FFFFFF)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, UserInfo.SEX_FEMALE, "b", "()F", "getDataSectionHeightDp", "c", "getDataSectionBottomOffsetDp", "d", "getMapFadeHeightDp", "e", "f", "getGpsBottomMarginDp", "sport_realtime_ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.drf, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class RealtimeTrackPhoneLayoutSpec {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final float mapHeightDp;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final float dataSectionHeightDp;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final float dataSectionBottomOffsetDp;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final float mapFadeHeightDp;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final float gpsTopDp;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final float gpsBottomMarginDp;

    public RealtimeTrackPhoneLayoutSpec(float f, float f2, float f3, float f4, float f5, float f6) {
        this.mapHeightDp = f;
        this.dataSectionHeightDp = f2;
        this.dataSectionBottomOffsetDp = f3;
        this.mapFadeHeightDp = f4;
        this.gpsTopDp = f5;
        this.gpsBottomMarginDp = f6;
    }

    /* renamed from: a, reason: from getter */
    public final float getGpsTopDp() {
        return this.gpsTopDp;
    }

    /* renamed from: b, reason: from getter */
    public final float getMapHeightDp() {
        return this.mapHeightDp;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RealtimeTrackPhoneLayoutSpec)) {
            return false;
        }
        RealtimeTrackPhoneLayoutSpec realtimeTrackPhoneLayoutSpec = (RealtimeTrackPhoneLayoutSpec) other;
        return Float.compare(this.mapHeightDp, realtimeTrackPhoneLayoutSpec.mapHeightDp) == 0 && Float.compare(this.dataSectionHeightDp, realtimeTrackPhoneLayoutSpec.dataSectionHeightDp) == 0 && Float.compare(this.dataSectionBottomOffsetDp, realtimeTrackPhoneLayoutSpec.dataSectionBottomOffsetDp) == 0 && Float.compare(this.mapFadeHeightDp, realtimeTrackPhoneLayoutSpec.mapFadeHeightDp) == 0 && Float.compare(this.gpsTopDp, realtimeTrackPhoneLayoutSpec.gpsTopDp) == 0 && Float.compare(this.gpsBottomMarginDp, realtimeTrackPhoneLayoutSpec.gpsBottomMarginDp) == 0;
    }

    public int hashCode() {
        return (((((((((Float.hashCode(this.mapHeightDp) * 31) + Float.hashCode(this.dataSectionHeightDp)) * 31) + Float.hashCode(this.dataSectionBottomOffsetDp)) * 31) + Float.hashCode(this.mapFadeHeightDp)) * 31) + Float.hashCode(this.gpsTopDp)) * 31) + Float.hashCode(this.gpsBottomMarginDp);
    }

    @NotNull
    public String toString() {
        return "RealtimeTrackPhoneLayoutSpec(mapHeightDp=" + this.mapHeightDp + ", dataSectionHeightDp=" + this.dataSectionHeightDp + ", dataSectionBottomOffsetDp=" + this.dataSectionBottomOffsetDp + ", mapFadeHeightDp=" + this.mapFadeHeightDp + ", gpsTopDp=" + this.gpsTopDp + ", gpsBottomMarginDp=" + this.gpsBottomMarginDp + ")";
    }
}
