package com.heytap.health.watchface.business.creation.category.template.fragment.image;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011J/\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u0018H\u0014¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010\u001f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u001e\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u000bH\u0002¢\u0006\u0004\b!\u0010\u001dJ\u001b\u0010\"\u001a\u0004\u0018\u00010\u000e2\b\u0010\u001e\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\"\u0010 J\u000f\u0010#\u001a\u00020\u000bH\u0002¢\u0006\u0004\b#\u0010\u001dR\u0018\u0010&\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0018\u0010(\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010%R\u0014\u0010,\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0018\u0010/\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u00103\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0014\u00105\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00102R\u0018\u00107\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u0010%R\u0016\u0010:\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0016\u0010<\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u00109R\u0016\u0010>\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u00109¨\u0006?"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/fragment/image/FilteredTimeOverlayView;", "Landroid/view/View;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "argb", "", "setTintColor", "(Ljava/lang/Integer;)V", "Landroid/graphics/Bitmap;", "bitmap", "setOverlayBitmap", "(Landroid/graphics/Bitmap;)V", "w", CmcdData.STREAMING_FORMAT_HLS, "oldw", "oldh", "onSizeChanged", "(IIII)V", "Landroid/graphics/Canvas;", "canvas", "onDraw", "(Landroid/graphics/Canvas;)V", "onDetachedFromWindow", "()V", "bmp", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;", "b", "d", "c", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Landroid/graphics/Bitmap;", "overlayBitmap", "j", "softwareOverlayBitmap", "Landroid/graphics/Paint;", "k", "Landroid/graphics/Paint;", "drawPaint", CmcdData.STREAM_TYPE_LIVE, "Ljava/lang/Integer;", "tintArgb", "Landroid/graphics/Rect;", CmcdData.OBJECT_TYPE_MANIFEST, "Landroid/graphics/Rect;", "srcRect", "n", "dstRect", "o", "scaledDrawBitmap", TtmlNode.TAG_P, "I", "scaledCacheIdentity", "q", "scaledCacheW", "r", "scaledCacheH", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFilteredTimeOverlayView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FilteredTimeOverlayView.kt\ncom/heytap/health/watchface/business/creation/category/template/fragment/image/FilteredTimeOverlayView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,152:1\n1#2:153\n*E\n"})
/* loaded from: classes2.dex */
public final class FilteredTimeOverlayView extends View {

    /* renamed from: i, reason: from kotlin metadata */
    @Nullable
    public Bitmap overlayBitmap;

    /* renamed from: j, reason: from kotlin metadata */
    @Nullable
    public Bitmap softwareOverlayBitmap;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final Paint drawPaint;

    /* renamed from: l, reason: from kotlin metadata */
    @Nullable
    public Integer tintArgb;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final Rect srcRect;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final Rect dstRect;

    /* renamed from: o, reason: from kotlin metadata */
    @Nullable
    public Bitmap scaledDrawBitmap;

    /* renamed from: p, reason: from kotlin metadata */
    public int scaledCacheIdentity;

    /* renamed from: q, reason: from kotlin metadata */
    public int scaledCacheW;

    /* renamed from: r, reason: from kotlin metadata */
    public int scaledCacheH;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public FilteredTimeOverlayView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final Bitmap a(Bitmap bmp) {
        if (bmp.getConfig() != Bitmap.Config.HARDWARE) {
            return bmp;
        }
        Bitmap bitmap = this.softwareOverlayBitmap;
        if (bitmap != null && !bitmap.isRecycled()) {
            return bitmap;
        }
        c();
        Bitmap bitmapCopy = bmp.copy(Bitmap.Config.ARGB_8888, false);
        if (bitmapCopy == null) {
            return null;
        }
        this.softwareOverlayBitmap = bitmapCopy;
        return bitmapCopy;
    }

    public final void b() {
        Bitmap bitmap = this.scaledDrawBitmap;
        if (bitmap != null) {
            bitmap.recycle();
        }
        this.scaledDrawBitmap = null;
        this.scaledCacheIdentity = 0;
        this.scaledCacheW = 0;
        this.scaledCacheH = 0;
    }

    public final void c() {
        Bitmap bitmap = this.softwareOverlayBitmap;
        if (bitmap != null) {
            bitmap.recycle();
        }
        this.softwareOverlayBitmap = null;
    }

    public final Bitmap d(Bitmap bmp) {
        if (bmp == null || bmp.isRecycled() || bmp.getConfig() != Bitmap.Config.HARDWARE) {
            return null;
        }
        return bmp.copy(Bitmap.Config.ARGB_8888, false);
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        b();
        c();
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x005e  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onDraw(@NotNull Canvas canvas) {
        Bitmap bitmapA;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        Bitmap bitmap = this.overlayBitmap;
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        int width = getWidth();
        int height = getHeight();
        if (width <= 0 || height <= 0 || (bitmapA = a(bitmap)) == null) {
            return;
        }
        if (width > bitmapA.getWidth() * 1.12f || height > bitmapA.getHeight() * 1.12f) {
            int iIdentityHashCode = System.identityHashCode(bitmapA);
            Bitmap bitmap2 = this.scaledDrawBitmap;
            if (bitmap2 != null) {
                Intrinsics.checkNotNull(bitmap2);
                if (bitmap2.isRecycled() || this.scaledCacheIdentity != iIdentityHashCode || this.scaledCacheW != width || this.scaledCacheH != height) {
                    b();
                    this.scaledDrawBitmap = Bitmap.createScaledBitmap(bitmapA, width, height, true);
                    this.scaledCacheIdentity = iIdentityHashCode;
                    this.scaledCacheW = width;
                    this.scaledCacheH = height;
                }
                bitmapA = this.scaledDrawBitmap;
                Intrinsics.checkNotNull(bitmapA);
            }
        }
        this.srcRect.set(0, 0, bitmapA.getWidth(), bitmapA.getHeight());
        this.dstRect.set(0, 0, width, height);
        canvas.drawBitmap(bitmapA, this.srcRect, this.dstRect, this.drawPaint);
    }

    @Override // android.view.View
    public void onSizeChanged(int w, int h, int oldw, int oldh) {
        super.onSizeChanged(w, h, oldw, oldh);
        if (w == oldw && h == oldh) {
            return;
        }
        b();
    }

    public final void setOverlayBitmap(@Nullable Bitmap bitmap) {
        boolean z = (bitmap == null || bitmap.isRecycled() || bitmap.getConfig() != Bitmap.Config.HARDWARE) ? false : true;
        if (this.overlayBitmap != bitmap || (z && this.softwareOverlayBitmap == null)) {
            b();
            c();
            this.overlayBitmap = bitmap;
            this.softwareOverlayBitmap = d(bitmap);
            invalidate();
        }
    }

    public final void setTintColor(@Nullable Integer argb) {
        if (Intrinsics.areEqual(this.tintArgb, argb)) {
            return;
        }
        this.tintArgb = argb;
        this.drawPaint.setColorFilter(argb != null ? new PorterDuffColorFilter(argb.intValue(), PorterDuff.Mode.SRC_IN) : null);
        invalidate();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public FilteredTimeOverlayView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ FilteredTimeOverlayView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public FilteredTimeOverlayView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.drawPaint = new Paint(7);
        this.srcRect = new Rect();
        this.dstRect = new Rect();
    }
}
