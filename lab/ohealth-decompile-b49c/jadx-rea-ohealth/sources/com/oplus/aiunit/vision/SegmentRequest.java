package com.oplus.aiunit.vision;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.video.api.DepthSegment;
import com.heytap.health.video.api.ExportFrameTrack;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0019\b\u0086\b\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000e\u0010\u000fJX\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0018\u001a\u00020\u000b2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\u001f\u0010!\u001a\u0004\b\"\u0010#R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\"\u0010$\u001a\u0004\b%\u0010&R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u0019\u0010\r\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b%\u0010$\u001a\u0004\b'\u0010&¨\u0006+"}, d2 = {"Lcom/oplus/aiunit/vision/wyh;", "", "Lcom/heytap/health/video/api/ExportFrameTrack;", "track", "Lcom/heytap/health/video/api/DepthSegment;", TtmlNode.RUBY_BASE, "", "Lcom/oplus/aiunit/vision/hyd;", "blits", "", "maxFrames", "", "trimBottomTransparentRows", "cropHeightPx", "<init>", "(Lcom/heytap/health/video/api/ExportFrameTrack;Lcom/heytap/health/video/api/DepthSegment;Ljava/util/List;Ljava/lang/Integer;ZLjava/lang/Integer;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/video/api/ExportFrameTrack;Lcom/heytap/health/video/api/DepthSegment;Ljava/util/List;Ljava/lang/Integer;ZLjava/lang/Integer;)Lcom/oplus/aiunit/vision/wyh;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", "Lcom/heytap/health/video/api/ExportFrameTrack;", "g", "()Lcom/heytap/health/video/api/ExportFrameTrack;", "b", "Lcom/heytap/health/video/api/DepthSegment;", "c", "()Lcom/heytap/health/video/api/DepthSegment;", "Ljava/util/List;", "d", "()Ljava/util/List;", "Ljava/lang/Integer;", "f", "()Ljava/lang/Integer;", "e", "Z", CmcdData.STREAMING_FORMAT_HLS, "()Z", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.wyh, reason: from toString */
/* loaded from: classes10.dex */
public final /* data */ class SegmentRequest {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ExportFrameTrack track;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @Nullable
    public final DepthSegment base;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<OverlayBlit> blits;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @Nullable
    public final Integer maxFrames;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final boolean trimBottomTransparentRows;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @Nullable
    public final Integer cropHeightPx;

    public SegmentRequest(@NotNull ExportFrameTrack track, @Nullable DepthSegment depthSegment, @NotNull List<OverlayBlit> blits, @Nullable Integer num, boolean z, @Nullable Integer num2) {
        Intrinsics.checkNotNullParameter(track, "track");
        Intrinsics.checkNotNullParameter(blits, "blits");
        this.track = track;
        this.base = depthSegment;
        this.blits = blits;
        this.maxFrames = num;
        this.trimBottomTransparentRows = z;
        this.cropHeightPx = num2;
    }

    public static /* synthetic */ SegmentRequest b(SegmentRequest segmentRequest, ExportFrameTrack exportFrameTrack, DepthSegment depthSegment, List list, Integer num, boolean z, Integer num2, int i, Object obj) {
        if ((i & 1) != 0) {
            exportFrameTrack = segmentRequest.track;
        }
        if ((i & 2) != 0) {
            depthSegment = segmentRequest.base;
        }
        if ((i & 4) != 0) {
            list = segmentRequest.blits;
        }
        if ((i & 8) != 0) {
            num = segmentRequest.maxFrames;
        }
        if ((i & 16) != 0) {
            z = segmentRequest.trimBottomTransparentRows;
        }
        if ((i & 32) != 0) {
            num2 = segmentRequest.cropHeightPx;
        }
        boolean z2 = z;
        Integer num3 = num2;
        return segmentRequest.a(exportFrameTrack, depthSegment, list, num, z2, num3);
    }

    @NotNull
    public final SegmentRequest a(@NotNull ExportFrameTrack track, @Nullable DepthSegment base, @NotNull List<OverlayBlit> blits, @Nullable Integer maxFrames, boolean trimBottomTransparentRows, @Nullable Integer cropHeightPx) {
        Intrinsics.checkNotNullParameter(track, "track");
        Intrinsics.checkNotNullParameter(blits, "blits");
        return new SegmentRequest(track, base, blits, maxFrames, trimBottomTransparentRows, cropHeightPx);
    }

    @Nullable
    /* renamed from: c, reason: from getter */
    public final DepthSegment getBase() {
        return this.base;
    }

    @NotNull
    public final List<OverlayBlit> d() {
        return this.blits;
    }

    @Nullable
    /* renamed from: e, reason: from getter */
    public final Integer getCropHeightPx() {
        return this.cropHeightPx;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SegmentRequest)) {
            return false;
        }
        SegmentRequest segmentRequest = (SegmentRequest) other;
        return this.track == segmentRequest.track && this.base == segmentRequest.base && Intrinsics.areEqual(this.blits, segmentRequest.blits) && Intrinsics.areEqual(this.maxFrames, segmentRequest.maxFrames) && this.trimBottomTransparentRows == segmentRequest.trimBottomTransparentRows && Intrinsics.areEqual(this.cropHeightPx, segmentRequest.cropHeightPx);
    }

    @Nullable
    /* renamed from: f, reason: from getter */
    public final Integer getMaxFrames() {
        return this.maxFrames;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final ExportFrameTrack getTrack() {
        return this.track;
    }

    /* renamed from: h, reason: from getter */
    public final boolean getTrimBottomTransparentRows() {
        return this.trimBottomTransparentRows;
    }

    public int hashCode() {
        int iHashCode = this.track.hashCode() * 31;
        DepthSegment depthSegment = this.base;
        int iHashCode2 = (((iHashCode + (depthSegment == null ? 0 : depthSegment.hashCode())) * 31) + this.blits.hashCode()) * 31;
        Integer num = this.maxFrames;
        int iHashCode3 = (((iHashCode2 + (num == null ? 0 : num.hashCode())) * 31) + Boolean.hashCode(this.trimBottomTransparentRows)) * 31;
        Integer num2 = this.cropHeightPx;
        return iHashCode3 + (num2 != null ? num2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SegmentRequest(track=" + this.track + ", base=" + this.base + ", blits=" + this.blits + ", maxFrames=" + this.maxFrames + ", trimBottomTransparentRows=" + this.trimBottomTransparentRows + ", cropHeightPx=" + this.cropHeightPx + ")";
    }

    public /* synthetic */ SegmentRequest(ExportFrameTrack exportFrameTrack, DepthSegment depthSegment, List list, Integer num, boolean z, Integer num2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(exportFrameTrack, (i & 2) != 0 ? null : depthSegment, (i & 4) != 0 ? CollectionsKt.emptyList() : list, (i & 8) != 0 ? null : num, (i & 16) != 0 ? false : z, (i & 32) != 0 ? null : num2);
    }
}
