package com.coui.appcompat.searchview;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.CollapsibleActionView;
import android.view.ContextThemeWrapper;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.Interpolator;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.FloatRange;
import androidx.annotation.Nullable;
import androidx.camera.video.AudioStats;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.view.ViewCompat;
import com.coui.appcompat.grid.COUIResponsiveUtils;
import com.coui.appcompat.searchview.COUISearchBar;
import com.coui.appcompat.searchview.ImeInsetsAnimationCallback;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.cc2;
import com.oplus.aiunit.vision.cg2;
import com.oplus.aiunit.vision.dh2;
import com.oplus.aiunit.vision.gf2;
import com.oplus.aiunit.vision.ih2;
import com.oplus.aiunit.vision.sd2;
import com.oplus.aiunit.vision.ua2;
import com.oplus.aiunit.vision.uxn;
import com.oplus.aiunit.vision.vd2;
import com.oplus.aiunit.vision.wd2;
import com.oplus.aiunit.vision.yd2;
import com.oplus.aiunit.vision.yf4;
import com.oplus.aiunit.vision.yg2;
import com.oplus.aiunit.vision.zb2;
import com.support.appcompat.R$attr;
import com.support.appcompat.R$color;
import com.support.toolbar.R$dimen;
import com.support.toolbar.R$drawable;
import com.support.toolbar.R$id;
import com.support.toolbar.R$string;
import com.support.toolbar.R$style;
import com.support.toolbar.R$styleable;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes9.dex */
public class COUISearchBar extends ViewGroup implements CollapsibleActionView, ImeInsetsAnimationCallback.a {
    public static final Interpolator Z0 = new yd2();
    public static final Interpolator a1 = new yd2();
    public static final Interpolator b1 = new yd2();
    public static final ArgbEvaluator c1 = new ArgbEvaluator();
    public static final String[] d1 = {"TYPE_INSTANT_SEARCH", "TYPE_NON_INSTANT_SEARCH"};
    public ValueAnimator A;
    public int A0;
    public ValueAnimator B;
    public int B0;
    public ValueAnimator C;
    public int C0;
    public ValueAnimator D;
    public int D0;
    public ValueAnimator E;
    public int E0;
    public ValueAnimator F;
    public int F0;
    public AnimatorSet G;
    public int G0;
    public ValueAnimator H;
    public int H0;
    public ValueAnimator I;
    public int I0;
    public int J0;
    public float K0;
    public ValueAnimator L;
    public float L0;
    public ValueAnimator M;
    public b M0;
    public AttributeSet N0;
    public boolean O0;
    public boolean P0;
    public ValueAnimator Q;
    public int Q0;
    public ValueAnimator R;
    public Interpolator R0;
    public volatile AtomicInteger S0;
    public int T0;
    public int U0;
    public String V0;
    public List<f> W;
    public String W0;
    public int X0;
    public boolean Y0;
    public float d0;
    public int e0;
    public int f0;
    public int g0;
    public int h0;
    public final cg2 i;
    public int i0;
    public final Rect j;
    public MenuItem j0;
    public final Rect k;
    public COUIToolbar k0;
    public View l;
    public boolean l0;
    public yg2 m;
    public boolean m0;
    public vd2 n;
    public int[] n0;
    public dh2 o;
    public int[] o0;
    public EditText p;
    public int[] p0;
    public COUIHintAnimationLayout q;
    public int[] q0;
    public TextView r;

    /* renamed from: r0, reason: collision with root package name */
    public int f89r0;
    public ImageView s;
    public int s0;
    public ImageView t;
    public int t0;
    public ImageView u;
    public int u0;
    public ImageView v;
    public int v0;
    public ImageView w;
    public int w0;
    public ImageView x;
    public int x0;
    public ImageView y;
    public int y0;
    public AnimatorSet z;
    public int z0;

    public static class COUISavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<COUISavedState> CREATOR = new a();
        float mCollapsingHeightPercent;

        public class a implements Parcelable.Creator<COUISavedState> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public COUISavedState createFromParcel(Parcel parcel) {
                return new COUISavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public COUISavedState[] newArray(int i) {
                return new COUISavedState[i];
            }
        }

        public COUISavedState(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // android.view.AbsSavedState, android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public void readFromParcel(Parcel parcel) {
            this.mCollapsingHeightPercent = parcel.readFloat();
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeFloat(this.mCollapsingHeightPercent);
        }

