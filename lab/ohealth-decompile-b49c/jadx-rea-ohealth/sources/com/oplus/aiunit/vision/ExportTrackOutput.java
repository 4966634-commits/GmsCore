package com.oplus.aiunit.vision;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.video.api.DepthSegment;
import com.heytap.health.video.api.ExportFrameTrack;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0015\u0010\u001bR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u001eR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001f\u001a\u0004\b\u0019\u0010\u0010¨\u0006 "}, d2 = {"Lcom/oplus/aiunit/vision/sb7;", "", "Lcom/heytap/health/video/api/ExportFrameTrack;", "track", "Lcom/heytap/health/video/api/DepthSegment;", TtmlNode.RUBY_BASE, "Ljava/io/File;", "frameDir", "", "frameCount", "<init>", "(Lcom/heytap/health/video/api/ExportFrameTrack;Lcom/heytap/health/video/api/DepthSegment;Ljava/io/File;I)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/health/video/api/ExportFrameTrack;", "d", "()Lcom/heytap/health/video/api/ExportFrameTrack;", "b", "Lcom/heytap/health/video/api/DepthSegment;", "()Lcom/heytap/health/video/api/DepthSegment;", "c", "Ljava/io/File;", "()Ljava/io/File;", "I", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.sb7, reason: from toString */
/* loaded from: classes10.dex */
public final /* data */ class ExportTrackOutput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ExportFrameTrack track;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @Nullable
    public final DepthSegment base;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final File frameDir;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final int frameCount;

    public ExportTrackOutput(@NotNull ExportFrameTrack track, @Nullable DepthSegment depthSegment, @NotNull File frameDir, int i) {
        Intrinsics.checkNotNullParameter(track, "track");
        Intrinsics.checkNotNullParameter(frameDir, "frameDir");
        this.track = track;
        this.base = depthSegment;
        this.frameDir = frameDir;
        this.frameCount = i;
    }

    @Nullable
    /* renamed from: a, reason: from getter */
    public final DepthSegment getBase() {
        return this.base;
    }

    /* renamed from: b, reason: from getter */
    public final int getFrameCount() {
        return this.frameCount;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final File getFrameDir() {
        return this.frameDir;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final ExportFrameTrack getTrack() {
        return this.track;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExportTrackOutput)) {
            return false;
        }
        ExportTrackOutput exportTrackOutput = (ExportTrackOutput) other;
        return this.track == exportTrackOutput.track && this.base == exportTrackOutput.base && Intrinsics.areEqual(this.frameDir, exportTrackOutput.frameDir) && this.frameCount == exportTrackOutput.frameCount;
    }

    public int hashCode() {
        int iHashCode = this.track.hashCode() * 31;
        DepthSegment depthSegment = this.base;
        return ((((iHashCode + (depthSegment == null ? 0 : depthSegment.hashCode())) * 31) + this.frameDir.hashCode()) * 31) + Integer.hashCode(this.frameCount);
    }

    @NotNull
    public String toString() {
        return "ExportTrackOutput(track=" + this.track + ", base=" + this.base + ", frameDir=" + this.frameDir + ", frameCount=" + this.frameCount + ")";
    }
}
