package com.heytap.health.watch.watchface.business.mine.sharecode.redeem;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.widget.FrameLayout;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.UserInfo;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u0000 N2\u00020\u0001:\u0001OB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u000eJ/\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u000fH\u0014¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u0016H\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\fH\u0014¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\fH\u0014¢\u0006\u0004\b\u001c\u0010\u001bJ\u001f\u0010\u001f\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\fH\u0002¢\u0006\u0004\b!\u0010\u001bJ\u001f\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\"J\u001f\u0010#\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u000fH\u0002¢\u0006\u0004\b#\u0010\"J+\u0010%\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0$2\u0006\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u000fH\u0002¢\u0006\u0004\b%\u0010&J\u001f\u0010(\u001a\u00020'2\u0006\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u000fH\u0002¢\u0006\u0004\b(\u0010)J\u001f\u0010*\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u000fH\u0002¢\u0006\u0004\b*\u0010+J/\u00101\u001a\u0002002\u0006\u0010,\u001a\u00020\u00062\u0006\u0010-\u001a\u00020\u00062\u0006\u0010.\u001a\u00020\u00062\u0006\u0010/\u001a\u00020\u0006H\u0002¢\u0006\u0004\b1\u00102R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u00103R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u00104R*\u0010:\u001a\u00020\u00042\u0006\u00105\u001a\u00020\u00048\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b!\u00103\u001a\u0004\b6\u00107\"\u0004\b8\u00109R*\u0010@\u001a\u00020\u00062\u0006\u00105\u001a\u00020\u00068\u0006@BX\u0086\u000e¢\u0006\u0012\n\u0004\b;\u00104\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\u0016\u0010B\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u00104R\u0018\u0010E\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010DR\u0014\u0010I\u001a\u00020F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010HR\u0014\u0010M\u001a\u00020J8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010L¨\u0006P"}, d2 = {"Lcom/heytap/health/watch/watchface/business/mine/sharecode/redeem/RedeemAlbumRevealMaskLayout;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "", "oval", "", "cornerRadiusPx", "<init>", "(Landroid/content/Context;ZF)V", "easedProgress", "showMask", "", "j", "(FZ)V", "", "w", CmcdData.STREAMING_FORMAT_HLS, "oldw", "oldh", "onSizeChanged", "(IIII)V", "Landroid/graphics/Canvas;", "canvas", "dispatchDraw", "(Landroid/graphics/Canvas;)V", "onDetachedFromWindow", "()V", "onAttachedToWindow", "viewW", "viewH", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(II)V", "k", "(II)I", "f", "Lkotlin/Pair;", "g", "(II)Lkotlin/Pair;", "Landroid/graphics/Bitmap;", "d", "(II)Landroid/graphics/Bitmap;", "e", "(II)F", "cx", "cy", "rx", "ry", "Landroid/graphics/Path;", "c", "(FFFF)Landroid/graphics/Path;", "Z", UserInfo.SEX_FEMALE, "value", "getApplyMask", "()Z", "setApplyMask", "(Z)V", "applyMask", CmcdData.STREAM_TYPE_LIVE, "getMaskScale", "()F", "setMaskScale", "(F)V", "maskScale", CmcdData.OBJECT_TYPE_MANIFEST, "revealProgress", "n", "Landroid/graphics/Bitmap;", "maskBitmap", "Landroid/graphics/RectF;", "o", "Landroid/graphics/RectF;", "dest", "Landroid/graphics/Paint;", TtmlNode.TAG_P, "Landroid/graphics/Paint;", "dstInPaint", "q", "b", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class RedeemAlbumRevealMaskLayout extends FrameLayout {
    public static final int r = 8;

    /* renamed from: i, reason: from kotlin metadata */
    public final boolean oval;

    /* renamed from: j, reason: from kotlin metadata */
    public final float cornerRadiusPx;

    /* renamed from: k, reason: from kotlin metadata */
    public boolean applyMask;

    /* renamed from: l, reason: from kotlin metadata */
    public float maskScale;

    /* renamed from: m, reason: from kotlin metadata */
    public float revealProgress;

    /* renamed from: n, reason: from kotlin metadata */
    @Nullable
    public Bitmap maskBitmap;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final RectF dest;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final Paint dstInPaint;

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/heytap/health/watch/watchface/business/mine/sharecode/redeem/RedeemAlbumRevealMaskLayout$a", "Landroid/view/ViewOutlineProvider;", "Landroid/view/View;", "view", "Landroid/graphics/Outline;", "outline", "", "getOutline", "(Landroid/view/View;Landroid/graphics/Outline;)V", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a extends ViewOutlineProvider {
        public a() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(outline, "outline");
            if (view.getWidth() <= 0 || view.getHeight() <= 0) {
                return;
            }
            if (RedeemAlbumRevealMaskLayout.this.oval) {
                outline.setOval(0, 0, view.getWidth(), view.getHeight());
            } else {
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), RedeemAlbumRevealMaskLayout.this.cornerRadiusPx);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RedeemAlbumRevealMaskLayout(@NotNull Context context, boolean z, float f) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.oval = z;
        this.cornerRadiusPx = f;
        this.applyMask = true;
        this.maskScale = 1.0f;
        this.dest = new RectF();
        Paint paint = new Paint(3);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        this.dstInPaint = paint;
        setWillNotDraw(false);
        setClipChildren(true);
        setLayerType(2, null);
        setOutlineProvider(new a());
        setClipToOutline(true);
    }

    private final void setMaskScale(float f) {
        float fCoerceAtLeast = RangesKt.coerceAtLeast(f, 0.01f);
        if (this.maskScale == fCoerceAtLeast) {
            return;
        }
        this.maskScale = fCoerceAtLeast;
        invalidate();
    }

    public final Path c(float cx2, float cy, float rx, float ry) {
        Path path = new Path();
        for (int i = 0; i < 73; i++) {
            float fSin = (((float) Math.sin(3.0f * r1)) * 0.1f) + 1.0f + (((float) Math.sin((5.0f * r1) + 1.3f)) * 0.055000003f);
            double d = (i / 72) * 6.2831855f;
            float fCos = (rx * fSin * ((float) Math.cos(d))) + cx2;
            float fSin2 = (fSin * ry * ((float) Math.sin(d))) + cy;
            if (i == 0) {
                path.moveTo(fCos, fSin2);
            } else {
                path.lineTo(fCos, fSin2);
            }
        }
        path.close();
        return path;
    }

    public final Bitmap d(int viewW, int viewH) {
        Pair<Integer, Integer> pairG = g(viewW, viewH);
        int iIntValue = pairG.component1().intValue();
        int iIntValue2 = pairG.component2().intValue();
        float fE = e(viewW, viewH);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iIntValue, iIntValue2, Bitmap.Config.ALPHA_8);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.drawColor(Color.argb(89, 255, 255, 255));
        Paint paint = new Paint(1);
        paint.setColor(-1);
        paint.setMaskFilter(new BlurMaskFilter(fE, BlurMaskFilter.Blur.NORMAL));
        float f = fE * 1.5f;
        canvas.drawPath(c(iIntValue / 2.0f, iIntValue2 / 2.0f, ((viewW / 2.0f) + f) / 0.845f, ((viewH / 2.0f) + f) / 0.845f), paint);
        return bitmapCreateBitmap;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(@NotNull Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Bitmap bitmap = this.maskBitmap;
        if (!this.applyMask || bitmap == null || bitmap.isRecycled()) {
            super.dispatchDraw(canvas);
            return;
        }
        int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), null);
        super.dispatchDraw(canvas);
        float width = bitmap.getWidth() * this.maskScale;
        float height = bitmap.getHeight() * this.maskScale;
        float width2 = (getWidth() - width) / 2.0f;
        float height2 = (getHeight() - height) / 2.0f;
        this.dest.set(width2, height2, width + width2, height + height2);
        canvas.drawBitmap(bitmap, (Rect) null, this.dest, this.dstInPaint);
        canvas.restoreToCount(iSaveLayer);
    }

    public final float e(int viewW, int viewH) {
        return RangesKt.coerceAtLeast(Math.min(viewW, viewH) * 0.45f, 1.0f);
    }

    public final int f(int viewW, int viewH) {
        return g(viewW, viewH).getSecond().intValue();
    }

    public final Pair<Integer, Integer> g(int viewW, int viewH) {
        float fE = 1.5f * e(viewW, viewH);
        return TuplesKt.to(Integer.valueOf(RangesKt.coerceAtLeast((int) Math.ceil((((((viewW / 2.0f) + fE) / 0.845f) * 1.155f) + r4) * 2.0f), 1)), Integer.valueOf(RangesKt.coerceAtLeast((int) Math.ceil((((((viewH / 2.0f) + fE) / 0.845f) * 1.155f) + r4) * 2.0f), 1)));
    }

    public final boolean getApplyMask() {
        return this.applyMask;
    }

    public final float getMaskScale() {
        return this.maskScale;
    }

    public final int h(int viewW, int viewH) {
        return g(viewW, viewH).getFirst().intValue();
    }

    public final void i(int viewW, int viewH) {
        this.maskBitmap = d(viewW, viewH);
        k();
        invalidateOutline();
    }

    public final void j(float easedProgress, boolean showMask) {
        this.revealProgress = RangesKt.coerceIn(easedProgress, 0.0f, 1.0f);
        k();
        setApplyMask(showMask);
    }

    public final void k() {
        float fCoerceIn = (this.maskBitmap == null || getWidth() <= 0 || getHeight() <= 0) ? 1.0f : RangesKt.coerceIn(Math.max(getWidth() / r0.getWidth(), getHeight() / r0.getHeight()), 0.01f, 1.0f);
        setMaskScale(fCoerceIn + ((1.0f - fCoerceIn) * this.revealProgress));
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.maskBitmap != null || getWidth() <= 0 || getHeight() <= 0) {
            return;
        }
        i(getWidth(), getHeight());
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        this.maskBitmap = null;
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public void onSizeChanged(int w, int h, int oldw, int oldh) {
        Bitmap bitmap;
        super.onSizeChanged(w, h, oldw, oldh);
        if (w <= 0 || h <= 0) {
            return;
        }
        Bitmap bitmap2 = this.maskBitmap;
        if (bitmap2 == null || bitmap2.getWidth() != h(w, h) || (bitmap = this.maskBitmap) == null || bitmap.getHeight() != f(w, h)) {
            i(w, h);
        }
    }

    public final void setApplyMask(boolean z) {
        if (this.applyMask == z) {
            return;
        }
        this.applyMask = z;
        invalidate();
    }
}
