package com.oplus.aiunit.vision;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\n\b\u0080\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u000fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0015\u001a\u0004\b\u0017\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0015\u001a\u0004\b\u0016\u0010\u000fR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0015\u001a\u0004\b\u001a\u0010\u000fR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0015\u001a\u0004\b\u0018\u0010\u000fR\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0015\u001a\u0004\b\u0019\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/oplus/aiunit/vision/ce8;", "", "", "modeHandle", "visibleHandle", "panHandle", "texMatrixHandle", "rotationHandle", "sampleMatrixHandle", "<init>", "(IIIIII)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "b", "f", "c", "d", "e", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.ce8, reason: from toString */
/* loaded from: classes10.dex */
public final /* data */ class GlOverlayMaskedTextureWindowHandles {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final int modeHandle;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final int visibleHandle;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final int panHandle;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final int texMatrixHandle;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final int rotationHandle;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final int sampleMatrixHandle;

    public GlOverlayMaskedTextureWindowHandles(int i, int i2, int i3, int i4, int i5, int i6) {
        this.modeHandle = i;
        this.visibleHandle = i2;
        this.panHandle = i3;
        this.texMatrixHandle = i4;
        this.rotationHandle = i5;
        this.sampleMatrixHandle = i6;
    }

    /* renamed from: a, reason: from getter */
    public final int getModeHandle() {
        return this.modeHandle;
    }

    /* renamed from: b, reason: from getter */
    public final int getPanHandle() {
        return this.panHandle;
    }

    /* renamed from: c, reason: from getter */
    public final int getRotationHandle() {
        return this.rotationHandle;
    }

    /* renamed from: d, reason: from getter */
    public final int getSampleMatrixHandle() {
        return this.sampleMatrixHandle;
    }

    /* renamed from: e, reason: from getter */
    public final int getTexMatrixHandle() {
        return this.texMatrixHandle;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GlOverlayMaskedTextureWindowHandles)) {
            return false;
        }
        GlOverlayMaskedTextureWindowHandles glOverlayMaskedTextureWindowHandles = (GlOverlayMaskedTextureWindowHandles) other;
        return this.modeHandle == glOverlayMaskedTextureWindowHandles.modeHandle && this.visibleHandle == glOverlayMaskedTextureWindowHandles.visibleHandle && this.panHandle == glOverlayMaskedTextureWindowHandles.panHandle && this.texMatrixHandle == glOverlayMaskedTextureWindowHandles.texMatrixHandle && this.rotationHandle == glOverlayMaskedTextureWindowHandles.rotationHandle && this.sampleMatrixHandle == glOverlayMaskedTextureWindowHandles.sampleMatrixHandle;
    }

    /* renamed from: f, reason: from getter */
    public final int getVisibleHandle() {
        return this.visibleHandle;
    }

    public int hashCode() {
        return (((((((((Integer.hashCode(this.modeHandle) * 31) + Integer.hashCode(this.visibleHandle)) * 31) + Integer.hashCode(this.panHandle)) * 31) + Integer.hashCode(this.texMatrixHandle)) * 31) + Integer.hashCode(this.rotationHandle)) * 31) + Integer.hashCode(this.sampleMatrixHandle);
    }

    @NotNull
    public String toString() {
        return "GlOverlayMaskedTextureWindowHandles(modeHandle=" + this.modeHandle + ", visibleHandle=" + this.visibleHandle + ", panHandle=" + this.panHandle + ", texMatrixHandle=" + this.texMatrixHandle + ", rotationHandle=" + this.rotationHandle + ", sampleMatrixHandle=" + this.sampleMatrixHandle + ")";
    }
}
