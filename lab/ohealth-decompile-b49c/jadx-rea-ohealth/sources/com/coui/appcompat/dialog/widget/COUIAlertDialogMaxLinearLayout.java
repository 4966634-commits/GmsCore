package com.coui.appcompat.dialog.widget;

import android.R;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Insets;
import android.graphics.Outline;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.NinePatchDrawable;
import android.os.Build;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.core.view.WindowInsetsCompat;
import com.coui.appcompat.buttonBar.COUIButtonBarLayout;
import com.coui.appcompat.statement.COUIMaxHeightScrollView;
import com.oplus.aiunit.vision.d6h;
import com.oplus.aiunit.vision.sd2;
import com.oplus.aiunit.vision.th2;
import com.oplus.aiunit.vision.uxn;
import com.oplus.aiunit.vision.zb2;
import com.oplus.graphics.OplusOutline;
import com.oplus.graphics.OplusOutlineAdapter;
import com.support.appcompat.R$attr;
import com.support.appcompat.R$dimen;
import com.support.dialog.R$drawable;
import com.support.dialog.R$id;
import com.support.dialog.R$styleable;

/* loaded from: classes9.dex */
public class COUIAlertDialogMaxLinearLayout extends LinearLayout {
    public FrameLayout A;
    public COUIMaxHeightNestedScrollView B;
    public COUIMaxHeightScrollView C;
    public COUIDialogTitle D;
    public COUIButtonBarLayout E;
    public COUIAlertDialogMessageView F;
    public LinearLayout G;
    public View H;
    public View I;
    public int L;
    public int M;
    public int Q;
    public int R;
    public boolean W;
    public boolean d0;
    public int e0;
    public int f0;
    public View g0;
    public int h0;
    public final String i;
    public int i0;
    public final Rect j;
    public int j0;
    public int k;
    public boolean k0;
    public int l;
    public boolean l0;
    public int m;
    public boolean m0;
    public int n;
    public boolean n0;
    public int o;
    public boolean o0;
    public int p;
    public boolean p0;
    public int q;
    public int q0;
    public int r;

    /* renamed from: r0, reason: collision with root package name */
    public int f82r0;
    public int s;
    public int s0;
    public int t;
    public int t0;
    public boolean u;
    public View.OnApplyWindowInsetsListener u0;
    public int v;
    public int w;
    public View x;
    public View y;
    public FrameLayout z;

    public class a implements View.OnApplyWindowInsetsListener {
        public a() {
        }

