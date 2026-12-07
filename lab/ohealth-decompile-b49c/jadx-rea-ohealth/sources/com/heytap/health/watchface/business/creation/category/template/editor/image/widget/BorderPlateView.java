package com.heytap.health.watchface.business.creation.category.template.editor.image.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import androidx.compose.material.OutlinedTextFieldKt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 R2\u00020\u0001:\u0001%B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J?\u0010\u0012\u001a\u00020\u00112\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\u0011¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ/\u0010\u001f\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010#\u001a\u00020\u00112\u0006\u0010\"\u001a\u00020!H\u0014¢\u0006\u0004\b#\u0010$J#\u0010%\u001a\u00020\u000e*\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u000eH\u0002¢\u0006\u0004\b%\u0010&JU\u0010.\u001a\u00020\u00112\u0006\u0010\"\u001a\u00020!2\u0006\u0010'\u001a\u00020\u000b2\b\u0010(\u001a\u0004\u0018\u00010\u000b2\u0006\u0010)\u001a\u00020\t2\u0006\u0010*\u001a\u00020\u00162\u0006\u0010+\u001a\u00020\u000e2\u0006\u0010,\u001a\u00020\u000e2\n\b\u0002\u0010-\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b.\u0010/J'\u00100\u001a\u00020\u00112\u0006\u0010(\u001a\u00020\u000b2\u0006\u0010+\u001a\u00020\u000e2\u0006\u0010,\u001a\u00020\u000eH\u0002¢\u0006\u0004\b0\u00101J'\u00102\u001a\u00020\u00112\u0006\u0010(\u001a\u00020\u000b2\u0006\u0010+\u001a\u00020\u000e2\u0006\u0010,\u001a\u00020\u000eH\u0002¢\u0006\u0004\b2\u00101J\u000f\u00104\u001a\u000203H\u0002¢\u0006\u0004\b4\u00105J\u0013\u00106\u001a\u000203*\u00020\u000bH\u0002¢\u0006\u0004\b6\u00107R\u001c\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00108R\u0018\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00109R\u0018\u0010\r\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u00109R\u0016\u0010\u000f\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u0016\u0010\u0010\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010<R\u0014\u0010A\u001a\u00020>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R\u0014\u0010C\u001a\u00020>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010@R\u0014\u0010E\u001a\u00020>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010@R\u0014\u0010I\u001a\u00020F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010HR\u0014\u0010K\u001a\u00020F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010HR\u0014\u0010O\u001a\u00020L8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010NR\u0014\u0010Q\u001a\u00020L8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010N¨\u0006S"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/editor/image/widget/BorderPlateView;", "Landroid/view/View;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "items", "Landroid/graphics/Bitmap;", "punchMask", OutlinedTextFieldKt.BorderId, "", "deviceW", "deviceH", "", "d", "(Ljava/util/List;Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;II)V", "e", "()V", "", "x", "y", "", CmcdData.STREAMING_FORMAT_HLS, "(FF)Ljava/lang/String;", "w", "oldw", "oldh", "onSizeChanged", "(IIII)V", "Landroid/graphics/Canvas;", "canvas", "onDraw", "(Landroid/graphics/Canvas;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/graphics/Bitmap;II)I", "image", "mask", "item", "kx", "viewW", "viewH", "overlay", "f", "(Landroid/graphics/Canvas;Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;FIILandroid/graphics/Bitmap;)V", "c", "(Landroid/graphics/Bitmap;II)V", "b", "", "j", "()Z", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Landroid/graphics/Bitmap;)Z", "Ljava/util/List;", "Landroid/graphics/Bitmap;", "k", CmcdData.STREAM_TYPE_LIVE, "I", CmcdData.OBJECT_TYPE_MANIFEST, "Landroid/graphics/Paint;", "n", "Landroid/graphics/Paint;", "bitmapPaint", "o", "dstInPaint", TtmlNode.TAG_P, "dstOutPaint", "Landroid/graphics/Matrix;", "q", "Landroid/graphics/Matrix;", "contentMatrix", "r", "maskMatrix", "Landroid/graphics/RectF;", CmcdData.STREAMING_FORMAT_SS, "Landroid/graphics/RectF;", "srcRect", "t", "dstRect", "u", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBorderPlateView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BorderPlateView.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/image/widget/BorderPlateView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Bitmap.kt\nandroidx/core/graphics/BitmapKt\n+ 4 Color.kt\nandroidx/core/graphics/ColorKt\n*L\n1#1,280:1\n1#2:281\n90#3,6:282\n470#4:288\n*S KotlinDebug\n*F\n+ 1 BorderPlateView.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/image/widget/BorderPlateView\n*L\n148#1:282,6\n149#1:288\n*E\n"})
/* loaded from: classes2.dex */
public final class BorderPlateView extends View {
    public static final int v = 8;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public List<TemplateImageItem> items;

