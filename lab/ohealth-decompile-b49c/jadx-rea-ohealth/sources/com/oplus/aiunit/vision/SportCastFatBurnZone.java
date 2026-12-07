package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.sports.cast.watch.protocol.FatBurnZoneType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0012\u0010\rR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0017\u001a\u0004\b\u0016\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/oplus/aiunit/vision/u0k;", "", "Lcom/heytap/sports/cast/watch/protocol/FatBurnZoneType;", "zoneType", "", "lower", "upper", "<init>", "(Lcom/heytap/sports/cast/watch/protocol/FatBurnZoneType;II)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/sports/cast/watch/protocol/FatBurnZoneType;", "c", "()Lcom/heytap/sports/cast/watch/protocol/FatBurnZoneType;", "b", "I", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.u0k, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class SportCastFatBurnZone {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final FatBurnZoneType zoneType;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final int lower;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final int upper;

    public SportCastFatBurnZone(@NotNull FatBurnZoneType zoneType, int i, int i2) {
        Intrinsics.checkNotNullParameter(zoneType, "zoneType");
        this.zoneType = zoneType;
        this.lower = i;
        this.upper = i2;
    }

    /* renamed from: a, reason: from getter */
    public final int getLower() {
        return this.lower;
    }

    /* renamed from: b, reason: from getter */
    public final int getUpper() {
        return this.upper;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final FatBurnZoneType getZoneType() {
        return this.zoneType;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SportCastFatBurnZone)) {
            return false;
        }
        SportCastFatBurnZone sportCastFatBurnZone = (SportCastFatBurnZone) other;
        return this.zoneType == sportCastFatBurnZone.zoneType && this.lower == sportCastFatBurnZone.lower && this.upper == sportCastFatBurnZone.upper;
    }

    public int hashCode() {
        return (((this.zoneType.hashCode() * 31) + Integer.hashCode(this.lower)) * 31) + Integer.hashCode(this.upper);
    }

    @NotNull
    public String toString() {
        return "SportCastFatBurnZone(zoneType=" + this.zoneType + ", lower=" + this.lower + ", upper=" + this.upper + ")";
    }
}
