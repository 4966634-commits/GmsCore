package com.heytap.sporthealth.blib.weiget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ScrollView;
import com.heytap.health.ui.R$id;
import com.oplus.aiunit.vision.iha;
import fitness.support.v7.widget.JToolbar;

/* loaded from: classes10.dex */
public class ScrollView2 extends ScrollView {
    public boolean i;
    public JToolbar.a j;

    public ScrollView2(Context context) {
        super(context);
        this.i = true;
    }

    public final void a(int i, int i2) {
        JToolbar.a aVar = this.j;
        if (aVar != null) {
            aVar.b(i);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.i) {
            View viewFindViewById = getRootView().findViewById(R$id.fit_toolbar);
            if (viewFindViewById instanceof JToolbar) {
                JToolbar.a jDividerHelper = ((JToolbar) viewFindViewById).getJDividerHelper();
                this.j = jDividerHelper;
                jDividerHelper.b(0);
                iha.b("onAttachedToWindow：", Integer.valueOf(getScrollY()));
            }
        }
    }

    @Override // android.view.View
    public void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        a(Math.max(i2, 0), 0);
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (z && isShown() && this.j != null) {
            iha.b("onWindowFocusChanged：", Integer.valueOf(getScrollY()));
            this.j.b(getScrollY());
        }
    }

    public ScrollView2(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.i = true;
    }

    public ScrollView2(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.i = true;
    }
}
