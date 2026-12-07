package com.coui.appcompat.searchhistory;

import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.drawable.RippleDrawable;
import android.view.MotionEvent;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.app.NotificationCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.coui.appcompat.searchhistory.COUIPressFeedbackImageView;
import com.google.android.material.chip.ChipDrawable;
import com.google.android.material.ripple.RippleUtils;
import com.heytap.databaseengine.model.UserInfo;
import com.oplus.aiunit.vision.yd2;
import com.support.chip.R$style;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\b\b\u0007\u0018\u0000 +2\u00020\u0001:\u0001,B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0013\u0010\u0012R\u0014\u0010\u0017\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0019\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u0018R\u0016\u0010\u001c\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0018\u0010 \u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010$\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010(\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010*\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010\u0018¨\u0006-"}, d2 = {"Lcom/coui/appcompat/searchhistory/COUIPressFeedbackImageView;", "Landroidx/appcompat/widget/AppCompatImageView;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "scaleValue", "", "setScale", "(F)V", "Landroid/view/MotionEvent;", NotificationCompat.CATEGORY_EVENT, "", "j", "(Landroid/view/MotionEvent;)Z", "animatorPressed", CmcdData.STREAMING_FORMAT_HLS, "(Z)V", "g", "Lcom/google/android/material/chip/ChipDrawable;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/google/android/material/chip/ChipDrawable;", "chipDrawable", "Z", "isNeedToDelayCancelScaleAnim", "k", UserInfo.SEX_FEMALE, "currentScale", "Landroid/animation/ValueAnimator;", CmcdData.STREAM_TYPE_LIVE, "Landroid/animation/ValueAnimator;", "scaleAnimator", "Lcom/oplus/aiunit/vision/yd2;", CmcdData.OBJECT_TYPE_MANIFEST, "Lcom/oplus/aiunit/vision/yd2;", "scaleAnimationInterpolator", "", "n", "[I", "location", "o", "mAnimatorPressed", TtmlNode.TAG_P, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "coui-support-searchhistory_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SuppressLint({"RestrictedApi", "ClickableViewAccessibility"})
/* loaded from: classes9.dex */
public final class COUIPressFeedbackImageView extends AppCompatImageView {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final ChipDrawable chipDrawable;

    /* renamed from: j, reason: from kotlin metadata */
    public boolean isNeedToDelayCancelScaleAnim;

    /* renamed from: k, reason: from kotlin metadata */
    public float currentScale;

    /* renamed from: l, reason: from kotlin metadata */
    @Nullable
    public ValueAnimator scaleAnimator;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final yd2 scaleAnimationInterpolator;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final int[] location;

    /* renamed from: o, reason: from kotlin metadata */
    public boolean mAnimatorPressed;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public COUIPressFeedbackImageView(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        ChipDrawable chipDrawableCreateFromAttributes = ChipDrawable.createFromAttributes(context, null, 0, R$style.Widget_COUI_Chip_Record);
        Intrinsics.checkNotNullExpressionValue(chipDrawableCreateFromAttributes, "createFromAttributes(con….Widget_COUI_Chip_Record)");
        this.chipDrawable = chipDrawableCreateFromAttributes;
        this.currentScale = 1.0f;
        this.scaleAnimationInterpolator = new yd2();
        this.location = new int[2];
        RippleDrawable rippleDrawable = new RippleDrawable(RippleUtils.sanitizeRippleDrawableColor(chipDrawableCreateFromAttributes.getRippleColor()), chipDrawableCreateFromAttributes, null);
        chipDrawableCreateFromAttributes.setUseCompatRipple(false);
        setBackground(rippleDrawable);
        setOnTouchListener(new View.OnTouchListener() { // from class: com.oplus.aiunit.vision.ve2
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return COUIPressFeedbackImageView.f(this.i, view, motionEvent);
            }
        });
    }

    public static final boolean f(COUIPressFeedbackImageView this$0, View view, MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullExpressionValue(motionEvent, "motionEvent");
        if (!this$0.j(motionEvent)) {
            this$0.mAnimatorPressed = false;
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            this$0.mAnimatorPressed = true;
            this$0.h(true);
        } else if (action == 1 || action == 3) {
            this$0.mAnimatorPressed = false;
            this$0.h(false);
        }
        return false;
    }

    public static final void i(COUIPressFeedbackImageView this$0, boolean z, ValueAnimator animator) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(animator, "animator");
        long currentPlayTime = animator.getCurrentPlayTime();
        Object animatedValue = animator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        this$0.currentScale = ((Float) animatedValue).floatValue();
        if (!this$0.isNeedToDelayCancelScaleAnim || !z || currentPlayTime <= animator.getDuration() * 0.8f) {
            this$0.setScale(this$0.currentScale);
        } else {
            animator.cancel();
            this$0.h(false);
        }
    }

    private final void setScale(float scaleValue) {
        float fCoerceAtLeast = RangesKt.coerceAtLeast(0.9f, RangesKt.coerceAtMost(1.0f, scaleValue));
        setScaleX(fCoerceAtLeast);
        setScaleY(fCoerceAtLeast);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(boolean animatorPressed) {
        boolean z;
        ValueAnimator valueAnimator;
        ValueAnimator valueAnimator2 = this.scaleAnimator;
        if (valueAnimator2 == null || valueAnimator2 == null) {
            return;
        }
        if (valueAnimator2.isRunning()) {
            if (!animatorPressed) {
                ValueAnimator valueAnimator3 = this.scaleAnimator;
                float currentPlayTime = valueAnimator3 != null ? valueAnimator3.getCurrentPlayTime() : 0L;
                ValueAnimator valueAnimator4 = this.scaleAnimator;
                z = currentPlayTime < ((float) (valueAnimator4 != null ? valueAnimator4.getDuration() : 0L)) * 0.8f;
            }
            this.isNeedToDelayCancelScaleAnim = z;
            if (z || (valueAnimator = this.scaleAnimator) == null) {
                return;
            }
            valueAnimator.cancel();
        }
    }

    public final void h(final boolean animatorPressed) {
        this.isNeedToDelayCancelScaleAnim = false;
        g(animatorPressed);
        if (this.isNeedToDelayCancelScaleAnim) {
            return;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(animatorPressed ? 1.0f : this.currentScale, animatorPressed ? 0.9f : 1.0f);
        this.scaleAnimator = valueAnimatorOfFloat;
        if (valueAnimatorOfFloat != null) {
            valueAnimatorOfFloat.setInterpolator(this.scaleAnimationInterpolator);
        }
        ValueAnimator valueAnimator = this.scaleAnimator;
        if (valueAnimator != null) {
            valueAnimator.setDuration(animatorPressed ? 200L : 340L);
        }
        ValueAnimator valueAnimator2 = this.scaleAnimator;
        if (valueAnimator2 != null) {
            valueAnimator2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.oplus.aiunit.vision.we2
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                    COUIPressFeedbackImageView.i(this.i, animatorPressed, valueAnimator3);
                }
            });
        }
        ValueAnimator valueAnimator3 = this.scaleAnimator;
        if (valueAnimator3 != null) {
            valueAnimator3.start();
        }
    }

    public final boolean j(MotionEvent event) {
        getLocationOnScreen(this.location);
        return event.getRawX() > ((float) this.location[0]) && event.getRawX() < ((float) (this.location[0] + getWidth())) && event.getRawY() > ((float) this.location[1]) && event.getRawY() < ((float) (this.location[1] + getHeight()));
    }
}
