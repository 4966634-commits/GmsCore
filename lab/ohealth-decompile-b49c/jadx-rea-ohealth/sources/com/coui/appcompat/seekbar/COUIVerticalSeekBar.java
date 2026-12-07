package com.coui.appcompat.seekbar;

import android.animation.Animator;
import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.AbsSeekBar;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.camera.video.AudioStats;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.alibaba.fastjson.asm.Opcodes;
import com.coui.appcompat.seekbar.COUIVerticalSeekBar;
import com.google.android.gms.internal.wear_companion.zzfjm;
import com.heytap.health.protocol.dm.DMProto$DMCmdId;
import com.oplus.aiunit.vision.cc2;
import com.oplus.aiunit.vision.d6h;
import com.oplus.aiunit.vision.fc2;
import com.oplus.aiunit.vision.hdo;
import com.oplus.aiunit.vision.ki5;
import com.oplus.aiunit.vision.ny7;
import com.oplus.aiunit.vision.o41;
import com.oplus.aiunit.vision.p3l;
import com.oplus.aiunit.vision.q6n;
import com.oplus.aiunit.vision.r3l;
import com.oplus.aiunit.vision.sd2;
import com.oplus.aiunit.vision.u3l;
import com.oplus.aiunit.vision.uje;
import com.oplus.aiunit.vision.we0;
import com.oplus.aiunit.vision.wy7;
import com.oplus.aiunit.vision.x3l;
import com.oplus.aiunit.vision.xe0;
import com.oplus.aiunit.vision.yd2;
import com.oplus.aiunit.vision.zb2;
import com.oplus.graphics.OplusCanvas;
import com.oplus.graphics.OplusPath;
import com.oplus.os.LinearmotorVibrator;
import com.support.seekbar.R$attr;
import com.support.seekbar.R$color;
import com.support.seekbar.R$dimen;
import com.support.seekbar.R$string;
import com.support.seekbar.R$style;
import com.support.seekbar.R$styleable;
import java.text.NumberFormat;
import java.util.LinkedList;
import java.util.Locale;
import java.util.Queue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadPoolExecutor;

@RequiresApi(api = 22)
/* loaded from: classes9.dex */
public class COUIVerticalSeekBar extends AbsSeekBar implements we0, xe0 {
    public static final Interpolator G1 = new yd2();
    public static final Interpolator H1 = new fc2();
    public float A;
    public ValueAnimator A0;
    public float A1;
    public float B;
    public ValueAnimator B0;
    public final Queue<String> B1;
    public float C;
    public ValueAnimator C0;
    public float C1;
    public float D;
    public Paint D0;
    public boolean D1;
    public float E;
    public Paint E0;
    public Locale E1;
    public float F;
    public Paint F0;
    public NumberFormat F1;
    public float G;
    public float G0;
    public float H;
    public boolean H0;
    public float I;
    public boolean I0;
    public boolean J0;
    public boolean K0;
    public float L;
    public boolean L0;
    public float M;
    public boolean M0;
    public int N0;
    public int O0;
    public Bitmap P0;
    public float Q;
    public Interpolator Q0;
    public float R;
    public Paint.FontMetricsInt R0;
    public String S0;
    public TextPaint T0;
    public ValueAnimator U0;
    public p3l V0;
    public float W;
    public int W0;
    public boolean X0;
    public int Y0;
    public int Z0;
    public float a1;
    public r3l b1;
    public VelocityTracker c1;
    public float d0;
    public float d1;
    public float e0;
    public float e1;
    public float f0;
    public int f1;
    public float g0;
    public String g1;
    public float h0;

    /* renamed from: h1, reason: collision with root package name */
    public int f95h1;
    public final String i;
    public float i0;
    public q6n i1;
    public int j;
    public float j0;
    public boolean j1;
    public int k;
    public boolean k0;
    public ExecutorService k1;
    public int l;
    public boolean l0;
    public uje l1;
    public int m;
    public boolean m0;
    public ny7 m1;
    public int n;
    public boolean n0;
    public wy7 n1;
    public int o;
    public boolean o0;
    public float o1;
    public int p;
    public boolean p0;
    public float p1;
    public int q;
    public boolean q0;
    public float q1;
    public int r;

    /* renamed from: r0, reason: collision with root package name */
    public ColorStateList f96r0;
    public float r1;
    public float s;
    public ColorStateList s0;
    public int s1;
    public float t;
    public ColorStateList t0;
    public int t1;
    public float u;
    public Object u0;
    public float u1;
    public float v;
    public Path v0;
    public float v1;
    public float w;
    public Rect w0;
    public float w1;
    public float x;
    public Rect x0;
    public Path x1;
    public float y;
    public Rect y0;
    public Drawable y1;
    public float z;
    public Rect z0;
    public float z1;

    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();
        int mSaveProgress;

