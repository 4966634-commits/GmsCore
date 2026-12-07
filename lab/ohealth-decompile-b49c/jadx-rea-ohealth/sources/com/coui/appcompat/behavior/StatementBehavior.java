package com.coui.appcompat.behavior;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.support.preference.R$dimen;
import com.support.preference.R$id;

/* loaded from: classes9.dex */
public class StatementBehavior extends CoordinatorLayout.Behavior {
    public Resources A;
    public int i;
    public View j;
    public View k;
    public View l;
    public int m;
    public int n;
    public int o;
    public int[] p;
    public ViewGroup.LayoutParams q;
    public int r;
    public int s;
    public int t;
    public int u;
    public int v;
    public int w;
    public int x;
    public float y;
    public float z;

    public class a implements View.OnScrollChangeListener {
        public a() {
        }

        @Override // android.view.View.OnScrollChangeListener
        public void onScrollChange(View view, int i, int i2, int i3, int i4) {
            StatementBehavior.this.c();
        }
    }

    public StatementBehavior() {
        this.p = new int[2];
    }

    private void b(Context context) {
        Resources resources = context.getResources();
        this.A = resources;
        this.r = resources.getDimensionPixelOffset(R$dimen.preference_divider_margin_horizontal) * 2;
        this.u = this.A.getDimensionPixelOffset(R$dimen.preference_line_alpha_range_change_offset);
        this.x = this.A.getDimensionPixelOffset(R$dimen.preference_divider_width_change_offset);
    }

    public final void c() {
        this.l = null;
        View view = this.k;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            if (viewGroup.getChildCount() > 0) {
                int i = 0;
                while (true) {
                    if (i >= viewGroup.getChildCount()) {
                        break;
                    }
                    if (viewGroup.getChildAt(i).getVisibility() == 0) {
                        this.l = viewGroup.getChildAt(i);
                        break;
                    }
                    i++;
                }
            }
        }
        if (this.l == null) {
            this.l = this.k;
        }
        this.l.getLocationOnScreen(this.p);
        int i2 = this.p[1];
        this.m = i2;
        this.n = 0;
        if (i2 < this.t) {
            this.n = this.u;
        } else {
            int i3 = this.s;
            if (i2 > i3) {
                this.n = 0;
            } else {
                this.n = i3 - i2;
            }
        }
        this.o = this.n;
        if (this.y <= 1.0f) {
            float fAbs = Math.abs(r0) / this.u;
            this.y = fAbs;
            this.j.setAlpha(fAbs);
        }
        int i4 = this.m;
        if (i4 < this.v) {
            this.n = this.x;
        } else {
            int i5 = this.w;
            if (i4 > i5) {
                this.n = 0;
            } else {
                this.n = i5 - i4;
            }
        }
        this.o = this.n;
        float fAbs2 = Math.abs(r0) / this.x;
        this.z = fAbs2;
        ViewGroup.LayoutParams layoutParams = this.q;
        layoutParams.width = (int) (this.i - (this.r * (1.0f - fAbs2)));
        this.j.setLayoutParams(layoutParams);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean onStartNestedScroll(@NonNull CoordinatorLayout coordinatorLayout, @NonNull View view, @NonNull View view2, @NonNull View view3, int i, int i2) {
        if (this.s <= 0) {
            view.getLocationOnScreen(this.p);
            this.s = this.p[1];
            this.k = view3;
            View viewFindViewById = view.findViewById(R$id.divider_line);
            this.j = viewFindViewById;
            this.i = viewFindViewById.getWidth();
            this.q = this.j.getLayoutParams();
            int i3 = this.s;
            this.t = i3 - this.u;
            int dimensionPixelOffset = i3 - this.A.getDimensionPixelOffset(R$dimen.preference_divider_width_start_count_offset);
            this.w = dimensionPixelOffset;
            this.v = dimensionPixelOffset - this.x;
        }
        view3.setOnScrollChangeListener(new a());
        return false;
    }

    public StatementBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.p = new int[2];
        b(context);
    }
}
