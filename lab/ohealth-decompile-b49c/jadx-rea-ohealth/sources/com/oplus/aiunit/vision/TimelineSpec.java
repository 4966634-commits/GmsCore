package com.oplus.aiunit.vision;

import android.net.Uri;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ8\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001d\u001a\u0004\b\u001e\u0010\u0011R\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001d\u001a\u0004\b\u001f\u0010\u0011¨\u0006 "}, d2 = {"Lcom/oplus/aiunit/vision/qhn;", "", "Landroid/net/Uri;", "videoUri", "", "stepMs", "", "thumbWidthPx", "thumbHeightPx", "<init>", "(Landroid/net/Uri;JII)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/net/Uri;JII)Lcom/oplus/aiunit/vision/qhn;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", "Landroid/net/Uri;", "f", "()Landroid/net/Uri;", "b", "J", "c", "()J", "I", "e", "d", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.qhn, reason: from toString */
/* loaded from: classes10.dex */
public final /* data */ class TimelineSpec {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final Uri videoUri;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final long stepMs;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final int thumbWidthPx;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final int thumbHeightPx;

    public TimelineSpec(@NotNull Uri videoUri, long j, int i, int i2) {
        Intrinsics.checkNotNullParameter(videoUri, "videoUri");
        this.videoUri = videoUri;
        this.stepMs = j;
        this.thumbWidthPx = i;
        this.thumbHeightPx = i2;
    }

    public static /* synthetic */ TimelineSpec b(TimelineSpec timelineSpec, Uri uri, long j, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            uri = timelineSpec.videoUri;
        }
        if ((i3 & 2) != 0) {
            j = timelineSpec.stepMs;
        }
        if ((i3 & 4) != 0) {
            i = timelineSpec.thumbWidthPx;
        }
        if ((i3 & 8) != 0) {
            i2 = timelineSpec.thumbHeightPx;
        }
        return timelineSpec.a(uri, j, i, i2);
    }

    @NotNull
    public final TimelineSpec a(@NotNull Uri videoUri, long stepMs, int thumbWidthPx, int thumbHeightPx) {
        Intrinsics.checkNotNullParameter(videoUri, "videoUri");
        return new TimelineSpec(videoUri, stepMs, thumbWidthPx, thumbHeightPx);
    }

    /* renamed from: c, reason: from getter */
    public final long getStepMs() {
        return this.stepMs;
    }

    /* renamed from: d, reason: from getter */
    public final int getThumbHeightPx() {
        return this.thumbHeightPx;
    }

    /* renamed from: e, reason: from getter */
    public final int getThumbWidthPx() {
        return this.thumbWidthPx;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TimelineSpec)) {
            return false;
        }
        TimelineSpec timelineSpec = (TimelineSpec) other;
        return Intrinsics.areEqual(this.videoUri, timelineSpec.videoUri) && this.stepMs == timelineSpec.stepMs && this.thumbWidthPx == timelineSpec.thumbWidthPx && this.thumbHeightPx == timelineSpec.thumbHeightPx;
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final Uri getVideoUri() {
        return this.videoUri;
    }

    public int hashCode() {
        return (((((this.videoUri.hashCode() * 31) + Long.hashCode(this.stepMs)) * 31) + Integer.hashCode(this.thumbWidthPx)) * 31) + Integer.hashCode(this.thumbHeightPx);
    }

    @NotNull
    public String toString() {
        return "TimelineSpec(videoUri=" + this.videoUri + ", stepMs=" + this.stepMs + ", thumbWidthPx=" + this.thumbWidthPx + ", thumbHeightPx=" + this.thumbHeightPx + ")";
    }
}
