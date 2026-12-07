package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.video.depth.ExoOverlayVideoView;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J?\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\f\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000e\u0010\u000fJw\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\u0006\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0015\u001a\u00020\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u00132\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0018\u0010\u0019J\u0081\u0001\u0010\u0011\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\u0006\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u001a\u001a\u00020\r2\b\b\u0002\u0010\u0015\u001a\u00020\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u00132\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0011\u0010\u001bJ\u0017\u0010\u001d\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u001c\u001a\u00020\u0007¢\u0006\u0004\b\u001d\u0010\u001eJ\u001d\u0010!\u001a\u00020 2\u0006\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\b¢\u0006\u0004\b!\u0010\"J\u001d\u0010$\u001a\u00020#2\u0006\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\b¢\u0006\u0004\b$\u0010%J\u0015\u0010'\u001a\u00020\r2\u0006\u0010&\u001a\u00020\u0007¢\u0006\u0004\b'\u0010(J\u0015\u0010*\u001a\u00020)2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b*\u0010+J\u001f\u0010.\u001a\u00020)2\u0006\u0010-\u001a\u00020,2\u0006\u0010\u001c\u001a\u00020\u0007H\u0002¢\u0006\u0004\b.\u0010/J\u001f\u00100\u001a\u00020)2\u0006\u0010-\u001a\u00020,2\u0006\u0010\u001c\u001a\u00020\u0007H\u0002¢\u0006\u0004\b0\u0010/J\u0019\u00103\u001a\u0004\u0018\u0001022\u0006\u00101\u001a\u00020\u0007H\u0002¢\u0006\u0004\b3\u00104¨\u00065"}, d2 = {"Lcom/oplus/aiunit/vision/lm5;", "", "<init>", "()V", "Landroid/widget/FrameLayout;", "host", "", "Landroid/view/View;", "Lcom/oplus/aiunit/vision/mm5;", "slotByView", "", "maxLayerZInclusive", "minLayerZInclusive", "", "e", "(Landroid/widget/FrameLayout;Ljava/util/Map;Ljava/lang/Integer;Ljava/lang/Integer;)Z", "w", CmcdData.STREAMING_FORMAT_HLS, "applyMiddleLayerAlpha", "", "middleLayerAlpha", "canvasOffsetX", "canvasOffsetY", "Landroid/graphics/Bitmap;", "k", "(Landroid/widget/FrameLayout;Ljava/util/Map;IIZFFFLjava/lang/Integer;Ljava/lang/Integer;)Landroid/graphics/Bitmap;", "respectIncludeInExport", "(Landroid/widget/FrameLayout;Ljava/util/Map;IIZFZFFLjava/lang/Integer;Ljava/lang/Integer;)Landroid/graphics/Bitmap;", "child", "j", "(Landroid/view/View;)Landroid/graphics/Bitmap;", "slot", "Landroid/graphics/Matrix;", "g", "(Landroid/view/View;Lcom/oplus/aiunit/vision/mm5;)Landroid/graphics/Matrix;", "Landroid/graphics/RectF;", CmcdData.STREAM_TYPE_LIVE, "(Landroid/view/View;Lcom/oplus/aiunit/vision/mm5;)Landroid/graphics/RectF;", "view", "f", "(Landroid/view/View;)Z", "", "d", "(Landroid/widget/FrameLayout;)V", "Landroid/graphics/Canvas;", "canvas", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/graphics/Canvas;Landroid/view/View;)V", "b", "root", "Landroid/view/TextureView;", "c", "(Landroid/view/View;)Landroid/view/TextureView;", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDepthOverlayRasterizer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DepthOverlayRasterizer.kt\ncom/heytap/health/video/depth/overlay/DepthOverlayRasterizer\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,271:1\n196#1,9:272\n1#2:281\n*S KotlinDebug\n*F\n+ 1 DepthOverlayRasterizer.kt\ncom/heytap/health/video/depth/overlay/DepthOverlayRasterizer\n*L\n189#1:272,9\n*E\n"})
/* loaded from: classes10.dex */
public final class lm5 {

    @NotNull
    public static final lm5 a = new lm5();

