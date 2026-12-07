package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.view.Surface;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.video.depth.GlOverlayVideoKind;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0014\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b6\b\u0080\b\u0018\u00002\u00020\u0001B\u008d\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0012\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0015\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0015¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010 \u001a\u00020\u00152\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b \u0010!R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010\u001e\"\u0004\b/\u00100R$\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R$\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b=\u0010?R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b(\u0010@\u001a\u0004\bA\u0010BR\"\u0010\u0010\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bC\u0010-\u001a\u0004\b7\u0010\u001e\"\u0004\bD\u00100R\"\u0010\u0011\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b.\u0010-\u001a\u0004\b&\u0010\u001e\"\u0004\bE\u00100R$\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b9\u0010F\u001a\u0004\b1\u0010G\"\u0004\bH\u0010IR$\u0010\u0014\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bA\u0010F\u001a\u0004\b\"\u0010G\"\u0004\bJ\u0010IR\"\u0010\u0016\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b3\u0010K\u001a\u0004\b,\u0010L\"\u0004\bM\u0010NR\"\u0010\u0017\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bJ\u0010K\u001a\u0004\bC\u0010L\"\u0004\bO\u0010N¨\u0006P"}, d2 = {"Lcom/oplus/aiunit/vision/xd8;", "", "", "overlayId", "Lcom/heytap/health/video/depth/GlOverlayVideoKind;", "kind", "", "oesTextureId", "Landroid/graphics/SurfaceTexture;", "surfaceTexture", "Landroid/view/Surface;", "surface", "Ljava/util/concurrent/atomic/AtomicBoolean;", "frameAvailable", "", "surfaceTexMatrix", "fgMaskTexId", "bgMaskTexId", "Landroid/graphics/Bitmap;", "fgMaskSource", "bgMaskSource", "", "exportFrameFresh", "oesFrameLatched", "<init>", "(JLcom/heytap/health/video/depth/GlOverlayVideoKind;ILandroid/graphics/SurfaceTexture;Landroid/view/Surface;Ljava/util/concurrent/atomic/AtomicBoolean;[FIILandroid/graphics/Bitmap;Landroid/graphics/Bitmap;ZZ)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "J", "getOverlayId", "()J", "b", "Lcom/heytap/health/video/depth/GlOverlayVideoKind;", "g", "()Lcom/heytap/health/video/depth/GlOverlayVideoKind;", "r", "(Lcom/heytap/health/video/depth/GlOverlayVideoKind;)V", "c", "I", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "t", "(I)V", "d", "Landroid/graphics/SurfaceTexture;", CmcdData.STREAM_TYPE_LIVE, "()Landroid/graphics/SurfaceTexture;", "v", "(Landroid/graphics/SurfaceTexture;)V", "e", "Landroid/view/Surface;", "j", "()Landroid/view/Surface;", "u", "(Landroid/view/Surface;)V", "f", "Ljava/util/concurrent/atomic/AtomicBoolean;", "()Ljava/util/concurrent/atomic/AtomicBoolean;", "[F", "k", "()[F", CmcdData.STREAMING_FORMAT_HLS, "q", "n", "Landroid/graphics/Bitmap;", "()Landroid/graphics/Bitmap;", TtmlNode.TAG_P, "(Landroid/graphics/Bitmap;)V", CmcdData.OBJECT_TYPE_MANIFEST, "Z", "()Z", "o", "(Z)V", CmcdData.STREAMING_FORMAT_SS, "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.xd8, reason: from toString */
/* loaded from: classes10.dex */
public final /* data */ class GlOverlayGpuSlot {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final long overlayId;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public GlOverlayVideoKind kind;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public int oesTextureId;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @Nullable
    public SurfaceTexture surfaceTexture;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @Nullable
    public Surface surface;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final AtomicBoolean frameAvailable;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final float[] surfaceTexMatrix;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public int fgMaskTexId;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public int bgMaskTexId;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @Nullable
    public Bitmap fgMaskSource;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    @Nullable
    public Bitmap bgMaskSource;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public boolean exportFrameFresh;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    public boolean oesFrameLatched;

    public GlOverlayGpuSlot(long j, @NotNull GlOverlayVideoKind kind, int i, @Nullable SurfaceTexture surfaceTexture, @Nullable Surface surface, @NotNull AtomicBoolean frameAvailable, @NotNull float[] surfaceTexMatrix, int i2, int i3, @Nullable Bitmap bitmap, @Nullable Bitmap bitmap2, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(frameAvailable, "frameAvailable");
        Intrinsics.checkNotNullParameter(surfaceTexMatrix, "surfaceTexMatrix");
        this.overlayId = j;
        this.kind = kind;
        this.oesTextureId = i;
        this.surfaceTexture = surfaceTexture;
        this.surface = surface;
        this.frameAvailable = frameAvailable;
        this.surfaceTexMatrix = surfaceTexMatrix;
        this.fgMaskTexId = i2;
        this.bgMaskTexId = i3;
        this.fgMaskSource = bitmap;
        this.bgMaskSource = bitmap2;
        this.exportFrameFresh = z;
        this.oesFrameLatched = z2;
    }

    @Nullable
    /* renamed from: a, reason: from getter */
    public final Bitmap getBgMaskSource() {
        return this.bgMaskSource;
    }

    /* renamed from: b, reason: from getter */
    public final int getBgMaskTexId() {
        return this.bgMaskTexId;
    }

    /* renamed from: c, reason: from getter */
    public final boolean getExportFrameFresh() {
        return this.exportFrameFresh;
    }

    @Nullable
    /* renamed from: d, reason: from getter */
    public final Bitmap getFgMaskSource() {
        return this.fgMaskSource;
    }

    /* renamed from: e, reason: from getter */
    public final int getFgMaskTexId() {
        return this.fgMaskTexId;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GlOverlayGpuSlot)) {
            return false;
        }
        GlOverlayGpuSlot glOverlayGpuSlot = (GlOverlayGpuSlot) other;
        return this.overlayId == glOverlayGpuSlot.overlayId && this.kind == glOverlayGpuSlot.kind && this.oesTextureId == glOverlayGpuSlot.oesTextureId && Intrinsics.areEqual(this.surfaceTexture, glOverlayGpuSlot.surfaceTexture) && Intrinsics.areEqual(this.surface, glOverlayGpuSlot.surface) && Intrinsics.areEqual(this.frameAvailable, glOverlayGpuSlot.frameAvailable) && Intrinsics.areEqual(this.surfaceTexMatrix, glOverlayGpuSlot.surfaceTexMatrix) && this.fgMaskTexId == glOverlayGpuSlot.fgMaskTexId && this.bgMaskTexId == glOverlayGpuSlot.bgMaskTexId && Intrinsics.areEqual(this.fgMaskSource, glOverlayGpuSlot.fgMaskSource) && Intrinsics.areEqual(this.bgMaskSource, glOverlayGpuSlot.bgMaskSource) && this.exportFrameFresh == glOverlayGpuSlot.exportFrameFresh && this.oesFrameLatched == glOverlayGpuSlot.oesFrameLatched;
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final AtomicBoolean getFrameAvailable() {
        return this.frameAvailable;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final GlOverlayVideoKind getKind() {
        return this.kind;
    }

    /* renamed from: h, reason: from getter */
    public final boolean getOesFrameLatched() {
        return this.oesFrameLatched;
    }

    public int hashCode() {
        int iHashCode = ((((Long.hashCode(this.overlayId) * 31) + this.kind.hashCode()) * 31) + Integer.hashCode(this.oesTextureId)) * 31;
        SurfaceTexture surfaceTexture = this.surfaceTexture;
        int iHashCode2 = (iHashCode + (surfaceTexture == null ? 0 : surfaceTexture.hashCode())) * 31;
        Surface surface = this.surface;
        int iHashCode3 = (((((((((iHashCode2 + (surface == null ? 0 : surface.hashCode())) * 31) + this.frameAvailable.hashCode()) * 31) + Arrays.hashCode(this.surfaceTexMatrix)) * 31) + Integer.hashCode(this.fgMaskTexId)) * 31) + Integer.hashCode(this.bgMaskTexId)) * 31;
        Bitmap bitmap = this.fgMaskSource;
        int iHashCode4 = (iHashCode3 + (bitmap == null ? 0 : bitmap.hashCode())) * 31;
        Bitmap bitmap2 = this.bgMaskSource;
        return ((((iHashCode4 + (bitmap2 != null ? bitmap2.hashCode() : 0)) * 31) + Boolean.hashCode(this.exportFrameFresh)) * 31) + Boolean.hashCode(this.oesFrameLatched);
    }

    /* renamed from: i, reason: from getter */
    public final int getOesTextureId() {
        return this.oesTextureId;
    }

    @Nullable
    /* renamed from: j, reason: from getter */
    public final Surface getSurface() {
        return this.surface;
    }

    @NotNull
    /* renamed from: k, reason: from getter */
    public final float[] getSurfaceTexMatrix() {
        return this.surfaceTexMatrix;
    }

    @Nullable
    /* renamed from: l, reason: from getter */
    public final SurfaceTexture getSurfaceTexture() {
        return this.surfaceTexture;
    }

    public final void m(@Nullable Bitmap bitmap) {
        this.bgMaskSource = bitmap;
    }

    public final void n(int i) {
        this.bgMaskTexId = i;
    }

    public final void o(boolean z) {
        this.exportFrameFresh = z;
    }

    public final void p(@Nullable Bitmap bitmap) {
        this.fgMaskSource = bitmap;
    }

    public final void q(int i) {
        this.fgMaskTexId = i;
    }

    public final void r(@NotNull GlOverlayVideoKind glOverlayVideoKind) {
        Intrinsics.checkNotNullParameter(glOverlayVideoKind, "<set-?>");
        this.kind = glOverlayVideoKind;
    }

    public final void s(boolean z) {
        this.oesFrameLatched = z;
    }

    public final void t(int i) {
        this.oesTextureId = i;
    }

    @NotNull
    public String toString() {
        return "GlOverlayGpuSlot(overlayId=" + this.overlayId + ", kind=" + this.kind + ", oesTextureId=" + this.oesTextureId + ", surfaceTexture=" + this.surfaceTexture + ", surface=" + this.surface + ", frameAvailable=" + this.frameAvailable + ", surfaceTexMatrix=" + Arrays.toString(this.surfaceTexMatrix) + ", fgMaskTexId=" + this.fgMaskTexId + ", bgMaskTexId=" + this.bgMaskTexId + ", fgMaskSource=" + this.fgMaskSource + ", bgMaskSource=" + this.bgMaskSource + ", exportFrameFresh=" + this.exportFrameFresh + ", oesFrameLatched=" + this.oesFrameLatched + ")";
    }

    public final void u(@Nullable Surface surface) {
        this.surface = surface;
    }

    public final void v(@Nullable SurfaceTexture surfaceTexture) {
        this.surfaceTexture = surfaceTexture;
    }

    public /* synthetic */ GlOverlayGpuSlot(long j, GlOverlayVideoKind glOverlayVideoKind, int i, SurfaceTexture surfaceTexture, Surface surface, AtomicBoolean atomicBoolean, float[] fArr, int i2, int i3, Bitmap bitmap, Bitmap bitmap2, boolean z, boolean z2, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, glOverlayVideoKind, (i4 & 4) != 0 ? 0 : i, (i4 & 8) != 0 ? null : surfaceTexture, (i4 & 16) != 0 ? null : surface, (i4 & 32) != 0 ? new AtomicBoolean(false) : atomicBoolean, (i4 & 64) != 0 ? new float[16] : fArr, (i4 & 128) != 0 ? 0 : i2, (i4 & 256) != 0 ? 0 : i3, (i4 & 512) != 0 ? null : bitmap, (i4 & 1024) != 0 ? null : bitmap2, (i4 & 2048) != 0 ? false : z, (i4 & 4096) != 0 ? false : z2);
    }
}
