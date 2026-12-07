package com.coui.appcompat.navigationrail;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.DimenRes;
import androidx.annotation.LayoutRes;
import androidx.annotation.NonNull;
import androidx.appcompat.view.menu.MenuItemImpl;
import androidx.appcompat.widget.TooltipCompat;
import androidx.core.view.ViewCompat;
import com.coui.appcompat.material.navigation.NavigationBarItemView;
import com.coui.appcompat.reddot.COUIHintRedDot;
import com.google.android.material.R;
import com.oplus.aiunit.vision.cc2;
import com.oplus.aiunit.vision.uxn;
import com.oplus.aiunit.vision.vd2;
import com.oplus.aiunit.vision.yg2;
import com.support.sidenavigationbar.R$dimen;
import com.support.sidenavigationbar.R$id;
import com.support.sidenavigationbar.R$layout;

@SuppressLint({"RestrictedApi"})
/* loaded from: classes9.dex */
public class COUINavigationRailItemView extends NavigationBarItemView {
    public final TextView W;
    public final TextView d0;
    public final RectF e0;
    public int f0;
    public yg2 g0;
    public COUIHintRedDot h0;
    public ImageView i0;
    public FrameLayout j0;
    public FrameLayout k0;
    public FrameLayout l0;
    public Rect m0;
    public int n0;
    public int o0;
    public int p0;
    public int q0;

    /* renamed from: r0, reason: collision with root package name */
    public int f86r0;
    public int[] s0;
    public int t0;
    public int u0;
    public ViewGroup.MarginLayoutParams v0;

    public COUINavigationRailItemView(@NonNull Context context) throws Resources.NotFoundException {
        super(context);
        this.e0 = new RectF();
        this.n0 = -2;
        this.o0 = 1;
        this.p0 = getResources().getDimensionPixelSize(R$dimen.coui_side_navigation_red_dot_with_number_vertical_offset);
        this.q0 = getResources().getDimensionPixelSize(R$dimen.coui_side_navigation_red_dot_with_number_horizontal_offset);
        this.f86r0 = getResources().getDimensionPixelSize(R$dimen.coui_side_navigation_red_dot_offset);
        this.s0 = new int[2];
        this.W = (TextView) findViewById(R.id.navigation_bar_item_small_label_view);
        this.d0 = (TextView) findViewById(R.id.navigation_bar_item_large_label_view);
        this.h0 = (COUIHintRedDot) findViewById(R$id.red_dot);
        this.i0 = (ImageView) findViewById(R.id.navigation_bar_item_icon_view);
        this.j0 = (FrameLayout) findViewById(R.id.navigation_bar_item_icon_container);
        this.k0 = (FrameLayout) findViewById(R$id.navigation_bar_item_labels_group_self);
        this.l0 = (FrameLayout) findViewById(R$id.fl_root_rail);
        this.t0 = getResources().getDimensionPixelSize(R$dimen.coui_navigation_margin_vertical);
        this.u0 = getResources().getDimensionPixelSize(R$dimen.coui_navigation_rail_text_margin_top);
        setClipChildren(false);
        setClipToPadding(false);
        setTextSize(context.getResources().getDimensionPixelSize(R$dimen.coui_side_navigation_rail_item_text_size));
        w();
    }

    private void w() throws Resources.NotFoundException {
        setDefaultFocusHighlightEnabled(false);
        float dimension = getContext().getResources().getDimension(R$dimen.coui_side_navigation_item_background_radius);
        vd2 vd2Var = new vd2(getContext(), 1);
        vd2Var.D(this.e0, dimension, dimension);
        vd2Var.y(false);
        vd2Var.F(0.0f);
        this.g0 = new yg2(new Drawable[]{getBackground() == null ? new ColorDrawable(0) : getBackground(), vd2Var});
        cc2.c(this, false);
        super.setBackground(this.g0);
    }

    private void x(int[] iArr) {
        if (this.h0.getPointMode() == 1) {
            int i = this.f86r0;
            iArr[1] = i;
            iArr[0] = i;
            return;
        }
        iArr[1] = this.p0;
        iArr[0] = this.q0;
        if (this.h0.getPointNumber() >= 100 && this.h0.getPointNumber() < 1000) {
            iArr[0] = iArr[0] + uxn.d(getContext(), this.o0);
        } else {
            if (this.h0.getPointNumber() <= 0 || this.h0.getPointNumber() >= 10) {
                return;
            }
            iArr[0] = iArr[0] + uxn.d(getContext(), this.n0);
        }
    }

