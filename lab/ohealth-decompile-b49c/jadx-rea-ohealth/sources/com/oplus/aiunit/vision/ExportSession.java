package com.oplus.aiunit.vision;

import android.media.MediaFormat;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u0016\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u001d\b\u0080\b\u0018\u00002\u00020\u0001B\u009f\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\u0006\u0012\u0006\u0010\u000b\u001a\u00020\u0006\u0012\u0006\u0010\f\u001a\u00020\u0006\u0012\u0006\u0010\r\u001a\u00020\u0006\u0012\u0006\u0010\u000e\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0006\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0013\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0011\u0012\u0006\u0010\u0015\u001a\u00020\u0011\u0012\u0006\u0010\u0016\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001c\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u0006¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u0006¢\u0006\u0004\b\u001e\u0010\u001dJ\u0010\u0010\u001f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b!\u0010\"J\u001a\u0010%\u001a\u00020$2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b%\u0010&R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010'\u001a\u0004\b(\u0010)R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010 R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u0010\"R\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b0\u0010.\u001a\u0004\b1\u0010\"R\u0017\u0010\t\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b2\u0010.\u001a\u0004\b3\u0010\"R\u0017\u0010\n\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b(\u0010.\u001a\u0004\b*\u0010\"R\u0017\u0010\u000b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b4\u0010.\u001a\u0004\b-\u0010\"R\u0017\u0010\f\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b,\u0010.\u001a\u0004\b5\u0010\"R\u0017\u0010\r\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b6\u0010.\u001a\u0004\b7\u0010\"R\u0017\u0010\u000e\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b7\u0010.\u001a\u0004\b6\u0010\"R\u0017\u0010\u000f\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b5\u0010.\u001a\u0004\b8\u0010\"R\u0017\u0010\u0010\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b9\u0010.\u001a\u0004\b9\u0010\"R\u0017\u0010\u0012\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b8\u0010:\u001a\u0004\b;\u0010<R\u0017\u0010\u0013\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b3\u0010:\u001a\u0004\b2\u0010<R\u0017\u0010\u0014\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b1\u0010:\u001a\u0004\b=\u0010<R\u0017\u0010\u0015\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b/\u0010:\u001a\u0004\b4\u0010<R\u0017\u0010\u0016\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b;\u0010.\u001a\u0004\b>\u0010\"R\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0006¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b0\u0010@¨\u0006A"}, d2 = {"Lcom/oplus/aiunit/vision/kb7;", "", "Landroid/media/MediaFormat;", "format", "", "mime", "", "srcWidth", "srcHeight", "rotationDegrees", "colorStandard", "colorTransfer", "rawColorTransfer", "outWidth", "outHeight", "renderWidth", "renderHeight", "", "startUs", "endUs", "timelineEndUs", "frameIntervalUs", "totalFrames", "", "containerSamplePtsUs", "<init>", "(Landroid/media/MediaFormat;Ljava/lang/String;IIIIIIIIIIJJJJI[J)V", "frameIndex", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(I)J", CmcdData.STREAMING_FORMAT_SS, "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", "Landroid/media/MediaFormat;", "f", "()Landroid/media/MediaFormat;", "b", "Ljava/lang/String;", CmcdData.STREAMING_FORMAT_HLS, "c", "I", TtmlNode.TAG_P, "d", "o", "e", "n", "g", "k", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "j", CmcdData.OBJECT_TYPE_MANIFEST, CmcdData.STREAM_TYPE_LIVE, "J", "q", "()J", "getTimelineEndUs", "r", "[J", "()[J", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.kb7, reason: from toString */
/* loaded from: classes10.dex */
public final /* data */ class ExportSession {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final MediaFormat format;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String mime;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final int srcWidth;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final int srcHeight;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final int rotationDegrees;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final int colorStandard;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final int colorTransfer;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final int rawColorTransfer;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final int outWidth;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final int outHeight;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final int renderWidth;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final int renderHeight;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    public final long startUs;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    public final long endUs;

    /* renamed from: o, reason: from kotlin metadata and from toString */
    public final long timelineEndUs;

    /* renamed from: p, reason: from kotlin metadata and from toString */
    public final long frameIntervalUs;

    /* renamed from: q, reason: from kotlin metadata and from toString */
    public final int totalFrames;

    /* renamed from: r, reason: from kotlin metadata and from toString */
    @Nullable
    public final long[] containerSamplePtsUs;

    public ExportSession(@NotNull MediaFormat format, @NotNull String mime, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, long j, long j2, long j3, long j4, int i11, @Nullable long[] jArr) {
        Intrinsics.checkNotNullParameter(format, "format");
        Intrinsics.checkNotNullParameter(mime, "mime");
        this.format = format;
        this.mime = mime;
        this.srcWidth = i;
        this.srcHeight = i2;
        this.rotationDegrees = i3;
        this.colorStandard = i4;
        this.colorTransfer = i5;
        this.rawColorTransfer = i6;
        this.outWidth = i7;
        this.outHeight = i8;
        this.renderWidth = i9;
        this.renderHeight = i10;
        this.startUs = j;
        this.endUs = j2;
        this.timelineEndUs = j3;
        this.frameIntervalUs = j4;
        this.totalFrames = i11;
        this.containerSamplePtsUs = jArr;
    }

    public final long a(int frameIndex) {
        if (this.totalFrames <= 0) {
            return RangesKt.coerceAtLeast(this.startUs, 0L);
        }
        return this.startUs + (RangesKt.coerceIn(frameIndex, 0, r0 - 1) * this.frameIntervalUs);
    }

    /* renamed from: b, reason: from getter */
    public final int getColorStandard() {
        return this.colorStandard;
    }

    /* renamed from: c, reason: from getter */
    public final int getColorTransfer() {
        return this.colorTransfer;
    }

    @Nullable
    /* renamed from: d, reason: from getter */
    public final long[] getContainerSamplePtsUs() {
        return this.containerSamplePtsUs;
    }

    /* renamed from: e, reason: from getter */
    public final long getEndUs() {
        return this.endUs;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExportSession)) {
            return false;
        }
        ExportSession exportSession = (ExportSession) other;
        return Intrinsics.areEqual(this.format, exportSession.format) && Intrinsics.areEqual(this.mime, exportSession.mime) && this.srcWidth == exportSession.srcWidth && this.srcHeight == exportSession.srcHeight && this.rotationDegrees == exportSession.rotationDegrees && this.colorStandard == exportSession.colorStandard && this.colorTransfer == exportSession.colorTransfer && this.rawColorTransfer == exportSession.rawColorTransfer && this.outWidth == exportSession.outWidth && this.outHeight == exportSession.outHeight && this.renderWidth == exportSession.renderWidth && this.renderHeight == exportSession.renderHeight && this.startUs == exportSession.startUs && this.endUs == exportSession.endUs && this.timelineEndUs == exportSession.timelineEndUs && this.frameIntervalUs == exportSession.frameIntervalUs && this.totalFrames == exportSession.totalFrames && Intrinsics.areEqual(this.containerSamplePtsUs, exportSession.containerSamplePtsUs);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final MediaFormat getFormat() {
        return this.format;
    }

    /* renamed from: g, reason: from getter */
    public final long getFrameIntervalUs() {
        return this.frameIntervalUs;
    }

    @NotNull
    /* renamed from: h, reason: from getter */
    public final String getMime() {
        return this.mime;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((((((((((((((((((((this.format.hashCode() * 31) + this.mime.hashCode()) * 31) + Integer.hashCode(this.srcWidth)) * 31) + Integer.hashCode(this.srcHeight)) * 31) + Integer.hashCode(this.rotationDegrees)) * 31) + Integer.hashCode(this.colorStandard)) * 31) + Integer.hashCode(this.colorTransfer)) * 31) + Integer.hashCode(this.rawColorTransfer)) * 31) + Integer.hashCode(this.outWidth)) * 31) + Integer.hashCode(this.outHeight)) * 31) + Integer.hashCode(this.renderWidth)) * 31) + Integer.hashCode(this.renderHeight)) * 31) + Long.hashCode(this.startUs)) * 31) + Long.hashCode(this.endUs)) * 31) + Long.hashCode(this.timelineEndUs)) * 31) + Long.hashCode(this.frameIntervalUs)) * 31) + Integer.hashCode(this.totalFrames)) * 31;
        long[] jArr = this.containerSamplePtsUs;
        return iHashCode + (jArr == null ? 0 : Arrays.hashCode(jArr));
    }

    /* renamed from: i, reason: from getter */
    public final int getOutHeight() {
        return this.outHeight;
    }

    /* renamed from: j, reason: from getter */
    public final int getOutWidth() {
        return this.outWidth;
    }

    /* renamed from: k, reason: from getter */
    public final int getRawColorTransfer() {
        return this.rawColorTransfer;
    }

    /* renamed from: l, reason: from getter */
    public final int getRenderHeight() {
        return this.renderHeight;
    }

    /* renamed from: m, reason: from getter */
    public final int getRenderWidth() {
        return this.renderWidth;
    }

    /* renamed from: n, reason: from getter */
    public final int getRotationDegrees() {
        return this.rotationDegrees;
    }

    /* renamed from: o, reason: from getter */
    public final int getSrcHeight() {
        return this.srcHeight;
    }

    /* renamed from: p, reason: from getter */
    public final int getSrcWidth() {
        return this.srcWidth;
    }

    /* renamed from: q, reason: from getter */
    public final long getStartUs() {
        return this.startUs;
    }

    /* renamed from: r, reason: from getter */
    public final int getTotalFrames() {
        return this.totalFrames;
    }

    public final long s(int frameIndex) {
        if (this.totalFrames <= 0) {
            return 0L;
        }
        return RangesKt.coerceIn(frameIndex, 0, r0 - 1) * this.frameIntervalUs;
    }

    @NotNull
    public String toString() {
        return "ExportSession(format=" + this.format + ", mime=" + this.mime + ", srcWidth=" + this.srcWidth + ", srcHeight=" + this.srcHeight + ", rotationDegrees=" + this.rotationDegrees + ", colorStandard=" + this.colorStandard + ", colorTransfer=" + this.colorTransfer + ", rawColorTransfer=" + this.rawColorTransfer + ", outWidth=" + this.outWidth + ", outHeight=" + this.outHeight + ", renderWidth=" + this.renderWidth + ", renderHeight=" + this.renderHeight + ", startUs=" + this.startUs + ", endUs=" + this.endUs + ", timelineEndUs=" + this.timelineEndUs + ", frameIntervalUs=" + this.frameIntervalUs + ", totalFrames=" + this.totalFrames + ", containerSamplePtsUs=" + Arrays.toString(this.containerSamplePtsUs) + ")";
    }
}
