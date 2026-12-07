package com.coui.appcompat.button;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.Editable;
import android.text.TextPaint;
import android.text.TextWatcher;
import android.util.AttributeSet;
import androidx.appcompat.R;
import com.oplus.aiunit.vision.md2;
import com.support.appcompat.R$styleable;
import com.support.button.R$dimen;
import com.support.button.R$string;

/* loaded from: classes9.dex */
public class COUILoadingButton extends COUIButton {
    public int n0;
    public String o0;
    public String p0;
    public final String q0;

    /* renamed from: r0, reason: collision with root package name */
    public final Rect f77r0;
    public final float s0;
    public final float t0;
    public final float u0;
    public boolean v0;
    public int w0;
    public int x0;
    public int y0;
    public AnimatorSet z0;

    public class a implements TextWatcher {
        public a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            if (COUILoadingButton.this.n0 != 1 || charSequence.toString().equals("")) {
                return;
            }
            COUILoadingButton.this.o0 = charSequence.toString();
            COUILoadingButton.this.setText("");
        }
    }

    public class b implements ValueAnimator.AnimatorUpdateListener {
        public b() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            COUILoadingButton.this.w0 = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
            COUILoadingButton.this.invalidate();
        }
    }

    public class c implements ValueAnimator.AnimatorUpdateListener {
        public c() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            COUILoadingButton.this.x0 = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
            COUILoadingButton.this.invalidate();
        }
    }

    public class d implements ValueAnimator.AnimatorUpdateListener {
        public d() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            COUILoadingButton.this.y0 = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
            COUILoadingButton.this.invalidate();
        }
    }

    public class e extends AnimatorListenerAdapter {

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                COUILoadingButton.this.z0.start();
            }
        }

        public e() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (COUILoadingButton.this.z0 == null || COUILoadingButton.this.n0 != 1) {
                return;
            }
            COUILoadingButton.this.post(new a());
        }
    }

    public interface f {
    }

    public COUILoadingButton(Context context) {
        this(context, null);
    }

    private void F() {
        b bVar = new b();
        ValueAnimator valueAnimatorE = E(51.0f, 127.5f, 133L, 0L, bVar);
        ValueAnimator valueAnimatorE2 = E(127.5f, 255.0f, 67L, 133L, bVar);
        ValueAnimator valueAnimatorE3 = E(255.0f, 127.5f, 67L, 467L, bVar);
        ValueAnimator valueAnimatorE4 = E(127.5f, 51.0f, 133L, 533L, bVar);
        c cVar = new c();
        ValueAnimator valueAnimatorE5 = E(51.0f, 127.5f, 133L, 333L, cVar);
        ValueAnimator valueAnimatorE6 = E(127.5f, 255.0f, 67L, 466L, cVar);
        ValueAnimator valueAnimatorE7 = E(255.0f, 127.5f, 67L, 800L, cVar);
        ValueAnimator valueAnimatorE8 = E(127.5f, 51.0f, 133L, 866L, cVar);
        d dVar = new d();
        ValueAnimator valueAnimatorE9 = E(51.0f, 127.5f, 133L, 666L, dVar);
        ValueAnimator valueAnimatorE10 = E(127.5f, 255.0f, 67L, 799L, dVar);
        ValueAnimator valueAnimatorE11 = E(255.0f, 127.5f, 67L, 1133L, dVar);
        ValueAnimator valueAnimatorE12 = E(127.5f, 51.0f, 133L, 1199L, dVar);
        AnimatorSet animatorSet = new AnimatorSet();
        this.z0 = animatorSet;
        animatorSet.playTogether(valueAnimatorE, valueAnimatorE2, valueAnimatorE3, valueAnimatorE4, valueAnimatorE5, valueAnimatorE6, valueAnimatorE7, valueAnimatorE8, valueAnimatorE9, valueAnimatorE10, valueAnimatorE11, valueAnimatorE12);
        this.z0.setInterpolator(new md2());
        this.z0.addListener(new e());
    }

    private boolean H() {
        return getLayoutDirection() == 1;
    }

    public final void C(Canvas canvas, float f2, float f3, float f4, float f5, TextPaint textPaint, int i) {
        textPaint.setAlpha(i);
        int iSave = canvas.save();
        canvas.clipRect(f2, 0.0f, f3, getHeight());
        canvas.drawText(this.q0, f4, f5, textPaint);
        canvas.restoreToCount(iSave);
    }

    public final void D(Canvas canvas, TextPaint textPaint) {
        int i;
        int i2;
        int i3 = this.x0;
        if (H()) {
            i = this.y0;
            i2 = this.w0;
        } else {
            i = this.w0;
            i2 = this.y0;
        }
        float measuredHeight = getMeasuredHeight() / 2.0f;
        float measuredWidth = ((getMeasuredWidth() - this.u0) / 2.0f) + this.s0;
        textPaint.setAlpha(i);
        canvas.drawCircle(measuredWidth, measuredHeight, this.s0, textPaint);
        float f2 = measuredWidth + (this.s0 * 2.0f) + this.t0;
        textPaint.setAlpha(i3);
        canvas.drawCircle(f2, measuredHeight, this.s0, textPaint);
        float f3 = f2 + (this.s0 * 2.0f) + this.t0;
        textPaint.setAlpha(i2);
        canvas.drawCircle(f3, measuredHeight, this.s0, textPaint);
    }

    public final ValueAnimator E(float f2, float f3, long j, long j2, ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f2, f3);
        valueAnimatorOfFloat.setDuration(j);
        valueAnimatorOfFloat.setStartDelay(j2);
        valueAnimatorOfFloat.addUpdateListener(animatorUpdateListener);
        return valueAnimatorOfFloat;
    }

    public final void G() {
        addTextChangedListener(new a());
    }

    public void I() {
        if (this.n0 == 1) {
            this.n0 = 0;
            setText(this.o0);
            this.z0.cancel();
            this.w0 = 51;
            this.x0 = 51;
            this.y0 = 51;
        }
    }

    public void J() {
        if (this.z0 == null) {
            G();
            F();
        }
        if (this.n0 == 0) {
            this.n0 = 1;
            setText("");
            this.z0.start();
        }
    }

    public int getButtonState() {
        return this.n0;
    }

    public String getLoadingText() {
        return this.p0;
    }

    public boolean getShowLoadingText() {
        return this.v0;
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        AnimatorSet animatorSet;
        super.onAttachedToWindow();
        if (this.n0 != 1 || (animatorSet = this.z0) == null || animatorSet.isRunning()) {
            return;
        }
        this.z0.start();
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.n0 == 1) {
            this.z0.cancel();
        }
    }

    @Override // com.coui.appcompat.button.COUIButton, android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        float measuredWidth;
        float measuredWidth2;
        int i;
        int i2;
        Canvas canvas2 = canvas;
        super.onDraw(canvas);
        if (this.n0 != 1 || getPaint() == null) {
            return;
        }
        TextPaint paint = getPaint();
        int alpha = paint.getAlpha();
        int iSave = canvas2.save();
        canvas2.translate(getScrollX(), getScrollY());
        if (this.v0) {
            float fMeasureText = paint.measureText(this.p0);
            float fMeasureText2 = paint.measureText(this.q0);
            if (fMeasureText + fMeasureText2 > (getMeasuredWidth() - getPaddingStart()) - getPaddingEnd()) {
                D(canvas2, paint);
            } else {
                Paint.FontMetrics fontMetrics = paint.getFontMetrics();
                float measuredHeight = (((getMeasuredHeight() + (fontMetrics.bottom - fontMetrics.top)) / 2.0f) - fontMetrics.bottom) - ((getPaddingBottom() - getPaddingTop()) / 2);
                int i3 = this.x0;
                if (H()) {
                    measuredWidth = (((getMeasuredWidth() - fMeasureText) - fMeasureText2) / 2.0f) + fMeasureText2;
                    measuredWidth2 = ((getMeasuredWidth() - fMeasureText) - fMeasureText2) / 2.0f;
                    i = this.y0;
                    i2 = this.w0;
                } else {
                    measuredWidth = ((getMeasuredWidth() - fMeasureText) - fMeasureText2) / 2.0f;
                    measuredWidth2 = measuredWidth + fMeasureText;
                    i = this.w0;
                    i2 = this.y0;
                }
                float f2 = measuredWidth2;
                int i4 = i2;
                canvas2.drawText(this.p0, measuredWidth - ((getPaddingEnd() - getPaddingStart()) / 2), measuredHeight, paint);
                paint.getTextBounds(this.q0, 0, 1, this.f77r0);
                C(canvas2, f2, this.f77r0.right + f2, f2, measuredHeight, paint, i);
                paint.getTextBounds(this.q0, 0, 2, this.f77r0);
                C(canvas, r1.right + f2, this.f77r0.right + f2, f2, measuredHeight, paint, i3);
                canvas2 = canvas;
                C(canvas2, this.f77r0.right + f2, f2 + fMeasureText2, f2, measuredHeight, paint, i4);
            }
        } else {
            D(canvas2, paint);
        }
        paint.setAlpha(alpha);
        canvas2.restoreToCount(iSave);
    }

    public void setLoadingText(String str) {
        if (str == null || !this.v0) {
            return;
        }
        this.p0 = str;
    }

    public void setOnLoadingStateChangeListener(f fVar) {
    }

    public void setOriginalText(String str) {
        this.o0 = str;
    }

    public void setShowLoadingText(boolean z) {
        this.v0 = z;
    }

    public COUILoadingButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.buttonStyle);
    }

    public COUILoadingButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.n0 = 0;
        this.p0 = "";
        this.f77r0 = new Rect();
        this.w0 = 51;
        this.x0 = 51;
        this.y0 = 51;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUIButton, i, 0);
        boolean z = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIButton_isShowLoadingText, false);
        this.v0 = z;
        if (z) {
            String string = typedArrayObtainStyledAttributes.getString(R$styleable.COUIButton_loadingText);
            this.p0 = string;
            if (string == null) {
                this.p0 = "";
            }
        }
        typedArrayObtainStyledAttributes.recycle();
        this.o0 = getText().toString();
        this.q0 = context.getString(R$string.loading_button_dots);
        float dimensionPixelOffset = context.getResources().getDimensionPixelOffset(R$dimen.coui_loading_btn_circle_radius);
        this.s0 = dimensionPixelOffset;
        float dimensionPixelOffset2 = context.getResources().getDimensionPixelOffset(R$dimen.coui_loading_btn_circle_spacing);
        this.t0 = dimensionPixelOffset2;
        this.u0 = (dimensionPixelOffset * 6.0f) + (dimensionPixelOffset2 * 2.0f);
    }
}
