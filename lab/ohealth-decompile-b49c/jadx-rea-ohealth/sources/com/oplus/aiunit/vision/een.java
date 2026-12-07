package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watch.watchface.business.legacy.creation.album.bean.FrontBgStatus;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ9\u0010\u0012\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0012\u0010\u0013J/\u0010\u0015\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/oplus/aiunit/vision/een;", "", "<init>", "()V", "Landroid/graphics/Bitmap;", "bitmap", "Landroid/graphics/Rect;", "timeRect", "", "b", "(Landroid/graphics/Bitmap;Landroid/graphics/Rect;)F", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "item", "", "deviceW", "deviceH", "", "workspaceRoot", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Landroid/graphics/Rect;IILjava/lang/String;)Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "dofBitmap", "c", "(Landroid/graphics/Bitmap;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;II)Landroid/graphics/Bitmap;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTimeOverlapChecker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimeOverlapChecker.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/image/domain/TimeOverlapChecker\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,227:1\n1#2:228\n*E\n"})
/* loaded from: classes2.dex */
public final class een {
    /* JADX WARN: Removed duplicated region for block: B:26:0x00a4  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final TemplateImageItem a(@NotNull TemplateImageItem item, @NotNull Rect timeRect, int deviceW, int deviceH, @Nullable String workspaceRoot) throws Throwable {
        Bitmap bitmap;
        Bitmap bitmap2;
        TemplateImageItem templateImageItemCopy$default;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(timeRect, "timeRect");
        Bitmap bitmap3 = null;
        if (item.isVideoSlot()) {
            yr6.a.c("TimeOverlapChecker", "adaptDof skip widgetId=" + item.getWidgetId() + " reason=videoSlot");
            return null;
        }
        if (item.isMulti()) {
            yr6.a.c("TimeOverlapChecker", "adaptDof skip widgetId=" + item.getWidgetId() + " reason=isMulti");
            return null;
        }
        if (!item.getEdgeLimit()) {
            yr6.a.c("TimeOverlapChecker", "adaptDof skip widgetId=" + item.getWidgetId() + " reason=edgeLimitOff");
            return null;
        }
        if (deviceW <= 0 || deviceH <= 0) {
            yr6.a.c("TimeOverlapChecker", "adaptDof skip widgetId=" + item.getWidgetId() + " reason=invalidDeviceSize device=" + deviceW + "x" + deviceH);
            return null;
        }
        Bitmap dofBitmap = item.getDofBitmap();
        if (dofBitmap == null) {
            String dofBitmapPath = item.getDofBitmapPath();
            if (dofBitmapPath == null || StringsKt.isBlank(dofBitmapPath)) {
                dofBitmapPath = null;
            }
            if (dofBitmapPath == null) {
                yr6.a.c("TimeOverlapChecker", "adaptDof skip widgetId=" + item.getWidgetId() + " reason=noDofPath");
                return null;
            }
            Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(dofBitmapPath);
            if (bitmapDecodeFile == null) {
                yr6.a.c("TimeOverlapChecker", "adaptDof skip widgetId=" + item.getWidgetId() + " reason=decodeDofFail path=" + dofBitmapPath);
                return null;
            }
            dofBitmap = bitmapDecodeFile;
            bitmap = dofBitmap;
        } else {
            if (dofBitmap.isRecycled()) {
                dofBitmap = null;
            }
            if (dofBitmap != null) {
                bitmap = null;
            }
        }
        try {
            Bitmap bitmapC = c(dofBitmap, item, deviceW, deviceH);
            try {
                if (bitmapC == null) {
                    yr6.a.c("TimeOverlapChecker", "adaptDof skip widgetId=" + item.getWidgetId() + " reason=renderToDeviceNull");
                    if (bitmap != null) {
                        bitmap.recycle();
                    }
                    return null;
                }
                try {
                    float fB = b(bitmapC, timeRect);
                    boolean z = fB > 0.3f;
                    boolean z2 = !z;
                    FrontBgStatus frontBgStatus = !z ? FrontBgStatus.SUPPORT_AND_DEFAULT_USE : FrontBgStatus.SUPPORT_AND_DEFAULT_NOT_USE;
                    yr6 yr6Var = yr6.a;
                    yr6Var.b("TimeOverlapChecker", "adaptDof widgetId=" + item.getWidgetId() + " ratio=" + fB + " shouldClose=" + z + " dofEnabled=" + z2 + " was=" + item.getDofEnabled());
                    if (item.getDofEnabled() == z2 && item.getFgStatus() == frontBgStatus) {
                        yr6Var.c("TimeOverlapChecker", "adaptDof skip widgetId=" + item.getWidgetId() + " reason=unchanged dofEnabled=" + z2 + " fgStatus=" + frontBgStatus + " ratio=" + fB);
                        bitmap2 = bitmapC;
                        templateImageItemCopy$default = null;
                    } else {
                        bitmap2 = bitmapC;
                        try {
                            TemplateImageItem templateImageItemL = new wp3().l(TemplateImageItem.copy$default(item, null, null, null, null, null, null, null, null, null, null, null, null, null, frontBgStatus, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, z2, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, dofBitmap, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, null, null, -268443649, -32769, 3, null), deviceW, deviceH, osh.d(workspaceRoot == null ? "" : workspaceRoot, item.getWidgetId()));
                            templateImageItemCopy$default = bitmap != null ? TemplateImageItem.copy$default(templateImageItemL, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, item.getDofBitmap(), null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, null, null, -1, -32769, 3, null) : templateImageItemL;
                        } catch (Throwable th) {
                            th = th;
                            bitmap3 = bitmap2;
                            if (bitmap3 != null) {
                                bitmap3.recycle();
                            }
                            if (bitmap != null) {
                                bitmap.recycle();
                            }
                            throw th;
                        }
                    }
                    bitmap2.recycle();
                    if (bitmap != null) {
                        bitmap.recycle();
                    }
                    return templateImageItemCopy$default;
                } catch (Throwable th2) {
                    th = th2;
                    bitmap2 = bitmapC;
                }
            } catch (Throwable th3) {
                th = th3;
                bitmap3 = bitmapC;
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }

    public final float b(@NotNull Bitmap bitmap, @NotNull Rect timeRect) {
        Bitmap bitmap2 = bitmap;
        Intrinsics.checkNotNullParameter(bitmap2, "bitmap");
        Intrinsics.checkNotNullParameter(timeRect, "timeRect");
        float f = 0.0f;
        if (bitmap2.isRecycled()) {
            yr6.a.f("TimeOverlapChecker", "overlapRatio skip recycled bitmap");
            return 0.0f;
        }
        int iWidth = timeRect.width();
        int iHeight = timeRect.height();
        if (iWidth <= 0 || iHeight <= 0) {
            yr6.a.f("TimeOverlapChecker", "overlapRatio skip empty timeRect=" + timeRect);
            return 0.0f;
        }
        int width = bitmap2.getWidth();
        int height = bitmap2.getHeight();
        if (timeRect.left < 0 || timeRect.top < 0 || timeRect.right > width || timeRect.bottom > height) {
            yr6.a.f("TimeOverlapChecker", "overlapRatio timeRect out of bitmap bounds bitmap=" + width + "x" + height + " timeRect=" + timeRect);
        }
        Rect rect = new Rect(timeRect);
        if (!rect.intersect(0, 0, width, height)) {
            yr6.a.b("TimeOverlapChecker", "overlapRatio no intersect timeRect=" + timeRect + " bmp=" + width + "x" + height);
            return 0.0f;
        }
        int iWidth2 = rect.width();
        int[] iArr = new int[iWidth2];
        int i = rect.top;
        int i2 = rect.bottom;
        int i3 = i;
        int i4 = 0;
        while (i3 < i2) {
            int i5 = i2;
            float f2 = f;
            bitmap2.getPixels(iArr, 0, iWidth2, rect.left, i3, iWidth2, 1);
            i4 = i4;
            for (int i6 = 0; i6 < iWidth2; i6++) {
                if (((iArr[i6] >>> 24) & 255) > 128) {
                    i4++;
                }
            }
            i3++;
            f = f2;
            bitmap2 = bitmap;
            i2 = i5;
        }
        float f3 = f;
        int i7 = i4;
        long j = iWidth * iHeight;
        if (j <= 0) {
            return f3;
        }
        float f4 = i7 / j;
        yr6.a.b("TimeOverlapChecker", "overlapRatio opaque=" + i7 + " timeArea=" + j + " ratio=" + f4 + " timeRect=" + timeRect);
        return f4;
    }

    @Nullable
    public final Bitmap c(@NotNull Bitmap dofBitmap, @NotNull TemplateImageItem item, int deviceW, int deviceH) {
        Intrinsics.checkNotNullParameter(dofBitmap, "dofBitmap");
        Intrinsics.checkNotNullParameter(item, "item");
        if (deviceW <= 0 || deviceH <= 0 || dofBitmap.isRecycled()) {
            return null;
        }
        if (item.getContentScale() == 0.0f) {
            throw new IllegalStateException(("contentScale=0 is invalid at renderToDevice widgetId=" + item.getWidgetId()).toString());
        }
        float contentViewWidth = item.getContentViewWidth() > 0 ? deviceW / item.getContentViewWidth() : 1.0f;
        Matrix matrix = new Matrix();
        matrix.postScale(item.getContentScale(), item.getContentScale());
        matrix.postTranslate(item.getContentTranslateX() * contentViewWidth, item.getContentTranslateY() * contentViewWidth);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(deviceW, deviceH, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        new Canvas(bitmapCreateBitmap).drawBitmap(dofBitmap, matrix, new Paint(2));
        return bitmapCreateBitmap;
    }
}
