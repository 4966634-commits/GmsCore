package com.coui.appcompat.navigationrail;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.appcompat.view.menu.MenuItemImpl;
import com.coui.appcompat.material.navigation.NavigationBarItemView;
import com.coui.appcompat.material.navigationrail.NavigationRailMenuView;
import com.support.sidenavigationbar.R$dimen;
import java.util.ArrayList;
import org.jetbrains.annotations.NotNull;

@SuppressLint({"RestrictedApi"})
/* loaded from: classes9.dex */
public class COUINavigationRailMenuView extends NavigationRailMenuView {
    public final float d0;

    public class a implements View.OnLongClickListener {
        public a() {
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            return true;
        }
    }

    public COUINavigationRailMenuView(@NonNull @NotNull Context context) {
        super(context);
        this.d0 = getResources().getDimension(R$dimen.coui_navigation_rail_root_view_divider_height);
    }

    private int getAllItemHeight() {
        int childCount = getChildCount();
        int rootViewHeight = 0;
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof COUINavigationRailItemView) {
                rootViewHeight += ((COUINavigationRailItemView) childAt).getRootViewHeight();
            }
        }
        return rootViewHeight;
    }

    private int getDividerHeight() {
        if (((ViewGroup) getParent()) instanceof COUINavigationRailView) {
            return (int) Math.max(((r0.getMeasuredHeight() * 0.4f) - getAllItemHeight()) / (getRealChildCount() + 1), this.d0);
        }
        return 0;
    }

    private int getRealChildCount() {
        int childCount = getChildCount();
        int i = 0;
        for (int i2 = 0; i2 < childCount; i2++) {
            if (getChildAt(i2).getVisibility() != 8) {
                i++;
            }
        }
        return i;
    }

    @Override // android.view.ViewGroup
    public void addView(View view) {
        super.addView(view);
        view.setOnLongClickListener(new a());
    }

    @Override // com.coui.appcompat.material.navigationrail.NavigationRailMenuView, com.coui.appcompat.material.navigation.NavigationBarMenuView
    @NonNull
    @NotNull
    public NavigationBarItemView f(@NonNull @NotNull Context context) {
        return new COUINavigationRailItemView(context);
    }

    public ArrayList<MenuItemImpl> getVisibleItems() {
        return getMenu().getVisibleItems();
    }

    @Override // com.coui.appcompat.material.navigationrail.NavigationRailMenuView, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int dividerHeight = getDividerHeight();
        int childCount = getChildCount();
        int i5 = 0;
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            if (childAt.getVisibility() != 8) {
                int i7 = i5 + dividerHeight;
                int measuredHeight = childAt.getMeasuredHeight() + i7;
                childAt.layout(0, i7, childAt.getMeasuredWidth(), measuredHeight);
                i5 = measuredHeight;
            }
        }
    }

    @Override // com.coui.appcompat.material.navigationrail.NavigationRailMenuView, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        setMeasuredDimension(View.resolveSizeAndState(getMeasuredWidthAndState(), i, 0), View.resolveSizeAndState(getMeasuredHeightAndState() + ((getRealChildCount() + 1) * getDividerHeight()), i2, 0));
    }
}
