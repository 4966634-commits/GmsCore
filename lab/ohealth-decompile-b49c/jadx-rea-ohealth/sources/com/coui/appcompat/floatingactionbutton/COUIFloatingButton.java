package com.coui.appcompat.floatingactionbutton;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Outline;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.animation.PathInterpolator;
import android.widget.AbsListView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.motion.widget.Key;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;
import androidx.dynamicanimation.animation.DynamicAnimation;
import androidx.dynamicanimation.animation.SpringAnimation;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.floatingactionbutton.COUIFloatingButton;
import com.coui.appcompat.grid.COUIResponsiveUtils;
import com.google.android.material.R;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.oplus.aiunit.vision.dh2;
import com.oplus.aiunit.vision.dlo;
import com.oplus.aiunit.vision.nc2;
import com.oplus.aiunit.vision.o8i;
import com.oplus.aiunit.vision.th2;
import com.oplus.aiunit.vision.vd2;
import com.oplus.aiunit.vision.yd2;
import com.oplus.aiunit.vision.yg2;
import com.oplus.aiunit.vision.zb2;
import com.support.appcompat.R$attr;
import com.support.floatingactionbutton.R$color;
import com.support.floatingactionbutton.R$dimen;
import com.support.floatingactionbutton.R$id;
import com.support.floatingactionbutton.R$styleable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes9.dex */
public class COUIFloatingButton extends LinearLayout {
    public static final int[] j0 = {-16842910};
    public static final PathInterpolator k0 = new yd2();
    public static final PathInterpolator l0 = new yd2();
    public int A;
    public int B;
    public Runnable C;
    public ValueAnimator D;
    public PathInterpolator E;
    public PathInterpolator F;
    public PathInterpolator G;
    public PathInterpolator H;
    public PathInterpolator I;
    public PathInterpolator L;
    public boolean M;
    public boolean Q;
    public int R;
    public boolean W;
    public ValueAnimator d0;

    @Nullable
    public l e0;
    public l f0;
    public l g0;
    public n h0;
    public final RectF i;
    public float i0;
    public final Rect j;
    public final nc2 k;
    public vd2 l;
    public dh2 m;
    public yg2 n;
    public ShapeDrawable o;
    public int p;
    public int q;
    public float r;
    public final InstanceState s;
    public int t;
    public boolean u;
    public List<COUIFloatingButtonLabel> v;

    @Nullable
    public Drawable w;
    public AppCompatImageView x;
    public float y;
    public int z;

    public class a implements Animator.AnimatorListener {
        public final /* synthetic */ int i;
        public final /* synthetic */ boolean j;
        public final /* synthetic */ COUIFloatingButtonLabel k;
        public final /* synthetic */ int l;

        public a(int i, boolean z, COUIFloatingButtonLabel cOUIFloatingButtonLabel, int i2) {
            this.i = i;
            this.j = z;
            this.k = cOUIFloatingButtonLabel;
            this.l = i2;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.k.setTranslationY(COUIFloatingButton.this.O(this.i));
            this.k.getChildFloatingButton().setPivotX(this.k.getChildFloatingButton().getWidth() / 2.0f);
            this.k.getChildFloatingButton().setPivotY(this.k.getChildFloatingButton().getHeight() / 2.0f);
            this.k.setPivotX(r3.getWidth());
            this.k.setPivotY(r3.getHeight());
            if (COUIFloatingButton.this.W(this.i)) {
                COUIFloatingButton.this.s.mCOUIFloatingButtonAnimationIsRun = false;
            }
            COUIFloatingButton.this.i0(1);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (COUIFloatingButton.this.V(this.i)) {
                COUIFloatingButton.this.s.mCOUIFloatingButtonAnimationIsRun = true;
                COUIFloatingButton.this.setOnActionSelectedListener(null);
            }
            if (this.j) {
                COUIFloatingButton.this.Z(this.k, this.i, this.l, true);
            } else {
                COUIFloatingButton.this.Z(this.k, this.i, this.l, false);
            }
            COUIFloatingButton.this.i0(4);
        }
    }

    public class b implements Animator.AnimatorListener {
        public final /* synthetic */ ObjectAnimator i;

        public b(ObjectAnimator objectAnimator) {
            this.i = objectAnimator;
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
            this.i.start();
        }
    }

    public class c implements l {
        public c() {
        }

        @Override // com.coui.appcompat.floatingactionbutton.COUIFloatingButton.l
        public boolean a(COUIFloatingButtonItem cOUIFloatingButtonItem) {
            if (COUIFloatingButton.this.e0 == null) {
                return false;
            }
            boolean zA = COUIFloatingButton.this.e0.a(cOUIFloatingButtonItem);
            if (!zA) {
                COUIFloatingButton.this.G(false, 300);
            }
            return zA;
        }
    }

