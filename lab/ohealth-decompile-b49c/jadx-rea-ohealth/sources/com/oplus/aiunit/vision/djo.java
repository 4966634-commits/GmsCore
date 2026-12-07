package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.net.Uri;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watchface.business.creation.category.template.editor.video.session.VideoEditSessionHelper;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import java.io.File;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\n\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\f\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0017\u0010\u0015J\u001f\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/oplus/aiunit/vision/djo;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "item", "Lcom/oplus/aiunit/vision/nsh;", "fileStore", "e", "(Landroid/content/Context;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Lcom/oplus/aiunit/vision/nsh;)Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "j", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Lcom/oplus/aiunit/vision/nsh;)Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "Landroid/graphics/Bitmap;", CmcdData.OBJECT_TYPE_MANIFEST, "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;)Landroid/graphics/Bitmap;", "ring", "", "colorArgb", "n", "(Landroid/graphics/Bitmap;I)Landroid/graphics/Bitmap;", "mask", CmcdData.STREAMING_FORMAT_HLS, "person", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nVideoStrokePlaceholderBitmapUseCase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VideoStrokePlaceholderBitmapUseCase.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/video/usecase/VideoStrokePlaceholderBitmapUseCase\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,198:1\n1#2:199\n*E\n"})
/* loaded from: classes2.dex */
public final class djo {

    @NotNull
    public static final djo a = new djo();

    public static final Unit f(Bitmap bitmap, File out) throws Throwable {
        Intrinsics.checkNotNullParameter(out, "out");
        in1.L(bitmap, out.getAbsolutePath());
        return Unit.INSTANCE;
    }

    public static final Unit g(Bitmap bitmap, File out) throws Throwable {
        Intrinsics.checkNotNullParameter(out, "out");
        in1.L(bitmap, out.getAbsolutePath());
        return Unit.INSTANCE;
    }

    public static final Unit k(Bitmap bitmap, File out) throws Throwable {
        Intrinsics.checkNotNullParameter(out, "out");
        in1.L(bitmap, out.getAbsolutePath());
        return Unit.INSTANCE;
    }

    public static final Unit l(Bitmap bitmap, File out) throws Throwable {
        Intrinsics.checkNotNullParameter(out, "out");
        in1.L(bitmap, out.getAbsolutePath());
        return Unit.INSTANCE;
    }

