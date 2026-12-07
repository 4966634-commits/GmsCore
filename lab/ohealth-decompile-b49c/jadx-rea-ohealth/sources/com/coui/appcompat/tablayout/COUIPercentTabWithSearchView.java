package com.coui.appcompat.tablayout;

import android.content.Context;
import android.content.res.Configuration;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import com.coui.appcompat.grid.COUIResponsiveUtils;
import com.coui.appcompat.searchview.COUISearchBar;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.coui.component.responsiveui.ResponsiveUIModel;
import com.coui.component.responsiveui.layoutgrid.MarginType;
import com.oplus.aiunit.vision.uxn;
import com.support.tablayout.R$dimen;

/* loaded from: classes9.dex */
public class COUIPercentTabWithSearchView extends FrameLayout {
    public int i;
    public ResponsiveUIModel j;
    public int k;
    public final int[] l;
    public final int[] m;

    public COUIPercentTabWithSearchView(@NonNull Context context) {
        this(context, null);
    }

    public final void a(Context context) {
        b();
        this.j = new ResponsiveUIModel(context, 0, 0);
    }

    public final void b() {
        if (getContext() != null) {
            this.i = getContext().getResources().getDimensionPixelSize(R$dimen.coui_tab_search_horizontal_padding);
        }
    }

    public final void c(@Nullable View view, @Nullable View view2) {
        int iCalculateWidth;
        int iGutter;
        int iCalculateWidth2;
        int iGutter2;
        int height;
        boolean z = ViewCompat.getLayoutDirection(this) == 1;
        if (COUIResponsiveUtils.isSmallScreen(getContext(), getMeasuredWidth())) {
            if (view != null) {
                height = view.getHeight();
                view.layout(0, 0, view.getWidth(), height);
            } else {
                height = 0;
            }
            if (view2 != null) {
                view2.layout(0, height, view2.getWidth(), view2.getHeight() + height);
                return;
            }
            return;
        }
        if (z) {
            if (view2 != null) {
                if (COUIResponsiveUtils.isMediumScreen(getContext(), getMeasuredWidth(), uxn.j(getContext()))) {
                    view2.layout(getMeasuredWidth() - view2.getWidth(), (getMeasuredHeight() - view2.getHeight()) / 2, getMeasuredWidth(), view2.getHeight() + ((getMeasuredHeight() - view2.getHeight()) / 2));
                } else {
                    view2.layout((getMeasuredWidth() - view2.getWidth()) - this.i, (getMeasuredHeight() - view2.getHeight()) / 2, getMeasuredWidth() - this.i, view2.getHeight() + ((getMeasuredHeight() - view2.getHeight()) / 2));
                }
            }
            if (COUIResponsiveUtils.isMediumScreen(getContext(), getMeasuredWidth(), uxn.j(getContext()))) {
                iCalculateWidth2 = ((int) COUIResponsiveUtils.calculateWidth(getMeasuredWidth(), 4, 0, 0, getContext())) + this.j.margin();
                iGutter2 = this.j.gutter();
            } else {
                iCalculateWidth2 = ((int) COUIResponsiveUtils.calculateWidth(getMeasuredWidth(), 8, 0, 0, getContext())) + this.j.margin();
                iGutter2 = this.j.gutter();
            }
            int measuredWidth = getMeasuredWidth() - (iCalculateWidth2 + iGutter2);
            if (view != null) {
                view.layout(measuredWidth - view.getWidth(), 0, measuredWidth, view.getHeight());
                return;
            }
            return;
        }
        if (view2 != null) {
            if (COUIResponsiveUtils.isMediumScreen(getContext(), getMeasuredWidth(), uxn.j(getContext()))) {
                view2.layout(0, (getMeasuredHeight() - view2.getHeight()) / 2, view2.getWidth(), view2.getHeight() + ((getMeasuredHeight() - view2.getHeight()) / 2));
            } else {
                view2.layout(this.i, (getMeasuredHeight() - view2.getHeight()) / 2, view2.getWidth() + this.i, view2.getHeight() + ((getMeasuredHeight() - view2.getHeight()) / 2));
            }
        }
        if (COUIResponsiveUtils.isMediumScreen(getContext(), getMeasuredWidth(), uxn.j(getContext()))) {
            iCalculateWidth = ((int) COUIResponsiveUtils.calculateWidth(getMeasuredWidth(), 4, 0, 0, getContext())) + this.j.margin();
            iGutter = this.j.gutter();
        } else {
            iCalculateWidth = ((int) COUIResponsiveUtils.calculateWidth(getMeasuredWidth(), 8, 0, 0, getContext())) + this.j.margin();
            iGutter = this.j.gutter();
        }
        int i = iCalculateWidth + iGutter;
        if (view != null) {
            view.layout(i, 0, view.getWidth() + i, view.getHeight());
        }
    }

