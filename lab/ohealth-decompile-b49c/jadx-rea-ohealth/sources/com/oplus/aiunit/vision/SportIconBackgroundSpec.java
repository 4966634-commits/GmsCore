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
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0081\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0012\u001a\u0004\b\u0015\u0010\u0014R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0011\u0010\u0014R\u0011\u0010\u0018\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Lcom/oplus/aiunit/vision/pdk;", "", "", "solidColor", "gradientTopColor", "gradientBottomColor", "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/Integer;", "c", "()Ljava/lang/Integer;", "b", "d", "()Z", "isGradient", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.pdk, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class SportIconBackgroundSpec {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @Nullable
    public final Integer solidColor;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @Nullable
    public final Integer gradientTopColor;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @Nullable
    public final Integer gradientBottomColor;

    public SportIconBackgroundSpec() {
        this(null, null, null, 7, null);
    }

    @Nullable
    /* renamed from: a, reason: from getter */
    public final Integer getGradientBottomColor() {
        return this.gradientBottomColor;
    }

    @Nullable
    /* renamed from: b, reason: from getter */
    public final Integer getGradientTopColor() {
        return this.gradientTopColor;
    }

    @Nullable
    /* renamed from: c, reason: from getter */
    public final Integer getSolidColor() {
        return this.solidColor;
    }

    public final boolean d() {
        return (this.gradientTopColor == null || this.gradientBottomColor == null) ? false : true;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SportIconBackgroundSpec)) {
            return false;
        }
        SportIconBackgroundSpec sportIconBackgroundSpec = (SportIconBackgroundSpec) other;
        return Intrinsics.areEqual(this.solidColor, sportIconBackgroundSpec.solidColor) && Intrinsics.areEqual(this.gradientTopColor, sportIconBackgroundSpec.gradientTopColor) && Intrinsics.areEqual(this.gradientBottomColor, sportIconBackgroundSpec.gradientBottomColor);
    }

    public int hashCode() {
        Integer num = this.solidColor;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.gradientTopColor;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.gradientBottomColor;
        return iHashCode2 + (num3 != null ? num3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SportIconBackgroundSpec(solidColor=" + this.solidColor + ", gradientTopColor=" + this.gradientTopColor + ", gradientBottomColor=" + this.gradientBottomColor + ")";
    }

    public SportIconBackgroundSpec(@Nullable Integer num, @Nullable Integer num2, @Nullable Integer num3) {
        this.solidColor = num;
        this.gradientTopColor = num2;
        this.gradientBottomColor = num3;
    }

    public /* synthetic */ SportIconBackgroundSpec(Integer num, Integer num2, Integer num3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : num, (i & 2) != 0 ? null : num2, (i & 4) != 0 ? null : num3);
    }
}
