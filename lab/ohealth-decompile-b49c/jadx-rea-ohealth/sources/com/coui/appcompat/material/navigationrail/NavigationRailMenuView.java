package com.coui.appcompat.material.navigationrail;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Px;
import androidx.annotation.RestrictTo;
import com.coui.appcompat.material.navigation.NavigationBarItemView;
import com.coui.appcompat.material.navigation.NavigationBarMenuView;
import com.oplus.aiunit.vision.wpc;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: classes9.dex */
public class NavigationRailMenuView extends NavigationBarMenuView {

    @Px
    public int R;
    public final FrameLayout.LayoutParams W;

    public NavigationRailMenuView(@NonNull Context context) {
        super(context);
        this.R = -1;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        this.W = layoutParams;
        layoutParams.gravity = 49;
        layoutParams.width = -2;
        setLayoutParams(layoutParams);
        setItemActiveIndicatorResizeable(true);
    }

    @Override // com.coui.appcompat.material.navigation.NavigationBarMenuView
    @NonNull
    public NavigationBarItemView f(@NonNull Context context) {
        return new wpc(context);
    }

    @Px
    public int getItemMinimumHeight() {
        return this.R;
    }

    public int getMenuGravity() {
        return this.W.gravity;
    }

    public boolean o() {
        return (this.W.gravity & 112) == 48;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int childCount = getChildCount();
        int i5 = i3 - i;
        int i6 = 0;
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt = getChildAt(i7);
            if (childAt.getVisibility() != 8) {
                int measuredHeight = childAt.getMeasuredHeight() + i6;
                childAt.layout(0, i6, i5, measuredHeight);
                i6 = measuredHeight;
            }
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i2);
        int size2 = getMenu().getVisibleItems().size();
        setMeasuredDimension(View.resolveSizeAndState(View.MeasureSpec.getSize(i), i, 0), View.resolveSizeAndState((size2 <= 1 || !h(getLabelVisibilityMode(), size2)) ? r(i, size, size2, null) : s(i, size, size2), i2, 0));
    }

    public final int p(int i, int i2, int i3) {
        int iMax = i2 / Math.max(1, i3);
        int size = this.R;
        if (size == -1) {
            size = View.MeasureSpec.getSize(i);
        }
        return View.MeasureSpec.makeMeasureSpec(Math.min(size, iMax), 0);
    }

    public final int q(View view, int i, int i2) {
        if (view.getVisibility() == 8) {
            return 0;
        }
        view.measure(i, i2);
        return view.getMeasuredHeight();
    }

    public final int r(int i, int i2, int i3, View view) {
        p(i, i2, i3);
        int iP = view == null ? p(i, i2, i3) : View.MeasureSpec.makeMeasureSpec(view.getMeasuredHeight(), 0);
        int childCount = getChildCount();
        int iQ = 0;
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = getChildAt(i4);
            if (childAt != view) {
                iQ += q(childAt, i, iP);
            }
        }
        return iQ;
    }

    public final int s(int i, int i2, int i3) {
        int iQ;
        View childAt = getChildAt(getSelectedItemPosition());
        if (childAt != null) {
            iQ = q(childAt, i, p(i, i2, i3));
            i2 -= iQ;
            i3--;
        } else {
            iQ = 0;
        }
        return iQ + r(i, i2, i3, childAt);
    }

    public void setItemMinimumHeight(@Px int i) {
        if (this.R != i) {
            this.R = i;
            requestLayout();
        }
    }

    public void setMenuGravity(int i) {
        FrameLayout.LayoutParams layoutParams = this.W;
        if (layoutParams.gravity != i) {
            layoutParams.gravity = i;
            setLayoutParams(layoutParams);
        }
    }
}