        public COUISavedState(Parcel parcel) {
            super(parcel);
            this.mCollapsingHeightPercent = parcel.readFloat();
        }
    }

    public class a implements TextWatcher {
        public a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            if (TextUtils.isEmpty(editable)) {
                COUISearchBar cOUISearchBar = COUISearchBar.this;
                cOUISearchBar.c1(cOUISearchBar.u, true);
                COUISearchBar cOUISearchBar2 = COUISearchBar.this;
                cOUISearchBar2.c1(cOUISearchBar2.v, true);
                COUISearchBar cOUISearchBar3 = COUISearchBar.this;
                cOUISearchBar3.c1(cOUISearchBar3.y, false);
                return;
            }
            COUISearchBar cOUISearchBar4 = COUISearchBar.this;
            cOUISearchBar4.c1(cOUISearchBar4.u, false);
            COUISearchBar cOUISearchBar5 = COUISearchBar.this;
            cOUISearchBar5.c1(cOUISearchBar5.v, false);
            COUISearchBar cOUISearchBar6 = COUISearchBar.this;
            cOUISearchBar6.c1(cOUISearchBar6.y, true);
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            COUISearchBar.this.n0();
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    public class b {
        public int a = 0;
        public int b = 0;
        public int c = 0;
        public int d = 0;
        public volatile AtomicBoolean e = new AtomicBoolean(false);

        public class a extends c {
            public a() {
                super(null);
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                b.this.r();
                b.this.e.set(false);
                COUISearchBar.z(COUISearchBar.this);
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                COUISearchBar.z(COUISearchBar.this);
            }
        }

        /* renamed from: com.coui.appcompat.searchview.COUISearchBar$b$b, reason: collision with other inner class name */
        public class C0182b extends c {
            public C0182b() {
                super(null);
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                b.this.s();
                b.this.e.set(false);
                COUISearchBar.z(COUISearchBar.this);
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                COUISearchBar.z(COUISearchBar.this);
                if (COUISearchBar.this.X0 == 0 && COUISearchBar.this.getOuterButtonCount() == 1 && COUISearchBar.this.o0()) {
                    COUISearchBar.this.r.jumpDrawablesToCurrentState();
                }
            }
        }

        public b() {
            t();
        }

        public static /* synthetic */ void a(b bVar, ValueAnimator valueAnimator) {
            if (COUISearchBar.this.X0 == 0) {
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (COUISearchBar.this.o0()) {
                    COUISearchBar.this.r.setTranslationX((1.0f - fFloatValue) * COUISearchBar.this.H0);
                }
            }
        }

        public static /* synthetic */ void b(b bVar, ValueAnimator valueAnimator) {
            bVar.getClass();
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            if (COUISearchBar.this.X0 == 0) {
                COUISearchBar.this.L0 = fFloatValue;
            }
        }

        public static /* synthetic */ void c(b bVar, ValueAnimator valueAnimator) {
            if (COUISearchBar.this.X0 == 0) {
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (COUISearchBar.this.w != null) {
                    COUISearchBar.this.w.setAlpha(fFloatValue);
                }
                if (COUISearchBar.this.x != null) {
                    COUISearchBar.this.x.setAlpha(fFloatValue);
                }
            }
        }

        public static /* synthetic */ void d(b bVar, ValueAnimator valueAnimator) {
            bVar.getClass();
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            if (COUISearchBar.this.X0 == 0) {
                COUISearchBar.this.L0 = 1.0f - fFloatValue;
            }
        }

        public static /* synthetic */ void e(b bVar, ValueAnimator valueAnimator) {
            bVar.getClass();
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            if (COUISearchBar.this.X0 == 0) {
                int i = (int) (fFloatValue * (bVar.c - bVar.d));
                ((ViewGroup.MarginLayoutParams) COUISearchBar.this.getLayoutParams()).topMargin -= i - bVar.a;
                bVar.a = i;
                COUISearchBar.this.requestLayout();
            }
        }

        public static /* synthetic */ void f(b bVar, ValueAnimator valueAnimator) {
            if (COUISearchBar.this.X0 == 0 && COUISearchBar.this.getOuterButtonCount() == 1) {
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (COUISearchBar.this.o0()) {
                    COUISearchBar.this.r.setTranslationX(fFloatValue * COUISearchBar.this.H0);
                }
            }
        }

        public static /* synthetic */ void g(b bVar, ValueAnimator valueAnimator) {
            bVar.getClass();
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            if (COUISearchBar.this.X0 == 0) {
                if (COUISearchBar.this.o0()) {
                    COUISearchBar.this.r.setAlpha(1.0f - fFloatValue);
                }
            } else if (COUISearchBar.this.X0 == 1) {
                float f = 1.0f - fFloatValue;
                COUISearchBar.this.i.g(f);
                if (COUISearchBar.this.o0()) {
                    COUISearchBar.this.r.setAlpha(f);
                }
            }
        }

        public static /* synthetic */ void h(b bVar, ValueAnimator valueAnimator) {
            if (COUISearchBar.this.X0 == 0) {
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (COUISearchBar.this.w != null) {
                    COUISearchBar.this.w.setTranslationX((-fFloatValue) * COUISearchBar.this.H0);
                }
                if (COUISearchBar.this.x != null) {
                    COUISearchBar.this.x.setTranslationX((-fFloatValue) * COUISearchBar.this.H0);
                }
            }
        }

        public static /* synthetic */ void i(b bVar, ValueAnimator valueAnimator) {
            if (COUISearchBar.this.X0 == 0) {
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (COUISearchBar.this.w != null) {
                    COUISearchBar.this.w.setAlpha(1.0f - fFloatValue);
                }
                if (COUISearchBar.this.x != null) {
                    COUISearchBar.this.x.setAlpha(1.0f - fFloatValue);
                }
            }
        }

        public static /* synthetic */ void j(b bVar, ValueAnimator valueAnimator) {
            bVar.getClass();
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            if (COUISearchBar.this.X0 == 0) {
                int i = (int) (fFloatValue * (bVar.c - bVar.d));
                ((ViewGroup.MarginLayoutParams) COUISearchBar.this.getLayoutParams()).topMargin += i - bVar.a;
                bVar.a = i;
                COUISearchBar.this.requestLayout();
            }
        }

        public static /* synthetic */ void k(b bVar, ValueAnimator valueAnimator) {
            if (COUISearchBar.this.X0 == 0) {
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (COUISearchBar.this.w != null) {
                    COUISearchBar.this.w.setTranslationX((-fFloatValue) * COUISearchBar.this.H0);
                }
                if (COUISearchBar.this.x != null) {
                    COUISearchBar.this.x.setTranslationX((-fFloatValue) * COUISearchBar.this.H0);
                }
            }
        }

        public static /* synthetic */ void l(b bVar, ValueAnimator valueAnimator) {
            bVar.getClass();
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            if (COUISearchBar.this.X0 == 0) {
                if (COUISearchBar.this.o0()) {
                    COUISearchBar.this.r.setAlpha(fFloatValue);
                }
            } else if (COUISearchBar.this.X0 == 1) {
                COUISearchBar.this.i.g(fFloatValue);
                if (COUISearchBar.this.o0()) {
                    COUISearchBar.this.r.setAlpha(fFloatValue);
                }
            }
        }

        public void A(int i) {
            if (this.e.get()) {
                sd2.g("COUISearchBar", "animating");
                return;
            }
            if (i == 1) {
                B();
                r();
            } else if (i == 0) {
                C();
                s();
            }
        }

        public final void B() {
            this.a = 0;
            if (((ViewGroup.MarginLayoutParams) COUISearchBar.this.getLayoutParams()) != null) {
                this.b = ((ViewGroup.MarginLayoutParams) COUISearchBar.this.getLayoutParams()).topMargin;
            }
            this.c = COUISearchBar.this.getTop();
            if (COUISearchBar.this.o0()) {
                COUISearchBar.this.r.setVisibility(0);
            }
            if ((!COUISearchBar.this.P0 || COUISearchBar.this.Q0 == 0) && COUISearchBar.this.O0) {
                COUISearchBar.this.a1(true);
            }
            COUISearchBar.this.S0.set(1);
            COUISearchBar.this.Z0(0, 1);
        }

        public final void C() {
            this.a = 0;
            COUISearchBar.this.p.setText((CharSequence) null);
            if (COUISearchBar.this.O0) {
                COUISearchBar.this.a1(false);
            }
            if (COUISearchBar.this.X0 == 0) {
                COUISearchBar.this.setOuterButtonVisibility(0);
            }
            COUISearchBar.this.S0.set(0);
            COUISearchBar.this.Z0(1, 0);
        }

        public final void r() {
            this.a = 0;
            if (COUISearchBar.this.X0 == 0) {
                int i = this.c - this.d;
                if (((ViewGroup.MarginLayoutParams) COUISearchBar.this.getLayoutParams()) != null) {
                    ((ViewGroup.MarginLayoutParams) COUISearchBar.this.getLayoutParams()).topMargin = this.b - i;
                }
                COUISearchBar.this.L0 = 1.0f;
                if (COUISearchBar.this.o0()) {
                    COUISearchBar.this.r.setAlpha(1.0f);
                }
                COUISearchBar.this.setOuterButtonVisibility(8);
            } else if (COUISearchBar.this.X0 == 1) {
                COUISearchBar.this.i.g(1.0f);
                if (COUISearchBar.this.o0()) {
                    COUISearchBar.this.r.setAlpha(1.0f);
                }
            }
            COUISearchBar.this.requestLayout();
        }

        public final void s() {
            this.a = 0;
            if (COUISearchBar.this.X0 == 0) {
                if (((ViewGroup.MarginLayoutParams) COUISearchBar.this.getLayoutParams()) != null) {
                    ((ViewGroup.MarginLayoutParams) COUISearchBar.this.getLayoutParams()).topMargin = this.b;
                }
                COUISearchBar.this.L0 = 0.0f;
            } else if (COUISearchBar.this.X0 == 1) {
                COUISearchBar.this.i.g(0.0f);
            }
            if (COUISearchBar.this.o0()) {
                COUISearchBar.this.r.setAlpha(0.0f);
                COUISearchBar.this.r.setVisibility(8);
            }
            COUISearchBar.this.requestLayout();
        }

        public final void t() {
            w();
            x();
            u();
            v();
            y();
            z();
        }

        public final void u() {
            COUISearchBar.this.C = ValueAnimator.ofFloat(0.0f, 1.0f);
            COUISearchBar.this.C.setDuration(COUISearchBar.this.X0 == 0 ? 350L : COUISearchBar.this.getOuterButtonCount() == 1 ? 400L : 100L);
            COUISearchBar.this.C.setInterpolator(COUISearchBar.b1);
            COUISearchBar.this.C.setStartDelay(COUISearchBar.this.X0 != 0 ? COUISearchBar.this.getOuterButtonCount() == 1 ? 50L : 0L : 100L);
            COUISearchBar.this.C.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.oplus.aiunit.vision.yf2
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    COUISearchBar.b.l(this.i, valueAnimator);
                }
            });
            COUISearchBar.this.D = ValueAnimator.ofFloat(0.0f, 1.0f);
            COUISearchBar.this.D.setDuration(400L);
            COUISearchBar.this.D.setInterpolator(COUISearchBar.Z0);
            COUISearchBar.this.D.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.oplus.aiunit.vision.zf2
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    COUISearchBar.b.a(this.i, valueAnimator);
                }
            });
            COUISearchBar.this.E = ValueAnimator.ofFloat(0.0f, 1.0f);
            COUISearchBar.this.E.setDuration(200L);
            COUISearchBar.this.E.setInterpolator(COUISearchBar.b1);
            COUISearchBar.this.E.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.oplus.aiunit.vision.ag2
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    COUISearchBar.b.i(this.i, valueAnimator);
                }
            });
            COUISearchBar.this.F = ValueAnimator.ofFloat(0.0f, 1.0f);
            COUISearchBar.this.F.setDuration(400L);
            COUISearchBar.this.F.setInterpolator(COUISearchBar.Z0);
            COUISearchBar.this.F.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.oplus.aiunit.vision.bg2
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    COUISearchBar.b.h(this.i, valueAnimator);
                }
            });
        }

        public final void v() {
            COUISearchBar.this.L = ValueAnimator.ofFloat(0.0f, 1.0f);
            COUISearchBar.this.L.setDuration(COUISearchBar.this.X0 == 0 ? 350L : COUISearchBar.this.getOuterButtonCount() == 1 ? 200L : 100L);
            COUISearchBar.this.L.setInterpolator(COUISearchBar.b1);
            COUISearchBar.this.L.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.oplus.aiunit.vision.uf2
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    COUISearchBar.b.g(this.i, valueAnimator);
                }
            });
            COUISearchBar.this.M = ValueAnimator.ofFloat(0.0f, 1.0f);
            COUISearchBar.this.M.setDuration(400L);
            COUISearchBar.this.M.setInterpolator(COUISearchBar.Z0);
            COUISearchBar.this.M.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.oplus.aiunit.vision.vf2
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    COUISearchBar.b.f(this.i, valueAnimator);
                }
            });
            COUISearchBar.this.Q = ValueAnimator.ofFloat(0.0f, 1.0f);
            COUISearchBar.this.Q.setDuration(400L);
            COUISearchBar.this.Q.setStartDelay(50L);
            COUISearchBar.this.Q.setInterpolator(COUISearchBar.b1);
            COUISearchBar.this.Q.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.oplus.aiunit.vision.wf2
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    COUISearchBar.b.c(this.i, valueAnimator);
                }
            });
            COUISearchBar.this.R = ValueAnimator.ofFloat(1.0f, 0.0f);
            COUISearchBar.this.R.setDuration(400L);
            COUISearchBar.this.R.setStartDelay(50L);
            COUISearchBar.this.R.setInterpolator(COUISearchBar.Z0);
            COUISearchBar.this.R.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.oplus.aiunit.vision.xf2
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    COUISearchBar.b.k(this.i, valueAnimator);
                }
            });
        }

        public final void w() {
            COUISearchBar.this.A = ValueAnimator.ofFloat(0.0f, 1.0f);
            COUISearchBar.this.A.setDuration(450L);
            COUISearchBar.this.A.setInterpolator(COUISearchBar.Z0);
            COUISearchBar.this.A.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.oplus.aiunit.vision.rf2
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    COUISearchBar.b.e(this.i, valueAnimator);
                }
            });
            COUISearchBar.this.B = ValueAnimator.ofFloat(0.0f, 1.0f);
            COUISearchBar.this.B.setDuration(450L);
            COUISearchBar.this.B.setInterpolator(COUISearchBar.a1);
            COUISearchBar.this.B.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.oplus.aiunit.vision.sf2
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    COUISearchBar.b.b(this.i, valueAnimator);
                }
            });
        }

        public final void x() {
            COUISearchBar.this.H = ValueAnimator.ofFloat(0.0f, 1.0f);
            COUISearchBar.this.H.setDuration(450L);
            COUISearchBar.this.H.setInterpolator(COUISearchBar.Z0);
            COUISearchBar.this.H.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.oplus.aiunit.vision.qf2
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    COUISearchBar.b.j(this.i, valueAnimator);
                }
            });
            COUISearchBar.this.I = ValueAnimator.ofFloat(0.0f, 1.0f);
            COUISearchBar.this.I.setDuration(450L);
            COUISearchBar.this.I.setInterpolator(COUISearchBar.Z0);
            COUISearchBar.this.I.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.oplus.aiunit.vision.tf2
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    COUISearchBar.b.d(this.i, valueAnimator);
                }
            });
        }

        public final void y() {
            COUISearchBar.this.z = new AnimatorSet();
            COUISearchBar.this.z.addListener(new a());
            COUISearchBar.this.z.playTogether(COUISearchBar.this.A, COUISearchBar.this.B, COUISearchBar.this.C, COUISearchBar.this.D, COUISearchBar.this.E, COUISearchBar.this.F);
        }

        public final void z() {
            COUISearchBar.this.G = new AnimatorSet();
            COUISearchBar.this.G.addListener(new C0182b());
            COUISearchBar.this.G.playTogether(COUISearchBar.this.H, COUISearchBar.this.I, COUISearchBar.this.L, COUISearchBar.this.M, COUISearchBar.this.Q, COUISearchBar.this.R);
        }
    }

    public static class c implements Animator.AnimatorListener {
        public c() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        public /* synthetic */ c(a aVar) {
            this();
        }
    }

    public interface d {
    }

    public interface e {
    }

    public interface f {
        void u0(int i, int i2);
    }

    public COUISearchBar(Context context) {
        this(context, null);
    }

    private void L0(Context context, AttributeSet attributeSet, int i, int i2) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUISearchBar, i, i2);
        int i3 = R$styleable.COUISearchBar_inputTextSize;
        if (typedArrayObtainStyledAttributes.hasValue(i3)) {
            int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(i3, 0);
            this.p.setTextSize(0, dimensionPixelSize);
            COUIHintAnimationLayout cOUIHintAnimationLayout = this.q;
            if (cOUIHintAnimationLayout != null) {
                cOUIHintAnimationLayout.setTextSize(dimensionPixelSize);
            }
        }
        int i4 = R$styleable.COUISearchBar_inputTextColor;
        if (typedArrayObtainStyledAttributes.hasValue(i4)) {
            this.p.setTextColor(typedArrayObtainStyledAttributes.getColorStateList(i4));
        }
        int i5 = R$styleable.COUISearchBar_normalHintColor;
        if (typedArrayObtainStyledAttributes.hasValue(i5)) {
            this.p.setHintTextColor(typedArrayObtainStyledAttributes.getColorStateList(i5));
        }
        int i6 = R$styleable.COUISearchBar_functionalButtonText;
        if (typedArrayObtainStyledAttributes.hasValue(i6) && o0()) {
            this.r.setText(typedArrayObtainStyledAttributes.getString(i6));
        }
        int i7 = R$styleable.COUISearchBar_functionalButtonTextColor;
        if (typedArrayObtainStyledAttributes.hasValue(i7) && o0()) {
            this.r.setTextColor(typedArrayObtainStyledAttributes.getColorStateList(i7));
        }
        int i8 = R$styleable.COUISearchBar_couiSearchIcon;
        Drawable drawable = typedArrayObtainStyledAttributes.hasValue(i8) ? typedArrayObtainStyledAttributes.getDrawable(i8) : ResourcesCompat.getDrawable(getContext().getResources(), R$drawable.coui_search_view_icon, getContext().getTheme());
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int i9 = this.T0;
        if (intrinsicWidth > i9) {
            drawable = g1(drawable, (int) (i9 * getResources().getDisplayMetrics().density), (int) (this.U0 * getResources().getDisplayMetrics().density));
        }
        if (this.s == null) {
            ImageView imageViewL0 = l0(drawable, false, false, 0);
            this.s = imageViewL0;
            imageViewL0.setId(R$id.animated_search_icon);
            this.s.setImportantForAccessibility(2);
        }
        i0(this.s, drawable, this.u0);
        int i10 = R$styleable.COUISearchBar_searchHint;
        if (typedArrayObtainStyledAttributes.hasValue(i10)) {
            this.p.setHint(typedArrayObtainStyledAttributes.getString(i10));
        }
        this.J0 = typedArrayObtainStyledAttributes.getResourceId(R$styleable.COUISearchBar_couiSearchClearSelector, R$drawable.ic_edit_text_delete_search_view);
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Z0(int i, int i2) {
        List<f> list = this.W;
        if (list != null) {
            for (f fVar : list) {
                if (fVar != null) {
                    fVar.u0(i, i2);
                }
            }
        }
    }

    public static /* synthetic */ void c(COUISearchBar cOUISearchBar, View view) {
        EditText editText = cOUISearchBar.p;
        if (editText != null) {
            editText.setText((CharSequence) null);
        }
    }

    private void d1() {
        yf4 yf4Var = new yf4(true, this.Q0, this.R0);
        if (this.p.getWindowInsetsController() != null) {
            this.p.getWindowInsetsController().controlWindowInsetsAnimation(WindowInsets.Type.ime(), this.Q0, this.R0, null, yf4Var);
        }
    }

    private float g0(float f2) {
        return Math.max(0.0f, Math.min(1.0f, f2 / 0.3f));
    }

    private b getAnimatorHelper() {
        if (this.M0 == null) {
            this.M0 = new b();
        }
        return this.M0;
    }

    private int getInternalPaddingEnd() {
        return this.m0 ? this.q0[this.e0] : getPaddingEnd();
    }

    private int getInternalPaddingStart() {
        return this.m0 ? this.q0[this.e0] : getPaddingStart();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getOuterButtonCount() {
        return (b1(this.w) ? 1 : 0) + (b1(this.x) ? 1 : 0);
    }

    private View getSearchEditOrAnimationLayout() {
        COUIHintAnimationLayout cOUIHintAnimationLayout = this.q;
        return cOUIHintAnimationLayout != null ? cOUIHintAnimationLayout : this.p;
    }

    private float h0(float f2) {
        return (f2 / 0.7f) - 0.42857146f;
    }

    private Bitmap k0(Drawable drawable) {
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(intrinsicWidth, intrinsicHeight, drawable.getOpacity() != -1 ? Bitmap.Config.ARGB_8888 : Bitmap.Config.RGB_565);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        drawable.setBounds(0, 0, intrinsicWidth, intrinsicHeight);
        drawable.draw(canvas);
        return bitmapCreateBitmap;
    }

    private void setMenuItem(MenuItem menuItem) {
        this.j0 = menuItem;
        if (menuItem == null || menuItem.getActionView() != this) {
            return;
        }
        this.j0.setActionView((View) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setOuterButtonVisibility(int i) {
        if (i == 0 || i == 4 || i == 8) {
            ImageView imageView = this.w;
            if (imageView != null) {
                imageView.setVisibility(i);
            }
            ImageView imageView2 = this.x;
            if (imageView2 != null) {
                imageView2.setVisibility(i);
            }
        }
    }

    private void setToolBarAlpha(float f2) {
        COUIToolbar cOUIToolbar = this.k0;
        if (cOUIToolbar != null) {
            int childCount = cOUIToolbar.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = this.k0.getChildAt(i);
                if (childAt != this) {
                    childAt.setAlpha(f2);
                }
            }
        }
    }

    private void setToolBarChildVisibility(int i) {
        COUIToolbar cOUIToolbar = this.k0;
        if (cOUIToolbar != null) {
            int childCount = cOUIToolbar.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = this.k0.getChildAt(i2);
                if (childAt != this) {
                    childAt.setVisibility(i);
                }
            }
        }
    }

    private boolean t0() {
        if (getContext() instanceof Activity) {
            return ((Activity) getContext()).isInMultiWindowMode();
        }
        return false;
    }

    public static /* synthetic */ d z(COUISearchBar cOUISearchBar) {
        cOUISearchBar.getClass();
        return null;
    }

    private boolean z0() {
        return ViewCompat.getLayoutDirection(this) == 1;
    }

    public final void A0() {
        int right;
        int iWidth;
        View view = this.l;
        view.layout(0, 0, view.getMeasuredWidth(), this.l.getMeasuredHeight());
        int iE0 = e0(0, getMeasuredHeight(), this.j.height());
        int iHeight = this.j.height() + iE0;
        if (z0()) {
            iWidth = b1(this.t) ? this.t.getLeft() : getMeasuredWidth() - (getInternalPaddingStart() - this.F0);
            right = iWidth - this.j.width();
        } else {
            right = b1(this.t) ? this.t.getRight() : getInternalPaddingStart() - this.F0;
            iWidth = this.j.width() + right;
        }
        this.j.set(right, iE0, iWidth, iHeight);
        f1();
    }

    public final void B0() {
        A0();
        K0();
        F0();
        int iH0 = H0();
        if (this.X0 == 1) {
            G0(E0(iH0));
        }
    }

    public final void C0() {
        if (this.X0 == 1) {
            I0();
        }
    }

    public final void D0() {
        int i = this.X0;
        if (i != 0) {
            if (i == 1) {
                J0();
            }
        } else {
            G0(z0() ? this.j.left - this.C0 : this.j.right + this.C0);
            if (getOuterButtonCount() == 1) {
                J0();
            }
        }
    }

    public final int E0(int i) {
        int iWidth;
        int i2;
        Rect rect = this.j;
        int iE0 = e0(rect.top, rect.height(), this.k.height());
        int iHeight = this.k.height() + iE0;
        if (z0()) {
            int iWidth2 = i - this.k.width();
            i2 = i - this.s0;
            iWidth = i;
            i = iWidth2;
        } else {
            iWidth = this.k.width() + i;
            i2 = this.s0 + i;
        }
        int iWidth3 = i2 + this.k.width();
        this.k.set(i, iE0, iWidth, iHeight);
        this.i.h(this.k);
        return iWidth3;
    }

    public final void F0() {
        Rect rect = this.j;
        int iE0 = e0(rect.top, rect.height(), getSearchEditOrAnimationLayout().getMeasuredHeight());
        if (z0()) {
            int left = b1(this.s) ? this.s.getLeft() : this.j.right;
            getSearchEditOrAnimationLayout().layout(left - getSearchEditOrAnimationLayout().getMeasuredWidth(), iE0, left, getSearchEditOrAnimationLayout().getMeasuredHeight() + iE0);
        } else {
            int right = b1(this.s) ? this.s.getRight() : this.j.left;
            getSearchEditOrAnimationLayout().layout(right, iE0, getSearchEditOrAnimationLayout().getMeasuredWidth() + right, getSearchEditOrAnimationLayout().getMeasuredHeight() + iE0);
        }
    }

    public final void G0(int i) {
        if (b1(this.r)) {
            Rect rect = this.j;
            int iE0 = e0(rect.top, rect.height(), this.r.getMeasuredHeight());
            if (z0()) {
                TextView textView = this.r;
                textView.layout(i - textView.getMeasuredWidth(), iE0, i, this.r.getMeasuredHeight() + iE0);
            } else {
                TextView textView2 = this.r;
                textView2.layout(i, iE0, textView2.getMeasuredWidth() + i, this.r.getMeasuredHeight() + iE0);
            }
        }
    }

    public final int H0() {
        if (z0()) {
            int left = getSearchEditOrAnimationLayout().getLeft() - this.f89r0;
            if (b1(this.y)) {
                Rect rect = this.j;
                int iE0 = e0(rect.top, rect.height(), this.y.getMeasuredHeight());
                ImageView imageView = this.y;
                imageView.layout(left - imageView.getMeasuredWidth(), iE0, left, this.y.getMeasuredHeight() + iE0);
                left -= this.y.getMeasuredWidth();
            }
            if (b1(this.u)) {
                Rect rect2 = this.j;
                int iE02 = e0(rect2.top, rect2.height(), this.u.getMeasuredHeight());
                ImageView imageView2 = this.u;
                imageView2.layout(left - imageView2.getMeasuredWidth(), iE02, left, this.u.getMeasuredHeight() + iE02);
                left -= this.u.getMeasuredWidth();
            }
            if (b1(this.v)) {
                Rect rect3 = this.j;
                int iE03 = e0(rect3.top, rect3.height(), this.v.getMeasuredHeight());
                ImageView imageView3 = this.v;
                imageView3.layout(left - imageView3.getMeasuredWidth(), iE03, left, this.v.getMeasuredHeight() + iE03);
                left -= this.v.getMeasuredWidth();
            }
            return left != getSearchEditOrAnimationLayout().getLeft() ? left - this.s0 : left;
        }
        int right = getSearchEditOrAnimationLayout().getRight() + this.f89r0;
        if (b1(this.y)) {
            Rect rect4 = this.j;
            int iE04 = e0(rect4.top, rect4.height(), this.y.getMeasuredHeight());
            ImageView imageView4 = this.y;
            imageView4.layout(right, iE04, imageView4.getMeasuredWidth() + right, this.y.getMeasuredHeight() + iE04);
            right += this.y.getMeasuredWidth();
        }
        if (b1(this.u)) {
            Rect rect5 = this.j;
            int iE05 = e0(rect5.top, rect5.height(), this.u.getMeasuredHeight());
            ImageView imageView5 = this.u;
            imageView5.layout(right, iE05, imageView5.getMeasuredWidth() + right, this.u.getMeasuredHeight() + iE05);
            right += this.u.getMeasuredWidth();
        }
        if (b1(this.v)) {
            Rect rect6 = this.j;
            int iE06 = e0(rect6.top, rect6.height(), this.v.getMeasuredHeight());
            ImageView imageView6 = this.v;
            imageView6.layout(right, iE06, imageView6.getMeasuredWidth() + right, this.v.getMeasuredHeight() + iE06);
            right += this.v.getMeasuredWidth();
        }
        return right != getSearchEditOrAnimationLayout().getRight() ? right + this.s0 : right;
    }

    public final void I0() {
        if (b1(this.t)) {
            int iE0 = e0(0, getMeasuredHeight(), this.t.getMeasuredHeight());
            if (z0()) {
                int measuredWidth = getMeasuredWidth() - this.o0[this.e0];
                ImageView imageView = this.t;
                imageView.layout(measuredWidth - imageView.getMeasuredWidth(), iE0, measuredWidth, this.t.getMeasuredHeight() + iE0);
            } else {
                int i = this.o0[this.e0];
                ImageView imageView2 = this.t;
                imageView2.layout(i, iE0, imageView2.getMeasuredWidth() + i, this.t.getMeasuredHeight() + iE0);
            }
        }
    }

    public final void J0() {
        if (z0()) {
            int measuredWidth = this.j.left - this.A0;
            if (b1(this.w)) {
                int iE0 = e0(0, getMeasuredHeight(), this.w.getMeasuredHeight());
                ImageView imageView = this.w;
                imageView.layout(measuredWidth - imageView.getMeasuredWidth(), iE0, measuredWidth, this.w.getMeasuredHeight() + iE0);
                measuredWidth -= this.w.getMeasuredWidth();
            }
            if (b1(this.x)) {
                int iE02 = e0(0, getMeasuredHeight(), this.x.getMeasuredHeight());
                ImageView imageView2 = this.x;
                imageView2.layout(measuredWidth - imageView2.getMeasuredWidth(), iE02, measuredWidth, this.x.getMeasuredHeight() + iE02);
                return;
            }
            return;
        }
        int measuredWidth2 = this.j.right + this.A0;
        if (b1(this.w)) {
            int iE03 = e0(0, getMeasuredHeight(), this.w.getMeasuredHeight());
            ImageView imageView3 = this.w;
            imageView3.layout(measuredWidth2, iE03, imageView3.getMeasuredWidth() + measuredWidth2, this.w.getMeasuredHeight() + iE03);
            measuredWidth2 += this.w.getMeasuredWidth();
        }
        if (b1(this.x)) {
            int iE04 = e0(0, getMeasuredHeight(), this.x.getMeasuredHeight());
            ImageView imageView4 = this.x;
            imageView4.layout(measuredWidth2, iE04, imageView4.getMeasuredWidth() + measuredWidth2, this.x.getMeasuredHeight() + iE04);
        }
    }

    public final void K0() {
        if (b1(this.s)) {
            Rect rect = this.j;
            int iE0 = e0(rect.top, rect.height(), this.s.getMeasuredHeight());
            if (z0()) {
                int i = this.j.right - this.v0;
                ImageView imageView = this.s;
                imageView.layout(i - imageView.getMeasuredWidth(), iE0, i, this.s.getMeasuredHeight() + iE0);
            } else {
                int i2 = this.j.left + this.v0;
                ImageView imageView2 = this.s;
                imageView2.layout(i2, iE0, imageView2.getMeasuredWidth() + i2, this.s.getMeasuredHeight() + iE0);
            }
        }
    }

    public final void M0(Context context, AttributeSet attributeSet, int i, int i2) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUISearchBar, i, i2);
        this.Y0 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUISearchBar_couiHideFunctionalButton, false);
        typedArrayObtainStyledAttributes.recycle();
    }

    public final int N0(int i) {
        Q0();
        Y0(this.l, View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
        int i2 = this.X0;
        if (i2 != 0) {
            if (i2 == 1) {
                W0(this.j, i, (int) Float.max(this.D0, this.t0 * this.d0));
            }
            return i;
        }
        int measuredWidth = (int) (((getMeasuredWidth() - getInternalPaddingStart()) - (!o0() ? getInternalPaddingEnd() : (this.r.getMeasuredWidth() + this.C0) + this.n0[this.e0])) + ((i - r1) * (1.0f - this.L0)));
        W0(this.j, (this.F0 * 2) + measuredWidth, (int) Float.max(this.D0, this.t0 * this.d0));
        return measuredWidth;
    }

    public final int O0(int i) {
        if (this.X0 != 1) {
            return i;
        }
        W0(this.k, this.w0, this.x0);
        return (i - this.s0) - this.w0;
    }

    public final void P0(int i) {
        Y0(getSearchEditOrAnimationLayout(), View.MeasureSpec.makeMeasureSpec(i, 1073741824), View.MeasureSpec.makeMeasureSpec(this.t0, Integer.MIN_VALUE));
    }

    public final void Q0() {
        if (b1(this.r)) {
            Y0(this.r, View.MeasureSpec.makeMeasureSpec(this.B0, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), Integer.MIN_VALUE));
        }
    }

    public final int R0(int i) {
        int iY0 = b1(this.u) ? i - Y0(this.u, View.MeasureSpec.makeMeasureSpec(this.u0, 1073741824), View.MeasureSpec.makeMeasureSpec(this.u0, 1073741824)) : i;
        if (b1(this.v)) {
            iY0 -= Y0(this.v, View.MeasureSpec.makeMeasureSpec(this.u0, 1073741824), View.MeasureSpec.makeMeasureSpec(this.u0, 1073741824));
        }
        if (b1(this.y)) {
            iY0 -= Y0(this.y, View.MeasureSpec.makeMeasureSpec(this.u0, 1073741824), View.MeasureSpec.makeMeasureSpec(this.u0, 1073741824));
        }
        return iY0 != i ? iY0 - this.s0 : iY0;
    }

    public final void S0(int i) {
        int iX0 = X0(i);
        int i2 = this.X0;
        if (i2 == 0) {
            iX0 = R0(iX0);
        } else if (i2 == 1) {
            if (b1(this.r)) {
                iX0 = O0(iX0 - (this.r.getMeasuredWidth() + this.s0));
            }
            iX0 = R0(iX0);
        }
        P0(iX0 - this.f89r0);
    }

    public final int T0(int i) {
        if (!b1(this.t) || this.X0 != 1) {
            return i;
        }
        int iY0 = i - Y0(this.t, View.MeasureSpec.makeMeasureSpec(this.z0, 1073741824), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
        return (iY0 == i || !this.m0) ? iY0 : (iY0 + getInternalPaddingStart()) - this.o0[this.e0];
    }

    public final int U0(int i) {
        if (this.X0 != 1 && getOuterButtonCount() != 1) {
            return i;
        }
        int iY0 = b1(this.w) ? i - Y0(this.w, View.MeasureSpec.makeMeasureSpec(this.y0, 1073741824), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824)) : i;
        if (b1(this.x)) {
            iY0 -= Y0(this.x, View.MeasureSpec.makeMeasureSpec(this.y0, 1073741824), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
        }
        if (iY0 == i) {
            return iY0;
        }
        if (this.m0) {
            iY0 = (iY0 + getInternalPaddingEnd()) - this.p0[this.e0];
        }
        return iY0 - this.A0;
    }

    public final int V0() {
        return U0(T0((getMeasuredWidth() - getInternalPaddingStart()) - getInternalPaddingEnd()));
    }

    public final void W0(Rect rect, int i, int i2) {
        if (rect != null) {
            rect.set(0, 0, i, i2);
        }
    }

    public final int X0(int i) {
        if (!b1(this.s)) {
            return i;
        }
        int iY0 = i - Y0(this.s, View.MeasureSpec.makeMeasureSpec(this.u0, 1073741824), View.MeasureSpec.makeMeasureSpec(this.u0, 1073741824));
        return iY0 != i ? iY0 - this.v0 : iY0;
    }

    public final int Y0(View view, int i, int i2) {
        view.measure(i, i2);
        return view.getMeasuredWidth();
    }

    @Override // com.coui.appcompat.searchview.ImeInsetsAnimationCallback.a
    public void a() {
        if (this.p.getRootWindowInsets() == null || !this.p.getRootWindowInsets().isVisible(WindowInsets.Type.ime())) {
            return;
        }
        getAnimatorHelper().B();
        this.z.start();
    }

    public void a1(boolean z) {
        if (this.p != null) {
            InputMethodManager inputMethodManager = (InputMethodManager) getContext().getSystemService("input_method");
            sd2.a("COUISearchBar", "openSoftInput: " + z);
            if (!z) {
                this.p.clearFocus();
                if (inputMethodManager == null || !inputMethodManager.isActive()) {
                    return;
                }
                inputMethodManager.hideSoftInputFromWindow(this.p.getWindowToken(), 0);
                return;
            }
            this.p.requestFocus();
            if (inputMethodManager != null) {
                if (this.P0 && this.Q0 != 0 && !t0()) {
                    d1();
                    return;
                }
                if (Build.VERSION.SDK_INT < 30) {
                    inputMethodManager.showSoftInput(this.p, 0);
                    return;
                }
                WindowInsetsController windowInsetsController = this.p.getWindowInsetsController();
                if (windowInsetsController != null) {
                    windowInsetsController.show(WindowInsets.Type.ime());
                }
            }
        }
    }

    public void addOnStateChangeListener(f fVar) {
        if (this.W == null) {
            this.W = new ArrayList();
        }
        this.W.add(fVar);
    }

    public final boolean b1(View view) {
        if (view == null) {
            return false;
        }
        return view instanceof ImageView ? (((ImageView) view).getDrawable() == null || view.getVisibility() == 8) ? false : true : view.getVisibility() != 8;
    }

    public final void c1(View view, boolean z) {
        if (view != null) {
            view.setVisibility(z ? 0 : 8);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        float f2 = this.K0;
        if (f2 >= 1.0f || f2 < 0.75f) {
            super.dispatchDraw(canvas);
            return;
        }
        canvas.save();
        canvas.clipRect(0, this.j.top, getWidth(), this.j.bottom);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchHoverEvent(MotionEvent motionEvent) {
        if (isEnabled() && (motionEvent.getActionMasked() == 9 || motionEvent.getActionMasked() == 7)) {
            this.m.e(u0(motionEvent.getX(), motionEvent.getY()));
        }
        if (motionEvent.getActionMasked() == 10) {
            this.m.e(false);
        }
        return super.dispatchHoverEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (!isEnabled()) {
            return super.dispatchTouchEvent(motionEvent);
        }
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action == 1 || action == 3) {
                if (u0(motionEvent.getX(), motionEvent.getY()) || this.l0) {
                    this.l0 = false;
                    this.m.h(false);
                }
            } else if (!u0(motionEvent.getX(), motionEvent.getY()) && this.l0) {
                this.l0 = false;
                this.m.h(false);
            }
        } else {
            if (motionEvent.getY() < this.j.top || motionEvent.getY() > this.j.bottom) {
                return false;
            }
            if (u0(motionEvent.getX(), motionEvent.getY()) && !w0(motionEvent.getX(), motionEvent.getY()) && !v0(motionEvent.getX(), motionEvent.getY())) {
                this.l0 = true;
                this.m.h(true);
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public final int e0(int i, int i2, int i3) {
        return i + ((i2 - i3) / 2);
    }

    public final void e1(int i) {
        if (i == 1) {
            this.p.setImportantForAccessibility(1);
        } else if (i == 0) {
            this.p.setImportantForAccessibility(2);
        }
    }

    public void f0(int i) {
        if (this.S0.get() == i) {
            sd2.a("COUISearchBar", "changeStateImmediately: same state , return. targetState = " + i);
            return;
        }
        e1(i);
        if (this.S0.get() == 1) {
            getAnimatorHelper().A(0);
        } else if (this.S0.get() == 0) {
            getAnimatorHelper().A(1);
        }
    }

    public final void f1() {
        this.i.d(this.j);
    }

    public final Drawable g1(Drawable drawable, int i, int i2) {
        return new BitmapDrawable(Bitmap.createScaledBitmap(k0(drawable), i, i2, true));
    }

    public TextView getFunctionalButton() {
        return this.r;
    }

    public COUIHintAnimationLayout getHintAnimationLayout() {
        if (this.q == null) {
            this.q = new COUIHintAnimationLayout(getContext());
            removeView(this.p);
            this.q.setSearchEditText(this.p);
            addView(this.q);
        }
        return this.q;
    }

    @Nullable
    public View getInnerPrimaryButton() {
        return this.u;
    }

    @Nullable
    public View getInnerSecondaryButton() {
        return this.v;
    }

    public boolean getInputMethodAnimationEnabled() {
        return this.O0;
    }

    @Nullable
    public View getNavigationView() {
        return this.t;
    }

    @Nullable
    public View getOuterPrimaryButton() {
        return this.w;
    }

    @Nullable
    public View getOuterSecondaryButton() {
        return this.x;
    }

    public View getQuickDeleteButton() {
        return this.y;
    }

    public EditText getSearchEditText() {
        return this.p;
    }

    public int getSearchState() {
        return this.S0.get();
    }

    public float getSearchViewAnimateHeightPercent() {
        return this.K0;
    }

    public final void i0(ImageView imageView, Drawable drawable, int i) {
        if (imageView != null) {
            imageView.setImageDrawable(drawable);
            imageView.setClickable(true);
            if (drawable != null) {
                int intrinsicWidth = (i - drawable.getIntrinsicWidth()) / 2;
                imageView.setPadding(intrinsicWidth, 0, intrinsicWidth, 0);
            }
        }
    }

    public final void j0() {
        if (COUIResponsiveUtils.isSmallScreen(getContext(), getMeasuredWidth())) {
            this.e0 = 0;
        } else if (COUIResponsiveUtils.isMediumScreen(getContext(), getMeasuredWidth(), uxn.j(getContext()))) {
            this.e0 = 1;
        } else if (COUIResponsiveUtils.isLargeScreen(getContext(), getMeasuredWidth(), uxn.j(getContext()))) {
            this.e0 = 2;
        }
    }

    public final ImageView l0(Drawable drawable, boolean z, boolean z2, int i) {
        if (drawable == null) {
            return null;
        }
        ImageView imageView = new ImageView(getContext());
        if (!z2) {
            imageView.setClickable(false);
            imageView.setFocusable(false);
        }
        if (z && z2) {
            gf2.a(imageView, i);
        }
        addView(imageView);
        return imageView;
    }

    public final void m0() throws Resources.NotFoundException {
        if (this.t == null) {
            ImageView imageView = new ImageView(getContext());
            this.t = imageView;
            gf2.a(imageView, wd2.s(getContext(), 0));
            int dimensionPixelOffset = getContext().getResources().getDimensionPixelOffset(R$dimen.coui_action_bar_navigation_padding_start_material);
            this.t.setPadding(dimensionPixelOffset, 0, dimensionPixelOffset, 0);
            addView(this.t);
        }
    }

    public final void n0() {
        Drawable drawable;
        if (this.y == null && (drawable = ResourcesCompat.getDrawable(getResources(), this.J0, getContext().getTheme())) != null) {
            ImageView imageViewL0 = l0(drawable, true, true, this.u0 / 2);
            this.y = imageViewL0;
            imageViewL0.setContentDescription(getResources().getString(R$string.coui_search_clear_button_description));
            i0(this.y, drawable, this.u0);
            c1(this.y, false);
            this.y.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.of2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    COUISearchBar.c(this.i, view);
                }
            });
        }
    }

    public final boolean o0() {
        return !this.Y0;
    }

    @Override // android.view.CollapsibleActionView
    public void onActionViewCollapsed() {
    }

    @Override // android.view.CollapsibleActionView
    public void onActionViewExpanded() {
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (this.p.getImportantForAccessibility() == 1) {
            return;
        }
        String str = "";
        if (!TextUtils.isEmpty(this.V0)) {
            str = "" + this.V0;
        }
        COUIHintAnimationLayout cOUIHintAnimationLayout = this.q;
        if (cOUIHintAnimationLayout != null && cOUIHintAnimationLayout.getCurrentHintTextView() != null) {
            str = str + Consistents.CONTACT_DOS + this.W0 + ((Object) this.q.getCurrentHintTextView().getText());
        }
        accessibilityNodeInfo.setContentDescription(str);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (w0(motionEvent.getX(), motionEvent.getY()) || x0(motionEvent.getX(), motionEvent.getY())) {
            return false;
        }
        if (this.S0.get() == 0) {
            return true;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        C0();
        B0();
        D0();
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
        j0();
        S0(N0(V0()));
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof COUISavedState) {
            setSearchViewAnimateHeightPercent(((COUISavedState) parcelable).mCollapsingHeightPercent);
        }
        super.onRestoreInstanceState(parcelable);
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        COUISavedState cOUISavedState = new COUISavedState(super.onSaveInstanceState());
        cOUISavedState.mCollapsingHeightPercent = this.K0;
        return cOUISavedState;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 1 && !u0(motionEvent.getX(), motionEvent.getY())) {
            MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
            motionEventObtain.setAction(3);
            super.onTouchEvent(motionEventObtain);
            motionEventObtain.recycle();
        }
        super.onTouchEvent(motionEvent);
        return true;
    }

    public final void p0(Context context, AttributeSet attributeSet, int i, int i2) throws Resources.NotFoundException {
        if (Build.VERSION.SDK_INT >= 30) {
            this.P0 = true;
        }
        q0();
        r0();
        M0(context, attributeSet, i, i2);
        s0();
        this.N0 = attributeSet;
        if (attributeSet != null) {
            this.I0 = attributeSet.getStyleAttribute();
        }
        if (this.I0 == 0) {
            this.I0 = i;
        }
        setWillNotDraw(false);
        setClipChildren(false);
        setClipToPadding(false);
        this.D0 = context.getResources().getDimensionPixelSize(R$dimen.coui_search_view_collapsed_min_height);
        this.G0 = context.getResources().getColor(R$color.coui_color_divider);
        this.E0 = context.getResources().getDimensionPixelOffset(R$dimen.coui_search_bar_height);
        this.f89r0 = context.getResources().getDimensionPixelOffset(R$dimen.coui_search_bar_edittext_end_gap);
        this.s0 = context.getResources().getDimensionPixelOffset(R$dimen.coui_search_bar_non_instant_search_inner_gap);
        this.t0 = context.getResources().getDimensionPixelOffset(R$dimen.coui_search_bar_normal_background_height);
        this.u0 = context.getResources().getDimensionPixelOffset(R$dimen.coui_search_bar_inner_search_icon_size);
        this.v0 = context.getResources().getDimensionPixelOffset(R$dimen.coui_search_bar_inner_search_icon_start_gap);
        this.w0 = context.getResources().getDimensionPixelOffset(R$dimen.coui_search_bar_functional_button_divider_width);
        this.x0 = context.getResources().getDimensionPixelOffset(R$dimen.coui_search_bar_functional_button_divider_height);
        this.y0 = context.getResources().getDimensionPixelOffset(R$dimen.coui_search_bar_outer_button_width);
        this.z0 = context.getResources().getDimensionPixelOffset(R$dimen.coui_search_bar_navigation_button_width);
        this.A0 = context.getResources().getDimensionPixelOffset(R$dimen.coui_search_bar_outer_button_gap_between_background);
        this.B0 = context.getResources().getDimensionPixelOffset(R$dimen.coui_search_bar_functional_button_max_width);
        this.C0 = context.getResources().getDimensionPixelOffset(R$dimen.coui_search_bar_functional_button_start_gap);
        this.H0 = context.getResources().getDimensionPixelOffset(R$dimen.coui_search_bar_functional_button_offset_distance);
        Resources resources = context.getResources();
        int i3 = R$dimen.coui_search_view_icon_size;
        this.T0 = resources.getDimensionPixelSize(i3);
        this.U0 = context.getResources().getDimensionPixelSize(i3);
        this.n0 = new int[]{context.getResources().getDimensionPixelOffset(R$dimen.coui_search_bar_functional_button_end_gap_compat), context.getResources().getDimensionPixelOffset(R$dimen.coui_search_bar_functional_button_end_gap_medium), context.getResources().getDimensionPixelOffset(R$dimen.coui_search_bar_functional_button_end_gap_expanded)};
        this.o0 = new int[]{context.getResources().getDimensionPixelOffset(R$dimen.coui_search_bar_navigation_button_start_gap_compat), context.getResources().getDimensionPixelOffset(R$dimen.coui_search_bar_navigation_button_start_gap_medium), context.getResources().getDimensionPixelOffset(R$dimen.coui_search_bar_navigation_button_start_gap_expanded)};
        this.p0 = new int[]{context.getResources().getDimensionPixelOffset(R$dimen.coui_search_bar_outer_button_end_gap_compat), context.getResources().getDimensionPixelOffset(R$dimen.coui_search_bar_outer_button_end_gap_medium), context.getResources().getDimensionPixelOffset(R$dimen.coui_search_bar_outer_button_end_gap_expanded)};
        this.q0 = new int[]{context.getResources().getDimensionPixelOffset(R$dimen.coui_search_bar_responsive_horizontal_padding_compat), context.getResources().getDimensionPixelOffset(R$dimen.coui_search_bar_responsive_horizontal_padding_medium), context.getResources().getDimensionPixelOffset(R$dimen.coui_search_bar_responsive_horizontal_padding_expanded)};
        L0(context, attributeSet, i, i2);
        this.f0 = ResourcesCompat.getColor(getContext().getResources(), com.support.toolbar.R$color.coui_search_view_selector_color_normal, getContext().getTheme());
        this.g0 = ResourcesCompat.getColor(getContext().getResources(), com.support.toolbar.R$color.coui_search_view_selector_color_pressed, getContext().getTheme());
        this.i.e(zb2.a(getContext(), R$attr.couiColorDivider));
        this.i.f(this.f0);
        this.V0 = getResources().getString(R$string.coui_search_edit_box_description);
        this.W0 = getResources().getString(R$string.support_abc_searchview_description_search);
    }

    public final void q0() {
        View view = new View(getContext());
        this.l = view;
        cc2.c(view, false);
        vd2 vd2Var = new vd2(getContext(), 0);
        this.n = vd2Var;
        vd2Var.C(this.i.b());
        dh2 dh2Var = new dh2(getContext());
        this.o = dh2Var;
        dh2Var.v(this.i.b());
        yg2 yg2Var = new yg2(new Drawable[]{this.i, this.n, this.o});
        this.m = yg2Var;
        this.l.setBackground(yg2Var);
        addView(this.l, new ViewGroup.LayoutParams(-1, -1));
        setDefaultFocusHighlightEnabled(false);
        setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.oplus.aiunit.vision.pf2
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view2, boolean z) {
                this.i.m.d(z);
            }
        });
    }

    public final void r0() {
        EditText editText = new EditText(new ContextThemeWrapper(getContext(), R$style.Widget_COUI_EditText_SearchViewStyle), null);
        this.p = editText;
        editText.setVerticalScrollBarEnabled(false);
        this.p.setMaxLines(1);
        this.p.setInputType(1);
        this.p.setEllipsize(TextUtils.TruncateAt.END);
        this.p.setImeOptions(3);
        this.p.setId(R$id.search_src_text);
        this.p.setImportantForAccessibility(2);
        this.p.setImportantForAutofill(2);
        this.p.addTextChangedListener(new a());
        addView(this.p);
    }

    public void removeOnStateChangeListener(f fVar) {
        List<f> list = this.W;
        if (list == null) {
            return;
        }
        list.remove(fVar);
    }

    public final void s0() throws Resources.NotFoundException {
        if (this.Y0) {
            sd2.d("COUISearchBar", "mHideFunctionalButton is true");
            return;
        }
        TextView textView = new TextView(getContext());
        this.r = textView;
        textView.setMaxLines(1);
        this.r.setEllipsize(TextUtils.TruncateAt.END);
        this.r.setTextAppearance(getContext(), com.support.appcompat.R$style.couiTextAppearanceButton);
        this.r.setText(R$string.coui_search_view_cancel);
        this.r.setTextColor(ResourcesCompat.getColor(getResources(), com.support.toolbar.R$color.coui_searchview_cancel_button_color, getContext().getTheme()));
        this.r.setClickable(true);
        this.r.setFocusable(true);
        this.r.setAlpha(0.0f);
        this.r.setVisibility(8);
        this.r.setTextSize(0, ua2.g(this.r.getTextSize(), getContext().getResources().getConfiguration().fontScale, 2));
        ih2.b(this.r);
        addView(this.r);
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        if (o0()) {
            this.r.setEnabled(z);
        }
        this.l.setEnabled(z);
        ImageView imageView = this.s;
        if (imageView != null) {
            imageView.setEnabled(z);
        }
        ImageView imageView2 = this.t;
        if (imageView2 != null) {
            imageView2.setEnabled(z);
        }
        ImageView imageView3 = this.y;
        if (imageView3 != null) {
            imageView3.setEnabled(z);
        }
        ImageView imageView4 = this.u;
        if (imageView4 != null) {
            imageView4.setEnabled(z);
        }
        ImageView imageView5 = this.v;
        if (imageView5 != null) {
            imageView5.setEnabled(z);
        }
        ImageView imageView6 = this.w;
        if (imageView6 != null) {
            imageView6.setEnabled(z);
        }
        ImageView imageView7 = this.x;
        if (imageView7 != null) {
            imageView7.setEnabled(z);
        }
    }

    public void setExtraActivateMarginTop(int i) {
        getAnimatorHelper().d = i;
    }

    public void setFunctionalButtonText(String str) {
        if (o0()) {
            this.r.setText(str);
        }
    }

    public void setHideFunctionalButton(boolean z) throws Resources.NotFoundException {
        if (this.Y0 != z) {
            this.Y0 = z;
            if (z) {
                this.r.setVisibility(8);
            } else {
                if (this.r == null) {
                    s0();
                }
                this.r.setVisibility(0);
            }
            requestLayout();
        }
    }

    public void setInnerPrimaryButton(Drawable drawable) {
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int i = this.T0;
        if (intrinsicWidth > i) {
            drawable = g1(drawable, (int) (i * getResources().getDisplayMetrics().density), (int) (this.U0 * getResources().getDisplayMetrics().density));
        }
        if (this.u == null) {
            this.u = l0(drawable, true, true, this.u0 / 2);
        }
        ImageView imageView = this.u;
        if (imageView != null) {
            i0(imageView, drawable, this.u0);
        }
    }

    public void setInnerSecondaryButton(Drawable drawable) {
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int i = this.T0;
        if (intrinsicWidth > i) {
            drawable = g1(drawable, (int) (i * getResources().getDisplayMetrics().density), (int) (this.U0 * getResources().getDisplayMetrics().density));
        }
        if (this.v == null) {
            this.v = l0(drawable, true, true, this.u0 / 2);
        }
        ImageView imageView = this.v;
        if (imageView != null) {
            i0(imageView, drawable, this.u0);
        }
    }

    public void setInputMethodAnimationEnabled(boolean z) {
        this.O0 = z;
    }

    public void setNavigationViewDrawable(Drawable drawable) throws Resources.NotFoundException {
        m0();
        this.t.setImageDrawable(drawable);
        this.t.setClickable(true);
    }

    public void setOnAnimationListener(d dVar) {
    }

    public void setOnSearchBarBackgroundBoundsChangedListener(e eVar) {
    }

    public void setOuterPrimaryButton(Drawable drawable) {
        if (drawable == null) {
            ImageView imageView = this.w;
            if (imageView != null) {
                removeView(imageView);
                this.w = null;
                return;
            }
            return;
        }
        if (this.w == null) {
            this.w = l0(drawable, true, true, this.y0 / 2);
        }
        ImageView imageView2 = this.w;
        if (imageView2 != null) {
            i0(imageView2, drawable, this.y0);
        }
    }

    public void setOuterSecondaryButton(Drawable drawable) {
        if (drawable == null) {
            ImageView imageView = this.x;
            if (imageView != null) {
                removeView(imageView);
                this.x = null;
                return;
            }
            return;
        }
        if (this.x == null) {
            this.x = l0(drawable, true, true, this.y0 / 2);
        }
        ImageView imageView2 = this.x;
        if (imageView2 != null) {
            i0(imageView2, drawable, this.y0);
        }
    }

    public void setSearchAnimateType(int i) {
        if (this.S0.get() != 1) {
            this.X0 = i;
            requestLayout();
            return;
        }
        sd2.a("COUISearchBar", "setSearchAnimateType to " + d1[i] + " is not allowed in STATE_EDIT");
    }

    public void setSearchBackgroundColor(ColorStateList colorStateList) {
        if (colorStateList != null) {
            int i = this.f0;
            int defaultColor = colorStateList.getDefaultColor();
            this.f0 = defaultColor;
            this.g0 = colorStateList.getColorForState(new int[]{R.attr.state_pressed}, defaultColor);
            if (this.i.a() == i) {
                this.i.f(this.f0);
            }
            invalidate();
        }
    }

    public void setSearchViewAnimateHeightPercent(@FloatRange(from = AudioStats.AUDIO_AMPLITUDE_NONE, to = 1.0d) float f2) {
        this.K0 = f2;
        this.d0 = h0(f2);
        this.F0 = (int) (getInternalPaddingEnd() * (1.0f - g0(f2)));
        setTranslationY(Math.max(0.0f, ((this.E0 / 2.0f) * (1.0f - f2)) - 1.0f));
        float f3 = (f2 - 0.75f) * 4.0f;
        ImageView imageView = this.s;
        if (imageView != null) {
            imageView.setAlpha(f3);
        }
        ImageView imageView2 = this.u;
        if (imageView2 != null) {
            imageView2.setAlpha(f3);
        }
        ImageView imageView3 = this.v;
        if (imageView3 != null) {
            imageView3.setAlpha(f3);
        }
        ImageView imageView4 = this.w;
        if (imageView4 != null) {
            imageView4.setAlpha(f3);
        }
        ImageView imageView5 = this.x;
        if (imageView5 != null) {
            imageView5.setAlpha(f3);
        }
        this.i.f(((Integer) c1.evaluate(g0(f2), Integer.valueOf(this.G0), Integer.valueOf(this.f0))).intValue());
        COUIHintAnimationLayout cOUIHintAnimationLayout = this.q;
        if (cOUIHintAnimationLayout != null) {
            cOUIHintAnimationLayout.setAlpha(f3);
        } else {
            this.p.setAlpha(f3);
        }
        COUIHintAnimationLayout cOUIHintAnimationLayout2 = this.q;
        if (cOUIHintAnimationLayout2 != null) {
            if (f2 < 1.0f) {
                cOUIHintAnimationLayout2.v();
            } else {
                cOUIHintAnimationLayout2.x();
            }
        }
        if (!isInLayout()) {
            requestLayout();
            return;
        }
        j0();
        S0(N0(V0()));
        C0();
        B0();
        D0();
    }

    public void setSearchViewIcon(Drawable drawable) {
        i0(this.s, drawable, this.u0);
    }

    public void setUseResponsivePadding(boolean z) {
        this.m0 = z;
        requestLayout();
    }

    public final boolean u0(float f2, float f3) {
        return this.j.contains((int) f2, (int) f3);
    }

    public final boolean v0(float f2, float f3) {
        return y0(this.r, f2, f3);
    }

    public final boolean w0(float f2, float f3) {
        return y0(this.u, f2, f3) || y0(this.v, f2, f3) || y0(this.y, f2, f3);
    }

    public final boolean x0(float f2, float f3) {
        return y0(this.w, f2, f3) || y0(this.x, f2, f3) || y0(this.t, f2, f3);
    }

    public final boolean y0(View view, float f2, float f3) {
        return view != null && view.getVisibility() != 8 && f2 >= ((float) view.getLeft()) && f2 <= ((float) view.getRight()) && f3 >= ((float) view.getTop()) && f3 <= ((float) view.getBottom());
    }

    public COUISearchBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.support.toolbar.R$attr.couiSearchBarStyle);
    }

    public COUISearchBar(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, zb2.j(context) ? R$style.Widget_COUI_COUISearchBar_Dark : R$style.Widget_COUI_COUISearchBar);
    }

    public COUISearchBar(Context context, AttributeSet attributeSet, int i, int i2) throws Resources.NotFoundException {
        super(context, attributeSet, i, i2);
        this.i = new cg2();
        this.j = new Rect();
        this.k = new Rect();
        this.d0 = 1.0f;
        this.e0 = 0;
        this.h0 = 0;
        this.i0 = 48;
        this.l0 = false;
        this.m0 = true;
        this.H0 = 0;
        this.I0 = 0;
        this.J0 = -1;
        this.K0 = 1.0f;
        this.L0 = 0.0f;
        this.N0 = null;
        this.O0 = true;
        this.Q0 = 0;
        this.R0 = null;
        this.S0 = new AtomicInteger(0);
        this.X0 = 0;
        this.Y0 = false;
        p0(context, attributeSet, i, i2);
    }
}
