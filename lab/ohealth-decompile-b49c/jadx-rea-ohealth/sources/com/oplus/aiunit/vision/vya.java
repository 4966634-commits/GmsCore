package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.UInt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlin.text.UStringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\f\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u000f\u0010\u0010JW\u0010\u001b\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0012\u001a\u00020\u00112\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00132\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00062\b\b\u0002\u0010\u0018\u001a\u00020\u00042\b\b\u0002\u0010\u0019\u001a\u00020\u00062\b\b\u0002\u0010\u001a\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u001b\u0010\u001cJ+\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010\u001e\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u001f\u0010 J%\u0010$\u001a\u00020#2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010\"\u001a\u00020\u0006H\u0000¢\u0006\u0004\b$\u0010%J?\u0010)\u001a\u00020(2\u0006\u0010'\u001a\u00020&2\u0006\u0010\u0012\u001a\u00020\u00112\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00132\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0006H\u0002¢\u0006\u0004\b)\u0010*JE\u0010.\u001a\u00020-2\u0006\u0010'\u001a\u00020&2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00062\u0006\u0010,\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u0004H\u0002¢\u0006\u0004\b.\u0010/JE\u00100\u001a\u00020-2\u0006\u0010'\u001a\u00020&2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00062\u0006\u0010,\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u0004H\u0002¢\u0006\u0004\b0\u0010/J\u001d\u00101\u001a\u00020#2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0002¢\u0006\u0004\b1\u00102J\u001d\u00103\u001a\u00020\u00142\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0002¢\u0006\u0004\b3\u00104J\u0017\u00106\u001a\u0002052\u0006\u0010\u001a\u001a\u00020\u0004H\u0002¢\u0006\u0004\b6\u00107J\u0017\u00108\u001a\u00020(2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b8\u00109J-\u0010=\u001a\u0004\u0018\u00010:2\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010;\u001a\u0004\u0018\u00010:2\b\u0010<\u001a\u0004\u0018\u00010:H\u0002¢\u0006\u0004\b=\u0010>¨\u0006?"}, d2 = {"Lcom/oplus/aiunit/vision/vya;", "", "<init>", "()V", "", "bitmapWidth", "", "strokeWidthParam", "n", "(IF)F", "strokeWidthPx", "strokeOffsetParam", CmcdData.OBJECT_TYPE_MANIFEST, "(FF)F", "style", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(I)I", "Landroid/graphics/Bitmap;", "bitmap", "", "Landroid/graphics/PointF;", "maskPoints", "strokeColor", "strokeWidth", "renderStyle", "strokeOffsetPx", "capStyle", CmcdData.STREAMING_FORMAT_HLS, "(Landroid/graphics/Bitmap;Ljava/util/List;IFIFI)Landroid/graphics/Bitmap;", "points", TypedValues.CycleType.S_WAVE_OFFSET, "j", "(Ljava/util/List;F)Ljava/util/List;", "offsetPoints", "spikeDepth", "Landroid/graphics/Path;", "c", "(Ljava/util/List;F)Landroid/graphics/Path;", "Landroid/graphics/Canvas;", "canvas", "", "g", "(Landroid/graphics/Canvas;Landroid/graphics/Bitmap;Ljava/util/List;IF)Z", "contour", "outwardOffset", "", "e", "(Landroid/graphics/Canvas;Ljava/util/List;IFFI)V", "f", "b", "(Ljava/util/List;)Landroid/graphics/Path;", "d", "(Ljava/util/List;)Landroid/graphics/PointF;", "Landroid/graphics/Paint$Cap;", CmcdData.STREAM_TYPE_LIVE, "(I)Landroid/graphics/Paint$Cap;", "o", "(Landroid/graphics/Bitmap;)Z", "", "outputDirPath", "widgetId", "k", "(Landroid/graphics/Bitmap;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLocalStaticStrokeRenderer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LocalStaticStrokeRenderer.kt\ncom/heytap/health/watchface/business/creation/category/template/fragment/image/stroke/LocalStaticStrokeRenderer\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,362:1\n1#2:363\n1869#3,2:364\n1761#3,3:366\n*S KotlinDebug\n*F\n+ 1 LocalStaticStrokeRenderer.kt\ncom/heytap/health/watchface/business/creation/category/template/fragment/image/stroke/LocalStaticStrokeRenderer\n*L\n314#1:364,2\n338#1:366,3\n*E\n"})
/* loaded from: classes2.dex */
public final class vya {

