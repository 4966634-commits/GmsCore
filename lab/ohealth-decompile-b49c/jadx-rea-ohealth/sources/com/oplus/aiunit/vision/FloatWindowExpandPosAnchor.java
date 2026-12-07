package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0081\b\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u0012R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0018\u001a\u0004\b\u001b\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0018\u001a\u0004\b\u0017\u0010\u0012R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\u001a\u0010\"R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010!\u001a\u0004\b \u0010\"R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010!\u001a\u0004\b\u001c\u0010\"R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b#\u0010\u0010¨\u0006%"}, d2 = {"Lcom/oplus/aiunit/vision/c08;", "", "", "layoutY", "screenY", "dataTop", "", "ratioY", "layoutMinus", "minWindowY", "maxWindowY", "", "strategy", "<init>", "(IIILjava/lang/Float;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "c", "b", "g", "d", "Ljava/lang/Float;", "f", "()Ljava/lang/Float;", "e", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", CmcdData.STREAMING_FORMAT_HLS, "Ljava/lang/String;", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.c08, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class FloatWindowExpandPosAnchor {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final int layoutY;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final int screenY;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final int dataTop;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @Nullable
    public final Float ratioY;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @Nullable
    public final Integer layoutMinus;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @Nullable
    public final Integer minWindowY;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @Nullable
    public final Integer maxWindowY;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final String strategy;

    public FloatWindowExpandPosAnchor(int i, int i2, int i3, @Nullable Float f, @Nullable Integer num, @Nullable Integer num2, @Nullable Integer num3, @NotNull String strategy) {
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        this.layoutY = i;
        this.screenY = i2;
        this.dataTop = i3;
        this.ratioY = f;
        this.layoutMinus = num;
        this.minWindowY = num2;
        this.maxWindowY = num3;
        this.strategy = strategy;
    }

    /* renamed from: a, reason: from getter */
    public final int getDataTop() {
        return this.dataTop;
    }

    @Nullable
    /* renamed from: b, reason: from getter */
    public final Integer getLayoutMinus() {
        return this.layoutMinus;
    }

    /* renamed from: c, reason: from getter */
    public final int getLayoutY() {
        return this.layoutY;
    }

    @Nullable
    /* renamed from: d, reason: from getter */
    public final Integer getMaxWindowY() {
        return this.maxWindowY;
    }

    @Nullable
    /* renamed from: e, reason: from getter */
    public final Integer getMinWindowY() {
        return this.minWindowY;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FloatWindowExpandPosAnchor)) {
            return false;
        }
        FloatWindowExpandPosAnchor floatWindowExpandPosAnchor = (FloatWindowExpandPosAnchor) other;
        return this.layoutY == floatWindowExpandPosAnchor.layoutY && this.screenY == floatWindowExpandPosAnchor.screenY && this.dataTop == floatWindowExpandPosAnchor.dataTop && Intrinsics.areEqual((Object) this.ratioY, (Object) floatWindowExpandPosAnchor.ratioY) && Intrinsics.areEqual(this.layoutMinus, floatWindowExpandPosAnchor.layoutMinus) && Intrinsics.areEqual(this.minWindowY, floatWindowExpandPosAnchor.minWindowY) && Intrinsics.areEqual(this.maxWindowY, floatWindowExpandPosAnchor.maxWindowY) && Intrinsics.areEqual(this.strategy, floatWindowExpandPosAnchor.strategy);
    }

    @Nullable
    /* renamed from: f, reason: from getter */
    public final Float getRatioY() {
        return this.ratioY;
    }

    /* renamed from: g, reason: from getter */
    public final int getScreenY() {
        return this.screenY;
    }

    @NotNull
    /* renamed from: h, reason: from getter */
    public final String getStrategy() {
        return this.strategy;
    }

    public int hashCode() {
        int iHashCode = ((((Integer.hashCode(this.layoutY) * 31) + Integer.hashCode(this.screenY)) * 31) + Integer.hashCode(this.dataTop)) * 31;
        Float f = this.ratioY;
        int iHashCode2 = (iHashCode + (f == null ? 0 : f.hashCode())) * 31;
        Integer num = this.layoutMinus;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.minWindowY;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.maxWindowY;
        return ((iHashCode4 + (num3 != null ? num3.hashCode() : 0)) * 31) + this.strategy.hashCode();
    }

    @NotNull
    public String toString() {
        return "FloatWindowExpandPosAnchor(layoutY=" + this.layoutY + ", screenY=" + this.screenY + ", dataTop=" + this.dataTop + ", ratioY=" + this.ratioY + ", layoutMinus=" + this.layoutMinus + ", minWindowY=" + this.minWindowY + ", maxWindowY=" + this.maxWindowY + ", strategy=" + this.strategy + ")";
    }
}
