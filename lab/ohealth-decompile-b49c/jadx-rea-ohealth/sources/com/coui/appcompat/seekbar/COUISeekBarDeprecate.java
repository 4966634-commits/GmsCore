package com.coui.appcompat.seekbar;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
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
import android.view.accessibility.AccessibilityEvent;
import android.view.animation.Interpolator;
import android.widget.AbsSeekBar;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.camera.video.AudioStats;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.view.animation.PathInterpolatorCompat;
import androidx.customview.widget.ExploreByTouchHelper;
import com.alibaba.fastjson.asm.Opcodes;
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
import com.oplus.aiunit.vision.zg2;
import com.oplus.graphics.OplusCanvas;
import com.oplus.graphics.OplusPath;
import com.oplus.os.LinearmotorVibrator;
import com.support.seekbar.R$attr;
import com.support.seekbar.R$color;
import com.support.seekbar.R$dimen;
import com.support.seekbar.R$style;
import com.support.seekbar.R$styleable;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@RequiresApi(api = 22)
@Deprecated
/* loaded from: classes9.dex */
public class COUISeekBarDeprecate extends AbsSeekBar implements we0, xe0 {
    public static final Interpolator u1 = new yd2();
    public static final Interpolator v1 = new fc2();
    public int A;
    public RectF A0;
    public int B;
    public RectF B0;
    public float C;
    public RectF C0;
    public float D;
    public AnimatorSet D0;
    public float E;
    public AnimatorSet E0;
    public float F;
    public float F0;
    public float G;
    public Paint G0;
    public float H;
    public float H0;
    public float I;
    public Interpolator I0;
    public Interpolator J0;
    public float K0;
    public float L;
    public boolean L0;
    public float M;
    public boolean M0;
    public p3l N0;
    public int O0;
    public boolean P0;
    public float Q;
    public RectF Q0;
    public float R;
    public int R0;
    public j S0;
    public int T0;
    public float U0;
    public r3l V0;
    public float W;
    public VelocityTracker W0;
    public boolean X0;
    public float Y0;
    public Interpolator Z0;
    public int a1;
    public String b1;
    public int c1;
    public boolean d0;
    public q6n d1;
    public float e0;
    public boolean e1;
    public float f0;
    public ExecutorService f1;
    public float g0;
    public int g1;
    public float h0;

    /* renamed from: h1, reason: collision with root package name */
    public int f93h1;
    public float i;
    public float i0;
    public int i1;
    public boolean j;
    public Bitmap j0;
    public int j1;
    public boolean k;
    public boolean k0;
    public uje k1;
    public boolean l;
    public TextPaint l0;
    public ny7 l1;
    public Object m;
    public Paint.FontMetricsInt m0;
    public wy7 m1;
    public int n;
    public String n0;
    public float n1;
    public float o;
    public int o0;
    public float o1;
    public int p;
    public float p0;
    public float p1;
    public int q;
    public boolean q0;
    public float q1;
    public int r;

    /* renamed from: r0, reason: collision with root package name */
    public boolean f94r0;
    public int r1;
    public int s;
    public float s0;
    public float s1;
    public int t;
    public float t0;
    public float t1;
    public boolean u;
    public float u0;
    public ColorStateList v;
    public float v0;
    public ColorStateList w;
    public float w0;
    public ColorStateList x;
    public float x0;
    public int y;
    public Interpolator y0;
    public int z;
    public Path z0;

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

    public class a implements ValueAnimator.AnimatorUpdateListener {
        public a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            COUISeekBarDeprecate.this.O(valueAnimator);
            COUISeekBarDeprecate.this.invalidate();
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
            if (COUISeekBarDeprecate.this.U0 != p3lVar.e()) {
                if (COUISeekBarDeprecate.this.isEnabled()) {
                    COUISeekBarDeprecate.this.U0 = (float) p3lVar.c();
                } else {
                    COUISeekBarDeprecate.this.U0 = 0.0f;
                }
                COUISeekBarDeprecate.this.invalidate();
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
            COUISeekBarDeprecate.c(COUISeekBarDeprecate.this);
            COUISeekBarDeprecate.this.Q(this.i);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            COUISeekBarDeprecate.c(COUISeekBarDeprecate.this);
            COUISeekBarDeprecate.this.Q(this.i);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            COUISeekBarDeprecate.this.P(this.i);
        }
    }

    public class d implements ValueAnimator.AnimatorUpdateListener {
        public final /* synthetic */ float i;
        public final /* synthetic */ int j;

        public d(float f, int i) {
            this.i = f;
            this.j = i;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            COUISeekBarDeprecate.this.setLocalProgress((int) (fFloatValue / this.i));
            COUISeekBarDeprecate cOUISeekBarDeprecate = COUISeekBarDeprecate.this;
            cOUISeekBarDeprecate.i = (fFloatValue - (cOUISeekBarDeprecate.t * this.i)) / this.j;
            cOUISeekBarDeprecate.invalidate();
        }
    }

