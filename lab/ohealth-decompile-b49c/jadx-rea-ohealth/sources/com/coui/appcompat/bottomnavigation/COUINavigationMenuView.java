package com.coui.appcompat.bottomnavigation;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.appcompat.view.menu.MenuItemImpl;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.coui.appcompat.material.bottomnavigation.BottomNavigationMenuView;
import com.coui.appcompat.material.navigation.NavigationBarItemView;
import com.support.bottomnavigation.R$dimen;
import java.util.ArrayList;
import org.jetbrains.annotations.NotNull;

@SuppressLint({"RestrictedApi"})
/* loaded from: classes9.dex */
public class COUINavigationMenuView extends BottomNavigationMenuView {
    public int h0;
    public int i0;
    public COUINavigationItemView j0;
    public int k0;
    public int l0;
    public int[] m0;
    public int n0;
    public int o0;

    public COUINavigationMenuView(@NonNull @NotNull Context context) {
        super(context);
        this.k0 = -1;
        this.h0 = getResources().getDimensionPixelSize(R$dimen.coui_tool_navigation_edge_item_padding);
        setClipChildren(false);
        setClipToPadding(false);
        this.m0 = new int[10];
    }

    @Override // android.view.ViewGroup
    public void addView(View view) {
        super.addView(view);
    }

    @Override // com.coui.appcompat.material.bottomnavigation.BottomNavigationMenuView, com.coui.appcompat.material.navigation.NavigationBarMenuView
    @NonNull
    @NotNull
    public NavigationBarItemView f(@NonNull @NotNull Context context) {
        COUINavigationItemView cOUINavigationItemView = new COUINavigationItemView(context);
        this.j0 = cOUINavigationItemView;
        cOUINavigationItemView.setLongClickable(isLongClickable());
        return this.j0;
    }

    public COUINavigationItemView getCOUINavigationItemView() {
        return this.j0;
    }

    public int getEnlargeId() {
        int i = this.k0;
        return i == -1 ? i : getMenu().getVisibleItems().get(this.k0).getItemId();
    }

    public ArrayList<MenuItemImpl> getVisibleItems() {
        return getMenu().getVisibleItems();
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        s();
    }

    @Override // com.coui.appcompat.material.navigation.NavigationBarMenuView, android.view.View
    public void onInitializeAccessibilityNodeInfo(@NonNull AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (this.o0 == 0) {
            AccessibilityNodeInfoCompat.wrap(accessibilityNodeInfo).setCollectionInfo(null);
        }
    }

    @Override // com.coui.appcompat.material.bottomnavigation.BottomNavigationMenuView, android.view.View
    public void onMeasure(int i, int i2) throws Resources.NotFoundException {
        int size = View.MeasureSpec.getSize(i) - (this.h0 * 2);
        int size2 = getMenu().getVisibleItems().size();
        int dimensionPixelSize = getResources().getDimensionPixelSize(R$dimen.coui_tool_navigation_item_height);
        this.i0 = dimensionPixelSize;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(dimensionPixelSize, 1073741824);
        int i3 = size / (size2 == 0 ? 1 : size2);
        int i4 = size - (i3 * size2);
        for (int i5 = 0; i5 < size2; i5++) {
            int[] iArr = this.m0;
            iArr[i5] = i3;
            if (i4 > 0) {
                iArr[i5] = i3 + 1;
                i4--;
            }
        }
        int measuredWidth = 0;
        int i6 = 0;
        for (int i7 = 0; i7 < getChildCount(); i7++) {
            View childAt = getChildAt(i7);
            if (childAt.getVisibility() != 8) {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(this.m0[i6], 1073741824), iMakeMeasureSpec);
                childAt.getLayoutParams().width = childAt.getMeasuredWidth();
                measuredWidth += childAt.getMeasuredWidth();
                i6++;
            }
        }
        setMeasuredDimension(View.resolveSizeAndState(measuredWidth, View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824), 0), View.resolveSizeAndState(this.i0, iMakeMeasureSpec, 0));
    }

    public MenuItemImpl p(int i) {
        return getMenu().getVisibleItems().get(i);
    }

    public void q() {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) getLayoutParams();
        layoutParams.gravity = 81;
        setLayoutParams(layoutParams);
    }

    public void r(boolean z, int i) {
        this.k0 = i;
        if (!z || i < 0) {
            return;
        }
        int i2 = 0;
        while (i2 < getMenu().getVisibleItems().size()) {
            NavigationBarItemView navigationBarItemViewG = g(getMenu().getVisibleItems().get(i2).getItemId());
            if (navigationBarItemViewG instanceof COUINavigationItemView) {
                ((COUINavigationItemView) navigationBarItemViewG).E(true, i2 == this.k0);
            }
            i2++;
        }
    }

    public final void s() {
        if (this.n0 == 1) {
            this.h0 = getResources().getDimensionPixelSize(R$dimen.coui_tool_navigation_edge_item_default_padding);
            this.i0 = getResources().getDimensionPixelSize(R$dimen.coui_tool_navigation_item_default_height);
        } else {
            this.h0 = getResources().getDimensionPixelSize(R$dimen.coui_tool_navigation_edge_item_padding);
            this.i0 = getResources().getDimensionPixelSize(R$dimen.coui_tool_navigation_item_height);
        }
    }

    public void setItemLayoutType(int i) {
        this.n0 = i;
        s();
        for (int i2 = 0; i2 < getMenu().size(); i2++) {
            NavigationBarItemView navigationBarItemViewG = g(getMenu().getItem(i2).getItemId());
            if (navigationBarItemViewG instanceof COUINavigationItemView) {
                ((COUINavigationItemView) navigationBarItemViewG).w(this.n0);
            }
        }
    }

    public void setItemNavigationType(int i) {
        if (this.o0 == i) {
            return;
        }
        this.o0 = i;
        if (getMenu() != null) {
            for (int i2 = 0; i2 < getMenu().size(); i2++) {
                NavigationBarItemView navigationBarItemViewG = g(getMenu().getItem(i2).getItemId());
                if (navigationBarItemViewG instanceof COUINavigationItemView) {
                    ((COUINavigationItemView) navigationBarItemViewG).setNavigationType(i);
                }
            }
        }
    }

    public void setShowPressShadow(boolean z) {
        for (int i = 0; i < getMenu().size(); i++) {
            NavigationBarItemView navigationBarItemViewG = g(getMenu().getItem(i).getItemId());
            if (navigationBarItemViewG instanceof COUINavigationItemView) {
                ((COUINavigationItemView) navigationBarItemViewG).setShowPressShadow(z);
            }
        }
    }

    public void setTextSize(int i) {
        this.l0 = i;
        if (getMenu() != null) {
            for (int i2 = 0; i2 < getMenu().size(); i2++) {
                NavigationBarItemView navigationBarItemViewG = g(getMenu().getItem(i2).getItemId());
                if (navigationBarItemViewG instanceof COUINavigationItemView) {
                    ((COUINavigationItemView) navigationBarItemViewG).setTextSize(this.l0);
                }
            }
        }
    }
}
