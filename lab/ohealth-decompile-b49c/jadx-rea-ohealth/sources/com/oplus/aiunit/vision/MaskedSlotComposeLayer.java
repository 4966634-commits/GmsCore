package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.video.api.PreviewComposeBand;
import com.heytap.health.video.depth.MaskedSlotComposePass;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u001dR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u0017\u0010 R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b!\u0010\u001f\u001a\u0004\b\u001e\u0010 R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0019\u0010\"\u001a\u0004\b!\u0010#¨\u0006$"}, d2 = {"Lcom/oplus/aiunit/vision/eab;", "", "Lcom/heytap/health/video/depth/MaskedSlotComposePass;", "pass", "Lcom/heytap/health/video/api/PreviewComposeBand;", "band", "Landroid/graphics/Bitmap;", "backgroundSlotMask", "foregroundSlotMask", "", "maskOutsideVideoAlpha", "<init>", "(Lcom/heytap/health/video/depth/MaskedSlotComposePass;Lcom/heytap/health/video/api/PreviewComposeBand;Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;F)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/health/video/depth/MaskedSlotComposePass;", "e", "()Lcom/heytap/health/video/depth/MaskedSlotComposePass;", "b", "Lcom/heytap/health/video/api/PreviewComposeBand;", "()Lcom/heytap/health/video/api/PreviewComposeBand;", "c", "Landroid/graphics/Bitmap;", "()Landroid/graphics/Bitmap;", "d", UserInfo.SEX_FEMALE, "()F", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.eab, reason: from toString */
/* loaded from: classes10.dex */
public final /* data */ class MaskedSlotComposeLayer {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final MaskedSlotComposePass pass;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final PreviewComposeBand band;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @Nullable
    public final Bitmap backgroundSlotMask;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @Nullable
    public final Bitmap foregroundSlotMask;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final float maskOutsideVideoAlpha;

    public MaskedSlotComposeLayer(@NotNull MaskedSlotComposePass pass, @NotNull PreviewComposeBand band, @Nullable Bitmap bitmap, @Nullable Bitmap bitmap2, float f) {
        Intrinsics.checkNotNullParameter(pass, "pass");
        Intrinsics.checkNotNullParameter(band, "band");
        this.pass = pass;
        this.band = band;
        this.backgroundSlotMask = bitmap;
        this.foregroundSlotMask = bitmap2;
        this.maskOutsideVideoAlpha = f;
    }

    @Nullable
    /* renamed from: a, reason: from getter */
    public final Bitmap getBackgroundSlotMask() {
        return this.backgroundSlotMask;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final PreviewComposeBand getBand() {
        return this.band;
    }

    @Nullable
    /* renamed from: c, reason: from getter */
    public final Bitmap getForegroundSlotMask() {
        return this.foregroundSlotMask;
    }

    /* renamed from: d, reason: from getter */
    public final float getMaskOutsideVideoAlpha() {
        return this.maskOutsideVideoAlpha;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final MaskedSlotComposePass getPass() {
        return this.pass;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MaskedSlotComposeLayer)) {
            return false;
        }
        MaskedSlotComposeLayer maskedSlotComposeLayer = (MaskedSlotComposeLayer) other;
        return this.pass == maskedSlotComposeLayer.pass && this.band == maskedSlotComposeLayer.band && Intrinsics.areEqual(this.backgroundSlotMask, maskedSlotComposeLayer.backgroundSlotMask) && Intrinsics.areEqual(this.foregroundSlotMask, maskedSlotComposeLayer.foregroundSlotMask) && Float.compare(this.maskOutsideVideoAlpha, maskedSlotComposeLayer.maskOutsideVideoAlpha) == 0;
    }

    public int hashCode() {
        int iHashCode = ((this.pass.hashCode() * 31) + this.band.hashCode()) * 31;
        Bitmap bitmap = this.backgroundSlotMask;
        int iHashCode2 = (iHashCode + (bitmap == null ? 0 : bitmap.hashCode())) * 31;
        Bitmap bitmap2 = this.foregroundSlotMask;
        return ((iHashCode2 + (bitmap2 != null ? bitmap2.hashCode() : 0)) * 31) + Float.hashCode(this.maskOutsideVideoAlpha);
    }

    @NotNull
    public String toString() {
        return "MaskedSlotComposeLayer(pass=" + this.pass + ", band=" + this.band + ", backgroundSlotMask=" + this.backgroundSlotMask + ", foregroundSlotMask=" + this.foregroundSlotMask + ", maskOutsideVideoAlpha=" + this.maskOutsideVideoAlpha + ")";
    }
}
