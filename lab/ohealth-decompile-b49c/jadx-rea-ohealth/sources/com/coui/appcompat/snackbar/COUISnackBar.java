package com.coui.appcompat.snackbar;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Outline;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StringRes;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.dynamicanimation.animation.FloatPropertyCompat;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.coui.component.responsiveui.ResponsiveUIModel;
import com.coui.component.responsiveui.layoutgrid.MarginType;
import com.oplus.aiunit.vision.d6h;
import com.oplus.aiunit.vision.ih2;
import com.oplus.aiunit.vision.kh0;
import com.oplus.aiunit.vision.o8i;
import com.oplus.aiunit.vision.sd2;
import com.oplus.aiunit.vision.uxn;
import com.oplus.aiunit.vision.zb2;
import com.oplus.graphics.OplusOutline;
import com.oplus.graphics.OplusOutlineAdapter;
import com.support.appcompat.R$attr;
import com.support.appcompat.R$style;
import com.support.snackbar.R$color;
import com.support.snackbar.R$dimen;
import com.support.snackbar.R$id;
import com.support.snackbar.R$layout;
import com.support.snackbar.R$styleable;

/* loaded from: classes9.dex */
public class COUISnackBar extends RelativeLayout {
    public static int f0;
    public int A;
    public int B;
    public String C;
    public Runnable D;
    public Rect E;
    public ResponsiveUIModel F;
    public boolean G;
    public boolean H;
    public boolean I;
    public boolean L;
    public com.coui.appcompat.animation.dynamicanimation.b M;
    public float Q;
    public int R;
    public int W;
    public int d0;
    public final FloatPropertyCompat<Float> e0;
    public final int i;
    public final int j;
    public final int k;
    public final int l;
    public final int m;
    public final int n;
    public final int o;
    public final int p;
    public final int q;
    public final int r;
    public ViewGroup s;
    public ViewGroup t;
    public TextView u;
    public TextView v;
    public ImageView w;
    public View x;
    public boolean y;
    public boolean z;

    public class a implements COUIDynamicAnimation.q {
        public final /* synthetic */ boolean a;

        public a(boolean z) {
            this.a = z;
        }

        @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.q
        public void onAnimationEnd(COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f, float f2) {
            if (this.a) {
                return;
            }
            COUISnackBar.this.l();
        }
    }

