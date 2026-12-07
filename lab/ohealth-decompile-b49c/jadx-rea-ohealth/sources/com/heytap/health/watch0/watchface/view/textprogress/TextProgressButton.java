package com.heytap.health.watch0.watchface.view.textprogress;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.alibaba.fastjson.asm.Opcodes;
import com.heytap.health.watch0.watchface.R$color;
import com.heytap.health.watch0.watchface.R$styleable;
import com.oplus.aiunit.vision.jc5;
import com.oplus.aiunit.vision.t42;

/* loaded from: classes2.dex */
public class TextProgressButton extends AppCompatTextView {
    public static final int Q = Color.parseColor("#6699ff");
    public float A;
    public RectF B;
    public LinearGradient C;
    public LinearGradient D;
    public LinearGradient E;
    public AnimatorSet F;
    public ValueAnimator G;
    public CharSequence H;
    public t42 I;
    public t42 L;
    public int M;
    public Context i;
    public Paint j;
    public volatile Paint k;
    public Paint l;
    public Paint m;
    public int[] n;
    public int[] o;
    public int p;
    public int q;
    public int r;
    public float s;
    public float t;
    public float u;
    public int v;
    public int w;
    public float x;
    public float y;
    public float z;

    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();
        private String currentText;
        private int progress;
        private int state;