    @NotNull
    public static final vya a = new vya();

    public final Path b(List<? extends PointF> points) {
        Path path = new Path();
        if (points.isEmpty()) {
            return path;
        }
        path.moveTo(points.get(0).x, points.get(0).y);
        int size = points.size();
        for (int i = 1; i < size; i++) {
            path.lineTo(points.get(i).x, points.get(i).y);
        }
        path.close();
        return path;
    }

    @NotNull
    public final Path c(@NotNull List<? extends PointF> offsetPoints, float spikeDepth) {
        Intrinsics.checkNotNullParameter(offsetPoints, "offsetPoints");
        Path path = new Path();
        int size = offsetPoints.size();
        if (size < 2) {
            return path;
        }
        PointF pointFD = d(offsetPoints);
        int i = 0;
        while (i < size) {
            PointF pointF = offsetPoints.get(((i - 1) + size) % size);
            PointF pointF2 = offsetPoints.get(i);
            int i2 = i + 1;
            PointF pointF3 = offsetPoints.get(i2 % size);
            float f = pointF2.y;
            float f2 = (-(f - pointF.y)) + (-(pointF3.y - f));
            float f3 = pointF2.x;
            float f4 = (f3 - pointF.x) + (pointF3.x - f3);
            float fCoerceAtLeast = RangesKt.coerceAtLeast((float) Math.hypot(f2, f4), 0.001f);
            float f5 = f2 / fCoerceAtLeast;
            float f6 = f4 / fCoerceAtLeast;
            float f7 = pointF2.x;
            float f8 = f7 - pointFD.x;
            float f9 = pointF2.y;
            if ((f8 * f5) + ((f9 - pointFD.y) * f6) < 0.0f) {
                f5 = -f5;
                f6 = -f6;
            }
            float f10 = i % 2 == 0 ? 1.0f : -1.0f;
            float f11 = f7 + (f5 * spikeDepth * f10);
            float f12 = f9 + (f6 * spikeDepth * f10);
            if (i == 0) {
                path.moveTo(f11, f12);
            } else {
                path.lineTo(f11, f12);
            }
            i = i2;
        }
        path.close();
        return path;
    }

    public final PointF d(List<? extends PointF> points) {
        float f = 0.0f;
        float f2 = 0.0f;
        for (PointF pointF : points) {
            f += pointF.x;
            f2 += pointF.y;
        }
        float fMax = Math.max(points.size(), 1);
        return new PointF(f / fMax, f2 / fMax);
    }

    public final void e(Canvas canvas, List<? extends PointF> contour, int strokeColor, float strokeWidth, float outwardOffset, int capStyle) {
        Path pathB = b(j(contour, outwardOffset));
        float fCoerceAtLeast = RangesKt.coerceAtLeast(2.4f * strokeWidth, 10.0f);
        float fCoerceAtLeast2 = RangesKt.coerceAtLeast(3.2f * strokeWidth, 14.0f);
        Paint paint = new Paint(1);
        paint.setColor(strokeColor);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(strokeWidth);
        paint.setStrokeCap(a.l(capStyle));
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setPathEffect(new DashPathEffect(new float[]{fCoerceAtLeast, fCoerceAtLeast2}, 0.0f));
        Unit unit = Unit.INSTANCE;
        canvas.drawPath(pathB, paint);
    }

    public final void f(Canvas canvas, List<? extends PointF> contour, int strokeColor, float strokeWidth, float outwardOffset, int capStyle) {
        Path pathC = c(j(contour, outwardOffset), RangesKt.coerceIn(0.55f * strokeWidth, 2.0f, 1.2f * strokeWidth));
        Paint paint = new Paint(1);
        paint.setColor(strokeColor);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(RangesKt.coerceAtLeast(strokeWidth, 2.0f));
        paint.setStrokeCap(a.l(capStyle));
        paint.setStrokeJoin(Paint.Join.MITER);
        paint.setStrokeMiter(2.5f);
        Unit unit = Unit.INSTANCE;
        canvas.drawPath(pathC, paint);
    }

