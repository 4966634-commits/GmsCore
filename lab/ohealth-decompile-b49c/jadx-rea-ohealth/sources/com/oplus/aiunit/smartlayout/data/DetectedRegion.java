package com.oplus.aiunit.smartlayout.data;

import androidx.annotation.Keep;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
/* loaded from: classes9.dex */
public final class DetectedRegion {
    private final int classId;
    private final float confidence;

    @Nullable
    private final RectData rect;

    @NotNull
    private final String type;

    public DetectedRegion() {
        this(null, null, 0, 0.0f, 15, null);
    }

    public static /* synthetic */ DetectedRegion copy$default(DetectedRegion detectedRegion, RectData rectData, String str, int i, float f, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            rectData = detectedRegion.rect;
        }
        if ((i2 & 2) != 0) {
            str = detectedRegion.type;
        }
        if ((i2 & 4) != 0) {
            i = detectedRegion.classId;
        }
        if ((i2 & 8) != 0) {
            f = detectedRegion.confidence;
        }
        return detectedRegion.copy(rectData, str, i, f);
    }

    @Nullable
    public final RectData component1() {
        return this.rect;
    }

    @NotNull
    public final String component2() {
        return this.type;
    }

    public final int component3() {
        return this.classId;
    }

    public final float component4() {
        return this.confidence;
    }

    @NotNull
    public final DetectedRegion copy(@Nullable RectData rectData, @NotNull String type, int i, float f) {
        Intrinsics.checkNotNullParameter(type, "type");
        return new DetectedRegion(rectData, type, i, f);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DetectedRegion)) {
            return false;
        }
        DetectedRegion detectedRegion = (DetectedRegion) obj;
        return Intrinsics.areEqual(this.rect, detectedRegion.rect) && Intrinsics.areEqual(this.type, detectedRegion.type) && this.classId == detectedRegion.classId && Float.compare(this.confidence, detectedRegion.confidence) == 0;
    }

    public final int getClassId() {
        return this.classId;
    }

    public final float getConfidence() {
        return this.confidence;
    }

    @Nullable
    public final RectData getRect() {
        return this.rect;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        RectData rectData = this.rect;
        return Float.hashCode(this.confidence) + ((Integer.hashCode(this.classId) + ((this.type.hashCode() + ((rectData == null ? 0 : rectData.hashCode()) * 31)) * 31)) * 31);
    }

    @NotNull
    public String toString() {
        return "DetectedRegion(rect=" + this.rect + ", type=" + this.type + ", classId=" + this.classId + ", confidence=" + this.confidence + ")";
    }

    public DetectedRegion(@Nullable RectData rectData, @NotNull String type, int i, float f) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.rect = rectData;
        this.type = type;
        this.classId = i;
        this.confidence = f;
    }

    public /* synthetic */ DetectedRegion(RectData rectData, String str, int i, float f, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : rectData, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? -1 : i, (i2 & 8) != 0 ? 0.0f : f);
    }
}
