package com.heytap.health.daily.view.drawable;

import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Region;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.PathInterpolator;
import androidx.camera.video.AudioStats;
import androidx.media3.common.C;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.google.android.libraries.wear.companion.watchfaces.editor.LiveWatchFaceEditor;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.daily.view.drawable.DailyActProgressView;
import com.oplus.aiunit.vision.f2b;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 B2\u00020\u0001:\u0001CB)\b\u0007\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0014¢\u0006\u0004\b\r\u0010\u000eJ5\u0010\u0015\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0012¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\f¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\f¢\u0006\u0004\b\u0019\u0010\u0018J\u0017\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001e\u0010\u000eR\u0016\u0010!\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010$\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010&\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010#R\u0014\u0010*\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010,\u001a\u00020'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010)R\u0016\u0010/\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0016\u00101\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u0010.R\u0016\u00103\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u0010.R\u001b\u00109\u001a\u0002048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R$\u0010A\u001a\u0004\u0018\u00010:8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@¨\u0006D"}, d2 = {"Lcom/heytap/health/daily/view/drawable/DailyActProgressView;", "Landroid/view/View;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Landroid/graphics/Canvas;", "canvas", "", "onDraw", "(Landroid/graphics/Canvas;)V", "color", "colorIn", "shadowColor", "", "progress", "padding", "e", "(IIIFF)V", "g", "()V", CmcdData.STREAMING_FORMAT_HLS, "rate", "", "d", "(F)J", "c", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "J", "duration", "j", UserInfo.SEX_FEMALE, "mSweepAngle", "k", "mPadding", "Landroid/graphics/RectF;", CmcdData.STREAM_TYPE_LIVE, "Landroid/graphics/RectF;", "mRect", CmcdData.OBJECT_TYPE_MANIFEST, "shadowRect", "n", "I", "mBackColor", "o", "mInBackColor", TtmlNode.TAG_P, "mShadowColor", "Landroid/graphics/Path;", "q", "Lkotlin/Lazy;", "getMPath", "()Landroid/graphics/Path;", "mPath", "Landroid/animation/ValueAnimator;", "r", "Landroid/animation/ValueAnimator;", "getMAnimator", "()Landroid/animation/ValueAnimator;", "setMAnimator", "(Landroid/animation/ValueAnimator;)V", "mAnimator", CmcdData.STREAMING_FORMAT_SS, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "daily_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SuppressLint({"AppCompatCustomView"})
/* loaded from: classes10.dex */
public final class DailyActProgressView extends View {

    @NotNull
    public static Paint t = new Paint(1);

    @NotNull
    public static Paint u;

    @NotNull
    public static Paint v;

    /* renamed from: i, reason: from kotlin metadata */
    public long duration;

    /* renamed from: j, reason: from kotlin metadata */
    public float mSweepAngle;

    /* renamed from: k, reason: from kotlin metadata */
    public float mPadding;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final RectF mRect;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public RectF shadowRect;

    /* renamed from: n, reason: from kotlin metadata */
    public int mBackColor;

    /* renamed from: o, reason: from kotlin metadata */
    public int mInBackColor;

    /* renamed from: p, reason: from kotlin metadata */
    public int mShadowColor;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final Lazy mPath;

    /* renamed from: r, reason: from kotlin metadata */
    @Nullable
    public ValueAnimator mAnimator;

    static {
        u = new Paint(1);
        v = new Paint(1);
        Paint paint = t;
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        Paint paint2 = t;
        Paint.Cap cap = Paint.Cap.ROUND;
        paint2.setStrokeCap(cap);
        Paint paint3 = new Paint(1);
        u = paint3;
        paint3.setStyle(style);
        u.setStrokeCap(cap);
        Paint paint4 = new Paint(1);
        v = paint4;
        paint4.setStyle(Paint.Style.FILL);
    }

    @JvmOverloads
    public DailyActProgressView(@Nullable Context context) {
        this(context, null, 0, 6, null);
    }

    public static final Path f() {
        return new Path();
    }

    private final Path getMPath() {
        return (Path) this.mPath.getValue();
    }

    public static final void i(DailyActProgressView dailyActProgressView, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        dailyActProgressView.mSweepAngle = ((Float) animatedValue).floatValue();
        dailyActProgressView.invalidate();
    }

