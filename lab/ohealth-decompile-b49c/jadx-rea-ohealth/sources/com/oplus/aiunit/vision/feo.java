package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.view.ViewCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0005\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\b\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\f\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\rJ'\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/oplus/aiunit/vision/feo;", "", "<init>", "()V", "Landroid/graphics/Bitmap;", "coverFrame", "", "coverMaskPath", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/graphics/Bitmap;Ljava/lang/String;)Landroid/graphics/Bitmap;", TypedValues.AttributesType.S_FRAME, "mask", "b", "(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;", "", "width", DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, "c", "(Landroid/graphics/Bitmap;II)Landroid/graphics/Bitmap;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nVideoCoverDofBitmapComposer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VideoCoverDofBitmapComposer.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/video/usecase/VideoCoverDofBitmapComposer\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,80:1\n1#2:81\n*E\n"})
/* loaded from: classes2.dex */
public final class feo {

    @NotNull
    public static final feo a = new feo();

    @Nullable
    public final Bitmap a(@NotNull Bitmap coverFrame, @Nullable String coverMaskPath) {
        Intrinsics.checkNotNullParameter(coverFrame, "coverFrame");
        if (coverMaskPath != null) {
            if (StringsKt.isBlank(coverMaskPath)) {
                coverMaskPath = null;
            }
            if (coverMaskPath != null) {
                Bitmap bitmapB = ln1.b(coverMaskPath);
                if (bitmapB == null) {
                    yr6.a.f("VideoCoverDofComposer", "compose decode mask failed path=" + coverMaskPath);
                    return null;
                }
                try {
                    Bitmap bitmapB2 = b(coverFrame, bitmapB);
                    yr6.a.d("VideoCoverDofComposer", "compose ok size=" + bitmapB2.getWidth() + "x" + bitmapB2.getHeight());
                    return bitmapB2;
                } finally {
                    if (!bitmapB.isRecycled()) {
                        bitmapB.recycle();
                    }
                }
            }
        }
        yr6.a.f("VideoCoverDofComposer", "compose missing cover mask");
        return null;
    }

    public final Bitmap b(Bitmap frame, Bitmap mask) {
        int width = frame.getWidth();
        int height = frame.getHeight();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint(3);
        canvas.drawBitmap(frame, 0.0f, 0.0f, paint);
        Bitmap bitmapC = c(mask, width, height);
        try {
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
            canvas.drawBitmap(bitmapC, 0.0f, 0.0f, paint);
            return bitmapCreateBitmap;
        } finally {
            if (!bitmapC.isRecycled()) {
                bitmapC.recycle();
            }
        }
    }

    public final Bitmap c(Bitmap mask, int width, int height) {
        Bitmap bitmap;
        if (mask.getWidth() == width && mask.getHeight() == height) {
            bitmap = mask;
        } else {
            Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(mask, width, height, true);
            Intrinsics.checkNotNull(bitmapCreateScaledBitmap);
            bitmap = bitmapCreateScaledBitmap;
        }
        int i = width * height;
        int[] iArr = new int[i];
        bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = iArr[i2];
            iArr[i2] = (Math.max((i3 >>> 16) & 255, Math.max((i3 >>> 8) & 255, i3 & 255)) << 24) | ViewCompat.MEASURED_SIZE_MASK;
        }
        if (bitmap != mask && !bitmap.isRecycled()) {
            bitmap.recycle();
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        bitmapCreateBitmap.setPixels(iArr, 0, width, 0, 0, width, height);
        return bitmapCreateBitmap;
    }
}
