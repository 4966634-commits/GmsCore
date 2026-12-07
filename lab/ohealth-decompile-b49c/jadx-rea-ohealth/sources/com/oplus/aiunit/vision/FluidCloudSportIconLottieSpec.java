package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0081\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/oplus/aiunit/vision/f38;", "", "", "animSrc", "", "repeat", "<init>", "(Ljava/lang/String;I)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "b", "I", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.f38, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class FluidCloudSportIconLottieSpec {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String animSrc;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final int repeat;

    public FluidCloudSportIconLottieSpec(@NotNull String animSrc, int i) {
        Intrinsics.checkNotNullParameter(animSrc, "animSrc");
        this.animSrc = animSrc;
        this.repeat = i;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getAnimSrc() {
        return this.animSrc;
    }

    /* renamed from: b, reason: from getter */
    public final int getRepeat() {
        return this.repeat;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FluidCloudSportIconLottieSpec)) {
            return false;
        }
        FluidCloudSportIconLottieSpec fluidCloudSportIconLottieSpec = (FluidCloudSportIconLottieSpec) other;
        return Intrinsics.areEqual(this.animSrc, fluidCloudSportIconLottieSpec.animSrc) && this.repeat == fluidCloudSportIconLottieSpec.repeat;
    }

    public int hashCode() {
        return (this.animSrc.hashCode() * 31) + Integer.hashCode(this.repeat);
    }

    @NotNull
    public String toString() {
        return "FluidCloudSportIconLottieSpec(animSrc=" + this.animSrc + ", repeat=" + this.repeat + ")";
    }
}