    public class e implements ValueAnimator.AnimatorUpdateListener {
        public e() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            COUISeekBarDeprecate.this.R = ((Float) valueAnimator.getAnimatedValue("progressRadius")).floatValue();
            COUISeekBarDeprecate.this.G = ((Float) valueAnimator.getAnimatedValue("backgroundRadius")).floatValue();
            COUISeekBarDeprecate.this.Q = ((Float) valueAnimator.getAnimatedValue("progressHeight")).floatValue();
            COUISeekBarDeprecate.this.F = ((Float) valueAnimator.getAnimatedValue("backgroundHeight")).floatValue();
            COUISeekBarDeprecate.this.i0 = ((Float) valueAnimator.getAnimatedValue("animatePadding")).floatValue();
            COUISeekBarDeprecate.this.invalidate();
        }
    }

    public class f implements Runnable {
        public f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            COUISeekBarDeprecate cOUISeekBarDeprecate = COUISeekBarDeprecate.this;
            if (cOUISeekBarDeprecate.u) {
                cOUISeekBarDeprecate.performHapticFeedback(305, 0);
            }
        }
    }

    public class g implements Runnable {
        public g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            COUISeekBarDeprecate cOUISeekBarDeprecate = COUISeekBarDeprecate.this;
            if (cOUISeekBarDeprecate.u) {
                LinearmotorVibrator linearmotorVibrator = (LinearmotorVibrator) cOUISeekBarDeprecate.m;
                int i = cOUISeekBarDeprecate.p;
                int i2 = cOUISeekBarDeprecate.t;
                hdo.j(linearmotorVibrator, DMProto$DMCmdId.CMD_DEVICE_AOD_SETTING_CHANGED_SMALL_VALUE, i - i2, cOUISeekBarDeprecate.s - i2, 200, 2000);
            }
        }
    }

    public interface h {
    }

    public interface i {
    }

    public final class j extends ExploreByTouchHelper {
        public Rect i;

        public j(View view) {
            super(view);
            this.i = new Rect();
        }

        public final Rect getBoundsForVirtualView(int i) {
            Rect rect = this.i;
            rect.left = 0;
            rect.top = 0;
            rect.right = COUISeekBarDeprecate.this.getWidth();
            rect.bottom = COUISeekBarDeprecate.this.getHeight();
            return rect;
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        public int getVirtualViewAt(float f, float f2) {
            return (f < 0.0f || f > ((float) COUISeekBarDeprecate.this.getWidth()) || f2 < 0.0f || f2 > ((float) COUISeekBarDeprecate.this.getHeight())) ? -1 : 0;
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        public void getVisibleVirtualViews(List<Integer> list) {
            list.add(0);
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper, androidx.core.view.AccessibilityDelegateCompat
        public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
            accessibilityNodeInfoCompat.addAction(AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_SET_PROGRESS);
            accessibilityNodeInfoCompat.setRangeInfo(AccessibilityNodeInfoCompat.RangeInfoCompat.obtain(1, COUISeekBarDeprecate.this.getMin(), COUISeekBarDeprecate.this.getMax(), COUISeekBarDeprecate.this.p));
            if (COUISeekBarDeprecate.this.isEnabled()) {
                int progress = COUISeekBarDeprecate.this.getProgress();
                if (progress > COUISeekBarDeprecate.this.getMin()) {
                    accessibilityNodeInfoCompat.addAction(8192);
                }
                if (progress < COUISeekBarDeprecate.this.getMax()) {
                    accessibilityNodeInfoCompat.addAction(4096);
                }
            }
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        public boolean onPerformActionForVirtualView(int i, int i2, Bundle bundle) {
            sendEventForVirtualView(i, 4);
            return false;
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        public void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            super.onPopulateAccessibilityEvent(view, accessibilityEvent);
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        public void onPopulateEventForVirtualView(int i, AccessibilityEvent accessibilityEvent) {
            accessibilityEvent.getText().add(j.class.getSimpleName());
            accessibilityEvent.setItemCount(COUISeekBarDeprecate.this.getMax() - COUISeekBarDeprecate.this.getMin());
            accessibilityEvent.setCurrentItemIndex(COUISeekBarDeprecate.this.getProgress());
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        public void onPopulateNodeForVirtualView(int i, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            accessibilityNodeInfoCompat.setContentDescription("");
            accessibilityNodeInfoCompat.setClassName(COUISeekBarDeprecate.class.getName());
            accessibilityNodeInfoCompat.setBoundsInParent(getBoundsForVirtualView(i));
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        public boolean performAccessibilityAction(View view, int i, Bundle bundle) {
            if (super.performAccessibilityAction(view, i, bundle)) {
                return true;
            }
            if (!COUISeekBarDeprecate.this.isEnabled()) {
                return false;
            }
            if (i == 4096) {
                COUISeekBarDeprecate cOUISeekBarDeprecate = COUISeekBarDeprecate.this;
                cOUISeekBarDeprecate.X(cOUISeekBarDeprecate.getProgress() + COUISeekBarDeprecate.this.O0, false, true);
                COUISeekBarDeprecate cOUISeekBarDeprecate2 = COUISeekBarDeprecate.this;
                cOUISeekBarDeprecate2.announceForAccessibility(cOUISeekBarDeprecate2.b1);
                return true;
            }
            if (i != 8192) {
                return false;
            }
            COUISeekBarDeprecate cOUISeekBarDeprecate3 = COUISeekBarDeprecate.this;
            cOUISeekBarDeprecate3.X(cOUISeekBarDeprecate3.getProgress() - COUISeekBarDeprecate.this.O0, false, true);
            COUISeekBarDeprecate cOUISeekBarDeprecate4 = COUISeekBarDeprecate.this;
            cOUISeekBarDeprecate4.announceForAccessibility(cOUISeekBarDeprecate4.b1);
            return true;
        }
    }

    public COUISeekBarDeprecate(Context context) {
        this(context, null);
    }

    private void C() {
    }

    private void E() {
        if (this.N0 != null) {
            return;
        }
        p3l p3lVarC = x3l.g().c();
        this.N0 = p3lVarC;
        p3lVarC.o(this.V0);
        this.N0.a(new b());
    }

    private void F() {
        VelocityTracker velocityTracker = this.W0;
        if (velocityTracker == null) {
            this.W0 = VelocityTracker.obtain();
        } else {
            velocityTracker.clear();
        }
    }

    private void G(Context context) {
        this.k1 = uje.e(context);
        this.m1 = new wy7(0.0f);
        int normalSeekBarWidth = getNormalSeekBarWidth();
        sd2.d("COUISeekBarDeprecate", "COUISeekBarDeprecate initPhysicsAnimator : setActiveFrame:" + normalSeekBarWidth);
        ny7 ny7Var = (ny7) ((ny7) new ny7(4, 0.0f, (float) normalSeekBarWidth).J(this.m1)).A(this.o1, this.p1).b(null);
        this.l1 = ny7Var;
        ny7Var.j0(this.q1);
        this.k1.c(this.l1);
        this.k1.a(this.l1, this);
        this.k1.b(this.l1, this);
    }

    private void H() {
        if (this.W0 == null) {
            this.W0 = VelocityTracker.obtain();
        }
    }

    private void I() {
        this.n = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        j jVar = new j(this);
        this.S0 = jVar;
        ViewCompat.setAccessibilityDelegate(this, jVar);
        ViewCompat.setImportantForAccessibility(this, 1);
        this.S0.invalidateRoot();
        Paint paint = new Paint();
        this.G0 = paint;
        paint.setAntiAlias(true);
        this.G0.setDither(true);
        TextPaint textPaint = new TextPaint(1);
        this.l0 = textPaint;
        textPaint.setAntiAlias(true);
        this.l0.setTextSize(getResources().getDimensionPixelSize(R$dimen.coui_seekbar_text_size));
        this.l0.setShadowLayer(25.0f, 0.0f, 8.0f, this.o0);
        this.l0.setTypeface(Typeface.DEFAULT_BOLD);
        this.m0 = this.l0.getFontMetricsInt();
        Y();
    }

    private void J(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        float seekBarWidth = getSeekBarWidth();
        float f2 = this.R;
        float f3 = seekBarWidth + (2.0f * f2);
        float f4 = this.i0 - f2;
        this.i = Math.max(0.0f, Math.min(L() ? (((getWidth() - x) - getStart()) - f4) / f3 : ((x - getStart()) - f4) / f3, 1.0f));
        int iW = w(Math.round((this.i * (getMax() - getMin())) + getMin()));
        int i2 = this.p;
        int i3 = this.r;
        setLocalProgress(iW);
        invalidate();
        if (i2 == this.p || i3 == this.r) {
            return;
        }
        S();
    }

    private boolean K() {
        uje ujeVar;
        if (!this.f94r0) {
            return false;
        }
        float f2 = this.i;
        return (f2 > 1.0f || f2 < 0.0f) && (ujeVar = this.k1) != null && ujeVar.q();
    }

    private boolean M() {
        return this.R0 != 2;
    }

    private boolean N(MotionEvent motionEvent) {
        if (this.f94r0) {
            float f2 = this.i;
            if (f2 > 1.0f || f2 < 0.0f) {
                return g0(motionEvent, this);
            }
        }
        return f0(motionEvent, this);
    }

    private void T() {
        VelocityTracker velocityTracker = this.W0;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.W0 = null;
        }
    }

    private void V() {
        if (this.f94r0) {
            this.t0 = 0.0f;
            this.s0 = 0.0f;
            this.u0 = 0.0f;
            this.w0 = 0.0f;
            this.v0 = 0.0f;
            C();
        }
    }

    private void a0(float f2) {
        p3l fastMoveSpring = getFastMoveSpring();
        if (fastMoveSpring.c() == fastMoveSpring.e()) {
            int i2 = this.s - this.t;
            if (f2 >= 95.0f) {
                int i3 = this.p;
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
            int i4 = this.p;
            float f4 = i2;
            if (i4 > 0.95f * f4 || i4 < f4 * 0.05f) {
                return;
            }
            fastMoveSpring.n(-1.0d);
        }
    }

    public static /* synthetic */ i c(COUISeekBarDeprecate cOUISeekBarDeprecate) {
        cOUISeekBarDeprecate.getClass();
        return null;
    }

    private void c0() {
        if (K()) {
            d0();
        }
    }

    private void g() {
        if (getParent() instanceof ViewGroup) {
            ((ViewGroup) getParent()).requestDisallowInterceptTouchEvent(true);
        }
    }

    private float getDeformationFlingScale() {
        float f2 = this.i;
        return f2 > 1.0f ? ((f2 - 1.0f) / 5.0f) + 1.0f : f2 < 0.0f ? f2 / 5.0f : f2;
    }

    @NonNull
    private p3l getFastMoveSpring() {
        if (this.N0 == null) {
            E();
        }
        return this.N0;
    }

    private float getHeightBottomDeformedValue() {
        float f2;
        float f3;
        if (L()) {
            f2 = this.v0;
            f3 = this.s0;
        } else {
            f2 = this.s0;
            f3 = this.v0;
        }
        return f2 - f3;
    }

    private float getHeightTopDeformedValue() {
        float f2;
        float f3;
        if (L()) {
            f2 = this.w0;
            f3 = this.t0;
        } else {
            f2 = this.t0;
            f3 = this.w0;
        }
        return f2 - f3;
    }

    private int getNormalSeekBarWidth() {
        return (int) (((getWidth() - getStart()) - getEnd()) - (this.h0 * 2.0f));
    }

    private void h0(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        float f2 = x - this.F0;
        int i2 = this.s - this.t;
        if (L()) {
            f2 = -f2;
        }
        float f3 = i2;
        setTouchScale((this.p / f3) + ((f2 * h(x)) / getSeekBarWidth()));
        int iW = w(Math.round((this.i * f3) + getMin()));
        int i3 = this.p;
        int i4 = this.r;
        setLocalProgress(iW);
        invalidate();
        if (i3 != this.p) {
            this.F0 = x;
            if (i4 != this.r) {
                S();
            }
        }
        VelocityTracker velocityTracker = this.W0;
        if (velocityTracker != null) {
            velocityTracker.computeCurrentVelocity(100);
            a0(this.W0.getXVelocity());
        }
    }

    private void i(float f2) {
        if (f2 > 1.0f) {
            double d2 = f2 - 1.0f;
            this.s0 = l(d2, this.r1);
            this.t0 = l(d2, this.r1 + this.s1);
            this.u0 = l(d2, this.t1);
            C();
            return;
        }
        if (f2 >= 0.0f) {
            V();
            return;
        }
        double dAbs = Math.abs(f2);
        this.w0 = l(dAbs, this.r1);
        this.v0 = l(dAbs, this.r1 + this.s1);
        this.u0 = l(dAbs, this.t1);
        C();
    }

    private void i0(MotionEvent motionEvent) {
        int start;
        float f2;
        int iRound = Math.round(((motionEvent.getX() - this.F0) * h(motionEvent.getX())) + this.F0);
        int width = getWidth();
        int width2 = (getWidth() - getStart()) - getEnd();
        if (L()) {
            if (iRound <= width - getStart()) {
                if (iRound >= getEnd()) {
                    start = (width - iRound) - getEnd();
                    f2 = start / width2;
                }
                f2 = 1.0f;
            }
            f2 = 0.0f;
        } else {
            if (iRound >= getStart()) {
                if (iRound <= width - getEnd()) {
                    start = iRound - getStart();
                    f2 = start / width2;
                }
                f2 = 1.0f;
            }
            f2 = 0.0f;
        }
        this.i = Math.max(0.0f, Math.min(f2, 1.0f));
        int iW = w(Math.round((this.i * (getMax() - getMin())) + getMin()));
        int i2 = this.p;
        int i3 = this.r;
        setLocalProgress(iW);
        invalidate();
        if (i2 != this.p) {
            this.F0 = iRound;
            if (i3 != this.r) {
                S();
            }
        }
    }

    private void j() {
        float f2 = this.i;
        if (f2 > 1.0f) {
            double d2 = (f2 - 1.0f) / 5.0f;
            this.s0 = l(d2, this.r1);
            this.t0 = l(d2, this.r1 + this.s1);
            this.u0 = l(d2, this.t1);
            C();
            return;
        }
        if (f2 < 0.0f) {
            double dAbs = Math.abs(f2) / 5.0f;
            this.w0 = l(dAbs, this.r1);
            this.v0 = l(dAbs, this.r1 + this.s1);
            this.u0 = l(dAbs, this.t1);
            C();
        }
    }

    private void j0() {
        if (!this.e1 || this.k1 == null || this.l1 == null) {
            return;
        }
        int normalSeekBarWidth = getNormalSeekBarWidth();
        sd2.d("COUISeekBarDeprecate", "COUISeekBarDeprecate updateBehavior : setActiveFrame:" + normalSeekBarWidth);
        this.l1.h0(0.0f, (float) normalSeekBarWidth);
    }

    private void k() {
        int i2 = this.p;
        if (i2 <= this.t || i2 >= this.s) {
            return;
        }
        V();
    }

    private void k0() {
        int i2 = this.s - this.t;
        this.i = i2 > 0 ? (this.p - r1) / i2 : 0.0f;
    }

    private float l(double d2, float f2) {
        return (float) (f2 * (1.0d - Math.exp(d2 * (-11.5d))));
    }

    private Bitmap r(Drawable drawable) {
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

    private void s() {
        W();
        this.K0 = this.H != 1.0f ? (getResources().getDimensionPixelSize(R$dimen.coui_seekbar_progress_pressed_padding_horizontal) + (this.D * this.H)) / this.h0 : 1.0f;
        float f2 = this.L;
        this.R = f2;
        this.G = this.D;
        float f3 = this.W;
        this.f0 = f2 * f3;
        this.g0 = this.M;
        float f4 = this.I;
        this.Q = f4;
        this.F = this.C;
        this.e0 = f4 * f3;
        this.i0 = this.h0;
        sd2.d("COUISeekBarDeprecate", "COUISeekBarDeprecate ensureSize : mIsProgressFull:" + this.d0 + ",mBackgroundRadius:" + this.D + ",mBackgroundHeight:" + this.C + ",mBackgroundEnlargeScale" + this.H + ",mProgressRadius:" + this.L + ",mProgressHeight:" + this.I + ",mProgressEnlargeScale" + this.W + ",mPaddingHorizontal" + this.h0);
        j0();
    }

    private void setDeformationScale(float f2) {
        if (f2 > 1.0f) {
            f2 = ((f2 - 1.0f) * 5.0f) + 1.0f;
        } else if (f2 < 0.0f) {
            f2 *= 5.0f;
        }
        this.i = Math.max(-1.0f, Math.min(f2, 2.0f));
    }

    private void setFlingScale(float f2) {
        if (!this.f94r0) {
            this.i = Math.max(0.0f, Math.min(f2, 1.0f));
        } else {
            i(f2);
            setDeformationScale(f2);
        }
    }

    private void setTouchScale(float f2) {
        if (!this.f94r0) {
            this.i = Math.max(0.0f, Math.min(f2, 1.0f));
        } else {
            this.i = Math.max(-1.0f, Math.min(f2, 2.0f));
            j();
        }
    }

    private void t() {
        if (this.m1 == null || this.l1 == null || !this.f94r0) {
            return;
        }
        float f2 = this.i;
        if (f2 > 1.0f || f2 < 0.0f) {
            int normalSeekBarWidth = getNormalSeekBarWidth();
            int i2 = this.s - this.t;
            float f3 = i2 > 0 ? normalSeekBarWidth / i2 : 0.0f;
            if (L()) {
                this.m1.c((this.s - (getDeformationFlingScale() * i2)) * f3);
            } else {
                this.m1.c(getDeformationFlingScale() * i2 * f3);
            }
            this.l1.k0();
        }
    }

    private void u(float f2) {
        int normalSeekBarWidth = getNormalSeekBarWidth();
        int i2 = this.s - this.t;
        float f3 = i2 > 0 ? normalSeekBarWidth / i2 : 0.0f;
        if (L()) {
            if (this.f94r0) {
                this.m1.c((this.s - (getDeformationFlingScale() * i2)) * f3);
            } else {
                this.m1.c(((this.s - this.p) + this.t) * f3);
            }
        } else if (this.f94r0) {
            this.m1.c(getDeformationFlingScale() * i2 * f3);
        } else {
            this.m1.c((this.p - this.t) * f3);
        }
        this.l1.l0(f2);
    }

    private int w(int i2) {
        int i3 = this.s;
        int i4 = this.t;
        int i5 = i3 - i4;
        return Math.max(i4 - i5, Math.min(i2, i3 + i5));
    }

    private int x(int i2) {
        return Math.max(this.t, Math.min(i2, this.s));
    }

    private float y(float f2) {
        return Math.max(0.0f, Math.min(f2, 1.0f));
    }

    public void A(MotionEvent motionEvent) {
        float seekBarWidth = getSeekBarWidth();
        int i2 = this.s;
        int i3 = this.t;
        int i4 = i2 - i3;
        float f2 = (i4 > 0 ? (this.p * seekBarWidth) / i4 : 0.0f) + i3;
        if (this.X0 && Float.compare(f2, seekBarWidth / 2.0f) == 0 && Math.abs(motionEvent.getX() - this.F0) < 20.0f) {
            return;
        }
        if (this.u && this.P0) {
            int i5 = this.R0;
            if (i5 != 0) {
                if (i5 == 1) {
                    i0(motionEvent);
                    return;
                } else if (i5 != 2) {
                    return;
                }
            }
            h0(motionEvent);
            return;
        }
        if (N(motionEvent)) {
            float x = motionEvent.getX();
            if (Math.abs(x - this.o) > this.n) {
                c0();
                Z();
                e0();
                this.F0 = x;
                if (M()) {
                    J(motionEvent);
                }
            }
        }
    }

    public void B(MotionEvent motionEvent) {
        getFastMoveSpring().n(AudioStats.AUDIO_AMPLITUDE_NONE);
        if (!this.u) {
            if (isEnabled() && f0(motionEvent, this) && M()) {
                f(motionEvent.getX());
                return;
            }
            return;
        }
        this.u = false;
        this.P0 = false;
        sd2.d("COUISeekBarDeprecate", "handleMotionEventUp mFlingVelocity = " + this.n1);
        if (!this.e1 || Math.abs(this.n1) < 100.0f) {
            t();
        } else {
            u(this.n1);
        }
        setPressed(false);
        U();
    }

    public final void D() {
        this.D0.setInterpolator(v1);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(183L);
        valueAnimatorOfFloat.addUpdateListener(new a());
        this.D0.play(valueAnimatorOfFloat);
    }

    public boolean L() {
        return getLayoutDirection() == 1;
    }

    public void O(ValueAnimator valueAnimator) {
        float animatedFraction = valueAnimator.getAnimatedFraction();
        float f2 = this.D;
        float f3 = this.H;
        this.G = f2 + (((f2 * f3) - f2) * animatedFraction);
        float f4 = this.L;
        float f5 = this.W;
        this.R = f4 + (((f4 * f5) - f4) * animatedFraction);
        float f6 = this.C;
        this.F = f6 + (((f3 * f6) - f6) * animatedFraction);
        float f7 = this.I;
        this.Q = f7 + (((f5 * f7) - f7) * animatedFraction);
        float f8 = this.h0;
        this.i0 = f8 + (animatedFraction * ((this.K0 * f8) - f8));
    }

    public void P(boolean z) {
        this.u = true;
        this.P0 = true;
    }

    public void Q(boolean z) {
        this.u = false;
        this.P0 = false;
    }

    public boolean R() {
        if (this.m == null) {
            LinearmotorVibrator linearmotorVibratorE = hdo.e(getContext());
            this.m = linearmotorVibratorE;
            this.l = linearmotorVibratorE != null;
        }
        if (this.m == null) {
            return false;
        }
        if (this.r == getMax() || this.r == getMin()) {
            LinearmotorVibrator linearmotorVibrator = (LinearmotorVibrator) this.m;
            int i2 = this.r;
            int i3 = this.t;
            hdo.j(linearmotorVibrator, Opcodes.IFNE, i2 - i3, this.s - i3, 800, zzfjm.zzo);
        } else {
            if (this.f1 == null) {
                this.f1 = Executors.newSingleThreadExecutor();
            }
            this.f1.execute(new g());
        }
        return true;
    }

    public void S() {
        if (this.j) {
            if (this.l && this.k && R()) {
                return;
            }
            if (this.r == getMax() || this.r == getMin()) {
                performHapticFeedback(306, 0);
                return;
            }
            if (this.f1 == null) {
                this.f1 = Executors.newSingleThreadExecutor();
            }
            this.f1.execute(new f());
        }
    }

    public void U() {
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setValues(PropertyValuesHolder.ofFloat("progressRadius", this.R, this.L), PropertyValuesHolder.ofFloat("backgroundRadius", this.G, this.D), PropertyValuesHolder.ofFloat("progressHeight", this.Q, this.I), PropertyValuesHolder.ofFloat("backgroundHeight", this.F, this.C), PropertyValuesHolder.ofFloat("animatePadding", this.i0, this.h0));
        valueAnimator.setDuration(183L);
        valueAnimator.setInterpolator(v1);
        valueAnimator.addUpdateListener(new e());
        this.D0.cancel();
        valueAnimator.start();
    }

    public final void W() {
        if (this.d0) {
            this.L = this.D;
            this.M = this.E;
            this.I = this.C;
            this.W = this.H;
        }
    }

    public void X(int i2, boolean z, boolean z2) {
        this.q = this.p;
        int iMax = Math.max(this.t, Math.min(i2, this.s));
        if (this.q != iMax) {
            if (z) {
                b0(iMax, z2);
            } else {
                setLocalProgress(iMax);
                this.q = iMax;
                k0();
                invalidate();
            }
            V();
        }
    }

    public final void Y() {
        if (getThumb() != null) {
            this.j0 = r(getThumb());
        }
    }

    public void Z() {
        setPressed(true);
        P(true);
        g();
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x006e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void b0(int i2, boolean z) {
        Interpolator interpolator;
        AnimatorSet animatorSet = this.E0;
        if (animatorSet == null) {
            this.E0 = new AnimatorSet();
        } else {
            animatorSet.removeAllListeners();
            this.E0.cancel();
        }
        this.E0.addListener(new c(z));
        int i3 = this.p;
        int seekBarWidth = getSeekBarWidth();
        int i4 = this.s - this.t;
        float f2 = i4 > 0 ? seekBarWidth / i4 : 0.0f;
        if (f2 > 0.0f) {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(i3 * f2, i2 * f2);
            if (z || (interpolator = this.y0) == null) {
                valueAnimatorOfFloat.setInterpolator(u1);
            } else {
                valueAnimatorOfFloat.setInterpolator(interpolator);
            }
            valueAnimatorOfFloat.addUpdateListener(new d(f2, seekBarWidth));
            if (!z) {
                float f3 = this.x0;
                if (f3 != -1.0f) {
                    this.E0.setDuration((long) f3);
                } else {
                    long jAbs = (long) ((i4 > 0 ? Math.abs(i2 - i3) / i4 : 0.0f) * 483.0f);
                    if (jAbs < 150) {
                        jAbs = 150;
                    }
                    this.E0.setDuration(jAbs);
                }
            }
            this.E0.play(valueAnimatorOfFloat);
            this.E0.start();
        }
    }

    public void d0() {
        ny7 ny7Var;
        if (!this.e1 || this.k1 == null || (ny7Var = this.l1) == null) {
            return;
        }
        ny7Var.n0();
    }

    @Override // android.view.View
    public boolean dispatchHoverEvent(MotionEvent motionEvent) {
        return super.dispatchHoverEvent(motionEvent);
    }

    public void e0() {
        if (this.D0.isRunning()) {
            this.D0.cancel();
        }
        this.D0.start();
    }

    public void f(float f2) {
        float seekBarWidth = getSeekBarWidth();
        float f3 = this.R;
        float f4 = seekBarWidth + (2.0f * f3);
        float f5 = this.i0 - f3;
        b0(w(Math.round(((L() ? (((getWidth() - f2) - getStart()) - f5) / f4 : ((f2 - getStart()) - f5) / f4) * (getMax() - getMin())) + getMin())), true);
    }

    public boolean f0(MotionEvent motionEvent, View view) {
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        return x >= ((float) view.getPaddingLeft()) && x <= ((float) (view.getWidth() - view.getPaddingRight())) && y >= 0.0f && y <= ((float) view.getHeight());
    }

    public final boolean g0(MotionEvent motionEvent, View view) {
        float y = motionEvent.getY();
        return y >= 0.0f && y <= ((float) view.getHeight());
    }

    public int getEnd() {
        return getPaddingEnd();
    }

    public int getLabelHeight() {
        return this.d1.getIntrinsicHeight();
    }

    @Override // android.widget.ProgressBar
    public int getMax() {
        return this.s;
    }

    @Override // android.widget.ProgressBar
    public int getMin() {
        return this.t;
    }

    public float getMoveDamping() {
        return this.Y0;
    }

    public int getMoveType() {
        return this.R0;
    }

    @Override // android.widget.ProgressBar
    public int getProgress() {
        return this.r;
    }

    public int getSeekBarCenterY() {
        return getPaddingTop() + (((getHeight() - getPaddingBottom()) - getPaddingTop()) >> 1);
    }

    public int getSeekBarWidth() {
        return (int) (((getWidth() - getStart()) - getEnd()) - (this.i0 * 2.0f));
    }

    public int getStart() {
        return getPaddingStart();
    }

    public final float h(float f2) {
        float f3 = this.Y0;
        if (f3 != 0.0f) {
            return f3;
        }
        float seekBarWidth = getSeekBarWidth();
        float f4 = seekBarWidth / 2.0f;
        float interpolation = 1.0f - this.Z0.getInterpolation(Math.abs(f2 - f4) / f4);
        if (f2 > seekBarWidth - getPaddingRight() || f2 < getPaddingLeft() || interpolation < 0.4f) {
            return 0.4f;
        }
        return interpolation;
    }

    public void m(Canvas canvas, float f2) {
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        float width;
        float fY;
        int seekBarCenterY = getSeekBarCenterY();
        if (this.M0) {
            float f8 = this.i0;
            float f9 = this.e0;
            float f10 = this.f0;
            f3 = ((f9 / 2.0f) - f10) + f8;
            float f11 = f2 - (f9 - (f10 * 2.0f));
            float f12 = this.R;
            float f13 = f8 - f12;
            f4 = f2 + (f12 * 2.0f);
            f5 = f11;
            f6 = f13;
        } else {
            float f14 = this.i0;
            float f15 = this.R;
            f5 = f2 + (f15 * 2.0f);
            f6 = f14 - f15;
            f3 = f6;
            f4 = f5;
        }
        RectF rectF = this.A0;
        float f16 = seekBarCenterY;
        float f17 = this.Q;
        float f18 = this.u0;
        rectF.top = (f16 - (f17 / 2.0f)) + f18;
        rectF.bottom = (f16 + (f17 / 2.0f)) - f18;
        if (this.X0) {
            if (L()) {
                width = getWidth() / 2.0f;
                fY = width - ((y(this.i) - 0.5f) * f5);
                RectF rectF2 = this.A0;
                float f19 = f4 / 2.0f;
                rectF2.left = width - f19;
                rectF2.right = f19 + width;
                f7 = fY;
            } else {
                float width2 = getWidth() / 2.0f;
                float fY2 = width2 + ((y(this.i) - 0.5f) * f5);
                RectF rectF3 = this.A0;
                float f20 = f4 / 2.0f;
                rectF3.left = width2 - f20;
                rectF3.right = f20 + width2;
                f7 = fY2;
                fY = width2;
                width = f7;
            }
        } else if (L()) {
            float start = getStart() + f3 + f5;
            fY = start - (y(this.i) * f5);
            RectF rectF4 = this.A0;
            float start2 = getStart() + f6 + f4;
            float f21 = this.s0;
            rectF4.right = (start2 - f21) + this.v0;
            RectF rectF5 = this.A0;
            rectF5.left = (rectF5.right - f4) - (this.t0 - f21);
            f7 = fY;
            width = start;
        } else {
            float start3 = f3 + getStart();
            float fY3 = start3 + (y(this.i) * f5);
            RectF rectF6 = this.A0;
            float start4 = getStart() + f6;
            float f22 = this.v0;
            float f23 = this.s0;
            rectF6.left = (start4 - f22) + f23;
            RectF rectF7 = this.A0;
            rectF7.right = ((((rectF7.left + f4) + this.t0) - f23) + f22) - this.w0;
            f7 = fY3;
            width = f7;
            fY = start3;
        }
        if (this.L0) {
            o(canvas, seekBarCenterY, fY, width);
        }
        float f24 = this.e0;
        float f25 = f7 - (f24 / 2.0f);
        float f26 = f7 + (f24 / 2.0f);
        this.H0 = ((f26 - f25) / 2.0f) + f25;
        if (this.M0) {
            q(canvas, seekBarCenterY, f25, f26);
        }
        if (this.k0) {
            p(canvas, seekBarCenterY);
        }
    }

    public void n(Canvas canvas) {
        float start = (getStart() + this.i0) - this.G;
        float width = ((getWidth() - getEnd()) - this.i0) + this.G;
        int seekBarCenterY = getSeekBarCenterY();
        boolean z = this.q0 && this.E != 0.0f;
        if (this.f93h1 > 0) {
            this.G0.setStyle(Paint.Style.STROKE);
            this.G0.setStrokeWidth(0.0f);
            this.G0.setColor(0);
            this.G0.setShadowLayer(this.f93h1, 0.0f, 0.0f, this.g1);
            RectF rectF = this.Q0;
            int i2 = this.f93h1;
            float f2 = seekBarCenterY;
            float f3 = this.F;
            rectF.set(start - (i2 / 2), (f2 - (f3 / 2.0f)) - (i2 / 2), (i2 / 2) + width, f2 + (f3 / 2.0f) + (i2 / 2));
            if (z) {
                OplusCanvas oplusCanvas = new OplusCanvas(canvas);
                RectF rectF2 = this.Q0;
                float f4 = this.G;
                oplusCanvas.drawSmoothRoundRect(rectF2, f4, f4, this.G0, this.E);
            } else {
                RectF rectF3 = this.Q0;
                float f5 = this.G;
                canvas.drawRoundRect(rectF3, f5, f5, this.G0);
            }
            this.G0.clearShadowLayer();
            this.G0.setStyle(Paint.Style.FILL);
        }
        this.G0.setColor(this.z);
        if (L()) {
            RectF rectF4 = this.Q0;
            float f6 = (start - this.t0) + this.w0;
            float f7 = seekBarCenterY;
            float f8 = this.F;
            float f9 = this.u0;
            rectF4.set(f6, f7 - ((f8 / 2.0f) - f9), (width - this.s0) + this.v0, f7 + ((f8 / 2.0f) - f9));
        } else {
            RectF rectF5 = this.Q0;
            float f10 = (start - this.v0) + this.s0;
            float f11 = seekBarCenterY;
            float f12 = this.F;
            float f13 = this.u0;
            rectF5.set(f10, f11 - ((f12 / 2.0f) - f13), (width + this.t0) - this.w0, f11 + ((f12 / 2.0f) - f13));
        }
        if (!z) {
            RectF rectF6 = this.Q0;
            float f14 = this.G;
            canvas.drawRoundRect(rectF6, f14, f14, this.G0);
        } else {
            OplusCanvas oplusCanvas2 = new OplusCanvas(canvas);
            RectF rectF7 = this.Q0;
            float f15 = this.G;
            oplusCanvas2.drawSmoothRoundRect(rectF7, f15, f15, this.G0, this.E);
        }
    }

    public final void o(Canvas canvas, int i2, float f2, float f3) {
        boolean z = this.q0 && this.M != 0.0f;
        if (this.j1 > 0 && this.R > this.L) {
            this.G0.setStyle(Paint.Style.STROKE);
            this.G0.setStrokeWidth(0.0f);
            this.G0.setColor(0);
            this.G0.setShadowLayer(this.j1, 0.0f, 0.0f, this.g1);
            RectF rectF = this.B0;
            int i3 = this.j1;
            float f4 = this.R;
            float f5 = i2;
            float f6 = this.Q;
            rectF.set((f2 - (i3 / 2)) - f4, (f5 - (f6 / 2.0f)) - (i3 / 2), (i3 / 2) + f3 + f4, f5 + (f6 / 2.0f) + (i3 / 2));
            if (z) {
                OplusCanvas oplusCanvas = new OplusCanvas(canvas);
                RectF rectF2 = this.B0;
                float f7 = this.R;
                oplusCanvas.drawSmoothRoundRect(rectF2, f7, f7, this.G0, this.M);
            } else {
                RectF rectF3 = this.B0;
                float f8 = this.R;
                canvas.drawRoundRect(rectF3, f8, f8, this.G0);
            }
            this.G0.clearShadowLayer();
            this.G0.setStyle(Paint.Style.FILL);
        }
        this.G0.setColor(this.y);
        if (this.X0 && f2 > f3) {
            RectF rectF4 = this.B0;
            float f9 = i2;
            float f10 = this.Q;
            rectF4.set(f3, f9 - (f10 / 2.0f), f2, f9 + (f10 / 2.0f));
        } else if (L()) {
            RectF rectF5 = this.B0;
            float f11 = f2 - this.t0;
            float f12 = this.v0;
            float f13 = i2;
            float f14 = this.Q;
            float f15 = this.u0;
            rectF5.set(f11 + f12, f13 - ((f14 / 2.0f) - f15), (f3 - this.s0) + f12, f13 + ((f14 / 2.0f) - f15));
        } else {
            RectF rectF6 = this.B0;
            float f16 = this.v0;
            float f17 = (f2 - f16) + this.s0;
            float f18 = i2;
            float f19 = this.Q;
            float f20 = this.u0;
            rectF6.set(f17, f18 - ((f19 / 2.0f) - f20), (f3 + this.t0) - f16, f18 + ((f19 / 2.0f) - f20));
        }
        this.z0.reset();
        if (z) {
            OplusPath oplusPath = new OplusPath(this.z0);
            RectF rectF7 = this.A0;
            float f21 = this.R;
            oplusPath.addSmoothRoundRect(rectF7, f21, f21, this.M, Path.Direction.CCW);
        } else {
            Path path = this.z0;
            RectF rectF8 = this.A0;
            float f22 = this.R;
            path.addRoundRect(rectF8, f22, f22, Path.Direction.CCW);
        }
        canvas.save();
        canvas.clipPath(this.z0);
        if (this.M0) {
            RectF rectF9 = this.B0;
            float f23 = rectF9.left;
            float f24 = this.e0;
            rectF9.left = f23 - (f24 / 2.0f);
            rectF9.right += f24 / 2.0f;
            if (z) {
                OplusCanvas oplusCanvas2 = new OplusCanvas(canvas);
                RectF rectF10 = this.B0;
                float f25 = this.R;
                oplusCanvas2.drawSmoothRoundRect(rectF10, f25, f25, this.G0, this.M);
            } else {
                float f26 = this.R;
                canvas.drawRoundRect(rectF9, f26, f26, this.G0);
            }
        } else {
            canvas.drawRect(this.B0, this.G0);
        }
        canvas.restore();
    }

    @Override // com.oplus.aiunit.vision.we0
    public void onAnimationEnd(o41 o41Var) {
    }

    @Override // com.oplus.aiunit.vision.xe0
    public void onAnimationUpdate(o41 o41Var) {
        float f2;
        Object objN = o41Var.n();
        if (objN == null) {
            return;
        }
        float fFloatValue = ((Float) objN).floatValue();
        int normalSeekBarWidth = getNormalSeekBarWidth();
        if (L()) {
            float f3 = normalSeekBarWidth;
            f2 = (f3 - fFloatValue) / f3;
        } else {
            f2 = fFloatValue / normalSeekBarWidth;
        }
        setFlingScale(f2);
        float f4 = this.p;
        setLocalProgress(w(Math.round((this.s - this.t) * this.i) + this.t));
        invalidate();
        if (f4 != this.p) {
            this.F0 = fFloatValue + getStart();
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
        d0();
        hdo.l();
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public void onDraw(Canvas canvas) {
        float seekBarWidth = getSeekBarWidth();
        n(canvas);
        m(canvas, seekBarWidth);
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public void onMeasure(int i2, int i3) {
        int mode = View.MeasureSpec.getMode(i3);
        int size = View.MeasureSpec.getSize(i3);
        int size2 = View.MeasureSpec.getSize(i2);
        int paddingTop = this.T0 + getPaddingTop() + getPaddingBottom();
        if (1073741824 != mode || size < paddingTop) {
            size = paddingTop;
        }
        int i4 = this.c1;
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
        savedState.mSaveProgress = this.p;
        return savedState;
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        this.P0 = false;
        d0();
        j0();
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
            B(motionEvent);
            return true;
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            AnimatorSet animatorSet = this.E0;
            if (animatorSet != null) {
                animatorSet.removeAllListeners();
                this.E0.cancel();
            }
            if (!K()) {
                d0();
            }
            if (this.e1 && this.k1 == null) {
                G(getContext());
            }
            F();
            this.W0.addMovement(motionEvent);
            this.u = false;
            this.P0 = false;
            z(motionEvent);
        } else if (action == 1) {
            VelocityTracker velocityTracker = this.W0;
            if (velocityTracker != null) {
                velocityTracker.computeCurrentVelocity(1000, 8000.0f);
                this.n1 = this.W0.getXVelocity();
                sd2.d("COUISeekBarDeprecate", "onTouchEvent ACTION_UP mFlingVelocity = " + this.n1);
            }
            T();
            B(motionEvent);
        } else if (action == 2) {
            k();
            H();
            this.W0.addMovement(motionEvent);
            A(motionEvent);
        } else if (action == 3) {
        }
        return true;
    }

    public final void p(Canvas canvas, int i2) {
        if (TextUtils.isEmpty(this.n0)) {
            return;
        }
        this.l0.setColor(this.o0);
        canvas.save();
        float fMeasureText = this.l0.measureText(this.n0);
        Paint.FontMetricsInt fontMetricsInt = this.m0;
        float f2 = fontMetricsInt.descent - fontMetricsInt.ascent;
        int i3 = fontMetricsInt.bottom;
        int i4 = fontMetricsInt.top;
        float f3 = (((i2 * 2) - (i3 - i4)) / 2) - i4;
        canvas.translate(L() ? (((((getStart() + this.i0) - this.G) + this.p0) - ((fMeasureText / 2.0f) - (f2 / 2.0f))) - this.t0) + this.w0 : (((((((getWidth() - getEnd()) - this.i0) + this.G) - this.p0) - (f2 / 2.0f)) - (fMeasureText / 2.0f)) + this.t0) - this.w0, 0.0f);
        canvas.rotate(-getRotation(), fMeasureText / 2.0f, i2);
        canvas.drawText(this.n0, 0.0f, f3, this.l0);
        canvas.restore();
    }

    public final void q(Canvas canvas, int i2, float f2, float f3) {
        Bitmap bitmap;
        if (this.i1 > 0 && this.R < this.f0) {
            this.G0.setStyle(Paint.Style.FILL);
            this.G0.setShadowLayer(this.i1, 0.0f, 8.0f, this.g1);
        }
        if (getThumb() == null || (bitmap = this.j0) == null) {
            this.G0.setColor(this.A);
            if (!this.q0 || this.g0 == 0.0f) {
                float f4 = i2;
                float f5 = this.e0;
                float f6 = this.f0;
                canvas.drawRoundRect(f2, f4 - (f5 / 2.0f), f3, f4 + (f5 / 2.0f), f6, f6, this.G0);
            } else {
                OplusCanvas oplusCanvas = new OplusCanvas(canvas);
                float f7 = i2;
                float f8 = this.e0;
                float f9 = this.f0;
                oplusCanvas.drawSmoothRoundRect(f2, f7 - (f8 / 2.0f), f3, f7 + (f8 / 2.0f), f9, f9, this.G0, this.g0);
            }
        } else {
            canvas.drawBitmap(bitmap, f2, i2 - (this.e0 / 2.0f), this.G0);
        }
        this.G0.clearShadowLayer();
    }

    public void setBackgroundEnlargeScale(float f2) {
        this.H = f2;
        s();
        invalidate();
    }

    public void setBackgroundHeight(float f2) {
        this.C = f2;
        s();
        invalidate();
    }

    public void setBackgroundRadius(float f2) {
        this.D = f2;
        s();
        invalidate();
    }

    public void setBackgroundRoundCornerWeight(float f2) {
        this.E = f2;
        invalidate();
    }

    public void setCustomProgressAnimDuration(float f2) {
        if (f2 <= 0.0f) {
            return;
        }
        this.x0 = f2;
    }

    public void setCustomProgressAnimInterpolator(Interpolator interpolator) {
        this.y0 = interpolator;
    }

    public void setDeformedListener(h hVar) {
    }

    public void setDeformedParams(ki5 ki5Var) {
        this.i = ki5Var.g();
        this.p = ki5Var.f();
        this.s0 = ki5Var.c();
        this.t0 = ki5Var.e();
        this.u0 = ki5Var.h();
        this.v0 = ki5Var.b();
        this.w0 = ki5Var.d();
        invalidate();
    }

    public void setEnableAdaptiveVibrator(boolean z) {
        this.k = z;
    }

    public void setEnableVibrator(boolean z) {
        this.j = z;
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        ColorStateList colorStateList = this.v;
        Context context = getContext();
        int i2 = R$color.coui_seekbar_progress_color_normal;
        this.y = v(this, colorStateList, zb2.h(context, i2));
        this.z = v(this, this.w, zb2.h(getContext(), R$color.coui_seekbar_background_color_normal));
        this.A = v(this, this.x, zb2.h(getContext(), i2));
        if (z) {
            this.i1 = getContext().getResources().getDimensionPixelSize(R$dimen.coui_seekbar_thumb_shadow_size);
        } else {
            this.i1 = 0;
        }
    }

    public void setFlingLinearDamping(float f2) {
        ny7 ny7Var;
        if (this.e1) {
            this.q1 = f2;
            if (this.k1 == null || (ny7Var = this.l1) == null) {
                return;
            }
            ny7Var.j0(f2);
        }
    }

    public void setIncrement(int i2) {
        this.O0 = Math.abs(i2);
    }

    @Override // android.widget.ProgressBar
    public void setInterpolator(Interpolator interpolator) {
        this.Z0 = interpolator;
    }

    public void setLocalMax(int i2) {
        this.s = i2;
        k0();
        super.setMax(i2);
    }

    public void setLocalMin(int i2) {
        this.t = i2;
        k0();
        super.setMin(i2);
    }

    public void setLocalProgress(int i2) {
        this.p = i2;
        this.r = x(i2);
        super.setProgress(i2);
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar
    public void setMax(int i2) {
        if (i2 < getMin()) {
            int min = getMin();
            Log.e("COUISeekBarDeprecate", "setMax : the input params is lower than min. (inputMax:" + i2 + ",mMin:" + this.t + ")");
            i2 = min;
        }
        if (i2 != this.s) {
            setLocalMax(i2);
            if (this.p > i2) {
                setProgress(i2);
            }
        }
        invalidate();
    }

    public void setMaxHeightDeformed(float f2) {
        this.s1 = f2;
    }

    public void setMaxMovingDistance(int i2) {
        this.r1 = i2;
    }

    public void setMaxWidthDeformed(float f2) {
        this.t1 = f2;
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar
    public void setMin(int i2) {
        int max = i2 < 0 ? 0 : i2;
        if (i2 > getMax()) {
            max = getMax();
            Log.e("COUISeekBarDeprecate", "setMin : the input params is greater than max. (inputMin:" + i2 + ",mMax:" + this.s + ")");
        }
        if (max != this.t) {
            setLocalMin(max);
            if (this.p < max) {
                setProgress(max);
            }
        }
        invalidate();
    }

    public void setMoveDamping(float f2) {
        this.Y0 = f2;
    }

    public void setMoveType(int i2) {
        this.R0 = i2;
    }

    public void setOnSeekBarChangeListener(i iVar) {
    }

    public void setPaddingHorizontal(float f2) {
        this.h0 = f2;
        s();
        invalidate();
    }

    public void setPhysicalEnabled(boolean z) {
        if (z == this.e1) {
            return;
        }
        if (z) {
            this.e1 = z;
            j0();
        } else {
            d0();
            this.e1 = z;
        }
    }

    @Override // android.widget.ProgressBar
    public void setProgress(int i2) {
        setProgress(i2, false);
    }

    public void setProgressColor(@NonNull ColorStateList colorStateList) {
        if (colorStateList != null) {
            this.v = colorStateList;
            this.y = v(this, colorStateList, zb2.h(getContext(), R$color.coui_seekbar_progress_color_normal));
            invalidate();
        }
    }

    public void setProgressContentDescription(String str) {
        this.b1 = str;
    }

    public void setProgressEnlargeScale(float f2) {
        this.W = f2;
        s();
        invalidate();
    }

    public void setProgressHeight(float f2) {
        this.I = f2;
        s();
        invalidate();
    }

    public void setProgressRadius(float f2) {
        this.L = f2;
        s();
        invalidate();
    }

    public void setProgressRoundCornerWeight(float f2) {
        this.M = f2;
        s();
        invalidate();
    }

    public void setSeekBarBackgroundColor(@NonNull ColorStateList colorStateList) {
        if (colorStateList != null) {
            this.w = colorStateList;
            this.z = v(this, colorStateList, zb2.h(getContext(), R$color.coui_seekbar_background_color_normal));
            invalidate();
        }
    }

    public void setStartFromMiddle(boolean z) {
        this.X0 = z;
    }

    public void setSupportDeformation(boolean z) {
        this.f94r0 = z;
    }

    public void setText(String str) {
        this.n0 = str;
        invalidate();
    }

    @Override // android.widget.AbsSeekBar
    public void setThumb(Drawable drawable) {
        super.setThumb(drawable);
        Y();
    }

    public void setThumbColor(@NonNull ColorStateList colorStateList) {
        if (colorStateList != null) {
            this.x = colorStateList;
            this.A = v(this, colorStateList, zb2.h(getContext(), R$color.coui_seekbar_progress_color_normal));
            invalidate();
        }
    }

    public final int v(View view, ColorStateList colorStateList, int i2) {
        return colorStateList == null ? i2 : colorStateList.getColorForState(view.getDrawableState(), i2);
    }

    public void z(MotionEvent motionEvent) {
        this.o = motionEvent.getX();
        this.F0 = motionEvent.getX();
    }

    public COUISeekBarDeprecate(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.couiSeekBarStyle);
    }

    @Override // android.widget.ProgressBar
    public void setProgress(int i2, boolean z) {
        X(i2, z, false);
    }

    public COUISeekBarDeprecate(Context context, AttributeSet attributeSet, int i2) {
        this(context, attributeSet, i2, zb2.j(context) ? R$style.COUISeekBar_Dark : R$style.COUISeekBar);
    }

    public COUISeekBarDeprecate(Context context, AttributeSet attributeSet, int i2, int i3) {
        super(context, attributeSet, i2, i3);
        this.i = 0.0f;
        this.j = true;
        this.k = true;
        this.l = true;
        this.m = null;
        this.n = 0;
        this.p = 0;
        this.q = 0;
        this.s = 100;
        this.t = 0;
        this.u = false;
        this.v = null;
        this.w = null;
        this.x = null;
        this.d0 = false;
        this.q0 = false;
        this.x0 = -1.0f;
        this.y0 = null;
        this.z0 = new Path();
        this.A0 = new RectF();
        this.B0 = new RectF();
        this.C0 = new RectF();
        this.D0 = new AnimatorSet();
        this.I0 = PathInterpolatorCompat.create(0.33f, 0.0f, 0.67f, 1.0f);
        this.J0 = PathInterpolatorCompat.create(0.3f, 0.0f, 0.1f, 1.0f);
        this.L0 = false;
        this.M0 = false;
        this.O0 = 1;
        this.P0 = false;
        this.Q0 = new RectF();
        this.R0 = 1;
        this.V0 = r3l.b(500.0d, 30.0d);
        this.X0 = false;
        this.Y0 = 0.0f;
        this.Z0 = PathInterpolatorCompat.create(0.3f, 0.0f, 0.1f, 1.0f);
        this.e1 = false;
        this.n1 = 0.0f;
        this.o1 = 2.8f;
        this.p1 = 1.0f;
        this.q1 = 15.0f;
        this.r1 = 30;
        this.s1 = 28.5f;
        this.t1 = 4.7f;
        if (attributeSet != null) {
            this.a1 = attributeSet.getStyleAttribute();
        }
        if (this.a1 == 0) {
            this.a1 = i2;
        }
        cc2.c(this, false);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUISeekBar, i2, i3);
        this.j = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUISeekBar_couiSeekBarEnableVibrator, true);
        this.k = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUISeekBar_couiSeekBarAdaptiveVibrator, false);
        this.e1 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUISeekBar_couiSeekBarPhysicsEnable, true);
        this.L0 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUISeekBar_couiSeekBarShowProgress, true);
        this.M0 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUISeekBar_couiSeekBarShowThumb, true);
        this.X0 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUISeekBar_couiSeekBarStartMiddle, false);
        this.d0 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUISeekBar_couiSeekBarProgressFull, false);
        this.w = typedArrayObtainStyledAttributes.getColorStateList(R$styleable.COUISeekBar_couiSeekBarBackgroundColor);
        ColorStateList colorStateList = typedArrayObtainStyledAttributes.getColorStateList(R$styleable.COUISeekBar_couiSeekBarProgressColor);
        this.v = colorStateList;
        if (colorStateList == null) {
            this.v = zg2.a(zb2.b(context, com.support.appcompat.R$attr.couiColorContainerTheme, 0), zb2.a(getContext(), com.support.appcompat.R$attr.couiColorDisable));
        }
        this.x = typedArrayObtainStyledAttributes.getColorStateList(R$styleable.COUISeekBar_couiSeekBarThumbColor);
        this.z = v(this, this.w, zb2.h(getContext(), R$color.coui_seekbar_background_color_normal));
        ColorStateList colorStateList2 = this.v;
        Context context2 = getContext();
        int i4 = R$color.coui_seekbar_progress_color_normal;
        this.y = v(this, colorStateList2, zb2.h(context2, i4));
        this.A = v(this, this.x, zb2.h(getContext(), i4));
        this.g1 = typedArrayObtainStyledAttributes.getColor(R$styleable.COUISeekBar_couiSeekBarShadowColor, zb2.h(getContext(), R$color.coui_seekbar_shadow_color));
        this.B = typedArrayObtainStyledAttributes.getColor(R$styleable.COUISeekBar_couiSeekBarThumbShadowColor, zb2.h(getContext(), R$color.coui_seekbar_thumb_shadow_color));
        this.D = typedArrayObtainStyledAttributes.getDimension(R$styleable.COUISeekBar_couiSeekBarBackgroundRadius, getResources().getDimension(R$dimen.coui_seekbar_background_radius));
        this.L = typedArrayObtainStyledAttributes.getDimension(R$styleable.COUISeekBar_couiSeekBarProgressRadius, getResources().getDimension(R$dimen.coui_seekbar_progress_radius));
        this.E = typedArrayObtainStyledAttributes.getFloat(R$styleable.COUISeekBar_couiSeekBarBackgroundRoundCornerWeight, 0.0f);
        this.M = typedArrayObtainStyledAttributes.getFloat(R$styleable.COUISeekBar_couiSeekBarProgressRoundCornerWeight, 0.0f);
        this.f93h1 = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUISeekBar_couiSeekBarShadowSize, 0);
        this.i1 = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUISeekBar_couiSeekBarThumbShadowSize, 0);
        this.j1 = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUISeekBar_couiSeekBarInnerShadowSize, 0);
        this.h0 = typedArrayObtainStyledAttributes.getDimension(R$styleable.COUISeekBar_couiSeekBarProgressPaddingHorizontal, getResources().getDimension(R$dimen.coui_seekbar_progress_padding_horizontal));
        this.C = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUISeekBar_couiSeekBarBackgroundHeight, (int) (this.D * 2.0f));
        this.I = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUISeekBar_couiSeekBarProgressHeight, (int) (this.L * 2.0f));
        this.T0 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R$styleable.COUISeekBar_couiSeekBarMinHeight, getResources().getDimensionPixelSize(R$dimen.coui_seekbar_view_min_height));
        this.c1 = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUISeekBar_couiSeekBarMaxWidth, 0);
        this.H = typedArrayObtainStyledAttributes.getFloat(R$styleable.COUISeekBar_couiSeekBarBackGroundEnlargeScale, 6.0f);
        this.W = typedArrayObtainStyledAttributes.getFloat(R$styleable.COUISeekBar_couiSeekBarProgressEnlargeScale, 4.0f);
        this.k0 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUISeekBar_couiSeekBarShowText, false);
        this.n0 = typedArrayObtainStyledAttributes.getString(R$styleable.COUISeekBar_couiSeekBarText);
        this.o0 = typedArrayObtainStyledAttributes.getColor(R$styleable.COUISeekBar_couiSeekBarTextColor, getResources().getColor(R$color.coui_seekbar_text_color));
        this.p0 = typedArrayObtainStyledAttributes.getDimension(R$styleable.COUISeekBar_couiSeekBarTextMarginTop, getResources().getDimension(R$dimen.coui_seekbar_text_margin_top));
        this.f94r0 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUISeekBar_couiSeekBarDeformation, false);
        typedArrayObtainStyledAttributes.recycle();
        this.d1 = new q6n(getContext());
        this.l = hdo.h(context);
        this.q0 = d6h.f();
        I();
        s();
        D();
    }
}
