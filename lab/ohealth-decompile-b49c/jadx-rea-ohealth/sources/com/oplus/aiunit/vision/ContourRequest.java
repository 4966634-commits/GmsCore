package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0010\u001a\u00020\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/oplus/aiunit/vision/f74;", "", "", "localPath", "Landroid/graphics/Bitmap;", TtmlNode.ATTR_TTS_ORIGIN, "", "isDof", "<init>", "(Ljava/lang/String;Landroid/graphics/Bitmap;Z)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "b", "Landroid/graphics/Bitmap;", "()Landroid/graphics/Bitmap;", "c", "Z", "()Z", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.f74, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class ContourRequest {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String localPath;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final Bitmap origin;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final boolean isDof;

    public ContourRequest(@NotNull String localPath, @NotNull Bitmap origin, boolean z) {
        Intrinsics.checkNotNullParameter(localPath, "localPath");
        Intrinsics.checkNotNullParameter(origin, "origin");
        this.localPath = localPath;
        this.origin = origin;
        this.isDof = z;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getLocalPath() {
        return this.localPath;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final Bitmap getOrigin() {
        return this.origin;
    }

    /* renamed from: c, reason: from getter */
    public final boolean getIsDof() {
        return this.isDof;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ContourRequest)) {
            return false;
        }
        ContourRequest contourRequest = (ContourRequest) other;
        return Intrinsics.areEqual(this.localPath, contourRequest.localPath) && Intrinsics.areEqual(this.origin, contourRequest.origin) && this.isDof == contourRequest.isDof;
    }

    public int hashCode() {
        return (((this.localPath.hashCode() * 31) + this.origin.hashCode()) * 31) + Boolean.hashCode(this.isDof);
    }

    @NotNull
    public String toString() {
        return "ContourRequest(localPath=" + this.localPath + ", origin=" + this.origin + ", isDof=" + this.isDof + ")";
    }
}
