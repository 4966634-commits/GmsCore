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
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0081\b\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/oplus/aiunit/vision/j8k;", "", "", "Lcom/heytap/sports/cast/realtime/a;", "effects", "<init>", "(Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/util/List;", "()Ljava/util/List;", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.j8k, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class SportDistanceCalibrationEndResult {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<com.heytap.sports.cast.realtime.a> effects;

    /* JADX WARN: Multi-variable type inference failed */
    public SportDistanceCalibrationEndResult() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @NotNull
    public final List<com.heytap.sports.cast.realtime.a> a() {
        return this.effects;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof SportDistanceCalibrationEndResult) && Intrinsics.areEqual(this.effects, ((SportDistanceCalibrationEndResult) other).effects);
    }

    public int hashCode() {
        return this.effects.hashCode();
    }

    @NotNull
    public String toString() {
        return "SportDistanceCalibrationEndResult(effects=" + this.effects + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SportDistanceCalibrationEndResult(@NotNull List<? extends com.heytap.sports.cast.realtime.a> effects) {
        Intrinsics.checkNotNullParameter(effects, "effects");
        this.effects = effects;
    }

    public /* synthetic */ SportDistanceCalibrationEndResult(List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? CollectionsKt.emptyList() : list);
    }
}
