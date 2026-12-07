package com.oplus.aiunit.vision;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.UserInfo;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u001b\b\u0086\b\u0018\u00002\u00020\u0001Ba\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\f\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u000f\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0018\u001a\u00020\b2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u0016R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001b\u001a\u0004\b\u001d\u0010\u0016R\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001e\u001a\u0004\b\u001a\u0010\u001fR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010\n\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b$\u0010!\u001a\u0004\b \u0010#R\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b%\u0010\u001b\u001a\u0004\b%\u0010\u0016R\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b&\u0010\u001b\u001a\u0004\b$\u0010\u0016R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u0017\u0010\u000f\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b+\u0010(\u001a\u0004\b,\u0010*¨\u0006-"}, d2 = {"Lcom/oplus/aiunit/vision/zin;", "", "", "previewHostWidth", "previewHostHeight", "", "Lcom/oplus/aiunit/vision/yin;", "layers", "", "depthEffectEnabled", "ringActive", "ringContentWidthPx", "ringContentHeightPx", "", "ringOffsetLeftPx", "ringOffsetTopPx", "<init>", "(IILjava/util/List;ZZIIFF)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "c", "b", "Ljava/util/List;", "()Ljava/util/List;", "d", "Z", "getDepthEffectEnabled", "()Z", "e", "f", "g", CmcdData.STREAMING_FORMAT_HLS, UserInfo.SEX_FEMALE, "getRingOffsetLeftPx", "()F", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "getRingOffsetTopPx", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.zin, reason: from toString */
/* loaded from: classes10.dex */
public final /* data */ class TopOverlayExportSnapshot {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final int previewHostWidth;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final int previewHostHeight;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<yin> layers;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final boolean depthEffectEnabled;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final boolean ringActive;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final int ringContentWidthPx;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final int ringContentHeightPx;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final float ringOffsetLeftPx;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final float ringOffsetTopPx;

    /* JADX WARN: Multi-variable type inference failed */
    public TopOverlayExportSnapshot(int i, int i2, @NotNull List<? extends yin> layers, boolean z, boolean z2, int i3, int i4, float f, float f2) {
        Intrinsics.checkNotNullParameter(layers, "layers");
        this.previewHostWidth = i;
        this.previewHostHeight = i2;
        this.layers = layers;
        this.depthEffectEnabled = z;
        this.ringActive = z2;
        this.ringContentWidthPx = i3;
        this.ringContentHeightPx = i4;
        this.ringOffsetLeftPx = f;
        this.ringOffsetTopPx = f2;
    }

    @NotNull
    public final List<yin> a() {
        return this.layers;
    }

    /* renamed from: b, reason: from getter */
    public final int getPreviewHostHeight() {
        return this.previewHostHeight;
    }

    /* renamed from: c, reason: from getter */
    public final int getPreviewHostWidth() {
        return this.previewHostWidth;
    }

    /* renamed from: d, reason: from getter */
    public final boolean getRingActive() {
        return this.ringActive;
    }

    /* renamed from: e, reason: from getter */
    public final int getRingContentHeightPx() {
        return this.ringContentHeightPx;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TopOverlayExportSnapshot)) {
            return false;
        }
        TopOverlayExportSnapshot topOverlayExportSnapshot = (TopOverlayExportSnapshot) other;
        return this.previewHostWidth == topOverlayExportSnapshot.previewHostWidth && this.previewHostHeight == topOverlayExportSnapshot.previewHostHeight && Intrinsics.areEqual(this.layers, topOverlayExportSnapshot.layers) && this.depthEffectEnabled == topOverlayExportSnapshot.depthEffectEnabled && this.ringActive == topOverlayExportSnapshot.ringActive && this.ringContentWidthPx == topOverlayExportSnapshot.ringContentWidthPx && this.ringContentHeightPx == topOverlayExportSnapshot.ringContentHeightPx && Float.compare(this.ringOffsetLeftPx, topOverlayExportSnapshot.ringOffsetLeftPx) == 0 && Float.compare(this.ringOffsetTopPx, topOverlayExportSnapshot.ringOffsetTopPx) == 0;
    }

    /* renamed from: f, reason: from getter */
    public final int getRingContentWidthPx() {
        return this.ringContentWidthPx;
    }

    public int hashCode() {
        return (((((((((((((((Integer.hashCode(this.previewHostWidth) * 31) + Integer.hashCode(this.previewHostHeight)) * 31) + this.layers.hashCode()) * 31) + Boolean.hashCode(this.depthEffectEnabled)) * 31) + Boolean.hashCode(this.ringActive)) * 31) + Integer.hashCode(this.ringContentWidthPx)) * 31) + Integer.hashCode(this.ringContentHeightPx)) * 31) + Float.hashCode(this.ringOffsetLeftPx)) * 31) + Float.hashCode(this.ringOffsetTopPx);
    }

    @NotNull
    public String toString() {
        return "TopOverlayExportSnapshot(previewHostWidth=" + this.previewHostWidth + ", previewHostHeight=" + this.previewHostHeight + ", layers=" + this.layers + ", depthEffectEnabled=" + this.depthEffectEnabled + ", ringActive=" + this.ringActive + ", ringContentWidthPx=" + this.ringContentWidthPx + ", ringContentHeightPx=" + this.ringContentHeightPx + ", ringOffsetLeftPx=" + this.ringOffsetLeftPx + ", ringOffsetTopPx=" + this.ringOffsetTopPx + ")";
    }

    public /* synthetic */ TopOverlayExportSnapshot(int i, int i2, List list, boolean z, boolean z2, int i3, int i4, float f, float f2, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, i2, list, (i5 & 8) != 0 ? false : z, (i5 & 16) != 0 ? false : z2, (i5 & 32) != 0 ? 0 : i3, (i5 & 64) != 0 ? 0 : i4, (i5 & 128) != 0 ? 0.0f : f, (i5 & 256) != 0 ? 0.0f : f2);
    }
}
