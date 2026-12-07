package com.oplus.aiunit.vision;

import androidx.viewpager.widget.ViewPager;

/* loaded from: classes9.dex */
public class sh2 extends mf2<ViewPager> {
    public sh2(ViewPager viewPager) {
        super(viewPager);
    }

    @Override // com.oplus.aiunit.vision.jw9
    public boolean a(int i, int i2) {
        if (i == 1) {
            return false;
        }
        return ((ViewPager) this.a).canScrollHorizontally((int) (-Math.signum(i2)));
    }

    @Override // com.oplus.aiunit.vision.jw9
    public int getOrientation() {
        return 0;
    }
}