    public final boolean g(Canvas canvas, Bitmap bitmap, List<? extends PointF> maskPoints, int strokeColor, float strokeWidth) {
        boolean zO = o(bitmap);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        Canvas canvas2 = new Canvas(bitmapCreateBitmap);
        if (zO) {
            Paint paint = new Paint(1);
            paint.setColorFilter(new PorterDuffColorFilter(strokeColor, PorterDuff.Mode.SRC_IN));
            canvas2.drawBitmap(bitmap, 0.0f, 0.0f, paint);
        } else {
            List<? extends PointF> list = maskPoints;
            if (list == null || list.isEmpty()) {
                hnp.g("strokePreview", "drawSolidDilationStroke no alpha and no mask points");
                bitmapCreateBitmap.recycle();
                return false;
            }
            Path pathB = b(maskPoints);
            Paint paint2 = new Paint(1);
            paint2.setColor(strokeColor);
            paint2.setStyle(Paint.Style.FILL);
            Unit unit = Unit.INSTANCE;
            canvas2.drawPath(pathB, paint2);
        }
        Paint paint3 = new Paint(3);
        for (int i = 0; i < 36; i++) {
            double d = ((i * 3.141592653589793d) * 2.0d) / 36;
            canvas.drawBitmap(bitmapCreateBitmap, ((float) Math.cos(d)) * strokeWidth, ((float) Math.sin(d)) * strokeWidth, paint3);
        }
        bitmapCreateBitmap.recycle();
        return true;
    }