    public class b extends FloatPropertyCompat<Float> {
        public b(String str) {
            super(str);
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public float getValue(Float f) {
            return COUISnackBar.this.Q;
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void setValue(Float f, float f2) {
            COUISnackBar.this.setSnackBarProgress(f2);
        }
    }

    public class c implements View.OnClickListener {
        public final /* synthetic */ View.OnClickListener i;

        public c(View.OnClickListener onClickListener) {
            this.i = onClickListener;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.i.onClick(view);
            COUISnackBar cOUISnackBar = COUISnackBar.this;
            cOUISnackBar.k(cOUISnackBar.z);
        }
    }

    public class d extends ViewOutlineProvider {
        public final /* synthetic */ int a;
        public final /* synthetic */ int b;
        public final /* synthetic */ float c;
        public final /* synthetic */ int d;

        public d(int i, int i2, float f, int i3) {
            this.a = i;
            this.b = i2;
            this.c = f;
            this.d = i3;
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            if (d6h.a() == 1) {
                new OplusOutlineAdapter(outline, 1).setSmoothRoundRect(new Rect(0, 0, view.getWidth(), view.getHeight()), COUISnackBar.this.G ? view.getHeight() / 2.0f : this.a);
                return;
            }
            if (d6h.a() != 0) {
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), COUISnackBar.this.G ? this.d : this.a);
            } else if (COUISnackBar.this.G) {
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), this.d);
            } else {
                new OplusOutline(outline).setSmoothRoundRect(0, 0, view.getWidth(), view.getHeight(), this.b, this.c);
            }
        }
    }

    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            COUISnackBar.this.j();
        }
    }

    public interface f {
    }

    public COUISnackBar(Context context) throws Resources.NotFoundException {
        super(context);
        this.i = getResources().getDimensionPixelSize(R$dimen.coui_snack_bar_action_max_width);
        this.j = getResources().getDimensionPixelSize(R$dimen.coui_snack_bar_child_margin_vertical);
        this.k = getResources().getDimensionPixelSize(R$dimen.coui_snack_bar_child_margin_horizontal_start);
        this.l = getResources().getDimensionPixelSize(R$dimen.coui_snack_bar_action_margin_vertical);
        this.m = getResources().getDimensionPixelSize(R$dimen.coui_snack_bar_context_margin_start_with_icon);
        this.n = getResources().getDimensionPixelSize(R$dimen.coui_snack_bar_icon_width);
        this.o = getResources().getDimensionPixelSize(R$dimen.coui_snack_bar_action_margin_top_horizontal);
        this.p = getResources().getDimensionPixelSize(R$dimen.coui_snack_bar_action_margin_top_horizontal_tiny);
        this.q = getResources().getDimensionPixelSize(R$dimen.coui_snack_bar_action_margin_horizontal_start);
        this.r = getResources().getDimensionPixelSize(R$dimen.coui_snack_bar_action_margin_horizontal_end);
        this.z = false;
        this.E = new Rect();
        this.F = new ResponsiveUIModel(getContext(), 0, 0);
        this.G = true;
        this.H = true;
        this.L = false;
        this.Q = 0.0f;
        this.R = -1;
        this.e0 = new b("snackBarProperty");
        o(context, null);
    }

    private int getContainerWidth() {
        int paddingLeft = this.A + this.t.getPaddingLeft() + this.t.getPaddingRight();
        if (this.v.getVisibility() == 0) {
            paddingLeft += this.v.getMeasuredWidth() + this.r;
        }
        return p() ? paddingLeft + this.n + this.m : paddingLeft;
    }

    private int getMaxWidth() {
        getWindowVisibleDisplayFrame(this.E);
        this.F.rebuild(Math.max(0, this.E.width()), Math.max(0, this.E.height())).chooseMargin(MarginType.MARGIN_SMALL);
        return this.F.calculateGridWidth(6);
    }

    @Nullable
    public static ViewGroup m(View view) {
        ViewGroup viewGroup = null;
        while (!(view instanceof CoordinatorLayout)) {
            if (view instanceof FrameLayout) {
                if (view.getId() == 16908290) {
                    return (ViewGroup) view;
                }
                viewGroup = (ViewGroup) view;
            }
            if (view != null) {
                Object parent = view.getParent();
                view = parent instanceof View ? (View) parent : null;
            }
            if (view == null) {
                return viewGroup;
            }
        }
        return (ViewGroup) view;
    }

    private void setActionText(String str) {
        this.v.setText(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSnackBarProgress(float f2) {
        float f3;
        this.Q = f2;
        float f4 = f2 / 10000.0f;
        float f5 = 0.8f;
        float f6 = 0.0f;
        float f7 = 1.0f;
        if (this.I) {
            f3 = 1.0f;
        } else {
            f3 = 0.0f;
            f6 = 1.0f;
            f7 = 0.8f;
            f5 = 1.0f;
        }
        this.t.setScaleX(uxn.i(f5, f7, f4));
        this.t.setScaleY(uxn.i(f5, f7, f4));
        this.t.setAlpha(uxn.i(f6, f3, f4));
    }

    private void setTinyParams(TextView textView) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) textView.getLayoutParams();
        Resources resources = getResources();
        int i = R$dimen.coui_snack_bar_action_margin_bottom_single_lines_tiny;
        marginLayoutParams.topMargin = resources.getDimensionPixelSize(i);
        marginLayoutParams.bottomMargin = getResources().getDimensionPixelSize(i);
        textView.setLayoutParams(marginLayoutParams);
        textView.setPadding(textView.getPaddingStart(), 0, textView.getPaddingEnd(), 0);
    }

    @NonNull
    public static COUISnackBar u(Context context, @NonNull View view, @NonNull String str, int i) {
        return v(context, view, str, i, context.getResources().getDimensionPixelSize(R$dimen.coui_snack_bar_margin_bottom));
    }

    @NonNull
    public static COUISnackBar v(Context context, @NonNull View view, @NonNull String str, int i, int i2) {
        ViewGroup viewGroupM = m(view);
        if (viewGroupM == null) {
            throw new IllegalArgumentException("No suitable parent found from the given view. Please provide a valid view.");
        }
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(R$attr.couiColorSurfaceTop, typedValue, true) || !context.getTheme().resolveAttribute(R$attr.couiColorPrimaryNeutral, typedValue, true)) {
            ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, R$style.Theme_COUI_Main);
            Log.e("COUISnackBar", "Expected theme to define couiColorSurfaceTop and couiColorPrimaryNeutral.");
            context = contextThemeWrapper;
        }
        COUISnackBar cOUISnackBar = (COUISnackBar) LayoutInflater.from(context).inflate(R$layout.coui_snack_bar_show_layout, viewGroupM, false);
        cOUISnackBar.setContentText(str);
        cOUISnackBar.setDuration(i);
        cOUISnackBar.setParent(viewGroupM);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) cOUISnackBar.getLayoutParams();
        marginLayoutParams.bottomMargin = i2;
        f0 = i2;
        cOUISnackBar.setTranslationY(cOUISnackBar.getHeight() + i2);
        boolean z = false;
        for (int i3 = 0; i3 < viewGroupM.getChildCount(); i3++) {
            if (viewGroupM.getChildAt(i3) instanceof COUISnackBar) {
                z = viewGroupM.getChildAt(i3).getVisibility() != 8;
            }
        }
        if (!z) {
            viewGroupM.addView(cOUISnackBar, marginLayoutParams);
        }
        return cOUISnackBar;
    }

    @NonNull
    public static COUISnackBar w(@NonNull View view, @NonNull String str, int i) {
        return u(view.getContext(), view, str, i);
    }

    public void f() throws Resources.NotFoundException {
        if (r(this.t.getMeasuredWidth())) {
            this.G = false;
            t();
            this.R = 1;
        } else {
            this.G = true;
            s();
            this.R = 0;
        }
    }

    public final void g(View view, int i) {
        if (view == null || n(view) == i) {
            return;
        }
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) view.getLayoutParams();
        int measuredHeight = (i - view.getMeasuredHeight()) / 2;
        if (this.R != 0) {
            view.offsetTopAndBottom(measuredHeight - layoutParams.topMargin);
        }
        layoutParams.topMargin = measuredHeight;
        layoutParams.bottomMargin = measuredHeight;
    }

    public String getActionText() {
        return String.valueOf(this.v.getText());
    }

    public TextView getActionView() {
        return this.v;
    }

    public String getContentText() {
        return String.valueOf(this.u.getText());
    }

    public TextView getContentView() {
        return this.u;
    }

    public int getDuration() {
        return this.B;
    }

    public final void h(boolean z) {
        this.I = z;
        this.M = new com.coui.appcompat.animation.dynamicanimation.b(Float.valueOf(this.Q), this.e0);
        com.coui.appcompat.animation.dynamicanimation.c cVar = new com.coui.appcompat.animation.dynamicanimation.c();
        cVar.i(0.0f);
        if (z) {
            cVar.l(0.3f);
        } else {
            cVar.l(0.25f);
        }
        this.M.E(cVar);
        this.M.a(new a(z));
        this.M.r(0.0f);
        this.M.x(10000.0f);
    }

    public final void i() {
        setVisibility(0);
        setTranslationY(0.0f);
        h(true);
    }

    public void j() {
        com.coui.appcompat.animation.dynamicanimation.b bVar = this.M;
        if (bVar != null && bVar.i() && !this.I) {
            sd2.a("COUISnackBar", "is in dismissing");
            return;
        }
        Runnable runnable = this.D;
        if (runnable != null) {
            removeCallbacks(runnable);
        }
        h(false);
    }

    public void k(boolean z) {
        if (!z) {
            j();
            return;
        }
        com.coui.appcompat.animation.dynamicanimation.b bVar = this.M;
        if (bVar != null && bVar.i() && !this.I) {
            this.M.c();
        }
        Runnable runnable = this.D;
        if (runnable != null) {
            removeCallbacks(runnable);
        }
        l();
    }

    public final void l() {
        ViewGroup viewGroup = this.t;
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
        ViewGroup viewGroup2 = this.s;
        if (viewGroup2 != null) {
            viewGroup2.removeView(this.x);
        }
    }

    public final int n(View view) {
        if (view == null) {
            return 0;
        }
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) view.getLayoutParams();
        return view.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
    }

    public void o(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        View viewInflate = View.inflate(context, R$layout.coui_snack_bar_item, this);
        this.x = viewInflate;
        this.t = (ViewGroup) viewInflate.findViewById(R$id.snack_bar);
        this.u = (TextView) this.x.findViewById(R$id.tv_snack_bar_content);
        this.v = (TextView) this.x.findViewById(R$id.tv_snack_bar_action);
        this.w = (ImageView) this.x.findViewById(R$id.iv_snack_bar_icon);
        this.y = q(getContext());
        f0 = new ViewGroup.MarginLayoutParams(context, attributeSet).bottomMargin;
        setVisibility(8);
        this.D = new e();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUISnackBar, 0, 0);
        try {
            try {
                int i = R$styleable.COUISnackBar_defaultSnackBarContentText;
                if (typedArrayObtainStyledAttributes.getString(i) != null) {
                    setContentText(typedArrayObtainStyledAttributes.getString(i));
                    setDuration(typedArrayObtainStyledAttributes.getInt(R$styleable.COUISnackBar_snackBarDisappearTime, 0));
                }
                setIconDrawable(typedArrayObtainStyledAttributes.getDrawable(R$styleable.COUISnackBar_couiSnackBarIcon));
            } catch (Exception e2) {
                Log.e("COUISnackBar", "Failure setting COUISnackBar " + e2.getMessage());
            }
            typedArrayObtainStyledAttributes.recycle();
            this.L = d6h.f();
            this.t.setOutlineProvider(new d(zb2.c(context, R$attr.couiRoundCornerL), zb2.c(context, R$attr.couiRoundCornerLRadius), zb2.e(context, R$attr.couiRoundCornerLWeight), zb2.c(context, R$attr.couiRoundCornerXXL)));
            this.t.setClipToOutline(true);
            o8i.g(this.t, 2, getContext().getResources().getDimensionPixelOffset(R$dimen.coui_snack_bar_shadow_size), context.getResources().getDimensionPixelOffset(com.support.appcompat.R$dimen.support_shadow_size_level_one), getContext().getResources().getColor(R$color.coui_snack_bar_background_shadow_color));
            Resources resources = getResources();
            int i2 = com.support.grid.R$dimen.grid_guide_column_card_margin_start;
            this.W = resources.getDimensionPixelOffset(i2) - this.t.getPaddingStart();
            this.d0 = getResources().getDimensionPixelOffset(i2) - this.t.getPaddingEnd();
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.D);
        this.s = null;
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) throws Resources.NotFoundException {
        super.onLayout(z, i, i2, i3, i4);
        if (z && this.H) {
            f();
        }
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public void onMeasure(int i, int i2) {
        int i3;
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        this.A = ((int) this.u.getPaint().measureText(this.C)) + (this.k << 1);
        int maxWidth = getMaxWidth() + this.t.getPaddingLeft() + this.t.getPaddingRight();
        if (maxWidth > size) {
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.t.getLayoutParams();
            layoutParams.setMarginStart(this.W);
            layoutParams.setMarginEnd(this.d0);
            this.t.setLayoutParams(layoutParams);
            i3 = (size - this.W) - this.d0;
        } else {
            i3 = (maxWidth <= 0 || mode == 0) ? size : maxWidth;
        }
        if (!r(i3) && this.R == 1) {
            x();
        }
        if (maxWidth > 0 && mode != 0) {
            i = View.MeasureSpec.makeMeasureSpec(Math.min(maxWidth, size), mode);
        }
        if (this.y) {
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.t.getLayoutParams();
            Resources resources = getResources();
            int i4 = R$dimen.coui_snack_bar_layout_margin_tiny;
            layoutParams2.setMarginStart(resources.getDimensionPixelOffset(i4));
            layoutParams2.setMarginEnd(getResources().getDimensionPixelOffset(i4));
            this.t.setLayoutParams(layoutParams2);
        }
        super.onMeasure(i, i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0010  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x002a  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            Runnable runnable = this.D;
            if (runnable != null) {
                removeCallbacks(runnable);
            }
        } else if (action == 1) {
            if (this.D != null && getDuration() != 0) {
                removeCallbacks(this.D);
                postDelayed(this.D, getDuration());
            }
        } else if (action != 2) {
            if (action == 3) {
            }
        }
        return true;
    }

    public final boolean p() {
        return this.w.getDrawable() != null;
    }

    public final boolean q(Context context) {
        try {
            if (Build.VERSION.SDK_INT >= 30) {
                return context.getDisplay().getDisplayId() == 1;
            }
        } catch (UnsupportedOperationException e2) {
            Log.w("COUISnackBar", e2.toString());
        } catch (RuntimeException e3) {
            Log.w("COUISnackBar", e3.toString());
        }
        return kh0.c(context);
    }

    public final boolean r(int i) {
        return this.u.getLineCount() > 1 || (getContainerWidth() > i);
    }

    public final void s() {
        int iMax = Math.max(n(this.u), n(this.v));
        if (this.y) {
            setTinyParams(this.u);
            setTinyParams(this.v);
            return;
        }
        if (p()) {
            iMax = Math.max(n(this.w), iMax);
            g(this.w, iMax);
        }
        g(this.u, iMax);
        g(this.v, iMax);
    }

    public void setContentText(@StringRes int i) {
        setContentText(getResources().getString(i));
    }

    public void setDismissWithoutAnimate(boolean z) {
        this.z = z;
    }

    public void setDuration(@Nullable int i) {
        this.B = i;
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        Runnable runnable;
        super.setEnabled(z);
        this.v.setEnabled(z);
        this.u.setEnabled(z);
        this.w.setEnabled(z);
        if (getDuration() == 0 || (runnable = this.D) == null) {
            return;
        }
        removeCallbacks(runnable);
        postDelayed(this.D, getDuration());
    }

    @Deprecated
    public void setIconDrawable(@DrawableRes int i) {
        setIconDrawable(getResources().getDrawable(i, getContext().getTheme()));
    }

    public void setOnStatusChangeListener(f fVar) {
    }

    public void setParent(ViewGroup viewGroup) {
        this.s = viewGroup;
    }

    public final void t() throws Resources.NotFoundException {
        Resources resources;
        int i;
        int dimensionPixelSize = getResources().getDimensionPixelSize(R$dimen.coui_snack_bar_child_margin_vertical_multi_lines);
        if (p()) {
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.w.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.u.getLayoutParams();
            int measuredHeight = this.u.getMeasuredHeight();
            int measuredHeight2 = this.w.getMeasuredHeight();
            if (measuredHeight2 > measuredHeight) {
                layoutParams.topMargin = dimensionPixelSize;
                marginLayoutParams.topMargin = ((measuredHeight2 - measuredHeight) / 2) + dimensionPixelSize;
            } else {
                marginLayoutParams.topMargin = dimensionPixelSize;
                layoutParams.topMargin = ((measuredHeight - measuredHeight2) / 2) + dimensionPixelSize;
            }
            this.u.setLayoutParams(marginLayoutParams);
        } else {
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) this.u.getLayoutParams();
            marginLayoutParams2.topMargin = dimensionPixelSize;
            this.u.setLayoutParams(marginLayoutParams2);
        }
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.v.getLayoutParams();
        layoutParams2.topMargin = dimensionPixelSize + this.u.getMeasuredHeight() + (this.y ? this.p : this.o);
        if (this.y) {
            resources = getResources();
            i = R$dimen.coui_snack_bar_action_margin_bottom_multi_lines_tiny;
        } else {
            resources = getResources();
            i = R$dimen.coui_snack_bar_action_margin_bottom_multi_lines;
        }
        layoutParams2.bottomMargin = resources.getDimensionPixelSize(i);
        this.v.setLayoutParams(layoutParams2);
        if (this.y) {
            int dimensionPixelSize2 = getResources().getDimensionPixelSize(R$dimen.coui_snack_bar_action_padding_tiny);
            TextView textView = this.v;
            textView.setPadding(textView.getPaddingLeft(), dimensionPixelSize2, this.v.getPaddingRight(), dimensionPixelSize2);
        }
    }

    public final void x() {
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.w.getLayoutParams();
        Resources resources = getResources();
        int i = R$dimen.coui_snack_bar_icon_margin_top_horizontal;
        layoutParams.topMargin = resources.getDimensionPixelSize(i);
        layoutParams.bottomMargin = getResources().getDimensionPixelSize(i);
        this.w.setLayoutParams(layoutParams);
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.u.getLayoutParams();
        Resources resources2 = getResources();
        int i2 = R$dimen.coui_snack_bar_child_margin_vertical;
        layoutParams2.topMargin = resources2.getDimensionPixelSize(i2);
        layoutParams2.bottomMargin = getResources().getDimensionPixelSize(i2);
        this.u.setLayoutParams(layoutParams2);
        RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) this.v.getLayoutParams();
        Resources resources3 = getResources();
        int i3 = R$dimen.coui_snack_bar_action_margin_vertical;
        layoutParams3.topMargin = resources3.getDimensionPixelSize(i3);
        layoutParams3.bottomMargin = getResources().getDimensionPixelSize(i3);
        this.v.setLayoutParams(layoutParams3);
    }

    public void y(String str, @Nullable View.OnClickListener onClickListener) {
        if (TextUtils.isEmpty(str)) {
            this.v.setVisibility(8);
            this.v.setOnClickListener(null);
            Runnable runnable = this.D;
            if (runnable != null) {
                removeCallbacks(runnable);
                return;
            }
            return;
        }
        this.v.setVisibility(0);
        setActionText(str);
        if (onClickListener != null) {
            ih2.b(this.v);
            this.v.setOnClickListener(new c(onClickListener));
        }
    }

    public void z() {
        Runnable runnable;
        if (getDuration() != 0 && (runnable = this.D) != null) {
            removeCallbacks(runnable);
            postDelayed(this.D, getDuration());
        }
        i();
        if (getParent() instanceof ViewGroup) {
            ((ViewGroup) getParent()).setClipChildren(false);
        }
    }

    public void setContentText(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.u.setText(str);
            this.C = str;
            return;
        }
        this.u.setVisibility(8);
        Runnable runnable = this.D;
        if (runnable != null) {
            removeCallbacks(runnable);
        }
    }

    @Deprecated
    public void setIconDrawable(Drawable drawable) {
        if (drawable == null) {
            this.w.setVisibility(8);
            ((ViewGroup.MarginLayoutParams) this.u.getLayoutParams()).setMarginStart(getContext().getResources().getDimensionPixelSize(R$dimen.coui_snack_bar_child_margin_horizontal_no_icon_start));
        } else {
            this.w.setVisibility(0);
            this.w.setImageDrawable(drawable);
            ((ViewGroup.MarginLayoutParams) this.u.getLayoutParams()).setMarginStart(this.k);
        }
    }

    public COUISnackBar(Context context, @Nullable AttributeSet attributeSet) throws Resources.NotFoundException {
        super(context, attributeSet);
        this.i = getResources().getDimensionPixelSize(R$dimen.coui_snack_bar_action_max_width);
        this.j = getResources().getDimensionPixelSize(R$dimen.coui_snack_bar_child_margin_vertical);
        this.k = getResources().getDimensionPixelSize(R$dimen.coui_snack_bar_child_margin_horizontal_start);
        this.l = getResources().getDimensionPixelSize(R$dimen.coui_snack_bar_action_margin_vertical);
        this.m = getResources().getDimensionPixelSize(R$dimen.coui_snack_bar_context_margin_start_with_icon);
        this.n = getResources().getDimensionPixelSize(R$dimen.coui_snack_bar_icon_width);
        this.o = getResources().getDimensionPixelSize(R$dimen.coui_snack_bar_action_margin_top_horizontal);
        this.p = getResources().getDimensionPixelSize(R$dimen.coui_snack_bar_action_margin_top_horizontal_tiny);
        this.q = getResources().getDimensionPixelSize(R$dimen.coui_snack_bar_action_margin_horizontal_start);
        this.r = getResources().getDimensionPixelSize(R$dimen.coui_snack_bar_action_margin_horizontal_end);
        this.z = false;
        this.E = new Rect();
        this.F = new ResponsiveUIModel(getContext(), 0, 0);
        this.G = true;
        this.H = true;
        this.L = false;
        this.Q = 0.0f;
        this.R = -1;
        this.e0 = new b("snackBarProperty");
        o(context, attributeSet);
    }
}