    public final void d(@Nullable View view, @Nullable View view2) {
        int iCalculateWidth;
        int iGutter;
        int iCalculateWidth2;
        int iGutter2;
        int height;
        boolean z = ViewCompat.getLayoutDirection(this) == 1;
        if (COUIResponsiveUtils.isSmallScreen(getContext(), getMeasuredWidth())) {
            if (view != null) {
                height = view.getHeight();
                if (z) {
                    view.layout(0, 0, view.getWidth(), height);
                } else {
                    view.layout(this.j.margin(), 0, this.j.margin() + view.getWidth(), height);
                }
            } else {
                height = 0;
            }
            if (view2 != null) {
                view2.layout(0, height, view2.getWidth(), view2.getHeight() + height);
                return;
            }
            return;
        }
        if (z) {
            if (view2 != null) {
                if (COUIResponsiveUtils.isMediumScreen(getContext(), getMeasuredWidth(), uxn.j(getContext()))) {
                    view2.layout(getMeasuredWidth() - view2.getWidth(), (getMeasuredHeight() - view2.getHeight()) / 2, getMeasuredWidth(), view2.getHeight() + ((getMeasuredHeight() - view2.getHeight()) / 2));
                } else {
                    view2.layout((getMeasuredWidth() - view2.getWidth()) - this.i, (getMeasuredHeight() - view2.getHeight()) / 2, getMeasuredWidth() - this.i, view2.getHeight() + ((getMeasuredHeight() - view2.getHeight()) / 2));
                }
            }
            if (COUIResponsiveUtils.isMediumScreen(getContext(), getMeasuredWidth(), uxn.j(getContext()))) {
                iCalculateWidth2 = ((int) COUIResponsiveUtils.calculateWidth(getMeasuredWidth(), 4, 0, 0, getContext())) + this.j.margin();
                iGutter2 = this.j.gutter();
            } else {
                iCalculateWidth2 = ((int) COUIResponsiveUtils.calculateWidth(getMeasuredWidth(), 8, 0, 0, getContext())) + this.j.margin();
                iGutter2 = this.j.gutter();
            }
            int measuredWidth = getMeasuredWidth() - (iCalculateWidth2 + iGutter2);
            if (view != null) {
                view.layout(measuredWidth - view.getWidth(), 0, measuredWidth, view.getHeight());
                return;
            }
            return;
        }
        if (view2 != null) {
            if (COUIResponsiveUtils.isMediumScreen(getContext(), getMeasuredWidth(), uxn.j(getContext()))) {
                view2.layout(0, (getMeasuredHeight() - view2.getHeight()) / 2, view2.getWidth(), view2.getHeight() + ((getMeasuredHeight() - view2.getHeight()) / 2));
            } else {
                view2.layout(this.i, (getMeasuredHeight() - view2.getHeight()) / 2, view2.getWidth() + this.i, view2.getHeight() + ((getMeasuredHeight() - view2.getHeight()) / 2));
            }
        }
        if (COUIResponsiveUtils.isMediumScreen(getContext(), getMeasuredWidth(), uxn.j(getContext()))) {
            iCalculateWidth = ((int) COUIResponsiveUtils.calculateWidth(getMeasuredWidth(), 4, 0, 0, getContext())) + this.j.margin();
            iGutter = this.j.gutter();
        } else {
            iCalculateWidth = ((int) COUIResponsiveUtils.calculateWidth(getMeasuredWidth(), 8, 0, 0, getContext())) + this.j.margin();
            iGutter = this.j.gutter();
        }
        int i = iCalculateWidth + iGutter;
        if (view != null) {
            view.layout(i, 0, view.getWidth() + i, view.getHeight());
        }
    }

    public final void e(int i, int i2, View view) {
        int measuredWidth = COUIResponsiveUtils.isSmallScreen(getContext(), getMeasuredWidth()) ? getMeasuredWidth() : ((int) COUIResponsiveUtils.calculateWidth(getMeasuredWidth(), 4, 0, 0, getContext())) + this.j.margin();
        int[] iArr = this.l;
        int i3 = this.k;
        view.setPaddingRelative(iArr[i3], 0, this.m[i3], 0);
        measureChild(view, ViewGroup.getChildMeasureSpec(i, 0, Math.min(getMeasuredWidth(), measuredWidth)), ViewGroup.getChildMeasureSpec(i2, 0, getMeasuredHeight()));
    }

    public final void f(int i, int i2, View view) {
        int iCalculateWidth;
        if (COUIResponsiveUtils.isSmallScreen(getContext(), getMeasuredWidth())) {
            iCalculateWidth = (int) COUIResponsiveUtils.calculateWidth(getMeasuredWidth(), 4, 1, 0, getContext());
        } else {
            iCalculateWidth = (COUIResponsiveUtils.isMediumScreen(getContext(), getMeasuredWidth(), uxn.j(getContext())) ? (int) COUIResponsiveUtils.calculateWidth(getMeasuredWidth(), 4, 0, 0, getContext()) : COUIResponsiveUtils.isLargeScreen(getContext(), getMeasuredWidth(), uxn.j(getContext())) ? ((int) COUIResponsiveUtils.calculateWidth(getMeasuredWidth(), 8, 0, 0, getContext())) - this.i : 0) + this.j.margin();
        }
        measureChild(view, ViewGroup.getChildMeasureSpec(i, 0, Math.min(getMeasuredWidth(), iCalculateWidth)), ViewGroup.getChildMeasureSpec(i2, 0, getMeasuredHeight()));
    }

