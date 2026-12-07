package com.heytap.health.sleep.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.View;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.content.ContextCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.github.mikephil.charting.utils.Utils;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.sleep.R$color;
import com.heytap.health.sleep.R$styleable;
import com.heytap.wearable.support.watchface.common.utils.SysFontMode;
import com.oplus.aiunit.vision.c3d;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b-\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\tH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011H\u0014¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0003¢\u0006\u0004\b\u0015\u0010\bJ\u0017\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0016\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0017\u0010\u0014J\u0017\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0018\u0010\u0014J'\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ/\u0010!\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u001f\u001a\u00020\u00192\u0006\u0010 \u001a\u00020\u0019H\u0002¢\u0006\u0004\b!\u0010\"R\u0016\u0010%\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\"\u0010+\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010$\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\"\u0010/\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010$\u001a\u0004\b-\u0010(\"\u0004\b.\u0010*R\"\u00106\u001a\u00020\u00198\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\"\u0010:\u001a\u00020\u00198\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b7\u00101\u001a\u0004\b8\u00103\"\u0004\b9\u00105R\"\u0010>\u001a\u00020\u00198\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b;\u00101\u001a\u0004\b<\u00103\"\u0004\b=\u00105R\"\u0010B\u001a\u00020\u00198\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b?\u00101\u001a\u0004\b@\u00103\"\u0004\bA\u00105R\"\u0010F\u001a\u00020\u00198\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bC\u00101\u001a\u0004\bD\u00103\"\u0004\bE\u00105R\u0018\u0010J\u001a\u0004\u0018\u00010G8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010IR\u0018\u0010L\u001a\u0004\u0018\u00010G8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010IR\u0016\u0010N\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u00101R\u0016\u0010P\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010$R\u0016\u0010R\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010$R\u0016\u0010T\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010$R\u0016\u0010V\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010$R\u0016\u0010X\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010$R\u0016\u0010Z\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010$R\u0016\u0010^\u001a\u00020[8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010]R\u0016\u0010`\u001a\u00020[8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010]R\u0016\u0010b\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010$R\u0016\u0010d\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u00101R\u0016\u0010f\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010$R\u0016\u0010h\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bg\u00101R\u0016\u0010\u001e\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00101R\u0016\u0010l\u001a\u00020i8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bj\u0010kR\u0016\u0010n\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bm\u00101¨\u0006o"}, d2 = {"Lcom/heytap/health/sleep/view/DoubleProgressView;", "Landroid/view/View;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "widthMeasureSpec", "heightMeasureSpec", "", "onMeasure", "(II)V", "Landroid/graphics/Canvas;", "canvas", "onDraw", "(Landroid/graphics/Canvas;)V", "f", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "c", "e", "", "startX", "endX", "b", "(Landroid/graphics/Canvas;FF)V", "textStartX", "bulgeStartX", "bulgeEndX", "d", "(Landroid/graphics/Canvas;FFF)V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "I", "mBackgroundColor", "j", "getOneProgressColor", "()I", "setOneProgressColor", "(I)V", "oneProgressColor", "k", "getTwoProgressColor", "setTwoProgressColor", "twoProgressColor", CmcdData.STREAM_TYPE_LIVE, UserInfo.SEX_FEMALE, "getOneMinProgress", "()F", "setOneMinProgress", "(F)V", "oneMinProgress", CmcdData.OBJECT_TYPE_MANIFEST, "getOneMaxProgress", "setOneMaxProgress", "oneMaxProgress", "n", "getTwoMinProgress", "setTwoMinProgress", "twoMinProgress", "o", "getTwoMaxProgress", "setTwoMaxProgress", "twoMaxProgress", TtmlNode.TAG_P, "getRadius", "setRadius", "radius", "Landroid/graphics/Paint;", "q", "Landroid/graphics/Paint;", "bgPaint", "r", "textPaint", CmcdData.STREAMING_FORMAT_SS, "maxProgress", "t", "maxWidth", "u", "spaceHeight", "v", "bulgeWidth", "w", "bulgeHeight", "x", "progressTextSize", "y", "progressTextColor", "", "z", "Z", "drawProgressText", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "drawRealProgressText", "B", "realProgressTextSize", "C", "spacingWidth", "D", "spacingScale", ExifInterface.LONGITUDE_EAST, "textMarginLeft", "", "G", "Ljava/lang/String;", "fixTextStr", "H", "maxDrawWidth", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class DoubleProgressView extends View {

    /* renamed from: A, reason: from kotlin metadata */
    public boolean drawRealProgressText;

    /* renamed from: B, reason: from kotlin metadata */
    public int realProgressTextSize;

    /* renamed from: C, reason: from kotlin metadata */
    public float spacingWidth;

    /* renamed from: D, reason: from kotlin metadata */
    public int spacingScale;

    /* renamed from: E, reason: from kotlin metadata */
    public float textMarginLeft;

    /* renamed from: F, reason: from kotlin metadata */
    public float textStartX;

    /* renamed from: G, reason: from kotlin metadata */
    @NotNull
    public String fixTextStr;

    /* renamed from: H, reason: from kotlin metadata */
    public float maxDrawWidth;

    /* renamed from: i, reason: from kotlin metadata */
    public int mBackgroundColor;

    /* renamed from: j, reason: from kotlin metadata */
    public int oneProgressColor;

    /* renamed from: k, reason: from kotlin metadata */
    public int twoProgressColor;

    /* renamed from: l, reason: from kotlin metadata */
    public float oneMinProgress;

    /* renamed from: m, reason: from kotlin metadata */
    public float oneMaxProgress;

    /* renamed from: n, reason: from kotlin metadata */
    public float twoMinProgress;

    /* renamed from: o, reason: from kotlin metadata */
    public float twoMaxProgress;

    /* renamed from: p, reason: from kotlin metadata */
    public float radius;

    /* renamed from: q, reason: from kotlin metadata */
    @Nullable
    public Paint bgPaint;

    /* renamed from: r, reason: from kotlin metadata */
    @Nullable
    public Paint textPaint;

    /* renamed from: s, reason: from kotlin metadata */
    public float maxProgress;

    /* renamed from: t, reason: from kotlin metadata */
    public int maxWidth;

    /* renamed from: u, reason: from kotlin metadata */
    public int spaceHeight;

    /* renamed from: v, reason: from kotlin metadata */
    public int bulgeWidth;

    /* renamed from: w, reason: from kotlin metadata */
    public int bulgeHeight;

    /* renamed from: x, reason: from kotlin metadata */
    public int progressTextSize;

    /* renamed from: y, reason: from kotlin metadata */
    public int progressTextColor;

    /* renamed from: z, reason: from kotlin metadata */
    public boolean drawProgressText;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DoubleProgressView(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.spacingScale = 3;
        this.fixTextStr = "100%";
        f(context, null);
    }

    public final void a(Canvas canvas) {
        int i = this.bulgeHeight;
        float f = (i - r1) / 2.0f;
        RectF rectF = new RectF(0.0f, f, getWidth(), this.spaceHeight + f);
        Paint paint = this.bgPaint;
        if (paint != null) {
            paint.setColor(this.mBackgroundColor);
        }
        float f2 = this.radius;
        Paint paint2 = this.bgPaint;
        Intrinsics.checkNotNull(paint2);
        canvas.drawRoundRect(rectF, f2, f2, paint2);
    }

    public final void b(Canvas canvas, float startX, float endX) {
        Paint paint = this.bgPaint;
        Intrinsics.checkNotNull(paint);
        paint.setColor(this.oneProgressColor);
        int i = this.bulgeWidth;
        float f = startX - (i / 2.0f);
        float f2 = startX + (i / 2.0f);
        if (f < 0.0f) {
            f = 0.0f;
        }
        if (f2 < i + f) {
            f2 = i + f;
        }
        RectF rectF = new RectF(f, 0.0f, f2, this.bulgeHeight);
        float f3 = this.radius;
        Paint paint2 = this.bgPaint;
        Intrinsics.checkNotNull(paint2);
        canvas.drawRoundRect(rectF, f3, f3, paint2);
        int i2 = this.bulgeWidth;
        RectF rectF2 = new RectF(endX - (i2 / 2.0f), 0.0f, endX + (i2 / 2.0f), this.bulgeHeight);
        float f4 = this.radius;
        Paint paint3 = this.bgPaint;
        Intrinsics.checkNotNull(paint3);
        canvas.drawRoundRect(rectF2, f4, f4, paint3);
    }

    public final void c(Canvas canvas) {
        float width = getWidth();
        float f = this.maxProgress;
        float f2 = width / f;
        if (this.oneMinProgress > f) {
            this.oneMinProgress = f;
        }
        if (this.oneMaxProgress > f) {
            this.oneMaxProgress = f;
        }
        float f3 = this.oneMinProgress;
        float f4 = f3 > 0.0f ? f3 * f2 : 0.0f;
        float f5 = this.oneMaxProgress;
        float f6 = f5 > 0.0f ? f2 * f5 : 0.0f;
        float f7 = this.maxDrawWidth;
        if (f6 > f7) {
            f6 = f7;
        }
        if ((f4 == 0.0f && f6 == 0.0f) || f4 == f6) {
            return;
        }
        this.textStartX = f6;
        Paint paint = this.bgPaint;
        Intrinsics.checkNotNull(paint);
        paint.setColor(this.oneProgressColor);
        int i = this.bulgeHeight;
        float f8 = (i - r4) / 2.0f;
        RectF rectF = new RectF(f4, f8, f6, this.spaceHeight + f8);
        float f9 = this.twoMinProgress;
        float f10 = this.twoMaxProgress;
        float f11 = this.oneMaxProgress;
        if (f9 > f11 || f11 > f10) {
            float f12 = this.radius;
            Paint paint2 = this.bgPaint;
            Intrinsics.checkNotNull(paint2);
            canvas.drawRoundRect(rectF, f12, f12, paint2);
            return;
        }
        Path path = new Path();
        float f13 = this.radius;
        path.addRoundRect(rectF, new float[]{f13, f13, 0.0f, 0.0f, 0.0f, 0.0f, f13, f13}, Path.Direction.CW);
        Paint paint3 = this.bgPaint;
        Intrinsics.checkNotNull(paint3);
        canvas.drawPath(path, paint3);
    }

    public final void d(Canvas canvas, float textStartX, float bulgeStartX, float bulgeEndX) {
        if (this.drawRealProgressText) {
            Paint paint = this.textPaint;
            Intrinsics.checkNotNull(paint);
            paint.setTextSize(this.realProgressTextSize);
            Paint paint2 = this.textPaint;
            Intrinsics.checkNotNull(paint2);
            paint2.setTypeface(Typeface.DEFAULT);
            Paint paint3 = this.textPaint;
            if (paint3 != null) {
                paint3.setColor(this.oneProgressColor);
            }
            String strF = c3d.f((int) this.oneMaxProgress);
            Rect rect = new Rect();
            Paint paint4 = this.textPaint;
            Intrinsics.checkNotNull(paint4);
            paint4.getTextBounds(strF, 0, strF.length(), rect);
            float fHeight = (this.bulgeHeight - this.spaceHeight) + rect.height();
            Paint paint5 = this.textPaint;
            Intrinsics.checkNotNull(paint5);
            canvas.drawText(strF, textStartX, fHeight, paint5);
        }
        if (this.drawProgressText) {
            Paint paint6 = this.textPaint;
            Intrinsics.checkNotNull(paint6);
            paint6.setTextSize(this.progressTextSize);
            Paint paint7 = this.textPaint;
            Intrinsics.checkNotNull(paint7);
            paint7.setColor(this.progressTextColor);
            Paint paint8 = this.textPaint;
            Intrinsics.checkNotNull(paint8);
            paint8.setTypeface(Typeface.create(SysFontMode.SYS_OPPO_SANS_MEDIUM, 0));
            String strF2 = c3d.f(0);
            float fConvertDpToPixel = Utils.convertDpToPixel(2.0f);
            Rect rect2 = new Rect();
            Paint paint9 = this.textPaint;
            Intrinsics.checkNotNull(paint9);
            paint9.getTextBounds(strF2, 0, strF2.length(), rect2);
            float fHeight2 = this.bulgeHeight + fConvertDpToPixel + rect2.height();
            Paint paint10 = this.textPaint;
            Intrinsics.checkNotNull(paint10);
            canvas.drawText(strF2, 0.0f, fHeight2, paint10);
            String strF3 = c3d.f((int) this.maxProgress);
            Rect rect3 = new Rect();
            Paint paint11 = this.textPaint;
            Intrinsics.checkNotNull(paint11);
            paint11.getTextBounds(strF3, 0, strF3.length(), rect3);
            float width = getWidth() - rect3.width();
            Paint paint12 = this.textPaint;
            Intrinsics.checkNotNull(paint12);
            canvas.drawText(strF3, width, fHeight2, paint12);
            String strF4 = c3d.f((int) this.twoMaxProgress);
            Paint paint13 = this.textPaint;
            Intrinsics.checkNotNull(paint13);
            float fMeasureText = paint13.measureText(strF4);
            float f = 2;
            float f2 = bulgeEndX - (fMeasureText / f);
            Intrinsics.checkNotNull(Float.valueOf(f2), "null cannot be cast to non-null type kotlin.Number");
            Rect rect4 = new Rect((int) f2, 0, (int) (fMeasureText + f2), getHeight());
            if (!Rect.intersects(rect4, rect2) && !Rect.intersects(rect4, rect3)) {
                Paint paint14 = this.textPaint;
                Intrinsics.checkNotNull(paint14);
                canvas.drawText(strF4, f2, fHeight2, paint14);
            }
            String strF5 = c3d.f((int) this.twoMinProgress);
            Paint paint15 = this.textPaint;
            Intrinsics.checkNotNull(paint15);
            float fMeasureText2 = paint15.measureText(strF5);
            float f3 = bulgeStartX - (fMeasureText2 / f);
            Intrinsics.checkNotNull(Float.valueOf(f3), "null cannot be cast to non-null type kotlin.Number");
            Rect rect5 = new Rect((int) f3, 0, (int) (fMeasureText2 + f3), getHeight());
            if (Rect.intersects(rect5, rect2) || Rect.intersects(rect5, rect3) || Rect.intersects(rect5, rect4)) {
                return;
            }
            Paint paint16 = this.textPaint;
            Intrinsics.checkNotNull(paint16);
            canvas.drawText(strF5, f3, fHeight2, paint16);
        }
    }

    public final void e(Canvas canvas) {
        float width = getWidth();
        float f = this.maxProgress;
        float f2 = width / f;
        if (this.twoMinProgress > f) {
            this.twoMinProgress = f;
        }
        if (this.twoMaxProgress > f) {
            this.twoMaxProgress = f;
        }
        float f3 = this.twoMinProgress;
        float f4 = f3 > 0.0f ? f3 * f2 : 0.0f;
        float f5 = this.twoMaxProgress;
        float f6 = f5 > 0.0f ? f2 * f5 : 0.0f;
        float f7 = this.maxDrawWidth;
        if (f6 > f7) {
            f6 = f7;
        }
        if (f4 == 0.0f && f6 == 0.0f) {
            return;
        }
        if (this.textStartX < f6) {
            this.textStartX = f6;
        }
        float f8 = this.textStartX + this.textMarginLeft;
        this.textStartX = f8;
        d(canvas, f8, f4, f6);
        b(canvas, f4, f6);
        int i = this.bulgeHeight;
        float f9 = (i - r4) / 2.0f;
        float f10 = this.spaceHeight + f9;
        int i2 = this.bulgeWidth;
        float f11 = f4 + (i2 / 2.0f);
        float f12 = f6 - (i2 / 2.0f);
        Paint paint = this.bgPaint;
        Intrinsics.checkNotNull(paint);
        paint.setColor(ContextCompat.getColor(getContext(), R$color.health_sleep_progress_bg_60alpha));
        Paint paint2 = this.bgPaint;
        Intrinsics.checkNotNull(paint2);
        canvas.drawRect(f11, f9, f12, f10, paint2);
        canvas.clipRect(f11, f9, f12, f10);
        canvas.save();
        Paint paint3 = this.bgPaint;
        Intrinsics.checkNotNull(paint3);
        paint3.setStrokeWidth(this.spacingWidth);
        Paint paint4 = this.bgPaint;
        Intrinsics.checkNotNull(paint4);
        paint4.setColor(this.twoProgressColor);
        float width2 = getWidth() + getHeight();
        float f13 = this.spacingWidth * this.spacingScale;
        for (float f14 = 0.0f; f14 <= width2; f14 += f13) {
            float width3 = getWidth();
            Paint paint5 = this.bgPaint;
            Intrinsics.checkNotNull(paint5);
            canvas.drawLine(0.0f, f14 - getWidth(), width3, f14, paint5);
        }
    }

    @SuppressLint({"CustomViewStyleable"})
    public final void f(Context context, AttributeSet attrs) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, R$styleable.health_double_progress_view);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        this.maxProgress = typedArrayObtainStyledAttributes.getFloat(R$styleable.health_double_progress_view_health_maxProgress, 100.0f);
        this.maxWidth = (int) typedArrayObtainStyledAttributes.getDimension(R$styleable.health_double_progress_view_health_maxWidth, 0.0f);
        this.spaceHeight = (int) typedArrayObtainStyledAttributes.getDimension(R$styleable.health_double_progress_view_health_spaceHeight, Utils.convertDpToPixel(16.0f));
        this.bulgeWidth = (int) typedArrayObtainStyledAttributes.getDimension(R$styleable.health_double_progress_view_health_bulgeWidth, Utils.convertDpToPixel(2.0f));
        this.bulgeHeight = (int) typedArrayObtainStyledAttributes.getDimension(R$styleable.health_double_progress_view_health_bulgeHeight, Utils.convertDpToPixel(20.0f));
        this.realProgressTextSize = (int) typedArrayObtainStyledAttributes.getDimension(R$styleable.health_double_progress_view_health_realProgressTextSize, Utils.convertDpToPixel(14.0f));
        this.progressTextSize = (int) typedArrayObtainStyledAttributes.getDimension(R$styleable.health_double_progress_view_health_progressTextSize, Utils.convertDpToPixel(12.0f));
        this.drawProgressText = typedArrayObtainStyledAttributes.getBoolean(R$styleable.health_double_progress_view_health_drawProgressText, false);
        this.drawRealProgressText = typedArrayObtainStyledAttributes.getBoolean(R$styleable.health_double_progress_view_health_drawRealProgressText, false);
        typedArrayObtainStyledAttributes.recycle();
        this.mBackgroundColor = ContextCompat.getColor(context, com.heytap.health.base.R$color.lib_base_color_nx_transparence);
        this.oneProgressColor = ContextCompat.getColor(context, R$color.health_sleep_3c41b0);
        this.twoProgressColor = ContextCompat.getColor(context, R$color.health_sleep_cc3C41B0);
        this.progressTextColor = ContextCompat.getColor(context, R$color.health_sleep_4c000000);
        this.radius = Utils.convertDpToPixel(3.0f);
        this.spacingWidth = Utils.convertDpToPixel(1.0f);
        this.textMarginLeft = Utils.convertDpToPixel(4.0f);
        Paint paint = new Paint(1);
        this.bgPaint = paint;
        Intrinsics.checkNotNull(paint);
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        Paint paint2 = this.bgPaint;
        Intrinsics.checkNotNull(paint2);
        paint2.setAntiAlias(true);
        Paint paint3 = new Paint(1);
        this.textPaint = paint3;
        Intrinsics.checkNotNull(paint3);
        paint3.setStyle(style);
        Paint paint4 = this.textPaint;
        Intrinsics.checkNotNull(paint4);
        paint4.setAntiAlias(true);
        Paint paint5 = this.textPaint;
        Intrinsics.checkNotNull(paint5);
        paint5.setColor(this.oneProgressColor);
        Paint paint6 = this.textPaint;
        Intrinsics.checkNotNull(paint6);
        paint6.setTypeface(Typeface.DEFAULT);
        Paint paint7 = this.textPaint;
        Intrinsics.checkNotNull(paint7);
        paint7.setTextSize(this.progressTextSize);
        Paint paint8 = this.textPaint;
        Intrinsics.checkNotNull(paint8);
        paint8.setTextAlign(Paint.Align.LEFT);
    }

    public final float getOneMaxProgress() {
        return this.oneMaxProgress;
    }

    public final float getOneMinProgress() {
        return this.oneMinProgress;
    }

    public final int getOneProgressColor() {
        return this.oneProgressColor;
    }

    public final float getRadius() {
        return this.radius;
    }

    public final float getTwoMaxProgress() {
        return this.twoMaxProgress;
    }

    public final float getTwoMinProgress() {
        return this.twoMinProgress;
    }

    public final int getTwoProgressColor() {
        return this.twoProgressColor;
    }

    @Override // android.view.View
    public void onDraw(@NotNull Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        Paint paint = this.textPaint;
        Intrinsics.checkNotNull(paint);
        this.maxDrawWidth = (getWidth() - paint.measureText(this.fixTextStr)) - this.textMarginLeft;
        a(canvas);
        c(canvas);
        e(canvas);
    }

    @Override // android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        int mode = View.MeasureSpec.getMode(widthMeasureSpec);
        int size = View.MeasureSpec.getSize(widthMeasureSpec);
        int i = this.maxWidth;
        if (i <= 0) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
            return;
        }
        if (size > i) {
            size = i;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, mode), heightMeasureSpec);
    }

    public final void setOneMaxProgress(float f) {
        this.oneMaxProgress = f;
    }

    public final void setOneMinProgress(float f) {
        this.oneMinProgress = f;
    }

    public final void setOneProgressColor(int i) {
        this.oneProgressColor = i;
    }

    public final void setRadius(float f) {
        this.radius = f;
    }

    public final void setTwoMaxProgress(float f) {
        this.twoMaxProgress = f;
    }

    public final void setTwoMinProgress(float f) {
        this.twoMinProgress = f;
    }

    public final void setTwoProgressColor(int i) {
        this.twoProgressColor = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DoubleProgressView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.spacingScale = 3;
        this.fixTextStr = "100%";
        f(context, attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DoubleProgressView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.spacingScale = 3;
        this.fixTextStr = "100%";
        f(context, attributeSet);
    }
}