    @Nullable
    public final TemplateImageItem e(@NotNull Context context, @NotNull TemplateImageItem item, @NotNull nsh fileStore) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(fileStore, "fileStore");
        String strK = e3n.k(item);
        if (strK == null) {
            yr6.a.c("VideoStrokePlaceholderBmp", "apply missing stroke mask widgetId=" + item.getWidgetId());
            return null;
        }
        Uri uriFromFile = (StringsKt.startsWith$default(strK, "content:", false, 2, (Object) null) || StringsKt.startsWith$default(strK, "file:", false, 2, (Object) null)) ? Uri.parse(strK) : Uri.fromFile(new File(strK));
        VideoEditSessionHelper videoEditSessionHelper = VideoEditSessionHelper.a;
        Intrinsics.checkNotNull(uriFromFile);
        Bitmap bitmapG = videoEditSessionHelper.g(context, uriFromFile);
        if (bitmapG == null) {
            yr6.a.c("VideoStrokePlaceholderBmp", "apply extract mask frame failed widgetId=" + item.getWidgetId());
            return null;
        }
        try {
            final Bitmap bitmapH = h(bitmapG, item.getStrokeParams().getColor());
            String absolutePath = osh.b(fileStore, "stroke_cover.png", new Function1() { // from class: com.oplus.aiunit.vision.bjo
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return djo.f(bitmapH, (File) obj);
                }
            }).getAbsolutePath();
            Bitmap bitmapM = m(item);
            if (bitmapM == null) {
                yr6.a.d("VideoStrokePlaceholderBmp", "apply ring only widgetId=" + item.getWidgetId() + " path=" + absolutePath);
                if (!bitmapH.isRecycled()) {
                    bitmapH.recycle();
                }
                return TemplateImageItem.copy$default(item, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, absolutePath, null, null, null, -1, -1610612737, 2, null);
            }
            final Bitmap bitmapI = i(bitmapM, bitmapH);
            if (!bitmapH.isRecycled()) {
                bitmapH.recycle();
            }
            String absolutePath2 = osh.b(fileStore, "template_matting_outline.png", new Function1() { // from class: com.oplus.aiunit.vision.cjo
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return djo.g(bitmapI, (File) obj);
                }
            }).getAbsolutePath();
            yr6.a.d("VideoStrokePlaceholderBmp", "apply ring+borderDof widgetId=" + item.getWidgetId() + " ring=" + absolutePath + " outline=" + absolutePath2);
            Bitmap dofBitmap = item.getDofBitmap();
            return TemplateImageItem.copy$default(item, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, dofBitmap == null ? bitmapM : dofBitmap, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, absolutePath2, absolutePath, null, bitmapI, null, -1, -1610645505, 2, null);
        } finally {
            if (!bitmapG.isRecycled()) {
                bitmapG.recycle();
            }
        }
    }

    public final Bitmap h(Bitmap mask, int colorArgb) {
        int width = mask.getWidth();
        int height = mask.getHeight();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        int i = width * height;
        int[] iArr = new int[i];
        mask.getPixels(iArr, 0, width, 0, 0, width, height);
        int i2 = 16777215 & colorArgb;
        int iAlpha = Color.alpha(colorArgb);
        for (int i3 = 0; i3 < i; i3++) {
            int i4 = iArr[i3];
            iArr[i3] = (((((Math.max((i4 >>> 16) & 255, Math.max((i4 >>> 8) & 255, i4 & 255)) * ((i4 >>> 24) & 255)) / 255) * iAlpha) / 255) << 24) | i2;
        }
        bitmapCreateBitmap.setPixels(iArr, 0, width, 0, 0, width, height);
        return bitmapCreateBitmap;
    }

    public final Bitmap i(Bitmap person, Bitmap ring) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(person.getWidth(), person.getHeight(), Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint(3);
        canvas.drawBitmap(person, 0.0f, 0.0f, paint);
        if (ring.getWidth() == person.getWidth() && ring.getHeight() == person.getHeight()) {
            canvas.drawBitmap(ring, 0.0f, 0.0f, paint);
            return bitmapCreateBitmap;
        }
        canvas.drawBitmap(ring, (Rect) null, new Rect(0, 0, person.getWidth(), person.getHeight()), paint);
        return bitmapCreateBitmap;
    }

    @Nullable
    public final TemplateImageItem j(@NotNull TemplateImageItem item, @NotNull nsh fileStore) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(fileStore, "fileStore");
        String strokeCoverImagePath = item.getStrokeCoverImagePath();
        if (strokeCoverImagePath != null) {
            if (StringsKt.isBlank(strokeCoverImagePath) || !new File(strokeCoverImagePath).isFile()) {
                strokeCoverImagePath = null;
            }
            if (strokeCoverImagePath != null) {
                Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(strokeCoverImagePath);
                if (bitmapDecodeFile == null) {
                    yr6.a.c("VideoStrokePlaceholderBmp", "recolor decode ring failed path=" + strokeCoverImagePath);
                    return null;
                }
                try {
                    final Bitmap bitmapN = n(bitmapDecodeFile, item.getStrokeParams().getColor());
                    String absolutePath = osh.b(fileStore, "stroke_cover.png", new Function1() { // from class: com.oplus.aiunit.vision.zio
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return djo.k(bitmapN, (File) obj);
                        }
                    }).getAbsolutePath();
                    Bitmap bitmapM = m(item);
                    if (bitmapM == null) {
                        if (!bitmapN.isRecycled()) {
                            bitmapN.recycle();
                        }
                        yr6.a.d("VideoStrokePlaceholderBmp", "recolor ring only widgetId=" + item.getWidgetId() + " path=" + absolutePath);
                        return TemplateImageItem.copy$default(item, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, absolutePath, null, null, null, -1, -1073741825, 3, null);
                    }
                    final Bitmap bitmapI = i(bitmapM, bitmapN);
                    if (!bitmapN.isRecycled()) {
                        bitmapN.recycle();
                    }
                    String absolutePath2 = osh.b(fileStore, "template_matting_outline.png", new Function1() { // from class: com.oplus.aiunit.vision.ajo
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return djo.l(bitmapI, (File) obj);
                        }
                    }).getAbsolutePath();
                    yr6.a.d("VideoStrokePlaceholderBmp", "recolor ring+borderDof widgetId=" + item.getWidgetId() + " path=" + absolutePath);
                    Bitmap dofBitmap = item.getDofBitmap();
                    return TemplateImageItem.copy$default(item, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, dofBitmap == null ? bitmapM : dofBitmap, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, absolutePath2, absolutePath, null, bitmapI, null, -1, -1610645505, 2, null);
                } finally {
                    if (!bitmapDecodeFile.isRecycled()) {
                        bitmapDecodeFile.recycle();
                    }
                }
            }
        }
        yr6.a.c("VideoStrokePlaceholderBmp", "recolor missing ring widgetId=" + item.getWidgetId());
        return null;
    }

    public final Bitmap m(TemplateImageItem item) {
        Bitmap bitmapB;
        Bitmap dofBitmap = item.getDofBitmap();
        if (dofBitmap != null) {
            if (dofBitmap.isRecycled() || dofBitmap.getWidth() <= 0 || dofBitmap.getHeight() <= 0) {
                dofBitmap = null;
            }
            if (dofBitmap != null) {
                return dofBitmap;
            }
        }
        String dofBitmapPath = item.getDofBitmapPath();
        if (dofBitmapPath != null) {
            if (StringsKt.isBlank(dofBitmapPath)) {
                dofBitmapPath = null;
            }
            if (dofBitmapPath != null && (bitmapB = ln1.b(dofBitmapPath)) != null && !bitmapB.isRecycled() && bitmapB.getWidth() > 0 && bitmapB.getHeight() > 0) {
                return bitmapB;
            }
        }
        return null;
    }

    public final Bitmap n(Bitmap ring, int colorArgb) {
        int width = ring.getWidth();
        int height = ring.getHeight();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        int i = width * height;
        int[] iArr = new int[i];
        ring.getPixels(iArr, 0, width, 0, 0, width, height);
        int i2 = 16777215 & colorArgb;
        int iAlpha = Color.alpha(colorArgb);
        for (int i3 = 0; i3 < i; i3++) {
            iArr[i3] = (((((iArr[i3] >>> 24) & 255) * iAlpha) / 255) << 24) | i2;
        }
        bitmapCreateBitmap.setPixels(iArr, 0, width, 0, 0, width, height);
        return bitmapCreateBitmap;
    }
}
