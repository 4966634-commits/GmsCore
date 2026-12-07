package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import java.io.File;
import java.io.FileOutputStream;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.UInt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlin.text.UStringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JY\u0010\u0010\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0012\u0010\u0013JE\u0010\u0014\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0014\u0010\u0015J5\u0010\u0016\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J-\u0010\u0018\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u0018\u0010\u0019JI\u0010\u001b\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\f2\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\n\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ)\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ!\u0010!\u001a\u00020\f2\u0006\u0010 \u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b!\u0010\"J\u001f\u0010%\u001a\u00020\f2\u0006\u0010#\u001a\u00020\f2\u0006\u0010$\u001a\u00020\u0006H\u0002¢\u0006\u0004\b%\u0010&¨\u0006'"}, d2 = {"Lcom/oplus/aiunit/vision/fom;", "", "<init>", "()V", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "item", "", "bgColorArgb", "", "outputDirPath", "packRoot", "templateRootDirPath", "Landroid/graphics/Bitmap;", "background", "Ljava/io/File;", "targetFile", "c", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/graphics/Bitmap;Ljava/io/File;)Ljava/lang/String;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;)I", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;ILjava/lang/String;Ljava/lang/String;Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;", "j", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;ILjava/lang/String;Ljava/lang/String;)Landroid/graphics/Bitmap;", "g", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Ljava/lang/String;Ljava/lang/String;)Landroid/graphics/Bitmap;", "outBitmap", "k", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Landroid/graphics/Bitmap;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/io/File;)Ljava/lang/String;", "shadePath", "e", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Ljava/lang/String;Ljava/lang/String;)Ljava/io/File;", "shade", "f", "(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;", "bitmap", "baseColorArgb", CmcdData.STREAMING_FORMAT_HLS, "(Landroid/graphics/Bitmap;I)Landroid/graphics/Bitmap;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTemplateBgTintBaker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateBgTintBaker.kt\ncom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateBgTintBaker\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,199:1\n1#2:200\n*E\n"})
/* loaded from: classes2.dex */
public final class fom {

    @NotNull
    public static final fom a = new fom();

