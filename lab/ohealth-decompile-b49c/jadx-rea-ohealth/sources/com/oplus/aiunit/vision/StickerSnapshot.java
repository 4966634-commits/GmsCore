package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.motion.widget.Key;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.UserInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001BK\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\rJV\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u0007HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0019\u001a\u0004\b\u001a\u0010\u0011R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0019\u001a\u0004\b\u001c\u0010\u0011R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001d\u0010\u001fR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010\t\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b$\u0010!\u001a\u0004\b%\u0010#R\u0017\u0010\n\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001a\u0010!\u001a\u0004\b \u0010#R\u0017\u0010\u000b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001c\u0010!\u001a\u0004\b$\u0010#¨\u0006&"}, d2 = {"Lcom/oplus/aiunit/vision/hfl;", "", "", "id", "path", "Landroid/graphics/Bitmap;", "bitmap", "", "scale", Key.ROTATION, "centerX", "centerY", "<init>", "(Ljava/lang/String;Ljava/lang/String;Landroid/graphics/Bitmap;FFFF)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;Ljava/lang/String;Landroid/graphics/Bitmap;FFFF)Lcom/oplus/aiunit/vision/hfl;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "f", "b", "g", "c", "Landroid/graphics/Bitmap;", "()Landroid/graphics/Bitmap;", "d", UserInfo.SEX_FEMALE, CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()F", "e", CmcdData.STREAMING_FORMAT_HLS, "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.hfl, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class StickerSnapshot {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String id;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String path;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final Bitmap bitmap;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final float scale;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final float rotation;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final float centerX;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final float centerY;

    public StickerSnapshot(@NotNull String id, @NotNull String path, @NotNull Bitmap bitmap, float f, float f2, float f3, float f4) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        this.id = id;
        this.path = path;
        this.bitmap = bitmap;
        this.scale = f;
        this.rotation = f2;
        this.centerX = f3;
        this.centerY = f4;
    }

    public static /* synthetic */ StickerSnapshot b(StickerSnapshot stickerSnapshot, String str, String str2, Bitmap bitmap, float f, float f2, float f3, float f4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = stickerSnapshot.id;
        }
        if ((i & 2) != 0) {
            str2 = stickerSnapshot.path;
        }
        if ((i & 4) != 0) {
            bitmap = stickerSnapshot.bitmap;
        }
        if ((i & 8) != 0) {
            f = stickerSnapshot.scale;
        }
        if ((i & 16) != 0) {
            f2 = stickerSnapshot.rotation;
        }
        if ((i & 32) != 0) {
            f3 = stickerSnapshot.centerX;
        }
        if ((i & 64) != 0) {
            f4 = stickerSnapshot.centerY;
        }
        float f5 = f3;
        float f6 = f4;
        float f7 = f2;
        Bitmap bitmap2 = bitmap;
        return stickerSnapshot.a(str, str2, bitmap2, f, f7, f5, f6);
    }

    @NotNull
    public final StickerSnapshot a(@NotNull String id, @NotNull String path, @NotNull Bitmap bitmap, float scale, float rotation, float centerX, float centerY) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        return new StickerSnapshot(id, path, bitmap, scale, rotation, centerX, centerY);
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final Bitmap getBitmap() {
        return this.bitmap;
    }

    /* renamed from: d, reason: from getter */
    public final float getCenterX() {
        return this.centerX;
    }

    /* renamed from: e, reason: from getter */
    public final float getCenterY() {
        return this.centerY;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StickerSnapshot)) {
            return false;
        }
        StickerSnapshot stickerSnapshot = (StickerSnapshot) other;
        return Intrinsics.areEqual(this.id, stickerSnapshot.id) && Intrinsics.areEqual(this.path, stickerSnapshot.path) && Intrinsics.areEqual(this.bitmap, stickerSnapshot.bitmap) && Float.compare(this.scale, stickerSnapshot.scale) == 0 && Float.compare(this.rotation, stickerSnapshot.rotation) == 0 && Float.compare(this.centerX, stickerSnapshot.centerX) == 0 && Float.compare(this.centerY, stickerSnapshot.centerY) == 0;
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final String getPath() {
        return this.path;
    }

    /* renamed from: h, reason: from getter */
    public final float getRotation() {
        return this.rotation;
    }

    public int hashCode() {
        return (((((((((((this.id.hashCode() * 31) + this.path.hashCode()) * 31) + this.bitmap.hashCode()) * 31) + Float.hashCode(this.scale)) * 31) + Float.hashCode(this.rotation)) * 31) + Float.hashCode(this.centerX)) * 31) + Float.hashCode(this.centerY);
    }

    /* renamed from: i, reason: from getter */
    public final float getScale() {
        return this.scale;
    }

    @NotNull
    public String toString() {
        return "StickerSnapshot(id=" + this.id + ", path=" + this.path + ", bitmap=" + this.bitmap + ", scale=" + this.scale + ", rotation=" + this.rotation + ", centerX=" + this.centerX + ", centerY=" + this.centerY + ")";
    }

    public /* synthetic */ StickerSnapshot(String str, String str2, Bitmap bitmap, float f, float f2, float f3, float f4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, bitmap, (i & 8) != 0 ? 1.0f : f, (i & 16) != 0 ? 0.0f : f2, (i & 32) != 0 ? -1.0f : f3, (i & 64) != 0 ? -1.0f : f4);
    }
}
