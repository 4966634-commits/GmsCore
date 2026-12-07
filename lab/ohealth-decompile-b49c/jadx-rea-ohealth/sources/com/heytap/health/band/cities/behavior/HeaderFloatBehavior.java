package com.heytap.health.band.cities.behavior;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.heytap.health.band.R$dimen;
import com.heytap.health.band.R$id;
import java.lang.ref.WeakReference;

/* loaded from: classes8.dex */
public class HeaderFloatBehavior extends CoordinatorLayout.Behavior<View> {
    public float i;
    public float j;
    public float k;
    public float l;
    public TextView m;
    public WeakReference<View> n;
    public float o;

    public HeaderFloatBehavior(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        super(context, attributeSet);
        a(context);
    }

    public final void a(Context context) throws Resources.NotFoundException {
        Resources resources = context.getResources();
        float dimension = resources.getDimension(R$dimen.band_search_hear_h);
        this.k = resources.getDimension(R$dimen.band_tv_14sp);
        this.j = resources.getDimension(R$dimen.band_dimen_24);
        this.i = resources.getDimension(R$dimen.band_dp10);
        this.o = resources.getDimension(R$dimen.band_dp1);
        float f = this.k;
        if (dimension != f) {
            this.l = 1.0f / (dimension - f);
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean layoutDependsOn(CoordinatorLayout coordinatorLayout, View view, View view2) {
        if (view2 == null || view2.getId() != R$id.img_searchBg) {
            return false;
        }
        this.n = new WeakReference<>(view2);
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean onDependentViewChanged(CoordinatorLayout coordinatorLayout, View view, View view2) {
        float fAbs = this.j;
        float f = this.i;
        float f2 = this.o;
        float height = (view2.getHeight() + view2.getTranslationY()) - f;
        if (height <= f2) {
            fAbs *= 1.0f - Math.abs(view2.getTranslationY() / view2.getHeight());
        } else {
            f2 = height;
        }
        if (this.m == null) {
            this.m = (TextView) view.findViewById(R$id.tv_search);
        }
        float f3 = this.k;
        if (f2 > f3) {
            this.m.setAlpha((f2 - f3) * this.l);
        } else {
            this.m.setAlpha(0.0f);
        }
        CoordinatorLayout.LayoutParams layoutParams = (CoordinatorLayout.LayoutParams) view.getLayoutParams();
        int i = (int) fAbs;
        layoutParams.setMargins(i, 0, i, (int) (f * 2.0f));
        ((ViewGroup.MarginLayoutParams) layoutParams).height = (int) f2;
        view.setLayoutParams(layoutParams);
        return true;
    }
}
