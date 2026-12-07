package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.UserInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/oplus/aiunit/vision/qj5;", "", "Landroid/graphics/Bitmap;", "background", "", "backgroundAlpha", "<init>", "(Landroid/graphics/Bitmap;F)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroid/graphics/Bitmap;", "()Landroid/graphics/Bitmap;", "b", UserInfo.SEX_FEMALE, "()F", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.qj5, reason: from toString */
/* loaded from: classes10.dex */
public final /* data */ class DepthBackgroundExportSource {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final Bitmap background;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final float backgroundAlpha;

    public DepthBackgroundExportSource(@NotNull Bitmap background, float f) {
        Intrinsics.checkNotNullParameter(background, "background");
        this.background = background;
        this.backgroundAlpha = f;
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

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DepthBackgroundExportSource)) {
            return false;
        }
        DepthBackgroundExportSource depthBackgroundExportSource = (DepthBackgroundExportSource) other;
        return Intrinsics.areEqual(this.background, depthBackgroundExportSource.background) && Float.compare(this.backgroundAlpha, depthBackgroundExportSource.backgroundAlpha) == 0;
    }

    public int hashCode() {
        return (this.background.hashCode() * 31) + Float.hashCode(this.backgroundAlpha);
    }

    @NotNull
    public String toString() {
        return "DepthBackgroundExportSource(background=" + this.background + ", backgroundAlpha=" + this.backgroundAlpha + ")";
    }
}