    public final void g(int i, int i2, View view) {
        int iCalculateWidth;
        if (COUIResponsiveUtils.isSmallScreen(getContext(), getMeasuredWidth())) {
            iCalculateWidth = ((int) COUIResponsiveUtils.calculateWidth(getMeasuredWidth(), 4, 0, 0, getContext())) + this.j.margin();
        } else {
            iCalculateWidth = (int) COUIResponsiveUtils.calculateWidth(getMeasuredWidth(), 4, 0, 0, getContext());
            if (COUIResponsiveUtils.isLargeScreen(getContext(), getMeasuredWidth(), uxn.j(getContext()))) {
                iCalculateWidth -= this.i;
            }
        }
        measureChild(view, ViewGroup.getChildMeasureSpec(i, 0, Math.min(getMeasuredWidth(), iCalculateWidth + this.j.margin())), ViewGroup.getChildMeasureSpec(i2, 0, getMeasuredHeight()));
    }

    public final void h() {
        int measuredWidth = getMeasuredWidth();
        this.j.rebuild(measuredWidth, getMeasuredHeight()).chooseMargin(MarginType.MARGIN_SMALL);
        if (COUIResponsiveUtils.isSmallScreen(getContext(), measuredWidth)) {
            this.k = 0;
        } else if (COUIResponsiveUtils.isMediumScreen(getContext(), measuredWidth, uxn.j(getContext()))) {
            this.k = 1;
        } else if (COUIResponsiveUtils.isLargeScreen(getContext(), measuredWidth, uxn.j(getContext()))) {
            this.k = 2;
        }
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.j.onConfigurationChanged(configuration);
        this.j.chooseMargin(MarginType.MARGIN_SMALL);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int childCount = getChildCount();
        View view = null;
        View view2 = null;
        View view3 = null;
        for (int i5 = 0; i5 < childCount && i5 < 2; i5++) {
            View childAt = getChildAt(i5);
            if (childAt instanceof COUIToolbar) {
                view = childAt;
            } else if (childAt instanceof COUITabLayout) {
                view3 = childAt;
            } else if (childAt instanceof COUISearchBar) {
                view2 = childAt;
            }
        }
        if (view2 == null) {
            d(view, view3);
        } else {
            c(view2, view3);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        h();
        int childCount = getChildCount();
        int measuredHeight = 0;
        boolean z = false;
        int measuredHeight2 = 0;
        int measuredHeight3 = 0;
        for (int i3 = 0; i3 < childCount && i3 < 2; i3++) {
            View childAt = getChildAt(i3);
            if (childAt instanceof COUIToolbar) {
                g(i, i2, childAt);
                measuredHeight2 = childAt.getMeasuredHeight();
            } else if (childAt instanceof COUITabLayout) {
                f(i, i2, childAt);
                measuredHeight = childAt.getMeasuredHeight();
            } else if (childAt instanceof COUISearchBar) {
                ((COUISearchBar) childAt).setUseResponsivePadding(false);
                e(i, i2, childAt);
                measuredHeight3 = childAt.getMeasuredHeight();
                z = true;
            }
        }
        if (COUIResponsiveUtils.isSmallScreen(getContext(), getMeasuredWidth())) {
            int iResolveSizeAndState = View.resolveSizeAndState(View.MeasureSpec.getSize(i), i, 0);
            if (z) {
                measuredHeight2 = measuredHeight3;
            }
            setMeasuredDimension(iResolveSizeAndState, measuredHeight2 + measuredHeight);
            return;
        }
        int iResolveSizeAndState2 = View.resolveSizeAndState(View.MeasureSpec.getSize(i), i, 0);
        if (z) {
            measuredHeight2 = measuredHeight3;
        }
        setMeasuredDimension(iResolveSizeAndState2, Math.max(measuredHeight, measuredHeight2));
    }

    public COUIPercentTabWithSearchView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public COUIPercentTabWithSearchView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.k = 0;
        this.l = new int[]{getContext().getResources().getDimensionPixelOffset(R$dimen.coui_tab_search_bar_padding_start_compat), getContext().getResources().getDimensionPixelOffset(R$dimen.coui_tab_search_bar_padding_start_medium), getContext().getResources().getDimensionPixelOffset(R$dimen.coui_tab_search_bar_padding_start_expanded)};
        this.m = new int[]{getContext().getResources().getDimensionPixelOffset(R$dimen.coui_tab_search_bar_padding_end_compat), getContext().getResources().getDimensionPixelOffset(R$dimen.coui_tab_search_bar_padding_end_medium), getContext().getResources().getDimensionPixelOffset(R$dimen.coui_tab_search_bar_padding_end_expanded)};
        a(context);
    }
}