    public class d implements View.OnTouchListener {
        public d() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (COUIFloatingButton.this.isEnabled()) {
                int action = motionEvent.getAction();
                if (action == 0) {
                    COUIFloatingButton.this.k.c(COUIFloatingButton.this.x);
                    COUIFloatingButton.this.y();
                    COUIFloatingButton.this.n.h(true);
                } else if (action == 1 || action == 3) {
                    COUIFloatingButton.this.x(motionEvent);
                    COUIFloatingButton.this.n.h(false);
                }
            }
            return false;
        }
    }

    public class e implements View.OnClickListener {
        public e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (COUIFloatingButton.this.h0 != null) {
                COUIFloatingButton.this.h0.a();
            }
            COUIFloatingButton.this.P();
        }
    }

    public class f extends ViewOutlineProvider {
        public f() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            outline.setOval(0, 0, view.getWidth(), view.getHeight());
        }
    }

    public class g implements Animator.AnimatorListener {
        public g() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            COUIFloatingButton cOUIFloatingButton = COUIFloatingButton.this;
            cOUIFloatingButton.removeCallbacks(cOUIFloatingButton.C);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            COUIFloatingButton.this.s.mCOUIFloatingButtonAnimationIsRun = false;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            COUIFloatingButton.this.s.mCOUIFloatingButtonAnimationIsRun = true;
            COUIFloatingButton cOUIFloatingButton = COUIFloatingButton.this;
            cOUIFloatingButton.removeCallbacks(cOUIFloatingButton.C);
        }
    }

    public class h implements ValueAnimator.AnimatorUpdateListener {
        public h() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue("alpha")).floatValue();
            float fFloatValue2 = ((Float) valueAnimator.getAnimatedValue("scaleX")).floatValue();
            float fFloatValue3 = ((Float) valueAnimator.getAnimatedValue("scaleY")).floatValue();
            COUIFloatingButton.this.x.setAlpha(fFloatValue);
            COUIFloatingButton.this.x.setScaleX(fFloatValue2);
            COUIFloatingButton.this.x.setScaleY(fFloatValue3);
        }
    }

    public class i implements Animator.AnimatorListener {
        public i() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            COUIFloatingButton cOUIFloatingButton = COUIFloatingButton.this;
            cOUIFloatingButton.removeCallbacks(cOUIFloatingButton.C);
            COUIFloatingButton.this.x.setVisibility(8);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            COUIFloatingButton.this.x.setVisibility(0);
            COUIFloatingButton.this.s.mCOUIFloatingButtonAnimationIsRun = false;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            COUIFloatingButton.this.s.mCOUIFloatingButtonAnimationIsRun = true;
            COUIFloatingButton cOUIFloatingButton = COUIFloatingButton.this;
            cOUIFloatingButton.postDelayed(cOUIFloatingButton.C, 5000L);
        }
    }

    public class j implements Animator.AnimatorListener {
        public final /* synthetic */ int i;
        public final /* synthetic */ ObjectAnimator j;
        public final /* synthetic */ SpringAnimation k;
        public final /* synthetic */ COUIFloatingButtonLabel l;
        public final /* synthetic */ int m;

        public j(int i, ObjectAnimator objectAnimator, SpringAnimation springAnimation, COUIFloatingButtonLabel cOUIFloatingButtonLabel, int i2) {
            this.i = i;
            this.j = objectAnimator;
            this.k = springAnimation;
            this.l = cOUIFloatingButtonLabel;
            this.m = i2;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (COUIFloatingButton.this.V(this.i)) {
                COUIFloatingButton.this.s.mCOUIFloatingButtonAnimationIsRun = false;
                COUIFloatingButton cOUIFloatingButton = COUIFloatingButton.this;
                cOUIFloatingButton.setOnActionSelectedListener(cOUIFloatingButton.f0);
            }
            COUIFloatingButton.this.i0(2);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (COUIFloatingButton.this.W(this.i)) {
                COUIFloatingButton.this.s.mCOUIFloatingButtonAnimationIsRun = true;
                COUIFloatingButton.this.setOnActionSelectedListener(null);
            }
            this.j.start();
            this.k.animateToFinalPosition(0.0f);
            this.l.setVisibility(this.m);
            COUIFloatingButton.this.i0(3);
        }
    }

    public class k implements Runnable {
        public k() {
        }

        @Override // java.lang.Runnable
        public void run() {
            COUIFloatingButton.this.z();
        }

        public /* synthetic */ k(COUIFloatingButton cOUIFloatingButton, c cVar) {
            this();
        }
    }

    public interface l {
        boolean a(COUIFloatingButtonItem cOUIFloatingButtonItem);
    }

    public interface m {
    }

    public interface n {
        void a();
    }

    public COUIFloatingButton(Context context) {
        super(context);
        this.i = new RectF();
        this.j = new Rect();
        this.k = new nc2();
        this.p = 0;
        this.q = 0;
        this.r = 1.0f;
        this.s = new InstanceState();
        this.v = new ArrayList();
        this.w = null;
        this.E = new PathInterpolator(0.25f, 0.1f, 0.25f, 1.0f);
        this.F = new yd2();
        this.G = new PathInterpolator(0.25f, 0.1f, 0.25f, 1.0f);
        this.H = new PathInterpolator(0.25f, 0.1f, 0.25f, 1.0f);
        this.I = new PathInterpolator(0.25f, 0.1f, 0.25f, 1.0f);
        this.L = new PathInterpolator(0.25f, 0.1f, 0.25f, 1.0f);
        this.M = true;
        this.Q = true;
        this.W = true;
        this.d0 = null;
        this.g0 = new c();
        R(context, null);
    }

    public static int J(Context context, float f2) {
        return Math.round(TypedValue.applyDimension(1, f2, context.getResources().getDisplayMetrics()));
    }

    public static /* synthetic */ void a(COUIFloatingButton cOUIFloatingButton, View view, boolean z) {
        if (z) {
            cOUIFloatingButton.m.i();
        } else {
            cOUIFloatingButton.m.b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hide(@Nullable FloatingActionButton.OnVisibilityChangedListener onVisibilityChangedListener) {
        if (X()) {
            F();
            ViewCompat.animate(this.x).rotation(0.0f).setDuration(0L).start();
        }
    }

    public static boolean j0() {
        return th2.b(37, 2);
    }

    public final void A(COUIFloatingButtonLabel cOUIFloatingButtonLabel, int i2, int i3, int i4, boolean z) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) getLayoutParams();
        int iO = O(i3);
        if (z) {
            iO += marginLayoutParams.bottomMargin + this.x.getHeight();
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(cOUIFloatingButtonLabel, "translationY", iO);
        objectAnimatorOfFloat.setStartDelay(i2);
        objectAnimatorOfFloat.setDuration(i4);
        objectAnimatorOfFloat.setInterpolator(this.F);
        if (cOUIFloatingButtonLabel.getFloatingButtonLabelText().getText() != "") {
            if (Y()) {
                cOUIFloatingButtonLabel.getFloatingButtonLabelBackground().setPivotX(0.0f);
                cOUIFloatingButtonLabel.getFloatingButtonLabelBackground().setPivotY(cOUIFloatingButtonLabel.getFloatingButtonLabelBackground().getHeight());
            } else {
                cOUIFloatingButtonLabel.getFloatingButtonLabelBackground().setPivotX(cOUIFloatingButtonLabel.getFloatingButtonLabelBackground().getWidth());
                cOUIFloatingButtonLabel.getFloatingButtonLabelBackground().setPivotY(cOUIFloatingButtonLabel.getFloatingButtonLabelBackground().getHeight());
            }
        }
        objectAnimatorOfFloat.addListener(new a(i3, z, cOUIFloatingButtonLabel, i4));
        objectAnimatorOfFloat.start();
    }

    public final void B(COUIFloatingButtonLabel cOUIFloatingButtonLabel, int i2, int i3, int i4) {
        AnimatorSet animatorSet = new AnimatorSet();
        SpringAnimation springAnimation = new SpringAnimation(cOUIFloatingButtonLabel, DynamicAnimation.TRANSLATION_Y, 0.0f);
        springAnimation.getSpring().setStiffness(500.0f);
        springAnimation.getSpring().setDampingRatio(0.8f);
        springAnimation.setStartVelocity(0.0f);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(cOUIFloatingButtonLabel.getChildFloatingButton(), "scaleX", 0.6f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(cOUIFloatingButtonLabel.getChildFloatingButton(), "scaleY", 0.6f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(cOUIFloatingButtonLabel.getFloatingButtonLabelBackground(), "scaleX", 0.6f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(cOUIFloatingButtonLabel.getFloatingButtonLabelBackground(), "scaleY", 0.6f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(cOUIFloatingButtonLabel.getChildFloatingButton(), "alpha", 0.0f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(cOUIFloatingButtonLabel.getFloatingButtonLabelBackground(), "alpha", 0.0f, 1.0f);
        objectAnimatorOfFloat6.setInterpolator(this.E);
        objectAnimatorOfFloat6.setDuration(350L);
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat5, objectAnimatorOfFloat3, objectAnimatorOfFloat4);
        animatorSet.setInterpolator(this.E);
        animatorSet.setDuration(300L);
        animatorSet.setStartDelay(i2);
        if (cOUIFloatingButtonLabel.getFloatingButtonLabelText().getText() != "") {
            if (Y()) {
                cOUIFloatingButtonLabel.getFloatingButtonLabelBackground().setPivotX(0.0f);
                cOUIFloatingButtonLabel.getFloatingButtonLabelBackground().setPivotY(0.0f);
            } else {
                cOUIFloatingButtonLabel.getFloatingButtonLabelBackground().setPivotX(cOUIFloatingButtonLabel.getFloatingButtonLabelBackground().getWidth());
                cOUIFloatingButtonLabel.getFloatingButtonLabelBackground().setPivotY(0.0f);
            }
        }
        animatorSet.addListener(new j(i3, objectAnimatorOfFloat6, springAnimation, cOUIFloatingButtonLabel, i4));
        animatorSet.start();
    }

    public ValueAnimator C(Animator.AnimatorListener animatorListener) {
        ViewCompat.animate(this.x).cancel();
        ValueAnimator valueAnimatorOfPropertyValuesHolder = ValueAnimator.ofPropertyValuesHolder(PropertyValuesHolder.ofFloat("alpha", this.x.getAlpha(), 0.0f), PropertyValuesHolder.ofFloat("scaleX", this.x.getScaleX(), 0.6f), PropertyValuesHolder.ofFloat("scaleY", this.x.getScaleY(), 0.6f));
        this.D = valueAnimatorOfPropertyValuesHolder;
        valueAnimatorOfPropertyValuesHolder.setInterpolator(k0);
        this.D.setDuration(350L);
        this.D.addListener(animatorListener);
        this.D.addUpdateListener(new h());
        return this.D;
    }

    @Deprecated
    public ValueAnimator D() {
        return C(new i());
    }

    public final void E() {
        ValueAnimator valueAnimator = this.D;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            return;
        }
        this.D.cancel();
    }

    public void F() {
        k0(false, true, 300, false);
    }

    public void G(boolean z, int i2) {
        k0(false, z, i2, false);
    }

    public void H(boolean z, int i2, boolean z2) {
        k0(false, z, i2, z2);
    }

    public final AppCompatImageView I() throws Resources.NotFoundException {
        AppCompatImageView appCompatImageView = new AppCompatImageView(getContext());
        int dimensionPixelSize = getResources().getDimensionPixelSize(R$dimen.coui_floating_button_item_stroke_width);
        int i2 = this.R;
        if (i2 > 0) {
            this.t = i2;
        } else {
            this.t = getResources().getDimensionPixelSize(R$dimen.coui_floating_button_size);
        }
        int i3 = this.t;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(i3, i3);
        RectF rectF = this.i;
        int i4 = this.t;
        rectF.set(0.0f, 0.0f, i4, i4);
        layoutParams.gravity = GravityCompat.END;
        int iJ = J(getContext(), 0.0f);
        J(getContext(), 8.0f);
        layoutParams.setMargins(iJ, 0, iJ, 0);
        appCompatImageView.setId(R$id.coui_floating_button_main_fab);
        appCompatImageView.setLayoutParams(layoutParams);
        appCompatImageView.setPaddingRelative(dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize);
        appCompatImageView.setScaleType(ImageView.ScaleType.CENTER);
        appCompatImageView.setClickable(true);
        appCompatImageView.setFocusable(true);
        return appCompatImageView;
    }

    public final COUIFloatingButtonLabel K(int i2) {
        if (i2 < this.v.size()) {
            return this.v.get(i2);
        }
        return null;
    }

    @Nullable
    public final COUIFloatingButtonLabel L(int i2) {
        for (COUIFloatingButtonLabel cOUIFloatingButtonLabel : this.v) {
            if (cOUIFloatingButtonLabel.getId() == i2) {
                return cOUIFloatingButtonLabel;
            }
        }
        return null;
    }

    public final void M(View view) {
        view.getGlobalVisibleRect(this.j);
        float fWidth = this.j.width() / view.getScaleX();
        int iWidth = (int) ((fWidth - this.j.width()) * (view.getPivotX() / fWidth));
        float fHeight = this.j.height() / view.getScaleY();
        int iHeight = (int) ((fHeight - this.j.height()) * (view.getPivotY() / fHeight));
        Rect rect = this.j;
        rect.set(rect.left - iWidth, rect.top - iHeight, rect.right + iWidth, rect.bottom + iHeight);
    }

    public final int N(int i2) {
        return this.v.size() - i2;
    }

    public final int O(int i2) {
        if (i2 < 0 || i2 >= this.v.size()) {
            return 0;
        }
        return J(getContext(), (i2 * 72) + 88);
    }

    public final void P() {
        if (X()) {
            F();
        } else {
            a0();
        }
    }

    public boolean Q() {
        return this.v.size() > 0;
    }

    public final void R(Context context, @Nullable AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUIFloatingButton, 0, 0);
        this.M = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIFloatingButton_fabNeedElevation, true);
        this.Q = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIFloatingButton_fabNeedVibrate, true);
        this.R = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUIFloatingButton_fabButtonSize, 0);
        this.W = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIFloatingButton_fabScaleAnimation, true);
        this.i0 = typedArrayObtainStyledAttributes.getFloat(R$styleable.COUIFloatingButton_fabTranslateEnhancementRatio, 0.0f);
        this.x = I();
        f fVar = new f();
        if (this.M) {
            o8i.c(this.x, getResources().getDimensionPixelOffset(com.support.appcompat.R$dimen.support_shadow_size_level_three), getResources().getColor(R$color.coui_floating_button_elevation_color));
        }
        this.x.setOutlineProvider(fVar);
        this.x.setClipToOutline(true);
        this.x.setDefaultFocusHighlightEnabled(false);
        ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
        this.o = shapeDrawable;
        shapeDrawable.getPaint().setColor(zb2.b(getContext(), R$attr.couiColorPrimary, 0));
        this.o.setBounds(0, 0, (int) this.i.width(), (int) this.i.height());
        vd2 vd2Var = new vd2(context, 0);
        this.l = vd2Var;
        RectF rectF = this.i;
        vd2Var.D(rectF, rectF.width() / 2.0f, this.i.height() / 2.0f);
        dh2 dh2Var = new dh2(context);
        this.m = dh2Var;
        RectF rectF2 = this.i;
        dh2Var.w(rectF2, rectF2.width() / 2.0f, this.i.height() / 2.0f);
        View view = new View(getContext());
        int i2 = this.t;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(i2, i2);
        view.setBackground(this.m);
        view.setFocusable(false);
        yg2 yg2Var = new yg2(new Drawable[]{this.o, this.l});
        this.n = yg2Var;
        yg2Var.c(this.x, 2);
        this.x.setBackground(this.n);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.gravity = GravityCompat.END;
        FrameLayout frameLayout = new FrameLayout(getContext());
        frameLayout.setClipChildren(false);
        frameLayout.addView(this.x);
        frameLayout.addView(view, layoutParams);
        addView(frameLayout, layoutParams2);
        setClipChildren(false);
        setClipToPadding(false);
        setFocusable(false);
        this.x.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.oplus.aiunit.vision.mc2
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view2, boolean z) {
                COUIFloatingButton.a(this.i, view2, z);
            }
        });
        this.C = new k(this, null);
        this.B = ResourcesCompat.getColor(context.getResources(), R$color.coui_floating_button_disabled_color, context.getTheme());
        try {
            try {
                this.u = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIFloatingButton_fabExpandAnimationEnable, true);
                int resourceId = typedArrayObtainStyledAttributes.getResourceId(R$styleable.COUIFloatingButton_mainFloatingButtonSrc, Integer.MIN_VALUE);
                if (resourceId != Integer.MIN_VALUE) {
                    setMainFabDrawable(AppCompatResources.getDrawable(getContext(), resourceId));
                }
                h0();
                setMainFloatingButtonBackgroundColor(typedArrayObtainStyledAttributes.getColorStateList(R$styleable.COUIFloatingButton_mainFloatingButtonBackgroundColor));
                setFloatingButtonExpandEnable(this.u);
                setEnabled(typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIFloatingButton_android_enabled, isEnabled()));
                typedArrayObtainStyledAttributes.recycle();
            } catch (Exception e2) {
                Log.e("COUIFloatingButton", "Failure setting FabWithLabelView icon" + e2.getMessage());
                typedArrayObtainStyledAttributes.recycle();
            }
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    public boolean S(int i2) {
        if (i2 >= 0 && i2 < this.v.size()) {
            if (O(i2) + ((ViewGroup.MarginLayoutParams) getLayoutParams()).bottomMargin + this.x.getHeight() <= this.z + this.A) {
                return true;
            }
        }
        return false;
    }

    public boolean T() {
        return this.s.mCOUIFloatingButtonAnimationIsRun;
    }

    public final boolean U(int i2, int i3) {
        M(this.x);
        return this.j.contains(i2, i3);
    }

    public final boolean V(int i2) {
        COUIFloatingButtonLabel cOUIFloatingButtonLabelK = K(i2);
        return cOUIFloatingButtonLabelK != null && indexOfChild(cOUIFloatingButtonLabelK) == this.v.size() - 1;
    }

    public final boolean W(int i2) {
        COUIFloatingButtonLabel cOUIFloatingButtonLabelK = K(i2);
        return cOUIFloatingButtonLabelK != null && indexOfChild(cOUIFloatingButtonLabelK) == 0;
    }

    public boolean X() {
        return this.s.mCOUIFloatingButtonMenuIsOpen;
    }

    public final boolean Y() {
        return getLayoutDirection() == 1;
    }

    public final void Z(COUIFloatingButtonLabel cOUIFloatingButtonLabel, int i2, int i3, boolean z) {
        AnimatorSet animatorSet = new AnimatorSet();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(cOUIFloatingButtonLabel.getChildFloatingButton(), "scaleX", 1.0f, 0.6f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(cOUIFloatingButtonLabel.getChildFloatingButton(), "scaleY", 1.0f, 0.6f);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(cOUIFloatingButtonLabel.getFloatingButtonLabelBackground(), "scaleX", 1.0f, 0.6f);
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(cOUIFloatingButtonLabel.getFloatingButtonLabelBackground(), "scaleY", 1.0f, 0.6f);
        ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(cOUIFloatingButtonLabel.getChildFloatingButton(), "alpha", 1.0f, 0.0f);
        ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(cOUIFloatingButtonLabel.getFloatingButtonLabelBackground(), "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat6.setInterpolator(this.H);
        objectAnimatorOfFloat6.setDuration(200L);
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat5, objectAnimatorOfFloat4, objectAnimatorOfFloat3);
        animatorSet.setInterpolator(this.F);
        animatorSet.setDuration(i3);
        animatorSet.addListener(new b(objectAnimatorOfFloat6));
        animatorSet.start();
    }

    public void a0() {
        k0(true, true, 300, false);
    }

    public final void b0() {
        if (this.Q) {
            performHapticFeedback(302);
        }
    }

    @Nullable
    public final COUIFloatingButtonItem c0(@Nullable COUIFloatingButtonLabel cOUIFloatingButtonLabel, @Nullable Iterator<COUIFloatingButtonLabel> it, boolean z) {
        if (cOUIFloatingButtonLabel == null) {
            return null;
        }
        COUIFloatingButtonItem floatingButtonItem = cOUIFloatingButtonLabel.getFloatingButtonItem();
        if (it != null) {
            it.remove();
        } else {
            this.v.remove(cOUIFloatingButtonLabel);
        }
        removeView(cOUIFloatingButtonLabel);
        return floatingButtonItem;
    }

    public void d0() {
        Iterator<COUIFloatingButtonLabel> it = this.v.iterator();
        while (it.hasNext()) {
            c0(it.next(), it, true);
        }
    }

    @Nullable
    public COUIFloatingButtonLabel e0(@Nullable COUIFloatingButtonItem cOUIFloatingButtonItem, COUIFloatingButtonItem cOUIFloatingButtonItem2) {
        COUIFloatingButtonLabel cOUIFloatingButtonLabelL;
        int iIndexOf;
        if (cOUIFloatingButtonItem == null || (cOUIFloatingButtonLabelL = L(cOUIFloatingButtonItem.getFloatingButtonItemLocation())) == null || (iIndexOf = this.v.indexOf(cOUIFloatingButtonLabelL)) < 0) {
            return null;
        }
        int visibility = cOUIFloatingButtonLabelL.getVisibility();
        c0(L(cOUIFloatingButtonItem2.getFloatingButtonItemLocation()), null, false);
        c0(L(cOUIFloatingButtonItem.getFloatingButtonItemLocation()), null, false);
        return v(cOUIFloatingButtonItem2, iIndexOf, false, visibility);
    }

    public ObjectAnimator f0(boolean z) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.x, Key.ROTATION, this.y, 0.0f);
        objectAnimatorOfFloat.setInterpolator(this.L);
        objectAnimatorOfFloat.setDuration(z ? 250L : 300L);
        return objectAnimatorOfFloat;
    }

    public void g0(View view, float f2, boolean z) {
        this.y = f2;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.x, Key.ROTATION, 0.0f, f2);
        objectAnimatorOfFloat.setInterpolator(this.I);
        objectAnimatorOfFloat.setDuration(z ? 250L : 300L);
        objectAnimatorOfFloat.start();
    }

    @NonNull
    public ArrayList<COUIFloatingButtonItem> getActionItems() {
        ArrayList<COUIFloatingButtonItem> arrayList = new ArrayList<>(this.v.size());
        Iterator<COUIFloatingButtonLabel> it = this.v.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getFloatingButtonItem());
        }
        return arrayList;
    }

    public AppCompatImageView getMainFloatingButton() {
        return this.x;
    }

    public ColorStateList getMainFloatingButtonBackgroundColor() {
        return this.s.mMainCOUIFloatingButtonBackgroundColor;
    }

    public Bundle getSeamlessViewBundle() {
        return this.k.b();
    }

    public final void h0() throws Resources.NotFoundException {
        setOrientation(1);
        Iterator<COUIFloatingButtonLabel> it = this.v.iterator();
        while (it.hasNext()) {
            it.next().setOrientation(0);
        }
        G(false, 300);
        ArrayList<COUIFloatingButtonItem> actionItems = getActionItems();
        d0();
        w(actionItems);
    }

    public final boolean i0(int i2) {
        int i3 = this.p;
        if (i3 != -1) {
            if (i3 != 0) {
                if (i3 != 1) {
                    if (i3 != 2) {
                        if (i3 != 3) {
                            if (i3 == 4 && i2 == 1) {
                                this.p = i2;
                            }
                        } else if (i2 == 2) {
                            this.p = i2;
                        }
                    } else if (i2 == 4 || i2 == -1) {
                        this.p = i2;
                    }
                } else if (i2 == 3 || i2 == -1 || i2 == 0) {
                    this.p = i2;
                }
            } else if (i2 == -1 || i2 == 1) {
                this.p = i2;
            }
        } else if (i2 == 0 || i2 == 1) {
            this.p = i2;
        }
        return i2 == this.p;
    }

    public final void k0(boolean z, boolean z2, int i2, boolean z3) {
        if (this.M) {
            if (z && this.v.isEmpty()) {
                z = false;
            }
            if (X() == z || T()) {
                return;
            }
            n0(z, z2, i2, z3);
            l0(z2, z3);
        }
    }

    public final void l0(boolean z, boolean z2) {
        if (X()) {
            g0(this.x, 45.0f, z2);
            return;
        }
        f0(z2).start();
        Drawable drawable = this.w;
        if (drawable != null) {
            this.x.setImageDrawable(drawable);
        }
    }

    public final void m0() {
        ColorStateList mainFloatingButtonBackgroundColor = getMainFloatingButtonBackgroundColor();
        if (mainFloatingButtonBackgroundColor == null || mainFloatingButtonBackgroundColor == ColorStateList.valueOf(Integer.MIN_VALUE)) {
            this.o.getPaint().setColor(isEnabled() ? zb2.b(getContext(), R$attr.couiColorPrimary, 0) : this.B);
        } else {
            this.o.getPaint().setColor(isEnabled() ? mainFloatingButtonBackgroundColor.getDefaultColor() : mainFloatingButtonBackgroundColor.getColorForState(j0, this.B));
        }
    }

    public final void n0(boolean z, boolean z2, int i2, boolean z3) {
        COUIFloatingButton cOUIFloatingButton;
        int i3;
        boolean z4;
        int size = this.v.size();
        if (z) {
            for (int i4 = 0; i4 < size; i4++) {
                int i5 = (size - 1) - i4;
                COUIFloatingButtonLabel cOUIFloatingButtonLabel = this.v.get(i5);
                if (this.z != 0) {
                    if (S(i5)) {
                        cOUIFloatingButtonLabel.setVisibility(0);
                        if (z2) {
                            B(cOUIFloatingButtonLabel, i4 * 50, i5, 0);
                        }
                    } else {
                        cOUIFloatingButtonLabel.setVisibility(8);
                        if (z2) {
                            B(cOUIFloatingButtonLabel, i4 * 50, i5, 8);
                        }
                    }
                } else if (z2) {
                    B(cOUIFloatingButtonLabel, i4 * 50, i5, 0);
                }
            }
            this.s.mCOUIFloatingButtonMenuIsOpen = true;
            return;
        }
        int i6 = 0;
        while (i6 < size) {
            COUIFloatingButtonLabel cOUIFloatingButtonLabel2 = this.v.get(i6);
            if (z2) {
                cOUIFloatingButton = this;
                i3 = i2;
                z4 = z3;
                cOUIFloatingButton.A(cOUIFloatingButtonLabel2, i6 * 50, i6, i3, z4);
            } else {
                cOUIFloatingButton = this;
                i3 = i2;
                z4 = z3;
            }
            i6++;
            this = cOUIFloatingButton;
            i2 = i3;
            z3 = z4;
        }
        COUIFloatingButton cOUIFloatingButton2 = this;
        cOUIFloatingButton2.l.H(false, false, true);
        cOUIFloatingButton2.s.mCOUIFloatingButtonMenuIsOpen = false;
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (this.R <= 0) {
            Context contextCreateConfigurationContext = getContext().createConfigurationContext(configuration);
            if (COUIResponsiveUtils.isSmallScreenDp(configuration.screenWidthDp)) {
                this.t = contextCreateConfigurationContext.getResources().getDimensionPixelOffset(R$dimen.coui_floating_button_normal_size);
            } else {
                this.t = contextCreateConfigurationContext.getResources().getDimensionPixelOffset(R$dimen.coui_floating_button_large_size);
            }
            ViewGroup.LayoutParams layoutParams = this.x.getLayoutParams();
            int i2 = this.t;
            layoutParams.width = i2;
            layoutParams.height = i2;
            this.x.setLayoutParams(layoutParams);
            RectF rectF = this.i;
            int i3 = this.t;
            rectF.set(0.0f, 0.0f, i3, i3);
            vd2 vd2Var = this.l;
            RectF rectF2 = this.i;
            vd2Var.D(rectF2, rectF2.width() / 2.0f, this.i.height() / 2.0f);
            dh2 dh2Var = this.m;
            RectF rectF3 = this.i;
            dh2Var.w(rectF3, rectF3.width() / 2.0f, this.i.height() / 2.0f);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        nc2 nc2Var = this.k;
        if (nc2Var != null) {
            nc2Var.a();
        }
    }

    @Nullable
    public COUIFloatingButtonLabel s(COUIFloatingButtonItem cOUIFloatingButtonItem) {
        return t(cOUIFloatingButtonItem, this.v.size());
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        getMainFloatingButton().setEnabled(z);
        if (z) {
            this.x.setAlpha(1.0f);
            i0(this.q);
        } else {
            this.x.setAlpha(0.3f);
            this.q = this.p;
            i0(-1);
        }
    }

    public void setFloatingButtonClickListener(n nVar) {
        this.h0 = nVar;
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public void setFloatingButtonExpandEnable(boolean z) {
        if (z) {
            this.x.setOnTouchListener(new d());
        }
        this.x.setOnClickListener(new e());
    }

    public void setIsFloatingButtonExpandEnable(boolean z) {
        this.u = z;
        if (z) {
            i0(1);
        } else {
            i0(0);
        }
    }

    public void setMainFabDrawable(@Nullable Drawable drawable) {
        this.w = drawable;
        l0(false, false);
    }

    public void setMainFloatingButtonBackgroundColor(ColorStateList colorStateList) {
        this.s.mMainCOUIFloatingButtonBackgroundColor = colorStateList;
        if (colorStateList != null) {
            this.s.mShadowColor = colorStateList.getDefaultColor();
            if (this.M) {
                o8i.d(this.x, getResources().getDimensionPixelOffset(com.support.appcompat.R$dimen.support_shadow_size_level_three), getResources().getColor(R$color.coui_floating_button_elevation_color), this.s.mShadowColor);
            }
        }
        m0();
    }

    public void setOnActionSelectedListener(@Nullable l lVar) {
        this.e0 = lVar;
        if (lVar != null) {
            this.f0 = lVar;
        }
        for (int i2 = 0; i2 < this.v.size(); i2++) {
            this.v.get(i2).setOnActionSelectedListener(this.g0);
        }
    }

    public void setOnChangeListener(@Nullable m mVar) {
    }

    public void setScaleAnimation(boolean z) {
        this.W = z;
    }

    @Nullable
    public COUIFloatingButtonLabel t(COUIFloatingButtonItem cOUIFloatingButtonItem, int i2) {
        return u(cOUIFloatingButtonItem, i2, true);
    }

    public COUIFloatingButtonLabel u(COUIFloatingButtonItem cOUIFloatingButtonItem, int i2, boolean z) {
        return v(cOUIFloatingButtonItem, i2, z, 0);
    }

    @Nullable
    public COUIFloatingButtonLabel v(COUIFloatingButtonItem cOUIFloatingButtonItem, int i2, boolean z, int i3) throws Resources.NotFoundException {
        COUIFloatingButtonLabel cOUIFloatingButtonLabelL = L(cOUIFloatingButtonItem.getFloatingButtonItemLocation());
        if (cOUIFloatingButtonLabelL != null) {
            return e0(cOUIFloatingButtonLabelL.getFloatingButtonItem(), cOUIFloatingButtonItem);
        }
        COUIFloatingButtonLabel cOUIFloatingButtonLabelCreateFabWithLabelView = cOUIFloatingButtonItem.createFabWithLabelView(getContext());
        cOUIFloatingButtonLabelCreateFabWithLabelView.setMainButtonSize(this.R);
        cOUIFloatingButtonLabelCreateFabWithLabelView.setOrientation(getOrientation() == 1 ? 0 : 1);
        cOUIFloatingButtonLabelCreateFabWithLabelView.setOnActionSelectedListener(this.g0);
        cOUIFloatingButtonLabelCreateFabWithLabelView.setVisibility(i3);
        int iN = N(i2);
        if (i2 == 0) {
            cOUIFloatingButtonLabelCreateFabWithLabelView.setPaddingRelative(getPaddingStart(), getPaddingTop(), getPaddingEnd(), getResources().getDimensionPixelSize(R$dimen.coui_floating_button_item_first_bottom_margin));
            addView(cOUIFloatingButtonLabelCreateFabWithLabelView, iN);
        } else {
            cOUIFloatingButtonLabelCreateFabWithLabelView.setPaddingRelative(getPaddingStart(), getPaddingTop(), getPaddingEnd(), getResources().getDimensionPixelSize(R$dimen.coui_floating_button_item_normal_bottom_margin));
            addView(cOUIFloatingButtonLabelCreateFabWithLabelView, iN);
        }
        this.v.add(i2, cOUIFloatingButtonLabelCreateFabWithLabelView);
        A(cOUIFloatingButtonLabelCreateFabWithLabelView, 0, i2, 300, false);
        return cOUIFloatingButtonLabelCreateFabWithLabelView;
    }

    public Collection<COUIFloatingButtonLabel> w(Collection<COUIFloatingButtonItem> collection) {
        ArrayList arrayList = new ArrayList();
        Iterator<COUIFloatingButtonItem> it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(s(it.next()));
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void x(MotionEvent motionEvent) {
        ValueAnimator valueAnimator = this.d0;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.d0.cancel();
        }
        int i2 = this.p;
        if (i2 == 0 || i2 == 1) {
            if (!U((int) motionEvent.getRawX(), (int) motionEvent.getRawY())) {
                this.l.H(false, false, true);
            }
        } else if (i2 != 2) {
            if (i2 != 4) {
                return;
            }
            if (!U((int) motionEvent.getRawX(), (int) motionEvent.getRawY())) {
            }
        } else if (U((int) motionEvent.getRawX(), (int) motionEvent.getRawY())) {
            F();
            this.l.H(false, false, true);
        }
        ValueAnimator valueAnimator2 = this.d0;
        if (valueAnimator2 != null) {
            valueAnimator2.start();
        }
    }

    public final void y() {
        b0();
        ValueAnimator valueAnimator = this.d0;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.d0.cancel();
        }
        int i2 = this.p;
        if (i2 == 0 || i2 == 1) {
            if (Q()) {
                this.l.H(true, true, true);
            }
        } else if (i2 != 2 && i2 != 3 && i2 != 4) {
            return;
        }
        ValueAnimator valueAnimator2 = this.d0;
        if (valueAnimator2 != null) {
            valueAnimator2.start();
        }
    }

    public void z() {
        ViewCompat.animate(this.x).cancel();
        E();
        this.x.setVisibility(0);
        this.x.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setInterpolator(k0).setDuration(350L).setListener(new g());
    }

    public static class COUIFloatingButtonBehavior extends CoordinatorLayout.Behavior<View> {

        @Nullable
        public Rect i;

        @Nullable
        public FloatingActionButton.OnVisibilityChangedListener j;
        public boolean k;

        public COUIFloatingButtonBehavior() {
            this.k = true;
        }

        public static boolean isBottomSheet(@NonNull View view) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams instanceof CoordinatorLayout.LayoutParams) {
                return ((CoordinatorLayout.LayoutParams) layoutParams).getBehavior() instanceof BottomSheetBehavior;
            }
            return false;
        }

        public final int a(AppBarLayout appBarLayout) {
            int minimumHeight = ViewCompat.getMinimumHeight(appBarLayout);
            if (minimumHeight != 0) {
                return minimumHeight * 2;
            }
            int childCount = appBarLayout.getChildCount();
            if (childCount >= 1) {
                return ViewCompat.getMinimumHeight(appBarLayout.getChildAt(childCount - 1)) * 2;
            }
            return 0;
        }

        public void b(View view) {
            if (view instanceof FloatingActionButton) {
                ((FloatingActionButton) view).hide(this.j);
            } else if (view instanceof COUIFloatingButton) {
                ((COUIFloatingButton) view).hide(this.j);
            } else {
                view.setVisibility(4);
            }
        }

        public final boolean c(View view, View view2) {
            return this.k && ((CoordinatorLayout.LayoutParams) view2.getLayoutParams()).getAnchorId() == view.getId() && view2.getVisibility() == 0;
        }

        public void d(View view) {
            if (view instanceof FloatingActionButton) {
                ((FloatingActionButton) view).show(this.j);
            } else if (view instanceof COUIFloatingButton) {
                view.setVisibility(0);
            } else {
                view.setVisibility(0);
            }
        }

        public final boolean e(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view) {
            if (!c(appBarLayout, view)) {
                return false;
            }
            if (this.i == null) {
                this.i = new Rect();
            }
            Rect rect = this.i;
            dlo.a(coordinatorLayout, appBarLayout, rect);
            if (rect.bottom <= a(appBarLayout)) {
                view.setVisibility(8);
                return true;
            }
            view.setVisibility(0);
            return true;
        }

        public final boolean f(View view, View view2) {
            if (!c(view, view2)) {
                return false;
            }
            if (view.getTop() < (view2.getHeight() / 2) + ((ViewGroup.MarginLayoutParams) ((CoordinatorLayout.LayoutParams) view2.getLayoutParams())).topMargin) {
                b(view2);
                return true;
            }
            d(view2);
            return true;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        public void onAttachedToLayoutParams(@NonNull CoordinatorLayout.LayoutParams layoutParams) {
            if (layoutParams.dodgeInsetEdges == 0) {
                layoutParams.dodgeInsetEdges = 80;
            }
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        public boolean onDependentViewChanged(CoordinatorLayout coordinatorLayout, View view, View view2) {
            if (view2 instanceof AppBarLayout) {
                e(coordinatorLayout, (AppBarLayout) view2, view);
                return false;
            }
            if (!isBottomSheet(view2)) {
                return false;
            }
            f(view2, view);
            return false;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        public boolean onLayoutChild(CoordinatorLayout coordinatorLayout, View view, int i) {
            List<View> dependencies = coordinatorLayout.getDependencies(view);
            int size = dependencies.size();
            for (int i2 = 0; i2 < size; i2++) {
                View view2 = dependencies.get(i2);
                if (!(view2 instanceof AppBarLayout)) {
                    if (isBottomSheet(view2) && f(view2, view)) {
                        break;
                    }
                } else {
                    if (e(coordinatorLayout, (AppBarLayout) view2, view)) {
                        break;
                    }
                }
            }
            coordinatorLayout.onLayoutChild(view, i);
            return true;
        }

        @VisibleForTesting
        public void setInternalAutoHideListener(@Nullable FloatingActionButton.OnVisibilityChangedListener onVisibilityChangedListener) {
            this.j = onVisibilityChangedListener;
        }

        public COUIFloatingButtonBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.FloatingActionButton_Behavior_Layout);
            this.k = typedArrayObtainStyledAttributes.getBoolean(R.styleable.FloatingActionButton_Behavior_Layout_behavior_autoHide, true);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public static class ScrollViewBehavior extends COUIFloatingButtonBehavior {
        public ValueAnimator l;
        public boolean m;

        public class a extends RecyclerView.OnScrollListener {
            public final /* synthetic */ View a;

            public a(View view) {
                this.a = view;
            }

            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public void onScrollStateChanged(@NonNull RecyclerView recyclerView, int i) {
                super.onScrollStateChanged(recyclerView, i);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public void onScrolled(@NonNull RecyclerView recyclerView, int i, int i2) {
                super.onScrolled(recyclerView, i, i2);
                View view = this.a;
                if (view instanceof COUIFloatingButton) {
                    ScrollViewBehavior.this.h((COUIFloatingButton) view, i2);
                }
            }
        }

        public ScrollViewBehavior() {
            this.l = new ObjectAnimator();
            this.m = false;
        }

        public final void h(COUIFloatingButton cOUIFloatingButton, int i) {
            if (i <= 10 || cOUIFloatingButton.getVisibility() != 0) {
                if (i < -10) {
                    cOUIFloatingButton.z();
                    return;
                }
                return;
            }
            if (!cOUIFloatingButton.X() || this.l.isRunning()) {
                if (this.l.isRunning()) {
                    return;
                }
                ValueAnimator valueAnimatorD = cOUIFloatingButton.D();
                this.l = valueAnimatorD;
                valueAnimatorD.start();
                return;
            }
            AnimatorSet animatorSet = new AnimatorSet();
            ValueAnimator valueAnimatorD2 = cOUIFloatingButton.D();
            this.l = valueAnimatorD2;
            animatorSet.playTogether(valueAnimatorD2, cOUIFloatingButton.f0(true));
            animatorSet.setDuration(150L);
            cOUIFloatingButton.H(true, 250, true);
            animatorSet.start();
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        public void onNestedPreScroll(@NonNull CoordinatorLayout coordinatorLayout, @NonNull View view, @NonNull View view2, int i, int i2, @NonNull int[] iArr, int i3) {
            super.onNestedPreScroll(coordinatorLayout, view, view2, i, i2, iArr, i3);
            if (view instanceof COUIFloatingButton) {
                h((COUIFloatingButton) view, i2);
            }
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        public boolean onStartNestedScroll(@NonNull CoordinatorLayout coordinatorLayout, @NonNull View view, @NonNull View view2, @NonNull View view3, int i, int i2) {
            if (view3 instanceof RecyclerView) {
                RecyclerView recyclerView = (RecyclerView) view3;
                int itemCount = recyclerView.getAdapter().getItemCount();
                if (recyclerView.getChildCount() != 0 && itemCount != 0 && !this.m) {
                    recyclerView.addOnScrollListener(new a(view));
                    this.m = true;
                }
                return false;
            }
            if (view3 instanceof AbsListView) {
                AbsListView absListView = (AbsListView) view3;
                int count = absListView.getCount();
                int childCount = absListView.getChildCount();
                View childAt = absListView.getChildAt(0);
                int top = view3.getTop() - view3.getPaddingTop();
                int bottom = view3.getBottom() - view3.getPaddingBottom();
                View childAt2 = absListView.getChildAt(childCount - 1);
                if (childCount > 0 && count > 0) {
                    if (absListView.getFirstVisiblePosition() == 0 && childAt.getTop() >= (-top)) {
                        return false;
                    }
                    if (childAt2 != null && absListView.getLastVisiblePosition() == count - 1 && childAt2.getBottom() <= bottom) {
                        return false;
                    }
                }
            }
            return true;
        }

        public ScrollViewBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.l = new ObjectAnimator();
            this.m = false;
        }
    }

    public static class InstanceState implements Parcelable {
        public static final Parcelable.Creator<InstanceState> CREATOR = new a();
        private boolean mCOUIFloatingButtonAnimationIsRun;
        private ArrayList<COUIFloatingButtonItem> mCOUIFloatingButtonItems;
        private boolean mCOUIFloatingButtonMenuIsOpen;
        private ColorStateList mMainCOUIFloatingButtonBackgroundColor;
        private int mShadowColor;
        private boolean mUseReverseAnimationOnClose;

        public class a implements Parcelable.Creator<InstanceState> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public InstanceState createFromParcel(Parcel parcel) {
                return new InstanceState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public InstanceState[] newArray(int i) {
                return new InstanceState[i];
            }
        }

        public InstanceState() {
            this.mCOUIFloatingButtonMenuIsOpen = false;
            this.mCOUIFloatingButtonAnimationIsRun = false;
            this.mMainCOUIFloatingButtonBackgroundColor = ColorStateList.valueOf(Integer.MIN_VALUE);
            this.mUseReverseAnimationOnClose = false;
            this.mCOUIFloatingButtonItems = new ArrayList<>();
            this.mShadowColor = -1;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeByte(this.mCOUIFloatingButtonMenuIsOpen ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.mCOUIFloatingButtonAnimationIsRun ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.mUseReverseAnimationOnClose ? (byte) 1 : (byte) 0);
            parcel.writeInt(this.mShadowColor);
            parcel.writeTypedList(this.mCOUIFloatingButtonItems);
        }

        public InstanceState(Parcel parcel) {
            this.mCOUIFloatingButtonMenuIsOpen = false;
            this.mCOUIFloatingButtonAnimationIsRun = false;
            this.mMainCOUIFloatingButtonBackgroundColor = ColorStateList.valueOf(Integer.MIN_VALUE);
            this.mUseReverseAnimationOnClose = false;
            this.mCOUIFloatingButtonItems = new ArrayList<>();
            this.mShadowColor = -1;
            this.mCOUIFloatingButtonMenuIsOpen = parcel.readByte() != 0;
            this.mCOUIFloatingButtonAnimationIsRun = parcel.readByte() != 0;
            this.mUseReverseAnimationOnClose = parcel.readByte() != 0;
            this.mShadowColor = parcel.readInt();
            this.mCOUIFloatingButtonItems = parcel.createTypedArrayList(COUIFloatingButtonItem.CREATOR);
        }
    }

    public COUIFloatingButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.i = new RectF();
        this.j = new Rect();
        this.k = new nc2();
        this.p = 0;
        this.q = 0;
        this.r = 1.0f;
        this.s = new InstanceState();
        this.v = new ArrayList();
        this.w = null;
        this.E = new PathInterpolator(0.25f, 0.1f, 0.25f, 1.0f);
        this.F = new yd2();
        this.G = new PathInterpolator(0.25f, 0.1f, 0.25f, 1.0f);
        this.H = new PathInterpolator(0.25f, 0.1f, 0.25f, 1.0f);
        this.I = new PathInterpolator(0.25f, 0.1f, 0.25f, 1.0f);
        this.L = new PathInterpolator(0.25f, 0.1f, 0.25f, 1.0f);
        this.M = true;
        this.Q = true;
        this.W = true;
        this.d0 = null;
        this.g0 = new c();
        R(context, attributeSet);
    }

    public COUIFloatingButton(Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.i = new RectF();
        this.j = new Rect();
        this.k = new nc2();
        this.p = 0;
        this.q = 0;
        this.r = 1.0f;
        this.s = new InstanceState();
        this.v = new ArrayList();
        this.w = null;
        this.E = new PathInterpolator(0.25f, 0.1f, 0.25f, 1.0f);
        this.F = new yd2();
        this.G = new PathInterpolator(0.25f, 0.1f, 0.25f, 1.0f);
        this.H = new PathInterpolator(0.25f, 0.1f, 0.25f, 1.0f);
        this.I = new PathInterpolator(0.25f, 0.1f, 0.25f, 1.0f);
        this.L = new PathInterpolator(0.25f, 0.1f, 0.25f, 1.0f);
        this.M = true;
        this.Q = true;
        this.W = true;
        this.d0 = null;
        this.g0 = new c();
        R(context, attributeSet);
    }
}