    public static /* synthetic */ Bitmap b(fom fomVar, TemplateImageItem templateImageItem, int i, String str, String str2, Bitmap bitmap, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = fomVar.i(templateImageItem);
        }
        return fomVar.a(templateImageItem, i, (i2 & 4) != 0 ? null : str, (i2 & 8) != 0 ? null : str2, (i2 & 16) != 0 ? null : bitmap);
    }

    public static /* synthetic */ String d(fom fomVar, TemplateImageItem templateImageItem, int i, String str, String str2, String str3, Bitmap bitmap, File file, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            str2 = null;
        }
        if ((i2 & 16) != 0) {
            str3 = null;
        }
        if ((i2 & 32) != 0) {
            bitmap = null;
        }
        if ((i2 & 64) != 0) {
            file = null;
        }
        return fomVar.c(templateImageItem, i, str, str2, str3, bitmap, file);
    }

    @Nullable
    public final Bitmap a(@NotNull TemplateImageItem item, int bgColorArgb, @Nullable String packRoot, @Nullable String templateRootDirPath, @Nullable Bitmap background) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.getBgShadeNotTint()) {
            Bitmap bitmapG = g(item, packRoot, templateRootDirPath);
            if (bitmapG == null) {
                return null;
            }
            Bitmap bitmapF = f(bitmapG, background);
            if (bitmapG != bitmapF && !bitmapG.isRecycled()) {
                bitmapG.recycle();
            }
            return bitmapF;
        }
        Bitmap bitmapJ = j(item, bgColorArgb, packRoot, templateRootDirPath);
        if (bitmapJ == null) {
            return null;
        }
        Bitmap bitmapF2 = f(bitmapJ, background);
        if (bitmapJ != bitmapF2 && !bitmapJ.isRecycled()) {
            bitmapJ.recycle();
        }
        return h(bitmapF2, bgColorArgb);
    }

    @Nullable
    public final String c(@NotNull TemplateImageItem item, int bgColorArgb, @Nullable String outputDirPath, @Nullable String packRoot, @Nullable String templateRootDirPath, @Nullable Bitmap background, @Nullable File targetFile) {
        Intrinsics.checkNotNullParameter(item, "item");
        Bitmap bitmapA = a(item, bgColorArgb, packRoot, templateRootDirPath, background);
        if (bitmapA == null) {
            return null;
        }
        return k(item, bitmapA, outputDirPath, packRoot, templateRootDirPath, targetFile);
    }

    public final File e(TemplateImageItem item, String shadePath, String outputDirPath) {
        StringBuilder sb = new StringBuilder();
        String widgetId = item.getWidgetId();
        if (widgetId == null) {
            widgetId = "";
        }
        sb.append(widgetId);
        sb.append("#");
        sb.append("#");
        sb.append(shadePath);
        String string = sb.toString();
        if (StringsKt.isBlank(string)) {
            string = "default_slot";
        }
        String strM6201toStringV7xB4Y4 = UStringsKt.m6201toStringV7xB4Y4(UInt.m4984constructorimpl(string.hashCode()), 16);
        if (outputDirPath != null) {
            if (StringsKt.isBlank(outputDirPath)) {
                outputDirPath = null;
            }
            if (outputDirPath != null) {
                File file = new File(outputDirPath);
                file.mkdirs();
                return new File(file, "template_bg_" + strM6201toStringV7xB4Y4 + ".png");
            }
        }
        throw new IllegalStateException("outputDirPath required for default bake path");
    }

    public final Bitmap f(Bitmap shade, Bitmap background) {
        if (background != null && !background.isRecycled()) {
            int width = background.getWidth();
            int height = background.getHeight();
            if (width > 0 && height > 0) {
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
                Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
                Canvas canvas = new Canvas(bitmapCreateBitmap);
                Rect rect = new Rect(0, 0, width, height);
                Paint paint = new Paint(1);
                paint.setFilterBitmap(true);
                canvas.drawBitmap(shade, (Rect) null, rect, paint);
                canvas.drawBitmap(background, (Rect) null, rect, paint);
                return bitmapCreateBitmap;
            }
        }
        return shade;
    }

    public final Bitmap g(TemplateImageItem item, String packRoot, String templateRootDirPath) {
        Object objM4889constructorimpl;
        String strI = m3n.a.i(item, packRoot, templateRootDirPath);
        if (strI == null) {
            return null;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(BitmapFactory.decodeFile(strI));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        return (Bitmap) (Result.m4895isFailureimpl(objM4889constructorimpl) ? null : objM4889constructorimpl);
    }

    public final Bitmap h(Bitmap bitmap, int baseColorArgb) {
        int i = (-16777216) | baseColorArgb;
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        if (width <= 0 || height <= 0) {
            return bitmap;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.drawColor(i);
        Paint paint = new Paint(1);
        paint.setFilterBitmap(true);
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
        if (bitmap != bitmapCreateBitmap && !bitmap.isRecycled()) {
            bitmap.recycle();
        }
        return bitmapCreateBitmap;
    }

    public final int i(@NotNull TemplateImageItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        otm otmVar = otm.a;
        Integer numC = otmVar.c(item.getMatchedColors().getPrimaryColor());
        return numC != null ? numC.intValue() : otmVar.b();
    }

    public final Bitmap j(TemplateImageItem item, int bgColorArgb, String packRoot, String templateRootDirPath) {
        Bitmap bitmapG = g(item, packRoot, templateRootDirPath);
        if (bitmapG == null) {
            return null;
        }
        Bitmap bitmapQ = in1.Q(bitmapG, bgColorArgb);
        if (bitmapQ == null) {
            if (!bitmapG.isRecycled()) {
                bitmapG.recycle();
            }
            return null;
        }
        if (bitmapQ != bitmapG && !bitmapG.isRecycled()) {
            bitmapG.recycle();
        }
        return bitmapQ;
    }

    public final String k(TemplateImageItem item, Bitmap outBitmap, String outputDirPath, String packRoot, String templateRootDirPath, File targetFile) {
        Object objM4889constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            String strI = m3n.a.i(item, packRoot, templateRootDirPath);
            if (targetFile == null) {
                if (strI == null) {
                    strI = "";
                }
                targetFile = e(item, strI, outputDirPath);
            }
            File parentFile = targetFile.getParentFile();
            if (parentFile != null) {
                parentFile.mkdirs();
            }
            FileOutputStream fileOutputStream = new FileOutputStream(targetFile);
            try {
                outBitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
                CloseableKt.closeFinally(fileOutputStream, null);
                if (!outBitmap.isRecycled()) {
                    outBitmap.recycle();
                }
                hnp.d("TemplateBgTintBaker", "bake ok path=" + targetFile.getAbsolutePath());
                objM4889constructorimpl = Result.m4889constructorimpl(targetFile.getAbsolutePath());
            } finally {
            }
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        return (String) (Result.m4895isFailureimpl(objM4889constructorimpl) ? null : objM4889constructorimpl);
    }
}