    private void y() {
        if (this.h0.getVisibility() == 8) {
            return;
        }
        if (this.m0 == null) {
            this.m0 = new Rect();
        }
        x(this.s0);
        if (ViewCompat.getLayoutDirection(this) == 1) {
            this.m0.set(this.j0.getLeft(), this.j0.getTop(), this.j0.getLeft() + this.h0.getMeasuredWidth(), this.j0.getTop() + this.h0.getMeasuredHeight());
            Rect rect = this.m0;
            int[] iArr = this.s0;
            rect.offset(-iArr[0], -iArr[1]);
        } else {
            this.m0.set(this.j0.getRight() - this.h0.getMeasuredWidth(), this.j0.getTop(), this.j0.getRight(), this.j0.getTop() + this.h0.getMeasuredHeight());
            Rect rect2 = this.m0;
            int[] iArr2 = this.s0;
            rect2.offset(iArr2[0], -iArr2[1]);
        }
        COUIHintRedDot cOUIHintRedDot = this.h0;
        Rect rect3 = this.m0;
        cOUIHintRedDot.layout(rect3.left, rect3.top, rect3.right, rect3.bottom);
    }

    private void z() {
        int measuredWidth = (this.l0.getMeasuredWidth() / 2) - (this.j0.getMeasuredWidth() / 2);
        int measuredWidth2 = this.j0.getMeasuredWidth() + measuredWidth;
        int paddingTop = this.t0 + getPaddingTop();
        this.j0.layout(measuredWidth, paddingTop, measuredWidth2, this.j0.getMeasuredHeight() + paddingTop);
        int measuredWidth3 = (this.l0.getMeasuredWidth() / 2) - (this.k0.getMeasuredWidth() / 2);
        int measuredWidth4 = this.k0.getMeasuredWidth() + measuredWidth3;
        int bottom = this.j0.getBottom() + this.u0;
        this.k0.layout(measuredWidth3, bottom, measuredWidth4, this.k0.getMeasuredHeight() + bottom);
    }

    public COUIHintRedDot getCOUIHintRedDot() {
        return this.h0;
    }

    @Override // com.coui.appcompat.material.navigation.NavigationBarItemView
    @DimenRes
    public int getItemDefaultMarginResId() {
        return R$dimen.coui_navigation_rail_item_icon_margin;
    }

    @Override // com.coui.appcompat.material.navigation.NavigationBarItemView
    @LayoutRes
    public int getItemLayoutResId() {
        return R$layout.coui_navigation_rail_item_layout;
    }

    public int getRootViewHeight() {
        return this.t0 + this.j0.getMeasuredHeight() + this.k0.getMeasuredHeight() + this.t0 + this.u0;
    }

    @Override // com.coui.appcompat.material.navigation.NavigationBarItemView, androidx.appcompat.view.menu.MenuView.ItemView
    public void initialize(@NonNull MenuItemImpl menuItemImpl, int i) {
        super.initialize(menuItemImpl, i);
        TooltipCompat.setTooltipText(this, "");
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.h0.setPointMode(0);
        this.h0.setPointText("");
        this.h0.setVisibility(4);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        z();
        y();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int measuredWidth = this.l0.getMeasuredWidth();
        int rootViewHeight = getRootViewHeight();
        if (this.l0.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.l0.getLayoutParams();
            this.v0 = marginLayoutParams;
            marginLayoutParams.height = rootViewHeight;
            this.l0.setLayoutParams(marginLayoutParams);
            ViewGroup.MarginLayoutParams marginLayoutParams2 = this.v0;
            rootViewHeight += marginLayoutParams2.topMargin + marginLayoutParams2.bottomMargin;
            measuredWidth += marginLayoutParams2.leftMargin + marginLayoutParams2.rightMargin;
        }
        setMeasuredDimension(measuredWidth, rootViewHeight);
    }

    @Override // com.coui.appcompat.material.navigation.NavigationBarItemView, android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        RectF rectF = this.e0;
        ViewGroup.MarginLayoutParams marginLayoutParams = this.v0;
        rectF.set(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, i - marginLayoutParams.rightMargin, i2 - marginLayoutParams.bottomMargin);
    }

    @Override // android.view.View
    public boolean performLongClick() {
        return false;
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        yg2 yg2Var = this.g0;
        if (yg2Var == null) {
            super.setBackground(drawable);
        } else if (drawable == null) {
            yg2Var.i(new ColorDrawable(0));
        } else {
            yg2Var.i(drawable);
        }
    }

    public void setTextSize(int i) {
        this.f0 = i;
        this.W.setTextSize(0, i);
        this.d0.setTextSize(0, this.f0);
    }
}