    /* renamed from: j, reason: from kotlin metadata */
    @Nullable
    public Bitmap punchMask;

    /* renamed from: k, reason: from kotlin metadata */
    @Nullable
    public Bitmap border;

    /* renamed from: l, reason: from kotlin metadata */
    public int deviceW;

    /* renamed from: m, reason: from kotlin metadata */
    public int deviceH;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final Paint bitmapPaint;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final Paint dstInPaint;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final Paint dstOutPaint;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final Matrix contentMatrix;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final Matrix maskMatrix;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public final RectF srcRect;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public final RectF dstRect;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public BorderPlateView(@NotNull Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static /* synthetic */ void g(BorderPlateView borderPlateView, Canvas canvas, Bitmap bitmap, Bitmap bitmap2, TemplateImageItem templateImageItem, float f, int i, int i2, Bitmap bitmap3, int i3, Object obj) {
        borderPlateView.f(canvas, bitmap, bitmap2, templateImageItem, f, i, i2, (i3 & 128) != 0 ? null : bitmap3);
    }

    public final int a(Bitmap bitmap, int i, int i2) {
        if (bitmap.getConfig() == Bitmap.Config.HARDWARE && (bitmap = bitmap.copy(Bitmap.Config.ARGB_8888, false)) == null) {
            return 0;
        }
        return bitmap.getPixel(i, i2) >>> 24;
    }

    public final void b(Bitmap mask, int viewW, int viewH) {
        this.srcRect.set(0.0f, 0.0f, mask.getWidth(), mask.getHeight());
        this.dstRect.set(0.0f, 0.0f, viewW, viewH);
        this.maskMatrix.setRectToRect(this.srcRect, this.dstRect, Matrix.ScaleToFit.CENTER);
    }

    public final void c(Bitmap mask, int viewW, int viewH) {
        this.srcRect.set(0.0f, 0.0f, mask.getWidth(), mask.getHeight());
        this.dstRect.set(0.0f, 0.0f, viewW, viewH);
        this.maskMatrix.setRectToRect(this.srcRect, this.dstRect, Matrix.ScaleToFit.FILL);
    }

    public final void d(@NotNull List<TemplateImageItem> items, @Nullable Bitmap punchMask, @Nullable Bitmap border, int deviceW, int deviceH) {
        Intrinsics.checkNotNullParameter(items, "items");
        this.items = items;
        if (punchMask == null || !i(punchMask)) {
            punchMask = null;
        }
        this.punchMask = punchMask;
        if (border == null || !i(border)) {
            border = null;
        }
        this.border = border;
        this.deviceW = deviceW;
        this.deviceH = deviceH;
        setVisibility(j() ? 0 : 8);
        invalidate();
    }

    public final void e() {
        this.items = CollectionsKt.emptyList();
        this.punchMask = null;
        this.border = null;
        this.deviceW = 0;
        this.deviceH = 0;
        setVisibility(8);
        invalidate();
    }

    public final void f(Canvas canvas, Bitmap image, Bitmap mask, TemplateImageItem item, float kx, int viewW, int viewH, Bitmap overlay) {
        if (item.getContentScale() == 0.0f) {
            return;
        }
        this.contentMatrix.reset();
        this.contentMatrix.postScale(item.getContentScale() * kx, item.getContentScale() * kx);
        this.contentMatrix.postTranslate(item.getContentTranslateX() * kx, item.getContentTranslateY() * kx);
        if (overlay == null || !i(overlay)) {
            overlay = null;
        }
        if (mask == null) {
            canvas.drawBitmap(image, this.contentMatrix, this.bitmapPaint);
            if (overlay != null) {
                canvas.drawBitmap(overlay, this.contentMatrix, this.bitmapPaint);
                return;
            }
            return;
        }
        int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, viewW, viewH, null);
        try {
            canvas.drawBitmap(image, this.contentMatrix, this.bitmapPaint);
            if (overlay != null) {
                canvas.drawBitmap(overlay, this.contentMatrix, this.bitmapPaint);
            }
            c(mask, viewW, viewH);
            canvas.drawBitmap(mask, this.maskMatrix, this.dstInPaint);
            canvas.restoreToCount(iSaveLayer);
        } catch (Throwable th) {
            canvas.restoreToCount(iSaveLayer);
            throw th;
        }
    }

