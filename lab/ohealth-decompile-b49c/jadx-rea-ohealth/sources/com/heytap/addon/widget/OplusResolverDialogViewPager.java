package com.heytap.addon.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.color.widget.ColorResolverDialogViewPager;
import com.heytap.addon.widget.a;
import com.oplus.aiunit.vision.bod;
import com.oplus.aiunit.vision.zbo;

/* loaded from: classes8.dex */
public class OplusResolverDialogViewPager extends RelativeLayout {
    public com.oplus.widget.OplusResolverDialogViewPager i;
    public ColorResolverDialogViewPager j;

    public OplusResolverDialogViewPager(Context context) {
        super(context);
    }

    public int getInnerChildCount() {
        return zbo.a() ? this.i.getChildCount() : this.j.getChildCount();
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
    }

    public void setAdapter(bod bodVar) {
        if (!zbo.a()) {
            throw null;
        }
        throw null;
    }

    public void setCurrentItem(int i) {
        if (zbo.a()) {
            this.i.setCurrentItem(i);
        } else {
            this.j.setCurrentItem(i);
        }
    }

    public void setDisableTouchEvent(boolean z) {
        if (zbo.a()) {
            this.i.setDisableTouchEvent(z);
        } else {
            this.j.setDisableTouchEvent(z);
        }
    }

    public void setOnPageChangeListener(a aVar) {
        if (zbo.a()) {
            this.i.setOnPageChangeListener(new a.b(aVar));
        } else {
            this.j.setOnPageChangeListener(new a.C0307a(aVar));
        }
    }

    public OplusResolverDialogViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Log.d("OplusResolverDialogView", "OplusResolverDialogViewPagerLocal: ");
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        if (zbo.a()) {
            com.oplus.widget.OplusResolverDialogViewPager oplusResolverDialogViewPager = new com.oplus.widget.OplusResolverDialogViewPager(context, (AttributeSet) null);
            this.i = oplusResolverDialogViewPager;
            addView((View) oplusResolverDialogViewPager, (ViewGroup.LayoutParams) layoutParams);
        } else {
            ColorResolverDialogViewPager colorResolverDialogViewPager = new ColorResolverDialogViewPager(context, (AttributeSet) null);
            this.j = colorResolverDialogViewPager;
            addView((View) colorResolverDialogViewPager, (ViewGroup.LayoutParams) layoutParams);
        }
    }
}
