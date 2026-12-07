package com.coui.appcompat.lockview;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.animation.PathInterpolator;
import androidx.annotation.NonNull;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.customview.widget.ExploreByTouchHelper;
import com.oplus.aiunit.vision.cc2;
import com.oplus.aiunit.vision.fc2;
import com.oplus.aiunit.vision.hdo;
import com.oplus.aiunit.vision.md2;
import com.oplus.aiunit.vision.zb2;
import com.support.lockview.R$attr;
import com.support.lockview.R$string;
import com.support.lockview.R$style;
import com.support.lockview.R$styleable;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes9.dex */
public class COUISimpleLock extends View {
    public static final int DEFAULTTYPE = 0;
    private static final int FOURCIRCLE = 4;
    private static final int FOURINTERVAL = 3;
    private static final int SIXCIRCLE = 6;
    public static final int SIXCIRCLETYPE = 1;
    private static final int SIXINTERVAL = 5;
    private static final String TAG = "COUISimpleLock";
    private final int ADD_ANIMATION;
    private final int CLEAR_ALL_ANIMATION;
    private final float[] DELAY_FOUR;
    private final float[] DELAY_SIX;
    private final int DELETE_ANIMATION;
    private final int DRAW_ALL_ANIMATION;
    private final int FAILED_ANIMATION;
    private final int FALL_HEIGHT;
    private final int FALL_SPEED;
    private final int MORPHING_FILLED_TO_OUTLINED_TIME;
    private final int MORPHING_OUTLINED_TO_FILLED_TIME;
    private final int SHAKE_AND_FALL_TIME;
    private final float[] SHAKE_X_POINT;
    private int animationMode;
    private boolean fail_lastDraw;
    private boolean fto_lastDraw;
    private boolean isFingerprintMode;
    private ValueAnimator mAddAnimator;
    private int mCodeImageStart;
    public int mCodeNumber;
    private int mContentHeight;
    private int mContentWidth;
    private Context mContext;
    private String mDecription;
    private ValueAnimator mDeleteAnimator;
    private PathInterpolator mDeleteAnimatorInterpolator;
    private boolean mDrawFailedAnimation;
    private Drawable mDrawable;
    private int mDrawableHeight;
    private int mDrawableWidth;
    private Animator mFailedAnimator;
    private Drawable mFilledRectangleDrawable;
    private boolean mIsLinearMotorVersion;
    private boolean mIsVibrator;
    private LinkedList<String> mNumberStrList;
    private int mOpacity;
    private Drawable mOutlinedRectangleDrawable;
    private int mRectangleNum;
    private int mRectanglePadding;
    private int mRectangleType;
    private int mRectanglesNumber;
    private int mRectanglesWidth;
    private float mScaleX;
    private float mScaleY;
    private int mStyle;
    private SimpleLockTouchHelper mTouchHelper;
    private float mTransitionX;
    private float mTransitionY;
    private boolean otf_lastDraw;

    public final class SimpleLockTouchHelper extends ExploreByTouchHelper {
        private Rect mTempRect;

        public SimpleLockTouchHelper(View view) {
            super(view);
            this.mTempRect = new Rect();
        }

