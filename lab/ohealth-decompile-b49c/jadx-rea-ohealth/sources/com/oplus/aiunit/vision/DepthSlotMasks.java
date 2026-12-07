package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0014\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/oplus/aiunit/vision/cn5;", "", "Landroid/graphics/Bitmap;", "backgroundMask", "foregroundMask", "<init>", "(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroid/graphics/Bitmap;", "()Landroid/graphics/Bitmap;", "b", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.cn5, reason: from toString */
/* loaded from: classes10.dex */
public final /* data */ class DepthSlotMasks {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final Bitmap backgroundMask;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @Nullable
    public final Bitmap foregroundMask;

    public DepthSlotMasks(@NotNull Bitmap backgroundMask, @Nullable Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(backgroundMask, "backgroundMask");
        this.backgroundMask = backgroundMask;
        this.foregroundMask = bitmap;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final Bitmap getBackgroundMask() {
        return this.backgroundMask;
    }

    @Nullable
    /* renamed from: b, reason: from getter */
    public final Bitmap getForegroundMask() {
        return this.foregroundMask;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DepthSlotMasks)) {
            return false;
        }
        DepthSlotMasks depthSlotMasks = (DepthSlotMasks) other;
        return Intrinsics.areEqual(this.backgroundMask, depthSlotMasks.backgroundMask) && Intrinsics.areEqual(this.foregroundMask, depthSlotMasks.foregroundMask);
    }

    public int hashCode() {
        int iHashCode = this.backgroundMask.hashCode() * 31;
        Bitmap bitmap = this.foregroundMask;
        return iHashCode + (bitmap == null ? 0 : bitmap.hashCode());
    }

    @NotNull
    public String toString() {
        return "DepthSlotMasks(backgroundMask=" + this.backgroundMask + ", foregroundMask=" + this.foregroundMask + ")";
    }
}
