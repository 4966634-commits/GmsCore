package com.coui.appcompat.searchview;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ArgbEvaluator;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.animation.Interpolator;
import android.view.inputmethod.InputMethodManager;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.view.CollapsibleActionView;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.SearchView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.GravityCompat;
import com.coui.appcompat.searchview.COUISearchViewAnimate;
import com.coui.appcompat.searchview.ImeInsetsAnimationCallback;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.google.android.material.resources.MaterialResources;
import com.oplus.aiunit.vision.cc2;
import com.oplus.aiunit.vision.fc2;
import com.oplus.aiunit.vision.ih2;
import com.oplus.aiunit.vision.og2;
import com.oplus.aiunit.vision.ua2;
import com.oplus.aiunit.vision.yd2;
import com.oplus.aiunit.vision.yf4;
import com.oplus.aiunit.vision.zb2;
import com.support.toolbar.R$attr;
import com.support.toolbar.R$color;
import com.support.toolbar.R$dimen;
import com.support.toolbar.R$id;
import com.support.toolbar.R$layout;
import com.support.toolbar.R$string;
import com.support.toolbar.R$style;
import com.support.toolbar.R$styleable;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes9.dex */
public class COUISearchViewAnimate extends LinearLayout implements CollapsibleActionView, ImeInsetsAnimationCallback.a {
    public static final String[] R0 = {"TYPE_INSTANT_SEARCH", "TYPE_NON_INSTANT_SEARCH"};
    public static final Interpolator S0 = new yd2();
    public static final Interpolator T0 = new yd2();
    public static final Interpolator U0 = new yd2();
    public static final Interpolator V0 = new fc2();
    public static final ArgbEvaluator W0 = new ArgbEvaluator();
    public List<v> A;
    public boolean A0;
    public MenuItem B;
    public boolean B0;
    public COUIToolbar C;
    public boolean C0;
    public int D;
    public AnimatorSet D0;
    public boolean E;
    public ValueAnimator E0;
    public boolean F;
    public ValueAnimator F0;
    public int G;
    public ValueAnimator G0;
    public boolean H;
    public AnimatorSet H0;
    public int I;
    public ValueAnimator I0;
    public ValueAnimator J0;
    public ValueAnimator K0;
    public ImageView L;
    public boolean L0;
    public ImageView M;
    public int M0;
    public Interpolator N0;
    public boolean O0;
    public x P0;
    public ImageView Q;
    public int Q0;
    public boolean R;
    public boolean W;
    public int d0;
    public int e0;
    public int f0;
    public int g0;
    public int h0;
    public final Path i;
    public int i0;
    public final Path j;
    public int j0;
    public final Paint k;
    public int k0;
    public final Paint l;
    public int l0;
    public final int[] m;
    public int m0;
    public final int[] n;
    public int n0;
    public final ArgbEvaluator o;
    public int o0;
    public final RectF p;
    public int p0;
    public final Rect q;
    public int q0;
    public Context r;

    /* renamed from: r0, reason: collision with root package name */
    public int f90r0;
    public ImageView s;
    public int s0;
    public COUISearchView t;
    public float t0;
    public SearchFunctionalButton u;
    public RectF u0;
    public ImageView v;
    public RectF v0;
    public ConstraintLayout w;
    public Rect w0;
    public volatile t x;
    public Rect x0;
    public AtomicInteger y;
    public Rect y0;
    public List<x> z;
    public ObjectAnimator z0;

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

    public static class SearchFunctionalButton extends AppCompatButton {
        public volatile boolean i;

        public interface a {
        }

        public SearchFunctionalButton(Context context) {
            this(context, null);
        }

        @Override // android.view.View
        public boolean performClick() {
            return super.performClick();
        }

        public void setPerformClickCallback(a aVar) {
        }

        public void setPerformClicked(boolean z) {
            this.i = z;
        }

        public SearchFunctionalButton(Context context, AttributeSet attributeSet) {
            this(context, attributeSet, 0);
        }

        public SearchFunctionalButton(Context context, AttributeSet attributeSet, int i) {
            super(context, attributeSet, i);
            this.i = false;
            setMaxLines(1);
            setMaxWidth(context.getResources().getDimensionPixelOffset(R$dimen.coui_search_function_button_max_width));
            setEllipsize(TextUtils.TruncateAt.END);
        }
    }