    @Nullable
    public final String h(float x, float y) {
        int size;
        Bitmap bgMask;
        int width = getWidth();
        int height = getHeight();
        if (width > 0 && height > 0 && this.items.size() - 1 >= 0) {
            while (true) {
                int i = size - 1;
                TemplateImageItem templateImageItem = this.items.get(size);
                String widgetId = templateImageItem.getWidgetId();
                if (widgetId != null && (bgMask = templateImageItem.getBgMask()) != null) {
                    if (!i(bgMask)) {
                        bgMask = null;
                    }
                    if (bgMask != null && a(bgMask, RangesKt.coerceIn((int) ((x / width) * bgMask.getWidth()), 0, bgMask.getWidth() - 1), RangesKt.coerceIn((int) ((y / height) * bgMask.getHeight()), 0, bgMask.getHeight() - 1)) > 128) {
                        return widgetId;
                    }
                }
                if (i < 0) {
                    break;
                }
                size = i;
            }
        }
        return null;
    }

    public final boolean i(Bitmap bitmap) {
        return !bitmap.isRecycled() && bitmap.getWidth() > 0 && bitmap.getHeight() > 0;
    }

    public final boolean j() {
        Bitmap bitmap;
        Bitmap bitmap2 = this.border;
        return (bitmap2 != null && i(bitmap2)) || !this.items.isEmpty() || ((bitmap = this.punchMask) != null && i(bitmap));
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0169 A[Catch: all -> 0x0110, TryCatch #0 {all -> 0x0110, blocks: (B:29:0x0085, B:44:0x00c4, B:54:0x00da, B:73:0x010c, B:79:0x011f, B:80:0x0122, B:81:0x0123, B:82:0x012c, B:84:0x0132, B:86:0x013f, B:88:0x0145, B:103:0x0163, B:105:0x0169, B:111:0x0177, B:95:0x0152, B:97:0x0158, B:113:0x0185, B:115:0x018b, B:71:0x0107), top: B:133:0x0085, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0162 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0150 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x010c A[Catch: all -> 0x0110, TRY_ENTER, TryCatch #0 {all -> 0x0110, blocks: (B:29:0x0085, B:44:0x00c4, B:54:0x00da, B:73:0x010c, B:79:0x011f, B:80:0x0122, B:81:0x0123, B:82:0x012c, B:84:0x0132, B:86:0x013f, B:88:0x0145, B:103:0x0163, B:105:0x0169, B:111:0x0177, B:95:0x0152, B:97:0x0158, B:113:0x0185, B:115:0x018b, B:71:0x0107), top: B:133:0x0085, inners: #3 }] */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onDraw(@NotNull Canvas canvas) throws Throwable {
        Bitmap fgMask;
        int i;
        int i2;
        Bitmap bitmap;
        Bitmap origin;
        int i3;
        int i4;
        float f;
        Bitmap bitmap2;
        Canvas canvas2 = canvas;
        Intrinsics.checkNotNullParameter(canvas2, "canvas");
        int width = getWidth();
        int height = getHeight();
        if (width <= 0 || height <= 0 || this.deviceW <= 0 || !j()) {
            return;
        }
        float f2 = width;
        float f3 = f2 / this.deviceW;
        float f4 = height;
        int iSaveLayer = canvas2.saveLayer(0.0f, 0.0f, f2, f4, null);
        try {
            Bitmap bitmap3 = this.border;
            if (bitmap3 != null) {
                if (!i(bitmap3)) {
                    bitmap3 = null;
                }
                if (bitmap3 != null) {
                    this.srcRect.set(0.0f, 0.0f, bitmap3.getWidth(), bitmap3.getHeight());
                    this.dstRect.set(0.0f, 0.0f, f2, f4);
                    this.maskMatrix.setRectToRect(this.srcRect, this.dstRect, Matrix.ScaleToFit.FILL);
                    canvas2.drawBitmap(bitmap3, this.maskMatrix, this.bitmapPaint);
                }
            }
            if (this.items.isEmpty()) {
                return;
            }
            for (TemplateImageItem templateImageItem : this.items) {
                try {
                    String bgColor = templateImageItem.getBgColor();
                    if (!templateImageItem.getCutoutEnabled() || bgColor == null) {
                        bitmap = null;
                    } else {
                        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(getWidth(), getHeight(), Bitmap.Config.ARGB_8888);
                        bitmapCreateBitmap.eraseColor(Color.parseColor(bgColor));
                        bitmap = bitmapCreateBitmap;
                    }
                    if (bitmap == null) {
                        origin = templateImageItem.getOrigin();
                        if (origin == null || !i(origin)) {
                            origin = null;
                        }
                        if (origin == null) {
                            continue;
                        }
                    } else {
                        origin = bitmap;
                    }
                    Bitmap bgMask = templateImageItem.getBgMask();
                    if (bgMask == null || !i(bgMask)) {
                        bgMask = null;
                    }
                    if (bgMask == null) {
                        if (bitmap != null) {
                            bitmap.recycle();
                        }
                    } else if (templateImageItem.getDofEnabled()) {
                        i3 = width;
                        i4 = height;
                        f = f3;
                        bitmap2 = null;
                        try {
                            f(canvas2, origin, bgMask, templateImageItem, f, i3, i4, bitmap2);
                            if (bitmap != null) {
                                bitmap.recycle();
                            }
                            canvas2 = canvas;
                            f3 = f;
                            height = i4;
                            width = i3;
                        } catch (Throwable th) {
                            if (bitmap != null) {
                                bitmap.recycle();
                            }
                            throw th;
                        }
                    } else {
                        Bitmap borderDofBitmap = templateImageItem.getBorderDofBitmap();
                        if (borderDofBitmap == null) {
                            borderDofBitmap = templateImageItem.getDofBitmap();
                            if (borderDofBitmap == null && i(borderDofBitmap)) {
                                i3 = width;
                                i4 = height;
                                bitmap2 = borderDofBitmap;
                                f = f3;
                            }
                            f(canvas2, origin, bgMask, templateImageItem, f, i3, i4, bitmap2);
                            if (bitmap != null) {
                            }
                            canvas2 = canvas;
                            f3 = f;
                            height = i4;
                            width = i3;
                        } else {
                            if (!i(borderDofBitmap)) {
                                borderDofBitmap = null;
                            }
                            if (borderDofBitmap == null) {
                                borderDofBitmap = templateImageItem.getDofBitmap();
                                if (borderDofBitmap == null) {
                                }
                                i3 = width;
                                i4 = height;
                                f = f3;
                                bitmap2 = null;
                                f(canvas2, origin, bgMask, templateImageItem, f, i3, i4, bitmap2);
                                if (bitmap != null) {
                                }
                                canvas2 = canvas;
                                f3 = f;
                                height = i4;
                                width = i3;
                            }
                            i3 = width;
                            i4 = height;
                            bitmap2 = borderDofBitmap;
                            f = f3;
                            f(canvas2, origin, bgMask, templateImageItem, f, i3, i4, bitmap2);
                            if (bitmap != null) {
                            }
                            canvas2 = canvas;
                            f3 = f;
                            height = i4;
                            width = i3;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    canvas2 = canvas;
                    throw th;
                }
            }
            int i5 = width;
            int i6 = height;
            float f5 = f3;
            for (TemplateImageItem templateImageItem2 : this.items) {
                if (templateImageItem2.getDofEnabled()) {
                    Bitmap borderDofBitmap2 = templateImageItem2.getBorderDofBitmap();
                    if (borderDofBitmap2 == null) {
                        borderDofBitmap2 = templateImageItem2.getDofBitmap();
                        if (borderDofBitmap2 != null || !i(borderDofBitmap2)) {
                            borderDofBitmap2 = null;
                        }
                        if (borderDofBitmap2 == null) {
                            Bitmap bitmap4 = borderDofBitmap2;
                            fgMask = templateImageItem2.getFgMask();
                            if (fgMask == null) {
                                i = i6;
                                i2 = i5;
                                i5 = i2;
                                i6 = i;
                            } else {
                                Bitmap bitmap5 = i(fgMask) ? fgMask : null;
                                if (bitmap5 != null) {
                                    g(this, canvas, bitmap4, bitmap5, templateImageItem2, f5, i5, i6, null, 128, null);
                                    i = i6;
                                    i2 = i5;
                                }
                                i5 = i2;
                                i6 = i;
                            }
                        }
                    } else {
                        if (!i(borderDofBitmap2)) {
                            borderDofBitmap2 = null;
                        }
                        if (borderDofBitmap2 == null) {
                            borderDofBitmap2 = templateImageItem2.getDofBitmap();
                            if (borderDofBitmap2 != null) {
                                borderDofBitmap2 = null;
                                if (borderDofBitmap2 == null) {
                                }
                            }
                        } else {
                            Bitmap bitmap42 = borderDofBitmap2;
                            fgMask = templateImageItem2.getFgMask();
                            if (fgMask == null) {
                            }
                        }
                    }
                }
            }
            int i7 = i6;
            int i8 = i5;
            Bitmap bitmap6 = this.punchMask;
            if (bitmap6 == null) {
                canvas2 = canvas;
            } else {
                Bitmap bitmap7 = i(bitmap6) ? bitmap6 : null;
                if (bitmap7 != null) {
                    canvas2 = canvas;
                    iSaveLayer = canvas2.saveLayer(0.0f, 0.0f, f2, f4, null);
                    try {
                        canvas2.drawColor(-1728053248);
                        b(bitmap7, i8, i7);
                        canvas2.drawBitmap(bitmap7, this.maskMatrix, this.dstOutPaint);
                        canvas2.restoreToCount(iSaveLayer);
                    } finally {
                        canvas2.restoreToCount(iSaveLayer);
                    }
                }
            }
        } catch (Throwable th3) {
            th = th3;
            throw th;
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int w, int h, int oldw, int oldh) {
        super.onSizeChanged(w, h, oldw, oldh);
        invalidate();
    }

    public /* synthetic */ BorderPlateView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public BorderPlateView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.items = CollectionsKt.emptyList();
        this.bitmapPaint = new Paint(3);
        Paint paint = new Paint(3);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        this.dstInPaint = paint;
        Paint paint2 = new Paint(3);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        this.dstOutPaint = paint2;
        this.contentMatrix = new Matrix();
        this.maskMatrix = new Matrix();
        this.srcRect = new RectF();
        this.dstRect = new RectF();
        setLayerType(2, null);
    }
}