    public static /* synthetic */ Bitmap i(lm5 lm5Var, FrameLayout frameLayout, Map map, int i, int i2, boolean z, float f, boolean z2, float f2, float f3, Integer num, Integer num2, int i3, Object obj) {
        Integer num3;
        lm5 lm5Var2;
        FrameLayout frameLayout2;
        Map map2;
        int i4;
        int i5;
        boolean z3;
        float f4;
        boolean z4 = (i3 & 64) != 0 ? false : z2;
        float f5 = (i3 & 128) != 0 ? 0.0f : f2;
        float f6 = (i3 & 256) != 0 ? 0.0f : f3;
        Integer num4 = (i3 & 512) != 0 ? null : num;
        if ((i3 & 1024) != 0) {
            num3 = null;
            frameLayout2 = frameLayout;
            map2 = map;
            i4 = i;
            i5 = i2;
            z3 = z;
            f4 = f;
            lm5Var2 = lm5Var;
        } else {
            num3 = num2;
            lm5Var2 = lm5Var;
            frameLayout2 = frameLayout;
            map2 = map;
            i4 = i;
            i5 = i2;
            z3 = z;
            f4 = f;
        }
        return lm5Var2.h(frameLayout2, map2, i4, i5, z3, f4, z4, f5, f6, num4, num3);
    }

    public final void a(Canvas canvas, View child) {
        if (f(child)) {
            return;
        }
        int visibility = child.getVisibility();
        boolean z = visibility != 0;
        if (z) {
            child.setVisibility(0);
        }
        try {
            a.b(canvas, child);
        } finally {
            if (z) {
                child.setVisibility(visibility);
            }
        }
    }

    public final void b(Canvas canvas, View child) {
        Bitmap bitmap;
        TextureView textureViewC = c(child);
        if (textureViewC != null && textureViewC.getWidth() > 0 && textureViewC.getHeight() > 0) {
            try {
                bitmap = textureViewC.getBitmap();
            } catch (Exception unused) {
                bitmap = null;
            }
            if (bitmap != null && !bitmap.isRecycled()) {
                if (bitmap.getConfig() == Bitmap.Config.HARDWARE) {
                    Bitmap bitmapCopy = bitmap.copy(Bitmap.Config.ARGB_8888, false);
                    bitmap.recycle();
                    if (bitmapCopy == null) {
                        child.draw(canvas);
                        return;
                    }
                    bitmap = bitmapCopy;
                }
                Paint paint = new Paint(3);
                canvas.save();
                if (textureViewC != child) {
                    canvas.translate(textureViewC.getLeft(), textureViewC.getTop());
                }
                canvas.drawBitmap(bitmap, (Rect) null, new RectF(0.0f, 0.0f, textureViewC.getWidth(), textureViewC.getHeight()), paint);
                canvas.restore();
                bitmap.recycle();
                return;
            }
        }
        child.draw(canvas);
    }

    public final TextureView c(View root) {
        if (root instanceof TextureView) {
            return (TextureView) root;
        }
        if (!(root instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) root;
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            Intrinsics.checkNotNullExpressionValue(childAt, "getChildAt(...)");
            TextureView textureViewC = c(childAt);
            if (textureViewC != null) {
                return textureViewC;
            }
        }
        return null;
    }

