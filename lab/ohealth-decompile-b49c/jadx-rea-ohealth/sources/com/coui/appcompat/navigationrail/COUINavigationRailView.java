package com.coui.appcompat.navigationrail;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.DisplayCutout;
import android.view.View;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.TintTypedArray;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;
import com.coui.appcompat.material.navigationrail.NavigationRailMenuView;
import com.coui.appcompat.material.navigationrail.NavigationRailView;
import com.google.android.material.R;
import com.oplus.aiunit.vision.cc2;
import com.oplus.aiunit.vision.sd2;
import com.oplus.aiunit.vision.zb2;
import com.support.appcompat.R$attr;
import com.support.sidenavigationbar.R$dimen;
import com.support.sidenavigationbar.R$drawable;
import com.support.sidenavigationbar.R$style;
import com.support.sidenavigationbar.R$styleable;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes9.dex */
public class COUINavigationRailView extends NavigationRailView {
    public final Rect s;
    public View t;
    public COUINavigationRailMenuView u;
    public int v;

    public COUINavigationRailView(@NonNull Context context) {
        this(context, null);
    }

    private boolean n() {
        return ViewCompat.getLayoutDirection(this) == 1;
    }

    @Override // com.coui.appcompat.material.navigation.NavigationBarView
    public void f(int i) {
        if (getMenu().size() > 0) {
            getMenu().clear();
        }
        super.f(i);
    }

    public COUINavigationRailMenuView getCOUINavigationMenuView() {
        return this.u;
    }

    public View getDividerView() {
        return this.t;
    }

    @Override // android.view.View
    public int getSuggestedMinimumWidth() {
        int suggestedMinimumWidth = super.getSuggestedMinimumWidth();
        Rect rect = this.s;
        return suggestedMinimumWidth + rect.left + rect.right;
    }

    @Override // com.coui.appcompat.material.navigationrail.NavigationRailView, com.coui.appcompat.material.navigation.NavigationBarView
    @NonNull
    @NotNull
    /* renamed from: i */
    public NavigationRailMenuView e(@NonNull Context context) {
        return new COUINavigationRailMenuView(context);
    }

    public final void m(Context context) {
        View view = new View(context);
        this.t = view;
        cc2.c(view, false);
        this.t.setBackgroundColor(zb2.a(context, R$attr.couiColorDivider));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(getResources().getDimensionPixelSize(R$dimen.coui_side_navigation_shadow_height), -1);
        layoutParams.gravity = GravityCompat.END;
        this.t.setLayoutParams(layoutParams);
        addView(this.t);
    }

    public final void o(WindowInsets windowInsets) {
        String str;
        DisplayCutout displayCutout = windowInsets.getDisplayCutout();
        if (displayCutout == null || getFitsSystemWindows()) {
            if (displayCutout == null) {
                str = "Display cutout is null ";
            } else {
                str = "FitSystemWindows=" + getFitsSystemWindows();
            }
            sd2.a("COUINavigationRailView", str);
            return;
        }
        if (n() && !displayCutout.getBoundingRectRight().isEmpty()) {
            this.s.set(0, 0, displayCutout.getBoundingRectRight().width() - this.v, 0);
        } else if (n() || displayCutout.getBoundingRectLeft().isEmpty()) {
            this.s.setEmpty();
        } else {
            this.s.set(displayCutout.getBoundingRectLeft().right - this.v, 0, 0, 0);
        }
        sd2.a("COUINavigationRailView", "extraCutoutInsets = " + this.s);
    }

    @Override // android.view.View
    public WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        o(windowInsets);
        return super.onApplyWindowInsets(windowInsets);
    }

    @Override // com.coui.appcompat.material.navigationrail.NavigationRailView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int measuredHeight = getMeasuredHeight();
        int measuredHeight2 = this.u.getMeasuredHeight();
        int i5 = (measuredHeight / 2) - (measuredHeight2 / 2);
        COUINavigationRailMenuView cOUINavigationRailMenuView = this.u;
        cOUINavigationRailMenuView.layout(this.s.left, i5, cOUINavigationRailMenuView.getMeasuredWidth() + this.s.left, measuredHeight2 + i5);
    }

    public COUINavigationRailView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.navigationRailStyle);
    }

    public COUINavigationRailView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, R$style.Widget_COUI_COUINavigationRailView);
    }

    @SuppressLint({"RestrictedApi"})
    public COUINavigationRailView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.s = new Rect();
        TintTypedArray tintTypedArrayObtainStyledAttributes = TintTypedArray.obtainStyledAttributes(context, attributeSet, R$styleable.COUINavigationRailView, i, i2);
        this.u = (COUINavigationRailMenuView) getMenuView();
        if (tintTypedArrayObtainStyledAttributes.getInt(R$styleable.COUINavigationRailView_navigationRailType, 0) == 0) {
            setBackgroundResource(R$drawable.coui_bottom_tool_side_navigation_item_bg);
        }
        this.v = context.getResources().getDimensionPixelSize(R$dimen.coui_navigation_rail_display_cutout_overlap);
        setElevation(0.0f);
        tintTypedArrayObtainStyledAttributes.recycle();
        m(context);
    }
}
