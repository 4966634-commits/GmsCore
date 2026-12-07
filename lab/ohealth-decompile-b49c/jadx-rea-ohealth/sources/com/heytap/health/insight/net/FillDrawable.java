package com.heytap.health.insight.net;

import androidx.annotation.Keep;
import androidx.health.connect.client.records.Vo2MaxRecord;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/heytap/health/insight/net/FillDrawable;", "", "startColor", "", "endColor", "<init>", "(JJ)V", "getStartColor", "()J", "getEndColor", "component1", "component2", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "", "toString", "", "health_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final /* data */ class FillDrawable {
    private final long endColor;
    private final long startColor;

    public FillDrawable(long j, long j2) {
        this.startColor = j;
        this.endColor = j2;
    }

    public static /* synthetic */ FillDrawable copy$default(FillDrawable fillDrawable, long j, long j2, int i, Object obj) {
        if ((i & 1) != 0) {
            j = fillDrawable.startColor;
        }
        if ((i & 2) != 0) {
            j2 = fillDrawable.endColor;
        }
        return fillDrawable.copy(j, j2);
    }

    /* renamed from: component1, reason: from getter */
    public final long getStartColor() {
        return this.startColor;
    }

    /* renamed from: component2, reason: from getter */
    public final long getEndColor() {
        return this.endColor;
    }

    @NotNull
    public final FillDrawable copy(long startColor, long endColor) {
        return new FillDrawable(startColor, endColor);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FillDrawable)) {
            return false;
        }
        FillDrawable fillDrawable = (FillDrawable) other;
        return this.startColor == fillDrawable.startColor && this.endColor == fillDrawable.endColor;
    }

    public final long getEndColor() {
        return this.endColor;
    }

    public final long getStartColor() {
        return this.startColor;
    }

    public int hashCode() {
        return (Long.hashCode(this.startColor) * 31) + Long.hashCode(this.endColor);
    }

    @NotNull
    public String toString() {
        return "FillDrawable(startColor=" + this.startColor + ", endColor=" + this.endColor + ")";
    }
}