        @Override // android.view.View.OnApplyWindowInsetsListener
        public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
            COUIAlertDialogMaxLinearLayout.this.k();
            return windowInsets;
        }
    }

    public class b implements ViewTreeObserver.OnPreDrawListener {
        public b() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            COUIAlertDialogMaxLinearLayout.this.getViewTreeObserver().removeOnPreDrawListener(this);
            COUIAlertDialogMaxLinearLayout.this.h();
            return true;
        }
    }

    public class c extends ViewOutlineProvider {
        public c() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            COUIAlertDialogMaxLinearLayout.this.setOutLineProviderInternal(outline);
        }
    }

    public COUIAlertDialogMaxLinearLayout(Context context) {
        super(context);
        this.i = "DialogMaxLinearLayout";
        this.j = new Rect();
        this.n = -1;
        this.o = -1;
        this.Q = 5;
        this.d0 = false;
        this.e0 = -1;
        this.f0 = -1;
        this.h0 = -1;
        this.i0 = -1;
        this.k0 = false;
        this.l0 = false;
        this.m0 = false;
        this.n0 = false;
        this.p0 = false;
        this.u0 = new a();
    }

    private int getMessageHeight() {
        COUIAlertDialogMessageView cOUIAlertDialogMessageView = this.F;
        if (cOUIAlertDialogMessageView != null) {
            return cOUIAlertDialogMessageView.getMeasuredHeight() + ((View) this.F.getParent()).getPaddingTop() + ((View) this.F.getParent()).getPaddingBottom();
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setOutLineProviderInternal(Outline outline) {
        int measuredWidth;
        int measuredHeight;
        int i;
        int i2;
        if (this.m0 || this.n0) {
            measuredWidth = getMeasuredWidth();
            measuredHeight = getMeasuredHeight();
            if (this.n0) {
                measuredHeight += this.j0;
            }
            i = 0;
            i2 = 0;
        } else {
            int i3 = this.t;
            int i4 = this.q0;
            int i5 = i4 > 0 ? this.r - i4 : this.r - this.s;
            measuredWidth = getMeasuredWidth() - (this.t * 2);
            measuredHeight = getMeasuredHeight() - this.r;
            i = i3;
            i2 = i5;
        }
        if (!d6h.g(this.k0)) {
            outline.setRoundRect(i, i2, i + measuredWidth, i2 + measuredHeight, this.j0);
        } else if (m()) {
            new OplusOutline(outline).setSmoothRoundRect(i, i2, i + measuredWidth, i2 + measuredHeight, this.j0, this.m0 ? zb2.i(getContext(), R$dimen.coui_round_corner_m_weight) : zb2.i(getContext(), R$dimen.coui_round_corner_xxl_weight));
        } else if (d6h.a() == 1) {
            OplusOutlineAdapter oplusOutlineAdapter = new OplusOutlineAdapter(outline, d6h.a());
            if (th2.c() <= 37 || !this.l0) {
                oplusOutlineAdapter.setSmoothRoundRect(i, i2, i + measuredWidth, i2 + measuredHeight, this.j0);
            } else {
                oplusOutlineAdapter.setSmoothRoundRect(i, i2, i + measuredWidth, i2 + measuredHeight, this.m0 ? this.t0 : this.s0, 3.0f);
            }
        }
        sd2.d("DialogMaxLinearLayout", "getOutline: mBlurBackgroundWindow = " + this.k0 + " isSupportRoundCornerWhenBlur=" + d6h.e() + " mIsSupportSmoothRoundCorner=" + this.l0 + " mRadius=" + this.j0);
    }

    public final void d() {
        View view = this.g0;
        if (view == null || !(view.getLayoutParams() instanceof LinearLayout.LayoutParams)) {
            return;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.g0.getLayoutParams();
        layoutParams.topMargin = 0;
        layoutParams.bottomMargin = 0;
        this.g0.setLayoutParams(layoutParams);
    }

    public final int e(View view) {
        if (view == null) {
            return 0;
        }
        int measuredHeight = view.getMeasuredHeight();
        if (!(view.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            return measuredHeight;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return measuredHeight + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    public final boolean f() {
        return Build.VERSION.SDK_INT <= 31;
    }

    public final int g(int i, int i2) {
        return View.MeasureSpec.makeMeasureSpec(Math.min(View.MeasureSpec.getSize(i), i2), View.MeasureSpec.getMode(i));
    }

    public int getMaxWidth() {
        return this.k;
    }

    public final void h() {
        int i;
        if (this.y == null) {
            sd2.c("DialogMaxLinearLayout", "performFirstLayoutAdjust: required views are null, skip adjustment");
            return;
        }
        getWindowVisibleDisplayFrame(this.j);
        int iHeight = this.j.height() - this.r;
        int measuredHeight = getMeasuredHeight() - this.r;
        if (this.y.getMeasuredHeight() <= 0 || (i = this.m) <= 0 || measuredHeight >= i || iHeight < i) {
            return;
        }
        int iMax = Math.max(0, Math.round((i - measuredHeight) / 2.0f));
        COUIDialogTitle cOUIDialogTitle = this.D;
        if (cOUIDialogTitle != null) {
            int paddingStart = cOUIDialogTitle.getPaddingStart();
            int paddingEnd = this.D.getPaddingEnd();
            COUIDialogTitle cOUIDialogTitle2 = this.D;
            cOUIDialogTitle2.setPaddingRelative(paddingStart, cOUIDialogTitle2.getPaddingTop() + iMax, paddingEnd, this.D.getPaddingBottom() + iMax);
        }
        int i2 = this.m;
        int i3 = this.r;
        int i4 = i2 + i3;
        int iMin = iHeight + i3;
        int i5 = this.l;
        if (i5 > 0) {
            iMin = Math.min(iMin, i5);
        }
        if (getChildAt(0) != null) {
            getChildAt(0).setMinimumHeight(this.m);
        }
        setMinimumHeight(Math.min(i4, iMin));
        View view = this.y;
        view.setMinimumHeight(view.getMeasuredHeight() + (this.m - measuredHeight));
        requestLayout();
    }

    public final void i() {
        View view = this.g0;
        if (view == null || !(view.getLayoutParams() instanceof LinearLayout.LayoutParams)) {
            return;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.g0.getLayoutParams();
        int i = this.h0;
        if (i >= 0) {
            layoutParams.topMargin = i;
        }
        int i2 = this.i0;
        if (i2 >= 0) {
            layoutParams.bottomMargin = i2;
        }
        this.g0.setLayoutParams(layoutParams);
    }

    public final void j() {
        if (this.q0 > 0) {
            InsetDrawable insetDrawable = (InsetDrawable) getBackground();
            insetDrawable.getPadding(this.j);
            Rect rect = this.j;
            int i = this.q0;
            rect.bottom = i;
            this.l += i - this.s;
            sd2.a("DialogMaxLinearLayout", "refresh paddingBottom:" + this.j.top);
            Drawable drawable = insetDrawable.getDrawable();
            Rect rect2 = this.j;
            setBackground(new InsetDrawable(drawable, rect2.left, rect2.top, rect2.right, rect2.bottom));
            Rect rect3 = this.j;
            this.r = rect3.top + rect3.bottom;
        }
    }

    public final void k() {
        Insets insets;
        Activity activityC = uxn.c(getContext());
        boolean zIsVisible = true;
        if (activityC != null) {
            boolean z = Build.VERSION.SDK_INT >= 30 && activityC.getWindow().getDecorView().getRootWindowInsets() != null && (insets = activityC.getWindow().getDecorView().getRootWindowInsets().getInsets(WindowInsetsCompat.Type.statusBars())) != null && insets.top == 0;
            boolean z2 = (activityC.getWindow().getAttributes().flags & 1024) == 1024;
            boolean z3 = (activityC.getWindow().getDecorView().getSystemUiVisibility() & 4) == 4;
            if (!z2 && !z3) {
                zIsVisible = z;
            }
        } else {
            zIsVisible = (Build.VERSION.SDK_INT < 30 || getRootView().getRootWindowInsets() == null) ? false : true ^ getRootView().getRootWindowInsets().isVisible(WindowInsetsCompat.Type.statusBars());
        }
        if (this.o0 != zIsVisible && (getBackground() instanceof InsetDrawable)) {
            InsetDrawable insetDrawable = (InsetDrawable) getBackground();
            insetDrawable.getPadding(this.j);
            if (zIsVisible) {
                Rect rect = this.j;
                int i = rect.bottom;
                rect.top = i;
                this.l += i;
            } else {
                Rect rect2 = this.j;
                rect2.top = 0;
                this.l -= rect2.bottom;
            }
            sd2.a("DialogMaxLinearLayout", "refresh paddingTop:" + this.j.top);
            Drawable drawable = insetDrawable.getDrawable();
            Rect rect3 = this.j;
            setBackground(new InsetDrawable(drawable, rect3.left, rect3.top, rect3.right, rect3.bottom));
            Rect rect4 = this.j;
            this.r = rect4.top + rect4.bottom;
        }
        this.o0 = zIsVisible;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void l() {
        int i;
        if (this.j0 == -1) {
            if (this.m0) {
                i = this.l0 ? m() ? R$attr.couiRoundCornerMRadius : d6h.a() == 1 ? R$attr.couiRoundCornerM : 0 : R$attr.couiRoundCornerM;
                this.j0 = zb2.c(getContext(), i);
            } else {
                if (!this.l0) {
                    i = R$attr.couiRoundCornerXXL;
                } else if (m()) {
                    i = R$attr.couiRoundCornerXXLRadius;
                } else if (d6h.a() == 1) {
                    i = R$attr.couiRoundCornerXXL;
                }
                this.j0 = zb2.c(getContext(), i);
            }
        }
        if (this.j0 > 0) {
            setClipToOutline(true);
            setOutlineProvider(new c());
        }
    }

    public final boolean m() {
        return d6h.a() == 0 || this.k0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        if (this.p0) {
            getRootView().setOnApplyWindowInsetsListener(this.u0);
        } else {
            k();
        }
        Drawable drawable = getContext().getDrawable(R$drawable.coui_alert_dialog_background);
        if (((drawable instanceof NinePatchDrawable) || (drawable instanceof BitmapDrawable)) && !this.n0) {
            sd2.f("DialogMaxLinearLayout", "Use theme background,no need to clipCorner!");
        } else {
            l();
        }
        j();
        if (f()) {
            getViewTreeObserver().addOnPreDrawListener(new b());
        }
        super.onAttachedToWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        getRootView().setOnApplyWindowInsetsListener(null);
        this.d0 = false;
        this.e0 = -1;
        this.f0 = -1;
        this.h0 = -1;
        this.i0 = -1;
        super.onDetachedFromWindow();
    }

    @Override // android.widget.LinearLayout, android.view.View
    @SuppressLint({"LongLogTag"})
    public void onMeasure(int i, int i2) {
        int lineCount;
        int lineCount2;
        View viewFindViewById;
        COUIAlertDialogMessageView cOUIAlertDialogMessageView;
        FrameLayout frameLayout;
        int i3;
        COUIMaxHeightScrollView cOUIMaxHeightScrollView;
        int measuredHeight;
        int i4 = this.k;
        if (i4 > 0) {
            i = g(i, i4);
        }
        int i5 = this.l;
        if (i5 > 0) {
            i2 = g(i2, i5);
        }
        super.onMeasure(i, i2);
        int measuredHeight2 = getMeasuredHeight();
        if (this.C == null) {
            try {
                this.y = findViewById(R$id.topPanel);
                this.z = (FrameLayout) findViewById(R$id.customPanel);
                this.A = (FrameLayout) findViewById(R$id.custom);
                this.x = findViewById(R$id.contentPanel);
                this.D = (COUIDialogTitle) findViewById(R$id.alertTitle);
                this.F = (COUIAlertDialogMessageView) findViewById(R.id.message);
                this.B = (COUIMaxHeightNestedScrollView) findViewById(R$id.scrollView);
                COUIMaxHeightScrollView cOUIMaxHeightScrollView2 = (COUIMaxHeightScrollView) findViewById(R$id.alert_title_scroll_view);
                this.C = cOUIMaxHeightScrollView2;
                if (this.e0 < 0) {
                    this.e0 = cOUIMaxHeightScrollView2.getMaxHeight();
                }
                if (this.f0 < 0) {
                    this.f0 = this.C.getMinHeight();
                }
                this.E = (COUIButtonBarLayout) findViewById(R$id.buttonPanel);
                View viewFindViewById2 = findViewById(R$id.title_template);
                this.g0 = viewFindViewById2;
                if (viewFindViewById2 != null && (viewFindViewById2.getLayoutParams() instanceof LinearLayout.LayoutParams)) {
                    LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.g0.getLayoutParams();
                    this.h0 = layoutParams.topMargin;
                    this.i0 = layoutParams.bottomMargin;
                }
            } catch (Exception e) {
                Log.e("DialogMaxLinearLayout", "Failed to get type conversion. message e:" + e.getMessage());
                this.u = false;
                return;
            }
        }
        if (this.F != null) {
            lineCount = this.F.getLineCount();
            lineCount2 = this.D.getLineCount();
        } else {
            lineCount = 0;
            lineCount2 = 0;
        }
        getWindowVisibleDisplayFrame(this.j);
        int iHeight = this.j.height();
        int i6 = this.r;
        int i7 = iHeight - i6;
        int i8 = measuredHeight2 - i6;
        if (measuredHeight2 <= 0 || i8 >= (i3 = this.m) || i7 < i3) {
            if (this.o != -1) {
                boolean z = lineCount2 > 1;
                boolean z2 = lineCount > 1;
                COUIButtonBarLayout cOUIButtonBarLayout = this.E;
                boolean z3 = cOUIButtonBarLayout != null && cOUIButtonBarLayout.getButtonCount() > 1 && this.E.getOrientation() == 1;
                FrameLayout frameLayout2 = this.A;
                boolean z4 = frameLayout2 != null && frameLayout2.getMeasuredHeight() > this.w;
                if ((z || z2 || z3 || z4) && (viewFindViewById = findViewById(this.o)) != null && viewFindViewById.getPaddingTop() != this.p) {
                    viewFindViewById.setPadding(viewFindViewById.getPaddingStart(), this.p, viewFindViewById.getPaddingEnd(), this.q);
                    super.onMeasure(i, i2);
                }
            }
        } else if (this.n != -1 && !f() && (cOUIMaxHeightScrollView = (COUIMaxHeightScrollView) findViewById(this.n)) != null && cOUIMaxHeightScrollView.getMinHeight() != (measuredHeight = cOUIMaxHeightScrollView.getMeasuredHeight() + (this.m - i8))) {
            cOUIMaxHeightScrollView.setMinHeight(measuredHeight);
            super.onMeasure(i, i2);
        }
        COUIAlertDialogMessageView cOUIAlertDialogMessageView2 = this.F;
        boolean z5 = (cOUIAlertDialogMessageView2 == null || TextUtils.isEmpty(cOUIAlertDialogMessageView2.getText())) ? false : true;
        FrameLayout frameLayout3 = this.A;
        boolean z6 = frameLayout3 != null && frameLayout3.getChildCount() > 0;
        COUIDialogTitle cOUIDialogTitle = this.D;
        if (cOUIDialogTitle != null && !TextUtils.isEmpty(cOUIDialogTitle.getText()) && ((z5 || z6) && this.u)) {
            if (this.f82r0 == 0) {
                this.f82r0 = ((COUIMaxHeightNestedScrollView) this.E.getParent()).getMeasuredHeight() + this.y.getMeasuredHeight() + this.v + this.B.getPaddingTop() + this.B.getPaddingBottom();
            }
            boolean z7 = i7 < this.f82r0;
            if (this.G != null && ((((cOUIAlertDialogMessageView = this.F) != null && cOUIAlertDialogMessageView.getParent() == this.G) || ((frameLayout = this.A) != null && frameLayout.getParent() == this.G)) && !z7)) {
                i();
                this.G.setPadding(0, 0, 0, 0);
                this.B.setVisibility(0);
                COUIMaxHeightScrollView cOUIMaxHeightScrollView3 = this.C;
                if (cOUIMaxHeightScrollView3 != null) {
                    if (this.e0 > 0) {
                        int maxHeight = cOUIMaxHeightScrollView3.getMaxHeight();
                        int i9 = this.e0;
                        if (maxHeight != i9) {
                            this.C.setMaxHeight(i9);
                        }
                    }
                    if (this.f0 >= 0) {
                        int minHeight = this.C.getMinHeight();
                        int i10 = this.f0;
                        if (minHeight != i10) {
                            this.C.setMinHeight(i10);
                        }
                    }
                    this.C.setVisibility(0);
                }
                COUIAlertDialogMessageView cOUIAlertDialogMessageView3 = this.F;
                if (cOUIAlertDialogMessageView3 != null) {
                    ViewParent parent = cOUIAlertDialogMessageView3.getParent();
                    LinearLayout linearLayout = this.G;
                    if (parent == linearLayout) {
                        linearLayout.removeView(this.F);
                        View view = this.H;
                        if (view != null) {
                            this.G.removeView(view);
                        }
                        COUIAlertDialogMessageView cOUIAlertDialogMessageView4 = this.F;
                        cOUIAlertDialogMessageView4.setPaddingRelative(this.L, cOUIAlertDialogMessageView4.getPaddingTop(), this.M, this.F.getPaddingBottom());
                        this.B.addView(this.F);
                    }
                }
                FrameLayout frameLayout4 = this.A;
                if (frameLayout4 != null) {
                    ViewParent parent2 = frameLayout4.getParent();
                    LinearLayout linearLayout2 = this.G;
                    if (parent2 == linearLayout2) {
                        linearLayout2.removeView(this.A);
                        View view2 = this.I;
                        if (view2 != null) {
                            this.G.removeView(view2);
                        }
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.A.getLayoutParams();
                        marginLayoutParams.setMarginStart(marginLayoutParams.getMarginStart() + (this.L - this.Q));
                        this.z.addView(this.A);
                    }
                }
                if (this.W && this.E != null && (this.E.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
                    this.E.setTopMarginFlag(true);
                }
                this.d0 = false;
                super.onMeasure(i, i2);
            }
            if (z7 && !this.d0) {
                if (this.G == null) {
                    this.G = new LinearLayout(getContext());
                    LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
                    layoutParams2.gravity = 48;
                    this.G.setLayoutParams(layoutParams2);
                    this.G.setOrientation(1);
                    this.C.removeAllViews();
                    this.C.addView(this.G);
                    this.G.addView(this.D);
                    if (z5) {
                        this.H = new View(getContext());
                        this.H.setLayoutParams(new LinearLayout.LayoutParams(-1, this.p));
                    }
                    if (z6) {
                        this.I = new View(getContext());
                        this.I.setLayoutParams(new LinearLayout.LayoutParams(-1, this.p));
                    }
                }
                d();
                this.G.setPadding(0, this.h0, 0, this.i0);
                this.B.setVisibility(8);
                if (z5 && this.F.getParent() != this.G) {
                    COUIAlertDialogMessageView cOUIAlertDialogMessageView5 = this.F;
                    cOUIAlertDialogMessageView5.setPaddingRelative(0, cOUIAlertDialogMessageView5.getPaddingTop(), 0, this.F.getPaddingBottom());
                    this.B.removeView(this.F);
                    this.G.addView(this.H);
                    this.G.addView(this.F);
                }
                if (z6 && this.A.getParent() != this.G) {
                    this.z.removeView(this.A);
                    LinearLayoutCompat.LayoutParams layoutParams3 = new LinearLayoutCompat.LayoutParams(-2, -2);
                    layoutParams3.setMarginStart(layoutParams3.getMarginStart() - (this.L - this.Q));
                    this.G.addView(this.I);
                    this.G.addView(this.A, layoutParams3);
                }
                if (this.E != null && (this.E.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) this.E.getLayoutParams();
                    if (marginLayoutParams2.topMargin == this.R) {
                        marginLayoutParams2.topMargin = 0;
                        this.E.setLayoutParams(marginLayoutParams2);
                        this.W = true;
                        this.E.setTopMarginFlag(false);
                    }
                }
                this.d0 = true;
                super.onMeasure(i, i2);
            }
        }
        if (this.E != null) {
            COUIMaxHeightNestedScrollView cOUIMaxHeightNestedScrollView = (COUIMaxHeightNestedScrollView) this.E.getParent();
            int iE = e(this.E);
            if (!this.d0) {
                cOUIMaxHeightNestedScrollView.setMaxHeight(i7 - this.y.getMeasuredHeight());
                super.onMeasure(i, i2);
                return;
            }
            int measuredHeight3 = ((i7 - iE) - this.x.getMeasuredHeight()) - this.z.getMeasuredHeight();
            COUIMaxHeightScrollView cOUIMaxHeightScrollView4 = this.C;
            if (cOUIMaxHeightScrollView4 != null) {
                if (measuredHeight3 > 0) {
                    cOUIMaxHeightScrollView4.setVisibility(0);
                    this.C.setMaxHeight(measuredHeight3);
                    if (measuredHeight3 < this.f0) {
                        this.C.setMinHeight(measuredHeight3);
                    }
                } else {
                    cOUIMaxHeightScrollView4.setVisibility(8);
                    this.C.setMinHeight(0);
                }
                int iMax = ((i7 - Math.max(measuredHeight3, 0)) - this.x.getMeasuredHeight()) - this.z.getMeasuredHeight();
                if (iMax > 0) {
                    cOUIMaxHeightNestedScrollView.setMaxHeight(iMax);
                }
                super.onMeasure(i, i2);
            }
        }
    }

    public void setBlurBackgroundWindow(boolean z) {
        this.k0 = z;
    }

    public void setCustomDialogPaddingBottom(int i) {
        if (i >= this.s) {
            this.q0 = i;
        } else {
            sd2.c("DialogMaxLinearLayout", "setCustomDialogPaddingBottom can't be less than 24dp");
        }
    }

    public void setHasLoading(boolean z) {
        this.m0 = z;
    }

    public void setHasMessageMerge(boolean z) {
        this.u = z;
    }

    @Deprecated
    public void setIsSupportRoundCornerWhenBlur(boolean z) {
    }

    public void setIsTiny(boolean z) {
        this.n0 = z;
    }

    public void setMaxHeight(int i) {
        this.l = i;
    }

    public void setMaxWidth(int i) {
        this.k = i;
    }

    public void setNeedMinHeight(int i) {
        this.m = i;
    }

    public void setNeedReMeasureLayoutId(int i) {
        this.n = i;
    }

    public void setNeedSetPaddingLayoutId(int i) {
        this.o = i;
    }

    public void setSupportDynamicMarginTop(boolean z) {
        this.p0 = z;
    }

    public COUIAlertDialogMaxLinearLayout(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        super(context, attributeSet);
        this.i = "DialogMaxLinearLayout";
        this.j = new Rect();
        this.n = -1;
        this.o = -1;
        this.Q = 5;
        this.d0 = false;
        this.e0 = -1;
        this.f0 = -1;
        this.h0 = -1;
        this.i0 = -1;
        this.k0 = false;
        this.l0 = false;
        this.m0 = false;
        this.n0 = false;
        this.p0 = false;
        this.u0 = new a();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUIAlertDialogMaxLinearLayout);
        this.k = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUIAlertDialogMaxLinearLayout_maxWidth, 0);
        this.l = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUIAlertDialogMaxLinearLayout_maxHeight, 0);
        this.p = getResources().getDimensionPixelSize(com.support.dialog.R$dimen.coui_alert_dialog_scroll_padding_top_message);
        this.q = getResources().getDimensionPixelSize(com.support.dialog.R$dimen.coui_alert_dialog_scroll_padding_bottom_message);
        int dimensionPixelSize = getResources().getDimensionPixelSize(com.support.dialog.R$dimen.coui_dialog_layout_margin_vertical);
        this.s = dimensionPixelSize;
        this.r = dimensionPixelSize;
        this.t = getResources().getDimensionPixelSize(com.support.dialog.R$dimen.coui_dialog_layout_margin_horizontal);
        this.v = getResources().getDimensionPixelSize(com.support.dialog.R$dimen.coui_dialog_layout_content_panel_layout_min_height);
        this.w = getResources().getDimensionPixelSize(com.support.dialog.R$dimen.coui_dialog_layout_customview_min_height);
        Resources resources = getResources();
        int i = com.support.dialog.R$dimen.coui_alert_dialog_message_padding_left;
        this.L = resources.getDimensionPixelSize(i);
        this.M = getResources().getDimensionPixelSize(i);
        this.s0 = getResources().getDimensionPixelSize(com.support.dialog.R$dimen.coui_dialog_os_16_1_radius_33_dp);
        this.t0 = getResources().getDimensionPixelSize(com.support.dialog.R$dimen.coui_dialog_os_16_1_radius_16_dp);
        this.R = getResources().getDimensionPixelSize(com.support.dialog.R$dimen.coui_bottom_alert_dialog_buttonbar_margintop);
        this.l0 = d6h.f();
        this.j0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUIAlertDialogMaxLinearLayout_clip_radius_root, -1);
        typedArrayObtainStyledAttributes.recycle();
    }
}
