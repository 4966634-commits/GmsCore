package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Outline;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.PopupWindow;
import androidx.core.content.ContextCompat;
import androidx.dynamicanimation.animation.FloatPropertyCompat;
import com.coui.appcompat.poplist.COUIPopupWindow;
import com.coui.appcompat.poplist.WindowSpacingControlHelper;
import com.oplus.aiunit.vision.dc2;
import com.oplus.aiunit.vision.nh2;
import com.oplus.graphics.OplusOutline;
import com.oplus.graphics.OplusOutlineAdapter;

/* loaded from: classes9.dex */
public class nh2 extends COUIPopupWindow {
    public Drawable A;
    public Drawable B;
    public Drawable C;
    public Drawable D;
    public int E;
    public int F;
    public boolean G;
    public int H;
    public boolean I;
    public int J;
    public int K;
    public int[] L;
    public float M;
    public float N;
    public boolean O;
    public int P;
    public float Q;
    public float R;
    public boolean S;
    public int T;
    public View.OnLayoutChangeListener U;
    public PopupWindow.OnDismissListener V;
    public lx9 W;
    public Runnable X;
    public Rect Y;
    public Rect Z;
    public int a0;
    public id2 b0;
    public int c0;
    public final Context e;
    public final int[] f;
    public final Point g;
    public boolean h;
    public final FloatPropertyCompat<Float> i;
    public final FloatPropertyCompat<Float> j;
    public int k;
    public View l;
    public Rect m;
    public Rect n;
    public ViewGroup o;
    public ViewGroup p;
    public ImageView q;
    public View r;
    public Drawable s;
    public Drawable t;
    public Drawable u;
    public Drawable v;
    public Drawable w;
    public Drawable x;
    public Drawable y;
    public Drawable z;

