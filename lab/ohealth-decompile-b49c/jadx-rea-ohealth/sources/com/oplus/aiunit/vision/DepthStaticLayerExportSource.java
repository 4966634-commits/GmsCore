package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.offline.DownloadService;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.UserInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0015\u001a\u0004\b\u0018\u0010\u0016R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0017\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0019\u001a\u0004\b\u001b\u0010\u001a¨\u0006\u001c"}, d2 = {"Lcom/oplus/aiunit/vision/sn5;", "", "Landroid/graphics/Bitmap;", "background", DownloadService.KEY_FOREGROUND, "", "backgroundAlpha", "foregroundAlpha", "<init>", "(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;FF)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroid/graphics/Bitmap;", "()Landroid/graphics/Bitmap;", "b", "c", UserInfo.SEX_FEMALE, "()F", "d", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.sn5, reason: from toString */
/* loaded from: classes10.dex */
public final /* data */ class DepthStaticLayerExportSource {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final Bitmap background;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final Bitmap foreground;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final float backgroundAlpha;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final float foregroundAlpha;

    public DepthStaticLayerExportSource(@NotNull Bitmap background, @NotNull Bitmap foreground, float f, float f2) {
        Intrinsics.checkNotNullParameter(background, "background");
        Intrinsics.checkNotNullParameter(foreground, "foreground");
        this.background = background;
        this.foreground = foreground;
        this.backgroundAlpha = f;
        this.foregroundAlpha = f2;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final Bitmap getBackground() {
        return this.background;
    }

    /* renamed from: b, reason: from getter */
    public final float getBackgroundAlpha() {
        return this.backgroundAlpha;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final Bitmap getForeground() {
        return this.foreground;
    }

    /* renamed from: d, reason: from getter */
    public final float getForegroundAlpha() {
        return this.foregroundAlpha;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DepthStaticLayerExportSource)) {
            return false;
        }
        DepthStaticLayerExportSource depthStaticLayerExportSource = (DepthStaticLayerExportSource) other;
        return Intrinsics.areEqual(this.background, depthStaticLayerExportSource.background) && Intrinsics.areEqual(this.foreground, depthStaticLayerExportSource.foreground) && Float.compare(this.backgroundAlpha, depthStaticLayerExportSource.backgroundAlpha) == 0 && Float.compare(this.foregroundAlpha, depthStaticLayerExportSource.foregroundAlpha) == 0;
    }

    public int hashCode() {
        return (((((this.background.hashCode() * 31) + this.foreground.hashCode()) * 31) + Float.hashCode(this.backgroundAlpha)) * 31) + Float.hashCode(this.foregroundAlpha);
    }

    @NotNull
    public String toString() {
        return "DepthStaticLayerExportSource(background=" + this.background + ", foreground=" + this.foreground + ", backgroundAlpha=" + this.backgroundAlpha + ", foregroundAlpha=" + this.foregroundAlpha + ")";
    }
}
