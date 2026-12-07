package com.heytap.health.watch0.watchface.business.find.transformer;

import android.view.View;
import androidx.viewpager.widget.ViewPager;

/* loaded from: classes2.dex */
public class ZoomOutPageTransformer implements ViewPager.PageTransformer {
    @Override // androidx.viewpager.widget.ViewPager.PageTransformer
    public void transformPage(View view, float f) {
        if (f < -1.0f || f > 1.0f) {
            view.setScaleX(0.95f);
            view.setScaleY(0.95f);
        } else if (f <= 1.0f) {
            if (f < 0.0f) {
                float f2 = (f * 0.050000012f) + 1.0f;
                view.setScaleX(f2);
                view.setScaleY(f2);
            } else {
                float f3 = 1.0f - (f * 0.050000012f);
                view.setScaleX(f3);
                view.setScaleY(f3);
            }
        }
    }
}
