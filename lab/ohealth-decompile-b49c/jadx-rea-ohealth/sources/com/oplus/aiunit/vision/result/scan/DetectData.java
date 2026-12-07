package com.oplus.aiunit.vision.result.scan;

import android.graphics.Bitmap;
import android.graphics.Rect;
import androidx.health.connect.client.records.Vo2MaxRecord;
import com.heytap.sporthealth.blib.Consistents;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b \n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B?\b\u0007\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0002\u0010\rJ\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010&\u001a\u00020\u0007HÆ\u0003J\t\u0010'\u001a\u00020\tHÆ\u0003J\t\u0010(\u001a\u00020\u000bHÆ\u0003J\t\u0010)\u001a\u00020\u000bHÆ\u0003JI\u0010*\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000bHÆ\u0001J\u0013\u0010+\u001a\u00020,2\b\u0010-\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010.\u001a\u00020\tHÖ\u0001J\b\u0010/\u001a\u000200H\u0016R\u001a\u0010\f\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u000f\"\u0004\b#\u0010\u0011¨\u00061"}, d2 = {"Lcom/oplus/aiunit/vision/result/scan/DetectData;", "", "byteEntity", "Lcom/oplus/aiunit/vision/result/scan/ByteArrayEntity;", "originBitmap", "Landroid/graphics/Bitmap;", "rect", "Landroid/graphics/Rect;", "codeFormat", "", "score", "", "blurScore", "(Lcom/oplus/aiunit/vision/result/scan/ByteArrayEntity;Landroid/graphics/Bitmap;Landroid/graphics/Rect;IFF)V", "getBlurScore", "()F", "setBlurScore", "(F)V", "getByteEntity", "()Lcom/oplus/aiunit/vision/result/scan/ByteArrayEntity;", "setByteEntity", "(Lcom/oplus/aiunit/vision/result/scan/ByteArrayEntity;)V", "getCodeFormat", "()I", "setCodeFormat", "(I)V", "getOriginBitmap", "()Landroid/graphics/Bitmap;", "setOriginBitmap", "(Landroid/graphics/Bitmap;)V", "getRect", "()Landroid/graphics/Rect;", "setRect", "(Landroid/graphics/Rect;)V", "getScore", "setScore", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "toString", "", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final /* data */ class DetectData {

    @Nullable
    public ByteArrayEntity a;

    @Nullable
    public Bitmap b;

    @NotNull
    public Rect c;
    public int d;
    public float e;
    public float f;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public DetectData(@Nullable ByteArrayEntity byteArrayEntity, @Nullable Bitmap bitmap, @NotNull Rect rect, int i) {
        this(byteArrayEntity, bitmap, rect, i, 0.0f, 0.0f, 48, null);
        Intrinsics.checkNotNullParameter(rect, "rect");
    }

    public static /* synthetic */ DetectData copy$default(DetectData detectData, ByteArrayEntity byteArrayEntity, Bitmap bitmap, Rect rect, int i, float f, float f2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            byteArrayEntity = detectData.a;
        }
        if ((i2 & 2) != 0) {
            bitmap = detectData.b;
        }
        if ((i2 & 4) != 0) {
            rect = detectData.c;
        }
        if ((i2 & 8) != 0) {
            i = detectData.d;
        }
        if ((i2 & 16) != 0) {
            f = detectData.e;
        }
        if ((i2 & 32) != 0) {
            f2 = detectData.f;
        }
        float f3 = f;
        float f4 = f2;
        return detectData.copy(byteArrayEntity, bitmap, rect, i, f3, f4);
    }

    @Nullable
    /* renamed from: component1, reason: from getter */
    public final ByteArrayEntity getA() {
        return this.a;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final Bitmap getB() {
        return this.b;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final Rect getC() {
        return this.c;
    }

    /* renamed from: component4, reason: from getter */
    public final int getD() {
        return this.d;
    }

    /* renamed from: component5, reason: from getter */
    public final float getE() {
        return this.e;
    }

    /* renamed from: component6, reason: from getter */
    public final float getF() {
        return this.f;
    }

    @NotNull
    public final DetectData copy(@Nullable ByteArrayEntity byteEntity, @Nullable Bitmap originBitmap, @NotNull Rect rect, int codeFormat, float score, float blurScore) {
        Intrinsics.checkNotNullParameter(rect, "rect");
        return new DetectData(byteEntity, originBitmap, rect, codeFormat, score, blurScore);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DetectData)) {
            return false;
        }
        DetectData detectData = (DetectData) other;
        return Intrinsics.areEqual(this.a, detectData.a) && Intrinsics.areEqual(this.b, detectData.b) && Intrinsics.areEqual(this.c, detectData.c) && this.d == detectData.d && Float.compare(this.e, detectData.e) == 0 && Float.compare(this.f, detectData.f) == 0;
    }

    public final float getBlurScore() {
        return this.f;
    }

    @Nullable
    public final ByteArrayEntity getByteEntity() {
        return this.a;
    }

    public final int getCodeFormat() {
        return this.d;
    }

    @Nullable
    public final Bitmap getOriginBitmap() {
        return this.b;
    }

    @NotNull
    public final Rect getRect() {
        return this.c;
    }

    public final float getScore() {
        return this.e;
    }

    public int hashCode() {
        ByteArrayEntity byteArrayEntity = this.a;
        int iHashCode = (byteArrayEntity == null ? 0 : byteArrayEntity.hashCode()) * 31;
        Bitmap bitmap = this.b;
        return Float.hashCode(this.f) + ((Float.hashCode(this.e) + ((Integer.hashCode(this.d) + ((this.c.hashCode() + ((iHashCode + (bitmap != null ? bitmap.hashCode() : 0)) * 31)) * 31)) * 31)) * 31);
    }

    public final void setBlurScore(float f) {
        this.f = f;
    }

    public final void setByteEntity(@Nullable ByteArrayEntity byteArrayEntity) {
        this.a = byteArrayEntity;
    }

    public final void setCodeFormat(int i) {
        this.d = i;
    }

    public final void setOriginBitmap(@Nullable Bitmap bitmap) {
        this.b = bitmap;
    }

    public final void setRect(@NotNull Rect rect) {
        Intrinsics.checkNotNullParameter(rect, "<set-?>");
        this.c = rect;
    }

    public final void setScore(float f) {
        this.e = f;
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder("DetectData(byte: ");
        sb.append(this.a);
        sb.append(", bitmap[");
        Bitmap bitmap = this.b;
        sb.append(bitmap != null ? Integer.valueOf(bitmap.getWidth()) : null);
        sb.append(Consistents.SPLIT_DOS);
        Bitmap bitmap2 = this.b;
        sb.append(bitmap2 != null ? Integer.valueOf(bitmap2.getHeight()) : null);
        sb.append("], codeFormat: ");
        sb.append(this.d);
        sb.append(", rect:");
        sb.append(this.c);
        sb.append(", score:");
        sb.append(this.e);
        sb.append(", blurScore:");
        sb.append(this.f);
        sb.append(')');
        return sb.toString();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public DetectData(@Nullable ByteArrayEntity byteArrayEntity, @Nullable Bitmap bitmap, @NotNull Rect rect, int i, float f) {
        this(byteArrayEntity, bitmap, rect, i, f, 0.0f, 32, null);
        Intrinsics.checkNotNullParameter(rect, "rect");
    }

    @JvmOverloads
    public DetectData(@Nullable ByteArrayEntity byteArrayEntity, @Nullable Bitmap bitmap, @NotNull Rect rect, int i, float f, float f2) {
        Intrinsics.checkNotNullParameter(rect, "rect");
        this.a = byteArrayEntity;
        this.b = bitmap;
        this.c = rect;
        this.d = i;
        this.e = f;
        this.f = f2;
    }

    public /* synthetic */ DetectData(ByteArrayEntity byteArrayEntity, Bitmap bitmap, Rect rect, int i, float f, float f2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(byteArrayEntity, bitmap, rect, i, (i2 & 16) != 0 ? 0.8f : f, (i2 & 32) != 0 ? 30.0f : f2);
    }
}
