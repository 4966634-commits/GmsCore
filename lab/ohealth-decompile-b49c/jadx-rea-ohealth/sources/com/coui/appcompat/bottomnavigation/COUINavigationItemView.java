package com.coui.appcompat.bottomnavigation;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.DimenRes;
import androidx.annotation.LayoutRes;
import androidx.annotation.NonNull;
import androidx.appcompat.view.menu.MenuItemImpl;
import androidx.appcompat.widget.TooltipCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.coui.appcompat.material.bottomnavigation.BottomNavigationItemView;
import com.coui.appcompat.reddot.COUIHintRedDot;
import com.google.android.material.R;
import com.oplus.aiunit.vision.uxn;
import com.oplus.aiunit.vision.vd2;
import com.oplus.aiunit.vision.yg2;
import com.support.bottomnavigation.R$bool;
import com.support.bottomnavigation.R$dimen;
import com.support.bottomnavigation.R$id;
import com.support.bottomnavigation.R$layout;
import org.jetbrains.annotations.NotNull;

@SuppressLint({"RestrictedApi"})
/* loaded from: classes9.dex */
public class COUINavigationItemView extends BottomNavigationItemView {
    public boolean A0;
    public vd2 B0;
    public yg2 C0;
    public int D0;
    public AccessibilityManager E0;
    public final RectF W;
    public int d0;
    public int e0;
    public int f0;
    public int g0;
    public int h0;
    public int i0;
    public int j0;
    public int k0;
    public int l0;
    public int m0;
    public int[] n0;
    public int o0;
    public TextView p0;
    public TextView q0;

    /* renamed from: r0, reason: collision with root package name */
    public ImageView f75r0;
    public FrameLayout s0;
    public FrameLayout t0;
    public COUIHintRedDot u0;
    public Rect v0;
    public int w0;
    public boolean x0;
    public boolean y0;
    public boolean z0;

    public COUINavigationItemView(@NonNull @NotNull Context context) throws Resources.NotFoundException {
        super(context);
        this.W = new RectF();
        this.d0 = -2;
        this.e0 = 1;
        this.f0 = getResources().getDimensionPixelSize(R$dimen.coui_navigation_enlarge_icon_size);
        this.g0 = getResources().getDimensionPixelSize(R$dimen.coui_navigation_normal_icon_size);
        this.h0 = getResources().getDimensionPixelSize(R$dimen.coui_navigation_enlarge_item_height);
        this.i0 = getResources().getDimensionPixelSize(R$dimen.coui_navigation_normal_item_height);
        this.j0 = getResources().getDimensionPixelSize(R$dimen.coui_navigation_enlarge_icon_margin_top);
        this.k0 = getResources().getDimensionPixelSize(R$dimen.coui_navigation_red_dot_with_number_vertical_offset);
        this.l0 = 0;
        this.m0 = getResources().getDimensionPixelSize(R$dimen.coui_navigation_red_dot_offset);
        this.n0 = new int[2];
        this.x0 = false;
        this.y0 = false;
        this.z0 = false;
        this.A0 = false;
        this.E0 = null;
        this.p0 = (TextView) findViewById(R.id.navigation_bar_item_small_label_view);
        this.q0 = (TextView) findViewById(R.id.navigation_bar_item_large_label_view);
        this.f75r0 = (ImageView) findViewById(R.id.navigation_bar_item_icon_view);
        this.s0 = (FrameLayout) findViewById(R.id.navigation_bar_item_icon_container);
        this.t0 = (FrameLayout) findViewById(R$id.fl_root);
        this.u0 = (COUIHintRedDot) findViewById(R$id.red_dot);
        setTextSize(context.getResources().getDimensionPixelSize(R$dimen.coui_navigation_item_text_size));
        setClipChildren(false);
        setClipToPadding(false);
        setHapticFeedbackEnabled(false);
        this.l0 = context.getResources().getDimensionPixelSize(R$dimen.coui_navigation_red_dot_with_number_horizontal_offset);
        x();
        this.E0 = (AccessibilityManager) context.getSystemService("accessibility");
    }

    public final boolean A() {
        return getLayoutDirection() == 1;
    }

