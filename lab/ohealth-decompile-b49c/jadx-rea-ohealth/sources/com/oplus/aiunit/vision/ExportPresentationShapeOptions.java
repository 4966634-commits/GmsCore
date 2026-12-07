package com.oplus.aiunit.vision;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.video.model.PlayerPresentationShape;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0080\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u0004¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0017\u001a\u00020\t2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001c\u001a\u0004\b\u001d\u0010\u0015R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u001c\u001a\u0004\b\u001e\u0010\u0015¨\u0006\u001f"}, d2 = {"Lcom/oplus/aiunit/vision/cb7;", "", "Lcom/oplus/aiunit/vision/hpe;", "spec", "", "referenceLayoutWidthPx", "referenceLayoutHeightPx", "<init>", "(Lcom/oplus/aiunit/vision/hpe;II)V", "", "c", "()Z", "exportWidth", "exportHeight", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(II)F", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", "Lcom/oplus/aiunit/vision/hpe;", "b", "()Lcom/oplus/aiunit/vision/hpe;", "I", "getReferenceLayoutWidthPx", "getReferenceLayoutHeightPx", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.cb7, reason: from toString */
/* loaded from: classes10.dex */
public final /* data */ class ExportPresentationShapeOptions {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final PlayerPresentationShapeSpec spec;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final int referenceLayoutWidthPx;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final int referenceLayoutHeightPx;

    public ExportPresentationShapeOptions() {
        this(null, 0, 0, 7, null);
    }

    public final float a(int exportWidth, int exportHeight) {
        if (this.spec.getShape() != PlayerPresentationShape.CORNER_PATH_RECT) {
            return RangesKt.coerceAtLeast(this.spec.getCornerRadiusPx(), 0.0f);
        }
        int i = this.referenceLayoutWidthPx;
        int i2 = this.referenceLayoutHeightPx;
        if (i <= 0 || i2 <= 0) {
            return RangesKt.coerceAtLeast(this.spec.getCornerRadiusPx(), 0.0f);
        }
        return RangesKt.coerceAtLeast(this.spec.getCornerRadiusPx() * Math.min(exportWidth / i, exportHeight / i2), 0.0f);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final PlayerPresentationShapeSpec getSpec() {
        return this.spec;
    }

    public final boolean c() {
        return cwe.a.b(this.spec.getShape());
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExportPresentationShapeOptions)) {
            return false;
        }
        ExportPresentationShapeOptions exportPresentationShapeOptions = (ExportPresentationShapeOptions) other;
        return Intrinsics.areEqual(this.spec, exportPresentationShapeOptions.spec) && this.referenceLayoutWidthPx == exportPresentationShapeOptions.referenceLayoutWidthPx && this.referenceLayoutHeightPx == exportPresentationShapeOptions.referenceLayoutHeightPx;
    }

    public int hashCode() {
        return (((this.spec.hashCode() * 31) + Integer.hashCode(this.referenceLayoutWidthPx)) * 31) + Integer.hashCode(this.referenceLayoutHeightPx);
    }

    @NotNull
    public String toString() {
        return "ExportPresentationShapeOptions(spec=" + this.spec + ", referenceLayoutWidthPx=" + this.referenceLayoutWidthPx + ", referenceLayoutHeightPx=" + this.referenceLayoutHeightPx + ")";
    }

    public ExportPresentationShapeOptions(@NotNull PlayerPresentationShapeSpec spec, int i, int i2) {
        Intrinsics.checkNotNullParameter(spec, "spec");
        this.spec = spec;
        this.referenceLayoutWidthPx = i;
        this.referenceLayoutHeightPx = i2;
    }

    public /* synthetic */ ExportPresentationShapeOptions(PlayerPresentationShapeSpec playerPresentationShapeSpec, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? new PlayerPresentationShapeSpec(null, 0.0f, 3, null) : playerPresentationShapeSpec, (i3 & 2) != 0 ? 0 : i, (i3 & 4) != 0 ? 0 : i2);
    }
}
