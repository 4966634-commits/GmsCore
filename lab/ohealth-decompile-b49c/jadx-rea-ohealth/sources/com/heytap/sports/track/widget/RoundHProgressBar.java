package com.heytap.sports.track.widget;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.LinearInterpolator;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.sports.track.widget.RoundHProgressBar;
import com.oplus.aiunit.vision.o96;
import com.oplus.aiunit.vision.zb2;
import com.support.appcompat.R$attr;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0007\u0018\u0000 J2\u00020\u0001:\u0001KB'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0014¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\fH\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\fH\u0014¢\u0006\u0004\b\u0015\u0010\u0014J\u001f\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001a\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001a\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001b\u0010\u0014J\u000f\u0010\u001c\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001c\u0010\u0014R\u0014\u0010 \u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010\"\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u001fR\u0014\u0010&\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010(\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010%R*\u00100\u001a\u00020\u00062\u0006\u0010)\u001a\u00020\u00068\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R*\u00104\u001a\u00020\u00062\u0006\u0010)\u001a\u00020\u00068\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b1\u0010+\u001a\u0004\b2\u0010-\"\u0004\b3\u0010/R\u0018\u00108\u001a\u0004\u0018\u0001058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0016\u0010;\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R*\u0010C\u001a\u00020<2\u0006\u0010)\u001a\u00020<8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR$\u0010F\u001a\u00020\u00062\u0006\u0010)\u001a\u00020\u00068F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bD\u0010-\"\u0004\bE\u0010/R$\u0010I\u001a\u00020\u00062\u0006\u0010)\u001a\u00020\u00068F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bG\u0010-\"\u0004\bH\u0010/¨\u0006L"}, d2 = {"Lcom/heytap/sports/track/widget/RoundHProgressBar;", "Landroid/view/View;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "widthMeasureSpec", "heightMeasureSpec", "", "onMeasure", "(II)V", "Landroid/graphics/Canvas;", "canvas", "onDraw", "(Landroid/graphics/Canvas;)V", "onAttachedToWindow", "()V", "onDetachedFromWindow", "", "radius", "b", "(Landroid/graphics/Canvas;F)V", "c", "e", "g", "Landroid/graphics/Paint;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Landroid/graphics/Paint;", "trackPaint", "j", "progressPaint", "Landroid/graphics/RectF;", "k", "Landroid/graphics/RectF;", "trackRect", CmcdData.STREAM_TYPE_LIVE, "fillRect", "value", CmcdData.OBJECT_TYPE_MANIFEST, "I", "getMax", "()I", "setMax", "(I)V", "max", "n", "getProgress", "setProgress", "progress", "Landroid/animation/ValueAnimator;", "o", "Landroid/animation/ValueAnimator;", "indeterminateAnimator", TtmlNode.TAG_P, UserInfo.SEX_FEMALE, "indeterminateFraction", "", "q", "Z", "d", "()Z", "setIndeterminate", "(Z)V", "isIndeterminate", "getTrackColor", "setTrackColor", "trackColor", "getProgressColor", "setProgressColor", "progressColor", "r", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class RoundHProgressBar extends View {
    public static final int s = 8;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final Paint trackPaint;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final Paint progressPaint;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final RectF trackRect;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final RectF fillRect;

    /* renamed from: m, reason: from kotlin metadata */
    public int max;

    /* renamed from: n, reason: from kotlin metadata */
    public int progress;

    /* renamed from: o, reason: from kotlin metadata */
    @Nullable
    public ValueAnimator indeterminateAnimator;

    /* renamed from: p, reason: from kotlin metadata */
    public float indeterminateFraction;

    /* renamed from: q, reason: from kotlin metadata */
    public boolean isIndeterminate;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public RoundHProgressBar(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static final void f(RoundHProgressBar roundHProgressBar, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        roundHProgressBar.indeterminateFraction = ((Float) animatedValue).floatValue();
        roundHProgressBar.invalidate();
    }

    public final void b(Canvas canvas, float radius) {
        int i;
        int i2 = this.progress;
        if (i2 <= 0 || (i = this.max) <= 0) {
            return;
        }
        float fWidth = this.trackRect.width() * (i2 / i);
        if (fWidth <= 0.0f) {
            return;
        }
        RectF rectF = this.fillRect;
        RectF rectF2 = this.trackRect;
        float f = rectF2.left;
        rectF.set(f, rectF2.top, fWidth + f, rectF2.bottom);
        canvas.drawRoundRect(this.fillRect, radius, radius, this.progressPaint);
    }

    public final void c(Canvas canvas, float radius) {
        float fWidth = this.trackRect.width();
        float f = 0.35f * fWidth;
        float f2 = this.trackRect.left;
        float f3 = (f2 - f) + ((fWidth + f) * this.indeterminateFraction);
        float fCoerceAtLeast = RangesKt.coerceAtLeast(f3, f2);
        float fCoerceAtMost = RangesKt.coerceAtMost(f + f3, this.trackRect.right);
        if (fCoerceAtMost <= fCoerceAtLeast) {
            return;
        }
        RectF rectF = this.fillRect;
        RectF rectF2 = this.trackRect;
        rectF.set(fCoerceAtLeast, rectF2.top, fCoerceAtMost, rectF2.bottom);
        canvas.drawRoundRect(this.fillRect, radius, radius, this.progressPaint);
    }

    /* renamed from: d, reason: from getter */
    public final boolean getIsIndeterminate() {
        return this.isIndeterminate;
    }

    public final void e() {
        g();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(1200L);
        valueAnimatorOfFloat.setRepeatCount(-1);
        valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.oplus.aiunit.vision.e6h
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                RoundHProgressBar.f(this.i, valueAnimator);
            }
        });
        valueAnimatorOfFloat.start();
        this.indeterminateAnimator = valueAnimatorOfFloat;
    }

    public final void g() {
        ValueAnimator valueAnimator = this.indeterminateAnimator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.indeterminateAnimator = null;
        this.indeterminateFraction = 0.0f;
    }

    public final int getMax() {
        return this.max;
    }

    public final int getProgress() {
        return this.progress;
    }

    public final int getProgressColor() {
        return this.progressPaint.getColor();
    }

    public final int getTrackColor() {
        return this.trackPaint.getColor();
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.isIndeterminate) {
            e();
        }
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        g();
    }

    @Override // android.view.View
    public void onDraw(@NotNull Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        float paddingLeft = getPaddingLeft();
        float paddingTop = getPaddingTop();
        float width = getWidth() - getPaddingRight();
        float height = getHeight() - getPaddingBottom();
        if (width <= paddingLeft || height <= paddingTop) {
            return;
        }
        this.trackRect.set(paddingLeft, paddingTop, width, height);
        float f = (height - paddingTop) / 2.0f;
        canvas.drawRoundRect(this.trackRect, f, f, this.trackPaint);
        if (this.isIndeterminate) {
            c(canvas, f);
        } else {
            b(canvas, f);
        }
    }

    @Override // android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        setMeasuredDimension(View.MeasureSpec.getSize(widthMeasureSpec), View.MeasureSpec.getMode(heightMeasureSpec) == 1073741824 ? View.MeasureSpec.getSize(heightMeasureSpec) : o96.a(4.0f) + getPaddingTop() + getPaddingBottom());
    }

    public final void setIndeterminate(boolean z) {
        if (this.isIndeterminate == z) {
            return;
        }
        this.isIndeterminate = z;
        if (isAttachedToWindow()) {
            if (z) {
                e();
            } else {
                g();
            }
        }
        invalidate();
    }

    public final void setMax(int i) {
        int iCoerceAtLeast = RangesKt.coerceAtLeast(i, 1);
        this.max = iCoerceAtLeast;
        if (this.progress > iCoerceAtLeast) {
            setProgress(iCoerceAtLeast);
        }
        invalidate();
    }

    public final void setProgress(int i) {
        int iCoerceIn = RangesKt.coerceIn(i, 0, this.max);
        if (this.progress != iCoerceIn) {
            this.progress = iCoerceIn;
            invalidate();
        }
    }

    public final void setProgressColor(int i) {
        this.progressPaint.setColor(i);
        invalidate();
    }

    public final void setTrackColor(int i) {
        this.trackPaint.setColor(i);
        invalidate();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public RoundHProgressBar(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ RoundHProgressBar(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public RoundHProgressBar(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        Paint paint = new Paint(1);
        paint.setColor(436207616);
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        this.trackPaint = paint;
        Paint paint2 = new Paint(1);
        paint2.setColor(zb2.a(context, R$attr.couiColorPrimary));
        paint2.setStyle(style);
        this.progressPaint = paint2;
        this.trackRect = new RectF();
        this.fillRect = new RectF();
        this.max = 100;
    }
}
