package com.oplus.aiunit.vision;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u000eR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0018\u001a\u0004\b\u0013\u0010\u000eR\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0018\u001a\u0004\b\u0019\u0010\u000e¨\u0006\u001a"}, d2 = {"Lcom/oplus/aiunit/vision/vho;", "", "", "durationMs", "", "displayWidth", "displayHeight", "rotationDegrees", "<init>", "(JIII)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "J", "c", "()J", "b", "I", "d", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.vho, reason: from toString */
/* loaded from: classes10.dex */
public final /* data */ class VideoMetadata {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final long durationMs;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final int displayWidth;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final int displayHeight;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final int rotationDegrees;

    public VideoMetadata(long j, int i, int i2, int i3) {
        this.durationMs = j;
        this.displayWidth = i;
        this.displayHeight = i2;
        this.rotationDegrees = i3;
    }

    /* renamed from: a, reason: from getter */
    public final int getDisplayHeight() {
        return this.displayHeight;
    }

    /* renamed from: b, reason: from getter */
    public final int getDisplayWidth() {
        return this.displayWidth;
    }

    /* renamed from: c, reason: from getter */
    public final long getDurationMs() {
        return this.durationMs;
    }

    /* renamed from: d, reason: from getter */
    public final int getRotationDegrees() {
        return this.rotationDegrees;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VideoMetadata)) {
            return false;
        }
        VideoMetadata videoMetadata = (VideoMetadata) other;
        return this.durationMs == videoMetadata.durationMs && this.displayWidth == videoMetadata.displayWidth && this.displayHeight == videoMetadata.displayHeight && this.rotationDegrees == videoMetadata.rotationDegrees;
    }

    public int hashCode() {
        return (((((Long.hashCode(this.durationMs) * 31) + Integer.hashCode(this.displayWidth)) * 31) + Integer.hashCode(this.displayHeight)) * 31) + Integer.hashCode(this.rotationDegrees);
    }

    @NotNull
    public String toString() {
        return "VideoMetadata(durationMs=" + this.durationMs + ", displayWidth=" + this.displayWidth + ", displayHeight=" + this.displayHeight + ", rotationDegrees=" + this.rotationDegrees + ")";
    }
}