    public final void c(Canvas canvas) {
        float f = this.mSweepAngle - 90.0f;
        double d = (f * 3.141592653589793d) / 180.0f;
        float f2 = 2;
        float fCenterY = this.mRect.centerY() + ((this.mRect.height() * ((float) Math.sin(d))) / f2);
        float fCenterX = this.mRect.centerX() + ((this.mRect.width() * ((float) Math.cos(d))) / f2);
        canvas.save();
        getMPath().reset();
        Path mPath = getMPath();
        float fCenterX2 = this.mRect.centerX();
        float fCenterY2 = this.mRect.centerY();
        float fHeight = (this.mRect.height() / f2) - this.mPadding;
        Path.Direction direction = Path.Direction.CW;
        mPath.addCircle(fCenterX2, fCenterY2, fHeight, direction);
        Path mPath2 = getMPath();
        Region.Op op = Region.Op.DIFFERENCE;
        canvas.clipPath(mPath2, op);
        getMPath().reset();
        getMPath().addCircle(this.mRect.centerX(), this.mRect.centerY(), (this.mRect.height() / f2) + this.mPadding, direction);
        canvas.clipPath(getMPath(), Region.Op.INTERSECT);
        getMPath().reset();
        RectF rectF = this.shadowRect;
        float f3 = this.mPadding;
        rectF.top = fCenterY - (f3 * f2);
        rectF.left = fCenterX - (f3 * f2);
        rectF.bottom = (f3 * f2) + fCenterY;
        rectF.right = (f3 * f2) + fCenterX;
        getMPath().reset();
        getMPath().addArc(this.shadowRect, f - 180, 180.0f);
        canvas.clipPath(getMPath(), op);
        canvas.drawCircle(fCenterX, fCenterY, this.mPadding, v);
        canvas.restore();
    }

    public final long d(float rate) {
        double d = rate;
        long j = (AudioStats.AUDIO_AMPLITUDE_NONE > d || d > 1.0d) ? d > 1.0d ? (long) (rate * 600.0f) : 0L : 600L;
        return j > C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS ? C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS : j;
    }

    public final void e(int color, int colorIn, int shadowColor, float progress, float padding) {
        if (progress > 3.0f) {
            progress = (progress % 1) + 2.0f;
        }
        f2b.o("DailyActProgressView", "color is:" + color + ",progress is:" + progress);
        this.mPadding = padding;
        this.mSweepAngle = ((float) LiveWatchFaceEditor.DEFAULT_PREVIEW_SIZE) * progress;
        this.duration = d(progress);
        this.mBackColor = color;
        this.mInBackColor = colorIn;
        this.mShadowColor = shadowColor;
    }

    public final void g() {
        float f = 2;
        t.setStrokeWidth(this.mPadding * f);
        u.setStrokeWidth(this.mPadding * f);
        t.setColor(this.mBackColor);
        u.setColor(this.mInBackColor);
        v.setColor(this.mShadowColor);
        v.setMaskFilter(new BlurMaskFilter(this.mPadding, BlurMaskFilter.Blur.OUTER));
    }

    @Nullable
    public final ValueAnimator getMAnimator() {
        return this.mAnimator;
    }

    public final void h() {
        float f = this.mSweepAngle;
        long j = this.duration;
        ValueAnimator valueAnimator = this.mAnimator;
        f2b.c("DailyActProgressView", "start mSweepAngle is " + f + " duration is " + j + " running is " + (valueAnimator != null ? Boolean.valueOf(valueAnimator.isRunning()) : null));
        ValueAnimator valueAnimator2 = this.mAnimator;
        if (valueAnimator2 == null || !valueAnimator2.isRunning()) {
            this.mAnimator = ValueAnimator.ofFloat(this.mSweepAngle).setDuration(this.duration);
            PathInterpolator pathInterpolator = new PathInterpolator(0.2f, 0.0f, 0.2f, 1.0f);
            ValueAnimator valueAnimator3 = this.mAnimator;
            if (valueAnimator3 != null) {
                valueAnimator3.setInterpolator(pathInterpolator);
            }
            ValueAnimator valueAnimator4 = this.mAnimator;
            if (valueAnimator4 != null) {
                valueAnimator4.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.oplus.aiunit.vision.xq4
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator5) {
                        DailyActProgressView.i(this.i, valueAnimator5);
                    }
                });
            }
            ValueAnimator valueAnimator5 = this.mAnimator;
            if (valueAnimator5 != null) {
                valueAnimator5.start();
            }
            invalidate();
        }
    }

    @Override // android.view.View
    public void onDraw(@NotNull Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        RectF rectF = this.mRect;
        float f = this.mPadding;
        rectF.top = f;
        rectF.left = f;
        rectF.right = getWidth() - this.mPadding;
        this.mRect.bottom = getHeight() - this.mPadding;
        g();
        canvas.drawArc(this.mRect, 360.0f, 360.0f, false, u);
        canvas.drawArc(this.mRect, -90.0f, this.mSweepAngle, false, t);
        if (this.mSweepAngle >= 334.0f) {
            c(canvas);
        }
        super.onDraw(canvas);
    }

    public final void setMAnimator(@Nullable ValueAnimator valueAnimator) {
        this.mAnimator = valueAnimator;
    }

    @JvmOverloads
    public DailyActProgressView(@Nullable Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
    }

    public /* synthetic */ DailyActProgressView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    @JvmOverloads
    public DailyActProgressView(@Nullable Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.duration = 466L;
        this.mRect = new RectF();
        this.shadowRect = new RectF();
        this.mPath = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.wq4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return DailyActProgressView.f();
            }
        });
    }
}