        public class a implements Parcelable.Creator<SavedState> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        }

        public /* synthetic */ SavedState(Parcel parcel, a aVar) {
            this(parcel);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.mSaveProgress);
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        private SavedState(Parcel parcel) {
            super(parcel);
            this.mSaveProgress = parcel.readInt();
        }
    }

    public class a extends AccessibilityDelegateCompat {
        public a() {
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        public void onInitializeAccessibilityNodeInfo(@NonNull View view, @NonNull AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
            accessibilityNodeInfoCompat.addAction(AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_SET_PROGRESS);
            accessibilityNodeInfoCompat.setRangeInfo(AccessibilityNodeInfoCompat.RangeInfoCompat.obtain(1, COUIVerticalSeekBar.this.getMin(), COUIVerticalSeekBar.this.getMax(), COUIVerticalSeekBar.this.getProgress()));
            accessibilityNodeInfoCompat.setRoleDescription(COUIVerticalSeekBar.this.i);
            COUIVerticalSeekBar cOUIVerticalSeekBar = COUIVerticalSeekBar.this;
            accessibilityNodeInfoCompat.setStateDescription(cOUIVerticalSeekBar.G(cOUIVerticalSeekBar.getProgress()));
            if (COUIVerticalSeekBar.this.isEnabled()) {
                int progress = COUIVerticalSeekBar.this.getProgress();
                if (progress > COUIVerticalSeekBar.this.getMin()) {
                    accessibilityNodeInfoCompat.addAction(8192);
                }
                if (progress < COUIVerticalSeekBar.this.getMax()) {
                    accessibilityNodeInfoCompat.addAction(4096);
                }
            }
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        public boolean performAccessibilityAction(@NonNull View view, int i, Bundle bundle) {
            if (!COUIVerticalSeekBar.this.isEnabled()) {
                return false;
            }
            if (i == 4096) {
                COUIVerticalSeekBar cOUIVerticalSeekBar = COUIVerticalSeekBar.this;
                cOUIVerticalSeekBar.p0(cOUIVerticalSeekBar.getProgress() + COUIVerticalSeekBar.this.W0, false, true);
                COUIVerticalSeekBar cOUIVerticalSeekBar2 = COUIVerticalSeekBar.this;
                cOUIVerticalSeekBar2.announceForAccessibility(cOUIVerticalSeekBar2.G(cOUIVerticalSeekBar2.getProgress()));
                return true;
            }
            if (i != 8192) {
                return super.performAccessibilityAction(view, i, bundle);
            }
            COUIVerticalSeekBar cOUIVerticalSeekBar3 = COUIVerticalSeekBar.this;
            cOUIVerticalSeekBar3.p0(cOUIVerticalSeekBar3.getProgress() - COUIVerticalSeekBar.this.W0, false, true);
            COUIVerticalSeekBar cOUIVerticalSeekBar4 = COUIVerticalSeekBar.this;
            cOUIVerticalSeekBar4.announceForAccessibility(cOUIVerticalSeekBar4.G(cOUIVerticalSeekBar4.getProgress()));
            return true;
        }
    }

    public class b implements u3l {
        public b() {
        }

        @Override // com.oplus.aiunit.vision.u3l
        public void onSpringActivate(p3l p3lVar) {
        }

        @Override // com.oplus.aiunit.vision.u3l
        public void onSpringAtRest(p3l p3lVar) {
        }

        @Override // com.oplus.aiunit.vision.u3l
        public void onSpringEndStateChange(p3l p3lVar) {
        }

        @Override // com.oplus.aiunit.vision.u3l
        public void onSpringUpdate(p3l p3lVar) {
            if (COUIVerticalSeekBar.this.a1 != p3lVar.e()) {
                if (COUIVerticalSeekBar.this.isEnabled()) {
                    COUIVerticalSeekBar.this.a1 = (float) p3lVar.c();
                } else {
                    COUIVerticalSeekBar.this.a1 = 0.0f;
                }
                COUIVerticalSeekBar.this.invalidate();
            }
        }
    }

    public class c implements Animator.AnimatorListener {
        public final /* synthetic */ boolean i;

        public c(boolean z) {
            this.i = z;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            COUIVerticalSeekBar.j(COUIVerticalSeekBar.this);
            COUIVerticalSeekBar.this.e0(this.i);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            COUIVerticalSeekBar.j(COUIVerticalSeekBar.this);
            COUIVerticalSeekBar.this.e0(this.i);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            COUIVerticalSeekBar.this.d0(this.i);
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            COUIVerticalSeekBar cOUIVerticalSeekBar = COUIVerticalSeekBar.this;
            if (cOUIVerticalSeekBar.p0) {
                cOUIVerticalSeekBar.performHapticFeedback(305, 0);
            }
        }
    }

    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            COUIVerticalSeekBar cOUIVerticalSeekBar = COUIVerticalSeekBar.this;
            if (cOUIVerticalSeekBar.p0) {
                LinearmotorVibrator linearmotorVibrator = (LinearmotorVibrator) cOUIVerticalSeekBar.u0;
                int i = cOUIVerticalSeekBar.o;
                int i2 = cOUIVerticalSeekBar.l;
                hdo.j(linearmotorVibrator, DMProto$DMCmdId.CMD_DEVICE_AOD_SETTING_CHANGED_SMALL_VALUE, i - i2, cOUIVerticalSeekBar.k - i2, 200, 2000);
            }
        }
    }

    public interface f {
    }

    public interface g {
    }

    public COUIVerticalSeekBar(Context context) {
        this(context, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:4:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void A0(MotionEvent motionEvent) {
        float height;
        float f2 = this.i0;
        int iRound = Math.round(f2 - ((f2 - motionEvent.getY()) * m()));
        int height2 = (getHeight() - getPaddingTop()) - getPaddingBottom();
        if (iRound <= getHeight() - getPaddingBottom()) {
            height = iRound < getPaddingTop() ? 1.0f : height2 > 0 ? ((getHeight() - getPaddingBottom()) - iRound) / height2 : 0.0f;
        }
        this.W = Math.max(0.0f, Math.min(height, 1.0f));
        int iL = L(Math.round((this.W * (getMax() - getMin())) + getMin()));
        int i = this.o;
        int i2 = this.N0;
        setLocalProgress(iL);
        invalidate();
        if (i != this.o) {
            this.i0 = iRound;
            if (i2 != this.N0) {
                g0();
            }
        }
    }

    private void B(Canvas canvas) {
        Bitmap bitmap;
        float f2 = this.e1;
        float f3 = this.f0;
        float f4 = f2 - (f3 / 2.0f);
        float f5 = f2 + (f3 / 2.0f);
        int seekBarCenterX = getSeekBarCenterX();
        if (getThumb() != null && (bitmap = this.P0) != null) {
            canvas.drawBitmap(bitmap, seekBarCenterX - (this.f0 / 2.0f), f4, this.F0);
            return;
        }
        this.F0.setColor(this.q);
        if (!this.q0 || this.e0 == 0.0f) {
            float f6 = seekBarCenterX;
            float f7 = this.f0;
            float f8 = this.d0;
            canvas.drawRoundRect(f6 - (f7 / 2.0f), f4, f6 + (f7 / 2.0f), f5, f8, f8, this.F0);
            return;
        }
        OplusCanvas oplusCanvas = new OplusCanvas(canvas);
        float f9 = seekBarCenterX;
        float f10 = this.f0;
        float f11 = this.d0;
        oplusCanvas.drawSmoothRoundRect(f9 - (f10 / 2.0f), f4, f9 + (f10 / 2.0f), f5, f11, f11, this.F0, this.e0);
    }

    private void B0() {
        ny7 ny7Var;
        float normalSeekBarHeightFloat = getNormalSeekBarHeightFloat();
        String str = "updateBehavior * normalSeekBarHeight = " + normalSeekBarHeightFloat + ",mPaddingVertical = " + this.H + ",mIsPhysicsEnable = " + this.j1 + ",mPhysicalAnimator = " + this.l1 + ",mFlingBehavior = " + this.m1 + ",Thread_name = " + Thread.currentThread().getName() + ",hashCode = " + hashCode() + ",time = " + System.currentTimeMillis();
        sd2.d("COUIVerticalSeekBar", str);
        C0(str);
        if (!this.j1 || this.l1 == null || (ny7Var = this.m1) == null) {
            return;
        }
        this.C1 = normalSeekBarHeightFloat;
        ny7Var.h0(0.0f, normalSeekBarHeightFloat);
    }

    private Bitmap C(Drawable drawable) {
        if (drawable instanceof BitmapDrawable) {
            return ((BitmapDrawable) drawable).getBitmap();
        }
        int iMax = Math.max(1, drawable.getIntrinsicHeight());
        int iMax2 = Math.max(1, drawable.getIntrinsicWidth());
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iMax2, iMax, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        drawable.setBounds(0, 0, iMax2, iMax);
        drawable.draw(canvas);
        return bitmapCreateBitmap;
    }

    private void D() {
        m0();
        this.j0 = this.s != 1.0f ? (getResources().getDimensionPixelSize(R$dimen.coui_vertical_seekbar_progress_pressed_padding_vertical) + (this.t * this.u)) / this.H : 1.0f;
        float f2 = this.L;
        this.A = f2;
        this.x = this.t;
        this.d0 = f2 * this.M;
        this.e0 = this.Q;
        float f3 = this.R;
        this.B = f3;
        this.y = this.w;
        this.f0 = f3 * this.I;
        this.z = this.H;
        sd2.d("COUIVerticalSeekBar", "COUIVerticalSeekBar ensureSize : mIsProgressFull:" + this.J0 + ",mBackgroundRadius:" + this.t + ",mBackgroundWidth:" + this.w + ",mBackgroundEnlargeScale" + this.s + ",mProgressRadius:" + this.L + ",mProgressWidth:" + this.R + ",mProgressEnlargeScale" + this.I + ",mPaddingVertical" + this.H);
        B0();
        D0();
        T();
    }

    private void D0() {
        float seekBarHeightFloat = getSeekBarHeightFloat();
        int i = this.k - this.l;
        this.A1 = i > 0 ? seekBarHeightFloat / i : 0.0f;
    }

    private void E() {
        if (this.n1 == null || this.m1 == null || !this.K0) {
            return;
        }
        float f2 = this.W;
        if (f2 > 1.0f || f2 < 0.0f) {
            this.n = 0;
            float normalSeekBarHeightFloat = getNormalSeekBarHeightFloat();
            int i = this.k - this.l;
            float f3 = i > 0 ? normalSeekBarHeightFloat / i : 0.0f;
            float deformationFlingScale = getDeformationFlingScale();
            float f4 = i * deformationFlingScale * f3;
            this.n1.c(f4);
            this.m1.k0();
            sd2.d("COUIVerticalSeekBar", "flingBehaviorAfterDeformationDrag ** range = " + i + " height = " + normalSeekBarHeightFloat + " pixPerProgress = " + f3 + " scale = " + deformationFlingScale + " startValue = " + f4);
        }
    }

    private void E0() {
        int i = this.k - this.l;
        this.W = i > 0 ? (this.o - r1) / i : 0.0f;
    }

    private void F(float f2) {
        if (this.n1 == null || this.m1 == null) {
            return;
        }
        this.n = 0;
        float normalSeekBarHeightFloat = getNormalSeekBarHeightFloat();
        int i = this.k - this.l;
        float f3 = i > 0 ? normalSeekBarHeightFloat / i : 0.0f;
        if (this.K0) {
            float deformationFlingScale = getDeformationFlingScale();
            float f4 = i * deformationFlingScale * f3;
            this.n1.c(f4);
            sd2.d("COUIVerticalSeekBar", "flingBehaviorAfterEndDrag ** range = " + i + " height = " + normalSeekBarHeightFloat + " pixPerProgress = " + f3 + " scale = " + deformationFlingScale + " startValue = " + f4 + " velocity = " + f2 + " mMax = " + this.k + " mMin = " + this.l);
        } else {
            float f5 = (this.o - r2) * f3;
            this.n1.c(f5);
            sd2.d("COUIVerticalSeekBar", "flingBehaviorAfterEndDrag ** range = " + i + " height = " + normalSeekBarHeightFloat + " pixPerProgress = " + f3 + " startValue = " + f5 + " velocity = " + f2 + " mMax = " + this.k + " mMin = " + this.l);
        }
        this.m1.l0(-f2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String G(int i) {
        Locale locale = getResources().getConfiguration().getLocales().get(0);
        if (locale != null && !locale.equals(this.E1)) {
            this.E1 = locale;
            this.F1 = NumberFormat.getPercentInstance(locale);
        }
        NumberFormat numberFormat = this.F1;
        return numberFormat != null ? numberFormat.format(K(i)) : Integer.toString(i);
    }

    private void I(ValueAnimator valueAnimator) {
        this.A = (int) ((Float) valueAnimator.getAnimatedValue("progressRadius")).floatValue();
        this.x = (int) ((Float) valueAnimator.getAnimatedValue("backgroundRadius")).floatValue();
        this.B = (int) ((Float) valueAnimator.getAnimatedValue("progressWidth")).floatValue();
        this.y = (int) ((Float) valueAnimator.getAnimatedValue("backgroundWidth")).floatValue();
        this.z = ((Float) valueAnimator.getAnimatedValue("animatePadding")).floatValue();
    }

    private ValueAnimator J(long j, Interpolator interpolator) {
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setDuration(j);
        valueAnimator.setInterpolator(interpolator);
        valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.oplus.aiunit.vision.wh2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                COUIVerticalSeekBar.c(this.i, valueAnimator2);
            }
        });
        return valueAnimator;
    }

    private float K(int i) {
        float max = getMax();
        float min = getMin();
        float f2 = i;
        float f3 = max - min;
        if (f3 <= 0.0f) {
            return 0.0f;
        }
        return Math.max(0.0f, Math.min(1.0f, (f2 - min) / f3));
    }

    private int L(int i) {
        int i2 = this.k;
        int i3 = this.l;
        int i4 = i2 - i3;
        return Math.max(i3 - i4, Math.min(i, i2 + i4));
    }

    private int M(int i) {
        return Math.max(this.l, Math.min(i, this.k));
    }

    private float N(float f2) {
        return Math.max(0.0f, Math.min(f2, 1.0f));
    }

    private ValueAnimator O(long j, Interpolator interpolator) {
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setDuration(j);
        valueAnimator.setInterpolator(interpolator);
        valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.oplus.aiunit.vision.xh2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                COUIVerticalSeekBar.d(this.i, valueAnimator2);
            }
        });
        return valueAnimator;
    }

    private void S() {
    }

    private void T() {
        ValueAnimator valueAnimator = this.A0;
        if (valueAnimator == null) {
            this.A0 = J(183L, H1);
        } else {
            p(valueAnimator);
        }
        setEnlargeAnimatorValues(this.A0);
    }

    private void U() {
        if (this.V0 != null) {
            return;
        }
        p3l p3lVarC = x3l.g().c();
        this.V0 = p3lVarC;
        p3lVarC.o(this.b1);
        this.V0.a(new b());
    }

    private void V() {
        VelocityTracker velocityTracker = this.c1;
        if (velocityTracker == null) {
            this.c1 = VelocityTracker.obtain();
        } else {
            velocityTracker.clear();
        }
    }

    private void W(Context context) {
        this.l1 = uje.e(context);
        this.n1 = new wy7(0.0f);
        float normalSeekBarHeightFloat = getNormalSeekBarHeightFloat();
        this.C1 = normalSeekBarHeightFloat;
        String str = "COUIVerticalSeekBar initPhysicsAnimator : setActiveFrame:" + normalSeekBarHeightFloat + ",mPaddingVertical = " + this.H + ",Thread_name = " + Thread.currentThread().getName() + ",hashCode = " + hashCode() + ",time = " + System.currentTimeMillis();
        sd2.d("COUIVerticalSeekBar", str);
        C0(str);
        ny7 ny7Var = (ny7) ((ny7) new ny7(4, 0.0f, normalSeekBarHeightFloat).J(this.n1)).A(this.p1, this.q1).b(null);
        this.m1 = ny7Var;
        ny7Var.j0(this.r1);
        this.l1.c(this.m1);
        this.l1.a(this.m1, this);
        this.l1.b(this.m1, this);
    }

    private void X() {
        if (this.c1 == null) {
            this.c1 = VelocityTracker.obtain();
        }
    }

    private void Y() {
        this.j = H(this, this.f96r0, zb2.h(getContext(), R$color.coui_seekbar_background_color_normal));
        ColorStateList colorStateList = this.s0;
        Context context = getContext();
        int i = R$color.coui_seekbar_progress_color_normal;
        this.p = H(this, colorStateList, zb2.h(context, i));
        this.q = H(this, this.t0, zb2.h(getContext(), i));
        this.r = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        ViewCompat.setAccessibilityDelegate(this, new a());
        this.D0 = u();
        this.E0 = u();
        this.F0 = u();
        TextPaint textPaint = new TextPaint(1);
        this.T0 = textPaint;
        textPaint.setTextSize(getResources().getDimensionPixelSize(R$dimen.coui_seekbar_text_size));
        j0();
        this.T0.setTypeface(Typeface.DEFAULT_BOLD);
        this.R0 = this.T0.getFontMetricsInt();
    }

    private void Z(MotionEvent motionEvent) {
        float y = motionEvent.getY();
        float seekBarHeightFloat = getSeekBarHeightFloat();
        float f2 = this.A;
        float f3 = seekBarHeightFloat + (2.0f * f2);
        this.W = Math.max(0.0f, Math.min(f3 > 0.0f ? (((getHeight() - getPaddingBottom()) - (this.z - f2)) - y) / f3 : 0.0f, 1.0f));
        int iL = L(Math.round((this.W * (getMax() - getMin())) + getMin()));
        int i = this.N0;
        setLocalProgress(iL);
        invalidate();
        if (i != this.N0) {
            g0();
        }
    }

    public static /* synthetic */ void a(COUIVerticalSeekBar cOUIVerticalSeekBar, ValueAnimator valueAnimator) {
        cOUIVerticalSeekBar.getClass();
        cOUIVerticalSeekBar.setTouchScale(((Float) valueAnimator.getAnimatedValue("HOLDER_SCALE")).floatValue());
        cOUIVerticalSeekBar.setLocalProgress(cOUIVerticalSeekBar.L(Math.round((cOUIVerticalSeekBar.k - cOUIVerticalSeekBar.l) * cOUIVerticalSeekBar.W) + cOUIVerticalSeekBar.l));
        cOUIVerticalSeekBar.invalidate();
    }

    private boolean a0() {
        uje ujeVar;
        if (!this.K0) {
            return false;
        }
        float f2 = this.W;
        return (f2 > 1.0f || f2 < 0.0f) && (ujeVar = this.l1) != null && ujeVar.q();
    }

    public static /* synthetic */ void b(COUIVerticalSeekBar cOUIVerticalSeekBar, ValueAnimator valueAnimator) {
        if (cOUIVerticalSeekBar.A1 > 0.0f) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            cOUIVerticalSeekBar.setLocalProgress((int) (fFloatValue / cOUIVerticalSeekBar.A1));
            cOUIVerticalSeekBar.W = cOUIVerticalSeekBar.getSeekBarHeightFloat() > 0.0f ? (fFloatValue - (cOUIVerticalSeekBar.l * cOUIVerticalSeekBar.A1)) / cOUIVerticalSeekBar.getSeekBarHeightFloat() : 0.0f;
            cOUIVerticalSeekBar.invalidate();
        }
    }

    private boolean b0() {
        return this.Y0 != 2;
    }

    public static /* synthetic */ void c(COUIVerticalSeekBar cOUIVerticalSeekBar, ValueAnimator valueAnimator) {
        cOUIVerticalSeekBar.I(valueAnimator);
        cOUIVerticalSeekBar.invalidate();
    }

    public static /* synthetic */ void d(COUIVerticalSeekBar cOUIVerticalSeekBar, ValueAnimator valueAnimator) {
        cOUIVerticalSeekBar.I(valueAnimator);
        cOUIVerticalSeekBar.invalidate();
    }

    private ValueAnimator getButtonDeformationAnimator() {
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.oplus.aiunit.vision.uh2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                COUIVerticalSeekBar.a(this.i, valueAnimator2);
            }
        });
        return valueAnimator;
    }

    private float getDeformationFlingScale() {
        float f2 = this.W;
        return f2 > 1.0f ? ((f2 - 1.0f) / 5.0f) + 1.0f : f2 < 0.0f ? f2 / 5.0f : f2;
    }

    @NonNull
    private p3l getFastMoveSpring() {
        if (this.V0 == null) {
            U();
        }
        return this.V0;
    }

    private float getHeightBottomDeformedValue() {
        return this.D - this.E;
    }

    private float getHeightTopDeformedValue() {
        return this.F - this.G;
    }

    private int getNormalSeekBarHeight() {
        return (int) getNormalSeekBarHeightFloat();
    }

    private float getNormalSeekBarHeightFloat() {
        return ((getHeight() - getPaddingTop()) - getPaddingBottom()) - (this.H * 2.0f);
    }

    private void i0() {
        VelocityTracker velocityTracker = this.c1;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.c1 = null;
        }
    }

    public static /* synthetic */ g j(COUIVerticalSeekBar cOUIVerticalSeekBar) {
        cOUIVerticalSeekBar.getClass();
        return null;
    }

    private void l() {
        if (getParent() instanceof ViewGroup) {
            ((ViewGroup) getParent()).requestDisallowInterceptTouchEvent(true);
        }
    }

    private void l0() {
        if (this.K0) {
            this.G = 0.0f;
            this.E = 0.0f;
            this.G0 = 0.0f;
            this.F = 0.0f;
            this.D = 0.0f;
            S();
        }
    }

    private float m() {
        float f2 = this.d1;
        if (f2 != 0.0f) {
            return f2;
        }
        return 0.4f;
    }

    private void m0() {
        if (this.J0) {
            this.L = this.t;
            this.Q = this.v;
            this.R = this.w;
            this.I = this.s;
            this.M = this.u;
        }
    }

    private void n(float f2) {
        if (f2 > 1.0f) {
            double d2 = f2 - 1.0f;
            this.E = s(d2, this.t1);
            this.G = s(d2, this.s1 + this.u1);
            this.G0 = s(d2, this.w1);
            S();
            return;
        }
        if (f2 >= 0.0f) {
            l0();
            return;
        }
        double dAbs = Math.abs(f2);
        this.F = s(dAbs, this.s1);
        this.D = s(dAbs, this.t1 + this.v1);
        this.G0 = s(dAbs, this.w1);
        S();
    }

    private void o() {
        float f2 = this.W;
        if (f2 >= 1.0f) {
            double d2 = (f2 - 1.0f) / 5.0f;
            this.E = s(d2, this.t1);
            this.G = s(d2, this.s1 + this.u1);
            this.G0 = s(d2, this.w1);
            S();
            return;
        }
        if (f2 <= 0.0f) {
            double dAbs = Math.abs(f2) / 5.0f;
            this.F = s(dAbs, this.s1);
            this.D = s(dAbs, this.t1 + this.v1);
            this.G0 = s(dAbs, this.w1);
            S();
        }
    }

    private void p(ValueAnimator valueAnimator) {
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            return;
        }
        valueAnimator.cancel();
    }

    private void q() {
        int i = this.o;
        if (i <= this.l || i >= this.k) {
            return;
        }
        l0();
    }

    private void r() {
        ExecutorService executorService = this.k1;
        if (executorService instanceof ThreadPoolExecutor) {
            ((ThreadPoolExecutor) executorService).getQueue().clear();
        }
    }

    private void r0() {
        if (getThumb() != null) {
            this.P0 = C(getThumb());
        }
    }

    private float s(double d2, float f2) {
        return (int) (f2 * (1.0d - Math.exp(d2 * (-11.5d))));
    }

    private void setBackgroundRect(int i) {
        float paddingTop = (getPaddingTop() + this.z) - this.x;
        float height = ((getHeight() - getPaddingBottom()) - this.z) + this.x;
        Rect rect = this.z0;
        float f2 = i;
        float f3 = this.y;
        float f4 = this.G0;
        rect.set((int) (f2 - ((f3 / 2.0f) - f4)), (int) ((paddingTop - this.G) + this.F), (int) (f2 + ((f3 / 2.0f) - f4)), (int) ((height - this.E) + this.D));
    }

    private void setDeformationScale(float f2) {
        if (f2 > 1.0f) {
            f2 = ((f2 - 1.0f) * 5.0f) + 1.0f;
        } else if (f2 < 0.0f) {
            f2 *= 5.0f;
        }
        this.W = Math.max(-1.0f, Math.min(f2, 2.0f));
    }

    private void setDrawableBounds(Drawable drawable) {
        if (drawable != null) {
            if (!this.K0) {
                drawable.setBounds(0, 0, getWidth(), getHeight());
                return;
            }
            drawable.setBounds(0, -(this.s1 + ((int) Math.ceil(this.u1))), getWidth(), getHeight() + this.t1 + ((int) Math.ceil(this.v1)));
        }
    }

    private void setEnlargeAnimatorValues(ValueAnimator valueAnimator) {
        valueAnimator.setValues(PropertyValuesHolder.ofFloat("progressRadius", this.A, this.L * this.M), PropertyValuesHolder.ofFloat("backgroundRadius", this.x, this.t * this.u), PropertyValuesHolder.ofFloat("progressWidth", this.B, this.R * this.I), PropertyValuesHolder.ofFloat("backgroundWidth", this.y, this.w * this.s), PropertyValuesHolder.ofFloat("animatePadding", this.z, this.H * this.j0));
    }

    private void setFlingScale(float f2) {
        if (!this.K0) {
            this.W = Math.max(0.0f, Math.min(f2, 1.0f));
        } else {
            n(f2);
            setDeformationScale(f2);
        }
    }

    private void setReleaseAnimatorValues(ValueAnimator valueAnimator) {
        valueAnimator.setValues(PropertyValuesHolder.ofFloat("progressRadius", this.A, this.L), PropertyValuesHolder.ofFloat("backgroundRadius", this.x, this.t), PropertyValuesHolder.ofFloat("progressWidth", this.B, this.R), PropertyValuesHolder.ofFloat("backgroundWidth", this.y, this.w), PropertyValuesHolder.ofFloat("animatePadding", this.z, this.H));
    }

    private void setTouchScale(float f2) {
        if (!this.K0) {
            this.W = Math.max(0.0f, Math.min(f2, 1.0f));
        } else {
            this.W = Math.max(-1.0f, Math.min(f2, 2.0f));
            o();
        }
    }

    private void t0(float f2) {
        p3l fastMoveSpring = getFastMoveSpring();
        if (fastMoveSpring.c() == fastMoveSpring.e()) {
            int i = this.k - this.l;
            if (f2 <= -95.0f) {
                int i2 = this.o;
                float f3 = i;
                if (i2 > 0.95f * f3 || i2 < f3 * 0.05f) {
                    return;
                }
                fastMoveSpring.n(1.0d);
                return;
            }
            if (f2 < 95.0f) {
                fastMoveSpring.n(AudioStats.AUDIO_AMPLITUDE_NONE);
                return;
            }
            int i3 = this.o;
            float f4 = i;
            if (i3 > 0.95f * f4 || i3 < f4 * 0.05f) {
                return;
            }
            fastMoveSpring.n(-1.0d);
        }
    }

    private void v0() {
        if (a0()) {
            w0();
        }
    }

    private void z(Canvas canvas) {
        Canvas canvas2 = canvas;
        boolean z = this.q0 && this.Q != 0.0f;
        this.E0.setColor(this.p);
        this.v0.reset();
        if (z) {
            OplusPath oplusPath = new OplusPath(this.v0);
            Rect rect = this.w0;
            float f2 = rect.left;
            float f3 = rect.top;
            float f4 = rect.right;
            float f5 = rect.bottom;
            float f6 = this.A;
            oplusPath.addSmoothRoundRect(f2, f3, f4, f5, f6, f6, this.Q, Path.Direction.CCW);
        } else {
            Path path = this.v0;
            Rect rect2 = this.w0;
            float f7 = rect2.left;
            float f8 = rect2.top;
            float f9 = rect2.right;
            float f10 = rect2.bottom;
            float f11 = this.A;
            path.addRoundRect(f7, f8, f9, f10, f11, f11, Path.Direction.CCW);
        }
        canvas2.save();
        canvas2.clipPath(this.v0);
        if (this.l0) {
            Rect rect3 = this.x0;
            float f12 = rect3.top;
            float f13 = this.f0;
            int i = (int) (f12 - (f13 / 2.0f));
            rect3.top = i;
            int i2 = (int) (rect3.bottom + (f13 / 2.0f));
            rect3.bottom = i2;
            if (z) {
                OplusCanvas oplusCanvas = new OplusCanvas(canvas2);
                Rect rect4 = this.x0;
                float f14 = rect4.left;
                float f15 = rect4.top;
                float f16 = rect4.right;
                float f17 = rect4.bottom;
                float f18 = this.A;
                oplusCanvas.drawSmoothRoundRect(f14, f15, f16, f17, f18, f18, this.E0, this.Q);
            } else {
                float f19 = rect3.right;
                float f20 = i2;
                float f21 = this.A;
                canvas.drawRoundRect(rect3.left, i, f19, f20, f21, f21, this.E0);
                canvas2 = canvas;
            }
        } else {
            canvas2.drawRect(this.x0, this.E0);
        }
        canvas2.restore();
    }

    private void z0(MotionEvent motionEvent) {
        float y = motionEvent.getY();
        float f2 = this.i0 - y;
        int i = this.k - this.l;
        float fM = f2 * m();
        float seekBarHeightFloat = getSeekBarHeightFloat();
        float f3 = 0.0f;
        if (i > 0 && seekBarHeightFloat > 0.0f) {
            f3 = (this.o / i) + (fM / seekBarHeightFloat);
        }
        setTouchScale(f3);
        int iL = L(Math.round((this.W * i) + getMin()));
        int i2 = this.o;
        int i3 = this.N0;
        setLocalProgress(iL);
        invalidate();
        if (i2 != this.o) {
            this.i0 = y;
            if (i3 != this.N0) {
                g0();
            }
        }
        VelocityTracker velocityTracker = this.c1;
        if (velocityTracker != null) {
            velocityTracker.computeCurrentVelocity(100);
            t0(this.c1.getYVelocity());
        }
    }

    public final void A(Canvas canvas) {
        if (TextUtils.isEmpty(this.S0)) {
            return;
        }
        canvas.drawText(this.S0, (getWidth() - this.T0.measureText(this.S0)) / 2.0f, ((this.h0 - this.R0.ascent) + this.F) - this.G, this.T0);
    }

    public final void C0(String str) {
        if (this.D1) {
            this.B1.offer(str);
            while (this.B1.size() > 20) {
                this.B1.poll();
            }
        }
    }

    public int H(View view, ColorStateList colorStateList, int i) {
        return colorStateList == null ? i : colorStateList.getColorForState(view.getDrawableState(), i);
    }

    public void P(MotionEvent motionEvent) {
        this.g0 = motionEvent.getY();
        this.i0 = motionEvent.getY();
    }

    public void Q(MotionEvent motionEvent) {
        if (this.p0 && this.X0) {
            p(this.U0);
            int i = this.Y0;
            if (i != 0) {
                if (i == 1) {
                    A0(motionEvent);
                    return;
                } else if (i != 2) {
                    return;
                }
            }
            z0(motionEvent);
            return;
        }
        float y = motionEvent.getY();
        if (Math.abs(y - this.g0) > this.r) {
            if (!b0()) {
                p(this.C0);
            }
            v0();
            s0();
            x0();
            this.i0 = y;
            if (b0()) {
                Z(motionEvent);
            }
        }
    }

    public void R(MotionEvent motionEvent) {
        getFastMoveSpring().n(AudioStats.AUDIO_AMPLITUDE_NONE);
        if (!this.p0) {
            if (isEnabled() && y0(motionEvent, this) && b0()) {
                k(motionEvent.getY());
                return;
            }
            return;
        }
        this.p0 = false;
        this.X0 = false;
        sd2.d("COUIVerticalSeekBar", "handleMotionEventUp mFlingVelocity = " + this.o1);
        if (!this.j1 || Math.abs(this.o1) < 100.0f) {
            E();
        } else {
            F(this.o1);
        }
        setPressed(false);
        k0();
    }

    public final void c0(o41 o41Var) {
        Object objN = o41Var.n();
        if (objN == null) {
            return;
        }
        float fFloatValue = ((Float) objN).floatValue();
        float normalSeekBarHeightFloat = getNormalSeekBarHeightFloat();
        sd2.d("COUIVerticalSeekBar", "logOnAnimationEnd ** flingValue = " + fFloatValue + " height = " + normalSeekBarHeightFloat + " scale = " + (normalSeekBarHeightFloat > 0.0f ? fFloatValue / normalSeekBarHeightFloat : 0.0f) + " mScale = " + this.W + " mClipProgressRect = " + this.w0.toString() + " mBackgroundRect = " + this.z0.toString() + " mProgressRect = " + this.x0.toString() + " mLastProgress = " + this.n + " Behavior = " + o41Var);
        h0();
    }

    public void d0(boolean z) {
        if (z) {
            this.p0 = true;
            this.X0 = true;
        }
    }

    @Override // android.view.View
    public boolean dispatchHoverEvent(MotionEvent motionEvent) {
        return super.dispatchHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        float f2;
        float f3;
        float f4;
        float f5;
        int seekBarCenterX = getSeekBarCenterX();
        float seekBarHeightFloat = getSeekBarHeightFloat();
        if (this.l0) {
            float f6 = this.z;
            float f7 = this.f0;
            float f8 = this.d0;
            f2 = ((f7 / 2.0f) - f8) + f6;
            float f9 = seekBarHeightFloat - (f7 - (f8 * 2.0f));
            float f10 = this.A;
            float f11 = f6 - f10;
            f3 = seekBarHeightFloat + (f10 * 2.0f);
            f4 = f9;
            f5 = f11;
        } else {
            float f12 = this.z;
            float f13 = this.A;
            f4 = seekBarHeightFloat + (f13 * 2.0f);
            f5 = f12 - f13;
            f2 = f5;
            f3 = f4;
        }
        Rect rect = this.w0;
        float f14 = seekBarCenterX;
        float f15 = this.B;
        float f16 = this.G0;
        rect.left = (int) ((f14 - (f15 / 2.0f)) + f16);
        rect.right = (int) ((f14 + (f15 / 2.0f)) - f16);
        float paddingTop = getPaddingTop() + f2 + f4;
        float fN = paddingTop - (N(this.W) * f4);
        this.e1 = fN;
        float paddingTop2 = getPaddingTop() + f5;
        float f17 = this.F;
        float f18 = this.G;
        float f19 = (paddingTop2 + f17) - f18;
        Rect rect2 = this.w0;
        rect2.top = (int) f19;
        rect2.bottom = (int) (((((f19 + f3) + f18) - this.E) + this.D) - f17);
        setBackgroundRect(seekBarCenterX);
        q0(seekBarCenterX, fN, paddingTop);
        super.draw(canvas);
    }

    public void e0(boolean z) {
        if (z) {
            this.p0 = false;
            this.X0 = false;
        }
    }

    public boolean f0() {
        if (this.u0 == null) {
            LinearmotorVibrator linearmotorVibratorE = hdo.e(getContext());
            this.u0 = linearmotorVibratorE;
            this.o0 = linearmotorVibratorE != null;
        }
        if (this.u0 == null) {
            return false;
        }
        if (this.N0 == getMax() || this.N0 == getMin()) {
            LinearmotorVibrator linearmotorVibrator = (LinearmotorVibrator) this.u0;
            int i = this.N0;
            int i2 = this.l;
            hdo.j(linearmotorVibrator, Opcodes.IFNE, i - i2, this.k - i2, 800, zzfjm.zzo);
        } else {
            if (this.k1 == null) {
                this.k1 = Executors.newSingleThreadExecutor();
            }
            this.k1.execute(new e());
        }
        return true;
    }

    public void g0() {
        if (this.n0) {
            if (this.o0 && this.m0 && f0()) {
                return;
            }
            if (this.N0 == getMax() || this.N0 == getMin()) {
                performHapticFeedback(306, 0);
                return;
            }
            if (this.k1 == null) {
                this.k1 = Executors.newSingleThreadExecutor();
            }
            this.k1.execute(new d());
        }
    }

    public Paint getBackgroundPaint() {
        return this.D0;
    }

    public boolean getHasEnlarge() {
        return this.I0;
    }

    public int getLabelHeight() {
        return this.i1.getIntrinsicHeight();
    }

    @Override // android.widget.ProgressBar
    public int getMax() {
        return this.k;
    }

    @Override // android.widget.ProgressBar
    public int getMin() {
        return this.l;
    }

    public float getMoveDamping() {
        return this.d1;
    }

    public int getMoveType() {
        return this.Y0;
    }

    @Override // android.widget.ProgressBar
    public int getProgress() {
        return this.N0;
    }

    public Paint getProgressPaint() {
        return this.E0;
    }

    public int getSeekBarCenterX() {
        return getPaddingStart() + (((getWidth() - getPaddingStart()) - getPaddingEnd()) >> 1);
    }

    public int getSeekBarHeight() {
        return (int) getSeekBarHeightFloat();
    }

    public float getSeekBarHeightFloat() {
        return ((getHeight() - getPaddingTop()) - getPaddingBottom()) - (this.z * 2.0f);
    }

    public Paint getThumbPaint() {
        return this.F0;
    }

    public final void h0() {
        if (this.B1.isEmpty()) {
            Log.d("COUIVerticalSeekBar", "No parameter history available.");
            return;
        }
        StringBuilder sb = new StringBuilder("Parameter Log History:\n");
        for (String str : this.B1) {
            sb.append("-> ");
            sb.append((Object) str);
            sb.append('\n');
        }
        sd2.d("COUIVerticalSeekBar", sb.toString());
    }

    @Override // android.widget.ProgressBar, android.view.View, android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(@NonNull Drawable drawable) {
        if (this.y1 != null) {
            Rect dirtyBounds = drawable.getDirtyBounds();
            invalidate(dirtyBounds.left, dirtyBounds.top, dirtyBounds.right, dirtyBounds.bottom);
        }
    }

    public final void j0() {
        this.T0.setColor(this.O0);
        if (this.M0) {
            this.T0.setShadowLayer(25.0f, 0.0f, 8.0f, this.O0);
        } else {
            this.T0.clearShadowLayer();
        }
    }

    public void k(float f2) {
        float seekBarHeightFloat = getSeekBarHeightFloat();
        float f3 = this.A;
        float f4 = seekBarHeightFloat + (2.0f * f3);
        u0(L(Math.round(((f4 > 0.0f ? (((getHeight() - getPaddingBottom()) - (this.z - f3)) - f2) / f4 : 0.0f) * (getMax() - getMin())) + getMin())), true);
    }

    public void k0() {
        if (this.H0) {
            return;
        }
        p(this.A0);
        ValueAnimator valueAnimator = this.B0;
        if (valueAnimator == null) {
            this.B0 = O(183L, H1);
        } else {
            p(valueAnimator);
        }
        setReleaseAnimatorValues(this.B0);
        this.B0.start();
    }

    public void n0(float f2, float f3) {
        this.u1 = f2;
        this.v1 = f3;
    }

    public void o0(int i, int i2) {
        this.s1 = i;
        this.t1 = i2;
    }

    @Override // com.oplus.aiunit.vision.we0
    public void onAnimationEnd(o41 o41Var) {
        c0(o41Var);
    }

    @Override // com.oplus.aiunit.vision.xe0
    public void onAnimationUpdate(o41 o41Var) {
        Object objN = o41Var.n();
        if (objN == null) {
            return;
        }
        float fFloatValue = ((Float) objN).floatValue();
        float normalSeekBarHeightFloat = getNormalSeekBarHeightFloat();
        setFlingScale(normalSeekBarHeightFloat > 0.0f ? fFloatValue / normalSeekBarHeightFloat : 0.0f);
        float f2 = this.o;
        setLocalProgress(L(Math.round((this.k - this.l) * this.W) + this.l));
        invalidate();
        if (f2 != this.o) {
            this.i0 = (getHeight() - getPaddingBottom()) - fFloatValue;
        }
    }

    @Override // android.widget.ProgressBar, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        hdo.i(getContext());
    }

    @Override // android.widget.ProgressBar, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        w0();
        hdo.l();
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public void onDraw(Canvas canvas) {
        y(canvas);
        v(canvas);
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int paddingStart = this.Z0 + getPaddingStart() + getPaddingEnd();
        if (1073741824 != mode || size < paddingStart) {
            size = paddingStart;
        }
        int i3 = this.f95h1;
        if (i3 > 0 && size2 > i3) {
            size2 = i3;
        }
        setMeasuredDimension(size, size2);
    }

    @Override // android.widget.ProgressBar, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof SavedState) {
            SavedState savedState = (SavedState) parcelable;
            super.onRestoreInstanceState(savedState.getSuperState());
            setProgress(savedState.mSaveProgress);
        }
    }

    @Override // android.widget.ProgressBar, android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.mSaveProgress = this.o;
        return savedState;
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.X0 = false;
        setDrawableBounds(this.y1);
        w0();
        B0();
        D0();
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0039  */
    @Override // android.widget.AbsSeekBar, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!isEnabled()) {
            if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                return false;
            }
            R(motionEvent);
            return true;
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            if (b0()) {
                p(this.C0);
            }
            if (!a0()) {
                w0();
            }
            if (this.j1 && this.l1 == null) {
                W(getContext());
            }
            V();
            this.c1.addMovement(motionEvent);
            this.p0 = false;
            this.X0 = false;
            if (this.C1 != getNormalSeekBarHeightFloat()) {
                this.D1 = false;
            }
            P(motionEvent);
        } else if (action == 1) {
            VelocityTracker velocityTracker = this.c1;
            if (velocityTracker != null) {
                velocityTracker.computeCurrentVelocity(1000, 8000.0f);
                this.o1 = this.c1.getYVelocity();
                sd2.d("COUIVerticalSeekBar", "onTouchEvent ACTION_UP mFlingVelocity = " + this.o1);
            }
            i0();
            r();
            R(motionEvent);
        } else if (action == 2) {
            q();
            X();
            this.c1.addMovement(motionEvent);
            Q(motionEvent);
        } else if (action == 3) {
        }
        return true;
    }

    public void p0(int i, boolean z, boolean z2) {
        this.m = this.o;
        int iMax = Math.max(this.l, Math.min(i, this.k));
        this.n = iMax;
        if (this.m != iMax) {
            if (z) {
                u0(iMax, z2);
            } else {
                setLocalProgress(iMax);
                this.m = iMax;
                E0();
                invalidate();
            }
            l0();
        }
    }

    public final void q0(int i, float f2, float f3) {
        Rect rect = this.x0;
        float f4 = i;
        float f5 = this.B;
        float f6 = this.G0;
        float f7 = f2 - this.G;
        float f8 = this.D;
        rect.set((int) (f4 - ((f5 / 2.0f) - f6)), (int) (f7 + f8), (int) (f4 + ((f5 / 2.0f) - f6)), (int) ((f3 - this.E) + f8));
    }

    public void s0() {
        setPressed(true);
        d0(true);
        l();
    }

    public void setBackgroundEnlargeScale(float f2) {
        this.s = f2;
        D();
        invalidate();
    }

    public void setBackgroundRadius(float f2) {
        this.t = f2;
        D();
        invalidate();
    }

    public void setBackgroundRoundCornerWeight(float f2) {
        this.v = f2;
        invalidate();
    }

    public void setBackgroundWidth(float f2) {
        this.w = f2;
        D();
        invalidate();
    }

    public void setCustomProgressAnimDuration(float f2) {
        if (f2 <= 0.0f) {
            return;
        }
        this.C = f2;
    }

    public void setCustomProgressAnimInterpolator(Interpolator interpolator) {
        this.Q0 = interpolator;
    }

    public void setDeformedListener(f fVar) {
    }

    public void setDeformedParams(ki5 ki5Var) {
        this.W = ki5Var.g();
        this.o = ki5Var.f();
        this.E = ki5Var.c();
        this.G = ki5Var.e();
        this.G0 = ki5Var.h();
        this.D = ki5Var.b();
        this.F = ki5Var.d();
        invalidate();
    }

    public void setEnableAdaptiveVibrator(boolean z) {
        this.m0 = z;
    }

    public void setEnableCustomEnlarge(boolean z) {
        this.H0 = z;
    }

    public void setEnableVibrator(boolean z) {
        this.n0 = z;
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        ColorStateList colorStateList = this.s0;
        Context context = getContext();
        int i = R$color.coui_seekbar_progress_color_normal;
        this.p = H(this, colorStateList, zb2.h(context, i));
        this.j = H(this, this.f96r0, zb2.h(getContext(), R$color.coui_seekbar_background_color_normal));
        this.q = H(this, this.t0, zb2.h(getContext(), i));
    }

    public void setFlingLinearDamping(float f2) {
        ny7 ny7Var;
        if (this.j1) {
            this.r1 = f2;
            if (this.l1 == null || (ny7Var = this.m1) == null) {
                return;
            }
            ny7Var.j0(f2);
        }
    }

    public void setInactiveTrackDrawable(Drawable drawable) {
        Drawable drawable2 = this.y1;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.y1 = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            setDrawableBounds(this.y1);
        }
        invalidate();
    }

    public void setIncrement(int i) {
        this.W0 = Math.abs(i);
    }

    public void setLocalMax(int i) {
        this.k = i;
        D0();
        E0();
        super.setMax(i);
    }

    public void setLocalMin(int i) {
        this.l = i;
        D0();
        E0();
        super.setMin(i);
    }

    public void setLocalProgress(int i) {
        this.o = i;
        this.N0 = M(i);
        super.setProgress(i);
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar
    public void setMax(int i) {
        if (i < getMin()) {
            int min = getMin();
            Log.e("COUIVerticalSeekBar", "setMax : the input params is lower than min. (inputMax:" + i + ",mMin:" + this.l + ")");
            i = min;
        }
        if (i != this.k) {
            setLocalMax(i);
            if (this.o > i) {
                setProgress(i);
            }
        }
        invalidate();
    }

    public void setMaxHeightDeformed(float f2) {
        n0(f2, f2);
    }

    public void setMaxMovingDistance(int i) {
        o0(i, i);
    }

    public void setMaxWidthDeformed(float f2) {
        this.w1 = f2;
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar
    public void setMin(int i) {
        int max = i < 0 ? 0 : i;
        if (i > getMax()) {
            max = getMax();
            Log.e("COUIVerticalSeekBar", "setMin : the input params is greater than max. (inputMin:" + i + ",mMax:" + this.k + ")");
        }
        if (max != this.l) {
            setLocalMin(max);
            if (this.o < max) {
                setProgress(max);
            }
        }
        invalidate();
    }

    public void setMoveDamping(float f2) {
        this.d1 = f2;
    }

    public void setMoveType(int i) {
        this.Y0 = i;
    }

    public void setOnSeekBarChangeListener(g gVar) {
    }

    public void setPaddingVertical(float f2) {
        String str = "setPaddingVertical * paddingVertical = " + f2 + ",hashCode = " + hashCode() + ",time = " + System.currentTimeMillis();
        sd2.d("COUIVerticalSeekBar", str);
        C0(str);
        if (f2 == 0.0f) {
            this.H = this.z1;
        } else {
            this.H = f2;
        }
        D();
        invalidate();
    }

    public void setPhysicalEnabled(boolean z) {
        if (z == this.j1) {
            return;
        }
        sd2.d("COUIVerticalSeekBar", "setPhysicalEnabled * isEnable = " + z + ",hashCode = " + hashCode() + ",time = " + System.currentTimeMillis());
        if (z) {
            this.j1 = true;
            B0();
        } else {
            w0();
            this.j1 = false;
        }
    }

    @Override // android.widget.ProgressBar
    public void setProgress(int i) {
        setProgress(i, false);
    }

    public void setProgressColor(@NonNull ColorStateList colorStateList) {
        if (colorStateList != null) {
            this.s0 = colorStateList;
            this.p = H(this, colorStateList, zb2.h(getContext(), R$color.coui_seekbar_progress_color_normal));
            invalidate();
        }
    }

    public void setProgressContentDescription(String str) {
        this.g1 = str;
    }

    public void setProgressEnlargeScale(float f2) {
        this.I = f2;
        D();
        invalidate();
    }

    public void setProgressRadius(float f2) {
        this.L = f2;
        D();
        invalidate();
    }

    public void setProgressRoundCornerWeight(float f2) {
        this.Q = f2;
        D();
        invalidate();
    }

    public void setProgressWidth(float f2) {
        this.R = f2;
        D();
        invalidate();
    }

    public void setSeekBarBackgroundColor(@NonNull ColorStateList colorStateList) {
        if (colorStateList != null) {
            this.f96r0 = colorStateList;
            this.j = H(this, colorStateList, zb2.h(getContext(), R$color.coui_seekbar_background_color_normal));
            invalidate();
        }
    }

    public void setSupportDeformation(boolean z) {
        this.K0 = z;
    }

    public void setText(String str) {
        this.S0 = str;
        invalidate();
    }

    public void setTextColor(int i) {
        if (this.O0 != i) {
            this.O0 = i;
            j0();
            invalidate();
        }
    }

    public void setTextMarginTop(float f2) {
        if (this.h0 != f2) {
            this.h0 = f2;
            invalidate();
        }
    }

    public void setTextShadowEnabled(boolean z) {
        if (this.M0 != z) {
            this.M0 = z;
            j0();
            invalidate();
        }
    }

    public void setTextTypeface(Typeface typeface) {
        if (typeface == null || typeface.equals(this.T0.getTypeface())) {
            return;
        }
        this.T0.setTypeface(typeface);
        invalidate();
    }

    @Override // android.widget.AbsSeekBar
    public void setThumb(Drawable drawable) {
        super.setThumb(drawable);
        r0();
    }

    public void setThumbColor(@NonNull ColorStateList colorStateList) {
        if (colorStateList != null) {
            this.t0 = colorStateList;
            this.q = H(this, colorStateList, zb2.h(getContext(), R$color.coui_seekbar_progress_color_normal));
            invalidate();
        }
    }

    public final ValueAnimator t(boolean z) {
        Interpolator interpolator;
        ValueAnimator valueAnimator = new ValueAnimator();
        if (z || (interpolator = this.Q0) == null) {
            valueAnimator.setInterpolator(G1);
        } else {
            valueAnimator.setInterpolator(interpolator);
        }
        valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.oplus.aiunit.vision.vh2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                COUIVerticalSeekBar.b(this.i, valueAnimator2);
            }
        });
        valueAnimator.addListener(new c(z));
        return valueAnimator;
    }

    public final Paint u() {
        Paint paint = new Paint(1);
        paint.setDither(true);
        return paint;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void u0(int i, boolean z) {
        int i2 = this.o;
        ValueAnimator valueAnimator = this.C0;
        if (valueAnimator == null) {
            this.C0 = t(z);
        } else {
            p(valueAnimator);
        }
        if (!z) {
            float f2 = this.C;
            if (f2 != -1.0f) {
                this.C0.setDuration((long) f2);
            } else {
                int i3 = this.k - this.l;
                long jAbs = (long) ((i3 > 0 ? Math.abs(i - i2) / i3 : 0.0f) * 483.0f);
                if (jAbs < 150) {
                    jAbs = 150;
                }
                this.C0.setDuration(jAbs);
            }
        }
        float f3 = i2;
        float f4 = this.A1;
        this.C0.setValues(PropertyValuesHolder.ofFloat("progressLength", f3 * f4, i * f4));
        this.C0.start();
    }

    public void v(Canvas canvas) {
        if (this.k0) {
            z(canvas);
        }
        if (this.l0) {
            B(canvas);
        }
        if (this.L0) {
            A(canvas);
        }
    }

    public final void w(Canvas canvas, boolean z) {
        this.x1.reset();
        if (z) {
            OplusPath oplusPath = new OplusPath(this.x1);
            Rect rect = this.z0;
            float f2 = rect.left;
            float f3 = rect.top;
            float f4 = rect.right;
            float f5 = rect.bottom;
            float f6 = this.x;
            oplusPath.addSmoothRoundRect(f2, f3, f4, f5, f6, f6, this.Q, Path.Direction.CCW);
        } else {
            Path path = this.x1;
            Rect rect2 = this.z0;
            float f7 = rect2.left;
            float f8 = rect2.top;
            float f9 = rect2.right;
            float f10 = rect2.bottom;
            float f11 = this.x;
            path.addRoundRect(f7, f8, f9, f10, f11, f11, Path.Direction.CCW);
        }
        canvas.save();
        canvas.clipPath(this.x1);
        this.y1.draw(canvas);
        canvas.restore();
    }

    public void w0() {
        ny7 ny7Var;
        if (!this.j1 || this.l1 == null || (ny7Var = this.m1) == null) {
            return;
        }
        ny7Var.n0();
    }

    public final void x(Canvas canvas, boolean z) {
        this.D0.setColor(this.j);
        if (!z) {
            Rect rect = this.z0;
            float f2 = rect.left;
            float f3 = rect.top;
            float f4 = rect.right;
            float f5 = rect.bottom;
            float f6 = this.x;
            canvas.drawRoundRect(f2, f3, f4, f5, f6, f6, this.D0);
            return;
        }
        OplusCanvas oplusCanvas = new OplusCanvas(canvas);
        Rect rect2 = this.z0;
        float f7 = rect2.left;
        float f8 = rect2.top;
        float f9 = rect2.right;
        float f10 = rect2.bottom;
        float f11 = this.x;
        oplusCanvas.drawSmoothRoundRect(f7, f8, f9, f10, f11, f11, this.D0, this.v);
    }

    public void x0() {
        if (this.H0) {
            return;
        }
        p(this.A0);
        this.A0.start();
    }

    public void y(Canvas canvas) {
        boolean z = this.q0 && this.v != 0.0f;
        if (this.y1 != null) {
            w(canvas, z);
        } else {
            x(canvas, z);
        }
    }

    public boolean y0(MotionEvent motionEvent, View view) {
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        return x >= 0.0f && x <= ((float) view.getWidth()) && y >= ((float) view.getPaddingTop()) && y <= ((float) (view.getHeight() - view.getPaddingBottom()));
    }

    public COUIVerticalSeekBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.couiVerticalSeekBarStyle);
    }

    @Override // android.widget.ProgressBar
    public void setProgress(int i, boolean z) {
        p0(i, z, false);
    }

    public COUIVerticalSeekBar(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, zb2.j(context) ? R$style.COUIVerticalSeekBar_Dark : R$style.COUIVerticalSeekBar);
    }

    public COUIVerticalSeekBar(Context context, AttributeSet attributeSet, int i, int i2) throws Resources.NotFoundException {
        super(context, attributeSet, i, i2);
        this.i = getResources().getString(R$string.coui_seek_bar_role_description);
        this.k = 100;
        this.l = 0;
        this.m = 0;
        this.n = 0;
        this.o = 0;
        this.r = 0;
        this.C = -1.0f;
        this.W = 0.0f;
        this.k0 = false;
        this.l0 = false;
        this.m0 = true;
        this.n0 = true;
        this.o0 = true;
        this.p0 = false;
        this.q0 = false;
        this.f96r0 = null;
        this.s0 = null;
        this.t0 = null;
        this.u0 = null;
        this.v0 = new Path();
        this.w0 = new Rect();
        this.x0 = new Rect();
        this.y0 = new Rect();
        this.z0 = new Rect();
        this.I0 = false;
        this.J0 = false;
        this.M0 = true;
        this.Q0 = null;
        this.W0 = 1;
        this.X0 = false;
        this.Y0 = 1;
        this.b1 = r3l.b(500.0d, 30.0d);
        this.d1 = 0.0f;
        this.e1 = 0.0f;
        this.j1 = false;
        this.o1 = 0.0f;
        this.p1 = 2.8f;
        this.q1 = 1.0f;
        this.r1 = 15.0f;
        this.s1 = 30;
        this.t1 = 30;
        this.u1 = 28.5f;
        this.v1 = 28.5f;
        this.w1 = 4.7f;
        this.x1 = new Path();
        this.B1 = new LinkedList();
        this.D1 = true;
        if (attributeSet != null) {
            this.f1 = attributeSet.getStyleAttribute();
        }
        if (this.f1 == 0) {
            this.f1 = i;
        }
        cc2.c(this, false);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUIVerticalSeekBar, i, i2);
        this.n0 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIVerticalSeekBar_couiVerticalSeekBarEnableVibrator, true);
        this.m0 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIVerticalSeekBar_couiVerticalSeekBarAdaptiveVibrator, false);
        this.j1 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIVerticalSeekBar_couiVerticalSeekBarPhysicsEnable, true);
        this.k0 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIVerticalSeekBar_couiVerticalSeekBarShowProgress, true);
        this.l0 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIVerticalSeekBar_couiVerticalSeekBarShowThumb, true);
        this.J0 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIVerticalSeekBar_couiVerticalSeekBarProgressFull, false);
        this.L0 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIVerticalSeekBar_couiVerticalSeekBarShowText, false);
        this.K0 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIVerticalSeekBar_couiVerticalSeekBarDeformation, false);
        this.f96r0 = typedArrayObtainStyledAttributes.getColorStateList(R$styleable.COUIVerticalSeekBar_couiVerticalSeekBarBackgroundColor);
        this.s0 = typedArrayObtainStyledAttributes.getColorStateList(R$styleable.COUIVerticalSeekBar_couiVerticalSeekBarProgressColor);
        this.t0 = typedArrayObtainStyledAttributes.getColorStateList(R$styleable.COUIVerticalSeekBar_couiVerticalSeekBarThumbColor);
        this.O0 = typedArrayObtainStyledAttributes.getColor(R$styleable.COUIVerticalSeekBar_couiVerticalSeekBarTextColor, getResources().getColor(R$color.coui_seekbar_text_color));
        this.t = typedArrayObtainStyledAttributes.getDimension(R$styleable.COUIVerticalSeekBar_couiVerticalSeekBarBackgroundRadius, getResources().getDimension(R$dimen.coui_seekbar_background_radius));
        this.L = typedArrayObtainStyledAttributes.getDimension(R$styleable.COUIVerticalSeekBar_couiVerticalSeekBarProgressRadius, getResources().getDimension(R$dimen.coui_seekbar_progress_radius));
        this.v = typedArrayObtainStyledAttributes.getFloat(R$styleable.COUIVerticalSeekBar_couiVerticalSeekBarBackgroundRoundCornerWeight, 0.0f);
        this.Q = typedArrayObtainStyledAttributes.getFloat(R$styleable.COUIVerticalSeekBar_couiVerticalSeekBarProgressRoundCornerWeight, 0.0f);
        float dimension = getResources().getDimension(R$dimen.coui_vertical_seekbar_progress_padding_vertical);
        this.z1 = dimension;
        float dimension2 = typedArrayObtainStyledAttributes.getDimension(R$styleable.COUIVerticalSeekBar_couiVerticalSeekBarProgressPaddingVertical, dimension);
        this.H = dimension2;
        if (dimension2 == 0.0f) {
            this.H = this.z1;
        }
        this.w = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUIVerticalSeekBar_couiVerticalSeekBarBackgroundWidth, (int) (this.t * 2.0f));
        this.R = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUIVerticalSeekBar_couiVerticalSeekBarProgressWidth, (int) (this.L * 2.0f));
        this.Z0 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R$styleable.COUIVerticalSeekBar_couiVerticalSeekBarMinWidth, getResources().getDimensionPixelSize(R$dimen.coui_vertical_seekbar_view_min_width));
        this.f95h1 = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUIVerticalSeekBar_couiVerticalSeekBarMaxHeight, 0);
        this.s = typedArrayObtainStyledAttributes.getFloat(R$styleable.COUIVerticalSeekBar_couiVerticalSeekBarBackGroundEnlargeScale, 6.0f);
        this.I = typedArrayObtainStyledAttributes.getFloat(R$styleable.COUIVerticalSeekBar_couiVerticalSeekBarProgressEnlargeScale, 4.0f);
        this.u = typedArrayObtainStyledAttributes.getFloat(R$styleable.COUIVerticalSeekBar_couiVerticalSeekBarBackGroundRadiusEnlargeScale, this.s);
        this.M = typedArrayObtainStyledAttributes.getFloat(R$styleable.COUIVerticalSeekBar_couiVerticalSeekBarProgressRadiusEnlargeScale, this.I);
        this.S0 = typedArrayObtainStyledAttributes.getString(R$styleable.COUIVerticalSeekBar_couiVerticalSeekBarText);
        this.h0 = typedArrayObtainStyledAttributes.getDimension(R$styleable.COUIVerticalSeekBar_couiVerticalSeekBarTextMarginTop, getResources().getDimension(R$dimen.coui_vertical_seekbar_text_padding_top));
        typedArrayObtainStyledAttributes.recycle();
        this.i1 = new q6n(getContext());
        this.o0 = hdo.h(context);
        this.q0 = d6h.f();
        Y();
        r0();
        D();
    }
}
