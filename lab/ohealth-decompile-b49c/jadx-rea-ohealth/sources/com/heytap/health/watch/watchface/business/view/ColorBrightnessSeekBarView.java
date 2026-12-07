package com.heytap.health.watch.watchface.business.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.os.Build;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.app.NotificationCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.watch.watchface.R$string;
import com.heytap.health.watch.watchface.business.view.ColorBrightnessSeekBarView;
import com.oplus.aiunit.vision.kd2;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.ArraysKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u001a\b\u0007\u0018\u0000 \u008f\u00012\u00020\u0001:\u0004\u0090\u0001\u0091\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001c\u0010\u0012J\u001f\u0010 \u001a\u00020\u001f2\u0006\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u001e\u001a\u00020\u0013H\u0002¢\u0006\u0004\b \u0010!J\u0017\u0010#\u001a\u00020\u000e2\u0006\u0010\"\u001a\u00020\u0015H\u0002¢\u0006\u0004\b#\u0010$J'\u0010(\u001a\u00020\u00132\u0006\u0010%\u001a\u00020\u00132\u0006\u0010&\u001a\u00020\u00132\u0006\u0010'\u001a\u00020\u0013H\u0002¢\u0006\u0004\b(\u0010)J\u0017\u0010+\u001a\u00020\u00062\u0006\u0010*\u001a\u00020\u0013H\u0002¢\u0006\u0004\b+\u0010,J#\u0010.\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00130-2\u0006\u0010'\u001a\u00020\u0013H\u0002¢\u0006\u0004\b.\u0010/J\u0017\u00102\u001a\u00020\u000e2\b\u00101\u001a\u0004\u0018\u000100¢\u0006\u0004\b2\u00103J\u001d\u00106\u001a\u00020\u000e2\u0006\u00104\u001a\u00020\u00062\u0006\u00105\u001a\u00020\u0006¢\u0006\u0004\b6\u00107J\u001f\u00108\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b8\u0010\u0010J\u0017\u0010:\u001a\u00020\u000e2\b\u00109\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b:\u0010;J\u001f\u0010>\u001a\u00020\u000e2\u0006\u0010<\u001a\u00020\u00062\u0006\u0010=\u001a\u00020\u0006H\u0014¢\u0006\u0004\b>\u00107J\u0017\u0010A\u001a\u00020\u000e2\u0006\u0010@\u001a\u00020?H\u0014¢\u0006\u0004\bA\u0010BJ\u0017\u0010E\u001a\u00020\u00152\u0006\u0010D\u001a\u00020CH\u0016¢\u0006\u0004\bE\u0010FJ\u000f\u0010G\u001a\u00020\u0015H\u0016¢\u0006\u0004\bG\u0010HJ/\u0010M\u001a\u00020\u000e2\u0006\u0010I\u001a\u00020\u00062\u0006\u0010J\u001a\u00020\u00062\u0006\u0010K\u001a\u00020\u00062\u0006\u0010L\u001a\u00020\u0006H\u0014¢\u0006\u0004\bM\u0010NJ\u000f\u0010O\u001a\u00020\u000eH\u0014¢\u0006\u0004\bO\u0010\u0012R\u0014\u0010Q\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010PR\u0014\u0010R\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010PR\u0014\u0010S\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010PR\u0014\u0010T\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u0010PR\u0014\u0010U\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u0010PR\u0014\u0010V\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010PR\u0014\u0010W\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010PR\u0014\u0010X\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010PR\u0014\u0010Z\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010PR\u0014\u0010^\u001a\u00020[8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\\\u0010]R\u0014\u0010`\u001a\u00020[8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b_\u0010]R\u0014\u0010b\u001a\u00020[8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\ba\u0010]R\u0016\u0010e\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010dR\u0016\u0010g\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bf\u0010dR\u0016\u0010i\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010hR\u0018\u0010k\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010jR\u0018\u0010o\u001a\u0004\u0018\u00010l8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bm\u0010nR\u0016\u0010r\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bp\u0010qR\u0018\u0010u\u001a\u0004\u0018\u0001008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bs\u0010tR\u0016\u0010w\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bv\u0010qR\u0018\u0010{\u001a\u0004\u0018\u00010x8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\by\u0010zR\u0016\u0010}\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b|\u0010PR\u0019\u0010\u0080\u0001\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b~\u0010\u007fR\u0017\u0010\u0081\u0001\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010PR\u0016\u0010\u0083\u0001\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0082\u0001\u0010jR0\u0010\u0089\u0001\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u00068\u0006@FX\u0086\u000e¢\u0006\u0017\n\u0005\b\u0084\u0001\u0010d\u001a\u0006\b\u0085\u0001\u0010\u0086\u0001\"\u0006\b\u0087\u0001\u0010\u0088\u0001R\u0017\u0010\u008a\u0001\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010dR)\u0010\u008d\u0001\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u00068F@FX\u0086\u000e¢\u0006\u0010\u001a\u0006\b\u008b\u0001\u0010\u0086\u0001\"\u0006\b\u008c\u0001\u0010\u0088\u0001R\u0012\u0010\u008e\u0001\u001a\u00020\u00158F¢\u0006\u0006\u001a\u0004\bJ\u0010H¨\u0006\u0092\u0001"}, d2 = {"Lcom/heytap/health/watch/watchface/business/view/ColorBrightnessSeekBarView;", "Landroid/view/View;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "colors", "", "positions", "", "e", "([I[F)V", "f", "()V", "", "x", "", "fromUser", "n", "(FZ)V", "value", "o", "(IZ)Z", TtmlNode.TAG_P, "startX", "endX", "Landroid/graphics/Shader;", "g", "(FF)Landroid/graphics/Shader;", "pressed", "c", "(Z)V", TtmlNode.START, TtmlNode.END, "fraction", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(FFF)F", "brightnessFraction", "k", "(F)I", "Lkotlin/Pair;", "j", "(F)Lkotlin/Pair;", "Lcom/heytap/health/watch/watchface/business/view/ColorBrightnessSeekBarView$b;", "listener", "setOnSeekChangeListener", "(Lcom/heytap/health/watch/watchface/business/view/ColorBrightnessSeekBarView$b;)V", "startColor", "endColor", CmcdData.STREAM_TYPE_LIVE, "(II)V", CmcdData.OBJECT_TYPE_MANIFEST, "color", "setThumbBaseColor", "(Ljava/lang/Integer;)V", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "Landroid/graphics/Canvas;", "canvas", "onDraw", "(Landroid/graphics/Canvas;)V", "Landroid/view/MotionEvent;", NotificationCompat.CATEGORY_EVENT, "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "performClick", "()Z", "w", CmcdData.STREAMING_FORMAT_HLS, "oldw", "oldh", "onSizeChanged", "(IIII)V", "onDetachedFromWindow", UserInfo.SEX_FEMALE, "density", "trackHeightPx", "thumbDiameterPx", "thumbRadiusPx", "thumbStrokeWidthPx", "pressedThumbDiameterPx", "pressedThumbRadiusPx", "pressedThumbStrokeWidthPx", "q", "maxThumbRadiusPx", "Landroid/graphics/Paint;", "r", "Landroid/graphics/Paint;", "trackPaint", CmcdData.STREAMING_FORMAT_SS, "thumbPaint", "t", "thumbFillPaint", "u", "I", "gradientStartColor", "v", "gradientEndColor", "[I", "gradientColors", "[F", "gradientPositions", "Landroid/graphics/LinearGradient;", "y", "Landroid/graphics/LinearGradient;", "gradientShader", "z", "Z", "shaderDirty", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Lcom/heytap/health/watch/watchface/business/view/ColorBrightnessSeekBarView$b;", "seekListener", "B", "dragging", "Landroid/animation/ValueAnimator;", "C", "Landroid/animation/ValueAnimator;", "pressAnimator", "D", "pressFraction", ExifInterface.LONGITUDE_EAST, "Ljava/lang/Integer;", "thumbBaseColor", "thumbFractionForDraw", "G", "tempHsv", "H", "getMax", "()I", "setMax", "(I)V", "max", "currentProgress", "getProgress", "setProgress", "progress", "isTrackingTouch", "L", "b", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class ColorBrightnessSeekBarView extends View {
    public static final int M = 8;

    /* renamed from: A, reason: from kotlin metadata */
    @Nullable
    public b seekListener;

    /* renamed from: B, reason: from kotlin metadata */
    public boolean dragging;

    /* renamed from: C, reason: from kotlin metadata */
    @Nullable
    public ValueAnimator pressAnimator;

    /* renamed from: D, reason: from kotlin metadata */
    public float pressFraction;

    /* renamed from: E, reason: from kotlin metadata */
    @Nullable
    public Integer thumbBaseColor;

    /* renamed from: F, reason: from kotlin metadata */
    public float thumbFractionForDraw;

    /* renamed from: G, reason: from kotlin metadata */
    @NotNull
    public final float[] tempHsv;

    /* renamed from: H, reason: from kotlin metadata */
    public int max;

    /* renamed from: I, reason: from kotlin metadata */
    public int currentProgress;

    /* renamed from: i, reason: from kotlin metadata */
    public final float density;

    /* renamed from: j, reason: from kotlin metadata */
    public final float trackHeightPx;

    /* renamed from: k, reason: from kotlin metadata */
    public final float thumbDiameterPx;

    /* renamed from: l, reason: from kotlin metadata */
    public final float thumbRadiusPx;

    /* renamed from: m, reason: from kotlin metadata */
    public final float thumbStrokeWidthPx;

    /* renamed from: n, reason: from kotlin metadata */
    public final float pressedThumbDiameterPx;

    /* renamed from: o, reason: from kotlin metadata */
    public final float pressedThumbRadiusPx;

    /* renamed from: p, reason: from kotlin metadata */
    public final float pressedThumbStrokeWidthPx;

    /* renamed from: q, reason: from kotlin metadata */
    public final float maxThumbRadiusPx;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final Paint trackPaint;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public final Paint thumbPaint;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public final Paint thumbFillPaint;

    /* renamed from: u, reason: from kotlin metadata */
    public int gradientStartColor;

    /* renamed from: v, reason: from kotlin metadata */
    public int gradientEndColor;

    /* renamed from: w, reason: from kotlin metadata */
    @NotNull
    public int[] gradientColors;

    /* renamed from: x, reason: from kotlin metadata */
    @Nullable
    public float[] gradientPositions;

    /* renamed from: y, reason: from kotlin metadata */
    @Nullable
    public LinearGradient gradientShader;

    /* renamed from: z, reason: from kotlin metadata */
    public boolean shaderDirty;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J'\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\r\u0010\f¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lcom/heytap/health/watch/watchface/business/view/ColorBrightnessSeekBarView$b;", "", "Lcom/heytap/health/watch/watchface/business/view/ColorBrightnessSeekBarView;", "view", "", "progress", "", "fromUser", "", "c", "(Lcom/heytap/health/watch/watchface/business/view/ColorBrightnessSeekBarView;IZ)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/watch/watchface/business/view/ColorBrightnessSeekBarView;)V", "b", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface b {
        void a(@NotNull ColorBrightnessSeekBarView view);

        void b(@NotNull ColorBrightnessSeekBarView view);

        void c(@NotNull ColorBrightnessSeekBarView view, int progress, boolean fromUser);
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/heytap/health/watch/watchface/business/view/ColorBrightnessSeekBarView$c", "Landroid/animation/AnimatorListenerAdapter;", "Landroid/animation/Animator;", "animation", "", "onAnimationEnd", "(Landroid/animation/Animator;)V", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c extends AnimatorListenerAdapter {
        public final /* synthetic */ float j;

        public c(float f) {
            this.j = f;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            ColorBrightnessSeekBarView.this.pressFraction = this.j;
            ColorBrightnessSeekBarView.this.invalidate();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ColorBrightnessSeekBarView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static final void d(ColorBrightnessSeekBarView colorBrightnessSeekBarView, ValueAnimator animator) {
        Intrinsics.checkNotNullParameter(animator, "animator");
        Object animatedValue = animator.getAnimatedValue();
        Float f = animatedValue instanceof Float ? (Float) animatedValue : null;
        colorBrightnessSeekBarView.pressFraction = f != null ? f.floatValue() : colorBrightnessSeekBarView.pressFraction;
        colorBrightnessSeekBarView.invalidate();
    }

    public final void c(boolean pressed) {
        float f = pressed ? 1.0f : 0.0f;
        if (f == this.pressFraction) {
            return;
        }
        ValueAnimator valueAnimator = this.pressAnimator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.pressFraction, f);
        valueAnimatorOfFloat.setDuration(pressed ? 150L : 120L);
        valueAnimatorOfFloat.setInterpolator(new kd2());
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.oplus.aiunit.vision.if3
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                ColorBrightnessSeekBarView.d(this.i, valueAnimator2);
            }
        });
        valueAnimatorOfFloat.addListener(new c(f));
        valueAnimatorOfFloat.start();
        this.pressAnimator = valueAnimatorOfFloat;
    }

    public final void e(int[] colors, float[] positions) {
        boolean zEquals;
        float[] fArrCopyOf;
        boolean zEquals2 = Arrays.equals(this.gradientColors, colors);
        float[] fArr = this.gradientPositions;
        if (fArr == null && positions == null) {
            zEquals = true;
        } else if (fArr == null || positions == null) {
            zEquals = false;
        } else {
            Intrinsics.checkNotNull(fArr);
            zEquals = Arrays.equals(fArr, positions);
        }
        if (!zEquals2 || !zEquals || this.gradientShader == null || this.shaderDirty) {
            this.gradientStartColor = ArraysKt.first(colors);
            this.gradientEndColor = ArraysKt.last(colors);
            int[] iArrCopyOf = Arrays.copyOf(colors, colors.length);
            Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(...)");
            this.gradientColors = iArrCopyOf;
            if (positions != null) {
                fArrCopyOf = Arrays.copyOf(positions, positions.length);
                Intrinsics.checkNotNullExpressionValue(fArrCopyOf, "copyOf(...)");
            } else {
                fArrCopyOf = null;
            }
            this.gradientPositions = fArrCopyOf;
            f();
            invalidate();
            postInvalidateOnAnimation();
        }
    }

    public final void f() {
        this.gradientShader = null;
        this.trackPaint.setShader(null);
        this.shaderDirty = true;
    }

    public final Shader g(float startX, float endX) {
        float[] fArrCopyOf;
        LinearGradient linearGradient = this.gradientShader;
        if (!this.shaderDirty && linearGradient != null) {
            return linearGradient;
        }
        int[] iArr = this.gradientColors;
        int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length);
        Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(...)");
        float[] fArr = this.gradientPositions;
        if (fArr != null) {
            fArrCopyOf = Arrays.copyOf(fArr, fArr.length);
            Intrinsics.checkNotNullExpressionValue(fArrCopyOf, "copyOf(...)");
        } else {
            fArrCopyOf = null;
        }
        LinearGradient linearGradient2 = new LinearGradient(startX, 0.0f, endX, 0.0f, iArrCopyOf, fArrCopyOf, Shader.TileMode.CLAMP);
        this.gradientShader = linearGradient2;
        this.shaderDirty = false;
        return linearGradient2;
    }

    public final int getMax() {
        return this.max;
    }

    /* renamed from: getProgress, reason: from getter */
    public final int getCurrentProgress() {
        return this.currentProgress;
    }

    /* renamed from: h, reason: from getter */
    public final boolean getDragging() {
        return this.dragging;
    }

    public final float i(float start, float end, float fraction) {
        return start + ((end - start) * RangesKt.coerceIn(fraction, 0.0f, 1.0f));
    }

    public final Pair<Float, Float> j(float fraction) {
        Float fValueOf = Float.valueOf(1.0f);
        float fCoerceIn = RangesKt.coerceIn(fraction, 0.0f, 1.0f);
        return fCoerceIn <= 0.5f ? new Pair<>(fValueOf, Float.valueOf((RangesKt.coerceIn(fCoerceIn / 0.5f, 0.0f, 1.0f) * 0.8f) + 0.2f)) : new Pair<>(Float.valueOf(1.0f - (RangesKt.coerceIn((fCoerceIn - 0.5f) / 0.5f, 0.0f, 1.0f) * 0.8f)), fValueOf);
    }

    public final int k(float brightnessFraction) {
        Integer num = this.thumbBaseColor;
        if (num == null) {
            return -4210753;
        }
        int iIntValue = num.intValue();
        Color.colorToHSV(iIntValue, this.tempHsv);
        Pair<Float, Float> pairJ = j(brightnessFraction);
        float fFloatValue = pairJ.component1().floatValue();
        float fFloatValue2 = pairJ.component2().floatValue();
        float[] fArr = this.tempHsv;
        fArr[1] = fFloatValue;
        fArr[2] = fFloatValue2;
        return Color.HSVToColor(Color.alpha(iIntValue), this.tempHsv);
    }

    public final void l(int startColor, int endColor) {
        e(new int[]{startColor, endColor}, null);
    }

    public final void m(@NotNull int[] colors, @Nullable float[] positions) {
        Intrinsics.checkNotNullParameter(colors, "colors");
        if (colors.length < 2) {
            return;
        }
        if (positions == null || positions.length == colors.length) {
            e(colors, positions);
        }
    }

    public final void n(float x, boolean fromUser) {
        float paddingLeft = getPaddingLeft() + this.maxThumbRadiusPx;
        float width = (getWidth() - getPaddingRight()) - this.maxThumbRadiusPx;
        if (width <= paddingLeft) {
            return;
        }
        float fCoerceIn = RangesKt.coerceIn((x - paddingLeft) / (width - paddingLeft), 0.0f, 1.0f);
        int iRoundToInt = MathKt.roundToInt(this.max * fCoerceIn);
        this.thumbFractionForDraw = fCoerceIn;
        if (o(iRoundToInt, fromUser)) {
            return;
        }
        invalidate();
    }

    public final boolean o(int value, boolean fromUser) {
        int iCoerceIn;
        if ((this.dragging && !fromUser) || (iCoerceIn = RangesKt.coerceIn(value, 0, this.max)) == this.currentProgress) {
            return false;
        }
        this.currentProgress = iCoerceIn;
        if (!this.dragging) {
            this.thumbFractionForDraw = iCoerceIn / this.max;
        }
        p();
        invalidate();
        b bVar = this.seekListener;
        if (bVar == null) {
            return true;
        }
        bVar.c(this, iCoerceIn, fromUser);
        return true;
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        ValueAnimator valueAnimator = this.pressAnimator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.pressAnimator = null;
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public void onDraw(@NotNull Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        float paddingLeft = getPaddingLeft() + this.maxThumbRadiusPx;
        float width = (getWidth() - getPaddingRight()) - this.maxThumbRadiusPx;
        if (width <= paddingLeft) {
            return;
        }
        float height = getHeight() / 2.0f;
        float f = this.trackHeightPx;
        float f2 = height - (f / 2.0f);
        float f3 = height + (f / 2.0f);
        this.trackPaint.setShader(g(paddingLeft, width));
        float f4 = this.trackHeightPx;
        canvas.drawRoundRect(paddingLeft, f2, width, f3, f4 / 2.0f, f4 / 2.0f, this.trackPaint);
        this.trackPaint.setShader(null);
        float fCoerceIn = RangesKt.coerceIn(this.thumbFractionForDraw, 0.0f, 1.0f);
        float f5 = paddingLeft + ((width - paddingLeft) * fCoerceIn);
        float fI = i(this.thumbStrokeWidthPx, this.pressedThumbStrokeWidthPx, this.pressFraction);
        float fI2 = i(this.thumbRadiusPx, this.pressedThumbRadiusPx, this.pressFraction);
        float fCoerceAtLeast = RangesKt.coerceAtLeast(fI2 - fI, 0.0f);
        this.thumbFillPaint.setColor(k(fCoerceIn));
        canvas.drawCircle(f5, height, fCoerceAtLeast, this.thumbFillPaint);
        this.thumbPaint.setStrokeWidth(fI);
        canvas.drawCircle(f5, height, fI2 - (fI / 2.0f), this.thumbPaint);
    }

    @Override // android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        setMeasuredDimension(View.resolveSize(getSuggestedMinimumWidth(), widthMeasureSpec), View.resolveSize(MathKt.roundToInt(Math.max(this.thumbDiameterPx, this.pressedThumbDiameterPx)) + getPaddingTop() + getPaddingBottom(), heightMeasureSpec));
    }

    @Override // android.view.View
    public void onSizeChanged(int w, int h, int oldw, int oldh) {
        super.onSizeChanged(w, h, oldw, oldh);
        f();
    }

    @Override // android.view.View
    public boolean onTouchEvent(@NotNull MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!isEnabled()) {
            return false;
        }
        int actionMasked = event.getActionMasked();
        if (actionMasked == 0) {
            ViewParent parent = getParent();
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
            this.dragging = true;
            c(true);
            b bVar = this.seekListener;
            if (bVar != null) {
                bVar.a(this);
            }
            n(event.getX(), true);
            return true;
        }
        if (actionMasked == 1) {
            if (!this.dragging) {
                return false;
            }
            n(event.getX(), true);
            this.dragging = false;
            p();
            c(false);
            b bVar2 = this.seekListener;
            if (bVar2 != null) {
                bVar2.b(this);
            }
            performClick();
            return true;
        }
        if (actionMasked == 2) {
            if (!this.dragging) {
                return false;
            }
            n(event.getX(), true);
            return true;
        }
        if (actionMasked != 3) {
            return super.onTouchEvent(event);
        }
        if (!this.dragging) {
            return false;
        }
        this.dragging = false;
        p();
        c(false);
        b bVar3 = this.seekListener;
        if (bVar3 != null) {
            bVar3.b(this);
        }
        return true;
    }

    public final void p() {
        if (this.dragging) {
            return;
        }
        CharSequence contentDescription = getContentDescription();
        if (contentDescription == null || contentDescription.length() == 0) {
            setContentDescription(getContext().getString(R$string.watch_face_color_brightness_seekbar_cd));
        }
        if (Build.VERSION.SDK_INT >= 30) {
            setStateDescription(getContext().getString(R$string.watch_face_color_brightness_seekbar_state, Integer.valueOf(this.currentProgress)));
        }
    }

    @Override // android.view.View
    public boolean performClick() {
        super.performClick();
        return true;
    }

    public final void setMax(int i) {
        int iCoerceAtLeast = RangesKt.coerceAtLeast(i, 1);
        if (this.max == iCoerceAtLeast) {
            return;
        }
        this.max = iCoerceAtLeast;
        int i2 = this.currentProgress;
        if (i2 > iCoerceAtLeast) {
            o(iCoerceAtLeast, false);
        } else {
            this.thumbFractionForDraw = i2 / iCoerceAtLeast;
            invalidate();
        }
    }

    public final void setOnSeekChangeListener(@Nullable b listener) {
        this.seekListener = listener;
    }

    public final void setProgress(int i) {
        o(i, false);
    }

    public final void setThumbBaseColor(@Nullable Integer color) {
        if (Intrinsics.areEqual(this.thumbBaseColor, color)) {
            return;
        }
        this.thumbBaseColor = color;
        invalidate();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ColorBrightnessSeekBarView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ ColorBrightnessSeekBarView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ColorBrightnessSeekBarView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        float f = getResources().getDisplayMetrics().density;
        this.density = f;
        this.trackHeightPx = 20.0f * f;
        float f2 = 28.0f * f;
        this.thumbDiameterPx = f2;
        float f3 = f2 / 2.0f;
        this.thumbRadiusPx = f3;
        float f4 = 3.0f * f;
        this.thumbStrokeWidthPx = f4;
        float f5 = 32.0f * f;
        this.pressedThumbDiameterPx = f5;
        float f6 = f5 / 2.0f;
        this.pressedThumbRadiusPx = f6;
        this.pressedThumbStrokeWidthPx = f * 4.0f;
        this.maxThumbRadiusPx = Math.max(f3, f6);
        Paint paint = new Paint(1);
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        paint.setDither(true);
        this.trackPaint = paint;
        Paint paint2 = new Paint(1);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(f4);
        paint2.setColor(-1);
        this.thumbPaint = paint2;
        Paint paint3 = new Paint(1);
        paint3.setStyle(style);
        paint3.setColor(-4210753);
        this.thumbFillPaint = paint3;
        this.gradientStartColor = -14540254;
        this.gradientEndColor = -4210753;
        this.gradientColors = new int[]{-14540254, -4210753};
        this.shaderDirty = true;
        this.thumbFractionForDraw = 1.0f;
        this.tempHsv = new float[3];
        this.max = 100;
        this.currentProgress = 100;
        p();
        setLayerType(1, null);
    }
}
