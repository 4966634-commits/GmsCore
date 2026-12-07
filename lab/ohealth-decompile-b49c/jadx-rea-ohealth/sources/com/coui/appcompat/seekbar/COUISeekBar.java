package com.coui.appcompat.seekbar;

import android.animation.AnimatorSet;
import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextPaint;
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
import androidx.core.view.animation.PathInterpolatorCompat;
import androidx.dynamicanimation.animation.FloatPropertyCompat;
import androidx.dynamicanimation.animation.FloatValueHolder;
import com.alibaba.fastjson.asm.Opcodes;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.coui.appcompat.seekbar.COUISeekBar;
import com.google.android.gms.internal.wear_companion.zzfjm;
import com.heytap.health.protocol.dm.DMProto$DMCmdId;
import com.oplus.aiunit.vision.cc2;
import com.oplus.aiunit.vision.d6h;
import com.oplus.aiunit.vision.fc2;
import com.oplus.aiunit.vision.gk3;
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
import com.oplus.aiunit.vision.zg2;
import com.oplus.graphics.OplusCanvas;
import com.oplus.graphics.OplusPathAdapter;
import com.oplus.os.LinearmotorVibrator;
import com.support.seekbar.R$attr;
import com.support.seekbar.R$color;
import com.support.seekbar.R$dimen;
import com.support.seekbar.R$string;
import com.support.seekbar.R$style;
import com.support.seekbar.R$styleable;
import java.math.BigDecimal;
import java.text.NumberFormat;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadPoolExecutor;

@RequiresApi(api = 22)
/* loaded from: classes9.dex */
public class COUISeekBar extends AbsSeekBar implements we0, xe0 {
    public static final Interpolator D1 = new yd2();
    public static final Interpolator E1 = new fc2();
    public int A;
    public float A0;
    public Interpolator A1;
    public int B;
    public Paint B0;
    public Interpolator B1;
    public int C;
    public float C0;
    public RectF C1;
    public float D;
    public boolean D0;
    public float E;
    public boolean E0;
    public float F;
    public boolean F0;
    public float G;
    public Path G0;
    public float H;
    public Path H0;
    public float I;
    public m I0;
    public m J0;
    public p3l K0;
    public float L;
    public int L0;
    public float M;
    public l M0;
    public boolean N0;
    public int O0;
    public int P0;
    public float Q;
    public float Q0;
    public float R;
    public r3l R0;
    public VelocityTracker S0;
    public boolean T0;
    public float U0;
    public int V0;
    public float W;
    public int W0;
    public q6n X0;
    public boolean Y0;
    public ExecutorService Z0;
    public int a1;
    public int b1;
    public uje c1;
    public float d0;
    public ny7 d1;
    public float e0;
    public wy7 e1;
    public float f0;
    public float f1;
    public float g0;
    public float g1;
    public float h0;

    /* renamed from: h1, reason: collision with root package name */
    public float f91h1;
    public final String i;
    public int i0;
    public float i1;
    public float j;
    public int j0;
    public int j1;
    public float k;
    public int k0;
    public float k1;
    public boolean l;
    public float l0;
    public float l1;
    public boolean m;
    public Paint m0;
    public float m1;
    public boolean n;
    public LinearGradient n0;
    public Locale n1;
    public Object o;
    public LinearGradient o0;
    public NumberFormat o1;
    public int p;
    public boolean p0;
    public com.coui.appcompat.animation.dynamicanimation.b p1;
    public float q;
    public boolean q0;
    public FloatPropertyCompat<COUISeekBar> q1;
    public int r;

    /* renamed from: r0, reason: collision with root package name */
    public float f92r0;
    public com.coui.appcompat.animation.dynamicanimation.b r1;
    public int s;
    public float s0;
    public FloatPropertyCompat<COUISeekBar> s1;
    public int t;
    public float t0;
    public com.coui.appcompat.animation.dynamicanimation.b t1;
    public int u;
    public float u0;
    public com.coui.appcompat.animation.dynamicanimation.b u1;
    public int v;
    public float v0;
    public COUIDynamicAnimation.q v1;
    public boolean w;
    public RectF w0;
    public com.coui.appcompat.animation.dynamicanimation.b w1;
    public ColorStateList x;
    public RectF x0;
    public Path x1;
    public ColorStateList y;
    public ValueAnimator y0;
    public RectF y1;
    public ColorStateList z;
    public ValueAnimator z0;
    public AnimatorSet z1;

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

