package com.heytap.health.devicemanager.processor.bean;

import androidx.annotation.Keep;
import androidx.health.connect.client.records.Vo2MaxRecord;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/heytap/health/devicemanager/processor/bean/Params;", "", "faceWidth", "", "faceHeight", "faceRadius", "<init>", "(FFF)V", "getFaceWidth", "()F", "getFaceHeight", "getFaceRadius", "component1", "component2", "component3", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "", "toString", "", "device_manager_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final /* data */ class Params {
    private final float faceHeight;
    private final float faceRadius;
    private final float faceWidth;

    public Params(float f, float f2, float f3) {
        this.faceWidth = f;
        this.faceHeight = f2;
        this.faceRadius = f3;
    }

    public static /* synthetic */ Params copy$default(Params params, float f, float f2, float f3, int i, Object obj) {
        if ((i & 1) != 0) {
            f = params.faceWidth;
        }
        if ((i & 2) != 0) {
            f2 = params.faceHeight;
        }
        if ((i & 4) != 0) {
            f3 = params.faceRadius;
        }
        return params.copy(f, f2, f3);
    }

    /* renamed from: component1, reason: from getter */
    public final float getFaceWidth() {
        return this.faceWidth;
    }

    /* renamed from: component2, reason: from getter */
    public final float getFaceHeight() {
        return this.faceHeight;
    }

    /* renamed from: component3, reason: from getter */
    public final float getFaceRadius() {
        return this.faceRadius;
    }

    @NotNull
    public final Params copy(float faceWidth, float faceHeight, float faceRadius) {
        return new Params(faceWidth, faceHeight, faceRadius);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Params)) {
            return false;
        }
        Params params = (Params) other;
        return Float.compare(this.faceWidth, params.faceWidth) == 0 && Float.compare(this.faceHeight, params.faceHeight) == 0 && Float.compare(this.faceRadius, params.faceRadius) == 0;
    }

    public final float getFaceHeight() {
        return this.faceHeight;
    }

    public final float getFaceRadius() {
        return this.faceRadius;
    }

    public final float getFaceWidth() {
        return this.faceWidth;
    }

    public int hashCode() {
        return (((Float.hashCode(this.faceWidth) * 31) + Float.hashCode(this.faceHeight)) * 31) + Float.hashCode(this.faceRadius);
    }

    @NotNull
    public String toString() {
        return "Params(faceWidth=" + this.faceWidth + ", faceHeight=" + this.faceHeight + ", faceRadius=" + this.faceRadius + ")";
    }

    public /* synthetic */ Params(float f, float f2, float f3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(f, f2, (i & 4) != 0 ? 0.0f : f3);
    }
}