        public CharSequence getItemDescription(int i) {
            if (COUISimpleLock.this.mDecription == null || COUISimpleLock.this.mNumberStrList == null) {
                return SimpleLockTouchHelper.class.getSimpleName();
            }
            COUISimpleLock cOUISimpleLock = COUISimpleLock.this;
            cOUISimpleLock.mDecription = cOUISimpleLock.mDecription.replace('y', String.valueOf(COUISimpleLock.this.mRectangleNum).charAt(0));
            return COUISimpleLock.this.mDecription.replace('x', String.valueOf(COUISimpleLock.this.mNumberStrList.size()).charAt(0));
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        public int getVirtualViewAt(float f, float f2) {
            return (f < 0.0f || f > ((float) COUISimpleLock.this.mContentWidth) || f2 < 0.0f || f2 > ((float) COUISimpleLock.this.mDrawableHeight)) ? -2 : 0;
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        public void getVisibleVirtualViews(List<Integer> list) {
            list.add(0);
        }

        public boolean onItemClicked(int i) {
            sendEventForVirtualView(i, 1);
            return false;
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        public boolean onPerformActionForVirtualView(int i, int i2, Bundle bundle) {
            if (i2 != 16) {
                return false;
            }
            return onItemClicked(i);
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        public void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            super.onPopulateAccessibilityEvent(view, accessibilityEvent);
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        public void onPopulateEventForVirtualView(int i, AccessibilityEvent accessibilityEvent) {
            accessibilityEvent.getText().add(getItemDescription(i));
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        public void onPopulateNodeForVirtualView(int i, @NonNull AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            accessibilityNodeInfoCompat.setContentDescription(getItemDescription(i));
            accessibilityNodeInfoCompat.addAction(16);
            setRectBounds(i, this.mTempRect);
            accessibilityNodeInfoCompat.setBoundsInParent(this.mTempRect);
        }

        public void setRectBounds(int i, Rect rect) {
            if (i < 0 || i >= 1) {
                return;
            }
            rect.set(0, 0, COUISimpleLock.this.mContentWidth, COUISimpleLock.this.mDrawableHeight);
        }
    }

    public COUISimpleLock(Context context) {
        this(context, null);
    }

    private ValueAnimator createMorphingAnimationFilledToOutLined() {
        ValueAnimator valueAnimator = this.mDeleteAnimator;
        if (valueAnimator != null) {
            return valueAnimator;
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(255, 0);
        this.mDeleteAnimator = valueAnimatorOfInt;
        valueAnimatorOfInt.setInterpolator(this.mDeleteAnimatorInterpolator);
        this.mDeleteAnimator.setDuration(230L);
        this.mDeleteAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.coui.appcompat.lockview.COUISimpleLock.3
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator2) {
                COUISimpleLock.this.setOpacity(((Integer) valueAnimator2.getAnimatedValue()).intValue());
                COUISimpleLock.this.invalidate();
            }
        });
        this.mDeleteAnimator.addListener(new Animator.AnimatorListener() { // from class: com.coui.appcompat.lockview.COUISimpleLock.4
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                COUISimpleLock.this.fto_lastDraw = true;
                COUISimpleLock.this.invalidate();
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                COUISimpleLock.this.fto_lastDraw = false;
            }
        });
        return this.mDeleteAnimator;
    }

    private ValueAnimator createMorphingAnimationOutLinedToFilled() {
        ValueAnimator valueAnimator = this.mAddAnimator;
        if (valueAnimator != null) {
            return valueAnimator;
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, 255);
        this.mAddAnimator = valueAnimatorOfInt;
        valueAnimatorOfInt.setDuration(230L);
        this.mAddAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.coui.appcompat.lockview.COUISimpleLock.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator2) {
                COUISimpleLock.this.setOpacity(((Integer) valueAnimator2.getAnimatedValue()).intValue());
                COUISimpleLock.this.invalidate();
            }
        });
        this.mAddAnimator.addListener(new Animator.AnimatorListener() { // from class: com.coui.appcompat.lockview.COUISimpleLock.2
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                COUISimpleLock.this.otf_lastDraw = true;
                COUISimpleLock.this.invalidate();
                if (COUISimpleLock.this.mDrawFailedAnimation) {
                    if (COUISimpleLock.this.mFailedAnimator != null && COUISimpleLock.this.mFailedAnimator.isRunning()) {
                        COUISimpleLock.this.otf_lastDraw = false;
                        return;
                    }
                    COUISimpleLock.this.animationMode = 5;
                    COUISimpleLock cOUISimpleLock = COUISimpleLock.this;
                    cOUISimpleLock.mFailedAnimator = cOUISimpleLock.createFailedAnimator();
                    COUISimpleLock.this.mFailedAnimator.start();
                    COUISimpleLock.this.mIsVibrator = true;
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                COUISimpleLock.this.otf_lastDraw = false;
            }
        });
        return this.mAddAnimator;
    }

    private void drawAllCodeAnimation(Canvas canvas, int i) {
        int i2 = this.mCodeImageStart;
        int i3 = this.mDrawableHeight;
        if (this.otf_lastDraw) {
            drawPreviousState(canvas, this.mCodeNumber);
            this.animationMode = 0;
            return;
        }
        int iJudgeType = judgeType();
        int i4 = i2;
        int i5 = 0;
        while (i5 < iJudgeType) {
            int i6 = i4 + this.mDrawableWidth;
            COUISimpleLock cOUISimpleLock = this;
            Canvas canvas2 = canvas;
            cOUISimpleLock.drawOutLinedRectangle(canvas2, i4, 0, i6, i3);
            if (i5 <= i) {
                cOUISimpleLock.drawFilledRectangle(canvas2, i4, 0, i6, i3);
            }
            if (i5 > i) {
                cOUISimpleLock.drawFilledRectangle(canvas2, 0, i4, i6, i3, cOUISimpleLock.mOpacity);
            }
            i4 = i6 + cOUISimpleLock.mRectanglePadding;
            i5++;
            this = cOUISimpleLock;
            canvas = canvas2;
        }
    }

    private void drawClearAllAnimation(Canvas canvas, int i) {
        int i2 = this.mCodeImageStart;
        int i3 = this.mDrawableHeight;
        if (this.fto_lastDraw) {
            drawPreviousState(canvas, this.mCodeNumber);
            this.animationMode = 0;
            return;
        }
        int iJudgeType = judgeType();
        int i4 = i2;
        int i5 = 0;
        while (i5 < iJudgeType) {
            int i6 = i4 + this.mDrawableWidth;
            COUISimpleLock cOUISimpleLock = this;
            Canvas canvas2 = canvas;
            cOUISimpleLock.drawOutLinedRectangle(canvas2, i4, 0, i6, i3);
            if (i5 <= i) {
                cOUISimpleLock.drawFilledRectangleWithAlphaChange(canvas2, 0, i4, i6, i3, cOUISimpleLock.mOpacity);
            }
            i4 = i6 + cOUISimpleLock.mRectanglePadding;
            i5++;
            this = cOUISimpleLock;
            canvas = canvas2;
        }
    }

    private void drawFailedAnimation(Canvas canvas, int i) {
        int i2 = this.mCodeImageStart;
        int i3 = this.mDrawableHeight;
        if (this.fail_lastDraw) {
            this.animationMode = 0;
            this.mDrawFailedAnimation = false;
            this.mCodeNumber = -1;
            drawPreviousState(canvas, -1);
            return;
        }
        int iJudgeType = judgeType();
        int i4 = i2;
        int i5 = 0;
        while (i5 < iJudgeType) {
            int i6 = i4 + this.mDrawableWidth;
            COUISimpleLock cOUISimpleLock = this;
            Canvas canvas2 = canvas;
            cOUISimpleLock.drawOutLinedRectangleShake(canvas2, 0, i4, i6, i3, 0.0f, 0.0f);
            if (i5 <= i) {
                cOUISimpleLock.drawFilledRectangleShakeAndFall(canvas2, 0, i4, i6, i3, 0.0f, 0.0f, i5);
            }
            i4 = i4 + cOUISimpleLock.mDrawableWidth + cOUISimpleLock.mRectanglePadding;
            i5++;
            this = cOUISimpleLock;
            canvas = canvas2;
        }
    }

    private void drawFilledRectangle(Canvas canvas, int i, int i2, int i3, int i4) {
        Drawable drawableNewDrawable = this.mFilledRectangleDrawable.getConstantState().newDrawable();
        this.mDrawable = drawableNewDrawable;
        float f = this.mTransitionX;
        drawableNewDrawable.setBounds((int) (i + f), i2, (int) (i3 + f), i4);
        this.mDrawable.draw(canvas);
    }

    private void drawFilledRectangleShakeAndFall(Canvas canvas, int i, int i2, int i3, int i4, float f, float f2, int i5) {
        this.mDrawable = this.mFilledRectangleDrawable.getConstantState().newDrawable();
        float f3 = this.mTransitionX;
        this.mDrawable.setBounds((int) (i2 + f3), (int) (i + getDelayFallHeight(i5, this.mTransitionY)), (int) (i3 + f3), (int) (i4 + getDelayFallHeight(i5, this.mTransitionY)));
        int delayFallHeight = (int) ((1.0f - (getDelayFallHeight(i5, this.mTransitionY) / 150.0f)) * 140.0f);
        Drawable drawable = this.mDrawable;
        if (delayFallHeight <= 0) {
            delayFallHeight = 0;
        }
        drawable.setAlpha(delayFallHeight);
        this.mDrawable.draw(canvas);
    }

    private void drawFilledRectangleWithAlphaChange(Canvas canvas, int i, int i2, int i3, int i4, int i5) {
        Drawable drawableNewDrawable = this.mFilledRectangleDrawable.getConstantState().newDrawable();
        this.mDrawable = drawableNewDrawable;
        float f = this.mTransitionX;
        drawableNewDrawable.setBounds((int) (i2 + f), i, (int) (i3 + f), i4);
        this.mDrawable.setAlpha(i5);
        this.mDrawable.draw(canvas);
    }

    private void drawFilledToOutLined(Canvas canvas, int i) {
        int i2 = this.mCodeImageStart;
        int i3 = this.mDrawableHeight;
        if (this.fto_lastDraw) {
            this.animationMode = 0;
            drawPreviousState(canvas, this.mCodeNumber);
            return;
        }
        int iJudgeType = judgeType();
        int i4 = i2;
        int i5 = 0;
        while (i5 < iJudgeType) {
            int i6 = i4 + this.mDrawableWidth;
            COUISimpleLock cOUISimpleLock = this;
            Canvas canvas2 = canvas;
            cOUISimpleLock.drawOutLinedRectangle(canvas2, i4, 0, i6, i3);
            if (i5 < i) {
                cOUISimpleLock.drawFilledRectangle(canvas2, i4, 0, i6, i3);
            }
            if (i5 == i) {
                cOUISimpleLock.drawFilledRectangleWithAlphaChange(canvas2, 0, i4, i6, i3, cOUISimpleLock.mOpacity);
            }
            i4 = i6 + cOUISimpleLock.mRectanglePadding;
            i5++;
            this = cOUISimpleLock;
            canvas = canvas2;
        }
    }

    private void drawOutLinedRectangle(Canvas canvas, int i, int i2, int i3, int i4) {
        Drawable drawableNewDrawable = this.mOutlinedRectangleDrawable.getConstantState().newDrawable();
        this.mDrawable = drawableNewDrawable;
        float f = this.mTransitionX;
        drawableNewDrawable.setBounds((int) (i + f), i2, (int) (i3 + f), i4);
        this.mDrawable.draw(canvas);
    }

    private void drawOutLinedRectangleShake(Canvas canvas, int i, int i2, int i3, int i4, float f, float f2) {
        Drawable drawableNewDrawable = this.mOutlinedRectangleDrawable.getConstantState().newDrawable();
        this.mDrawable = drawableNewDrawable;
        float f3 = this.mTransitionX;
        drawableNewDrawable.setBounds((int) (i2 + f3), i, (int) (i3 + f3), i4);
        this.mDrawable.draw(canvas);
    }

    private void drawOutLinedToFilled(Canvas canvas, int i) {
        int i2 = this.mCodeImageStart;
        int i3 = this.mDrawableHeight;
        if (this.otf_lastDraw) {
            this.animationMode = 0;
            drawPreviousState(canvas, this.mCodeNumber);
            return;
        }
        int iJudgeType = judgeType();
        int i4 = i2;
        int i5 = 0;
        while (i5 < iJudgeType) {
            int i6 = i4 + this.mDrawableWidth;
            int i7 = 0;
            COUISimpleLock cOUISimpleLock = this;
            Canvas canvas2 = canvas;
            cOUISimpleLock.drawOutLinedRectangle(canvas2, i4, 0, i6, i3);
            if (i5 < i) {
                cOUISimpleLock.drawFilledRectangle(canvas2, i4, 0, i6, i3);
            }
            if (i5 == i) {
                int i8 = i4;
                cOUISimpleLock.drawFilledRectangle(canvas2, 0, i8, i6, i3, cOUISimpleLock.mOpacity);
                i7 = 0;
                i4 = i8;
            }
            if (cOUISimpleLock.mDrawFailedAnimation) {
                int i9 = i7;
                int i10 = i4;
                cOUISimpleLock.drawFilledRectangleShakeAndFall(canvas2, i9, i10, i6, i3, 0.0f, 0.0f, i5);
                i4 = i10;
            }
            i4 = i4 + cOUISimpleLock.mDrawableWidth + cOUISimpleLock.mRectanglePadding;
            i5++;
            this = cOUISimpleLock;
            canvas = canvas2;
        }
    }

    private void drawPreviousState(Canvas canvas, int i) {
        int i2 = this.mCodeImageStart;
        int i3 = this.mDrawableHeight;
        int iJudgeType = judgeType();
        int i4 = i2;
        int i5 = 0;
        while (i5 < iJudgeType) {
            int i6 = i4 + this.mDrawableWidth;
            COUISimpleLock cOUISimpleLock = this;
            Canvas canvas2 = canvas;
            if (i5 <= i) {
                cOUISimpleLock.drawFilledRectangle(canvas2, i4, 0, i6, i3);
            }
            if (i5 > i) {
                cOUISimpleLock.drawOutLinedRectangle(canvas2, i4, 0, i6, i3);
            }
            i4 = i6 + cOUISimpleLock.mRectanglePadding;
            i5++;
            this = cOUISimpleLock;
            canvas = canvas2;
        }
    }

    private float getDelayFallHeight(int i, float f) {
        int i2 = this.mRectangleNum;
        if (i2 == 4) {
            float f2 = f - this.DELAY_FOUR[i];
            if (f2 >= 0.0f) {
                return f2;
            }
            return 0.0f;
        }
        if (i2 != 6) {
            return f;
        }
        float f3 = f - this.DELAY_SIX[i];
        if (f3 >= 0.0f) {
            return f3;
        }
        return 0.0f;
    }

    private int judgeType() {
        int i = this.mRectangleNum;
        if (i == 4) {
            return 4;
        }
        return i == 6 ? 6 : -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void performFeedback() {
        if (this.mIsLinearMotorVersion) {
            performHapticFeedback(304);
        } else {
            performHapticFeedback(300);
        }
    }

    public Animator createFailedAnimator() {
        Animator animator = this.mFailedAnimator;
        if (animator != null) {
            return animator;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 30.0f, -28.0f, 14.0f, -8.0f, 4.0f, -3.0f, 0.0f);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.coui.appcompat.lockview.COUISimpleLock.5
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                COUISimpleLock.this.setInternalTranslationX(((Float) valueAnimator.getAnimatedValue()).floatValue());
                COUISimpleLock.this.invalidate();
            }
        });
        final ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 250.0f);
        valueAnimatorOfFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.coui.appcompat.lockview.COUISimpleLock.6
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                COUISimpleLock.this.setInternalTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
            }
        });
        valueAnimatorOfFloat.setInterpolator(new md2());
        valueAnimatorOfFloat2.setInterpolator(new md2());
        valueAnimatorOfFloat.setDuration(800L);
        valueAnimatorOfFloat2.setDuration(800L);
        valueAnimatorOfFloat.addListener(new Animator.AnimatorListener() { // from class: com.coui.appcompat.lockview.COUISimpleLock.7
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator2) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator2) {
                COUISimpleLock.this.setInternalTranslationX(0.0f);
                COUISimpleLock.this.fail_lastDraw = true;
                COUISimpleLock.this.mDrawFailedAnimation = false;
                COUISimpleLock.this.invalidate();
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator2) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator2) {
                COUISimpleLock.this.animationMode = 5;
                COUISimpleLock.this.setInternalTranslationX(0.0f);
                COUISimpleLock.this.fail_lastDraw = false;
                COUISimpleLock.this.mDrawFailedAnimation = true;
                valueAnimatorOfFloat2.start();
                if (COUISimpleLock.this.isFingerprintMode) {
                    COUISimpleLock.this.isFingerprintMode = false;
                } else if (COUISimpleLock.this.mIsVibrator) {
                    COUISimpleLock.this.performFeedback();
                    COUISimpleLock.this.mIsVibrator = false;
                }
            }
        });
        this.mFailedAnimator = valueAnimatorOfFloat;
        return valueAnimatorOfFloat;
    }

    @Override // android.view.View
    public boolean dispatchHoverEvent(MotionEvent motionEvent) {
        SimpleLockTouchHelper simpleLockTouchHelper = this.mTouchHelper;
        if (simpleLockTouchHelper == null || !simpleLockTouchHelper.dispatchHoverEvent(motionEvent)) {
            return super.dispatchHoverEvent(motionEvent);
        }
        return true;
    }

    public Animator getAddAnimator() {
        return createMorphingAnimationOutLinedToFilled();
    }

    public Animator getDeleteAnimator() {
        return createMorphingAnimationFilledToOutLined();
    }

    public Animator getFailedAnimator() {
        this.mIsVibrator = true;
        return createFailedAnimator();
    }

    public LinkedList<String> getNumberStrList() {
        return this.mNumberStrList;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        int i = this.animationMode;
        if (i == 1) {
            drawFilledToOutLined(canvas, this.mCodeNumber + 1);
            return;
        }
        if (i == 2) {
            drawOutLinedToFilled(canvas, this.mCodeNumber);
            return;
        }
        if (i == 3) {
            drawClearAllAnimation(canvas, this.mRectanglesNumber);
            return;
        }
        if (i == 4) {
            drawAllCodeAnimation(canvas, this.mRectanglesNumber);
        } else if (i != 5) {
            drawPreviousState(canvas, this.mCodeNumber);
        } else {
            drawFailedAnimation(canvas, this.mCodeNumber);
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        this.mContentWidth = size;
        this.mCodeImageStart = (size - this.mRectanglesWidth) / 2;
        setMeasuredDimension(size, this.mDrawableHeight + 150);
    }

    public void refresh() throws Resources.NotFoundException {
        String resourceTypeName = getResources().getResourceTypeName(this.mStyle);
        TypedArray typedArrayObtainStyledAttributes = null;
        if ("attr".equals(resourceTypeName)) {
            typedArrayObtainStyledAttributes = this.mContext.obtainStyledAttributes(null, R$styleable.COUISimpleLock, this.mStyle, 0);
        } else if ("style".equals(resourceTypeName)) {
            typedArrayObtainStyledAttributes = this.mContext.obtainStyledAttributes(null, R$styleable.COUISimpleLock, 0, this.mStyle);
        }
        if (typedArrayObtainStyledAttributes != null) {
            this.mOutlinedRectangleDrawable = typedArrayObtainStyledAttributes.getDrawable(R$styleable.COUISimpleLock_couiOutLinedRectangleIconDrawable);
            this.mFilledRectangleDrawable = typedArrayObtainStyledAttributes.getDrawable(R$styleable.COUISimpleLock_couiFilledRectangleIconDrawable);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public void reset() {
        ValueAnimator valueAnimator = this.mDeleteAnimator;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.mDeleteAnimator.cancel();
        }
        ValueAnimator valueAnimator2 = this.mAddAnimator;
        if (valueAnimator2 != null && valueAnimator2.isRunning()) {
            this.mAddAnimator.cancel();
        }
        Animator animator = this.mFailedAnimator;
        if (animator != null && animator.isRunning()) {
            this.mFailedAnimator.cancel();
        }
        this.mCodeNumber = -1;
        this.animationMode = 0;
        this.mNumberStrList.clear();
        this.mDrawFailedAnimation = false;
        invalidate();
    }

    public void setAllCode(boolean z) {
        int i = this.mRectangleNum;
        if (i == 4) {
            if (this.mDrawFailedAnimation || this.mCodeNumber >= 3) {
                return;
            }
            Animator animator = this.mFailedAnimator;
            if (animator != null && animator.isRunning()) {
                return;
            }
        } else if (i == 6) {
            if (this.mDrawFailedAnimation || this.mCodeNumber >= 5) {
                return;
            }
            Animator animator2 = this.mFailedAnimator;
            if (animator2 != null && animator2.isRunning()) {
                return;
            }
        }
        if (z) {
            ValueAnimator valueAnimator = this.mDeleteAnimator;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                this.mDeleteAnimator.end();
            }
            ValueAnimator valueAnimator2 = this.mAddAnimator;
            if (valueAnimator2 != null && valueAnimator2.isRunning()) {
                this.mAddAnimator.end();
            }
            this.animationMode = 4;
            this.mRectanglesNumber = this.mCodeNumber;
            int i2 = this.mRectangleNum;
            if (i2 == 4) {
                this.mCodeNumber = 3;
            } else if (i2 == 6) {
                this.mCodeNumber = 5;
            }
            ValueAnimator valueAnimatorCreateMorphingAnimationOutLinedToFilled = createMorphingAnimationOutLinedToFilled();
            this.mAddAnimator = valueAnimatorCreateMorphingAnimationOutLinedToFilled;
            valueAnimatorCreateMorphingAnimationOutLinedToFilled.start();
        }
    }

    public void setClearAll(boolean z) {
        int i = this.mRectangleNum;
        if (i == 4) {
            int i2 = this.mCodeNumber;
            if (i2 == -1 || this.mDrawFailedAnimation || i2 > 3 || !z) {
                return;
            }
            Animator animator = this.mFailedAnimator;
            if (animator != null && animator.isRunning()) {
                return;
            }
        } else if (i == 6) {
            int i3 = this.mCodeNumber;
            if (i3 == -1 || this.mDrawFailedAnimation || i3 > 5 || !z) {
                return;
            }
            Animator animator2 = this.mFailedAnimator;
            if (animator2 != null && animator2.isRunning()) {
                return;
            }
        }
        ValueAnimator valueAnimator = this.mDeleteAnimator;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.mDeleteAnimator.end();
        }
        ValueAnimator valueAnimator2 = this.mAddAnimator;
        if (valueAnimator2 != null && valueAnimator2.isRunning()) {
            this.mAddAnimator.end();
        }
        LinkedList<String> linkedList = this.mNumberStrList;
        if (linkedList != null) {
            linkedList.clear();
        }
        this.animationMode = 3;
        this.mRectanglesNumber = this.mCodeNumber;
        this.mCodeNumber = -1;
        ValueAnimator valueAnimatorCreateMorphingAnimationFilledToOutLined = createMorphingAnimationFilledToOutLined();
        this.mDeleteAnimator = valueAnimatorCreateMorphingAnimationFilledToOutLined;
        valueAnimatorCreateMorphingAnimationFilledToOutLined.start();
    }

    public void setDeleteLast(boolean z) {
        int i;
        int i2 = this.mRectangleNum;
        if ((i2 == 4 || i2 == 6) && ((i = this.mCodeNumber) == -1 || !z || i >= i2 - 1)) {
            return;
        }
        LinkedList<String> linkedList = this.mNumberStrList;
        if (linkedList != null && !linkedList.isEmpty()) {
            this.mNumberStrList.removeFirst();
            String str = this.mDecription;
            if (str != null && this.mNumberStrList != null) {
                this.mDecription = str.replace('y', String.valueOf(this.mRectangleNum).charAt(0));
                announceForAccessibility(this.mDecription.replace('x', String.valueOf(this.mNumberStrList.size()).charAt(0)));
            }
        }
        this.mCodeNumber--;
        if (this.mDrawFailedAnimation) {
            return;
        }
        Animator animator = this.mFailedAnimator;
        if (animator == null || !animator.isRunning()) {
            if (this.mCodeNumber < -1) {
                this.mCodeNumber = -1;
                return;
            }
            ValueAnimator valueAnimator = this.mDeleteAnimator;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                this.mDeleteAnimator.end();
            }
            ValueAnimator valueAnimator2 = this.mAddAnimator;
            if (valueAnimator2 != null && valueAnimator2.isRunning()) {
                this.mAddAnimator.end();
            }
            this.animationMode = 1;
            ValueAnimator valueAnimatorCreateMorphingAnimationFilledToOutLined = createMorphingAnimationFilledToOutLined();
            this.mDeleteAnimator = valueAnimatorCreateMorphingAnimationFilledToOutLined;
            valueAnimatorCreateMorphingAnimationFilledToOutLined.start();
        }
    }

    public void setFailed(boolean z) {
        Animator animator = this.mFailedAnimator;
        if (animator != null && animator.isRunning()) {
            this.mFailedAnimator.end();
        }
        this.mDrawFailedAnimation = z;
    }

    public void setFilledRectangleDrawable(Drawable drawable) {
        this.mFilledRectangleDrawable = drawable;
    }

    public void setFingerprintRecognition(boolean z) {
        this.isFingerprintMode = z;
    }

    public void setInternalTranslationX(float f) {
        this.mTransitionX = f;
    }

    public void setInternalTranslationY(float f) {
        this.mTransitionY = f;
    }

    public void setOneCode(int i) {
        int i2 = this.mRectangleNum;
        if (i2 == 4) {
            if (this.mCodeNumber > 3) {
                return;
            }
        } else if (i2 == 6 && this.mCodeNumber > 5) {
            return;
        }
        if (i2 == 4) {
            if (this.mCodeNumber == 3) {
                this.mCodeNumber = -1;
            }
        } else if (i2 == 6 && this.mCodeNumber == 5) {
            this.mCodeNumber = -1;
        }
        ValueAnimator valueAnimator = this.mDeleteAnimator;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.mDeleteAnimator.end();
        }
        ValueAnimator valueAnimator2 = this.mAddAnimator;
        if (valueAnimator2 != null && valueAnimator2.isRunning()) {
            this.mAddAnimator.end();
        }
        this.animationMode = 2;
        this.mCodeNumber++;
        ValueAnimator valueAnimatorCreateMorphingAnimationOutLinedToFilled = createMorphingAnimationOutLinedToFilled();
        this.mAddAnimator = valueAnimatorCreateMorphingAnimationOutLinedToFilled;
        valueAnimatorCreateMorphingAnimationOutLinedToFilled.start();
        if (this.mNumberStrList != null) {
            String strValueOf = String.valueOf(i);
            if (this.mCodeNumber != this.mRectangleNum - 1) {
                this.mNumberStrList.addFirst(strValueOf);
            } else {
                this.mNumberStrList.clear();
            }
        }
    }

    public void setOpacity(int i) {
        this.mOpacity = i;
    }

    public void setOutlinedRectangleDrawable(Drawable drawable) {
        this.mOutlinedRectangleDrawable = drawable;
    }

    public void setRectanglePadding(int i) {
        this.mRectanglePadding = i;
    }

    public void setRectangleType(int i) {
        this.mRectangleType = i;
    }

    @Override // android.view.View
    public void setScaleX(float f) {
        this.mScaleX = f;
    }

    @Override // android.view.View
    public void setScaleY(float f) {
        this.mScaleY = f;
    }

    public void setSimpleLockType(int i) {
        if (i == 0) {
            this.mRectangleNum = 4;
            this.mRectanglesWidth = (this.mDrawableWidth * 4) + (this.mRectanglePadding * 3);
        } else if (i == 1) {
            this.mRectangleNum = 6;
            this.mRectanglesWidth = (this.mDrawableWidth * 6) + (this.mRectanglePadding * 5);
        }
        this.mCodeImageStart = (this.mContentWidth - this.mRectanglesWidth) / 2;
        invalidate();
    }

    public COUISimpleLock(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.couiSimpleLockStyle);
    }

    public COUISimpleLock(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, zb2.j(context) ? R$style.Widget_COUI_COUISimpleLock_Dark : R$style.Widget_COUI_COUISimpleLock);
    }

    public COUISimpleLock(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.mCodeNumber = -1;
        this.DELETE_ANIMATION = 1;
        this.ADD_ANIMATION = 2;
        this.CLEAR_ALL_ANIMATION = 3;
        this.DRAW_ALL_ANIMATION = 4;
        this.FAILED_ANIMATION = 5;
        this.MORPHING_OUTLINED_TO_FILLED_TIME = 230;
        this.MORPHING_FILLED_TO_OUTLINED_TIME = 230;
        this.SHAKE_AND_FALL_TIME = 800;
        this.FALL_SPEED = 250;
        this.FALL_HEIGHT = 150;
        this.SHAKE_X_POINT = new float[]{0.0f, 30.0f, -28.0f, 14.0f, -8.0f, 4.0f, -3.0f, 0.0f};
        this.DELAY_FOUR = new float[]{0.0f, 38.5f, 91.0f, 63.0f};
        this.DELAY_SIX = new float[]{0.0f, 38.5f, 91.0f, 63.0f, 38.5f, 70.0f};
        this.mRectanglesWidth = 0;
        this.mDrawable = null;
        this.fto_lastDraw = false;
        this.otf_lastDraw = false;
        this.fail_lastDraw = false;
        this.animationMode = 0;
        this.mDrawFailedAnimation = false;
        this.mAddAnimator = null;
        this.mDeleteAnimator = null;
        this.mFailedAnimator = null;
        this.mScaleX = 0.0f;
        this.mScaleY = 0.0f;
        this.mOpacity = 0;
        this.mTransitionX = 0.0f;
        this.mTransitionY = 0.0f;
        this.isFingerprintMode = false;
        this.mRectangleType = -1;
        this.mRectangleNum = -1;
        this.mNumberStrList = null;
        this.mTouchHelper = null;
        this.mDecription = null;
        this.mIsVibrator = true;
        this.mDeleteAnimatorInterpolator = new fc2();
        if (attributeSet != null && attributeSet.getStyleAttribute() != 0) {
            this.mStyle = attributeSet.getStyleAttribute();
        } else {
            this.mStyle = i;
        }
        this.mContext = context;
        cc2.c(this, false);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUISimpleLock, i, i2);
        this.mRectanglePadding = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUISimpleLock_couiRectanglePadding, 0);
        this.mOutlinedRectangleDrawable = typedArrayObtainStyledAttributes.getDrawable(R$styleable.COUISimpleLock_couiOutLinedRectangleIconDrawable);
        this.mFilledRectangleDrawable = typedArrayObtainStyledAttributes.getDrawable(R$styleable.COUISimpleLock_couiFilledRectangleIconDrawable);
        this.mRectangleType = typedArrayObtainStyledAttributes.getInteger(R$styleable.COUISimpleLock_couiCircleNum, 0);
        typedArrayObtainStyledAttributes.recycle();
        Drawable drawable = this.mFilledRectangleDrawable;
        if (drawable != null) {
            this.mDrawable = drawable;
            this.mDrawableWidth = drawable.getIntrinsicWidth();
            this.mDrawableHeight = this.mDrawable.getIntrinsicHeight();
            int i3 = this.mRectangleType;
            if (i3 == 0) {
                this.mRectangleNum = 4;
                this.mRectanglesWidth = (this.mDrawableWidth * 4) + (this.mRectanglePadding * 3);
            } else if (i3 == 1) {
                this.mRectangleNum = 6;
                this.mRectanglesWidth = (this.mDrawableWidth * 6) + (this.mRectanglePadding * 5);
            }
        }
        SimpleLockTouchHelper simpleLockTouchHelper = new SimpleLockTouchHelper(this);
        this.mTouchHelper = simpleLockTouchHelper;
        ViewCompat.setAccessibilityDelegate(this, simpleLockTouchHelper);
        LinkedList<String> linkedList = new LinkedList<>();
        this.mNumberStrList = linkedList;
        linkedList.clear();
        this.mDecription = context.getResources().getString(R$string.coui_simple_lock_access_description);
        setImportantForAccessibility(1);
        this.mIsLinearMotorVersion = hdo.h(context);
    }

    private void drawFilledRectangle(Canvas canvas, int i, int i2, int i3, int i4, int i5) {
        Drawable drawableNewDrawable = this.mFilledRectangleDrawable.getConstantState().newDrawable();
        this.mDrawable = drawableNewDrawable;
        float f = this.mTransitionX;
        drawableNewDrawable.setBounds((int) (i2 + f), i, (int) (i3 + f), i4);
        this.mDrawable.setAlpha(i5 > 0 ? 255 : 0);
        this.mDrawable.draw(canvas);
    }
}