        public /* synthetic */ SavedState(Parcel parcel, b bVar) {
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

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            COUISeekBar cOUISeekBar = COUISeekBar.this;
            if (cOUISeekBar.w) {
                LinearmotorVibrator linearmotorVibrator = (LinearmotorVibrator) cOUISeekBar.o;
                int i = cOUISeekBar.r;
                int i2 = cOUISeekBar.v;
                hdo.j(linearmotorVibrator, DMProto$DMCmdId.CMD_DEVICE_AOD_SETTING_CHANGED_SMALL_VALUE, i - i2, cOUISeekBar.u - i2, 200, 2000);
            }
        }
    }

    public class b extends FloatPropertyCompat<COUISeekBar> {
        public b(String str) {
            super(str);
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public float getValue(COUISeekBar cOUISeekBar) {
            return cOUISeekBar.getCurThumbRadius();
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void setValue(COUISeekBar cOUISeekBar, float f) {
            cOUISeekBar.setCurThumbRadius(f);
        }
    }

    public class c extends FloatPropertyCompat<COUISeekBar> {
        public c(String str) {
            super(str);
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public float getValue(COUISeekBar cOUISeekBar) {
            return cOUISeekBar.getCurGlitterEffectValue();
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void setValue(COUISeekBar cOUISeekBar, float f) {
            cOUISeekBar.setCurGlitterEffectValue(f);
        }
    }

    public class d implements COUIDynamicAnimation.r {
        public d() {
        }

        @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.r
        public void onAnimationUpdate(COUIDynamicAnimation cOUIDynamicAnimation, float f, float f2) {
            COUISeekBar cOUISeekBar = COUISeekBar.this;
            cOUISeekBar.j = f / 1000.0f;
            cOUISeekBar.invalidate();
        }
    }

    public class e implements COUIDynamicAnimation.r {
        public e() {
        }

        @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.r
        public void onAnimationUpdate(COUIDynamicAnimation cOUIDynamicAnimation, float f, float f2) {
            COUISeekBar.this.v0(f);
        }
    }

    public class f implements COUIDynamicAnimation.r {
        public f() {
        }

        @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.r
        public void onAnimationUpdate(COUIDynamicAnimation cOUIDynamicAnimation, float f, float f2) {
            float f3 = f / 100000.0f;
            COUISeekBar cOUISeekBar = COUISeekBar.this;
            float f4 = cOUISeekBar.k;
            if (f4 > 1.0f) {
                double d = f3;
                cOUISeekBar.f92r0 = cOUISeekBar.D(d, cOUISeekBar.j1);
                COUISeekBar cOUISeekBar2 = COUISeekBar.this;
                cOUISeekBar2.s0 = cOUISeekBar2.D(d, cOUISeekBar2.j1 + COUISeekBar.this.k1);
                COUISeekBar cOUISeekBar3 = COUISeekBar.this;
                cOUISeekBar3.t0 = cOUISeekBar3.D(d, cOUISeekBar3.l1);
                COUISeekBar.this.c0();
                COUISeekBar.this.invalidate();
                return;
            }
            if (f4 < 0.0f) {
                double d2 = f3;
                cOUISeekBar.v0 = cOUISeekBar.D(d2, cOUISeekBar.j1);
                COUISeekBar cOUISeekBar4 = COUISeekBar.this;
                cOUISeekBar4.u0 = cOUISeekBar4.D(d2, cOUISeekBar4.j1 + COUISeekBar.this.k1);
                COUISeekBar cOUISeekBar5 = COUISeekBar.this;
                cOUISeekBar5.t0 = cOUISeekBar5.D(d2, cOUISeekBar5.l1);
                COUISeekBar.this.c0();
                COUISeekBar.this.invalidate();
            }
        }
    }

    public class g extends AccessibilityDelegateCompat {
        public g() {
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
            accessibilityNodeInfoCompat.addAction(AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_SET_PROGRESS);
            accessibilityNodeInfoCompat.setRangeInfo(AccessibilityNodeInfoCompat.RangeInfoCompat.obtain(1, COUISeekBar.this.getMin(), COUISeekBar.this.getMax(), COUISeekBar.this.getProgress()));
            accessibilityNodeInfoCompat.setRoleDescription(COUISeekBar.this.i);
            COUISeekBar cOUISeekBar = COUISeekBar.this;
            accessibilityNodeInfoCompat.setStateDescription(cOUISeekBar.P(cOUISeekBar.getProgress()));
            if (COUISeekBar.this.isEnabled()) {
                int progress = COUISeekBar.this.getProgress();
                if (progress > COUISeekBar.this.getMin()) {
                    accessibilityNodeInfoCompat.addAction(8192);
                }
                if (progress < COUISeekBar.this.getMax()) {
                    accessibilityNodeInfoCompat.addAction(4096);
                }
            }
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        public boolean performAccessibilityAction(View view, int i, Bundle bundle) {
            if (!COUISeekBar.this.isEnabled()) {
                return false;
            }
            if (i == 4096) {
                COUISeekBar cOUISeekBar = COUISeekBar.this;
                cOUISeekBar.I0(cOUISeekBar.getProgress() + COUISeekBar.this.L0, false, true);
                COUISeekBar cOUISeekBar2 = COUISeekBar.this;
                cOUISeekBar2.announceForAccessibility(cOUISeekBar2.P(cOUISeekBar2.getProgress()));
                return true;
            }
            if (i != 8192) {
                return super.performAccessibilityAction(view, i, bundle);
            }
            COUISeekBar cOUISeekBar3 = COUISeekBar.this;
            cOUISeekBar3.I0(cOUISeekBar3.getProgress() - COUISeekBar.this.L0, false, true);
            COUISeekBar cOUISeekBar4 = COUISeekBar.this;
            cOUISeekBar4.announceForAccessibility(cOUISeekBar4.P(cOUISeekBar4.getProgress()));
            return true;
        }
    }

    public class h implements u3l {
        public h() {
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
            if (COUISeekBar.this.Q0 != p3lVar.e()) {
                if (COUISeekBar.this.isEnabled()) {
                    COUISeekBar.this.Q0 = (float) p3lVar.c();
                } else {
                    COUISeekBar.this.Q0 = 0.0f;
                }
                COUISeekBar.this.invalidate();
            }
        }
    }

    public class i implements COUIDynamicAnimation.q {
        public final /* synthetic */ boolean a;
        public final /* synthetic */ boolean b;

        public i(boolean z, boolean z2) {
            this.a = z;
            this.b = z2;
        }

        @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.q
        public void onAnimationEnd(COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f, float f2) {
            if (COUISeekBar.this.M0 != null) {
                l lVar = COUISeekBar.this.M0;
                COUISeekBar cOUISeekBar = COUISeekBar.this;
                lVar.X6(cOUISeekBar, cOUISeekBar.t, this.a);
            }
            COUISeekBar.this.S0(this.a, this.b);
        }
    }

    public class j implements Runnable {
        public j() {
        }

        @Override // java.lang.Runnable
        public void run() {
            COUISeekBar cOUISeekBar = COUISeekBar.this;
            if (cOUISeekBar.w) {
                cOUISeekBar.performHapticFeedback(305, 0);
            }
        }
    }

    public interface k {
    }

    public interface l {
        void X6(COUISeekBar cOUISeekBar, int i, boolean z);

        void y6(COUISeekBar cOUISeekBar);

        void z9(COUISeekBar cOUISeekBar);
    }

    public final class m {
        public final int a;
        public OplusPathAdapter b;

        public m(Path path) {
            this.b = null;
            int iA = d6h.a();
            this.a = iA;
            if (iA == 1) {
                this.b = new OplusPathAdapter(path, iA);
            }
        }

        public OplusPathAdapter a() {
            return this.b;
        }

        public int b() {
            return this.a;
        }
    }

    public COUISeekBar(Context context) {
        this(context, null);
    }

    private void A0() {
        VelocityTracker velocityTracker = this.S0;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.S0 = null;
        }
    }

    private void H(Canvas canvas) {
        if (this.D0) {
            int iB = this.J0.b();
            if (iB == 0) {
                this.B0.setColor(this.A);
                if (this.L == 0.0f) {
                    RectF rectF = this.x0;
                    float f2 = this.I;
                    canvas.drawRoundRect(rectF, f2 / 2.0f, f2 / 2.0f, this.B0);
                    return;
                } else {
                    OplusCanvas oplusCanvas = new OplusCanvas(canvas);
                    RectF rectF2 = this.x0;
                    float f3 = this.I;
                    oplusCanvas.drawSmoothRoundRect(rectF2, f3 / 2.0f, f3 / 2.0f, this.B0, this.L);
                    return;
                }
            }
            if (iB != 1) {
                this.B0.setColor(this.A);
                RectF rectF3 = this.x0;
                float f4 = this.I;
                canvas.drawRoundRect(rectF3, f4 / 2.0f, f4 / 2.0f, this.B0);
                return;
            }
            this.H0.reset();
            canvas.save();
            OplusPathAdapter oplusPathAdapterA = this.J0.a();
            RectF rectF4 = this.x0;
            float f5 = this.I;
            oplusPathAdapterA.addSmoothRoundRect(rectF4, f5 / 2.0f, f5 / 2.0f, Path.Direction.CCW);
            canvas.clipPath(this.H0);
            canvas.drawColor(this.A);
            canvas.restore();
        }
    }

    private int U(int i2) {
        int i3 = this.u;
        int i4 = this.v;
        int i5 = i3 - i4;
        return Math.max(i4 - i5, Math.min(i2, i3 + i5));
    }

    private void W0(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        float f2 = x - this.A0;
        int i2 = this.u - this.v;
        if (r0()) {
            f2 = -f2;
        }
        float f3 = i2;
        K0((this.r / f3) + ((f2 * u()) / getSeekBarWidth()), false);
        M();
        this.t1.x(this.k * 1000.0f);
        int iU = U(Math.round((this.k * f3) + getMin()));
        int i3 = this.r;
        int i4 = this.t;
        setLocalProgress(iU);
        if (i3 != this.r) {
            this.A0 = x;
            l lVar = this.M0;
            if (lVar != null) {
                lVar.X6(this, this.t, true);
            }
            if (i4 != this.t) {
                z0();
            }
        }
        VelocityTracker velocityTracker = this.S0;
        if (velocityTracker != null) {
            velocityTracker.computeCurrentVelocity(100);
            M0(this.S0.getXVelocity());
        }
    }

    private void X0(MotionEvent motionEvent) {
        float start;
        int seekBarWidth;
        int iRound = Math.round(((motionEvent.getX() - this.A0) * u()) + this.A0);
        if (r0()) {
            start = ((getWidth() - iRound) - getEnd()) - this.g0;
            seekBarWidth = getSeekBarWidth();
        } else {
            start = (iRound - getStart()) - this.g0;
            seekBarWidth = getSeekBarWidth();
        }
        K0(start / seekBarWidth, false);
        M();
        this.t1.x(this.k * 1000.0f);
        int iU = U(Math.round((this.k * (getMax() - getMin())) + getMin()));
        int i2 = this.r;
        int i3 = this.t;
        setLocalProgress(iU);
        if (i2 != this.r) {
            this.A0 = iRound;
            l lVar = this.M0;
            if (lVar != null) {
                lVar.X6(this, this.t, true);
            }
            if (i3 != this.t) {
                z0();
            }
        }
    }

    private void Y0() {
        if (!this.Y0 || this.c1 == null || this.d1 == null) {
            return;
        }
        int seekBarWidth = getSeekBarWidth();
        sd2.d("COUISeekBar", "COUISeekBar updateBehavior : setActiveFrame:" + seekBarWidth);
        this.d1.h0(0.0f, (float) seekBarWidth);
    }

    public static /* synthetic */ void a(COUISeekBar cOUISeekBar, ValueAnimator valueAnimator) {
        cOUISeekBar.R(valueAnimator);
        cOUISeekBar.invalidate();
    }

    public static /* synthetic */ void b(COUISeekBar cOUISeekBar, ValueAnimator valueAnimator) {
        cOUISeekBar.R(valueAnimator);
        cOUISeekBar.invalidate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getCurGlitterEffectValue() {
        return this.l0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getCurThumbRadius() {
        return this.R;
    }

    private float getDeformationFlingScale() {
        float f2 = this.k;
        return f2 > 1.0f ? ((f2 - 1.0f) / 5.0f) + 1.0f : f2 < 0.0f ? f2 / 5.0f : f2;
    }

    @NonNull
    private p3l getFastMoveSpring() {
        if (this.K0 == null) {
            h0();
        }
        return this.K0;
    }

    private float getHeightBottomDeformedValue() {
        float f2;
        float f3;
        if (r0()) {
            f2 = this.u0;
            f3 = this.f92r0;
        } else {
            f2 = this.f92r0;
            f3 = this.u0;
        }
        return f2 - f3;
    }

    private float getHeightTopDeformedValue() {
        float f2;
        float f3;
        if (r0()) {
            f2 = this.v0;
            f3 = this.s0;
        } else {
            f2 = this.s0;
            f3 = this.v0;
        }
        return f2 - f3;
    }

    private void k0() {
        VelocityTracker velocityTracker = this.S0;
        if (velocityTracker == null) {
            this.S0 = VelocityTracker.obtain();
        } else {
            velocityTracker.clear();
        }
    }

    private void n0() {
        if (this.S0 == null) {
            this.S0 = VelocityTracker.obtain();
        }
    }

    private void o0() {
        this.p = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        ViewCompat.setAccessibilityDelegate(this, new g());
        Paint paint = new Paint(1);
        this.B0 = paint;
        paint.setDither(true);
        TextPaint textPaint = new TextPaint(1);
        this.m0 = textPaint;
        textPaint.setColor(ViewCompat.MEASURED_STATE_MASK);
        this.I0 = new m(this.G0);
        this.J0 = new m(this.H0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCurGlitterEffectValue(float f2) {
        this.l0 = f2;
        this.k0 = C(f2);
        invalidate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCurThumbRadius(float f2) {
        this.R = f2;
        invalidate();
    }

    private void setDeformationScale(float f2) {
        if (f2 > 1.0f) {
            f2 = ((f2 - 1.0f) * 5.0f) + 1.0f;
        } else if (f2 < 0.0f) {
            f2 *= 5.0f;
        }
        float fMax = Math.max(-1.0f, Math.min(f2, 2.0f));
        this.k = fMax;
        this.j = fMax;
    }

    private void setFlingScale(float f2) {
        if (this.q0) {
            v(f2);
            setDeformationScale(f2);
        } else {
            float fMax = Math.max(0.0f, Math.min(f2, 1.0f));
            this.k = fMax;
            this.j = fMax;
        }
    }

    private void t() {
        if (getParent() instanceof ViewGroup) {
            ((ViewGroup) getParent()).requestDisallowInterceptTouchEvent(true);
        }
    }

    public final void A() {
        float f2 = this.k;
        if (f2 <= 0.0f || f2 >= 1.0f) {
            return;
        }
        E0();
    }

    public final void B() {
        ExecutorService executorService = this.Z0;
        if (executorService instanceof ThreadPoolExecutor) {
            ((ThreadPoolExecutor) executorService).getQueue().clear();
        }
    }

    public void B0() {
        x(this.y0);
        ValueAnimator valueAnimator = this.z0;
        if (valueAnimator == null) {
            this.z0 = X(183L, E1);
        } else {
            x(valueAnimator);
        }
        setReleaseAnimatorValues(this.z0);
        this.z0.start();
    }

    public final int C(float f2) {
        return (int) Math.round((1.0d - Math.exp((-(Math.log(85.0d) / 360.0d)) * f2)) * 255.0d);
    }

    public void C0() {
        if (this.E0) {
            float f2 = this.R;
            if (f2 != this.d0) {
                this.p1.r(f2);
                this.p1.x(this.d0);
            }
        }
    }

    public final float D(double d2, float f2) {
        return (float) (f2 * (1.0d - Math.exp(d2 * (-11.5d))));
    }

    public void D0() {
        if (!this.T0) {
            if (this.k < 1.0f) {
                this.p0 = false;
            }
        } else {
            float f2 = this.k;
            if (f2 >= 1.0f || f2 <= 0.0f) {
                return;
            }
            this.p0 = false;
        }
    }

    public void E(Canvas canvas, float f2) {
        H(canvas);
        F(canvas);
        I(canvas);
    }

    public void E0() {
        if (this.q0) {
            this.s0 = 0.0f;
            this.f92r0 = 0.0f;
            this.t0 = 0.0f;
            this.v0 = 0.0f;
            this.u0 = 0.0f;
            c0();
        }
    }

    public void F(Canvas canvas) {
        if (this.F0) {
            if (this.T0) {
                if (r0()) {
                    float f2 = this.k;
                    if (f2 >= 1.0f) {
                        G0();
                    } else if (f2 <= 0.0f) {
                        H0();
                    }
                } else {
                    float f3 = this.k;
                    if (f3 >= 1.0f) {
                        H0();
                    } else if (f3 <= 0.0f) {
                        G0();
                    }
                }
            } else if (r0()) {
                if (this.k >= 1.0f) {
                    G0();
                }
            } else if (this.k >= 1.0f) {
                H0();
            }
            this.m0.setAlpha(this.k0);
            RectF rectF = this.x0;
            float f4 = this.I;
            canvas.drawRoundRect(rectF, f4 / 2.0f, f4 / 2.0f, this.m0);
        }
    }

    public void F0() {
        int seekBarCenterY = getSeekBarCenterY();
        float start = (getStart() + this.g0) - (this.G / 2.0f);
        float width = ((getWidth() - getEnd()) - this.g0) + (this.G / 2.0f);
        if (r0()) {
            RectF rectF = this.w0;
            float f2 = (start - this.s0) + this.v0;
            float f3 = seekBarCenterY;
            float f4 = this.G;
            float f5 = this.t0;
            rectF.set(f2, f3 - ((f4 / 2.0f) - f5), (width - this.f92r0) + this.u0, f3 + ((f4 / 2.0f) - f5));
            return;
        }
        RectF rectF2 = this.w0;
        float f6 = (start - this.u0) + this.f92r0;
        float f7 = seekBarCenterY;
        float f8 = this.G;
        float f9 = this.t0;
        rectF2.set(f6, f7 - ((f8 / 2.0f) - f9), (width + this.s0) - this.v0, f7 + ((f8 / 2.0f) - f9));
    }

    public void G(Canvas canvas) {
        int iB = this.I0.b();
        if (iB == 0) {
            this.B0.setColor(this.B);
            if (this.F == 0.0f) {
                RectF rectF = this.w0;
                float f2 = this.G;
                canvas.drawRoundRect(rectF, f2 / 2.0f, f2 / 2.0f, this.B0);
                return;
            } else {
                OplusCanvas oplusCanvas = new OplusCanvas(canvas);
                RectF rectF2 = this.w0;
                float f3 = this.G;
                oplusCanvas.drawSmoothRoundRect(rectF2, f3 / 2.0f, f3 / 2.0f, this.B0, this.F);
                return;
            }
        }
        if (iB != 1) {
            this.B0.setColor(this.B);
            RectF rectF3 = this.w0;
            float f4 = this.G;
            canvas.drawRoundRect(rectF3, f4 / 2.0f, f4 / 2.0f, this.B0);
            return;
        }
        this.G0.reset();
        canvas.save();
        OplusPathAdapter oplusPathAdapterA = this.I0.a();
        RectF rectF4 = this.w0;
        float f5 = this.G;
        oplusPathAdapterA.addSmoothRoundRect(rectF4, f5 / 2.0f, f5 / 2.0f, Path.Direction.CCW);
        canvas.clipPath(this.G0);
        canvas.drawColor(this.B);
        canvas.restore();
    }

    public final void G0() {
        if (this.o0 == null) {
            RectF rectF = this.x0;
            this.o0 = new LinearGradient(rectF.left, 0.0f, rectF.right, 0.0f, this.j0, this.i0, Shader.TileMode.CLAMP);
        }
        this.m0.setShader(this.o0);
    }

    public final void H0() {
        if (this.n0 == null) {
            RectF rectF = this.x0;
            this.n0 = new LinearGradient(rectF.left, 0.0f, rectF.right, 0.0f, this.i0, this.j0, Shader.TileMode.CLAMP);
        }
        this.m0.setShader(this.n0);
    }

    public final void I(Canvas canvas) {
        if (this.E0) {
            int seekBarCenterY = getSeekBarCenterY();
            float f2 = this.W;
            float f3 = this.R;
            float f4 = f2 - f3;
            float f5 = f2 + f3;
            if (this.b1 > 0 && isEnabled()) {
                this.B0.setStyle(Paint.Style.FILL);
                this.B0.setShadowLayer(this.b1, 0.0f, this.f0, this.a1);
            }
            this.B0.setColor(this.C);
            float f6 = seekBarCenterY;
            float f7 = this.R;
            canvas.drawRoundRect(f4, f6 - f7, f5, f6 + f7, f7, f7, this.B0);
            if (this.b1 <= 0 || !isEnabled()) {
                return;
            }
            this.B0.clearShadowLayer();
        }
    }

    public void I0(int i2, boolean z, boolean z2) {
        com.coui.appcompat.animation.dynamicanimation.b bVar = this.t1;
        if (bVar != null) {
            bVar.c();
        }
        this.s = this.r;
        int iMax = Math.max(this.v, Math.min(i2, this.u));
        if (this.s != iMax) {
            if (z) {
                P0(iMax, z2, false);
            } else {
                setLocalProgress(iMax);
                this.s = iMax;
                a1();
                l lVar = this.M0;
                if (lVar != null) {
                    lVar.X6(this, V(iMax), z2);
                }
                invalidate();
            }
            E0();
        }
    }

    public final void J() {
        this.G = this.E;
        this.R = this.d0;
        float f2 = this.I;
        this.M = f2 / 2.0f;
        this.Q = f2 / 2.0f;
        this.h0 = this.g0;
        sd2.d("COUISeekBar", "COUISeekBar ensureSize : mPaddingHorizontal:" + this.g0 + ",mBackgroundHeight:" + this.E + ",mBackgroundEnlargeScale" + this.H + ",mProgressHeight:" + this.I + ",mThumbRadius" + this.d0);
        Y0();
    }

    public void J0() {
        float start;
        float fW;
        float start2;
        float fW2;
        float f2;
        float f3;
        float seekBarWidth = getSeekBarWidth();
        int seekBarCenterY = getSeekBarCenterY();
        if (this.T0) {
            if (r0()) {
                start2 = getWidth() / 2.0f;
                fW2 = start2 - ((W(this.j) - 0.5f) * seekBarWidth);
                f2 = start2;
                f3 = fW2;
            } else {
                start = getWidth() / 2.0f;
                fW = start + ((W(this.j) - 0.5f) * seekBarWidth);
                f2 = fW;
                fW2 = start;
                f3 = f2;
            }
        } else if (r0()) {
            start2 = getStart() + this.g0 + seekBarWidth;
            fW2 = start2 - (W(this.j) * seekBarWidth);
            f2 = start2;
            f3 = fW2;
        } else {
            start = getStart() + this.g0;
            fW = start + (W(this.j) * seekBarWidth);
            f2 = fW;
            fW2 = start;
            f3 = f2;
        }
        if (!this.T0 || fW2 <= f2) {
            if (r0()) {
                RectF rectF = this.x0;
                float f4 = fW2 - this.s0;
                float f5 = this.u0;
                float f6 = seekBarCenterY;
                float f7 = this.I;
                float f8 = this.t0;
                rectF.set(f4 + f5, f6 - ((f7 / 2.0f) - f8), (f2 - this.f92r0) + f5, f6 + ((f7 / 2.0f) - f8));
            } else {
                RectF rectF2 = this.x0;
                float f9 = this.u0;
                float f10 = (fW2 - f9) + this.f92r0;
                float f11 = seekBarCenterY;
                float f12 = this.I;
                float f13 = this.t0;
                rectF2.set(f10, f11 - ((f12 / 2.0f) - f13), (f2 + this.s0) - f9, f11 + ((f12 / 2.0f) - f13));
            }
        } else if (r0()) {
            RectF rectF3 = this.x0;
            float f14 = f2 - this.s0;
            float f15 = this.u0;
            float f16 = seekBarCenterY;
            float f17 = this.I;
            float f18 = this.t0;
            rectF3.set(f14 + f15, f16 - ((f17 / 2.0f) - f18), (fW2 - this.f92r0) + f15, f16 + ((f17 / 2.0f) - f18));
        } else {
            RectF rectF4 = this.x0;
            float f19 = this.u0;
            float f20 = (f2 - f19) + this.f92r0;
            float f21 = seekBarCenterY;
            float f22 = this.I;
            float f23 = this.t0;
            rectF4.set(f20, f21 - ((f22 / 2.0f) - f23), (fW2 + this.s0) - f19, f21 + ((f22 / 2.0f) - f23));
        }
        RectF rectF5 = this.x0;
        float f24 = rectF5.left;
        float f25 = this.I;
        rectF5.left = f24 - (f25 / 2.0f);
        rectF5.right += f25 / 2.0f;
        float f26 = this.s0 - this.u0;
        if (r0()) {
            f26 = -f26;
        }
        this.W = f3 + f26;
    }

    public final void K(o41 o41Var, float f2) {
        float fMin = Math.min(gk3.c(o41Var.o().a), 8000.0f);
        if (!this.T0) {
            if (this.k < 1.0f || this.p0 || f2 >= 1.0f) {
                return;
            }
            N0(fMin);
            return;
        }
        float f3 = this.k;
        if (f3 >= 1.0f && !this.p0 && f2 < 1.0f) {
            N0(fMin);
        } else {
            if (f3 > 0.0f || this.p0 || f2 <= 0.0f) {
                return;
            }
            N0(fMin);
        }
    }

    public void K0(float f2, boolean z) {
        if (this.q0) {
            if (z) {
                float fMax = Math.max(-1.0f, Math.min(f2, 2.0f));
                this.k = fMax;
                this.j = fMax;
            } else {
                this.k = Math.max(-1.0f, Math.min(f2, 2.0f));
            }
            w();
            return;
        }
        if (!z) {
            this.k = Math.max(0.0f, Math.min(f2, 1.0f));
            return;
        }
        float fMax2 = Math.max(0.0f, Math.min(f2, 1.0f));
        this.k = fMax2;
        this.j = fMax2;
    }

    public void L(MotionEvent motionEvent) {
        if (this.E0 && u0(motionEvent.getX(), motionEvent.getY())) {
            this.p1.r(this.R);
            this.p1.x(this.e0);
        }
    }

    public void L0() {
        setPressed(true);
        w0(true);
        t();
    }

    public void M() {
        this.S0.computeCurrentVelocity(1000, 8000.0f);
        float xVelocity = this.S0.getXVelocity();
        if (!this.T0) {
            if (r0()) {
                if (this.k < 1.0f || this.p0 || xVelocity >= 0.0f) {
                    return;
                }
                N0(xVelocity);
                return;
            }
            if (this.k < 1.0f || this.p0 || xVelocity <= 0.0f) {
                return;
            }
            N0(xVelocity);
            return;
        }
        if (r0()) {
            float f2 = this.k;
            if (f2 <= 0.0f && !this.p0 && xVelocity > 0.0f) {
                N0(xVelocity);
                return;
            } else {
                if (f2 < 1.0f || this.p0 || xVelocity >= 0.0f) {
                    return;
                }
                N0(xVelocity);
                return;
            }
        }
        float f3 = this.k;
        if (f3 <= 0.0f && !this.p0 && xVelocity < 0.0f) {
            N0(xVelocity);
        } else {
            if (f3 < 1.0f || this.p0 || xVelocity <= 0.0f) {
                return;
            }
            N0(xVelocity);
        }
    }

    public final void M0(float f2) {
        p3l fastMoveSpring = getFastMoveSpring();
        if (fastMoveSpring.c() == fastMoveSpring.e()) {
            int i2 = this.u - this.v;
            if (f2 >= 95.0f) {
                int i3 = this.r;
                float f3 = i2;
                if (i3 > 0.95f * f3 || i3 < f3 * 0.05f) {
                    return;
                }
                fastMoveSpring.n(1.0d);
                return;
            }
            if (f2 > -95.0f) {
                fastMoveSpring.n(AudioStats.AUDIO_AMPLITUDE_NONE);
                return;
            }
            int i4 = this.r;
            float f4 = i2;
            if (i4 > 0.95f * f4 || i4 < f4 * 0.05f) {
                return;
            }
            fastMoveSpring.n(-1.0d);
        }
    }

    public final void N() {
        if (this.e1 == null || this.d1 == null || !this.q0) {
            return;
        }
        float f2 = this.k;
        if (f2 > 1.0f || f2 < 0.0f) {
            int seekBarWidth = getSeekBarWidth();
            int i2 = this.u - this.v;
            float f3 = i2 > 0 ? seekBarWidth / i2 : 0.0f;
            if (r0()) {
                this.e1.c((this.u - (getDeformationFlingScale() * i2)) * f3);
            } else {
                this.e1.c(getDeformationFlingScale() * i2 * f3);
            }
            this.d1.k0();
        }
    }

    public final void N0(float f2) {
        this.p0 = true;
        this.r1.r(this.l0);
        this.r1.x(0.0f);
        this.r1.s(Math.abs(f2));
    }

    public final void O(float f2) {
        if (this.e1 == null || this.d1 == null) {
            return;
        }
        int seekBarWidth = getSeekBarWidth();
        int i2 = this.u - this.v;
        float f3 = i2 > 0 ? seekBarWidth / i2 : 0.0f;
        if (r0()) {
            if (this.q0) {
                this.e1.c((this.u - (getDeformationFlingScale() * i2)) * f3);
            } else {
                this.e1.c(((this.u - this.r) + this.v) * f3);
            }
        } else if (this.q0) {
            this.e1.c(getDeformationFlingScale() * i2 * f3);
        } else {
            this.e1.c((this.r - this.v) * f3);
        }
        this.d1.l0(f2);
    }

    public void O0(boolean z, boolean z2) {
        l lVar;
        if (z2) {
            this.w = true;
            this.N0 = true;
        }
        if (!z || (lVar = this.M0) == null) {
            return;
        }
        lVar.z9(this);
    }

    public final String P(int i2) {
        Locale locale = getResources().getConfiguration().getLocales().get(0);
        if (locale != null && !locale.equals(this.n1)) {
            this.n1 = locale;
            this.o1 = NumberFormat.getPercentInstance(locale);
        }
        NumberFormat numberFormat = this.o1;
        return numberFormat != null ? numberFormat.format(T(i2)) : Integer.toString(i2);
    }

    public void P0(int i2, boolean z, boolean z2) {
        i iVar = new i(z, z2);
        float max = (this.k * (getMax() - getMin())) + getMin();
        this.u1.c();
        COUIDynamicAnimation.q qVar = this.v1;
        if (qVar != null) {
            this.u1.removeEndListener(qVar);
        }
        this.u1.a(iVar);
        this.u1.r(max * this.m1);
        O0(z, z2);
        this.u1.x(i2 * this.m1);
        this.v1 = iVar;
    }

    public int Q(View view, ColorStateList colorStateList, int i2) {
        return colorStateList == null ? i2 : colorStateList.getColorForState(view.getDrawableState(), i2);
    }

    public final void Q0() {
        if (q0()) {
            R0();
        }
    }

    public void R(ValueAnimator valueAnimator) {
        this.G = ((Float) valueAnimator.getAnimatedValue("backgroundHeight")).floatValue();
    }

    public void R0() {
        ny7 ny7Var;
        if (!this.Y0 || this.c1 == null || (ny7Var = this.d1) == null) {
            return;
        }
        ny7Var.n0();
    }

    public final ValueAnimator S(long j2, Interpolator interpolator) {
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setDuration(j2);
        valueAnimator.setInterpolator(interpolator);
        valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.oplus.aiunit.vision.hg2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                COUISeekBar.a(this.i, valueAnimator2);
            }
        });
        return valueAnimator;
    }

    public void S0(boolean z, boolean z2) {
        l lVar;
        if (z2) {
            this.w = false;
            this.N0 = false;
        }
        if (!z || (lVar = this.M0) == null) {
            return;
        }
        lVar.y6(this);
    }

    public final float T(int i2) {
        float max = getMax();
        float min = getMin();
        float f2 = i2;
        float f3 = max - min;
        if (f3 <= 0.0f) {
            return 0.0f;
        }
        return Math.max(0.0f, Math.min(1.0f, (f2 - min) / f3));
    }

    public float T0(float f2, float f3) {
        return new BigDecimal(Float.toString(f2)).subtract(new BigDecimal(Float.toString(f3))).floatValue();
    }

    public void U0() {
        x(this.y0);
        this.y0.start();
    }

    public final int V(int i2) {
        return Math.max(this.v, Math.min(i2, this.u));
    }

    public boolean V0(MotionEvent motionEvent, View view) {
        float y = motionEvent.getY();
        return this.q >= ((float) view.getPaddingStart()) && this.q <= ((float) (view.getWidth() - view.getPaddingEnd())) && y >= 0.0f && y <= ((float) view.getHeight());
    }

    public final float W(float f2) {
        return Math.max(0.0f, Math.min(f2, 1.0f));
    }

    public final ValueAnimator X(long j2, Interpolator interpolator) {
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setDuration(j2);
        valueAnimator.setInterpolator(interpolator);
        valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.oplus.aiunit.vision.ig2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                COUISeekBar.b(this.i, valueAnimator2);
            }
        });
        return valueAnimator;
    }

    public void Y() {
        C0();
        getFastMoveSpring().n(AudioStats.AUDIO_AMPLITUDE_NONE);
        if (this.w) {
            this.w = false;
            this.N0 = false;
            sd2.d("COUISeekBar", "handleMotionEventCancel: dragging cancelled by parent");
        }
        setPressed(false);
        B0();
    }

    public void Z(MotionEvent motionEvent) {
        this.q = motionEvent.getX();
        this.A0 = motionEvent.getX();
        this.p0 = false;
        L(motionEvent);
    }

    public final void Z0() {
        int seekBarWidth = getSeekBarWidth();
        int i2 = this.u - this.v;
        this.m1 = i2 > 0 ? seekBarWidth / i2 : 0.0f;
    }

    public void a0(MotionEvent motionEvent) {
        float seekBarWidth = getSeekBarWidth();
        int i2 = this.u;
        int i3 = this.v;
        int i4 = i2 - i3;
        float f2 = (i4 > 0 ? (this.r * seekBarWidth) / i4 : 0.0f) + i3;
        if (this.T0 && Float.compare(f2, seekBarWidth / 2.0f) == 0 && Math.abs(motionEvent.getX() - this.A0) < 20.0f) {
            return;
        }
        if (this.w && this.N0) {
            int i5 = this.O0;
            if (i5 != 0) {
                if (i5 == 1) {
                    X0(motionEvent);
                    return;
                } else if (i5 != 2) {
                    return;
                }
            }
            W0(motionEvent);
            return;
        }
        if (t0(motionEvent)) {
            float x = motionEvent.getX();
            if (Math.abs(x - this.q) > this.p) {
                sd2.d("COUISeekBar", "start drag mScale = " + this.k);
                this.u1.c();
                Q0();
                L0();
                U0();
                this.A0 = x;
                this.t1.r(this.k * 1000.0f);
                if (s0()) {
                    p0(motionEvent);
                }
            }
        }
    }

    public final void a1() {
        int i2 = this.u - this.v;
        float f2 = i2 > 0 ? (this.r - r1) / i2 : 0.0f;
        this.k = f2;
        this.j = f2;
    }

    public void b0(MotionEvent motionEvent) {
        l lVar;
        C0();
        getFastMoveSpring().n(AudioStats.AUDIO_AMPLITUDE_NONE);
        if (!this.w) {
            if (isEnabled() && V0(motionEvent, this) && s0()) {
                Q0();
                s(motionEvent.getX());
                return;
            }
            return;
        }
        this.w = false;
        this.N0 = false;
        sd2.d("COUISeekBar", "handleMotionEventUp mFlingVelocity = " + this.f1);
        if (!this.Y0 || Math.abs(this.f1) < 100.0f) {
            float f2 = this.k;
            if (f2 >= 0.0f && f2 <= 1.0f && (lVar = this.M0) != null) {
                lVar.y6(this);
            }
            N();
        } else {
            O(this.f1);
        }
        setPressed(false);
        B0();
    }

    public final void c0() {
    }

    public final void d0() {
        g0();
        m0();
        j0();
        i0();
        e0();
        f0();
    }

    @Override // android.view.View
    public boolean dispatchHoverEvent(MotionEvent motionEvent) {
        return super.dispatchHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        F0();
        J0();
        super.draw(canvas);
    }

    public final void e0() {
        if (this.u1 != null) {
            return;
        }
        FloatValueHolder floatValueHolder = new FloatValueHolder(0.0f);
        com.coui.appcompat.animation.dynamicanimation.c cVar = new com.coui.appcompat.animation.dynamicanimation.c();
        cVar.i(0.0f);
        cVar.l(0.3f);
        com.coui.appcompat.animation.dynamicanimation.b bVarE = new com.coui.appcompat.animation.dynamicanimation.b(floatValueHolder).E(cVar);
        this.u1 = bVarE;
        bVarE.b(new e());
    }

    public final void f0() {
        if (this.w1 != null) {
            return;
        }
        FloatValueHolder floatValueHolder = new FloatValueHolder(0.0f);
        com.coui.appcompat.animation.dynamicanimation.c cVar = new com.coui.appcompat.animation.dynamicanimation.c();
        cVar.i(0.0f);
        cVar.l(0.1f);
        com.coui.appcompat.animation.dynamicanimation.b bVarE = new com.coui.appcompat.animation.dynamicanimation.b(floatValueHolder).E(cVar);
        this.w1 = bVarE;
        bVarE.b(new f());
    }

    public final void g0() {
        ValueAnimator valueAnimator = this.y0;
        if (valueAnimator == null) {
            this.y0 = S(183L, E1);
        } else {
            x(valueAnimator);
        }
        setEnlargeAnimatorValues(this.y0);
    }

    public int getEnd() {
        return getPaddingEnd();
    }

    public int getLabelHeight() {
        return this.X0.getIntrinsicHeight();
    }

    @Override // android.widget.ProgressBar
    public int getMax() {
        return this.u;
    }

    @Override // android.widget.ProgressBar
    public int getMin() {
        return this.v;
    }

    public float getMoveDamping() {
        return this.U0;
    }

    public int getMoveType() {
        return this.O0;
    }

    @Deprecated
    public int getNormalSeekBarWidth() {
        return getSeekBarWidth();
    }

    @Override // android.widget.ProgressBar
    public int getProgress() {
        return this.t;
    }

    public int getSeekBarCenterY() {
        return getPaddingTop() + (((getHeight() - getPaddingBottom()) - getPaddingTop()) >> 1);
    }

    public int getSeekBarWidth() {
        return (int) (((getWidth() - getStart()) - getEnd()) - (this.g0 * 2.0f));
    }

    public int getStart() {
        return getPaddingStart();
    }

    public final void h0() {
        if (this.K0 != null) {
            return;
        }
        p3l p3lVarC = x3l.g().c();
        this.K0 = p3lVarC;
        p3lVarC.o(this.R0);
        this.K0.a(new h());
    }

    public final void i0() {
        if (this.t1 != null) {
            return;
        }
        FloatValueHolder floatValueHolder = new FloatValueHolder(0.0f);
        com.coui.appcompat.animation.dynamicanimation.c cVar = new com.coui.appcompat.animation.dynamicanimation.c();
        cVar.i(0.0f);
        cVar.l(0.1f);
        com.coui.appcompat.animation.dynamicanimation.b bVarE = new com.coui.appcompat.animation.dynamicanimation.b(floatValueHolder).E(cVar);
        this.t1 = bVarE;
        bVarE.b(new d());
    }

    public final void j0() {
        if (this.r1 != null) {
            return;
        }
        this.r1 = new com.coui.appcompat.animation.dynamicanimation.b(this, this.s1);
        com.coui.appcompat.animation.dynamicanimation.c cVar = new com.coui.appcompat.animation.dynamicanimation.c();
        cVar.i(0.0f);
        cVar.l(0.6f);
        this.r1.E(cVar);
    }

    public final void l0(Context context) {
        this.c1 = uje.e(context);
        this.e1 = new wy7(0.0f);
        int seekBarWidth = getSeekBarWidth();
        sd2.d("COUISeekBar", "COUISeekBar initPhysicsAnimator : setActiveFrame:" + seekBarWidth);
        ny7 ny7Var = (ny7) ((ny7) new ny7(4, 0.0f, (float) seekBarWidth).J(this.e1)).A(this.g1, this.f91h1).b(null);
        this.d1 = ny7Var;
        ny7Var.j0(this.i1);
        this.c1.c(this.d1);
        this.c1.a(this.d1, this);
        this.c1.b(this.d1, this);
    }

    public final void m0() {
        if (this.p1 != null) {
            return;
        }
        this.p1 = new com.coui.appcompat.animation.dynamicanimation.b(this, this.q1);
        com.coui.appcompat.animation.dynamicanimation.c cVar = new com.coui.appcompat.animation.dynamicanimation.c();
        cVar.i(0.0f);
        cVar.l(0.2f);
        this.p1.E(cVar);
    }

    @Override // com.oplus.aiunit.vision.we0
    public void onAnimationEnd(o41 o41Var) {
        l lVar = this.M0;
        if (lVar != null) {
            lVar.y6(this);
        }
    }

    @Override // com.oplus.aiunit.vision.xe0
    public void onAnimationUpdate(o41 o41Var) {
        float f2;
        float f3 = this.k;
        Object objN = o41Var.n();
        if (objN == null) {
            return;
        }
        float fFloatValue = ((Float) objN).floatValue();
        int seekBarWidth = getSeekBarWidth();
        if (r0()) {
            float f4 = seekBarWidth;
            f2 = (f4 - fFloatValue) / f4;
        } else {
            f2 = fFloatValue / seekBarWidth;
        }
        setFlingScale(f2);
        K(o41Var, f3);
        float f5 = this.r;
        setLocalProgress(U(Math.round((this.u - this.v) * this.k) + this.v));
        invalidate();
        if (f5 != this.r) {
            this.A0 = fFloatValue + getStart();
            l lVar = this.M0;
            if (lVar != null) {
                lVar.X6(this, this.t, true);
            }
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
        R0();
        hdo.l();
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public void onDraw(Canvas canvas) {
        G(canvas);
        E(canvas, getSeekBarWidth());
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public void onMeasure(int i2, int i3) {
        int mode = View.MeasureSpec.getMode(i3);
        int size = View.MeasureSpec.getSize(i3);
        int size2 = View.MeasureSpec.getSize(i2);
        int paddingTop = this.P0 + getPaddingTop() + getPaddingBottom();
        if (1073741824 != mode || size < paddingTop) {
            size = paddingTop;
        }
        int i4 = this.W0;
        if (i4 > 0 && size2 > i4) {
            size2 = i4;
        }
        setMeasuredDimension(size2, size);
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
        savedState.mSaveProgress = this.r;
        return savedState;
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        this.o0 = null;
        this.n0 = null;
        this.N0 = false;
        R0();
        Y0();
        Z0();
    }

    @Override // android.widget.AbsSeekBar, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!isEnabled()) {
            if (motionEvent.getAction() == 1) {
                b0(motionEvent);
                return true;
            }
            if (motionEvent.getAction() != 3) {
                return false;
            }
            Y();
            return true;
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            if (!q0()) {
                R0();
            }
            if (this.Y0 && this.c1 == null) {
                l0(getContext());
            }
            k0();
            this.S0.addMovement(motionEvent);
            this.w = false;
            this.N0 = false;
            Z(motionEvent);
        } else if (action == 1) {
            this.u1.c();
            this.t1.c();
            VelocityTracker velocityTracker = this.S0;
            if (velocityTracker != null) {
                velocityTracker.computeCurrentVelocity(1000, 8000.0f);
                this.f1 = this.S0.getXVelocity();
                sd2.d("COUISeekBar", "onTouchEvent ACTION_UP mFlingVelocity = " + this.f1);
            }
            A0();
            B();
            b0(motionEvent);
        } else if (action == 2) {
            D0();
            A();
            n0();
            this.S0.addMovement(motionEvent);
            a0(motionEvent);
        } else if (action == 3) {
            this.u1.c();
            this.t1.c();
            A0();
            B();
            Y();
        }
        return true;
    }

    public final void p0(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        K0(r0() ? (((getWidth() - x) - getEnd()) - this.g0) / getSeekBarWidth() : ((x - getStart()) - this.g0) / getSeekBarWidth(), true);
        this.t1.x(this.k * 1000.0f);
        int iU = U(Math.round((this.k * (getMax() - getMin())) + getMin()));
        int i2 = this.r;
        int i3 = this.t;
        setLocalProgress(iU);
        if (i2 != this.r) {
            l lVar = this.M0;
            if (lVar != null) {
                lVar.X6(this, this.t, true);
            }
            if (i3 != this.t) {
                z0();
            }
        }
    }

    public final boolean q0() {
        uje ujeVar;
        if (!this.q0) {
            return false;
        }
        float f2 = this.k;
        return (f2 > 1.0f || f2 < 0.0f) && (ujeVar = this.c1) != null && ujeVar.q();
    }

    public boolean r0() {
        return getLayoutDirection() == 1;
    }

    public void s(float f2) {
        float seekBarWidth = getSeekBarWidth();
        float f3 = this.I;
        float f4 = seekBarWidth + ((f3 / 2.0f) * 2.0f);
        float f5 = this.g0 - (f3 / 2.0f);
        float width = r0() ? (((getWidth() - f2) - getStart()) - f5) / f4 : ((f2 - getStart()) - f5) / f4;
        A();
        P0(U(Math.round((width * (getMax() - getMin())) + getMin())), true, true);
    }

    public final boolean s0() {
        return this.O0 != 2;
    }

    @Deprecated
    public void setBackgroundEnlargeScale(float f2) {
    }

    @Deprecated
    public void setBackgroundHeight(float f2) {
    }

    @Deprecated
    public void setBackgroundRadius(float f2) {
    }

    public void setBackgroundRoundCornerWeight(float f2) {
        this.F = f2;
        invalidate();
    }

    @Deprecated
    public void setCustomProgressAnimDuration(float f2) {
    }

    @Deprecated
    public void setCustomProgressAnimInterpolator(Interpolator interpolator) {
    }

    public void setDeformedListener(k kVar) {
    }

    public void setDeformedParams(ki5 ki5Var) {
        this.k = ki5Var.g();
        this.j = ki5Var.a();
        this.r = ki5Var.f();
        this.f92r0 = ki5Var.c();
        this.s0 = ki5Var.e();
        this.t0 = ki5Var.h();
        this.u0 = ki5Var.b();
        this.v0 = ki5Var.d();
        invalidate();
    }

    public void setEnableAdaptiveVibrator(boolean z) {
        this.m = z;
    }

    public void setEnableVibrator(boolean z) {
        this.l = z;
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        this.A = Q(this, this.x, zb2.h(getContext(), R$color.coui_seekbar_progress_selector));
        this.B = Q(this, this.y, zb2.h(getContext(), R$color.coui_seekbar_background_selector));
        this.C = Q(this, this.z, zb2.h(getContext(), R$color.coui_seekbar_thumb_selector));
    }

    public void setEnlargeAnimatorValues(ValueAnimator valueAnimator) {
        valueAnimator.setValues(PropertyValuesHolder.ofFloat("backgroundHeight", this.E, this.D));
    }

    public void setFlingLinearDamping(float f2) {
        ny7 ny7Var;
        if (this.Y0) {
            this.i1 = f2;
            if (this.c1 == null || (ny7Var = this.d1) == null) {
                return;
            }
            ny7Var.j0(f2);
        }
    }

    public void setIncrement(int i2) {
        this.L0 = Math.abs(i2);
    }

    @Override // android.widget.ProgressBar
    @Deprecated
    public void setInterpolator(Interpolator interpolator) {
    }

    public void setLocalMax(int i2) {
        this.u = i2;
        Z0();
        a1();
        super.setMax(i2);
    }

    public void setLocalMin(int i2) {
        this.v = i2;
        Z0();
        a1();
        super.setMin(i2);
    }

    public void setLocalProgress(int i2) {
        this.r = i2;
        this.t = V(i2);
        super.setProgress(i2);
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar
    public void setMax(int i2) {
        if (i2 < getMin()) {
            int min = getMin();
            Log.e("COUISeekBar", "setMax : the input params is lower than min. (inputMax:" + i2 + ",mMin:" + this.v + ")");
            i2 = min;
        }
        if (i2 != this.u) {
            setLocalMax(i2);
            if (this.r > i2) {
                setProgress(i2);
            }
        }
        invalidate();
    }

    public void setMaxHeightDeformed(float f2) {
        this.k1 = f2;
    }

    public void setMaxMovingDistance(int i2) {
        this.j1 = i2;
    }

    public void setMaxWidthDeformed(float f2) {
        this.l1 = f2;
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar
    public void setMin(int i2) {
        int max = i2 < 0 ? 0 : i2;
        if (i2 > getMax()) {
            max = getMax();
            Log.e("COUISeekBar", "setMin : the input params is greater than max. (inputMin:" + i2 + ",mMax:" + this.u + ")");
        }
        if (max != this.v) {
            setLocalMin(max);
            if (this.r < max) {
                setProgress(max);
            }
        }
        invalidate();
    }

    public void setMoveDamping(float f2) {
        this.U0 = f2;
    }

    public void setMoveType(int i2) {
        this.O0 = i2;
    }

    public void setOnSeekBarChangeListener(l lVar) {
        this.M0 = lVar;
    }

    @Deprecated
    public void setPaddingHorizontal(float f2) {
    }

    public void setPhysicalEnabled(boolean z) {
        if (z == this.Y0) {
            return;
        }
        if (z) {
            this.Y0 = true;
            Y0();
        } else {
            R0();
            this.Y0 = false;
        }
    }

    @Override // android.widget.ProgressBar
    public void setProgress(int i2) {
        setProgress(i2, false);
    }

    public void setProgressColor(@NonNull ColorStateList colorStateList) {
        if (colorStateList != null) {
            this.x = colorStateList;
            this.A = Q(this, colorStateList, zb2.h(getContext(), R$color.coui_seekbar_progress_selector));
            invalidate();
        }
    }

    @Deprecated
    public void setProgressContentDescription(String str) {
    }

    @Deprecated
    public void setProgressEnlargeScale(float f2) {
    }

    @Deprecated
    public void setProgressHeight(float f2) {
    }

    @Deprecated
    public void setProgressRadius(float f2) {
    }

    public void setProgressRoundCornerWeight(float f2) {
        this.L = f2;
        J();
        invalidate();
    }

    public void setReleaseAnimatorValues(ValueAnimator valueAnimator) {
        valueAnimator.setValues(PropertyValuesHolder.ofFloat("backgroundHeight", this.G, this.E));
    }

    public void setSeekBarBackgroundColor(@NonNull ColorStateList colorStateList) {
        if (colorStateList != null) {
            this.y = colorStateList;
            this.B = Q(this, colorStateList, zb2.h(getContext(), R$color.coui_seekbar_background_selector));
            invalidate();
        }
    }

    public void setStartFromMiddle(boolean z) {
        this.T0 = z;
    }

    public void setSupportDeformation(boolean z) {
        this.q0 = z;
    }

    @Deprecated
    public void setText(String str) {
    }

    public void setThumbColor(@NonNull ColorStateList colorStateList) {
        if (colorStateList != null) {
            this.z = colorStateList;
            this.C = Q(this, colorStateList, zb2.h(getContext(), R$color.coui_seekbar_thumb_selector));
            invalidate();
        }
    }

    public boolean t0(MotionEvent motionEvent) {
        return V0(motionEvent, this);
    }

    public final float u() {
        float f2 = this.U0;
        if (f2 != 0.0f) {
            return f2;
        }
        return 1.0f;
    }

    public final boolean u0(float f2, float f3) {
        int seekBarCenterY = getSeekBarCenterY();
        float f4 = this.W;
        float f5 = this.g0;
        if (f2 < f4 - f5 || f2 > f4 + f5) {
            return false;
        }
        float f6 = seekBarCenterY;
        return f3 >= f6 - f5 && f3 <= f6 + f5;
    }

    public final void v(float f2) {
        if (f2 > 1.0f) {
            this.w1.x((f2 - 1.0f) * 100000.0f);
        } else if (f2 >= 0.0f) {
            E0();
        } else {
            this.w1.x(Math.abs(f2) * 100000.0f);
        }
    }

    public void v0(float f2) {
        float f3 = this.m1;
        if (f3 > 0.0f) {
            setLocalProgress((int) (f2 / f3));
            float seekBarWidth = getSeekBarWidth() > 0 ? (f2 - (this.v * this.m1)) / getSeekBarWidth() : 0.0f;
            this.k = seekBarWidth;
            this.j = seekBarWidth;
            invalidate();
        }
    }

    public void w() {
        float f2 = this.k;
        if (f2 > 1.0f) {
            this.w1.x(((f2 - 1.0f) / 5.0f) * 100000.0f);
        } else if (f2 < 0.0f) {
            this.w1.x((Math.abs(f2) / 5.0f) * 100000.0f);
        }
    }

    public void w0(boolean z) {
        O0(z, true);
    }

    public void x(ValueAnimator valueAnimator) {
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            return;
        }
        valueAnimator.cancel();
    }

    public void x0(boolean z) {
        S0(z, true);
    }

    public void y(int i2) {
        z(i2, true, true);
    }

    public boolean y0() {
        if (this.o == null) {
            LinearmotorVibrator linearmotorVibratorE = hdo.e(getContext());
            this.o = linearmotorVibratorE;
            this.n = linearmotorVibratorE != null;
        }
        if (this.o == null) {
            return false;
        }
        if (this.t == getMax() || this.t == getMin()) {
            LinearmotorVibrator linearmotorVibrator = (LinearmotorVibrator) this.o;
            int i2 = this.t;
            int i3 = this.v;
            hdo.j(linearmotorVibrator, Opcodes.IFNE, i2 - i3, this.u - i3, 800, zzfjm.zzo);
        } else {
            if (this.Z0 == null) {
                this.Z0 = Executors.newSingleThreadExecutor();
            }
            this.Z0.execute(new a());
        }
        return true;
    }

    public void z(int i2, boolean z, boolean z2) {
        if (this.r != i2) {
            int i3 = this.t;
            setLocalProgress(i2);
            l lVar = this.M0;
            if (lVar != null) {
                lVar.X6(this, this.t, z2);
            }
            if (!z || i3 == this.t) {
                return;
            }
            z0();
        }
    }

    public void z0() {
        if (this.l) {
            if (this.n && this.m && y0()) {
                return;
            }
            if (this.t == getMax() || this.t == getMin()) {
                performHapticFeedback(306, 0);
                return;
            }
            if (this.Z0 == null) {
                this.Z0 = Executors.newSingleThreadExecutor();
            }
            this.Z0.execute(new j());
        }
    }

    public COUISeekBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.couiSeekBarStyle);
    }

    @Override // android.widget.ProgressBar
    public void setProgress(int i2, boolean z) {
        I0(i2, z, false);
    }

    public COUISeekBar(Context context, AttributeSet attributeSet, int i2) {
        this(context, attributeSet, i2, R$style.COUISeekBar);
    }

    public COUISeekBar(Context context, AttributeSet attributeSet, int i2, int i3) {
        super(context, attributeSet, i2, i3);
        this.i = getResources().getString(R$string.coui_seek_bar_role_description);
        this.j = 0.0f;
        this.k = 0.0f;
        this.l = true;
        this.m = true;
        this.n = true;
        this.o = null;
        this.p = 0;
        this.r = 0;
        this.s = 0;
        this.u = 100;
        this.v = 0;
        this.w = false;
        this.x = null;
        this.y = null;
        this.z = null;
        this.w0 = new RectF();
        this.x0 = new RectF();
        this.D0 = false;
        this.E0 = false;
        this.G0 = new Path();
        this.H0 = new Path();
        this.L0 = 1;
        this.N0 = false;
        this.O0 = 1;
        this.R0 = r3l.b(500.0d, 30.0d);
        this.T0 = false;
        this.U0 = 0.0f;
        this.Y0 = false;
        this.f1 = 0.0f;
        this.g1 = 2.8f;
        this.f91h1 = 1.0f;
        this.i1 = 15.0f;
        this.j1 = 30;
        this.k1 = 28.5f;
        this.l1 = 4.7f;
        this.q1 = new b("thumbScaleTransition");
        this.s1 = new c("glitterEffectTransition");
        this.x1 = new Path();
        this.y1 = new RectF();
        this.z1 = new AnimatorSet();
        this.A1 = PathInterpolatorCompat.create(0.33f, 0.0f, 0.67f, 1.0f);
        this.B1 = PathInterpolatorCompat.create(0.3f, 0.0f, 0.1f, 1.0f);
        this.C1 = new RectF();
        if (attributeSet != null) {
            this.V0 = attributeSet.getStyleAttribute();
        }
        if (this.V0 == 0) {
            this.V0 = i2;
        }
        cc2.c(this, false);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUISeekBar, i2, i3);
        this.l = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUISeekBar_couiSeekBarEnableVibrator, true);
        this.m = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUISeekBar_couiSeekBarAdaptiveVibrator, false);
        this.Y0 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUISeekBar_couiSeekBarPhysicsEnable, true);
        this.D0 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUISeekBar_couiSeekBarShowProgress, true);
        this.E0 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUISeekBar_couiSeekBarShowThumb, true);
        this.F0 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUISeekBar_couiSeekBarShowGlitterEffect, true);
        this.T0 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUISeekBar_couiSeekBarStartMiddle, false);
        this.y = typedArrayObtainStyledAttributes.getColorStateList(R$styleable.COUISeekBar_couiSeekBarBackgroundColor);
        ColorStateList colorStateList = typedArrayObtainStyledAttributes.getColorStateList(R$styleable.COUISeekBar_couiSeekBarProgressColor);
        this.x = colorStateList;
        if (colorStateList == null) {
            this.x = zg2.a(zb2.b(context, com.support.appcompat.R$attr.couiColorContainerTheme, 0), zb2.a(getContext(), com.support.appcompat.R$attr.couiColorDisable));
        }
        this.z = typedArrayObtainStyledAttributes.getColorStateList(R$styleable.COUISeekBar_couiSeekBarThumbColor);
        this.B = Q(this, this.y, zb2.h(getContext(), R$color.coui_seekbar_background_selector));
        this.A = Q(this, this.x, zb2.h(getContext(), R$color.coui_seekbar_progress_selector));
        this.C = Q(this, this.z, zb2.h(getContext(), R$color.coui_seekbar_thumb_selector));
        this.a1 = typedArrayObtainStyledAttributes.getColor(R$styleable.COUISeekBar_couiSeekBarThumbShadowColor, zb2.h(getContext(), R$color.coui_seekbar_thumb_shadow_color));
        this.f0 = getResources().getDimension(R$dimen.coui_seekbar_shadow_offset_y);
        this.d0 = getResources().getDimension(R$dimen.coui_seekbar_thumb_radius);
        this.e0 = getResources().getDimension(R$dimen.coui_seekbar_thumb_max_radius);
        this.i0 = getResources().getColor(R$color.coui_seekbar_glitter_effect_min_color);
        this.j0 = getResources().getColor(R$color.coui_seekbar_glitter_effect_max_color);
        this.F = typedArrayObtainStyledAttributes.getFloat(R$styleable.COUISeekBar_couiSeekBarBackgroundRoundCornerWeight, 0.0f);
        this.L = typedArrayObtainStyledAttributes.getFloat(R$styleable.COUISeekBar_couiSeekBarProgressRoundCornerWeight, 0.0f);
        this.b1 = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUISeekBar_couiSeekBarThumbShadowSize, 0);
        this.E = typedArrayObtainStyledAttributes.getDimension(R$styleable.COUISeekBar_couiSeekBarBackgroundHeight, getResources().getDimension(R$dimen.coui_seekbar_background_height));
        this.I = typedArrayObtainStyledAttributes.getDimension(R$styleable.COUISeekBar_couiSeekBarProgressHeight, getResources().getDimension(R$dimen.coui_seekbar_progress_height));
        this.P0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUISeekBar_couiSeekBarMinHeight, getResources().getDimensionPixelSize(R$dimen.coui_seekbar_view_min_height));
        this.W0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUISeekBar_couiSeekBarMaxWidth, 0);
        this.H = typedArrayObtainStyledAttributes.getFloat(R$styleable.COUISeekBar_couiSeekBarBackGroundEnlargeScale, 1.4f);
        this.q0 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUISeekBar_couiSeekBarDeformation, true);
        typedArrayObtainStyledAttributes.recycle();
        this.X0 = new q6n(getContext());
        this.n = hdo.h(context);
        float f2 = this.E * this.H;
        this.D = f2;
        this.g0 = f2 / 2.0f;
        o0();
        J();
        d0();
    }
}
