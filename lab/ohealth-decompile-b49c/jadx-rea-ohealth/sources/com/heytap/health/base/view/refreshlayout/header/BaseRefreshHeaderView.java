package com.heytap.health.base.view.refreshlayout.header;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.FrameLayout;

/* loaded from: classes8.dex */
public abstract class BaseRefreshHeaderView extends FrameLayout {
    public boolean i;

    public BaseRefreshHeaderView(Context context) {
        this(context, null);
    }

    public abstract boolean a();

    public abstract boolean b();

    public abstract void c(float f);

    public abstract void d();

    public abstract void e();

    public abstract void f();

    public abstract int getHeaderHeight();

    public void setCanTranslation(boolean z) {
        this.i = z;
    }

    public abstract void setParent(ViewGroup viewGroup);

    public BaseRefreshHeaderView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public BaseRefreshHeaderView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.i = true;
    }
}
