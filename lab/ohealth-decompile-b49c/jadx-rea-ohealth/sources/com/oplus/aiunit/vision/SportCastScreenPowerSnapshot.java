package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.sports.cast.manager.SportCastScreenPowerState;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\b\u0081\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0015\u001a\u0004\b\u0011\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/oplus/aiunit/vision/x2k;", "", "", "rawDisplayState", "Lcom/heytap/sports/cast/manager/SportCastScreenPowerState;", "mappedState", "<init>", "(Ljava/lang/Integer;Lcom/heytap/sports/cast/manager/SportCastScreenPowerState;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/Integer;", "b", "()Ljava/lang/Integer;", "Lcom/heytap/sports/cast/manager/SportCastScreenPowerState;", "()Lcom/heytap/sports/cast/manager/SportCastScreenPowerState;", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.x2k, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class SportCastScreenPowerSnapshot {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @Nullable
    public final Integer rawDisplayState;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final SportCastScreenPowerState mappedState;

    public SportCastScreenPowerSnapshot(@Nullable Integer num, @NotNull SportCastScreenPowerState mappedState) {
        Intrinsics.checkNotNullParameter(mappedState, "mappedState");
        this.rawDisplayState = num;
        this.mappedState = mappedState;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final SportCastScreenPowerState getMappedState() {
        return this.mappedState;
    }

    @Nullable
    /* renamed from: b, reason: from getter */
    public final Integer getRawDisplayState() {
        return this.rawDisplayState;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SportCastScreenPowerSnapshot)) {
            return false;
        }
        SportCastScreenPowerSnapshot sportCastScreenPowerSnapshot = (SportCastScreenPowerSnapshot) other;
        return Intrinsics.areEqual(this.rawDisplayState, sportCastScreenPowerSnapshot.rawDisplayState) && this.mappedState == sportCastScreenPowerSnapshot.mappedState;
    }

    public int hashCode() {
        Integer num = this.rawDisplayState;
        return ((num == null ? 0 : num.hashCode()) * 31) + this.mappedState.hashCode();
    }

    @NotNull
    public String toString() {
        return "SportCastScreenPowerSnapshot(rawDisplayState=" + this.rawDisplayState + ", mappedState=" + this.mappedState + ")";
    }
}
