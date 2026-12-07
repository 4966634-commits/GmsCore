package com.oplus.aiunit.vision.result.scan;

import android.graphics.Bitmap;
import android.graphics.Rect;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.health.dataShare.StravaActivity;
import com.heytap.sporthealth.blib.Consistents;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u000b\n\u0002\b,\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001B\u0007\b\u0016¢\u0006\u0002\u0010\u0002B\u000f\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005B\u0017\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0002\u0010\tB\u001f\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fB)\b\u0016\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\u000fB'\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\u0012B!\b\u0016\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0002\u0010\u0013B;\b\u0016\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\u0016J\u000e\u0010K\u001a\u00020L2\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010M\u001a\u00020L2\u0006\u0010\u0010\u001a\u00020\u0011J\b\u0010N\u001a\u00020\u0007H\u0016R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR&\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001f0\u001dX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001c\u0010$\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u001a\u0010)\u001a\u00020\u001eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u001a\u0010.\u001a\u00020\u001fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\u001a\u00102\u001a\u00020\u001eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u0010+\"\u0004\b4\u0010-R\u001a\u00105\u001a\u00020\u000bX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\u001a\u0010:\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b;\u0010<\"\u0004\b=\u0010\u0005R\u001a\u0010>\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR\u001a\u0010C\u001a\u00020\u0007X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR\u001a\u0010H\u001a\u00020\u001eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bI\u0010+\"\u0004\bJ\u0010-¨\u0006O"}, d2 = {"Lcom/oplus/aiunit/vision/result/scan/QBarScanResult;", "", "()V", StravaActivity.ERROR, "Lcom/oplus/aiunit/vision/result/scan/BarcodeFormat;", "(Lcom/oplus/aiunit/vision/result/scan/BarcodeFormat;)V", "text", "", "barcodeFormat", "(Ljava/lang/String;Lcom/oplus/aiunit/vision/result/scan/BarcodeFormat;)V", "rect", "Landroid/graphics/Rect;", "(Ljava/lang/String;Lcom/oplus/aiunit/vision/result/scan/BarcodeFormat;Landroid/graphics/Rect;)V", "bitmap", "Landroid/graphics/Bitmap;", "(Landroid/graphics/Bitmap;Ljava/lang/String;Lcom/oplus/aiunit/vision/result/scan/BarcodeFormat;Landroid/graphics/Rect;)V", "score", "", "(Ljava/lang/String;Lcom/oplus/aiunit/vision/result/scan/BarcodeFormat;FLandroid/graphics/Rect;)V", "(Landroid/graphics/Bitmap;Ljava/lang/String;Lcom/oplus/aiunit/vision/result/scan/BarcodeFormat;)V", "entity", "Lcom/oplus/aiunit/vision/result/scan/ByteArrayEntity;", "(Landroid/graphics/Bitmap;Lcom/oplus/aiunit/vision/result/scan/ByteArrayEntity;Ljava/lang/String;Lcom/oplus/aiunit/vision/result/scan/BarcodeFormat;FLandroid/graphics/Rect;)V", "byteArrayEntity", "getByteArrayEntity", "()Lcom/oplus/aiunit/vision/result/scan/ByteArrayEntity;", "setByteArrayEntity", "(Lcom/oplus/aiunit/vision/result/scan/ByteArrayEntity;)V", "currentState", "Lkotlin/Pair;", "", "", "getCurrentState", "()Lkotlin/Pair;", "setCurrentState", "(Lkotlin/Pair;)V", "decodeImg", "getDecodeImg", "()Landroid/graphics/Bitmap;", "setDecodeImg", "(Landroid/graphics/Bitmap;)V", DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, "getHeight", "()I", "setHeight", "(I)V", "isFromCamera", "()Z", "setFromCamera", "(Z)V", "mMaxZoomValue", "getMMaxZoomValue", "setMMaxZoomValue", "mRect", "getMRect", "()Landroid/graphics/Rect;", "setMRect", "(Landroid/graphics/Rect;)V", "mScanType", "getMScanType", "()Lcom/oplus/aiunit/vision/result/scan/BarcodeFormat;", "setMScanType", "mScore", "getMScore", "()F", "setMScore", "(F)V", "mShowResult", "getMShowResult", "()Ljava/lang/String;", "setMShowResult", "(Ljava/lang/String;)V", "width", "getWidth", "setWidth", "setRect", "", "setScore", "toString", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public class QBarScanResult {
    public float a;
    public int b;
    public int c;
    public int d;
    public boolean e;

    @NotNull
    public Pair<Integer, Boolean> f;

    @Nullable
    public Bitmap g;

    @Nullable
    public ByteArrayEntity h;
    public Rect mRect;
    public BarcodeFormat mScanType;
    public String mShowResult;

    public QBarScanResult() {
        this.f = new Pair<>(0, Boolean.FALSE);
    }

    @Nullable
    /* renamed from: getByteArrayEntity, reason: from getter */
    public final ByteArrayEntity getH() {
        return this.h;
    }

    @NotNull
    public final Pair<Integer, Boolean> getCurrentState() {
        return this.f;
    }

    @Nullable
    /* renamed from: getDecodeImg, reason: from getter */
    public final Bitmap getG() {
        return this.g;
    }

    /* renamed from: getHeight, reason: from getter */
    public final int getD() {
        return this.d;
    }

    /* renamed from: getMMaxZoomValue, reason: from getter */
    public final int getB() {
        return this.b;
    }

    @NotNull
    public final Rect getMRect() {
        Rect rect = this.mRect;
        if (rect != null) {
            return rect;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mRect");
        return null;
    }

    @NotNull
    public final BarcodeFormat getMScanType() {
        BarcodeFormat barcodeFormat = this.mScanType;
        if (barcodeFormat != null) {
            return barcodeFormat;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mScanType");
        return null;
    }

    /* renamed from: getMScore, reason: from getter */
    public final float getA() {
        return this.a;
    }

    @NotNull
    public final String getMShowResult() {
        String str = this.mShowResult;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mShowResult");
        return null;
    }

    /* renamed from: getWidth, reason: from getter */
    public final int getC() {
        return this.c;
    }

    /* renamed from: isFromCamera, reason: from getter */
    public final boolean getE() {
        return this.e;
    }

    public final void setByteArrayEntity(@Nullable ByteArrayEntity byteArrayEntity) {
        this.h = byteArrayEntity;
    }

    public final void setCurrentState(@NotNull Pair<Integer, Boolean> pair) {
        Intrinsics.checkNotNullParameter(pair, "<set-?>");
        this.f = pair;
    }

    public final void setDecodeImg(@Nullable Bitmap bitmap) {
        this.g = bitmap;
    }

    public final void setFromCamera(boolean z) {
        this.e = z;
    }

    public final void setHeight(int i) {
        this.d = i;
    }

    public final void setMMaxZoomValue(int i) {
        this.b = i;
    }

    public final void setMRect(@NotNull Rect rect) {
        Intrinsics.checkNotNullParameter(rect, "<set-?>");
        this.mRect = rect;
    }

    public final void setMScanType(@NotNull BarcodeFormat barcodeFormat) {
        Intrinsics.checkNotNullParameter(barcodeFormat, "<set-?>");
        this.mScanType = barcodeFormat;
    }

    public final void setMScore(float f) {
        this.a = f;
    }

    public final void setMShowResult(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.mShowResult = str;
    }

    public final void setRect(@NotNull Rect rect) {
        Intrinsics.checkNotNullParameter(rect, "rect");
        setMRect(rect);
    }

    public final void setScore(float score) {
        this.a = score;
    }

    public final void setWidth(int i) {
        this.c = i;
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder("QBarScanResult(text:");
        sb.append(getMShowResult());
        sb.append(", scanType:");
        sb.append(getMScanType());
        sb.append(", rect:");
        sb.append(getMRect().toShortString());
        sb.append(", byte: ");
        sb.append(this.h);
        sb.append(", bitmap: [");
        Bitmap bitmap = this.g;
        sb.append(bitmap != null ? Integer.valueOf(bitmap.getWidth()) : null);
        sb.append(Consistents.SPLIT_DOS);
        Bitmap bitmap2 = this.g;
        sb.append(bitmap2 != null ? Integer.valueOf(bitmap2.getHeight()) : null);
        sb.append("])");
        return sb.toString();
    }

    public QBarScanResult(@NotNull BarcodeFormat error) {
        Intrinsics.checkNotNullParameter(error, "error");
        this.f = new Pair<>(0, Boolean.FALSE);
        setMShowResult("");
        setMScanType(error);
        setMRect(new Rect(0, 0, 0, 0));
    }

    public QBarScanResult(@NotNull String text, @NotNull BarcodeFormat barcodeFormat) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(barcodeFormat, "barcodeFormat");
        this.f = new Pair<>(0, Boolean.FALSE);
        setMShowResult(StringsKt.trim((CharSequence) text).toString());
        setMScanType(barcodeFormat);
    }

    public QBarScanResult(@NotNull String text, @NotNull BarcodeFormat barcodeFormat, @NotNull Rect rect) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(barcodeFormat, "barcodeFormat");
        Intrinsics.checkNotNullParameter(rect, "rect");
        this.f = new Pair<>(0, Boolean.FALSE);
        setMShowResult(StringsKt.trim((CharSequence) text).toString());
        setMScanType(barcodeFormat);
        setMRect(rect);
    }

    public QBarScanResult(@Nullable Bitmap bitmap, @NotNull String text, @NotNull BarcodeFormat barcodeFormat, @NotNull Rect rect) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(barcodeFormat, "barcodeFormat");
        Intrinsics.checkNotNullParameter(rect, "rect");
        this.f = new Pair<>(0, Boolean.FALSE);
        this.g = bitmap;
        setMShowResult(StringsKt.trim((CharSequence) text).toString());
        setMScanType(barcodeFormat);
        setMRect(rect);
    }

    public QBarScanResult(@NotNull String text, @NotNull BarcodeFormat barcodeFormat, float f, @NotNull Rect rect) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(barcodeFormat, "barcodeFormat");
        Intrinsics.checkNotNullParameter(rect, "rect");
        this.f = new Pair<>(0, Boolean.FALSE);
        setMShowResult(StringsKt.trim((CharSequence) text).toString());
        setMScanType(barcodeFormat);
        this.a = f;
        setMRect(rect);
    }

    public QBarScanResult(@Nullable Bitmap bitmap, @NotNull String text, @NotNull BarcodeFormat barcodeFormat) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(barcodeFormat, "barcodeFormat");
        this.f = new Pair<>(0, Boolean.FALSE);
        this.g = bitmap;
        setMShowResult(StringsKt.trim((CharSequence) text).toString());
        setMScanType(barcodeFormat);
    }

    public QBarScanResult(@Nullable Bitmap bitmap, @Nullable ByteArrayEntity byteArrayEntity, @NotNull String text, @NotNull BarcodeFormat barcodeFormat, float f, @NotNull Rect rect) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(barcodeFormat, "barcodeFormat");
        Intrinsics.checkNotNullParameter(rect, "rect");
        this.f = new Pair<>(0, Boolean.FALSE);
        this.g = bitmap;
        this.h = byteArrayEntity;
        setMShowResult(StringsKt.trim((CharSequence) text).toString());
        setMScanType(barcodeFormat);
        this.a = f;
        setMRect(rect);
    }
}
