package com.heytap.sporthealth.blib.weiget.behavior;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout;
import fitness.support.v7.widget.JToolbar;

@Keep
/* loaded from: classes10.dex */
public class TopOffsetBehavior extends CoordinatorLayout.Behavior<View> {
    public TopOffsetBehavior() {
    }

    private void offsetChildAsNeeded(@NonNull View view, @NonNull View view2) {
        ((CoordinatorLayout.LayoutParams) view2.getLayoutParams()).getBehavior();
        if (TypedValues.CycleType.S_WAVE_OFFSET.equals(view2.getTag())) {
            view.setPadding(view.getPaddingLeft(), view2.getBottom() - view.getTop(), view.getPaddingRight(), view.getPaddingBottom());
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean layoutDependsOn(@NonNull CoordinatorLayout coordinatorLayout, @NonNull View view, @NonNull View view2) {
        return (view2 instanceof JToolbar) || (view2 instanceof AppBarLayout);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean onDependentViewChanged(@NonNull CoordinatorLayout coordinatorLayout, @NonNull View view, @NonNull View view2) {
        offsetChildAsNeeded(view, view2);
        return super.onDependentViewChanged(coordinatorLayout, view, view2);
    }

    public TopOffsetBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
