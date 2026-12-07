package com.heytap.sporthealth.blib.behavior;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import androidx.annotation.NonNull;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout;
import com.heytap.health.ui.R$dimen;
import com.heytap.health.ui.R$id;

/* loaded from: classes10.dex */
public class SecondToolbarBehavior extends CoordinatorLayout.Behavior<AppBarLayout> implements AbsListView.OnScrollListener {
    public View i;
    public int j;
    public int k;
    public int l;
    public Context m;
    public View n;
    public View o;
    public int p;
    public int q;
    public int r;
    public int[] s;
    public int t;
    public int u;
    public ViewGroup.LayoutParams v;
    public int w;

    public SecondToolbarBehavior() {
        this.s = new int[2];
    }

    private void b(Context context) {
        this.w = context.getResources().getDimensionPixelOffset(R$dimen.lib_ui_common_margin);
        this.l = context.getResources().getDimensionPixelOffset(R$dimen.lib_ui_standard_scroll_height);
        this.k = 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x002f, code lost:
    
        if (r3 != null) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0033, code lost:
    
        r11.o = r3;
        r3.getLocationOnScreen(r11.s);
        r0 = r11.s[1];
        r11.p = r0;
        r11.q = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0051, code lost:
    
        if (r11.i == null) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0055, code lost:
    
        if (r0 >= r11.u) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0057, code lost:
    
        r11.q = r11.l / 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x005e, code lost:
    
        r2 = r11.j;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0060, code lost:
    
        if (r0 <= r2) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0062, code lost:
    
        r11.q = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0065, code lost:
    
        r11.q = r2 - r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0068, code lost:
    
        r11.r = r11.q;
        r0 = java.lang.Math.abs(r0) / (r11.l / 2);
        com.oplus.aiunit.vision.f2b.o("SecondToolbarBehavior", "alpha: " + r0 + "; mLocationY: " + r11.p + ";mMinHeight: " + r11.k + "; mMaxHeight: " + r11.j + "; mStandardScroll: " + r11.l + "; mNewOffset: " + r11.q);
        r11.i.setAlpha(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00ba, code lost:
    
        if (r11.i == null) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00bc, code lost:
    
        r0 = r11.p;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00c0, code lost:
    
        if (r0 >= r11.k) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00c2, code lost:
    
        r11.q = r11.l / 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00c9, code lost:
    
        r2 = r11.j;
        r9 = r11.l;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00d1, code lost:
    
        if (r0 <= (r2 - (r9 / 2))) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00d3, code lost:
    
        r11.q = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00d6, code lost:
    
        r11.q = (r2 - (r9 / 2)) - r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00dc, code lost:
    
        r11.r = r11.q;
        r0 = java.lang.Math.abs(r0) / (r11.l / 2);
        com.oplus.aiunit.vision.f2b.o("SecondToolbarBehavior", "widthRange: " + r0 + "; mLocationY: " + r11.p + ";mMinHeight: " + r11.k + "; mMaxHeight: " + r11.j + "; mStandardScroll: " + r11.l + "; mNewOffset: " + r11.q);
        r1 = r11.v;
        r1.width = (int) (((float) r11.t) - (((float) (r11.w * 2)) * (1.0f - r0)));
        r11.i.setLayoutParams(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x013e, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:?, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void e() {
        View childAt;
        View view = this.n;
        if (!(view instanceof ViewGroup)) {
            return;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        if (viewGroup.getChildCount() >= 0) {
            int i = 0;
            while (true) {
                if (i >= viewGroup.getChildCount()) {
                    childAt = null;
                    break;
                }
                childAt = viewGroup.getChildAt(i);
                if (childAt.getVisibility() != 0) {
                    i++;
                } else if (!c(childAt)) {
                    return;
                }
            }
        }
    }

    public final boolean c(View view) {
        View view2 = this.o;
        return view2 == null || view2 == view;
    }

    public final /* synthetic */ void d(View view, int i, int i2, int i3, int i4) {
        e();
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScroll(AbsListView absListView, int i, int i2, int i3) {
        e();
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView absListView, int i) {
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean onStartNestedScroll(@NonNull CoordinatorLayout coordinatorLayout, @NonNull AppBarLayout appBarLayout, @NonNull View view, @NonNull View view2, int i, int i2) {
        if ((i & 2) == 0) {
            return false;
        }
        if (this.j <= 0) {
            this.m = coordinatorLayout.getContext();
            int measuredHeight = appBarLayout.getMeasuredHeight();
            int i3 = this.l;
            int i4 = measuredHeight + (i3 / 2);
            this.j = i4;
            this.u = i4 - (i3 / 2);
            this.n = view2;
            View viewFindViewById = appBarLayout.findViewById(R$id.divider_line);
            this.i = viewFindViewById;
            if (viewFindViewById != null) {
                this.v = viewFindViewById.getLayoutParams();
            }
            this.t = appBarLayout.getMeasuredWidth();
        }
        view2.setOnScrollChangeListener(new View.OnScrollChangeListener() { // from class: com.oplus.aiunit.vision.suh
            @Override // android.view.View.OnScrollChangeListener
            public final void onScrollChange(View view3, int i5, int i6, int i7, int i8) {
                this.a.d(view3, i5, i6, i7, i8);
            }
        });
        return false;
    }

    public SecondToolbarBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.s = new int[2];
        b(context);
    }
}