    public class a extends AnimatorListenerAdapter {
        public a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) throws NoSuchFieldException, SecurityException {
            super.onAnimationEnd(animator);
            COUISearchViewAnimate.this.F = false;
            COUISearchViewAnimate.this.setToolBarChildVisibility(0);
            COUISearchViewAnimate.this.l0();
            COUISearchViewAnimate.this.u.setVisibility(4);
            COUISearchViewAnimate.this.v.setVisibility(4);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            super.onAnimationStart(animator);
        }
    }

    public class b implements Animator.AnimatorListener {
        public b() {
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
            COUISearchViewAnimate.this.j0 = 0;
            COUISearchViewAnimate cOUISearchViewAnimate = COUISearchViewAnimate.this;
            cOUISearchViewAnimate.k0 = cOUISearchViewAnimate.getTop();
        }
    }

    public class c implements Animator.AnimatorListener {
        public c() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            COUISearchViewAnimate.this.p0();
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            COUISearchViewAnimate.this.p0();
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    public class d implements ValueAnimator.AnimatorUpdateListener {
        public d() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            if (COUISearchViewAnimate.this.s0 == 0) {
                COUISearchViewAnimate.this.u.setAlpha(fFloatValue);
            } else if (COUISearchViewAnimate.this.s0 == 1) {
                COUISearchViewAnimate.this.v.setAlpha(fFloatValue);
                COUISearchViewAnimate.this.u.setAlpha(fFloatValue);
            }
        }
    }

    public class e implements Animator.AnimatorListener {
        public e() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (COUISearchViewAnimate.this.s0 == 1) {
                COUISearchViewAnimate.this.A0 = true;
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (COUISearchViewAnimate.this.s0 == 1) {
                COUISearchViewAnimate.this.v.setVisibility(0);
            }
            COUISearchViewAnimate.this.u.setVisibility(0);
        }
    }

    public class f implements Animator.AnimatorListener {
        public f() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            COUISearchViewAnimate.this.p0();
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            COUISearchViewAnimate.this.j0 = 0;
            if (COUISearchViewAnimate.this.s0 == 1) {
                COUISearchViewAnimate.this.A0 = true;
            }
            COUISearchViewAnimate.this.p0();
            COUISearchViewAnimate.this.k0();
            COUISearchViewAnimate.this.getAnimatorHelper().a.set(false);
            COUISearchViewAnimate.n(COUISearchViewAnimate.this);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) throws NoSuchFieldException, SecurityException {
            COUISearchViewAnimate.this.j0 = 0;
            if (COUISearchViewAnimate.this.s0 == 1) {
                COUISearchViewAnimate.this.v.setVisibility(0);
            }
            COUISearchViewAnimate.this.u.setVisibility(0);
            COUISearchViewAnimate.this.y.set(1);
            if (!COUISearchViewAnimate.this.L0 || COUISearchViewAnimate.this.M0 == 0 || COUISearchViewAnimate.this.b0()) {
                COUISearchViewAnimate.this.l0();
                COUISearchViewAnimate.this.g0(true);
            }
            COUISearchViewAnimate.this.f0(0, 1);
            COUISearchViewAnimate cOUISearchViewAnimate = COUISearchViewAnimate.this;
            cOUISearchViewAnimate.k0 = cOUISearchViewAnimate.getTop();
            COUISearchViewAnimate.n(COUISearchViewAnimate.this);
        }
    }

    public class g implements ValueAnimator.AnimatorUpdateListener {
        public g() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            if (COUISearchViewAnimate.this.s0 == 0) {
                int i = (int) (fFloatValue * (COUISearchViewAnimate.this.k0 - COUISearchViewAnimate.this.l0));
                ((ViewGroup.MarginLayoutParams) COUISearchViewAnimate.this.getLayoutParams()).topMargin += i - COUISearchViewAnimate.this.j0;
                COUISearchViewAnimate.this.requestLayout();
                COUISearchViewAnimate.this.j0 = i;
            }
        }
    }

    public class h implements ValueAnimator.AnimatorUpdateListener {
        public h() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            if (COUISearchViewAnimate.this.s0 == 0) {
                COUISearchViewAnimate.this.f0 = (int) ((1.0f - fFloatValue) * (r0.getOriginWidth() - COUISearchViewAnimate.this.getShrinkWidth()));
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) COUISearchViewAnimate.this.t.getLayoutParams();
                marginLayoutParams.setMarginEnd(COUISearchViewAnimate.this.f0);
                COUISearchViewAnimate.this.t.setLayoutParams(marginLayoutParams);
            }
        }
    }

    public class i implements ValueAnimator.AnimatorUpdateListener {
        public i() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            if (COUISearchViewAnimate.this.s0 == 0) {
                COUISearchViewAnimate.this.u.setAlpha(1.0f - fFloatValue);
            } else if (COUISearchViewAnimate.this.s0 == 1) {
                float f = 1.0f - fFloatValue;
                COUISearchViewAnimate.this.v.setAlpha(f);
                COUISearchViewAnimate.this.u.setAlpha(f);
            }
        }
    }

    public class j implements Animator.AnimatorListener {
        public j() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            COUISearchViewAnimate.this.p0();
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) throws NoSuchFieldException, SecurityException {
            COUISearchViewAnimate.this.j0 = 0;
            if (COUISearchViewAnimate.this.s0 == 1) {
                COUISearchViewAnimate.this.A0 = false;
                COUISearchViewAnimate.this.v.setVisibility(8);
                COUISearchViewAnimate.this.u.setVisibility(8);
            } else if (COUISearchViewAnimate.this.s0 == 0) {
                COUISearchViewAnimate.this.u.setVisibility(4);
            }
            COUISearchViewAnimate.this.p0();
            COUISearchViewAnimate.this.l0();
            COUISearchViewAnimate.this.getAnimatorHelper().a.set(false);
            COUISearchViewAnimate.this.t.setQuery("", false);
            COUISearchViewAnimate.n(COUISearchViewAnimate.this);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            COUISearchViewAnimate.this.j0 = 0;
            COUISearchViewAnimate.this.t.getSearchAutoComplete().setText((CharSequence) null);
            COUISearchViewAnimate.this.t.getSearchAutoComplete().clearFocus();
            COUISearchViewAnimate.this.g0(false);
            COUISearchViewAnimate.this.y.set(0);
            COUISearchViewAnimate.this.f0(1, 0);
            COUISearchViewAnimate.n(COUISearchViewAnimate.this);
        }
    }

    public class k implements x {
        public k() {
        }

        @Override // com.coui.appcompat.searchview.COUISearchViewAnimate.x
        public void u0(int i, int i2) throws NoSuchFieldException, SecurityException {
            if (i2 == 1) {
                COUISearchViewAnimate.this.m0();
            } else if (i2 == 0) {
                COUISearchViewAnimate.this.Q();
            }
        }
    }

    public class l implements TextWatcher {
        public l() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            if ("".contentEquals(editable)) {
                COUISearchViewAnimate.this.M.setVisibility(0);
                COUISearchViewAnimate.this.Q.setVisibility(0);
            } else {
                COUISearchViewAnimate.this.M.setVisibility(8);
                COUISearchViewAnimate.this.Q.setVisibility(8);
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    public class m implements Runnable {
        public m() {
        }

        @Override // java.lang.Runnable
        public void run() {
            COUISearchViewAnimate.this.u.getHitRect(COUISearchViewAnimate.this.q);
            COUISearchViewAnimate.this.q.right += COUISearchViewAnimate.this.getPaddingStart();
            COUISearchViewAnimate.this.q.left += COUISearchViewAnimate.this.getPaddingStart();
            COUISearchViewAnimate.this.q.top += COUISearchViewAnimate.this.w.getTop();
            COUISearchViewAnimate.this.q.bottom += COUISearchViewAnimate.this.w.getTop();
            float fMax = Float.max(0.0f, COUISearchViewAnimate.this.w.getMeasuredHeight() - COUISearchViewAnimate.this.q.height());
            float f = fMax / 2.0f;
            COUISearchViewAnimate.this.q.top = (int) (r1.top - f);
            COUISearchViewAnimate.this.q.bottom = (int) (r4.bottom + f);
        }
    }

    public class n implements Runnable {
        public final /* synthetic */ int i;

        public n(int i) {
            this.i = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            COUISearchViewAnimate.this.L(this.i);
        }
    }

    public class o implements Runnable {
        public o() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) COUISearchViewAnimate.this.t.getLayoutParams();
            marginLayoutParams.setMarginEnd(COUISearchViewAnimate.this.getOriginWidth() - COUISearchViewAnimate.this.getShrinkWidth());
            COUISearchViewAnimate.this.t.setLayoutParams(marginLayoutParams);
        }
    }

    public class p implements ValueAnimator.AnimatorUpdateListener {
        public p() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            COUISearchViewAnimate.this.setToolBarAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    public class q extends AnimatorListenerAdapter {
        public q() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            COUISearchViewAnimate.this.F = false;
            COUISearchViewAnimate.this.k0();
        }
    }

    public class r extends AnimatorListenerAdapter {
        public r() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            COUISearchViewAnimate.this.setVisibility(8);
        }
    }

    public class s implements ValueAnimator.AnimatorUpdateListener {
        public s() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            COUISearchViewAnimate.this.setToolBarAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    public class t {
        public volatile AtomicBoolean a = new AtomicBoolean(false);
        public Runnable b = new a();
        public Runnable c = new b();
        public Runnable d = new c();
        public Runnable e = new d();

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() throws NoSuchFieldException, SecurityException {
                if (COUISearchViewAnimate.this.R) {
                    COUISearchViewAnimate.this.l0();
                    COUISearchViewAnimate.this.g0(true);
                }
                COUISearchViewAnimate.this.R = true;
                COUISearchViewAnimate.n(COUISearchViewAnimate.this);
                COUISearchViewAnimate.this.f0(0, 1);
            }
        }

        public class b implements Runnable {
            public b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                COUISearchViewAnimate.this.k0();
                t.this.a.set(false);
                COUISearchViewAnimate.n(COUISearchViewAnimate.this);
            }
        }

        public class c implements Runnable {
            public c() {
            }

            @Override // java.lang.Runnable
            public void run() {
                COUISearchViewAnimate.this.k0();
                COUISearchViewAnimate.this.g0(false);
                COUISearchViewAnimate.n(COUISearchViewAnimate.this);
                COUISearchViewAnimate.this.f0(1, 0);
            }
        }

        public class d implements Runnable {
            public d() {
            }

            @Override // java.lang.Runnable
            public void run() throws NoSuchFieldException, SecurityException {
                COUISearchViewAnimate.this.l0();
                t.this.a.set(false);
                COUISearchViewAnimate.this.t.setQuery("", false);
                COUISearchViewAnimate.n(COUISearchViewAnimate.this);
            }
        }

        public t() {
        }
    }

    public interface u {
    }

    public interface v {
    }

    public interface w {
    }

    public interface x {
        void u0(int i, int i2);
    }

    public COUISearchViewAnimate(Context context) {
        this(context, null);
    }

    private void S() {
        V();
        W();
        T();
        U();
        X();
        Y();
    }

    public static /* synthetic */ void b(COUISearchViewAnimate cOUISearchViewAnimate, ValueAnimator valueAnimator) {
        cOUISearchViewAnimate.getClass();
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        if (cOUISearchViewAnimate.s0 == 0) {
            int i2 = (int) (fFloatValue * (cOUISearchViewAnimate.k0 - cOUISearchViewAnimate.l0));
            ((ViewGroup.MarginLayoutParams) cOUISearchViewAnimate.getLayoutParams()).topMargin -= i2 - cOUISearchViewAnimate.j0;
            cOUISearchViewAnimate.requestLayout();
            cOUISearchViewAnimate.j0 = i2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean b0() {
        Context context = this.r;
        if (context instanceof Activity) {
            return ((Activity) context).isInMultiWindowMode();
        }
        return false;
    }

    public static /* synthetic */ void c(COUISearchViewAnimate cOUISearchViewAnimate, ValueAnimator valueAnimator) {
        cOUISearchViewAnimate.getClass();
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        if (cOUISearchViewAnimate.s0 == 0) {
            cOUISearchViewAnimate.f0 = (int) (fFloatValue * (cOUISearchViewAnimate.getOriginWidth() - cOUISearchViewAnimate.getShrinkWidth()));
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) cOUISearchViewAnimate.t.getLayoutParams();
            marginLayoutParams.setMarginEnd(cOUISearchViewAnimate.f0);
            cOUISearchViewAnimate.t.setLayoutParams(marginLayoutParams);
        }
    }

    private boolean d0() {
        return getLayoutDirection() == 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public t getAnimatorHelper() {
        if (this.x == null) {
            synchronized (this) {
                try {
                    if (this.x == null) {
                        this.x = new t();
                    }
                } finally {
                }
            }
        }
        return this.x;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getOriginWidth() {
        return (((getMeasuredWidth() - getPaddingStart()) - getPaddingEnd()) - this.d0) - this.e0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getShrinkWidth() {
        int i2 = this.s0;
        return i2 == 0 ? ((getOriginWidth() - this.i0) - this.u.getMeasuredWidth()) + this.u.getPaddingEnd() : i2 == 1 ? (((getOriginWidth() - this.h0) - this.e0) - this.u.getMeasuredWidth()) - this.v.getMeasuredWidth() : getOriginWidth();
    }

    public static /* synthetic */ u n(COUISearchViewAnimate cOUISearchViewAnimate) {
        cOUISearchViewAnimate.getClass();
        return null;
    }

    public static String o0(int i2) {
        return i2 != 0 ? i2 != 1 ? String.valueOf(i2) : "state edit" : "state normal";
    }

    private void setCurrentBackgroundColor(int i2) {
        this.p0 = i2;
        invalidate();
    }

    private void setMenuItem(MenuItem menuItem) {
        this.B = menuItem;
        if (menuItem == null || menuItem.getActionView() != this) {
            return;
        }
        this.B.setActionView((View) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setToolBarAlpha(float f2) {
        COUIToolbar cOUIToolbar = this.C;
        if (cOUIToolbar != null) {
            int childCount = cOUIToolbar.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = this.C.getChildAt(i2);
                if (childAt != this) {
                    childAt.setAlpha(f2);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setToolBarChildVisibility(int i2) {
        COUIToolbar cOUIToolbar = this.C;
        if (cOUIToolbar != null) {
            int childCount = cOUIToolbar.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = this.C.getChildAt(i3);
                if (childAt != this) {
                    childAt.setVisibility(i2);
                }
            }
        }
    }

    public void K(int i2) {
        Log.d("COUISearchViewAnimate", "changeStateImmediately: " + o0(i2));
        post(new n(i2));
    }

    public final void L(int i2) {
        if (this.y.get() == i2) {
            Log.d("COUISearchViewAnimate", "changeStateWithOutAnimation: same state , return. targetState = " + i2);
            return;
        }
        this.y.set(i2);
        Log.d("COUISearchViewAnimate", "changeStateWithOutAnimation: " + i2);
        if (i2 == 1) {
            this.t.setAlpha(1.0f);
            this.u.setAlpha(1.0f);
            this.t.setVisibility(0);
            this.u.setVisibility(0);
            this.s.setVisibility(0);
            int i3 = this.s0;
            if (i3 == 1) {
                this.v.setAlpha(1.0f);
            } else if (i3 == 0) {
                int originWidth = getOriginWidth() - getShrinkWidth();
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.t.getLayoutParams();
                marginLayoutParams.setMarginEnd(originWidth);
                this.t.setLayoutParams(marginLayoutParams);
            }
            getAnimatorHelper().b.run();
            getAnimatorHelper().c.run();
        } else {
            this.s.setAlpha(1.0f);
            this.s.setRotationY(0.0f);
            this.t.setQuery("", false);
            int i4 = this.s0;
            if (i4 == 1) {
                this.v.setAlpha(0.0f);
                this.u.setVisibility(8);
            } else if (i4 == 0) {
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) this.t.getLayoutParams();
                marginLayoutParams2.setMarginEnd(0);
                this.t.setLayoutParams(marginLayoutParams2);
                this.u.setVisibility(4);
            }
            this.s.setVisibility(0);
            getAnimatorHelper().d.run();
            getAnimatorHelper().e.run();
        }
        requestLayout();
    }

    public final float M(float f2) {
        return Math.max(0.0f, Math.min(1.0f, f2 / 0.3f));
    }

    public final float N(float f2) {
        return (f2 / 0.7f) - 0.42857146f;
    }

    public final void O() {
        if (this.E) {
            return;
        }
        this.E = true;
        if (this.C != null) {
            j0();
            COUIToolbar.LayoutParams layoutParams = new COUIToolbar.LayoutParams(-1, this.C.getHeight() - this.C.getPaddingTop());
            layoutParams.gravity = this.D;
            this.C.setSearchView(this, layoutParams);
        }
    }

    public final List P(List list) {
        return list == null ? new ArrayList() : list;
    }

    public void Q() {
        if (this.F) {
            return;
        }
        this.F = true;
        O();
        if (this.G == 1) {
            animate().alpha(0.0f).setDuration(150L).setListener(new r()).start();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(150L);
        valueAnimatorOfFloat.addUpdateListener(new s());
        valueAnimatorOfFloat.addListener(new a());
        valueAnimatorOfFloat.start();
        if (this.W) {
            g0(false);
        }
    }

    public final void R(Context context, AttributeSet attributeSet) {
        View.inflate(context, R$layout.coui_search_view_animate_layout, this);
        this.s = (ImageView) findViewById(R$id.animated_search_icon);
        this.t = (COUISearchView) findViewById(R$id.animated_search_view);
        this.u = (SearchFunctionalButton) findViewById(R$id.animated_cancel_button);
        this.v = (ImageView) findViewById(R$id.button_divider);
        this.w = (ConstraintLayout) findViewById(R$id.coui_search_view_wrapper);
    }

    public final void T() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.G0 = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(this.s0 == 0 ? 350L : 100L);
        this.G0.setInterpolator(U0);
        this.G0.setStartDelay(this.s0 != 0 ? 0L : 100L);
        this.G0.addUpdateListener(new d());
        this.G0.addListener(new e());
    }

    public final void U() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.K0 = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(this.s0 == 0 ? 350L : 100L);
        this.K0.setInterpolator(U0);
        this.K0.addUpdateListener(new i());
    }

    public final void V() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.E0 = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(450L);
        this.E0.setInterpolator(S0);
        this.E0.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.oplus.aiunit.vision.fg2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                COUISearchViewAnimate.b(this.i, valueAnimator);
            }
        });
        this.E0.addListener(new b());
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.F0 = valueAnimatorOfFloat2;
        valueAnimatorOfFloat2.setDuration(450L);
        this.F0.setInterpolator(T0);
        this.F0.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.oplus.aiunit.vision.gg2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                COUISearchViewAnimate.c(this.i, valueAnimator);
            }
        });
        this.F0.addListener(new c());
    }

    public final void W() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.I0 = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(450L);
        ValueAnimator valueAnimator = this.I0;
        Interpolator interpolator = S0;
        valueAnimator.setInterpolator(interpolator);
        this.I0.addUpdateListener(new g());
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.J0 = valueAnimatorOfFloat2;
        valueAnimatorOfFloat2.setDuration(450L);
        this.J0.setInterpolator(interpolator);
        this.J0.addUpdateListener(new h());
    }

    public final void X() {
        AnimatorSet animatorSet = new AnimatorSet();
        this.D0 = animatorSet;
        animatorSet.addListener(new f());
        this.D0.playTogether(this.E0, this.F0, this.G0);
    }

    public final void Y() {
        AnimatorSet animatorSet = new AnimatorSet();
        this.H0 = animatorSet;
        animatorSet.addListener(new j());
        this.H0.playTogether(this.I0, this.J0, this.K0);
    }

    public final boolean Z(float f2, float f3) {
        return this.p.contains(f2, f3);
    }

    @Override // com.coui.appcompat.searchview.ImeInsetsAnimationCallback.a
    public void a() {
        if (this.t.getRootWindowInsets() != null && this.t.getRootWindowInsets().isVisible(WindowInsets.Type.ime()) && this.y.get() == 0) {
            this.y.set(1);
            this.D0.start();
        }
    }

    public final boolean a0(float f2, float f3) {
        getGlobalVisibleRect(this.w0);
        this.M.getGlobalVisibleRect(this.x0);
        this.Q.getGlobalVisibleRect(this.y0);
        this.x0.offset(0, -this.w0.top);
        this.y0.offset(0, -this.w0.top);
        int i2 = (int) f2;
        int i3 = (int) f3;
        return this.x0.contains(i2, i3) || this.y0.contains(i2, i3);
    }

    @Deprecated
    public void addOnCancelButtonClickListener(v vVar) {
        List<v> listP = P(this.A);
        this.A = listP;
        listP.add(vVar);
    }

    public void addOnStateChangeListener(x xVar) {
        List<x> listP = P(this.z);
        this.z = listP;
        listP.add(xVar);
    }

    @Override // android.view.ViewGroup
    public void addView(View view) {
        super.addView(view);
    }

    public final boolean c0(float f2, float f3) {
        float f4 = (int) f2;
        float f5 = (int) f3;
        return this.u0.contains(f4, f5) || this.v0.contains(f4, f5);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEventPreIme(KeyEvent keyEvent) {
        return super.dispatchKeyEventPreIme(keyEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (!isEnabled()) {
            return super.dispatchTouchEvent(motionEvent);
        }
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action == 1 || action == 3) {
                if (c0(motionEvent.getX(), motionEvent.getY()) || this.O0) {
                    this.O0 = false;
                    i0();
                }
            } else if (!c0(motionEvent.getX(), motionEvent.getY()) && this.O0) {
                this.O0 = false;
                i0();
            }
        } else {
            if (motionEvent.getY() < this.w.getTop() || motionEvent.getY() > this.w.getBottom()) {
                return false;
            }
            if (c0(motionEvent.getX(), motionEvent.getY()) && !Z(motionEvent.getX(), motionEvent.getY())) {
                this.O0 = true;
                h0();
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public final void e0(Context context, AttributeSet attributeSet, int i2, int i3) throws NoSuchFieldException, Resources.NotFoundException, SecurityException {
        Drawable drawable;
        if (attributeSet != null) {
            int styleAttribute = attributeSet.getStyleAttribute();
            this.I = styleAttribute;
            if (styleAttribute == 0) {
                this.I = i2;
            }
        } else {
            this.I = i2;
        }
        this.e0 = context.getResources().getDimensionPixelOffset(R$dimen.coui_search_view_background_end_gap);
        this.d0 = context.getResources().getDimensionPixelOffset(R$dimen.coui_search_view_background_start_gap);
        this.h0 = context.getResources().getDimensionPixelOffset(R$dimen.coui_search_view_cancel_margin_small);
        this.i0 = context.getResources().getDimensionPixelOffset(R$dimen.coui_search_view_cancel_margin_large);
        this.m0 = context.getResources().getDimensionPixelSize(R$dimen.coui_search_view_collapsed_min_height);
        this.n0 = context.getResources().getDimensionPixelOffset(R$dimen.coui_search_view_wrapper_height);
        this.o0 = context.getResources().getDimensionPixelOffset(R$dimen.coui_search_view_animate_height);
        if (this.u0 == null) {
            this.u0 = new RectF();
        }
        if (this.v0 == null) {
            this.v0 = new RectF();
        }
        if (this.w0 == null) {
            this.w0 = new Rect();
        }
        if (this.x0 == null) {
            this.x0 = new Rect();
        }
        if (this.y0 == null) {
            this.y0 = new Rect();
        }
        this.q0 = context.getResources().getColor(R$color.coui_search_view_selector_color_normal);
        this.f90r0 = context.getResources().getColor(R$color.coui_search_view_selector_color_pressed);
        this.p0 = this.q0;
        this.g0 = context.getResources().getColor(com.support.appcompat.R$color.coui_color_divider);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUISearchViewAnimate, i2, i3);
        float f2 = context.getResources().getConfiguration().fontScale;
        this.t.getSearchAutoComplete().setTextSize(0, typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUISearchViewAnimate_inputTextSize, getResources().getDimensionPixelSize(R$dimen.coui_search_view_input_text_size)));
        SearchView.SearchAutoComplete searchAutoComplete = this.t.getSearchAutoComplete();
        searchAutoComplete.setPaddingRelative(0, 0, getResources().getDimensionPixelSize(R$dimen.coui_search_view_auto_complete_padding_end), 0);
        searchAutoComplete.setTextColor(typedArrayObtainStyledAttributes.getColor(R$styleable.COUISearchViewAnimate_inputTextColor, 0));
        this.s.setImageDrawable(MaterialResources.getDrawable(context, typedArrayObtainStyledAttributes, R$styleable.COUISearchViewAnimate_couiSearchIcon));
        this.t.getSearchAutoComplete().setHintTextColor(typedArrayObtainStyledAttributes.getColorStateList(R$styleable.COUISearchViewAnimate_normalHintColor));
        this.s0 = typedArrayObtainStyledAttributes.getInt(R$styleable.COUISearchViewAnimate_couiSearchViewAnimateType, 0);
        int i4 = R$styleable.COUISearchViewAnimate_searchHint;
        if (typedArrayObtainStyledAttributes.hasValue(i4)) {
            setQueryHint(typedArrayObtainStyledAttributes.getString(i4));
        }
        int i5 = R$styleable.COUISearchViewAnimate_functionalButtonTextColor;
        if (typedArrayObtainStyledAttributes.hasValue(i5)) {
            this.u.setTextColor(typedArrayObtainStyledAttributes.getColor(i5, 0));
        }
        int i6 = R$styleable.COUISearchViewAnimate_functionalButtonText;
        if (typedArrayObtainStyledAttributes.hasValue(i6)) {
            this.u.setText(typedArrayObtainStyledAttributes.getString(i6));
        } else {
            this.u.setText(R$string.coui_search_view_cancel);
        }
        this.u.setTextSize(0, ua2.g(this.u.getTextSize(), f2, 2));
        ih2.b(this.u);
        int i7 = R$styleable.COUISearchViewAnimate_buttonDivider;
        if (typedArrayObtainStyledAttributes.hasValue(i7) && (drawable = typedArrayObtainStyledAttributes.getDrawable(i7)) != null) {
            this.v.setImageDrawable(drawable);
        }
        this.t.setBackgroundColor(typedArrayObtainStyledAttributes.getColor(R$styleable.COUISearchViewAnimate_searchBackground, 0));
        this.M = (ImageView) this.t.findViewById(R$id.search_main_icon_btn);
        this.Q = (ImageView) this.t.findViewById(R$id.search_sub_icon_btn);
        this.M.setImageDrawable(MaterialResources.getDrawable(context, typedArrayObtainStyledAttributes, R$styleable.COUISearchViewAnimate_couiSearchViewMainIcon));
        this.Q.setImageDrawable(MaterialResources.getDrawable(context, typedArrayObtainStyledAttributes, R$styleable.COUISearchViewAnimate_couiSearchViewSubIcon));
        this.L = (ImageView) this.t.findViewById(R$id.search_close_btn);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(R$styleable.COUISearchViewAnimate_couiSearchClearSelector, 0);
        ImageView imageView = this.L;
        if (imageView != null) {
            imageView.setImageResource(resourceId);
        }
        int i8 = typedArrayObtainStyledAttributes.getInt(R$styleable.COUISearchViewAnimate_android_gravity, 16);
        Log.i("COUISearchViewAnimate", "gravity " + i8);
        setGravity(i8);
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void f0(int i2, int i3) {
        List<x> list = this.z;
        if (list != null) {
            for (x xVar : list) {
                if (xVar != null) {
                    xVar.u0(i2, i3);
                }
            }
        }
    }

    public void g0(boolean z) {
        COUISearchView cOUISearchView = this.t;
        if (cOUISearchView == null || cOUISearchView.getSearchAutoComplete() == null) {
            return;
        }
        InputMethodManager inputMethodManager = (InputMethodManager) getContext().getSystemService("input_method");
        Log.d("COUISearchViewAnimate", "openSoftInput: " + z);
        if (!z) {
            if (inputMethodManager == null || !inputMethodManager.isActive()) {
                return;
            }
            inputMethodManager.hideSoftInputFromWindow(this.t.getSearchAutoComplete().getWindowToken(), 0);
            return;
        }
        k0();
        if (inputMethodManager != null) {
            if (!this.L0 || this.M0 == 0) {
                inputMethodManager.showSoftInput(this.t.getSearchAutoComplete(), 0);
            } else {
                n0();
            }
        }
    }

    public long getAnimatorDuration() {
        return 150L;
    }

    public boolean getCancelIconAnimating() {
        return this.F;
    }

    public SearchFunctionalButton getFunctionalButton() {
        return this.u;
    }

    @Override // android.widget.LinearLayout
    public int getGravity() {
        return this.Q0;
    }

    public boolean getInputMethodAnimationEnabled() {
        return this.W;
    }

    public ImageView getMainIconView() {
        return this.M;
    }

    public int getSearchState() {
        return this.y.get();
    }

    public COUISearchView getSearchView() {
        return this.t;
    }

    public float getSearchViewAnimateHeightPercent() {
        return this.t0;
    }

    public ImageView getSubIconView() {
        return this.Q;
    }

    public final void h0() {
        ObjectAnimator objectAnimator = this.z0;
        if (objectAnimator != null && objectAnimator.isRunning()) {
            this.z0.cancel();
        }
        ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(this, "currentBackgroundColor", this.p0, this.f90r0);
        this.z0 = objectAnimatorOfInt;
        objectAnimatorOfInt.setDuration(150L);
        this.z0.setInterpolator(V0);
        this.z0.setEvaluator(W0);
        this.z0.start();
    }

    public final void i0() {
        ObjectAnimator objectAnimator = this.z0;
        if (objectAnimator != null && objectAnimator.isRunning()) {
            this.z0.cancel();
        }
        ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(this, "currentBackgroundColor", this.p0, this.q0);
        this.z0 = objectAnimatorOfInt;
        objectAnimatorOfInt.setDuration(150L);
        this.z0.setInterpolator(V0);
        this.z0.setEvaluator(W0);
        this.z0.start();
    }

    public final void j0() {
        int childCount = this.C.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            if (getClass().isInstance(this.C.getChildAt(i2))) {
                this.C.removeViewAt(i2);
                return;
            }
        }
    }

    public final void k0() {
        SearchView.SearchAutoComplete searchAutoComplete;
        COUISearchView cOUISearchView = this.t;
        if (cOUISearchView == null || (searchAutoComplete = cOUISearchView.getSearchAutoComplete()) == null) {
            return;
        }
        searchAutoComplete.setFocusable(true);
        searchAutoComplete.setFocusableInTouchMode(true);
        searchAutoComplete.requestFocus();
    }

    public final void l0() throws NoSuchFieldException, SecurityException {
        COUISearchView cOUISearchView = this.t;
        if (cOUISearchView != null) {
            cOUISearchView.clearFocus();
            this.t.setFocusable(false);
            this.t.onWindowFocusChanged(false);
            SearchView.SearchAutoComplete searchAutoComplete = this.t.getSearchAutoComplete();
            if (searchAutoComplete != null) {
                searchAutoComplete.setFocusable(false);
            }
        }
    }

    public void m0() throws NoSuchFieldException, SecurityException {
        if (this.F) {
            return;
        }
        this.F = true;
        O();
        if (this.G == 1) {
            setVisibility(0);
            setAlpha(0.0f);
            int i2 = this.s0;
            if (i2 == 0) {
                this.u.setVisibility(0);
                this.v.setVisibility(8);
            } else if (i2 == 1) {
                this.u.setVisibility(0);
                this.v.setVisibility(0);
            }
            post(new o());
            animate().alpha(1.0f).setDuration(150L).setListener(null).start();
        }
        setToolBarChildVisibility(8);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat.setDuration(150L);
        valueAnimatorOfFloat.addUpdateListener(new p());
        valueAnimatorOfFloat.addListener(new q());
        valueAnimatorOfFloat.start();
        l0();
        if (this.W) {
            g0(true);
        }
    }

    public final void n0() {
        yf4 yf4Var = new yf4(true, this.M0, this.N0);
        COUISearchView cOUISearchView = this.t;
        if (cOUISearchView == null || cOUISearchView.getWindowInsetsController() == null) {
            return;
        }
        this.t.getWindowInsetsController().controlWindowInsetsAnimation(WindowInsets.Type.ime(), this.M0, this.N0, null, yf4Var);
    }

    @Override // androidx.appcompat.view.CollapsibleActionView
    public void onActionViewCollapsed() {
    }

    @Override // androidx.appcompat.view.CollapsibleActionView
    public void onActionViewExpanded() {
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onDraw(Canvas canvas) {
        if (this.C0 || this.B0) {
            r0();
        }
        Paint paint = this.k;
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        this.l.setStyle(style);
        int iSave = canvas.save();
        if (this.A0) {
            this.l.setColor(this.p0);
            canvas.drawPath(this.j, this.l);
        }
        this.k.setColor(this.p0);
        canvas.drawPath(this.i, this.k);
        canvas.restoreToCount(iSave);
        super.onDraw(canvas);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (a0(motionEvent.getX(), motionEvent.getY())) {
            return false;
        }
        if (this.y.get() != 0 || Z(motionEvent.getX(), motionEvent.getY())) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        return true;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        super.onLayout(z, i2, i3, i4, i5);
        p0();
        q0();
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i2, int i3) {
        super.onMeasure(i2, i3);
        if (this.s0 == 1) {
            int measuredWidth = (this.e0 * 2) + this.u.getMeasuredWidth() + this.v.getMeasuredWidth();
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.t.getLayoutParams();
            if (marginLayoutParams.getMarginEnd() != measuredWidth) {
                marginLayoutParams.setMarginEnd(measuredWidth);
                this.t.setLayoutParams(marginLayoutParams);
            }
        }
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
        cOUISavedState.mCollapsingHeightPercent = this.t0;
        return cOUISavedState;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
        if (this.u0.contains(motionEvent.getX(), motionEvent.getY())) {
            return true;
        }
        return zOnTouchEvent;
    }

    public final void p0() {
        if (!this.A0) {
            if (d0()) {
                this.u0.right = this.w.getRight();
                int i2 = this.s0;
                if (i2 == 0) {
                    this.u0.left = this.t.getLeft() + getPaddingEnd();
                } else if (i2 == 1) {
                    this.u0.left = this.w.getLeft();
                }
            } else {
                this.u0.left = this.w.getLeft();
                int i3 = this.s0;
                if (i3 == 0) {
                    this.u0.right = this.t.getRight() + getPaddingStart();
                } else if (i3 == 1) {
                    this.u0.right = this.w.getRight();
                }
            }
            this.u0.top = this.w.getTop();
            this.u0.bottom = this.w.getBottom();
            this.B0 = true;
            return;
        }
        if (d0()) {
            this.u0.right = this.w.getRight();
            this.u0.left = this.v.getRight() + this.w.getLeft();
        } else {
            this.u0.left = this.w.getLeft();
            this.u0.right = this.v.getLeft() + this.u0.left;
        }
        this.u0.top = this.w.getTop();
        this.u0.bottom = this.w.getBottom();
        this.B0 = true;
        if (d0()) {
            RectF rectF = this.v0;
            rectF.right = this.u0.left;
            rectF.left = this.w.getLeft();
        } else {
            RectF rectF2 = this.v0;
            rectF2.left = this.u0.right;
            rectF2.right = this.w.getRight();
        }
        RectF rectF3 = this.v0;
        RectF rectF4 = this.u0;
        rectF3.top = rectF4.top;
        rectF3.bottom = rectF4.bottom;
        this.C0 = true;
    }

    public final void q0() {
        this.u.getLocationOnScreen(this.m);
        getLocationOnScreen(this.n);
        this.p.set(this.m[0], r1[1] - this.n[1], r2 + this.u.getWidth(), (this.m[1] - this.n[1]) + this.u.getHeight());
        this.u.post(new m());
    }

    public final void r0() {
        RectF rectF = this.u0;
        float f2 = (rectF.bottom - rectF.top) / 2.0f;
        boolean zD0 = d0();
        if (this.C0) {
            og2.b(this.j, this.v0, f2, zD0, !zD0, zD0, !zD0);
            this.C0 = false;
        }
        if (this.B0) {
            if (this.A0) {
                og2.b(this.i, this.u0, f2, !zD0, zD0, !zD0, zD0);
            } else {
                og2.b(this.i, this.u0, f2, true, true, true, true);
            }
            this.B0 = false;
        }
    }

    public void setCancelButtonBackground(Drawable drawable) {
        this.u.setBackground(drawable);
    }

    public void setCancelDividerImageDrawable(Drawable drawable) {
        this.v.setImageDrawable(drawable);
    }

    public void setCloseBtnBackground(Drawable drawable) {
        this.L.setBackground(drawable);
    }

    public void setCloseBtnImageDrawable(Drawable drawable) {
        this.L.setImageDrawable(drawable);
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        ImageView imageView = this.s;
        if (imageView != null) {
            imageView.setEnabled(z);
        }
        COUISearchView cOUISearchView = this.t;
        if (cOUISearchView != null) {
            cOUISearchView.setEnabled(z);
        }
        SearchFunctionalButton searchFunctionalButton = this.u;
        if (searchFunctionalButton != null) {
            searchFunctionalButton.setEnabled(z);
        }
    }

    public void setExtraActivateMarginTop(int i2) {
        this.l0 = i2;
    }

    public void setFunctionalButtonText(String str) {
        this.u.setText(str);
    }

    @Override // android.widget.LinearLayout
    public void setGravity(int i2) {
        if (this.Q0 != i2) {
            if ((8388615 & i2) == 0) {
                i2 |= GravityCompat.START;
            }
            if ((i2 & 112) == 0) {
                i2 |= 16;
            }
            this.Q0 = i2;
        }
    }

    @Deprecated
    public void setHintTextViewHintTextColor(int i2) {
    }

    @Deprecated
    public void setHintTextViewTextColor(int i2) {
    }

    @Deprecated
    public void setHintViewBackground(Drawable drawable) {
    }

    @Deprecated
    public void setHintViewLayoutOnClickListener(View.OnClickListener onClickListener) {
    }

    @Deprecated
    public void setIconCanAnimate(boolean z) {
        this.H = z;
    }

    public void setInputHintTextColor(int i2) {
        this.t.getSearchAutoComplete().setHintTextColor(i2);
    }

    public void setInputMethodAnimationEnabled(boolean z) {
        this.W = z;
    }

    public void setInputTextColor(int i2) {
        this.t.getSearchAutoComplete().setTextColor(i2);
    }

    public void setMainIconDrawable(Drawable drawable) {
        this.M.setImageDrawable(drawable);
    }

    public void setOnAnimationListener(u uVar) {
    }

    public void setOnDispatchKeyEventPreImeListener(w wVar) {
    }

    public void setQueryHint(CharSequence charSequence) {
        COUISearchView cOUISearchView = this.t;
        if (cOUISearchView != null) {
            cOUISearchView.setQueryHint(charSequence);
        }
    }

    public void setSearchAnimateType(int i2) {
        if (this.y.get() == 1) {
            Log.d("COUISearchViewAnimate", "setSearchAnimateType to " + R0[i2] + " is not allowed in STATE_EDIT");
            return;
        }
        this.s0 = i2;
        if (i2 == 0) {
            this.v.setVisibility(8);
            this.u.setVisibility(4);
            this.u.setAlpha(0.0f);
            ((ViewGroup.MarginLayoutParams) this.u.getLayoutParams()).setMarginStart(this.i0);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.t.getLayoutParams();
            marginLayoutParams.setMarginEnd(0);
            this.t.setLayoutParams(marginLayoutParams);
            return;
        }
        if (i2 == 1) {
            this.v.setVisibility(8);
            this.u.setVisibility(8);
            ((ViewGroup.MarginLayoutParams) this.u.getLayoutParams()).setMarginStart(this.h0);
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) this.t.getLayoutParams();
            marginLayoutParams2.setMarginEnd(getOriginWidth() - getShrinkWidth());
            this.t.setLayoutParams(marginLayoutParams2);
        }
    }

    public void setSearchBackgroundColor(ColorStateList colorStateList) {
        if (colorStateList != null) {
            int i2 = this.q0;
            int defaultColor = colorStateList.getDefaultColor();
            this.q0 = defaultColor;
            this.f90r0 = colorStateList.getColorForState(new int[]{R.attr.state_pressed}, defaultColor);
            if (this.p0 == i2) {
                this.p0 = this.q0;
            }
            invalidate();
        }
    }

    public void setSearchViewAnimateHeightPercent(float f2) {
        this.t0 = f2;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) getChildAt(0).getLayoutParams();
        marginLayoutParams.height = (int) Float.max(this.m0, this.n0 * N(f2));
        marginLayoutParams.setMarginStart((int) (getPaddingStart() * (1.0f - M(f2)) * (-1.0f)));
        marginLayoutParams.setMarginEnd((int) (getPaddingEnd() * (1.0f - M(f2)) * (-1.0f)));
        getChildAt(0).setLayoutParams(marginLayoutParams);
        setTranslationY((this.o0 / 2.0f) * (1.0f - f2));
        float f3 = (f2 - 0.5f) * 2.0f;
        this.t.setAlpha(f3);
        this.s.setAlpha(f3);
        this.p0 = ((Integer) this.o.evaluate(M(f2), Integer.valueOf(this.g0), Integer.valueOf(this.q0))).intValue();
    }

    public void setSearchViewBackgroundColor(int i2) {
        this.t.setBackgroundColor(i2);
    }

    public void setSearchViewIcon(Drawable drawable) {
        this.s.setImageDrawable(drawable);
    }

    public void setSubIconDrawable(Drawable drawable) {
        this.Q.setImageDrawable(drawable);
    }

    public COUISearchViewAnimate(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.couiSearchViewAnimateStyle);
    }

    public COUISearchViewAnimate(Context context, AttributeSet attributeSet, int i2) {
        this(context, attributeSet, i2, zb2.j(context) ? R$style.Widget_COUI_COUISearchViewAnimate_Dark : R$style.Widget_COUI_COUISearchViewAnimate);
    }

    public COUISearchViewAnimate(Context context, AttributeSet attributeSet, int i2, int i3) throws NoSuchFieldException, Resources.NotFoundException, SecurityException {
        super(context, attributeSet, i2, i3);
        this.i = new Path();
        this.j = new Path();
        this.k = new Paint(1);
        this.l = new Paint(1);
        this.m = new int[2];
        this.n = new int[2];
        this.o = new ArgbEvaluator();
        this.p = new RectF();
        Rect rect = new Rect();
        this.q = rect;
        this.y = new AtomicInteger(0);
        this.D = 48;
        this.G = 0;
        this.H = true;
        this.R = true;
        this.W = true;
        this.j0 = 0;
        this.l0 = 0;
        this.s0 = 1;
        this.t0 = 1.0f;
        this.A0 = false;
        this.B0 = true;
        this.C0 = true;
        this.M0 = 0;
        this.N0 = null;
        this.O0 = false;
        this.P0 = new k();
        this.Q0 = 16;
        this.r = context;
        cc2.c(this, false);
        if (Build.VERSION.SDK_INT >= 30) {
            this.L0 = true;
        }
        R(context, attributeSet);
        e0(context, attributeSet, i2, i3);
        setClipToPadding(false);
        setClipChildren(false);
        setWillNotDraw(false);
        S();
        setLayoutDirection(3);
        setSearchAnimateType(this.s0);
        setTouchDelegate(new TouchDelegate(rect, this.u));
        this.t.getSearchAutoComplete().addTextChangedListener(new l());
    }
}
