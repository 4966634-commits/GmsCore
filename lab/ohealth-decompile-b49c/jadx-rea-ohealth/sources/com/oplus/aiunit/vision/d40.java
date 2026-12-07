package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\"\b\u0007\u0018\u00002\u00020\u0001Bm\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\f¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\f¢\u0006\u0004\b\u0015\u0010\u0014J\u001f\u0010\u0017\u001a\u00020\u00122\b\u0010\u0016\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0011\u001a\u00020\f¢\u0006\u0004\b\u0017\u0010\u0018R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R$\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010 \u001a\u0004\b%\u0010\"\"\u0004\b&\u0010$R$\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010 \u001a\u0004\b'\u0010\"\"\u0004\b(\u0010$R$\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010 \u001a\u0004\b\u0019\u0010\"\"\u0004\b*\u0010$R$\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010 \u001a\u0004\b\u001f\u0010\"\"\u0004\b+\u0010$R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b'\u0010,\u001a\u0004\b)\u0010-R\"\u0010\r\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b.\u00100\"\u0004\b1\u0010\u0014R$\u0010\u000e\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010 \u001a\u0004\b2\u0010\"\"\u0004\b3\u0010$¨\u00064"}, d2 = {"Lcom/oplus/aiunit/vision/d40;", "", "Lcom/oplus/aiunit/vision/lsb;", "mediaSource", "Landroid/graphics/Bitmap;", "timeLayerBitmap", "topLeftBitmap", "topRightBitmap", "bottomLeftBitmap", "bottomRightBitmap", "", DBHealthReviewPlan.TITLE, "", "type", "buffedBitmap", "<init>", "(Lcom/oplus/aiunit/vision/lsb;Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;Ljava/lang/String;ILandroid/graphics/Bitmap;)V", "index", "", "j", "(I)V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "bitmap", "k", "(Landroid/graphics/Bitmap;I)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/oplus/aiunit/vision/lsb;", "c", "()Lcom/oplus/aiunit/vision/lsb;", CmcdData.STREAM_TYPE_LIVE, "(Lcom/oplus/aiunit/vision/lsb;)V", "b", "Landroid/graphics/Bitmap;", "d", "()Landroid/graphics/Bitmap;", CmcdData.OBJECT_TYPE_MANIFEST, "(Landroid/graphics/Bitmap;)V", "f", "setTopLeftBitmap", "g", "setTopRightBitmap", "e", "setBottomLeftBitmap", "setBottomRightBitmap", "Ljava/lang/String;", "()Ljava/lang/String;", CmcdData.STREAMING_FORMAT_HLS, "I", "()I", "n", "getBuffedBitmap", "setBuffedBitmap", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class d40 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public MediaSource mediaSource;

    /* renamed from: b, reason: from kotlin metadata */
    @Nullable
    public Bitmap timeLayerBitmap;

    /* renamed from: c, reason: from kotlin metadata */
    @Nullable
    public Bitmap topLeftBitmap;

    /* renamed from: d, reason: from kotlin metadata */
    @Nullable
    public Bitmap topRightBitmap;

    /* renamed from: e, reason: from kotlin metadata */
    @Nullable
    public Bitmap bottomLeftBitmap;

    /* renamed from: f, reason: from kotlin metadata */
    @Nullable
    public Bitmap bottomRightBitmap;

    /* renamed from: g, reason: from kotlin metadata */
    @Nullable
    public final String title;

    /* renamed from: h, reason: from kotlin metadata */
    public int type;

    /* renamed from: i, reason: from kotlin metadata */
    @Nullable
    public Bitmap buffedBitmap;

    public d40(@NotNull MediaSource mediaSource, @Nullable Bitmap bitmap, @Nullable Bitmap bitmap2, @Nullable Bitmap bitmap3, @Nullable Bitmap bitmap4, @Nullable Bitmap bitmap5, @Nullable String str, int i, @Nullable Bitmap bitmap6) {
        Intrinsics.checkNotNullParameter(mediaSource, "mediaSource");
        this.mediaSource = mediaSource;
        this.timeLayerBitmap = bitmap;
        this.topLeftBitmap = bitmap2;
        this.topRightBitmap = bitmap3;
        this.bottomLeftBitmap = bitmap4;
        this.bottomRightBitmap = bitmap5;
        this.title = str;
        this.type = i;
        this.buffedBitmap = bitmap6;
    }

    @Nullable
    /* renamed from: a, reason: from getter */
    public final Bitmap getBottomLeftBitmap() {
        return this.bottomLeftBitmap;
    }

    @Nullable
    /* renamed from: b, reason: from getter */
    public final Bitmap getBottomRightBitmap() {
        return this.bottomRightBitmap;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final MediaSource getMediaSource() {
        return this.mediaSource;
    }

    @Nullable
    /* renamed from: d, reason: from getter */
    public final Bitmap getTimeLayerBitmap() {
        return this.timeLayerBitmap;
    }

    @Nullable
    /* renamed from: e, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    /* renamed from: f, reason: from getter */
    public final Bitmap getTopLeftBitmap() {
        return this.topLeftBitmap;
    }

    @Nullable
    /* renamed from: g, reason: from getter */
    public final Bitmap getTopRightBitmap() {
        return this.topRightBitmap;
    }

    /* renamed from: h, reason: from getter */
    public final int getType() {
        return this.type;
    }

    public final void i(int index) {
        if (index == 0) {
            this.topLeftBitmap = this.buffedBitmap;
            return;
        }
        if (index == 1) {
            this.topRightBitmap = this.buffedBitmap;
        } else if (index == 2) {
            this.bottomLeftBitmap = this.buffedBitmap;
        } else {
            if (index != 3) {
                return;
            }
            this.bottomRightBitmap = this.buffedBitmap;
        }
    }

    public final void j(int index) {
        if (index == 0) {
            this.buffedBitmap = this.topLeftBitmap;
            return;
        }
        if (index == 1) {
            this.buffedBitmap = this.topRightBitmap;
        } else if (index == 2) {
            this.buffedBitmap = this.bottomLeftBitmap;
        } else {
            if (index != 3) {
                return;
            }
            this.buffedBitmap = this.bottomRightBitmap;
        }
    }

    public final void k(@Nullable Bitmap bitmap, int index) {
        if (index == 0) {
            this.topLeftBitmap = bitmap;
            return;
        }
        if (index == 1) {
            this.topRightBitmap = bitmap;
        } else if (index == 2) {
            this.bottomLeftBitmap = bitmap;
        } else {
            if (index != 3) {
                return;
            }
            this.bottomRightBitmap = bitmap;
        }
    }

    public final void l(@NotNull MediaSource mediaSource) {
        Intrinsics.checkNotNullParameter(mediaSource, "<set-?>");
        this.mediaSource = mediaSource;
    }

    public final void m(@Nullable Bitmap bitmap) {
        this.timeLayerBitmap = bitmap;
    }

    public final void n(int i) {
        this.type = i;
    }

    public /* synthetic */ d40(MediaSource mediaSource, Bitmap bitmap, Bitmap bitmap2, Bitmap bitmap3, Bitmap bitmap4, Bitmap bitmap5, String str, int i, Bitmap bitmap6, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? new MediaSource(null, null, 3, null) : mediaSource, (i2 & 2) != 0 ? null : bitmap, (i2 & 4) != 0 ? null : bitmap2, (i2 & 8) != 0 ? null : bitmap3, (i2 & 16) != 0 ? null : bitmap4, (i2 & 32) != 0 ? null : bitmap5, (i2 & 64) != 0 ? null : str, i, (i2 & 256) != 0 ? null : bitmap6);
    }
}
