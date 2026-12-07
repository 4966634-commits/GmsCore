package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0080\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0016\u001a\u0004\b\u0019\u0010\u0018R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0016\u001a\u0004\b\u0015\u0010\u0018¨\u0006\u001a"}, d2 = {"Lcom/oplus/aiunit/vision/rre;", "", "Landroid/graphics/Bitmap;", "backgroundTrack", "belowPortrait", "abovePortrait", "<init>", "(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;)V", "", "d", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroid/graphics/Bitmap;", "b", "()Landroid/graphics/Bitmap;", "c", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.rre, reason: from toString */
/* loaded from: classes10.dex */
public final /* data */ class PortraitOverlayFrames {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @Nullable
    public final Bitmap backgroundTrack;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @Nullable
    public final Bitmap belowPortrait;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @Nullable
    public final Bitmap abovePortrait;

    public PortraitOverlayFrames(@Nullable Bitmap bitmap, @Nullable Bitmap bitmap2, @Nullable Bitmap bitmap3) {
        this.backgroundTrack = bitmap;
        this.belowPortrait = bitmap2;
        this.abovePortrait = bitmap3;
    }

    @Nullable
    /* renamed from: a, reason: from getter */
    public final Bitmap getAbovePortrait() {
        return this.abovePortrait;
    }

    @Nullable
    /* renamed from: b, reason: from getter */
    public final Bitmap getBackgroundTrack() {
        return this.backgroundTrack;
    }

    @Nullable
    /* renamed from: c, reason: from getter */
    public final Bitmap getBelowPortrait() {
        return this.belowPortrait;
    }

    public final void d() {
        Bitmap bitmap = this.backgroundTrack;
        if (bitmap != null) {
            bitmap.recycle();
        }
        Bitmap bitmap2 = this.belowPortrait;
        if (bitmap2 != null) {
            bitmap2.recycle();
        }
        Bitmap bitmap3 = this.abovePortrait;
        if (bitmap3 != null) {
            bitmap3.recycle();
        }
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PortraitOverlayFrames)) {
            return false;
        }
        PortraitOverlayFrames portraitOverlayFrames = (PortraitOverlayFrames) other;
        return Intrinsics.areEqual(this.backgroundTrack, portraitOverlayFrames.backgroundTrack) && Intrinsics.areEqual(this.belowPortrait, portraitOverlayFrames.belowPortrait) && Intrinsics.areEqual(this.abovePortrait, portraitOverlayFrames.abovePortrait);
    }

    public int hashCode() {
        Bitmap bitmap = this.backgroundTrack;
        int iHashCode = (bitmap == null ? 0 : bitmap.hashCode()) * 31;
        Bitmap bitmap2 = this.belowPortrait;
        int iHashCode2 = (iHashCode + (bitmap2 == null ? 0 : bitmap2.hashCode())) * 31;
        Bitmap bitmap3 = this.abovePortrait;
        return iHashCode2 + (bitmap3 != null ? bitmap3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PortraitOverlayFrames(backgroundTrack=" + this.backgroundTrack + ", belowPortrait=" + this.belowPortrait + ", abovePortrait=" + this.abovePortrait + ")";
    }
}
