package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.offline.DownloadService;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000f\b\u0082\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0011\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0014\u001a\u0004\b\u0017\u0010\u0015R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0016\u0010\u0019R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\f¨\u0006\u001c"}, d2 = {"Lcom/oplus/aiunit/vision/p6l;", "", "Landroid/graphics/Bitmap;", "background", DownloadService.KEY_FOREGROUND, "", "depthEnabled", "", "mode", "<init>", "(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;ZLjava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroid/graphics/Bitmap;", "()Landroid/graphics/Bitmap;", "b", "c", "Z", "()Z", "d", "Ljava/lang/String;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.p6l, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class StaticPreviewBindLayers {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final Bitmap background;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final Bitmap foreground;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final boolean depthEnabled;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String mode;

    public StaticPreviewBindLayers(@NotNull Bitmap background, @NotNull Bitmap foreground, boolean z, @NotNull String mode) {
        Intrinsics.checkNotNullParameter(background, "background");
        Intrinsics.checkNotNullParameter(foreground, "foreground");
        Intrinsics.checkNotNullParameter(mode, "mode");
        this.background = background;
        this.foreground = foreground;
        this.depthEnabled = z;
        this.mode = mode;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final Bitmap getBackground() {
        return this.background;
    }

    /* renamed from: b, reason: from getter */
    public final boolean getDepthEnabled() {
        return this.depthEnabled;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final Bitmap getForeground() {
        return this.foreground;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getMode() {
        return this.mode;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StaticPreviewBindLayers)) {
            return false;
        }
        StaticPreviewBindLayers staticPreviewBindLayers = (StaticPreviewBindLayers) other;
        return Intrinsics.areEqual(this.background, staticPreviewBindLayers.background) && Intrinsics.areEqual(this.foreground, staticPreviewBindLayers.foreground) && this.depthEnabled == staticPreviewBindLayers.depthEnabled && Intrinsics.areEqual(this.mode, staticPreviewBindLayers.mode);
    }

    public int hashCode() {
        return (((((this.background.hashCode() * 31) + this.foreground.hashCode()) * 31) + Boolean.hashCode(this.depthEnabled)) * 31) + this.mode.hashCode();
    }

    @NotNull
    public String toString() {
        return "StaticPreviewBindLayers(background=" + this.background + ", foreground=" + this.foreground + ", depthEnabled=" + this.depthEnabled + ", mode=" + this.mode + ")";
    }
}
