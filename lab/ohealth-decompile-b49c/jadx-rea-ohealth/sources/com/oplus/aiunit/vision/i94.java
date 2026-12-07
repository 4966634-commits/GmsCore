package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\u0018B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJC\u0010\u0011\u001a\u00020\b2\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b2\u0014\u0010\u000e\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b\u0018\u00010\u000b2\u0006\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\f¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J!\u0010\u0018\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/oplus/aiunit/vision/i94;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/net/Uri;", "maskUri", "Lcom/oplus/aiunit/vision/i94$a;", "d", "(Landroid/content/Context;Landroid/net/Uri;)Lcom/oplus/aiunit/vision/i94$a;", "", "", "bbox", "contourPoints", "coverWidth", "coverHeight", "b", "(Ljava/util/List;Ljava/util/List;II)Lcom/oplus/aiunit/vision/i94$a;", "Landroid/graphics/Bitmap;", "bitmap", "c", "(Landroid/graphics/Bitmap;)Lcom/oplus/aiunit/vision/i94$a;", "uri", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/content/Context;Landroid/net/Uri;)Landroid/graphics/Bitmap;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCoverMaskValidator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoverMaskValidator.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/video/usecase/CoverMaskValidator\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,173:1\n774#2:174\n865#2,2:175\n*S KotlinDebug\n*F\n+ 1 CoverMaskValidator.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/video/usecase/CoverMaskValidator\n*L\n146#1:174\n146#1:175,2\n*E\n"})
/* loaded from: classes2.dex */
public final class i94 {

    @NotNull
    public static final i94 a = new i94();

    public final Bitmap a(Context context, Uri uri) {
        Object objM4889constructorimpl;
        Bitmap bitmapDecodeStream;
        try {
            Result.Companion companion = Result.INSTANCE;
            InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
            if (inputStreamOpenInputStream != null) {
                try {
                    bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamOpenInputStream);
                    CloseableKt.closeFinally(inputStreamOpenInputStream, null);
                } finally {
                }
            } else {
                bitmapDecodeStream = null;
            }
            objM4889constructorimpl = Result.m4889constructorimpl(bitmapDecodeStream);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        return (Bitmap) (Result.m4895isFailureimpl(objM4889constructorimpl) ? null : objM4889constructorimpl);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public final ValidationResult b(@Nullable List<Integer> bbox, @Nullable List<? extends List<Integer>> contourPoints, int coverWidth, int coverHeight) {
        if (bbox == null || bbox.size() < 4) {
            return new ValidationResult(false, "bbox_invalid_size");
        }
        int iIntValue = bbox.get(0).intValue();
        boolean z = true;
        int iIntValue2 = bbox.get(1).intValue();
        int i = 2;
        int iIntValue3 = bbox.get(2).intValue();
        int iIntValue4 = bbox.get(3).intValue();
        int i2 = iIntValue3 - iIntValue;
        int i3 = iIntValue4 - iIntValue2;
        if (iIntValue < 0 || iIntValue2 < 0 || iIntValue3 > coverWidth || iIntValue4 > coverHeight) {
            return new ValidationResult(false, "bbox_out_of_bounds");
        }
        if (i2 <= 0 || i3 <= 0) {
            return new ValidationResult(false, "bbox_zero_size");
        }
        List<? extends List<Integer>> list = contourPoints;
        if (list == null || list.isEmpty()) {
            return new ValidationResult(false, "contour_empty");
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : contourPoints) {
            List list2 = (List) obj;
            if (list2.size() >= 2 && ((Number) list2.get(0)).intValue() >= 0 && ((Number) list2.get(0)).intValue() < i2 && ((Number) list2.get(1)).intValue() >= 0 && ((Number) list2.get(1)).intValue() < i3) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            return new ValidationResult(false, "all_contour_points_invalid");
        }
        if (arrayList.size() >= contourPoints.size() * 0.8d) {
            return new ValidationResult(z, null, i, 0 == true ? 1 : 0);
        }
        return new ValidationResult(false, "too_many_out_of_bounds " + (contourPoints.size() - arrayList.size()) + "/" + contourPoints.size());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final ValidationResult c(Bitmap bitmap) {
        boolean z = true;
        if (bitmap.getWidth() <= 0 || bitmap.getHeight() <= 0) {
            return new ValidationResult(false, "invalid_size");
        }
        int width = bitmap.getWidth() * bitmap.getHeight();
        int[] iArr = new int[width];
        bitmap.getPixels(iArr, 0, bitmap.getWidth(), 0, 0, bitmap.getWidth(), bitmap.getHeight());
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < width; i3++) {
            int i4 = iArr[i3];
            int i5 = ((((i4 >> 16) & 255) + ((i4 >> 8) & 255)) + (i4 & 255)) / 3;
            if (i5 < 128) {
                i++;
            } else if (i5 >= 128) {
                i2++;
            }
        }
        if (i == 0) {
            return new ValidationResult(false, "missing_background");
        }
        if (i2 == 0) {
            return new ValidationResult(false, "missing_subject");
        }
        double d = width;
        double d2 = i / d;
        double d3 = i2 / d;
        int width2 = bitmap.getWidth();
        int height = bitmap.getHeight();
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        double d4 = 100;
        String str = String.format("%.1f", Arrays.copyOf(new Object[]{Double.valueOf(d2 * d4)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        String str2 = String.format("%.1f", Arrays.copyOf(new Object[]{Double.valueOf(d3 * d4)}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        hnp.a("CoverMaskValidator", "validateMaskBitmap size=" + width2 + "x" + height + " darkPixels=" + i + " (" + str + "%) brightPixels=" + i2 + " (" + str2 + "%)");
        return new ValidationResult(z, null, 2, 0 == true ? 1 : 0);
    }

    @NotNull
    public final ValidationResult d(@NotNull Context context, @Nullable Uri maskUri) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (maskUri == null) {
            return new ValidationResult(false, "maskUri_null");
        }
        Bitmap bitmapA = a(context, maskUri);
        if (bitmapA == null) {
            return new ValidationResult(false, "decode_failed");
        }
        try {
            return c(bitmapA);
        } finally {
            if (!bitmapA.isRecycled()) {
                bitmapA.recycle();
            }
        }
    }

    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000e\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0014\u001a\u0004\b\u0010\u0010\t¨\u0006\u0015"}, d2 = {"Lcom/oplus/aiunit/vision/i94$a;", "", "", "valid", "", "reason", "<init>", "(ZLjava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Z", "b", "()Z", "Ljava/lang/String;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.i94$a, reason: from toString */
    public static final /* data */ class ValidationResult {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final boolean valid;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @Nullable
        public final String reason;

        public ValidationResult(boolean z, @Nullable String str) {
            this.valid = z;
            this.reason = str;
        }

        @Nullable
        /* renamed from: a, reason: from getter */
        public final String getReason() {
            return this.reason;
        }

        /* renamed from: b, reason: from getter */
        public final boolean getValid() {
            return this.valid;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ValidationResult)) {
                return false;
            }
            ValidationResult validationResult = (ValidationResult) other;
            return this.valid == validationResult.valid && Intrinsics.areEqual(this.reason, validationResult.reason);
        }

        public int hashCode() {
            int iHashCode = Boolean.hashCode(this.valid) * 31;
            String str = this.reason;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        @NotNull
        public String toString() {
            return "ValidationResult(valid=" + this.valid + ", reason=" + this.reason + ")";
        }

        public /* synthetic */ ValidationResult(boolean z, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(z, (i & 2) != 0 ? null : str);
        }
    }
}
