package com.oplus.aiunit.smartlayout.data;

import androidx.annotation.Keep;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
/* loaded from: classes9.dex */
public final class DetectedPair {

    @Nullable
    private final DetectedRegion body;

    @Nullable
    private final DetectedRegion face;
    private final int pairId;

    public DetectedPair() {
        this(0, null, null, 7, null);
    }

    public static /* synthetic */ DetectedPair copy$default(DetectedPair detectedPair, int i, DetectedRegion detectedRegion, DetectedRegion detectedRegion2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = detectedPair.pairId;
        }
        if ((i2 & 2) != 0) {
            detectedRegion = detectedPair.body;
        }
        if ((i2 & 4) != 0) {
            detectedRegion2 = detectedPair.face;
        }
        return detectedPair.copy(i, detectedRegion, detectedRegion2);
    }

    public final int component1() {
        return this.pairId;
    }

    @Nullable
    public final DetectedRegion component2() {
        return this.body;
    }

    @Nullable
    public final DetectedRegion component3() {
        return this.face;
    }

    @NotNull
    public final DetectedPair copy(int i, @Nullable DetectedRegion detectedRegion, @Nullable DetectedRegion detectedRegion2) {
        return new DetectedPair(i, detectedRegion, detectedRegion2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DetectedPair)) {
            return false;
        }
        DetectedPair detectedPair = (DetectedPair) obj;
        return this.pairId == detectedPair.pairId && Intrinsics.areEqual(this.body, detectedPair.body) && Intrinsics.areEqual(this.face, detectedPair.face);
    }

    @Nullable
    public final DetectedRegion getBody() {
        return this.body;
    }

    @Nullable
    public final DetectedRegion getFace() {
        return this.face;
    }

    public final int getPairId() {
        return this.pairId;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.pairId) * 31;
        DetectedRegion detectedRegion = this.body;
        int iHashCode2 = (iHashCode + (detectedRegion == null ? 0 : detectedRegion.hashCode())) * 31;
        DetectedRegion detectedRegion2 = this.face;
        return iHashCode2 + (detectedRegion2 != null ? detectedRegion2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "DetectedPair(pairId=" + this.pairId + ", body=" + this.body + ", face=" + this.face + ")";
    }

    public DetectedPair(int i, @Nullable DetectedRegion detectedRegion, @Nullable DetectedRegion detectedRegion2) {
        this.pairId = i;
        this.body = detectedRegion;
        this.face = detectedRegion2;
    }

    public /* synthetic */ DetectedPair(int i, DetectedRegion detectedRegion, DetectedRegion detectedRegion2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0 : i, (i2 & 2) != 0 ? null : detectedRegion, (i2 & 4) != 0 ? null : detectedRegion2);
    }
}
