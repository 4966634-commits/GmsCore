package com.oplus.aiunit.vision;

import android.net.Uri;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0011\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0011\u001a\u00020\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lcom/oplus/aiunit/vision/dpe;", "", "Landroid/net/Uri;", "uri", "Lcom/oplus/aiunit/vision/bwn;", "trim", "", "loop", "<init>", "(Landroid/net/Uri;Lcom/oplus/aiunit/vision/bwn;Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroid/net/Uri;", "()Landroid/net/Uri;", "b", "Lcom/oplus/aiunit/vision/bwn;", "getTrim", "()Lcom/oplus/aiunit/vision/bwn;", "c", "Z", "getLoop", "()Z", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.dpe, reason: from toString */
/* loaded from: classes10.dex */
public final /* data */ class PlaybackSpec {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final Uri uri;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final TrimRange trim;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final boolean loop;

    public PlaybackSpec(@NotNull Uri uri, @NotNull TrimRange trim, boolean z) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(trim, "trim");
        this.uri = uri;
        this.trim = trim;
        this.loop = z;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final Uri getUri() {
        return this.uri;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlaybackSpec)) {
            return false;
        }
        PlaybackSpec playbackSpec = (PlaybackSpec) other;
        return Intrinsics.areEqual(this.uri, playbackSpec.uri) && Intrinsics.areEqual(this.trim, playbackSpec.trim) && this.loop == playbackSpec.loop;
    }

    public int hashCode() {
        return (((this.uri.hashCode() * 31) + this.trim.hashCode()) * 31) + Boolean.hashCode(this.loop);
    }

    @NotNull
    public String toString() {
        return "PlaybackSpec(uri=" + this.uri + ", trim=" + this.trim + ", loop=" + this.loop + ")";
    }

    public /* synthetic */ PlaybackSpec(Uri uri, TrimRange trimRange, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(uri, (i & 2) != 0 ? new TrimRange(0L, 0L, 3, null) : trimRange, (i & 4) != 0 ? false : z);
    }
}
