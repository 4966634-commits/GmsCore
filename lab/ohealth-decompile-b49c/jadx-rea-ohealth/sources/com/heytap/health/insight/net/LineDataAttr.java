package com.heytap.health.insight.net;

import androidx.annotation.Keep;
import androidx.health.connect.client.records.Vo2MaxRecord;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/heytap/health/insight/net/LineDataAttr;", "", "fillDrawable", "Lcom/heytap/health/insight/net/FillDrawable;", "<init>", "(Lcom/heytap/health/insight/net/FillDrawable;)V", "getFillDrawable", "()Lcom/heytap/health/insight/net/FillDrawable;", "component1", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "", "toString", "", "health_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final /* data */ class LineDataAttr {

    @Nullable
    private final FillDrawable fillDrawable;

    public LineDataAttr(@Nullable FillDrawable fillDrawable) {
        this.fillDrawable = fillDrawable;
    }

    public static /* synthetic */ LineDataAttr copy$default(LineDataAttr lineDataAttr, FillDrawable fillDrawable, int i, Object obj) {
        if ((i & 1) != 0) {
            fillDrawable = lineDataAttr.fillDrawable;
        }
        return lineDataAttr.copy(fillDrawable);
    }

    @Nullable
    /* renamed from: component1, reason: from getter */
    public final FillDrawable getFillDrawable() {
        return this.fillDrawable;
    }

    @NotNull
    public final LineDataAttr copy(@Nullable FillDrawable fillDrawable) {
        return new LineDataAttr(fillDrawable);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof LineDataAttr) && Intrinsics.areEqual(this.fillDrawable, ((LineDataAttr) other).fillDrawable);
    }

    @Nullable
    public final FillDrawable getFillDrawable() {
        return this.fillDrawable;
    }

    public int hashCode() {
        FillDrawable fillDrawable = this.fillDrawable;
        if (fillDrawable == null) {
            return 0;
        }
        return fillDrawable.hashCode();
    }

    @NotNull
    public String toString() {
        return "LineDataAttr(fillDrawable=" + this.fillDrawable + ")";
    }
}