    @Nullable
    public final Bitmap h(@NotNull Bitmap bitmap, @Nullable List<? extends PointF> maskPoints, int strokeColor, float strokeWidth, int renderStyle, float strokeOffsetPx, int capStyle) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        if (bitmap.isRecycled() || bitmap.getWidth() <= 0 || bitmap.getHeight() <= 0) {
            return null;
        }
        int i = i(renderStyle);
        hnp.a("strokePreview", "drawStrokeOnBitmap size=" + bitmap.getWidth() + "x" + bitmap.getHeight() + " style=" + i + " strokeWidth=" + strokeWidth + " color=#" + UStringsKt.m6201toStringV7xB4Y4(UInt.m4984constructorimpl(strokeColor), 16));
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        if (maskPoints == null || maskPoints.size() < 3) {
            maskPoints = null;
        }
        boolean z = i == 2 || i == 3;
        if (!z || maskPoints == null) {
            List<? extends PointF> list = maskPoints;
            if (z && list == null) {
                hnp.a("strokePreview", "drawStrokeOnBitmap style=" + i + " no contour, fallback solid");
            }
            if (!g(canvas, bitmap, list, strokeColor, strokeWidth)) {
                bitmapCreateBitmap.recycle();
                return null;
            }
        } else {
            float f = (0.5f * strokeWidth) + strokeOffsetPx;
            if (i == 2) {
                e(canvas, maskPoints, strokeColor, strokeWidth, f, capStyle);
            } else if (i == 3) {
                f(canvas, maskPoints, strokeColor, strokeWidth, f, capStyle);
            } else if (!g(canvas, bitmap, maskPoints, strokeColor, strokeWidth)) {
                bitmapCreateBitmap.recycle();
                return null;
            }
        }
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
        return bitmapCreateBitmap;
    }

    public final int i(int style) {
        switch (style) {
            case 1:
            case 2:
            case 3:
                return style;
            case 4:
                return 1;
            case 5:
                return 2;
            case 6:
                return 3;
            default:
                return 1;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public final List<PointF> j(@NotNull List<? extends PointF> points, float offset) {
        Intrinsics.checkNotNullParameter(points, "points");
        int size = points.size();
        if (size < 3 || offset <= 0.0f) {
            return points;
        }
        PointF pointFD = d(points);
        ArrayList arrayList = new ArrayList(size);
        int i = 0;
        while (i < size) {
            PointF pointF = (PointF) points.get(((i - 1) + size) % size);
            PointF pointF2 = (PointF) points.get(i);
            i++;
            PointF pointF3 = (PointF) points.get(i % size);
            float f = pointF2.y;
            float f2 = (-(f - pointF.y)) + (-(pointF3.y - f));
            float f3 = pointF2.x;
            float f4 = (f3 - pointF.x) + (pointF3.x - f3);
            float fCoerceAtLeast = RangesKt.coerceAtLeast((float) Math.hypot(f2, f4), 0.001f);
            float f5 = f2 / fCoerceAtLeast;
            float f6 = f4 / fCoerceAtLeast;
            if (((pointF2.x - pointFD.x) * f5) + ((pointF2.y - pointFD.y) * f6) < 0.0f) {
                f5 = -f5;
                f6 = -f6;
            }
            arrayList.add(new PointF(pointF2.x + (f5 * offset), pointF2.y + (f6 * offset)));
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0070  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String k(Bitmap bitmap, String outputDirPath, String widgetId) {
        Object objM4889constructorimpl;
        String absolutePath;
        Object obj = null;
        try {
            Result.Companion companion = Result.INSTANCE;
            if (outputDirPath == null) {
                absolutePath = null;
                objM4889constructorimpl = Result.m4889constructorimpl(absolutePath);
            } else {
                if (StringsKt.isBlank(outputDirPath)) {
                    outputDirPath = null;
                }
                if (outputDirPath != null) {
                    File file = new File(outputDirPath);
                    if (!file.exists()) {
                        file.mkdirs();
                    }
                    if (widgetId == null) {
                        widgetId = "";
                    }
                    if (StringsKt.isBlank(widgetId)) {
                        widgetId = "slot";
                    }
                    File file2 = new File(file, "template_stroke_border_" + UStringsKt.m6201toStringV7xB4Y4(UInt.m4984constructorimpl(widgetId.hashCode()), 16) + ".png");
                    FileOutputStream fileOutputStream = new FileOutputStream(file2);
                    try {
                        bitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
                        CloseableKt.closeFinally(fileOutputStream, null);
                        absolutePath = file2.getAbsolutePath();
                    } finally {
                    }
                }
                objM4889constructorimpl = Result.m4889constructorimpl(absolutePath);
            }
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl == null) {
            obj = objM4889constructorimpl;
        } else {
            hnp.g("strokePreview", "persistBorderBitmap failed: " + thM4892exceptionOrNullimpl.getMessage());
        }
        return (String) obj;
    }

    public final Paint.Cap l(int capStyle) {
        return capStyle != 0 ? capStyle != 2 ? Paint.Cap.ROUND : Paint.Cap.SQUARE : Paint.Cap.BUTT;
    }

    public final float m(float strokeWidthPx, float strokeOffsetParam) {
        if (strokeOffsetParam <= 0.0f) {
            return 0.0f;
        }
        return strokeWidthPx * RangesKt.coerceIn(strokeOffsetParam / 30.0f, 0.0f, 2.0f) * 0.5f;
    }

    public final float n(int bitmapWidth, float strokeWidthParam) {
        return RangesKt.coerceAtLeast(bitmapWidth * 0.015f, 12.0f) * RangesKt.coerceIn(strokeWidthParam / 30.0f, 0.2f, 3.3333333f);
    }

    public final boolean o(Bitmap bitmap) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        if (width > 0 && height > 0) {
            Pair pair = TuplesKt.to(0, 0);
            Pair pair2 = TuplesKt.to(Integer.valueOf(width / 10), Integer.valueOf(height / 10));
            Pair pair3 = TuplesKt.to(Integer.valueOf(width / 2), Integer.valueOf(height / 2));
            int i = width - 1;
            int i2 = height - 1;
            List<Pair> listListOf = CollectionsKt.listOf((Object[]) new Pair[]{pair, pair2, pair3, TuplesKt.to(Integer.valueOf(i), Integer.valueOf(i2))});
            if ((listListOf instanceof Collection) && listListOf.isEmpty()) {
                return false;
            }
            for (Pair pair4 : listListOf) {
                if (Color.alpha(bitmap.getPixel(RangesKt.coerceIn(((Number) pair4.component1()).intValue(), 0, i), RangesKt.coerceIn(((Number) pair4.component2()).intValue(), 0, i2))) < 255) {
                    return true;
                }
            }
        }
        return false;
    }
}
