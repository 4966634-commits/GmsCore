package com.heytap.health.sport.view;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.Keep;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import com.heytap.health.sport.R$drawable;
import com.heytap.health.sport.R$styleable;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.oth;

@Keep
/* loaded from: classes11.dex */
public class StepCardProgressView extends View {
    private static final String TAG = "StepCardProgressView";
    private ObjectAnimator animator;
    private int arrowColor;
    private int bgColor;
    private Paint bgPaint;
    private Drawable drawable;
    private Path path;
    private float phaseX;
    private float phaseY;
    private int step;
    private int stepGoal;
    private int valueColor;

    public StepCardProgressView(Context context) {
        super(context);
        this.step = 0;
        this.stepGoal = 8000;
        this.bgPaint = new Paint();
        this.path = new Path();
        this.arrowColor = ViewCompat.MEASURED_STATE_MASK;
        this.bgColor = -7829368;
        this.valueColor = -16711936;
        this.phaseX = 1.0f;
        this.phaseY = 0.0f;
        initAttr(context, null);
    }

    private float dp(float f) {
        return oth.a(getContext(), f);
    }

    private void drawArrow(Canvas canvas) {
        float fMin = Math.min(getMeasuredWidth() * (this.step / this.stepGoal), getMeasuredWidth()) * this.phaseX;
        float measuredHeight = getMeasuredHeight() * 0.33333334f;
        float fCeil = (float) Math.ceil((2.0d / Math.sqrt(3.0d)) * measuredHeight);
        if (isLayoutRtl()) {
            fMin = getMeasuredWidth() - fMin;
        }
        float fMax = Math.max(0.0f, Math.min(fMin - (fCeil / 2.0f), getMeasuredWidth() - fCeil));
        this.drawable.setBounds((int) fMax, 0, (int) (fMax + fCeil), (int) measuredHeight);
        this.drawable.draw(canvas);
    }

    private void drawBackground(Canvas canvas) {
        float measuredWidth = getMeasuredWidth();
        this.bgPaint.setColor(this.bgColor);
        this.bgPaint.setStyle(Paint.Style.FILL);
        canvas.drawRoundRect(new RectF(0.0f, getMeasuredHeight() * 0.33333334f, measuredWidth, getMeasuredHeight()), dp(3.0f), dp(3.0f), this.bgPaint);
    }

    private void drawStepBg(Canvas canvas) {
        float measuredWidth = getMeasuredWidth() * (this.step / this.stepGoal);
        if (measuredWidth > getMeasuredWidth()) {
            measuredWidth = getMeasuredWidth();
        }
        float measuredWidth2 = measuredWidth * this.phaseX;
        float measuredHeight = getMeasuredHeight() * 0.33333334f;
        this.bgPaint.setColor(this.valueColor);
        this.bgPaint.setStyle(Paint.Style.FILL);
        float measuredWidth3 = isLayoutRtl() ? getMeasuredWidth() - measuredWidth2 : 0.0f;
        if (isLayoutRtl()) {
            measuredWidth2 = getMeasuredWidth();
        }
        canvas.drawRoundRect(measuredWidth3, measuredHeight, measuredWidth2, getMeasuredHeight(), dp(3.0f), dp(3.0f), this.bgPaint);
    }

    private void initAttr(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R$styleable.Sport_StepCardProgressView, 0, 0);
        try {
            this.bgColor = typedArrayObtainStyledAttributes.getColor(R$styleable.Sport_StepCardProgressView_sport_bg_color, -7829368);
            this.arrowColor = typedArrayObtainStyledAttributes.getColor(R$styleable.Sport_StepCardProgressView_sport_arrow_color, ViewCompat.MEASURED_STATE_MASK);
            this.valueColor = typedArrayObtainStyledAttributes.getColor(R$styleable.Sport_StepCardProgressView_sport_value_color, -16711936);
            this.drawable = context.getDrawable(R$drawable.sports_ic_arrow);
            typedArrayObtainStyledAttributes.recycle();
            this.bgPaint.setAntiAlias(true);
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    private boolean isLayoutRtl() {
        return getLayoutDirection() == 1;
    }

    public float getPhaseX() {
        return this.phaseX;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        drawBackground(canvas);
        drawStepBg(canvas);
        drawArrow(canvas);
    }

    public void setData(int i, int i2) {
        f2b.o(TAG, "setData:" + i + Consistents.CONTACT_DOS + i2);
        this.step = i;
        this.stepGoal = i2;
        invalidate();
    }

    public void setPhaseX(float f) {
        f2b.c(TAG, "setPhaseX:" + f);
        this.phaseX = f;
        invalidate();
    }

    public void startAnimator() {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "phaseX", 0.0f, 1.0f);
        this.animator = objectAnimatorOfFloat;
        objectAnimatorOfFloat.setDuration(667L);
        this.animator.start();
    }

    public StepCardProgressView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.step = 0;
        this.stepGoal = 8000;
        this.bgPaint = new Paint();
        this.path = new Path();
        this.arrowColor = ViewCompat.MEASURED_STATE_MASK;
        this.bgColor = -7829368;
        this.valueColor = -16711936;
        this.phaseX = 1.0f;
        this.phaseY = 0.0f;
        initAttr(context, attributeSet);
    }

    public StepCardProgressView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.step = 0;
        this.stepGoal = 8000;
        this.bgPaint = new Paint();
        this.path = new Path();
        this.arrowColor = ViewCompat.MEASURED_STATE_MASK;
        this.bgColor = -7829368;
        this.valueColor = -16711936;
        this.phaseX = 1.0f;
        this.phaseY = 0.0f;
        initAttr(context, attributeSet);
    }
}
