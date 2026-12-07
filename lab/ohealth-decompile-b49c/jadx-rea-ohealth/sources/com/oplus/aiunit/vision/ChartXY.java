package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014\"\u0004\b\u0015\u0010\u0016R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/oplus/aiunit/vision/d53;", "", "", "x", "", "y", "<init>", "(JLjava/lang/Float;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "J", "()J", "setX", "(J)V", "b", "Ljava/lang/Float;", "()Ljava/lang/Float;", "setY", "(Ljava/lang/Float;)V", "lib_ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.d53, reason: from toString */
/* loaded from: classes10.dex */
public final /* data */ class ChartXY {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public long x;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @Nullable
    public Float y;

    public ChartXY(long j, @Nullable Float f) {
        this.x = j;
        this.y = f;
    }

    /* renamed from: a, reason: from getter */
    public final long getX() {
        return this.x;
    }

    @Nullable
    /* renamed from: b, reason: from getter */
    public final Float getY() {
        return this.y;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChartXY)) {
            return false;
        }
        ChartXY chartXY = (ChartXY) other;
        return this.x == chartXY.x && Intrinsics.areEqual((Object) this.y, (Object) chartXY.y);
    }

    public int hashCode() {
        int iHashCode = Long.hashCode(this.x) * 31;
        Float f = this.y;
        return iHashCode + (f == null ? 0 : f.hashCode());
    }

    @NotNull
    public String toString() {
        return "ChartXY(x=" + this.x + ", y=" + this.y + ")";
    }
}
