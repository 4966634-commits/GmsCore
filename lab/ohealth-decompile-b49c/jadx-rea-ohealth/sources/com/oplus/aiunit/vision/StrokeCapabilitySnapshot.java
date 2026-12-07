package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0010\u001a\u00020\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0016\u0010\u0015R\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0017\u001a\u0004\b\u0012\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/oplus/aiunit/vision/gql;", "", "", "supported", "supportDynamic", "", "", "styles", "<init>", "(ZZLjava/util/List;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Z", "c", "()Z", "b", "Ljava/util/List;", "()Ljava/util/List;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.gql, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class StrokeCapabilitySnapshot {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final boolean supported;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final boolean supportDynamic;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Integer> styles;

    public StrokeCapabilitySnapshot(boolean z, boolean z2, @NotNull List<Integer> styles) {
        Intrinsics.checkNotNullParameter(styles, "styles");
        this.supported = z;
        this.supportDynamic = z2;
        this.styles = styles;
    }

    @NotNull
    public final List<Integer> a() {
        return this.styles;
    }

    /* renamed from: b, reason: from getter */
    public final boolean getSupportDynamic() {
        return this.supportDynamic;
    }

    /* renamed from: c, reason: from getter */
    public final boolean getSupported() {
        return this.supported;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StrokeCapabilitySnapshot)) {
            return false;
        }
        StrokeCapabilitySnapshot strokeCapabilitySnapshot = (StrokeCapabilitySnapshot) other;
        return this.supported == strokeCapabilitySnapshot.supported && this.supportDynamic == strokeCapabilitySnapshot.supportDynamic && Intrinsics.areEqual(this.styles, strokeCapabilitySnapshot.styles);
    }

    public int hashCode() {
        return (((Boolean.hashCode(this.supported) * 31) + Boolean.hashCode(this.supportDynamic)) * 31) + this.styles.hashCode();
    }

    @NotNull
    public String toString() {
        return "StrokeCapabilitySnapshot(supported=" + this.supported + ", supportDynamic=" + this.supportDynamic + ", styles=" + this.styles + ")";
    }
}
