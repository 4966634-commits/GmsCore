package com.oplus.aiunit.vision;

import android.view.View;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.video.api.DepthOverlayExportTrack;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\"\b\u0086\b\u0018\u00002\u00020\u0001BY\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\b\u0012\b\b\u0002\u0010\f\u001a\u00020\b\u0012\b\b\u0002\u0010\r\u001a\u00020\b\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010#\u001a\u0004\b$\u0010\u0016\"\u0004\b%\u0010&R\"\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b\u001b\u0010)\"\u0004\b*\u0010+R\"\u0010\n\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010(\u001a\u0004\b,\u0010)\"\u0004\b-\u0010+R\"\u0010\u000b\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010(\u001a\u0004\b.\u0010)\"\u0004\b/\u0010+R\"\u0010\f\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b.\u0010(\u001a\u0004\b0\u0010)\"\u0004\b1\u0010+R\"\u0010\r\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b2\u0010(\u001a\u0004\b2\u0010)\"\u0004\b3\u0010+R\"\u0010\u000f\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b0\u00104\u001a\u0004\b\u001f\u00105\"\u0004\b6\u00107R\u0011\u00109\u001a\u00020\u00188F¢\u0006\u0006\u001a\u0004\b'\u00108¨\u0006:"}, d2 = {"Lcom/oplus/aiunit/vision/mm5;", "", "", "id", "Landroid/view/View;", "view", "", "layerZ", "", "alpha", "offsetXPx", "offsetYPx", "scale", "rotationDeg", "Lcom/heytap/health/video/api/DepthOverlayExportTrack;", "exportTrack", "<init>", "(JLandroid/view/View;IFFFFFLcom/heytap/health/video/api/DepthOverlayExportTrack;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "J", "c", "()J", "b", "Landroid/view/View;", "j", "()Landroid/view/View;", "I", "e", CmcdData.OBJECT_TYPE_MANIFEST, "(I)V", "d", UserInfo.SEX_FEMALE, "()F", "k", "(F)V", "f", "n", "g", "o", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "q", CmcdData.STREAMING_FORMAT_HLS, TtmlNode.TAG_P, "Lcom/heytap/health/video/api/DepthOverlayExportTrack;", "()Lcom/heytap/health/video/api/DepthOverlayExportTrack;", CmcdData.STREAM_TYPE_LIVE, "(Lcom/heytap/health/video/api/DepthOverlayExportTrack;)V", "()Z", "includeInExport", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.mm5, reason: from toString */
/* loaded from: classes10.dex */
public final /* data */ class DepthOverlaySlot {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final long id;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final View view;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public int layerZ;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public float alpha;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public float offsetXPx;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public float offsetYPx;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public float scale;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public float rotationDeg;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public DepthOverlayExportTrack exportTrack;

    public DepthOverlaySlot(long j, @NotNull View view, int i, float f, float f2, float f3, float f4, float f5, @NotNull DepthOverlayExportTrack exportTrack) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(exportTrack, "exportTrack");
        this.id = j;
        this.view = view;
        this.layerZ = i;
        this.alpha = f;
        this.offsetXPx = f2;
        this.offsetYPx = f3;
        this.scale = f4;
        this.rotationDeg = f5;
        this.exportTrack = exportTrack;
    }

    /* renamed from: a, reason: from getter */
    public final float getAlpha() {
        return this.alpha;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final DepthOverlayExportTrack getExportTrack() {
        return this.exportTrack;
    }

    /* renamed from: c, reason: from getter */
    public final long getId() {
        return this.id;
    }

    public final boolean d() {
        return this.exportTrack != DepthOverlayExportTrack.PREVIEW_ONLY;
    }

    /* renamed from: e, reason: from getter */
    public final int getLayerZ() {
        return this.layerZ;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DepthOverlaySlot)) {
            return false;
        }
        DepthOverlaySlot depthOverlaySlot = (DepthOverlaySlot) other;
        return this.id == depthOverlaySlot.id && Intrinsics.areEqual(this.view, depthOverlaySlot.view) && this.layerZ == depthOverlaySlot.layerZ && Float.compare(this.alpha, depthOverlaySlot.alpha) == 0 && Float.compare(this.offsetXPx, depthOverlaySlot.offsetXPx) == 0 && Float.compare(this.offsetYPx, depthOverlaySlot.offsetYPx) == 0 && Float.compare(this.scale, depthOverlaySlot.scale) == 0 && Float.compare(this.rotationDeg, depthOverlaySlot.rotationDeg) == 0 && this.exportTrack == depthOverlaySlot.exportTrack;
    }

    /* renamed from: f, reason: from getter */
    public final float getOffsetXPx() {
        return this.offsetXPx;
    }

    /* renamed from: g, reason: from getter */
    public final float getOffsetYPx() {
        return this.offsetYPx;
    }

    /* renamed from: h, reason: from getter */
    public final float getRotationDeg() {
        return this.rotationDeg;
    }

    public int hashCode() {
        return (((((((((((((((Long.hashCode(this.id) * 31) + this.view.hashCode()) * 31) + Integer.hashCode(this.layerZ)) * 31) + Float.hashCode(this.alpha)) * 31) + Float.hashCode(this.offsetXPx)) * 31) + Float.hashCode(this.offsetYPx)) * 31) + Float.hashCode(this.scale)) * 31) + Float.hashCode(this.rotationDeg)) * 31) + this.exportTrack.hashCode();
    }

    /* renamed from: i, reason: from getter */
    public final float getScale() {
        return this.scale;
    }

    @NotNull
    /* renamed from: j, reason: from getter */
    public final View getView() {
        return this.view;
    }

    public final void k(float f) {
        this.alpha = f;
    }

    public final void l(@NotNull DepthOverlayExportTrack depthOverlayExportTrack) {
        Intrinsics.checkNotNullParameter(depthOverlayExportTrack, "<set-?>");
        this.exportTrack = depthOverlayExportTrack;
    }

    public final void m(int i) {
        this.layerZ = i;
    }

    public final void n(float f) {
        this.offsetXPx = f;
    }

    public final void o(float f) {
        this.offsetYPx = f;
    }

    public final void p(float f) {
        this.rotationDeg = f;
    }

    public final void q(float f) {
        this.scale = f;
    }

    @NotNull
    public String toString() {
        return "DepthOverlaySlot(id=" + this.id + ", view=" + this.view + ", layerZ=" + this.layerZ + ", alpha=" + this.alpha + ", offsetXPx=" + this.offsetXPx + ", offsetYPx=" + this.offsetYPx + ", scale=" + this.scale + ", rotationDeg=" + this.rotationDeg + ", exportTrack=" + this.exportTrack + ")";
    }

    public /* synthetic */ DepthOverlaySlot(long j, View view, int i, float f, float f2, float f3, float f4, float f5, DepthOverlayExportTrack depthOverlayExportTrack, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, view, i, f, (i2 & 16) != 0 ? 0.0f : f2, (i2 & 32) != 0 ? 0.0f : f3, (i2 & 64) != 0 ? 1.0f : f4, (i2 & 128) != 0 ? 0.0f : f5, (i2 & 256) != 0 ? DepthOverlayExportTrack.FOREGROUND : depthOverlayExportTrack);
    }
}