    public final void d(@NotNull FrameLayout host) {
        Intrinsics.checkNotNullParameter(host, "host");
        int childCount = host.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = host.getChildAt(i);
            Intrinsics.checkNotNull(childAt);
            if (!f(childAt)) {
                childAt.setVisibility(4);
            }
        }
    }

    public final boolean e(@NotNull FrameLayout host, @Nullable Map<View, DepthOverlaySlot> slotByView, @Nullable Integer maxLayerZInclusive, @Nullable Integer minLayerZInclusive) {
        Intrinsics.checkNotNullParameter(host, "host");
        int childCount = host.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = host.getChildAt(i);
            Intrinsics.checkNotNull(childAt);
            if (!f(childAt)) {
                if (slotByView == null) {
                    return true;
                }
                if (maxLayerZInclusive == null && minLayerZInclusive == null) {
                    return true;
                }
                DepthOverlaySlot depthOverlaySlot = slotByView.get(childAt);
                if (depthOverlaySlot != null && ((maxLayerZInclusive == null || depthOverlaySlot.getLayerZ() <= maxLayerZInclusive.intValue()) && (minLayerZInclusive == null || depthOverlaySlot.getLayerZ() >= minLayerZInclusive.intValue()))) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean f(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        ExoOverlayVideoView exoOverlayVideoView = view instanceof ExoOverlayVideoView ? (ExoOverlayVideoView) view : null;
        return (exoOverlayVideoView != null ? exoOverlayVideoView.getRenderKind() : null) != null;
    }

    @NotNull
    public final Matrix g(@NotNull View child, @NotNull DepthOverlaySlot slot) {
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(slot, "slot");
        float width = child.getWidth();
        float height = child.getHeight();
        if (width <= 0.0f || height <= 0.0f) {
            return new Matrix();
        }
        float f = width / 2.0f;
        float f2 = height / 2.0f;
        float left = child.getLeft() + slot.getOffsetXPx() + f;
        float top = child.getTop() + slot.getOffsetYPx() + f2;
        Matrix matrix = new Matrix();
        matrix.postTranslate(-f, -f2);
        matrix.postScale(slot.getScale(), slot.getScale());
        matrix.postRotate(slot.getRotationDeg());
        matrix.postTranslate(left, top);
        return matrix;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0055  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Bitmap h(@NotNull FrameLayout host, @NotNull Map<View, DepthOverlaySlot> slotByView, int w, int h, boolean applyMiddleLayerAlpha, float middleLayerAlpha, boolean respectIncludeInExport, float canvasOffsetX, float canvasOffsetY, @Nullable Integer maxLayerZInclusive, @Nullable Integer minLayerZInclusive) {
        Bitmap bitmap;
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(slotByView, "slotByView");
        Bitmap bitmap2 = null;
        if (host.getChildCount() == 0) {
            return null;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(w, h, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.drawColor(0);
        if (canvasOffsetX != 0.0f || canvasOffsetY != 0.0f) {
            canvas.translate(canvasOffsetX, canvasOffsetY);
        }
        int childCount = host.getChildCount();
        int i = 0;
        boolean z = false;
        while (i < childCount) {
            View childAt = host.getChildAt(i);
            DepthOverlaySlot depthOverlaySlot = slotByView.get(childAt);
            if (depthOverlaySlot != null && ((!respectIncludeInExport || depthOverlaySlot.d()) && ((maxLayerZInclusive == null || depthOverlaySlot.getLayerZ() <= maxLayerZInclusive.intValue()) && (minLayerZInclusive == null || depthOverlaySlot.getLayerZ() >= minLayerZInclusive.intValue())))) {
                float fCoerceIn = RangesKt.coerceIn(depthOverlaySlot.getAlpha(), 0.0f, 1.0f);
                if (applyMiddleLayerAlpha) {
                    fCoerceIn *= middleLayerAlpha;
                }
                int iCoerceIn = RangesKt.coerceIn((int) (fCoerceIn * 255.0f), 0, 255);
                if (iCoerceIn > 0) {
                    int iCoerceAtLeast = RangesKt.coerceAtLeast(childAt.getWidth(), 0);
                    bitmap = bitmap2;
                    int iCoerceAtLeast2 = RangesKt.coerceAtLeast(childAt.getHeight(), 0);
                    if (iCoerceAtLeast > 0 && iCoerceAtLeast2 > 0) {
                        Intrinsics.checkNotNull(childAt);
                        Matrix matrixG = g(childAt, depthOverlaySlot);
                        canvas.save();
                        if (iCoerceIn >= 255) {
                            canvas.concat(matrixG);
                            a(canvas, childAt);
                        } else {
                            RectF rectFL = l(childAt, depthOverlaySlot);
                            int iSaveLayerAlpha = canvas.saveLayerAlpha(rectFL.left, rectFL.top, rectFL.right, rectFL.bottom, iCoerceIn);
                            canvas.concat(matrixG);
                            a(canvas, childAt);
                            canvas.restoreToCount(iSaveLayerAlpha);
                        }
                        canvas.restore();
                        z = true;
                    }
                } else {
                    bitmap = bitmap2;
                }
            }
            i++;
            bitmap2 = bitmap;
        }
        Bitmap bitmap3 = bitmap2;
        if (z) {
            return bitmapCreateBitmap;
        }
        bitmapCreateBitmap.recycle();
        return bitmap3;
    }

    @Nullable
    public final Bitmap j(@NotNull View child) {
        Intrinsics.checkNotNullParameter(child, "child");
        int width = child.getWidth();
        int height = child.getHeight();
        if (width <= 0 || height <= 0) {
            return null;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.drawColor(0);
        a(canvas, child);
        return bitmapCreateBitmap;
    }

    @Nullable
    public final Bitmap k(@NotNull FrameLayout host, @NotNull Map<View, DepthOverlaySlot> slotByView, int w, int h, boolean applyMiddleLayerAlpha, float middleLayerAlpha, float canvasOffsetX, float canvasOffsetY, @Nullable Integer maxLayerZInclusive, @Nullable Integer minLayerZInclusive) {
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(slotByView, "slotByView");
        if (e(host, slotByView, maxLayerZInclusive, minLayerZInclusive)) {
            return i(this, host, slotByView, w, h, applyMiddleLayerAlpha, middleLayerAlpha, false, canvasOffsetX, canvasOffsetY, maxLayerZInclusive, minLayerZInclusive, 64, null);
        }
        return null;
    }

    @NotNull
    public final RectF l(@NotNull View child, @NotNull DepthOverlaySlot slot) {
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(slot, "slot");
        RectF rectF = new RectF(0.0f, 0.0f, child.getWidth(), child.getHeight());
        g(child, slot).mapRect(rectF);
        return rectF;
    }
}
