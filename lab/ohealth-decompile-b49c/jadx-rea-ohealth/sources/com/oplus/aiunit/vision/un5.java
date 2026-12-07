package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.UserInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\b\u0000\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\u00002\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0012\u0010\u001cR\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001b\u001a\u0004\b\u001d\u0010\u001cR\u0017\u0010\t\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001b\u001a\u0004\b\u001a\u0010\u001cR\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001f\u001a\u0004\b\u001e\u0010 R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\u0014\u0010!\u001a\u0004\b\u0016\u0010\"¨\u0006#"}, d2 = {"Lcom/oplus/aiunit/vision/un5;", "", "", "overlayId", "", "layerZ", "", "alpha", "childWidthPx", "childHeightPx", "Landroid/graphics/Matrix;", "hostMatrix", "Landroid/graphics/Bitmap;", "bitmap", "<init>", "(JIFFFLandroid/graphics/Matrix;Landroid/graphics/Bitmap;)V", CmcdData.STREAMING_FORMAT_HLS, "(Landroid/graphics/Bitmap;)Lcom/oplus/aiunit/vision/un5;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "J", "g", "()J", "b", "I", "f", "()I", "c", UserInfo.SEX_FEMALE, "()F", "d", "e", "Landroid/graphics/Matrix;", "()Landroid/graphics/Matrix;", "Landroid/graphics/Bitmap;", "()Landroid/graphics/Bitmap;", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class un5 {

    /* renamed from: a, reason: from kotlin metadata */
    public final long overlayId;

    /* renamed from: b, reason: from kotlin metadata */
    public final int layerZ;

    /* renamed from: c, reason: from kotlin metadata */
    public final float alpha;

    /* renamed from: d, reason: from kotlin metadata */
    public final float childWidthPx;

    /* renamed from: e, reason: from kotlin metadata */
    public final float childHeightPx;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final Matrix hostMatrix;

    /* renamed from: g, reason: from kotlin metadata */
    @Nullable
    public final Bitmap bitmap;

    public un5(long j, int i, float f, float f2, float f3, @NotNull Matrix hostMatrix, @Nullable Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(hostMatrix, "hostMatrix");
        this.overlayId = j;
        this.layerZ = i;
        this.alpha = f;
        this.childWidthPx = f2;
        this.childHeightPx = f3;
        this.hostMatrix = hostMatrix;
        this.bitmap = bitmap;
    }

    /* renamed from: a, reason: from getter */
    public final float getAlpha() {
        return this.alpha;
    }

    @Nullable
    /* renamed from: b, reason: from getter */
    public final Bitmap getBitmap() {
        return this.bitmap;
    }

    /* renamed from: c, reason: from getter */
    public final float getChildHeightPx() {
        return this.childHeightPx;
    }

    /* renamed from: d, reason: from getter */
    public final float getChildWidthPx() {
        return this.childWidthPx;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final Matrix getHostMatrix() {
        return this.hostMatrix;
    }

    /* renamed from: f, reason: from getter */
    public final int getLayerZ() {
        return this.layerZ;
    }

    /* renamed from: g, reason: from getter */
    public final long getOverlayId() {
        return this.overlayId;
    }

    @NotNull
    public final un5 h(@Nullable Bitmap bitmap) {
        return new un5(this.overlayId, this.layerZ, this.alpha, this.childWidthPx, this.childHeightPx, this.hostMatrix, bitmap);
    }
}
