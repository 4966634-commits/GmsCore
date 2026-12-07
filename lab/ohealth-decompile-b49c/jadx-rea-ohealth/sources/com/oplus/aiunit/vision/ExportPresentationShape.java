package com.oplus.aiunit.vision;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\rR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0017\u001a\u0004\b\u0012\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/oplus/aiunit/vision/bb7;", "", "Lcom/oplus/aiunit/vision/hpe;", "spec", "", "referenceLayoutWidthPx", "referenceLayoutHeightPx", "<init>", "(Lcom/oplus/aiunit/vision/hpe;II)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/oplus/aiunit/vision/hpe;", "c", "()Lcom/oplus/aiunit/vision/hpe;", "b", "I", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.bb7, reason: from toString */
/* loaded from: classes10.dex */
public final /* data */ class ExportPresentationShape {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final PlayerPresentationShapeSpec spec;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final int referenceLayoutWidthPx;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final int referenceLayoutHeightPx;

    public ExportPresentationShape() {
        this(null, 0, 0, 7, null);
    }

    /* renamed from: a, reason: from getter */
    public final int getReferenceLayoutHeightPx() {
        return this.referenceLayoutHeightPx;
    }

    /* renamed from: b, reason: from getter */
    public final int getReferenceLayoutWidthPx() {
        return this.referenceLayoutWidthPx;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final PlayerPresentationShapeSpec getSpec() {
        return this.spec;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExportPresentationShape)) {
            return false;
        }
        ExportPresentationShape exportPresentationShape = (ExportPresentationShape) other;
        return Intrinsics.areEqual(this.spec, exportPresentationShape.spec) && this.referenceLayoutWidthPx == exportPresentationShape.referenceLayoutWidthPx && this.referenceLayoutHeightPx == exportPresentationShape.referenceLayoutHeightPx;
    }

    public int hashCode() {
        return (((this.spec.hashCode() * 31) + Integer.hashCode(this.referenceLayoutWidthPx)) * 31) + Integer.hashCode(this.referenceLayoutHeightPx);
    }

    @NotNull
    public String toString() {
        return "ExportPresentationShape(spec=" + this.spec + ", referenceLayoutWidthPx=" + this.referenceLayoutWidthPx + ", referenceLayoutHeightPx=" + this.referenceLayoutHeightPx + ")";
    }

    public ExportPresentationShape(@NotNull PlayerPresentationShapeSpec spec, int i, int i2) {
        Intrinsics.checkNotNullParameter(spec, "spec");
        this.spec = spec;
        this.referenceLayoutWidthPx = i;
        this.referenceLayoutHeightPx = i2;
    }

    public /* synthetic */ ExportPresentationShape(PlayerPresentationShapeSpec playerPresentationShapeSpec, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? new PlayerPresentationShapeSpec(null, 0.0f, 3, null) : playerPresentationShapeSpec, (i3 & 2) != 0 ? 0 : i, (i3 & 4) != 0 ? 0 : i2);
    }
}