    public class a extends FloatPropertyCompat<Float> {
        public a(String str) {
            super(str);
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public float getValue(Float f) {
            return nh2.this.Q;
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void setValue(Float f, float f2) {
            nh2.this.W(f2);
        }
    }

    public class b extends FloatPropertyCompat<Float> {
        public b(String str) {
            super(str);
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public float getValue(Float f) {
            return nh2.this.R;
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void setValue(Float f, float f2) {
            nh2.this.V(f2);
        }
    }

    public class c implements View.OnLayoutChangeListener {
        public c() {
        }

        public static /* synthetic */ void a(c cVar) {
            cVar.getClass();
            try {
                if (nh2.this.l != null) {
                    nh2.this.Q();
                } else {
                    sd2.c("COUIToolTips", "onLayoutChange post mParent == null!");
                }
            } catch (Exception e) {
                Log.e("COUIToolTips", "refreshWhileLayoutChange fail,e:" + e.getMessage());
            }
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            Rect rect = new Rect(i, i2, i3, i4);
            Rect rect2 = new Rect(i5, i6, i7, i8);
            if (!nh2.this.isShowing() || rect.equals(rect2) || nh2.this.r == null) {
                return;
            }
            view.post(new Runnable() { // from class: com.oplus.aiunit.vision.oh2
                @Override // java.lang.Runnable
                public final void run() {
                    nh2.c.a(this.i);
                }
            });
        }
    }

    public class d implements PopupWindow.OnDismissListener {
        public d() {
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            nh2.this.o.removeAllViews();
        }
    }

    public class e implements lx9 {
        public e() {
        }

        @Override // com.oplus.aiunit.vision.lx9
        public void a() {
            nh2.this.dismiss();
            nh2.r(nh2.this);
        }
    }

    public class f implements Runnable {
        public f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (nh2.this.O) {
                nh2.this.E();
                nh2.this.O = false;
            }
        }
    }

    public class g extends ViewOutlineProvider {
        public final /* synthetic */ int a;
        public final /* synthetic */ int b;
        public final /* synthetic */ int c;
        public final /* synthetic */ int d;
        public final /* synthetic */ float e;

        public g(int i, int i2, int i3, int i4, float f) {
            this.a = i;
            this.b = i2;
            this.c = i3;
            this.d = i4;
            this.e = f;
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            Rect rect = new Rect(this.a, this.b, view.getWidth() - this.c, view.getHeight() - this.d);
            if (d6h.a() == 1) {
                new OplusOutlineAdapter(outline, 1).setSmoothRoundRect(rect, this.e);
            } else if (d6h.a() == 0) {
                new OplusOutline(outline).setSmoothRoundRect(rect, this.e, zb2.i(nh2.this.e, com.support.appcompat.R$dimen.coui_round_corner_m_weight));
            } else {
                outline.setRoundRect(rect, this.e);
            }
        }
    }

    public interface h {
    }

    public nh2(Context context) {
        this(context, 0);
    }

    public static /* synthetic */ h r(nh2 nh2Var) {
        nh2Var.getClass();
        return null;
    }

    public final void A() throws Resources.NotFoundException {
        this.l.getWindowVisibleDisplayFrame(this.m);
        R();
        Rect rect = new Rect();
        this.Y = rect;
        this.r.getGlobalVisibleRect(rect);
        Rect rect2 = new Rect();
        this.Z = rect2;
        this.l.getGlobalVisibleRect(rect2);
        int[] iArr = new int[2];
        this.l.getLocationOnScreen(iArr);
        this.Y.offset(iArr[0], iArr[1]);
        this.Z.offset(iArr[0], iArr[1]);
        int[] iArr2 = new int[2];
        Rect rect3 = this.Y;
        this.d.j(new int[]{rect3.left, rect3.top}, iArr2, this.r);
        int width = this.r.getWidth();
        int height = this.r.getHeight();
        Rect rect4 = this.Y;
        int i = iArr2[0];
        int i2 = width / 2;
        rect4.left = i - i2;
        int i3 = iArr2[1];
        int i4 = height / 2;
        rect4.top = i3 - i4;
        rect4.right = i + i2;
        rect4.bottom = i3 + i4;
        Rect rect5 = this.m;
        rect5.left = Math.max(rect5.left, this.Z.left);
        Rect rect6 = this.m;
        rect6.top = Math.max(rect6.top, this.Z.top);
        Rect rect7 = this.m;
        rect7.right = Math.min(rect7.right, this.Z.right);
        Rect rect8 = this.m;
        rect8.bottom = Math.min(rect8.bottom, this.Z.bottom);
        c0();
        P(this.Y);
        if (this.I) {
            O(this.Y, this.G, 0, 0);
        } else {
            O(this.Y, this.G, -this.K, -this.J);
        }
        setContentView(this.o);
        z();
        w();
        if (N(this.r)) {
            this.g.x -= this.K;
        } else {
            this.g.x += this.K;
        }
        this.g.y += this.J;
    }

    public final void B(WindowSpacingControlHelper.AnchorViewTypeEnum anchorViewTypeEnum) {
        WindowSpacingControlHelper.AnchorViewTypeEnum anchorViewTypeEnumE = this.d.e(this.r);
        if (anchorViewTypeEnumE == WindowSpacingControlHelper.AnchorViewTypeEnum.TOOLBAR || anchorViewTypeEnumE == WindowSpacingControlHelper.AnchorViewTypeEnum.NAVIGATION) {
            return;
        }
        this.a0 = c(anchorViewTypeEnum);
    }

    public final ViewGroup C(Context context) {
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        return frameLayout;
    }

    public void D() {
        E();
        this.O = false;
    }

    public final void E() {
        this.b0.a();
        d0();
        this.l = null;
        super.dismiss();
        this.o.removeAllViews();
        this.o.removeCallbacks(this.X);
    }

    public final int F() {
        int height = getHeight();
        Rect rect = this.n;
        return (height - rect.top) + rect.bottom;
    }

    public final int G() {
        int width = getWidth();
        Rect rect = this.n;
        return (width - rect.left) + rect.right;
    }

    public final void H(FrameLayout.LayoutParams layoutParams, float f2, float f3, float f4, int i) {
        float f5 = layoutParams.leftMargin;
        int i2 = this.c0;
        if (f5 < f3 + f2 + i2) {
            if (this.A == null) {
                this.A = fl6.b(this.e, this.w, 0.0f, true);
            }
            this.E = 1;
            this.q.setBackground(this.A);
            layoutParams.leftMargin = Math.max((int) (f2 + f4 + this.c0), this.Y.centerX());
            layoutParams.rightMargin = (getWidth() - layoutParams.leftMargin) - this.A.getIntrinsicWidth();
            layoutParams.topMargin = (this.p.getPaddingTop() - this.A.getIntrinsicHeight()) + this.T;
        } else {
            float f6 = f2 + f4;
            if (layoutParams.rightMargin < i2 + f6) {
                this.E = 3;
                this.q.setBackground(this.w);
                layoutParams.rightMargin = Math.max((int) (f6 + this.c0), uxn.m(this.e) - this.Y.centerX());
                layoutParams.leftMargin = (getWidth() - layoutParams.rightMargin) - this.w.getIntrinsicWidth();
                layoutParams.topMargin = (this.p.getPaddingTop() - this.w.getIntrinsicHeight()) + this.T;
            } else {
                this.E = 2;
                this.q.setBackground(this.s);
                layoutParams.topMargin = (this.p.getPaddingTop() - this.s.getIntrinsicHeight()) + this.T;
            }
        }
        layoutParams.topMargin += i;
    }

    public final void I(Rect rect, FrameLayout.LayoutParams layoutParams, int i, int i2) {
        if (this.v == null) {
            this.v = fl6.b(this.e, this.s, 90.0f, false);
        }
        layoutParams.rightMargin = ((this.p.getPaddingRight() - this.v.getIntrinsicWidth()) - i) + this.T;
        layoutParams.leftMargin = ((getWidth() - layoutParams.rightMargin) - this.v.getIntrinsicWidth()) - this.T;
        layoutParams.topMargin = ((rect.centerY() - this.g.y) - this.L[1]) - (this.v.getIntrinsicHeight() / 2);
        layoutParams.bottomMargin = (getHeight() - layoutParams.topMargin) - this.v.getIntrinsicHeight();
        float fD = zb2.d(this.e, d6h.f() ? com.support.appcompat.R$attr.couiRoundCornerMRadius : com.support.appcompat.R$attr.couiRoundCornerM);
        float paddingTop = this.p.getPaddingTop();
        float paddingBottom = this.p.getPaddingBottom();
        float f2 = paddingTop + fD;
        if (layoutParams.topMargin < f2) {
            if (this.B == null) {
                this.B = fl6.b(this.e, this.w, 90.0f, true);
            }
            this.E = 4;
            this.q.setBackground(this.B);
            layoutParams.topMargin = (int) f2;
            layoutParams.bottomMargin = (getHeight() - layoutParams.topMargin) - this.B.getIntrinsicHeight();
        } else {
            float f3 = fD + paddingBottom;
            if (layoutParams.bottomMargin < f3) {
                if (this.x == null) {
                    this.x = fl6.b(this.e, this.w, 90.0f, false);
                }
                this.E = 6;
                this.q.setBackground(this.x);
                layoutParams.bottomMargin = (int) f3;
                layoutParams.topMargin = (getHeight() - layoutParams.bottomMargin) - this.x.getIntrinsicHeight();
            } else {
                this.E = 5;
                this.q.setBackground(this.v);
            }
        }
        layoutParams.topMargin += i2;
    }

    public final void J(Rect rect, FrameLayout.LayoutParams layoutParams, int i, int i2) {
        if (this.u == null) {
            this.u = fl6.b(this.e, this.s, 270.0f, false);
        }
        layoutParams.leftMargin = (this.p.getPaddingLeft() - this.u.getIntrinsicWidth()) + i + this.T;
        layoutParams.rightMargin = ((getWidth() - layoutParams.leftMargin) - this.u.getIntrinsicWidth()) - this.T;
        layoutParams.topMargin = ((rect.centerY() - this.g.y) - this.L[1]) - (this.u.getIntrinsicHeight() / 2);
        layoutParams.bottomMargin = (getHeight() - layoutParams.topMargin) - this.u.getIntrinsicHeight();
        float fD = zb2.d(this.e, d6h.f() ? com.support.appcompat.R$attr.couiRoundCornerMRadius : com.support.appcompat.R$attr.couiRoundCornerM);
        float paddingTop = this.p.getPaddingTop();
        float paddingBottom = this.p.getPaddingBottom();
        float f2 = paddingTop + fD;
        if (layoutParams.topMargin < f2) {
            if (this.z == null) {
                this.z = fl6.b(this.e, this.w, 270.0f, false);
            }
            this.E = 12;
            this.q.setBackground(this.z);
            layoutParams.topMargin = (int) f2;
            layoutParams.bottomMargin = (getHeight() - layoutParams.topMargin) - this.z.getIntrinsicHeight();
        } else if (layoutParams.bottomMargin < fD + paddingBottom) {
            if (this.D == null) {
                this.D = fl6.b(this.e, this.w, 270.0f, true);
            }
            this.E = 10;
            this.q.setBackground(this.D);
            layoutParams.bottomMargin = (int) f2;
            layoutParams.topMargin = (getHeight() - layoutParams.bottomMargin) - this.D.getIntrinsicHeight();
        } else {
            this.E = 11;
            this.q.setBackground(this.u);
        }
        layoutParams.topMargin += i2;
    }

    public final void K(FrameLayout.LayoutParams layoutParams, float f2, float f3, float f4, int i) {
        layoutParams.gravity = 80;
        if (layoutParams.leftMargin < f3 + f2 + this.c0) {
            if (this.y == null) {
                this.y = fl6.b(this.e, this.w, 180.0f, false);
            }
            this.E = 9;
            this.q.setBackground(this.y);
            layoutParams.leftMargin = Math.max((int) (f2 + f4 + this.c0), this.Y.centerX());
            layoutParams.rightMargin = (getWidth() - layoutParams.leftMargin) - this.y.getIntrinsicWidth();
            layoutParams.bottomMargin = (this.p.getPaddingBottom() - this.y.getIntrinsicHeight()) + this.T;
        } else {
            float f5 = f2 + f4;
            if (layoutParams.rightMargin < f5) {
                if (this.C == null) {
                    this.C = fl6.b(this.e, this.w, 180.0f, true);
                }
                this.E = 7;
                this.q.setBackground(this.C);
                layoutParams.rightMargin = Math.max((int) (f5 + this.c0), uxn.m(this.e) - this.Y.centerX());
                layoutParams.leftMargin = (getWidth() - layoutParams.rightMargin) - this.C.getIntrinsicWidth();
                layoutParams.bottomMargin = (this.p.getPaddingBottom() - this.C.getIntrinsicHeight()) + this.T;
            } else {
                if (this.t == null) {
                    this.t = fl6.b(this.e, this.s, 180.0f, false);
                }
                this.E = 8;
                this.q.setBackground(this.t);
                layoutParams.bottomMargin = (this.p.getPaddingBottom() - this.t.getIntrinsicHeight()) + this.T;
            }
        }
        layoutParams.bottomMargin -= i;
    }

    public final void L(Rect rect, FrameLayout.LayoutParams layoutParams, int i, int i2) {
        this.l.getRootView().getLocationOnScreen(this.f);
        int i3 = this.f[0];
        this.l.getRootView().getLocationInWindow(this.f);
        layoutParams.leftMargin = (((rect.centerX() - this.g.x) - (i3 - this.f[0])) - (this.s.getIntrinsicWidth() / 2)) + i;
        layoutParams.rightMargin = (getWidth() - layoutParams.leftMargin) - this.s.getIntrinsicWidth();
        int i4 = rect.top - this.L[1];
        float fD = zb2.d(this.e, d6h.f() ? com.support.appcompat.R$attr.couiRoundCornerMRadius : com.support.appcompat.R$attr.couiRoundCornerM);
        float paddingLeft = this.p.getPaddingLeft();
        float paddingRight = this.p.getPaddingRight();
        if (this.g.y >= i4) {
            H(layoutParams, fD, paddingLeft, paddingRight, i2);
        } else {
            K(layoutParams, fD, paddingLeft, paddingRight, i2);
        }
    }

    public void M(int i) {
        int i2 = this.b0.h()[0];
        int i3 = this.b0.h()[1];
        this.k = i;
        if (this.b0 instanceof dc2) {
            this.s = ContextCompat.getDrawable(this.e, i == 0 ? com.support.tips.R$drawable.coui_blue_sharp_middle_arrow_up : com.support.tips.R$drawable.coui_white_sharp_middle_arrow_up);
            this.w = ContextCompat.getDrawable(this.e, i == 0 ? com.support.tips.R$drawable.coui_blue_sharp_edges_arrow_up_right : com.support.tips.R$drawable.coui_white_sharp_edges_arrow_up_right);
        } else {
            this.s = ContextCompat.getDrawable(this.e, com.support.tips.R$drawable.coui_white_sharp_middle_arrow_up);
            this.w = ContextCompat.getDrawable(this.e, com.support.tips.R$drawable.coui_white_sharp_edges_arrow_up_right);
        }
        TypedArray typedArrayObtainStyledAttributes = this.e.obtainStyledAttributes(null, com.support.tips.R$styleable.COUIToolTips, i2, i3);
        int color = typedArrayObtainStyledAttributes.getColor(com.support.tips.R$styleable.COUIToolTips_couiToolTipsBackgroundColor, 0);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(com.support.tips.R$styleable.COUIToolTips_couiToolTipsPaddingStart, -1);
        int dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(com.support.tips.R$styleable.COUIToolTips_couiToolTipsPaddingTop, -1);
        int dimensionPixelSize3 = typedArrayObtainStyledAttributes.getDimensionPixelSize(com.support.tips.R$styleable.COUIToolTips_couiToolTipsPaddingEnd, -1);
        int dimensionPixelSize4 = typedArrayObtainStyledAttributes.getDimensionPixelSize(com.support.tips.R$styleable.COUIToolTips_couiToolTipsPaddingBottom, -1);
        int i4 = com.support.tips.R$styleable.COUIToolTips_couiToolTipsArrowOverflowOffset;
        this.a0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(i4, 0);
        int dimensionPixelSize5 = typedArrayObtainStyledAttributes.getDimensionPixelSize(i4, 0);
        int dimensionPixelSize6 = typedArrayObtainStyledAttributes.getDimensionPixelSize(com.support.tips.R$styleable.COUIToolTips_couiToolTipsMinWidth, 0);
        int dimensionPixelSize7 = typedArrayObtainStyledAttributes.getDimensionPixelSize(com.support.tips.R$styleable.COUIToolTips_couiToolTipsViewportOffsetStart, 0);
        int dimensionPixelSize8 = typedArrayObtainStyledAttributes.getDimensionPixelSize(com.support.tips.R$styleable.COUIToolTips_couiToolTipsViewportOffsetTop, 0);
        int dimensionPixelSize9 = typedArrayObtainStyledAttributes.getDimensionPixelSize(com.support.tips.R$styleable.COUIToolTips_couiToolTipsViewportOffsetEnd, 0);
        int dimensionPixelSize10 = typedArrayObtainStyledAttributes.getDimensionPixelSize(com.support.tips.R$styleable.COUIToolTips_couiToolTipsViewportOffsetBottom, 0);
        typedArrayObtainStyledAttributes.recycle();
        ViewGroup viewGroup = (ViewGroup) LayoutInflater.from(this.e).inflate(this.b0.getLayoutId(), (ViewGroup) null);
        this.p = viewGroup;
        viewGroup.setMinimumWidth(dimensionPixelSize6);
        S(color, dimensionPixelSize, dimensionPixelSize2, dimensionPixelSize3, dimensionPixelSize4);
        ViewGroup viewGroupC = C(this.e);
        this.o = viewGroupC;
        cc2.c(viewGroupC, false);
        this.b0.g(this.p);
        if (N(this.p)) {
            this.n = new Rect(dimensionPixelSize9, dimensionPixelSize8, dimensionPixelSize7, dimensionPixelSize10);
        } else {
            this.n = new Rect(dimensionPixelSize7, dimensionPixelSize8, dimensionPixelSize9, dimensionPixelSize10);
        }
        setClippingEnabled(false);
        setAnimationStyle(0);
        setElevation(this.e.getResources().getDimensionPixelOffset(com.support.appcompat.R$dimen.support_shadow_size_level_four));
        setOnDismissListener(this.V);
        ImageView imageView = this.q;
        if (imageView != null) {
            imageView.setBackground(this.s);
        }
        this.c = false;
        i(false);
        int dimensionPixelSize11 = this.e.getResources().getDimensionPixelSize(com.support.tips.R$dimen.coui_tooltips_vertical_and_horizontal_gap_top) + dimensionPixelSize5;
        int dimensionPixelSize12 = this.e.getResources().getDimensionPixelSize(com.support.tips.R$dimen.coui_tooltips_vertical_and_horizontal_gap_bottom) + dimensionPixelSize5;
        a(dimensionPixelSize11, WindowSpacingControlHelper.AnchorViewTypeEnum.TOP);
        a(dimensionPixelSize12, WindowSpacingControlHelper.AnchorViewTypeEnum.BOTTOM);
        a(dimensionPixelSize5, WindowSpacingControlHelper.AnchorViewTypeEnum.START);
        a(dimensionPixelSize5, WindowSpacingControlHelper.AnchorViewTypeEnum.END);
        a(this.e.getResources().getDimensionPixelSize(com.support.tips.R$dimen.coui_tooltips_navigation_margin), WindowSpacingControlHelper.AnchorViewTypeEnum.NAVIGATION);
        a(this.e.getResources().getDimensionPixelSize(com.support.tips.R$dimen.coui_tooltips_toolbar_margin), WindowSpacingControlHelper.AnchorViewTypeEnum.TOOLBAR);
        this.T = this.e.getResources().getDimensionPixelSize(com.support.tips.R$dimen.coui_tooltips_indicator_embed_distance);
        this.H = this.e.getResources().getDimensionPixelSize(com.support.tips.R$dimen.coui_tooltips_bubble_horizontal_padding);
        this.c0 = this.e.getResources().getDimensionPixelSize(com.support.tips.R$dimen.coui_tooltips_edge_extra_distance);
    }

    public boolean N(View view) {
        return view.getLayoutDirection() == 1;
    }

    public final void O(Rect rect, boolean z, int i, int i2) {
        this.o.removeAllViews();
        this.o.addView(this.p);
        if (z) {
            v(rect, i, i2);
        }
    }

    public final void P(Rect rect) {
        int iG;
        int iMax;
        int iF;
        int i;
        this.P = -1;
        int iC = c(this.d.e(this.r));
        int i2 = this.F;
        if (i2 == 4) {
            iG = Math.min(rect.centerX() - (G() / 2), this.m.right - ((G() - this.p.getPaddingRight()) + this.H));
            int i3 = rect.top;
            Rect rect2 = this.m;
            int i4 = i3 - rect2.top;
            int i5 = (rect2.bottom - rect.bottom) - iC;
            iF = F();
            if (i4 >= iF) {
                this.P = 4;
                i = rect.top;
                iMax = i - iF;
            } else if (i5 >= iF) {
                this.P = 128;
                iMax = rect.bottom;
            } else if (i4 > i5) {
                this.P = 4;
                iMax = this.m.top;
                setHeight(i4);
            } else {
                this.P = 128;
                iMax = rect.bottom;
                setHeight(i5);
            }
        } else if (i2 == 128) {
            iG = Math.min(rect.centerX() - (G() / 2), this.m.right - ((G() - this.p.getPaddingRight()) + this.H));
            int i6 = rect.top;
            Rect rect3 = this.m;
            int i7 = i6 - rect3.top;
            int i8 = (rect3.bottom - rect.bottom) - iC;
            iF = F();
            if (i8 >= iF) {
                this.P = 128;
                iMax = rect.bottom;
            } else if (i7 >= iF) {
                this.P = 4;
                i = rect.top;
                iMax = i - iF;
            } else if (i7 > i8) {
                this.P = 4;
                iMax = this.m.top;
                setHeight(i7);
            } else {
                this.P = 128;
                iMax = rect.bottom;
                setHeight(i8);
            }
        } else {
            iG = i2 == 16 ? rect.left - G() : rect.right;
            iMax = Math.max(rect.centerY() - (((F() + this.p.getPaddingTop()) - this.p.getPaddingBottom()) / 2), (this.m.top + this.n.top) - this.p.getPaddingTop());
        }
        this.l.getRootView().getLocationOnScreen(this.f);
        int[] iArr = this.f;
        int i9 = iArr[0];
        int i10 = iArr[1];
        this.l.getRootView().getLocationInWindow(this.f);
        int[] iArr2 = this.f;
        int i11 = iArr2[0];
        int i12 = iArr2[1];
        int[] iArr3 = this.L;
        int i13 = i9 - i11;
        iArr3[0] = i13;
        int i14 = i10 - i12;
        iArr3[1] = i14;
        int i15 = iG - i13;
        Rect rect4 = this.n;
        int i16 = i15 - rect4.left;
        int i17 = (iMax - i14) - rect4.top;
        int i18 = this.F;
        if (i18 == 8) {
            B(WindowSpacingControlHelper.AnchorViewTypeEnum.END);
            i16 += this.a0;
        } else if (i18 == 16) {
            B(WindowSpacingControlHelper.AnchorViewTypeEnum.START);
            i16 -= this.a0;
        } else {
            int i19 = this.P;
            if (i19 == 4) {
                B(WindowSpacingControlHelper.AnchorViewTypeEnum.TOP);
                i17 -= this.a0;
            } else if (i19 == 128) {
                B(WindowSpacingControlHelper.AnchorViewTypeEnum.BOTTOM);
                i17 += this.a0;
            }
        }
        this.g.set(Math.max(this.H - this.p.getPaddingLeft(), i16), Math.max(0, i17));
    }

    public void Q() throws Resources.NotFoundException {
        Activity activityC = uxn.c(this.e);
        if (activityC != null && (activityC.isFinishing() || activityC.isDestroyed())) {
            sd2.c("COUIToolTips", "activity is not active when refreshWhileLayoutChange");
            return;
        }
        View view = this.r;
        if (view == null || !uxn.o(view)) {
            D();
            sd2.c("COUIToolTips", "mAnchor is now visible, so dismiss it.");
        } else {
            A();
            Point point = this.g;
            update(point.x, point.y, getWidth(), getHeight());
        }
    }

    public final void R() {
        d0();
        this.l.addOnLayoutChangeListener(this.U);
    }

    public final void S(int i, int i2, int i3, int i4, int i5) {
        float fD = zb2.d(this.e, d6h.a() == 0 ? com.support.appcompat.R$attr.couiRoundCornerMRadius : com.support.appcompat.R$attr.couiRoundCornerM);
        this.p.setBackgroundColor(i);
        this.p.setPaddingRelative(i2, i3, i4, i5);
        this.p.setOutlineProvider(new g(i2, i3, i4, i5, fD));
        this.p.setClipToOutline(true);
    }

    public void T(CharSequence charSequence) {
        this.b0.e(charSequence);
    }

    public void U(boolean z) {
        if (z) {
            setTouchable(true);
            setFocusable(true);
            setOutsideTouchable(true);
        } else {
            setFocusable(false);
            setOutsideTouchable(false);
        }
        update();
    }

    public final void V(float f2) {
        float f3 = f2 / 10000.0f;
        this.R = f3;
        float f4 = 1.0f;
        float f5 = 0.0f;
        if (this.S) {
            f5 = 1.0f;
            f4 = 0.0f;
        }
        this.o.setAlpha(uxn.i(f4, f5, f3));
    }

    public final void W(float f2) {
        float f3 = f2 / 10000.0f;
        this.Q = f3;
        float f4 = 1.0f;
        float f5 = 0.0f;
        if (this.S) {
            f5 = 1.0f;
            f4 = 0.0f;
        }
        this.o.setScaleX(uxn.i(f4, f5, f3));
        this.o.setScaleY(uxn.i(f4, f5, this.Q));
    }

    public final void X() throws Resources.NotFoundException {
        Activity activityC = uxn.c(this.e);
        if (activityC == null || !(activityC.isFinishing() || activityC.isDestroyed())) {
            A();
            View view = this.l;
            Point point = this.g;
            showAtLocation(view, 0, point.x, point.y);
            uxn.q(this.o, false);
            for (ViewParent parent = this.o.getParent(); parent != null && (parent instanceof ViewGroup); parent = parent.getParent()) {
                ViewGroup viewGroup = (ViewGroup) parent;
                viewGroup.setClipToOutline(false);
                viewGroup.setClipChildren(false);
                uxn.q((View) parent, false);
            }
        }
    }

    public void Y(View view, int i) {
        Z(view, i, true);
    }

    public void Z(View view, int i, boolean z) {
        a0(view, i, z, 0, 0);
    }

    public void a0(View view, int i, boolean z, int i2, int i3) {
        b0(view, i, z, i2, i3, false);
    }

    public void b0(View view, int i, boolean z, int i2, int i3, boolean z2) {
        if (isShowing()) {
            return;
        }
        if (this.h) {
            setTouchable(true);
            update();
            this.h = false;
        }
        WindowSpacingControlHelper.AnchorViewTypeEnum anchorViewTypeEnumE = this.d.e(view);
        if (anchorViewTypeEnumE == WindowSpacingControlHelper.AnchorViewTypeEnum.TOOLBAR) {
            this.a0 = c(anchorViewTypeEnumE);
        } else if (anchorViewTypeEnumE == WindowSpacingControlHelper.AnchorViewTypeEnum.NAVIGATION) {
            this.a0 = b(view, anchorViewTypeEnumE);
        }
        this.l = view.getRootView();
        this.G = z;
        this.I = z2;
        this.J = i3;
        this.K = i2;
        this.F = i;
        if (i == 32 || i == 64) {
            if (N(view)) {
                this.F = this.F == 32 ? 8 : 16;
            } else {
                this.F = this.F != 32 ? 8 : 16;
            }
        } else if (i == 256) {
            this.F = 4;
        }
        this.r = view;
        try {
            X();
        } catch (Exception e2) {
            Log.e("COUIToolTips", "showToolTips fail,e:" + e2.getMessage());
        }
        this.o.removeCallbacks(this.X);
    }

    public final void c0() {
        int iF = this.b0.f() + this.p.getPaddingLeft() + this.p.getPaddingRight();
        int i = this.F;
        if (i == 8) {
            iF = Math.min((((this.m.right - this.Y.right) - this.a0) + this.p.getPaddingRight()) - this.H, iF);
        } else if (i == 16) {
            iF = Math.min(((this.Y.left - this.m.left) - this.a0) - (this.H - this.p.getPaddingLeft()), iF);
        }
        Rect rect = this.m;
        int iMax = Math.max(Math.min(rect.right - rect.left, iF), 0);
        this.b0.c(this.p, iMax);
        this.p.measure(0, 0);
        setWidth(this.b0.d(iMax, this.p));
        int measuredHeight = this.p.getMeasuredHeight();
        Rect rect2 = this.m;
        setHeight(Math.min(measuredHeight, rect2.bottom - rect2.top));
        if (((this.Y.centerY() - (((F() + this.p.getPaddingTop()) - this.p.getPaddingBottom()) / 2)) + F()) - this.p.getPaddingBottom() >= this.m.bottom) {
            this.F = 4;
            int iF2 = this.b0.f() + this.p.getPaddingLeft() + this.p.getPaddingRight();
            Rect rect3 = this.m;
            int iMax2 = Math.max(Math.min(rect3.right - rect3.left, iF2), 0);
            this.b0.c(this.p, iMax2);
            this.p.measure(0, 0);
            setWidth(this.b0.d(iMax2, this.p));
            setHeight(this.p.getMeasuredHeight());
        }
    }

    public final void d0() {
        View view = this.l;
        if (view != null) {
            view.removeOnLayoutChangeListener(this.U);
        }
    }

    @Override // android.widget.PopupWindow
    public void dismiss() {
        d0();
        if (!this.O) {
            x();
        } else {
            E();
            this.O = false;
        }
    }

    @Override // com.coui.appcompat.poplist.COUIPopupWindow
    public void g(Context context, TypedArray typedArray) {
        setBackgroundDrawable(new ColorDrawable(0));
    }

    public void setOnCloseIconClickListener(h hVar) {
    }

    public final void v(Rect rect, int i, int i2) {
        if (N(this.r)) {
            i = -i;
        }
        int i3 = this.F;
        if (i3 == 128 || i3 == 4) {
            i2 = 0;
        } else {
            i = 0;
        }
        this.q = new ImageView(this.e);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        int i4 = this.F;
        if (i4 == 4 || i4 == 128) {
            L(rect, layoutParams, i, i2);
        } else if (i4 == 16) {
            I(rect, layoutParams, i, i2);
        } else {
            J(rect, layoutParams, i, i2);
        }
        this.o.addView(this.q, layoutParams);
        uxn.q(this.q, false);
    }

    public final void w() throws Resources.NotFoundException {
        ViewGroup viewGroup = this.p;
        Resources resources = this.e.getResources();
        int i = com.support.appcompat.R$dimen.support_shadow_size_level_four;
        int dimensionPixelOffset = resources.getDimensionPixelOffset(i);
        Resources resources2 = this.e.getResources();
        int i2 = com.support.appcompat.R$dimen.support_shadow_size_level_two;
        int dimensionPixelOffset2 = resources2.getDimensionPixelOffset(i2);
        Context context = this.e;
        int i3 = com.support.tips.R$color.coui_tool_tips_shadow_color;
        o8i.g(viewGroup, 3, dimensionPixelOffset, dimensionPixelOffset2, ContextCompat.getColor(context, i3));
        o8i.g(this.q, 3, this.e.getResources().getDimensionPixelOffset(i), this.e.getResources().getDimensionPixelOffset(i2), ContextCompat.getColor(this.e, i3));
        y(true);
    }

    public final void x() {
        o8i.b(this.p);
        o8i.b(this.q);
        y(false);
        this.O = true;
        if (isTouchable()) {
            setTouchable(false);
            update();
            this.h = true;
        }
        this.o.removeCallbacks(this.X);
        this.o.postDelayed(this.X, 320L);
    }

    public final void y(boolean z) {
        this.S = z;
        this.o.setPivotX(this.M * getWidth());
        this.o.setPivotY(this.N * getHeight());
        com.coui.appcompat.animation.dynamicanimation.b bVar = new com.coui.appcompat.animation.dynamicanimation.b(Float.valueOf(this.Q), this.i);
        com.coui.appcompat.animation.dynamicanimation.c cVar = new com.coui.appcompat.animation.dynamicanimation.c();
        cVar.i(0.2f);
        cVar.l(0.4f);
        bVar.E(cVar);
        bVar.r(0.0f);
        bVar.x(10000.0f);
        com.coui.appcompat.animation.dynamicanimation.b bVar2 = new com.coui.appcompat.animation.dynamicanimation.b(Float.valueOf(this.R), this.j);
        com.coui.appcompat.animation.dynamicanimation.c cVar2 = new com.coui.appcompat.animation.dynamicanimation.c();
        cVar2.i(0.2f);
        cVar2.l(0.3f);
        bVar2.E(cVar2);
        bVar2.r(0.0f);
        bVar2.x(10000.0f);
    }

    public final void z() {
        int i = this.F;
        if (i != 4 && i != 128) {
            this.M = i == 16 ? 1.0f : 0.0f;
            this.N = ((this.Y.centerY() - this.g.y) - this.L[1]) / F();
            return;
        }
        if ((this.Y.centerX() - this.L[0]) - this.g.x >= G()) {
            this.M = 1.0f;
        } else if (G() != 0) {
            int iCenterX = (this.Y.centerX() - this.L[0]) - this.g.x;
            if (iCenterX <= 0) {
                iCenterX = -iCenterX;
            }
            this.M = iCenterX / G();
        } else {
            this.M = 0.5f;
        }
        if (this.g.y >= this.Y.top - this.L[1]) {
            this.N = 0.0f;
        } else {
            this.N = 1.0f;
        }
    }

    public nh2(Context context, int i) {
        this(context, i, new dc2.c().c());
    }

    public nh2(Context context, int i, id2 id2Var) {
        super(context);
        this.f = new int[2];
        this.g = new Point();
        this.h = false;
        this.i = new a("toolTipsScaleProperty");
        this.j = new b("toolTipsAlphaProperty");
        this.m = new Rect();
        this.E = 2;
        this.F = 4;
        this.L = new int[2];
        this.P = -1;
        this.Q = 0.0f;
        this.R = 0.0f;
        this.U = new c();
        this.V = new d();
        this.W = new e();
        this.X = new f();
        this.e = context;
        this.b0 = id2Var;
        id2Var.b(this.W, context, i);
        M(i);
    }
}
