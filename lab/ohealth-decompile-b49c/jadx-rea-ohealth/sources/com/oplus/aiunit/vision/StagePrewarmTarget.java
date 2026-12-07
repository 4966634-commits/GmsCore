package com.oplus.aiunit.vision;

import android.net.Uri;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0010\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0012\u0010\u0018R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/oplus/aiunit/vision/j4l;", "", "Landroid/net/Uri;", "uri", "", "depthEffectEnabled", "outlineEffectEnabled", "<init>", "(Landroid/net/Uri;ZZ)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroid/net/Uri;", "c", "()Landroid/net/Uri;", "b", "Z", "()Z", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.j4l, reason: from toString */
/* loaded from: classes10.dex */
public final /* data */ class StagePrewarmTarget {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final Uri uri;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final boolean depthEffectEnabled;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final boolean outlineEffectEnabled;

    public StagePrewarmTarget(@NotNull Uri uri, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        this.uri = uri;
        this.depthEffectEnabled = z;
        this.outlineEffectEnabled = z2;
    }

    /* renamed from: a, reason: from getter */
    public final boolean getDepthEffectEnabled() {
        return this.depthEffectEnabled;
    }

    /* renamed from: b, reason: from getter */
    public final boolean getOutlineEffectEnabled() {
        return this.outlineEffectEnabled;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final Uri getUri() {
        return this.uri;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StagePrewarmTarget)) {
            return false;
        }
        StagePrewarmTarget stagePrewarmTarget = (StagePrewarmTarget) other;
        return Intrinsics.areEqual(this.uri, stagePrewarmTarget.uri) && this.depthEffectEnabled == stagePrewarmTarget.depthEffectEnabled && this.outlineEffectEnabled == stagePrewarmTarget.outlineEffectEnabled;
    }

    public int hashCode() {
        return (((this.uri.hashCode() * 31) + Boolean.hashCode(this.depthEffectEnabled)) * 31) + Boolean.hashCode(this.outlineEffectEnabled);
    }

    @NotNull
    public String toString() {
        return "StagePrewarmTarget(uri=" + this.uri + ", depthEffectEnabled=" + this.depthEffectEnabled + ", outlineEffectEnabled=" + this.outlineEffectEnabled + ")";
    }
}
