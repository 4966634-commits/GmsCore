package com.heytap.health.watch.watchface.business.view;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.View;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.watch.watchface.R$styleable;
import com.heytap.health.watch.watchface.business.view.TaskCircleProgressView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 T2\u00020\u0001:\u0001UB\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J/\u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\bH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010H\u0014¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001b\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u0014¢\u0006\u0004\b\u001b\u0010\u0019J#\u0010\u001c\u001a\u00020\r2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\rH\u0002¢\u0006\u0004\b \u0010\u001fJ\u0019\u0010!\u001a\u00020\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b!\u0010\u0013R\u0016\u0010%\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0018\u0010(\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0018\u0010,\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0016\u00100\u001a\u00020-8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b.\u0010/R\u0018\u00103\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0016\u00106\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u0016\u00108\u001a\u00020-8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b7\u0010/R\u0018\u0010:\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u00102R\u0016\u0010<\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u00105R\u0016\u0010>\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u00105R\u0016\u0010@\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u00105R\u0016\u0010B\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u00105R\u0016\u0010D\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u00105R\u0016\u0010H\u001a\u00020E8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010GR\u0016\u0010K\u001a\u00020I8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010JR\u0018\u0010O\u001a\u0004\u0018\u00010L8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010NR\u0018\u0010S\u001a\u0004\u0018\u00010P8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010R¨\u0006V"}, d2 = {"Lcom/heytap/health/watch/watchface/business/view/TaskCircleProgressView;", "Landroid/view/View;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "w", CmcdData.STREAMING_FORMAT_HLS, "oldw", "oldh", "", "onSizeChanged", "(IIII)V", "Landroid/graphics/Canvas;", "canvas", "onDraw", "(Landroid/graphics/Canvas;)V", "", "getValue", "()F", "value", "setValue", "(F)V", "targetProgress", "setProgressWithAnimation", "c", "(Landroid/util/AttributeSet;Landroid/content/Context;)V", "d", "()V", "f", "b", "Landroid/graphics/Point;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Landroid/graphics/Point;", "centerPosition", "j", "Ljava/lang/Float;", "raduis", "Landroid/graphics/RectF;", "k", "Landroid/graphics/RectF;", "mRectF", "Landroid/graphics/Paint;", CmcdData.STREAM_TYPE_LIVE, "Landroid/graphics/Paint;", "mBgCirPaint", CmcdData.OBJECT_TYPE_MANIFEST, "Ljava/lang/Integer;", "mBgCirColor", "n", UserInfo.SEX_FEMALE, "mBgCirWidth", "o", "mCirPaint", TtmlNode.TAG_P, "mCirColor", "q", "mCirWidth", "r", "mStartAngle", CmcdData.STREAMING_FORMAT_SS, "mSweepAngle", "t", "mValue", "u", "mMaxValue", "", "v", "Z", "isGradient", "", "[I", "mGradientColors", "Landroid/graphics/LinearGradient;", "x", "Landroid/graphics/LinearGradient;", "mLinearGradient", "Landroid/animation/ValueAnimator;", "y", "Landroid/animation/ValueAnimator;", "lastAnimator", "z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class TaskCircleProgressView extends View {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public Point centerPosition;

    /* renamed from: j, reason: from kotlin metadata */
    @Nullable
    public Float raduis;

    /* renamed from: k, reason: from kotlin metadata */
    @Nullable
    public RectF mRectF;

    /* renamed from: l, reason: from kotlin metadata */
    public Paint mBgCirPaint;

    /* renamed from: m, reason: from kotlin metadata */
    @Nullable
    public Integer mBgCirColor;

    /* renamed from: n, reason: from kotlin metadata */
    public float mBgCirWidth;

    /* renamed from: o, reason: from kotlin metadata */
    public Paint mCirPaint;

    /* renamed from: p, reason: from kotlin metadata */
    @Nullable
    public Integer mCirColor;

    /* renamed from: q, reason: from kotlin metadata */
    public float mCirWidth;

    /* renamed from: r, reason: from kotlin metadata */
    public float mStartAngle;

    /* renamed from: s, reason: from kotlin metadata */
    public float mSweepAngle;

    /* renamed from: t, reason: from kotlin metadata */
    public float mValue;

    /* renamed from: u, reason: from kotlin metadata */
    public float mMaxValue;

    /* renamed from: v, reason: from kotlin metadata */
    public boolean isGradient;

    /* renamed from: w, reason: from kotlin metadata */
    @NotNull
    public int[] mGradientColors;

    /* renamed from: x, reason: from kotlin metadata */
    @Nullable
    public LinearGradient mLinearGradient;

    /* renamed from: y, reason: from kotlin metadata */
    @Nullable
    public ValueAnimator lastAnimator;
    public static final int A = 8;

    public TaskCircleProgressView(@Nullable Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mBgCirWidth = 15.0f;
        this.mCirWidth = 15.0f;
        this.mStartAngle = 270.0f;
        this.mSweepAngle = 360.0f;
        this.mMaxValue = 100.0f;
        this.mGradientColors = new int[]{Color.parseColor("#08D73E"), Color.parseColor("#1BD7F1")};
        setLayerType(1, null);
        this.centerPosition = new Point();
        this.mRectF = new RectF();
        c(attributeSet, context);
        d();
    }

    public static final void e(TaskCircleProgressView taskCircleProgressView, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        taskCircleProgressView.setValue(((Float) animatedValue).floatValue());
    }

    public final void b(Canvas canvas) {
        Canvas canvas2;
        Paint paint;
        Paint paint2;
        if (canvas != null) {
            canvas.save();
        }
        if (canvas != null) {
            RectF rectF = this.mRectF;
            Intrinsics.checkNotNull(rectF);
            float f = this.mStartAngle;
            float f2 = this.mSweepAngle;
            Paint paint3 = this.mBgCirPaint;
            if (paint3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mBgCirPaint");
                paint2 = null;
            } else {
                paint2 = paint3;
            }
            canvas2 = canvas;
            canvas2.drawArc(rectF, f, f2, false, paint2);
        } else {
            canvas2 = canvas;
        }
        if (canvas2 != null) {
            RectF rectF2 = this.mRectF;
            Intrinsics.checkNotNull(rectF2);
            float f3 = this.mStartAngle;
            float f4 = this.mSweepAngle * (this.mValue / this.mMaxValue);
            Paint paint4 = this.mCirPaint;
            if (paint4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mCirPaint");
                paint = null;
            } else {
                paint = paint4;
            }
            canvas2.drawArc(rectF2, f3, f4, false, paint);
        }
        if (canvas2 != null) {
            canvas2.restore();
        }
    }

    public final void c(AttributeSet attrs, Context context) {
        Intrinsics.checkNotNull(context);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, R$styleable.TaskCircleProgressView);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        this.mBgCirColor = Integer.valueOf(typedArrayObtainStyledAttributes.getColor(R$styleable.TaskCircleProgressView_bgCirColor, -7829368));
        this.mBgCirWidth = typedArrayObtainStyledAttributes.getDimension(R$styleable.TaskCircleProgressView_bgCirWidth, 15.0f);
        this.mCirColor = Integer.valueOf(typedArrayObtainStyledAttributes.getColor(R$styleable.TaskCircleProgressView_cirColor, -256));
        this.mCirWidth = typedArrayObtainStyledAttributes.getDimension(R$styleable.TaskCircleProgressView_cirWidth, 15.0f);
        this.mStartAngle = typedArrayObtainStyledAttributes.getFloat(R$styleable.TaskCircleProgressView_startAngle, 270.0f);
        this.mSweepAngle = typedArrayObtainStyledAttributes.getFloat(R$styleable.TaskCircleProgressView_sweepAngle, 360.0f);
        boolean z = typedArrayObtainStyledAttributes.getBoolean(R$styleable.TaskCircleProgressView_isGradient, false);
        this.isGradient = z;
        if (z) {
            this.mGradientColors = new int[]{typedArrayObtainStyledAttributes.getColor(R$styleable.TaskCircleProgressView_startColor, -256), typedArrayObtainStyledAttributes.getColor(R$styleable.TaskCircleProgressView_endColor, -16711936)};
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void d() {
        Paint paint = new Paint();
        this.mCirPaint = paint;
        paint.setAntiAlias(true);
        Paint paint2 = this.mCirPaint;
        Paint paint3 = null;
        if (paint2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCirPaint");
            paint2 = null;
        }
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        Paint paint4 = this.mCirPaint;
        if (paint4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCirPaint");
            paint4 = null;
        }
        paint4.setStrokeWidth(this.mCirWidth);
        Paint paint5 = this.mCirPaint;
        if (paint5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCirPaint");
            paint5 = null;
        }
        Paint.Cap cap = Paint.Cap.ROUND;
        paint5.setStrokeCap(cap);
        Paint paint6 = this.mCirPaint;
        if (paint6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCirPaint");
            paint6 = null;
        }
        Integer num = this.mCirColor;
        Intrinsics.checkNotNull(num);
        paint6.setColor(num.intValue());
        Paint paint7 = new Paint();
        this.mBgCirPaint = paint7;
        paint7.setAntiAlias(true);
        Paint paint8 = this.mBgCirPaint;
        if (paint8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBgCirPaint");
            paint8 = null;
        }
        paint8.setStyle(style);
        Paint paint9 = this.mBgCirPaint;
        if (paint9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBgCirPaint");
            paint9 = null;
        }
        paint9.setStrokeWidth(this.mBgCirWidth);
        Paint paint10 = this.mBgCirPaint;
        if (paint10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBgCirPaint");
            paint10 = null;
        }
        paint10.setStrokeCap(cap);
        Paint paint11 = this.mBgCirPaint;
        if (paint11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBgCirPaint");
        } else {
            paint3 = paint11;
        }
        Integer num2 = this.mBgCirColor;
        Intrinsics.checkNotNull(num2);
        paint3.setColor(num2.intValue());
    }

    public final void f() {
        Paint paint = null;
        if (!this.isGradient) {
            Paint paint2 = this.mCirPaint;
            if (paint2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mCirPaint");
                paint2 = null;
            }
            paint2.setShader(null);
            return;
        }
        float f = 2;
        this.mLinearGradient = new LinearGradient(0.0f, getHeight() / f, getWidth(), getHeight() / f, this.mGradientColors, (float[]) null, Shader.TileMode.CLAMP);
        Paint paint3 = this.mCirPaint;
        if (paint3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCirPaint");
        } else {
            paint = paint3;
        }
        paint.setShader(this.mLinearGradient);
    }

    /* renamed from: getValue, reason: from getter */
    public final float getMValue() {
        return this.mValue;
    }

    @Override // android.view.View
    public void onDraw(@NotNull Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        b(canvas);
    }

    @Override // android.view.View
    public void onSizeChanged(int w, int h, int oldw, int oldh) {
        super.onSizeChanged(w, h, oldw, oldh);
        Point point = this.centerPosition;
        point.x = w / 2;
        point.y = h / 2;
        float fMax = Math.max(this.mCirWidth, this.mBgCirWidth);
        float f = 2;
        float f2 = f * fMax;
        this.raduis = Float.valueOf(Math.min(((w - getPaddingLeft()) - getPaddingRight()) - f2, ((h - getPaddingBottom()) - getPaddingTop()) - f2) / f);
        RectF rectF = this.mRectF;
        Intrinsics.checkNotNull(rectF);
        float f3 = this.centerPosition.x;
        Float f4 = this.raduis;
        Intrinsics.checkNotNull(f4);
        float f5 = fMax / f;
        rectF.left = (f3 - f4.floatValue()) - f5;
        RectF rectF2 = this.mRectF;
        Intrinsics.checkNotNull(rectF2);
        float f6 = this.centerPosition.y;
        Float f7 = this.raduis;
        Intrinsics.checkNotNull(f7);
        rectF2.top = (f6 - f7.floatValue()) - f5;
        RectF rectF3 = this.mRectF;
        Intrinsics.checkNotNull(rectF3);
        float f8 = this.centerPosition.x;
        Float f9 = this.raduis;
        Intrinsics.checkNotNull(f9);
        rectF3.right = f8 + f9.floatValue() + f5;
        RectF rectF4 = this.mRectF;
        Intrinsics.checkNotNull(rectF4);
        float f10 = this.centerPosition.y;
        Float f11 = this.raduis;
        Intrinsics.checkNotNull(f11);
        rectF4.bottom = f10 + f11.floatValue() + f5;
        f();
    }

    public final void setProgressWithAnimation(float targetProgress) {
        ValueAnimator valueAnimator = this.lastAnimator;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            valueAnimator.cancel();
        }
        float f = this.mValue;
        if (f == targetProgress) {
            return;
        }
        if (targetProgress <= f) {
            this.mValue = targetProgress;
            return;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f, targetProgress);
        valueAnimatorOfFloat.setDuration(500L);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.oplus.aiunit.vision.klm
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                TaskCircleProgressView.e(this.i, valueAnimator2);
            }
        });
        valueAnimatorOfFloat.start();
        this.lastAnimator = valueAnimatorOfFloat;
    }

    public final void setValue(float value) {
        this.mValue = value;
        invalidate();
    }
}
