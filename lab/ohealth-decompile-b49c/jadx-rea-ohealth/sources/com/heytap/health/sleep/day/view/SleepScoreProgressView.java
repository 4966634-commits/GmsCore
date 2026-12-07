package com.heytap.health.sleep.day.view;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.animation.PathInterpolator;
import androidx.annotation.Keep;
import androidx.camera.video.AudioStats;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.content.ContextCompat;
import androidx.health.connect.client.records.CervicalMucusRecord;
import androidx.media3.common.C;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.android.libraries.wear.companion.watchfaces.editor.LiveWatchFaceEditor;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.sleep.R$color;
import com.heytap.health.sleep.R$dimen;
import com.heytap.health.sleep.day.view.SleepScoreProgressView;
import com.heytap.wearable.support.watchface.common.utils.SysFontMode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Keep
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0007\u0018\u0000 O2\u00020\u0001:\u0001PB\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\r\u0010\u0005J\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u0019\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\u001bH\u0014¢\u0006\u0004\b\u001d\u0010\u001eJ5\u0010$\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\t2\u0006\u0010 \u001a\u00020\t2\u0006\u0010!\u001a\u00020\u00152\u0006\u0010\"\u001a\u00020\u00152\u0006\u0010#\u001a\u00020\u0015¢\u0006\u0004\b$\u0010%J\u0015\u0010'\u001a\u00020\f2\u0006\u0010'\u001a\u00020&¢\u0006\u0004\b'\u0010(R\u001c\u0010+\u001a\n **\u0004\u0018\u00010)0)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u0010.\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u00100\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0016\u00102\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00101R\u0016\u00103\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00101R\u0016\u00104\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00101R\u0016\u00105\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00101R\u0016\u00106\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0016\u00108\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0016\u0010:\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u00109R\u0016\u0010;\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u00109R\u0016\u0010<\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u00109R\u0016\u0010=\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u0016\u0010?\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010>R\u0016\u0010#\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010@R\u0014\u0010B\u001a\u00020A8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010CR\u0016\u0010D\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u00109R\u0016\u0010E\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u00109R\u0016\u0010F\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u00109R\u0016\u0010!\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010@R\u0016\u0010\"\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010@R\u0016\u0010G\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u00109R\u0014\u0010H\u001a\u00020\u000e8\u0002X\u0082D¢\u0006\u0006\n\u0004\bH\u00109R\u0016\u0010I\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u00109R\"\u0010J\u001a\u00020&8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010M\"\u0004\bN\u0010(¨\u0006Q"}, d2 = {"Lcom/heytap/health/sleep/day/view/SleepScoreProgressView;", "Landroid/view/View;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "initView", "", "circleNum", "", "getAniDuration", "(F)J", "Landroid/graphics/Paint;", "paint", "", "str", "Landroid/graphics/Rect;", "rect", "getTextHeight", "(Landroid/graphics/Paint;Ljava/lang/String;Landroid/graphics/Rect;)I", "Landroid/graphics/Canvas;", "canvas", "onDraw", "(Landroid/graphics/Canvas;)V", "maxProgress", "progress", "consumeKcalStr", "distanceStr", "noCurDataTip", "setData", "(IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "startAni", "(Z)V", "Landroid/graphics/Typeface;", "kotlin.jvm.PlatformType", CervicalMucusRecord.Sensation.MEDIUM, "Landroid/graphics/Typeface;", "Landroid/view/animation/PathInterpolator;", "pathInterpolator", "Landroid/view/animation/PathInterpolator;", "mPaintBg", "Landroid/graphics/Paint;", "mProgressPaint", "mShadowProgressPaint", "mTextPaint", "mTextSubPaint", "textRect", "Landroid/graphics/Rect;", "strokeWidth", UserInfo.SEX_FEMALE, "mTextSize", "mTextNoDataSize", "mSubTextSize", "mMaxProgress", "I", "mProgress", "Ljava/lang/String;", "Landroid/graphics/RectF;", "rectF", "Landroid/graphics/RectF;", "textYOffset", "textTop", "textSubPadding", "sweepAngle", "shadowPaddingAngle", "shadowOffsetRadius", "fill", "Z", "getFill", "()Z", "setFill", "Companion", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class SleepScoreProgressView extends View {
    private static final float CIRCLE_DEGREE = 360.0f;

    @NotNull
    private static final String TAG = "StepProgressView";

    @NotNull
    private String consumeKcalStr;

    @NotNull
    private String distanceStr;
    private boolean fill;
    private int mMaxProgress;

    @NotNull
    private Paint mPaintBg;
    private int mProgress;

    @NotNull
    private Paint mProgressPaint;

    @NotNull
    private Paint mShadowProgressPaint;
    private float mSubTextSize;
    private float mTextNoDataSize;

    @NotNull
    private Paint mTextPaint;
    private float mTextSize;

    @NotNull
    private Paint mTextSubPaint;
    private final Typeface medium;

    @NotNull
    private String noCurDataTip;

    @NotNull
    private final PathInterpolator pathInterpolator;

    @NotNull
    private final RectF rectF;
    private float shadowOffsetRadius;
    private final float shadowPaddingAngle;
    private float strokeWidth;
    private float sweepAngle;

    @NotNull
    private Rect textRect;
    private float textSubPadding;
    private float textTop;
    private float textYOffset;
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SleepScoreProgressView(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.medium = Typeface.create(SysFontMode.SYS_OPPO_SANS_MEDIUM, 0);
        this.pathInterpolator = new PathInterpolator(0.2f, 0.0f, 0.2f, 1.0f);
        this.mPaintBg = new Paint();
        this.mProgressPaint = new Paint();
        this.mShadowProgressPaint = new Paint();
        this.mTextPaint = new Paint();
        this.mTextSubPaint = new Paint();
        this.textRect = new Rect();
        this.mMaxProgress = 100;
        this.noCurDataTip = "";
        this.rectF = new RectF();
        this.consumeKcalStr = "";
        this.distanceStr = "";
        this.shadowPaddingAngle = 3.0f;
        this.shadowOffsetRadius = 2.0f;
        this.fill = true;
        initView(context);
    }

    private final long getAniDuration(float circleNum) {
        double d = circleNum;
        long j = (AudioStats.AUDIO_AMPLITUDE_NONE > d || d > 1.0d) ? d > 1.0d ? (long) (600.0f * circleNum) : 0L : 600L;
        if (j > C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS) {
            j = 3000;
        }
        Log.d(TAG, "getTimeDuration duration is " + j + " ,circleNum:" + circleNum);
        return j;
    }

    private final int getTextHeight(Paint paint, String str, Rect rect) {
        paint.getTextBounds(str, 0, str.length(), rect);
        return rect.height();
    }

    private final void initView(Context context) {
        this.strokeWidth = getResources().getDimension(R$dimen.health_sleep_progress_circle_stroke_width);
        this.shadowOffsetRadius = getResources().getDimension(R$dimen.health_sleep_progress_shadow_offset_radius);
        this.mTextSize = getResources().getDimension(R$dimen.health_sleep_progress_text_size);
        this.mTextNoDataSize = getResources().getDimension(R$dimen.health_sleep_progress_no_data_text_size);
        this.mSubTextSize = getResources().getDimension(R$dimen.health_sleep_progress_sub_text_size);
        this.textYOffset = getResources().getDimension(R$dimen.health_sleep_progress_text_y_offset);
        this.textTop = getResources().getDimension(R$dimen.health_sleep_progress_sub_text_top);
        this.textSubPadding = getResources().getDimension(R$dimen.health_sleep_progress_sub_text_padding);
        this.mPaintBg.setAntiAlias(true);
        Paint paint = this.mPaintBg;
        Paint.Cap cap = Paint.Cap.ROUND;
        paint.setStrokeCap(cap);
        this.mPaintBg.setColor(ContextCompat.getColor(context, R$color.health_sleep_progress_circle_bg));
        this.mPaintBg.setStrokeWidth(this.strokeWidth);
        Paint paint2 = this.mPaintBg;
        Paint.Align align = Paint.Align.CENTER;
        paint2.setTextAlign(align);
        Paint paint3 = this.mPaintBg;
        Paint.Style style = Paint.Style.STROKE;
        paint3.setStyle(style);
        this.mProgressPaint.setAntiAlias(true);
        this.mProgressPaint.setStrokeCap(cap);
        this.mProgressPaint.setColor(ContextCompat.getColor(context, R$color.health_sleep_7366FF));
        this.mProgressPaint.setStrokeWidth(this.strokeWidth);
        this.mProgressPaint.setStyle(style);
        this.mShadowProgressPaint.setAntiAlias(true);
        this.mShadowProgressPaint.setStrokeCap(cap);
        this.mShadowProgressPaint.setColor(ContextCompat.getColor(context, com.heytap.health.base.R$color.lib_base_card_white_bg));
        this.mShadowProgressPaint.setStrokeWidth(this.strokeWidth);
        this.mShadowProgressPaint.setStyle(style);
        this.mTextPaint.setAntiAlias(true);
        this.mTextPaint.setColor(ContextCompat.getColor(context, com.heytap.health.health_base.R$color.health_base_black));
        this.mTextPaint.setStrokeWidth(2.0f);
        this.mTextPaint.setTextSize(this.mTextSize);
        Paint paint4 = this.mTextPaint;
        Paint.Style style2 = Paint.Style.FILL;
        paint4.setStyle(style2);
        this.mTextPaint.setTextAlign(align);
        this.mTextPaint.setTypeface(this.medium);
        this.mTextSubPaint.setAntiAlias(true);
        this.mTextSubPaint.setColor(ContextCompat.getColor(context, com.heytap.health.health_base.R$color.health_base_black_55alpha));
        this.mTextSubPaint.setStrokeWidth(2.0f);
        this.mTextSubPaint.setTextSize(this.mSubTextSize);
        this.mTextSubPaint.setStyle(style2);
        this.mTextSubPaint.setTextAlign(align);
        this.mTextSubPaint.setTypeface(Typeface.DEFAULT);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startAni$lambda$0(SleepScoreProgressView sleepScoreProgressView, ValueAnimator valueAnimator, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        sleepScoreProgressView.sweepAngle = (((Float) animatedValue).floatValue() * CIRCLE_DEGREE) / sleepScoreProgressView.mMaxProgress;
        sleepScoreProgressView.invalidate();
    }

    public final boolean getFill() {
        return this.fill;
    }

    @Override // android.view.View
    public void onDraw(@NotNull Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        float f = 2;
        float width = getWidth() / 2.0f;
        float height = getHeight() / 2.0f;
        canvas.drawCircle(width, height, (getWidth() / 2.0f) - (this.strokeWidth / f), this.mPaintBg);
        if (this.mProgress <= 0 || this.mMaxProgress <= 0) {
            String str = this.noCurDataTip;
            this.mTextPaint.setTextSize(this.mTextNoDataSize);
            canvas.drawText(str, width, height + (getTextHeight(this.mTextPaint, str, this.textRect) / 2), this.mTextPaint);
            return;
        }
        RectF rectF = this.rectF;
        float f2 = this.strokeWidth;
        rectF.set(f2 / 2.0f, f2 / 2.0f, getWidth() - (this.strokeWidth / 2.0f), getWidth() - (this.strokeWidth / 2.0f));
        float f3 = this.sweepAngle;
        if (f3 <= 348.0f) {
            RectF rectF2 = this.rectF;
            float f4 = this.shadowPaddingAngle;
            canvas.drawArc(rectF2, (-90.0f) - f4, f3 + (f4 * f), false, this.mShadowProgressPaint);
            canvas.drawArc(this.rectF, -90.0f, this.sweepAngle, false, this.mProgressPaint);
        } else if (f3 < CIRCLE_DEGREE) {
            RectF rectF3 = this.rectF;
            float f5 = this.shadowPaddingAngle;
            canvas.drawArc(rectF3, (-90.0f) - f5, f5, false, this.mShadowProgressPaint);
            canvas.drawArc(this.rectF, -90.0f, 90.0f, false, this.mProgressPaint);
            canvas.drawArc(this.rectF, this.sweepAngle - 90.0f, this.shadowPaddingAngle, false, this.mShadowProgressPaint);
            canvas.drawArc(this.rectF, 0.0f, this.sweepAngle - 90.0f, false, this.mProgressPaint);
        } else {
            float f6 = f3 - (((int) (f3 / LiveWatchFaceEditor.DEFAULT_PREVIEW_SIZE)) * LiveWatchFaceEditor.DEFAULT_PREVIEW_SIZE);
            canvas.drawArc(this.rectF, -90.0f, CIRCLE_DEGREE, false, this.mProgressPaint);
            if (!this.fill) {
                float f7 = f6 - 90.0f;
                canvas.drawArc(this.rectF, f7, this.shadowPaddingAngle, false, this.mShadowProgressPaint);
                RectF rectF4 = this.rectF;
                float f8 = this.shadowPaddingAngle;
                float f9 = this.shadowOffsetRadius;
                canvas.drawArc(rectF4, (f7 - f8) - f9, f9 + f8, false, this.mProgressPaint);
            }
        }
        String strValueOf = String.valueOf(this.mProgress);
        this.mTextPaint.setTextSize(this.mTextSize);
        float textHeight = (height + (getTextHeight(this.mTextPaint, strValueOf, this.textRect) / 2)) - this.textYOffset;
        canvas.drawText(strValueOf, width, textHeight, this.mTextPaint);
        float textHeight2 = textHeight + getTextHeight(this.mTextSubPaint, this.consumeKcalStr, this.textRect) + this.textTop;
        canvas.drawText(this.consumeKcalStr, width, textHeight2, this.mTextSubPaint);
        canvas.drawText(this.distanceStr, width, textHeight2 + getTextHeight(this.mTextSubPaint, this.distanceStr, this.textRect) + this.textSubPadding, this.mTextSubPaint);
    }

    public final void setData(int maxProgress, int progress, @NotNull String consumeKcalStr, @NotNull String distanceStr, @NotNull String noCurDataTip) {
        Intrinsics.checkNotNullParameter(consumeKcalStr, "consumeKcalStr");
        Intrinsics.checkNotNullParameter(distanceStr, "distanceStr");
        Intrinsics.checkNotNullParameter(noCurDataTip, "noCurDataTip");
        this.mMaxProgress = maxProgress;
        this.mProgress = progress;
        this.consumeKcalStr = consumeKcalStr;
        this.distanceStr = distanceStr;
        this.noCurDataTip = noCurDataTip;
        this.sweepAngle = (progress * CIRCLE_DEGREE) / maxProgress;
        invalidate();
    }

    public final void setFill(boolean z) {
        this.fill = z;
    }

    public final void startAni(boolean startAni) {
        int i;
        int i2 = this.mProgress;
        if (i2 <= 0 || (i = this.mMaxProgress) <= 0) {
            invalidate();
            return;
        }
        if (!startAni) {
            this.sweepAngle = (i2 * CIRCLE_DEGREE) / i;
            invalidate();
            return;
        }
        float f = i2 / i;
        if (f > 3.0f) {
            f = (f % 1) + 2.0f;
        }
        final ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, i2);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.oplus.aiunit.vision.ibj
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                SleepScoreProgressView.startAni$lambda$0(this.i, valueAnimatorOfFloat, valueAnimator);
            }
        });
        valueAnimatorOfFloat.setDuration(getAniDuration(f));
        valueAnimatorOfFloat.setInterpolator(this.pathInterpolator);
        valueAnimatorOfFloat.start();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SleepScoreProgressView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.medium = Typeface.create(SysFontMode.SYS_OPPO_SANS_MEDIUM, 0);
        this.pathInterpolator = new PathInterpolator(0.2f, 0.0f, 0.2f, 1.0f);
        this.mPaintBg = new Paint();
        this.mProgressPaint = new Paint();
        this.mShadowProgressPaint = new Paint();
        this.mTextPaint = new Paint();
        this.mTextSubPaint = new Paint();
        this.textRect = new Rect();
        this.mMaxProgress = 100;
        this.noCurDataTip = "";
        this.rectF = new RectF();
        this.consumeKcalStr = "";
        this.distanceStr = "";
        this.shadowPaddingAngle = 3.0f;
        this.shadowOffsetRadius = 2.0f;
        this.fill = true;
        initView(context);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SleepScoreProgressView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.medium = Typeface.create(SysFontMode.SYS_OPPO_SANS_MEDIUM, 0);
        this.pathInterpolator = new PathInterpolator(0.2f, 0.0f, 0.2f, 1.0f);
        this.mPaintBg = new Paint();
        this.mProgressPaint = new Paint();
        this.mShadowProgressPaint = new Paint();
        this.mTextPaint = new Paint();
        this.mTextSubPaint = new Paint();
        this.textRect = new Rect();
        this.mMaxProgress = 100;
        this.noCurDataTip = "";
        this.rectF = new RectF();
        this.consumeKcalStr = "";
        this.distanceStr = "";
        this.shadowPaddingAngle = 3.0f;
        this.shadowOffsetRadius = 2.0f;
        this.fill = true;
        initView(context);
    }
}