        public class a implements Parcelable.Creator<SavedState> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.progress);
            parcel.writeInt(this.state);
            parcel.writeString(this.currentText);
        }

        public SavedState(Parcelable parcelable, int i, int i2, String str) {
            super(parcelable);
            this.progress = i;
            this.state = i2;
            this.currentText = str;
        }

        private SavedState(Parcel parcel) {
            super(parcel);
            this.progress = parcel.readInt();
            this.state = parcel.readInt();
            this.currentText = parcel.readString();
        }
    }

    public class a implements ValueAnimator.AnimatorUpdateListener {
        public a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            TextProgressButton.this.z = fFloatValue;
            TextProgressButton.this.A = fFloatValue;
            TextProgressButton.this.invalidate();
        }
    }

    public class b implements ValueAnimator.AnimatorUpdateListener {
        public final /* synthetic */ ValueAnimator i;

        public b(ValueAnimator valueAnimator) {
            this.i = valueAnimator;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            int iIntValue = ((Integer) this.i.getAnimatedValue()).intValue();
            int iK = TextProgressButton.this.k(iIntValue);
            int iL = TextProgressButton.this.l(iIntValue);
            TextProgressButton.this.l.setColor(TextProgressButton.this.r);
            TextProgressButton.this.m.setColor(TextProgressButton.this.r);
            TextProgressButton.this.l.setAlpha(iK);
            TextProgressButton.this.m.setAlpha(iL);
        }
    }

    public class c implements Animator.AnimatorListener {
        public c() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            TextProgressButton.this.l.setAlpha(0);
            TextProgressButton.this.m.setAlpha(0);
        }
    }

    public class d implements ValueAnimator.AnimatorUpdateListener {
        public d() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            TextProgressButton textProgressButton = TextProgressButton.this;
            textProgressButton.t = ((textProgressButton.u - TextProgressButton.this.t) * fFloatValue) + TextProgressButton.this.t;
            TextProgressButton.this.invalidate();
        }
    }

    public TextProgressButton(Context context) {
        this(context, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int k(int i) {
        double d2;
        double d3;
        if (i >= 0 && i <= 160) {
            return 0;
        }
        if (160 < i && i <= 243) {
            d2 = i - Opcodes.IF_ICMPNE;
            d3 = 3.072289156626506d;
        } else {
            if ((243 < i && i <= 1160) || 1160 >= i || i > 1243) {
                return 255;
            }
            d2 = i - 1243;
            d3 = -3.072289156626506d;
        }
        return (int) (d2 * d3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int l(int i) {
        double d2;
        double d3;
        if (i >= 0 && i <= 83) {
            d3 = 3.072289156626506d;
            d2 = i;
        } else {
            if (83 < i && i <= 1000) {
                return 255;
            }
            if (1000 >= i || i > 1083) {
                return (1083 >= i || i > 1243) ? 255 : 0;
            }
            d2 = i - 1083;
            d3 = -3.072289156626506d;
        }
        return (int) (d2 * d3);
    }

    private void m(Canvas canvas) {
        this.B = new RectF();
        if (this.y == 0.0f) {
            this.y = getMeasuredHeight() / 2;
        }
        RectF rectF = this.B;
        rectF.left = 2.0f;
        rectF.top = 2.0f;
        rectF.right = getMeasuredWidth() - 2;
        this.B.bottom = getMeasuredHeight() - 2;
        t42 t42VarX = x();
        int i = this.M;
        if (i == 0) {
            if (t42VarX.d()) {
                LinearGradient linearGradient = new LinearGradient(0.0f, getMeasuredHeight() / 2, getMeasuredWidth(), getMeasuredHeight() / 2, this.n, (float[]) null, Shader.TileMode.CLAMP);
                this.C = linearGradient;
                this.j.setShader(linearGradient);
            } else {
                if (this.j.getShader() != null) {
                    this.j.setShader(null);
                }
                this.j.setColor(this.n[0]);
            }
            RectF rectF2 = this.B;
            float f = this.y;
            canvas.drawRoundRect(rectF2, f, f, this.j);
            return;
        }
        if (i == 1) {
            if (t42VarX.d()) {
                this.x = this.t / (this.v + 0.0f);
                int[] iArr = this.n;
                int[] iArr2 = {iArr[0], iArr[1], this.p};
                float measuredWidth = getMeasuredWidth();
                float f2 = this.x;
                LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, measuredWidth, 0.0f, iArr2, new float[]{0.0f, f2, 0.001f + f2}, Shader.TileMode.CLAMP);
                this.D = linearGradient2;
                this.j.setShader(linearGradient2);
            } else {
                this.x = this.t / (this.v + 0.0f);
                float measuredWidth2 = getMeasuredWidth();
                int[] iArr3 = {this.n[0], this.p};
                float f3 = this.x;
                this.D = new LinearGradient(0.0f, 0.0f, measuredWidth2, 0.0f, iArr3, new float[]{f3, 0.001f + f3}, Shader.TileMode.CLAMP);
                this.j.setColor(this.n[0]);
                this.j.setShader(this.D);
            }
            RectF rectF3 = this.B;
            float f4 = this.y;
            canvas.drawRoundRect(rectF3, f4, f4, this.j);
            return;
        }
        if (i == 2) {
            if (t42VarX.d()) {
                LinearGradient linearGradient3 = new LinearGradient(0.0f, getMeasuredHeight() / 2, getMeasuredWidth(), getMeasuredHeight() / 2, this.n, (float[]) null, Shader.TileMode.CLAMP);
                this.C = linearGradient3;
                this.j.setShader(linearGradient3);
            } else {
                this.j.setShader(null);
                this.j.setColor(this.n[0]);
            }
            RectF rectF4 = this.B;
            float f5 = this.y;
            canvas.drawRoundRect(rectF4, f5, f5, this.j);
            return;
        }
        if (i != 3) {
            return;
        }
        if (t42VarX.d()) {
            LinearGradient linearGradient4 = new LinearGradient(0.0f, getMeasuredHeight() / 2, getMeasuredWidth(), getMeasuredHeight() / 2, new int[]{p(R$color.watch_face_progress_disable_bgcolor)}, (float[]) null, Shader.TileMode.CLAMP);
            this.C = linearGradient4;
            this.j.setShader(linearGradient4);
        } else {
            if (this.j.getShader() != null) {
                this.j.setShader(null);
            }
            this.j.setColor(p(R$color.watch_face_progress_disable_bgcolor));
        }
        RectF rectF5 = this.B;
        float f6 = this.y;
        canvas.drawRoundRect(rectF5, f6, f6, this.j);
    }

    private void n(Canvas canvas) {
        float height = (canvas.getHeight() / 2) - ((this.k.descent() / 2.0f) + (this.k.ascent() / 2.0f));
        if (this.H == null) {
            this.H = "";
        }
        float fMeasureText = this.k.measureText(this.H.toString());
        int i = this.M;
        if (i == 0) {
            this.k.setShader(null);
            this.k.setColor(this.r);
            canvas.drawText(this.H.toString(), (getMeasuredWidth() - fMeasureText) / 2.0f, height, this.k);
            return;
        }
        if (i != 1) {
            if (i == 2) {
                this.k.setColor(this.r);
                canvas.drawText(this.H.toString(), (getMeasuredWidth() - fMeasureText) / 2.0f, height, this.k);
                canvas.drawCircle(((getMeasuredWidth() + fMeasureText) / 2.0f) + 4.0f + this.z, height, 4.0f, this.l);
                canvas.drawCircle(((getMeasuredWidth() + fMeasureText) / 2.0f) + 24.0f + this.A, height, 4.0f, this.m);
                return;
            }
            if (i != 3) {
                return;
            }
            this.k.setShader(null);
            this.k.setColor(p(R$color.watch_face_progress_disable_txtcolor));
            canvas.drawText(this.H.toString(), (getMeasuredWidth() - fMeasureText) / 2.0f, height, this.k);
            return;
        }
        float measuredWidth = getMeasuredWidth() * this.x;
        float f = fMeasureText / 2.0f;
        float measuredWidth2 = (getMeasuredWidth() / 2) - f;
        float measuredWidth3 = (getMeasuredWidth() / 2) + f;
        float measuredWidth4 = ((f - (getMeasuredWidth() / 2)) + measuredWidth) / fMeasureText;
        if (measuredWidth <= measuredWidth2) {
            this.k.setShader(null);
            this.k.setColor(this.q);
        } else if (measuredWidth2 >= measuredWidth || measuredWidth > measuredWidth3) {
            this.k.setShader(null);
            this.k.setColor(this.r);
        } else {
            this.E = new LinearGradient((getMeasuredWidth() - fMeasureText) / 2.0f, 0.0f, (getMeasuredWidth() + fMeasureText) / 2.0f, 0.0f, new int[]{this.r, this.q}, new float[]{measuredWidth4, 0.001f + measuredWidth4}, Shader.TileMode.CLAMP);
            this.k.setColor(this.q);
            this.k.setShader(this.E);
        }
        canvas.drawText(this.H.toString(), (getMeasuredWidth() - fMeasureText) / 2.0f, height, this.k);
    }

    private void o(Canvas canvas) {
        m(canvas);
        n(canvas);
    }

    private void q() {
        this.v = 100;
        this.w = 0;
        this.t = 0.0f;
        Paint paint = new Paint();
        this.j = paint;
        paint.setAntiAlias(true);
        this.j.setStyle(Paint.Style.FILL);
        this.k = new Paint();
        this.k.setAntiAlias(true);
        this.k.setTextSize(this.s);
        setLayerType(1, this.k);
        Paint paint2 = new Paint();
        this.l = paint2;
        paint2.setAntiAlias(true);
        this.l.setTextSize(this.s);
        Paint paint3 = new Paint();
        this.m = paint3;
        paint3.setAntiAlias(true);
        this.m.setTextSize(this.s);
        this.M = 0;
        invalidate();
    }

    private void r(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.band_textProgressBtn);
        int color = typedArrayObtainStyledAttributes.getColor(R$styleable.band_textProgressBtn_band_progressbtn_background_color, Q);
        t(color, color);
        this.p = typedArrayObtainStyledAttributes.getColor(R$styleable.band_textProgressBtn_band_progressbtn_background_second_color, -3355444);
        this.y = typedArrayObtainStyledAttributes.getFloat(R$styleable.band_textProgressBtn_band_progressbtn_radius, getMeasuredHeight() / 2);
        this.s = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.band_textProgressBtn_band_progressbtn_text_size, 50);
        this.q = typedArrayObtainStyledAttributes.getColor(R$styleable.band_textProgressBtn_band_progressbtn_text_color, color);
        this.r = typedArrayObtainStyledAttributes.getColor(R$styleable.band_textProgressBtn_band_progressbtn_text_covercolor, -1);
        boolean z = typedArrayObtainStyledAttributes.getBoolean(R$styleable.band_textProgressBtn_band_progressbtn_enable_gradient, false);
        ((jc5) this.I).e(z).f(typedArrayObtainStyledAttributes.getBoolean(R$styleable.band_textProgressBtn_band_progressbtn_enable_press, false));
        if (z) {
            t(this.I.c(this.n[0]), this.n[0]);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    private void s() {
        this.I = new jc5();
    }

    private int[] t(int i, int i2) {
        int[] iArr = {i, i2};
        this.n = iArr;
        return iArr;
    }

    private void w() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 20.0f);
        valueAnimatorOfFloat.setInterpolator(PathInterpolatorCompat.create(0.11f, 0.0f, 0.12f, 1.0f));
        valueAnimatorOfFloat.addUpdateListener(new a());
        valueAnimatorOfFloat.setDuration(1243L);
        valueAnimatorOfFloat.setRepeatMode(1);
        valueAnimatorOfFloat.setRepeatCount(-1);
        ValueAnimator duration = ValueAnimator.ofInt(0, 1243).setDuration(1243L);
        duration.addUpdateListener(new b(duration));
        duration.addListener(new c());
        duration.setRepeatMode(1);
        duration.setRepeatCount(-1);
        AnimatorSet animatorSet = new AnimatorSet();
        this.F = animatorSet;
        animatorSet.playTogether(duration, valueAnimatorOfFloat);
        ValueAnimator duration2 = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(500L);
        this.G = duration2;
        duration2.addUpdateListener(new d());
    }

    @Override // android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() != 0 || this.M == 0) {
            return super.dispatchTouchEvent(motionEvent);
        }
        return true;
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        t42 t42VarX = x();
        if (t42VarX.b()) {
            if (this.o == null) {
                this.o = new int[]{iArr[0], iArr[1]};
                int[] iArr = this.n;
            }
            if (isPressed()) {
                int iA = t42VarX.a(this.n[0]);
                int iA2 = t42VarX.a(this.n[1]);
                if (t42VarX.d()) {
                    t(iA, iA2);
                } else {
                    t(iA, iA);
                }
            } else if (t42VarX.d()) {
                int[] iArr2 = this.o;
                t(iArr2[0], iArr2[1]);
            } else {
                int i = this.o[0];
                t(i, i);
            }
            invalidate();
        }
    }

    public float getButtonRadius() {
        return this.y;
    }

    public int getMaxProgress() {
        return this.v;
    }

    public int getMinProgress() {
        return this.w;
    }

    public float getProgress() {
        return this.t;
    }

    public int getState() {
        return this.M;
    }

    public int getTextColor() {
        return this.q;
    }

    public int getTextCoverColor() {
        return this.r;
    }

    @Override // android.widget.TextView
    public float getTextSize() {
        return this.s;
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        u();
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (isInEditMode()) {
            return;
        }
        o(canvas);
    }

    @Override // android.widget.TextView, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.M = savedState.state;
        this.t = savedState.progress;
        this.H = savedState.currentText;
    }

    @Override // android.widget.TextView, android.view.View
    public Parcelable onSaveInstanceState() {
        return new SavedState(super.onSaveInstanceState(), (int) this.t, this.M, this.H.toString());
    }

    public int p(int i) {
        return getContext().getColor(i);
    }

    public void setButtonRadius(float f) {
        this.y = f;
    }

    public void setCurrentText(CharSequence charSequence) {
        this.H = charSequence;
        invalidate();
    }

    public void setMaxProgress(int i) {
        this.v = i;
    }

    public void setMinProgress(int i) {
        this.w = i;
    }

    public void setProgress(float f) {
        this.t = f;
    }

    public void setProgressBtnBackgroundColor(int i) {
        t(i, i);
    }

    public void setProgressBtnBackgroundSecondColor(int i) {
        this.p = i;
    }

    public void setState(int i) {
        if (this.M != i) {
            this.M = i;
            invalidate();
            if (i == 2) {
                this.F.start();
                return;
            }
            if (i == 0 || i == 3) {
                this.F.cancel();
            } else if (i == 1) {
                this.F.cancel();
            }
        }
    }

    @Override // android.widget.TextView
    public void setTextColor(int i) {
        this.q = i;
    }

    public void setTextCoverColor(int i) {
        this.r = i;
    }

    @Override // android.widget.TextView
    public void setTextSize(float f) {
        this.s = f;
        this.k.setTextSize(f);
    }

    public void u() {
        this.F.cancel();
        this.F.removeAllListeners();
        this.G.cancel();
        this.G.removeAllListeners();
    }

    @TargetApi(19)
    public void v(String str, float f) {
        this.H = str;
        int i = this.w;
        if (f >= i && f < this.v) {
            this.u = f;
            this.G.start();
        } else if (f < i) {
            this.t = 0.0f;
        } else if (f >= this.v) {
            this.t = 100.0f;
        }
        invalidate();
    }

    public final t42 x() {
        t42 t42Var = this.L;
        return t42Var != null ? t42Var : this.I;
    }

    public TextProgressButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.s = 50.0f;
        this.t = -1.0f;
        if (isInEditMode()) {
            s();
            return;
        }
        this.i = context;
        s();
        r(context, attributeSet);
        q();
        w();
    }
}
