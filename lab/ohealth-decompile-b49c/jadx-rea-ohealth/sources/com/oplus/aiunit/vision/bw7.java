package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.offline.DownloadService;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J7\u0010\n\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\f\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\f\u0010\rJ+\u0010\u000e\u001a\u00020\u00072\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ+\u0010\u0010\u001a\u00020\u00072\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u0006\u0010\t\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0010\u0010\u000fJ\u000f\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/oplus/aiunit/vision/bw7;", "", "<init>", "()V", "Landroid/graphics/Bitmap;", "background", DownloadService.KEY_FOREGROUND, "", "targetWidth", "targetHeight", "b", "(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;II)Landroid/graphics/Bitmap;", "c", "(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;", "e", "(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;I)I", "d", "Landroid/graphics/Paint;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Landroid/graphics/Paint;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFlatLayerMergeUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FlatLayerMergeUtil.kt\ncom/heytap/health/watchface/business/creation/category/template/util/FlatLayerMergeUtil\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,73:1\n70#1:74\n71#1:76\n70#1:77\n71#1:79\n70#1:80\n71#1:82\n70#1:83\n71#1:85\n1#2:75\n1#2:78\n1#2:81\n1#2:84\n1#2:86\n*S KotlinDebug\n*F\n+ 1 FlatLayerMergeUtil.kt\ncom/heytap/health/watchface/business/creation/category/template/util/FlatLayerMergeUtil\n*L\n31#1:74\n31#1:76\n32#1:77\n32#1:79\n49#1:80\n49#1:82\n50#1:83\n50#1:85\n31#1:75\n32#1:78\n49#1:81\n50#1:84\n*E\n"})
/* loaded from: classes2.dex */
public final class bw7 {

    @NotNull
    public static final bw7 a = new bw7();

    public final Paint a() {
        Paint paint = new Paint(1);
        paint.setFilterBitmap(true);
        return paint;
    }

    @Nullable
    public final Bitmap b(@Nullable Bitmap background, @Nullable Bitmap foreground, int targetWidth, int targetHeight) {
        if (background == null && foreground == null) {
            return null;
        }
        int iE = e(background, foreground, targetWidth);
        int iD = d(background, foreground, targetHeight);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iE, iD, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Rect rect = new Rect(0, 0, iE, iD);
        Paint paintA = a();
        if (background != null) {
            if (background.isRecycled()) {
                background = null;
            }
            if (background != null) {
                canvas.drawBitmap(background, (Rect) null, rect, paintA);
            }
        }
        if (foreground != null) {
            if (foreground.isRecycled()) {
                foreground = null;
            }
            if (foreground != null) {
                canvas.drawBitmap(foreground, (Rect) null, rect, paintA);
            }
        }
        return bitmapCreateBitmap;
    }

    @Nullable
    public final Bitmap c(@Nullable Bitmap background, @Nullable Bitmap foreground) {
        if (background == null && foreground == null) {
            return null;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(e(background, foreground, 0), d(background, foreground, 0), Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paintA = a();
        if (background != null) {
            if (background.isRecycled()) {
                background = null;
            }
            if (background != null) {
                canvas.drawBitmap(background, 0.0f, 0.0f, paintA);
            }
        }
        if (foreground != null) {
            if (foreground.isRecycled()) {
                foreground = null;
            }
            if (foreground != null) {
                canvas.drawBitmap(foreground, 0.0f, 0.0f, paintA);
            }
        }
        return bitmapCreateBitmap;
    }

    public final int d(Bitmap background, Bitmap foreground, int targetHeight) {
        int iMax;
        Integer numValueOf = Integer.valueOf(targetHeight);
        if (numValueOf.intValue() <= 0) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            iMax = numValueOf.intValue();
        } else {
            iMax = Math.max(background != null ? background.getHeight() : 0, foreground != null ? foreground.getHeight() : 0);
        }
        return RangesKt.coerceAtLeast(iMax, 1);
    }

    public final int e(Bitmap background, Bitmap foreground, int targetWidth) {
        int iMax;
        Integer numValueOf = Integer.valueOf(targetWidth);
        if (numValueOf.intValue() <= 0) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            iMax = numValueOf.intValue();
        } else {
            iMax = Math.max(background != null ? background.getWidth() : 0, foreground != null ? foreground.getWidth() : 0);
        }
        return RangesKt.coerceAtLeast(iMax, 1);
    }
}
