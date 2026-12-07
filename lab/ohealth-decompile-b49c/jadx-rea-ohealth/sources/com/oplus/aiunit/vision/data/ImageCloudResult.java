package com.oplus.aiunit.vision.data;

import android.graphics.Bitmap;
import androidx.health.connect.client.records.Vo2MaxRecord;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/oplus/aiunit/vision/data/ImageCloudResult;", "", "result", "", "bitmap", "Landroid/graphics/Bitmap;", "(Ljava/lang/String;Landroid/graphics/Bitmap;)V", "getBitmap", "()Landroid/graphics/Bitmap;", "getResult", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "", "toString", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final /* data */ class ImageCloudResult {

    @Nullable
    public final String a;

    @Nullable
    public final Bitmap b;

    public ImageCloudResult(@Nullable String str, @Nullable Bitmap bitmap) {
        this.a = str;
        this.b = bitmap;
    }

    public static /* synthetic */ ImageCloudResult copy$default(ImageCloudResult imageCloudResult, String str, Bitmap bitmap, int i, Object obj) {
        if ((i & 1) != 0) {
            str = imageCloudResult.a;
        }
        if ((i & 2) != 0) {
            bitmap = imageCloudResult.b;
        }
        return imageCloudResult.copy(str, bitmap);
    }

    @Nullable
    /* renamed from: component1, reason: from getter */
    public final String getA() {
        return this.a;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final Bitmap getB() {
        return this.b;
    }

    @NotNull
    public final ImageCloudResult copy(@Nullable String result, @Nullable Bitmap bitmap) {
        return new ImageCloudResult(result, bitmap);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ImageCloudResult)) {
            return false;
        }
        ImageCloudResult imageCloudResult = (ImageCloudResult) other;
        return Intrinsics.areEqual(this.a, imageCloudResult.a) && Intrinsics.areEqual(this.b, imageCloudResult.b);
    }

    @Nullable
    public final Bitmap getBitmap() {
        return this.b;
    }

    @Nullable
    public final String getResult() {
        return this.a;
    }

    public int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Bitmap bitmap = this.b;
        return iHashCode + (bitmap != null ? bitmap.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ImageCloudResult(result=" + this.a + ", bitmap=" + this.b + ')';
    }
}
