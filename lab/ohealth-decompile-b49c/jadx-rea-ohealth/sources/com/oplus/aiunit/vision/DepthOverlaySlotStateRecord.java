package com.oplus.aiunit.vision;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.video.api.DepthOverlayExportTrack;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u001f\b\u0086\b\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0016\u001a\u00020\n2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0019\u001a\u0004\b\u001d\u0010\u001bR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0019\u001a\u0004\b\u001f\u0010\u001bR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u0019\u001a\u0004\b!\u0010\u001bR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010\u0014R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b%\u0010\u0019\u001a\u0004\b&\u0010\u001bR\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.¨\u0006/"}, d2 = {"Lcom/oplus/aiunit/vision/om5;", "", "", "offsetXPx", "offsetYPx", "scale", "rotationDeg", "", "layerZ", "alpha", "", "abovePortrait", "Lcom/heytap/health/video/api/DepthOverlayExportTrack;", "exportTrack", "<init>", "(FFFFIFZLcom/heytap/health/video/api/DepthOverlayExportTrack;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, UserInfo.SEX_FEMALE, "getOffsetXPx", "()F", "b", "getOffsetYPx", "c", "getScale", "d", "getRotationDeg", "e", "I", "getLayerZ", "f", "getAlpha", "g", "Z", "getAbovePortrait", "()Z", CmcdData.STREAMING_FORMAT_HLS, "Lcom/heytap/health/video/api/DepthOverlayExportTrack;", "getExportTrack", "()Lcom/heytap/health/video/api/DepthOverlayExportTrack;", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.om5, reason: from toString */
/* loaded from: classes10.dex */
public final /* data */ class DepthOverlaySlotStateRecord {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final float offsetXPx;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final float offsetYPx;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final float scale;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final float rotationDeg;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final int layerZ;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final float alpha;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final boolean abovePortrait;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final DepthOverlayExportTrack exportTrack;

    public DepthOverlaySlotStateRecord(float f, float f2, float f3, float f4, int i, float f5, boolean z, @NotNull DepthOverlayExportTrack exportTrack) {
        Intrinsics.checkNotNullParameter(exportTrack, "exportTrack");
        this.offsetXPx = f;
        this.offsetYPx = f2;
        this.scale = f3;
        this.rotationDeg = f4;
        this.layerZ = i;
        this.alpha = f5;
        this.abovePortrait = z;
        this.exportTrack = exportTrack;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DepthOverlaySlotStateRecord)) {
            return false;
        }
        DepthOverlaySlotStateRecord depthOverlaySlotStateRecord = (DepthOverlaySlotStateRecord) other;
        return Float.compare(this.offsetXPx, depthOverlaySlotStateRecord.offsetXPx) == 0 && Float.compare(this.offsetYPx, depthOverlaySlotStateRecord.offsetYPx) == 0 && Float.compare(this.scale, depthOverlaySlotStateRecord.scale) == 0 && Float.compare(this.rotationDeg, depthOverlaySlotStateRecord.rotationDeg) == 0 && this.layerZ == depthOverlaySlotStateRecord.layerZ && Float.compare(this.alpha, depthOverlaySlotStateRecord.alpha) == 0 && this.abovePortrait == depthOverlaySlotStateRecord.abovePortrait && this.exportTrack == depthOverlaySlotStateRecord.exportTrack;
    }

    public int hashCode() {
        return (((((((((((((Float.hashCode(this.offsetXPx) * 31) + Float.hashCode(this.offsetYPx)) * 31) + Float.hashCode(this.scale)) * 31) + Float.hashCode(this.rotationDeg)) * 31) + Integer.hashCode(this.layerZ)) * 31) + Float.hashCode(this.alpha)) * 31) + Boolean.hashCode(this.abovePortrait)) * 31) + this.exportTrack.hashCode();
    }

    @NotNull
    public String toString() {
        return "DepthOverlaySlotStateRecord(offsetXPx=" + this.offsetXPx + ", offsetYPx=" + this.offsetYPx + ", scale=" + this.scale + ", rotationDeg=" + this.rotationDeg + ", layerZ=" + this.layerZ + ", alpha=" + this.alpha + ", abovePortrait=" + this.abovePortrait + ", exportTrack=" + this.exportTrack + ")";
    }
}