    public final void B() {
        if (this.u0.getVisibility() == 8) {
            return;
        }
        if (this.v0 == null) {
            this.v0 = new Rect();
        }
        z(this.n0);
        if (ViewCompat.getLayoutDirection(this) == 1) {
            this.v0.set(this.s0.getLeft(), this.s0.getTop(), this.s0.getLeft() + this.u0.getMeasuredWidth(), this.s0.getTop() + this.u0.getMeasuredHeight());
            Rect rect = this.v0;
            int[] iArr = this.n0;
            rect.offset(-iArr[0], -iArr[1]);
        } else {
            this.v0.set(this.s0.getRight() - this.u0.getMeasuredWidth(), this.s0.getTop(), this.s0.getRight(), this.s0.getTop() + this.u0.getMeasuredHeight());
            Rect rect2 = this.v0;
            int[] iArr2 = this.n0;
            rect2.offset(iArr2[0], -iArr2[1]);
        }
        COUIHintRedDot cOUIHintRedDot = this.u0;
        Rect rect3 = this.v0;
        cOUIHintRedDot.layout(rect3.left, rect3.top, rect3.right, rect3.bottom);
    }

    public final void C() throws Resources.NotFoundException {
        int measuredWidth;
        int measuredWidth2;
        View childAt = this.t0.getChildAt(0);
        View childAt2 = this.t0.getChildAt(1);
        int dimensionPixelSize = getResources().getDimensionPixelSize(R$dimen.coui_navigation_enlarge_icon_horizontal_margin);
        int measuredWidth3 = ((this.t0.getMeasuredWidth() - childAt.getMeasuredWidth()) - childAt2.getMeasuredWidth()) - dimensionPixelSize;
        int i = measuredWidth3 > 0 ? measuredWidth3 / 2 : 0;
        if (this.y0) {
            measuredWidth2 = (this.t0.getMeasuredWidth() / 2) - (childAt.getMeasuredWidth() / 2);
            measuredWidth = (this.t0.getMeasuredWidth() / 2) + (childAt.getMeasuredWidth() / 2);
        } else {
            measuredWidth = i + childAt.getMeasuredWidth();
            measuredWidth2 = i;
        }
        childAt.layout(measuredWidth2, (this.t0.getMeasuredHeight() / 2) - (childAt.getMeasuredHeight() / 2), measuredWidth, (this.t0.getMeasuredHeight() / 2) + (childAt.getMeasuredHeight() / 2));
        int right = childAt.getRight() + dimensionPixelSize;
        int measuredWidth4 = this.t0.getMeasuredWidth() - i;
        int measuredHeight = (this.t0.getMeasuredHeight() / 2) - (childAt2.getMeasuredHeight() / 2);
        int measuredHeight2 = (this.t0.getMeasuredHeight() / 2) + (childAt2.getMeasuredHeight() / 2);
        childAt2.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth4 - right, 1073741824), View.MeasureSpec.makeMeasureSpec(childAt2.getMeasuredHeight(), 1073741824));
        childAt2.layout(right, measuredHeight, measuredWidth4, measuredHeight2);
        if (this.y0) {
            childAt2.setVisibility(8);
        }
        this.A0 = true;
    }

    public final void D() throws Resources.NotFoundException {
        View childAt = this.t0.getChildAt(0);
        View childAt2 = this.t0.getChildAt(1);
        int dimensionPixelSize = getResources().getDimensionPixelSize(R$dimen.coui_navigation_enlarge_icon_horizontal_margin);
        int measuredWidth = ((this.t0.getMeasuredWidth() - childAt.getMeasuredWidth()) - childAt2.getMeasuredWidth()) - dimensionPixelSize;
        int i = measuredWidth > 0 ? measuredWidth / 2 : 0;
        if (this.y0) {
            childAt.layout((this.t0.getMeasuredWidth() / 2) - (childAt.getMeasuredWidth() / 2), (this.t0.getMeasuredHeight() / 2) - (childAt.getMeasuredHeight() / 2), (this.t0.getMeasuredWidth() / 2) + (childAt.getMeasuredWidth() / 2), (this.t0.getMeasuredHeight() / 2) + (childAt.getMeasuredHeight() / 2));
        } else {
            int measuredWidth2 = this.t0.getMeasuredWidth() - i;
            childAt.layout(measuredWidth2 - childAt.getMeasuredWidth(), (this.t0.getMeasuredHeight() / 2) - (childAt.getMeasuredHeight() / 2), measuredWidth2, (this.t0.getMeasuredHeight() / 2) + (childAt.getMeasuredHeight() / 2));
        }
        int left = childAt.getLeft() - dimensionPixelSize;
        int measuredHeight = (this.t0.getMeasuredHeight() / 2) - (childAt2.getMeasuredHeight() / 2);
        int measuredHeight2 = (this.t0.getMeasuredHeight() / 2) + (childAt2.getMeasuredHeight() / 2);
        childAt2.measure(View.MeasureSpec.makeMeasureSpec(left - i, 1073741824), View.MeasureSpec.makeMeasureSpec(childAt2.getMeasuredHeight(), 1073741824));
        childAt2.layout(i, measuredHeight, left, measuredHeight2);
        if (this.y0) {
            childAt2.setVisibility(8);
        }
        this.A0 = true;
    }

    public void E(boolean z, boolean z2) {
        this.x0 = z;
        this.y0 = z2;
    }

    public void F() {
        View childAt = this.t0.getChildAt(0);
        View childAt2 = this.t0.getChildAt(1);
        int dimensionPixelSize = (this.y0 && isSelected()) ? 0 : getResources().getDimensionPixelSize(R$dimen.coui_navigation_icon_margin_top);
        childAt.layout((this.t0.getMeasuredWidth() / 2) - (childAt.getMeasuredWidth() / 2), dimensionPixelSize, (this.t0.getMeasuredWidth() / 2) + (childAt.getMeasuredWidth() / 2), childAt.getMeasuredHeight() + dimensionPixelSize);
        int measuredWidth = (this.t0.getMeasuredWidth() / 2) - (childAt2.getMeasuredWidth() / 2);
        int measuredWidth2 = (this.t0.getMeasuredWidth() / 2) + (childAt2.getMeasuredWidth() / 2);
        int measuredHeight = this.t0.getMeasuredHeight() - childAt2.getMeasuredHeight();
        Resources resources = getResources();
        int i = R$dimen.coui_navigation_icon_margin_top;
        int dimensionPixelSize2 = measuredHeight - resources.getDimensionPixelSize(i);
        Resources resources2 = getResources();
        int i2 = R$dimen.coui_navigation_text_margin_top;
        childAt2.layout(measuredWidth, dimensionPixelSize2 + resources2.getDimensionPixelSize(i2), measuredWidth2, (this.t0.getMeasuredHeight() - getResources().getDimensionPixelSize(i)) + getResources().getDimensionPixelSize(i2));
        if (this.y0) {
            childAt2.setVisibility(0);
        }
        this.A0 = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.z0) {
            if (motionEvent.getActionMasked() == 0) {
                this.C0.h(true);
            }
            if (motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 3) {
                this.C0.h(false);
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public COUIHintRedDot getCOUIHintRedDot() {
        return this.u0;
    }

    @Override // com.coui.appcompat.material.bottomnavigation.BottomNavigationItemView, com.coui.appcompat.material.navigation.NavigationBarItemView
    @DimenRes
    public int getItemDefaultMarginResId() {
        return R$dimen.coui_navigation_enlarge_default_margin;
    }

    @Override // com.coui.appcompat.material.bottomnavigation.BottomNavigationItemView, com.coui.appcompat.material.navigation.NavigationBarItemView
    @LayoutRes
    public int getItemLayoutResId() {
        return R$layout.coui_navigation_item_layout;
    }

    @Override // com.coui.appcompat.material.navigation.NavigationBarItemView, androidx.appcompat.view.menu.MenuView.ItemView
    public void initialize(@NonNull MenuItemImpl menuItemImpl, int i) {
        super.initialize(menuItemImpl, i);
        TooltipCompat.setTooltipText(this, "");
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.x0) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.t0.getLayoutParams();
            layoutParams.gravity = 80;
            if (this.y0) {
                layoutParams.height = this.h0;
                setIconSize(this.g0);
                setIconTintList(null);
            } else {
                layoutParams.height = this.i0;
            }
            this.t0.setLayoutParams(layoutParams);
            y(isSelected());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.u0.setPointMode(0);
        this.u0.setPointText("");
        this.u0.setVisibility(4);
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
        if (this.E0.isTouchExplorationEnabled()) {
            return true;
        }
        return zOnHoverEvent;
    }

    @Override // com.coui.appcompat.material.navigation.NavigationBarItemView, android.view.View
    public void onInitializeAccessibilityNodeInfo(@NonNull AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (this.D0 == 0) {
            AccessibilityNodeInfoCompat accessibilityNodeInfoCompatWrap = AccessibilityNodeInfoCompat.wrap(accessibilityNodeInfo);
            accessibilityNodeInfoCompatWrap.setCollectionItemInfo(null);
            accessibilityNodeInfoCompatWrap.setRoleDescription(null);
            accessibilityNodeInfo.setClassName("android.widget.Button");
            accessibilityNodeInfo.setSelected(false);
            accessibilityNodeInfoCompatWrap.addAction(AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_CLICK);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) throws Resources.NotFoundException {
        super.onLayout(z, i, i2, i3, i4);
        boolean z2 = getContext().getResources().getBoolean(R$bool.is_big_layout);
        if (this.o0 == 1 || !z2) {
            F();
        } else if (A()) {
            D();
        } else {
            C();
        }
        B();
    }

    @Override // com.coui.appcompat.material.navigation.NavigationBarItemView, android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.W.set(0.0f, 0.0f, i, i2);
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        yg2 yg2Var = this.C0;
        if (yg2Var == null) {
            super.setBackground(drawable);
        } else if (drawable == null) {
            yg2Var.i(new ColorDrawable(0));
        } else {
            yg2Var.i(drawable);
        }
    }

    @Override // com.coui.appcompat.material.navigation.NavigationBarItemView, androidx.appcompat.view.menu.MenuView.ItemView
    public void setChecked(boolean z) {
        y(z);
        setSelected(z);
    }

    public void setNavigationType(int i) {
        if (this.D0 != i) {
            this.D0 = i;
        }
    }

    public void setShowPressShadow(boolean z) {
        this.z0 = z;
    }

    public void setTextSize(int i) {
        this.w0 = i;
        this.p0.setTextSize(0, i);
        this.q0.setTextSize(0, this.w0);
        requestLayout();
    }

    public void w(int i) {
        this.o0 = i;
        requestLayout();
    }

    public final void x() throws Resources.NotFoundException {
        setDefaultFocusHighlightEnabled(false);
        float dimension = getContext().getResources().getDimension(R$dimen.coui_navigation_item_background_radius);
        vd2 vd2Var = new vd2(getContext(), 1);
        this.B0 = vd2Var;
        vd2Var.D(this.W, dimension, dimension);
        this.B0.y(false);
        this.B0.F(0.0f);
        yg2 yg2Var = new yg2(new Drawable[]{getBackground() == null ? new ColorDrawable(0) : getBackground(), this.B0});
        this.C0 = yg2Var;
        super.setBackground(yg2Var);
    }

    public final void y(boolean z) {
        if (this.y0) {
            setIconSize(z ? this.f0 : this.g0);
            this.p0.setVisibility(z ? 8 : 0);
            if (this.A0) {
                return;
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.s0.getLayoutParams();
            layoutParams.setMargins(0, z ? 0 : this.j0, 0, 0);
            this.s0.setLayoutParams(layoutParams);
        }
    }

    public final void z(int[] iArr) {
        if (this.u0.getPointMode() == 1) {
            int i = this.m0;
            iArr[1] = i;
            iArr[0] = i;
            return;
        }
        iArr[1] = this.k0;
        iArr[0] = this.l0;
        if (this.u0.getPointNumber() >= 100 && this.u0.getPointNumber() < 1000) {
            iArr[0] = iArr[0] + uxn.d(getContext(), this.e0);
        } else {
            if (this.u0.getPointNumber() <= 0 || this.u0.getPointNumber() >= 10) {
                return;
            }
            iArr[0] = iArr[0] + uxn.d(getContext(), this.d0);
        }
    }
}
