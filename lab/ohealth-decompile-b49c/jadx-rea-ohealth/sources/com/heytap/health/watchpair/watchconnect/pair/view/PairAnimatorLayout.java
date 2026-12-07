package com.heytap.health.watchpair.watchconnect.pair.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import com.oplus.aiunit.vision.oth;

/* loaded from: classes2.dex */
public class PairAnimatorLayout extends FrameLayout {
    public Context i;
    public int j;
    public int k;

    public PairAnimatorLayout(Context context) {
        super(context);
        a(context);
    }

    public final void a(Context context) {
        this.i = context;
        this.j = oth.a(context, 394.0f);
        this.k = oth.a(this.i, 394.0f);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(this.j, 1073741824), View.MeasureSpec.makeMeasureSpec(this.k, 1073741824));
    }

    public PairAnimatorLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a(context);
    }

    public PairAnimatorLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        a(context);
    }
}
