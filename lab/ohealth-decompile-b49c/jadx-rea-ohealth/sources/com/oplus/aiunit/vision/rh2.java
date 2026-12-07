package com.oplus.aiunit.vision;

import androidx.viewpager2.widget.ViewPager2;

/* loaded from: classes9.dex */
public class rh2 extends mf2<ViewPager2> {
    public rh2(ViewPager2 viewPager2) {
        super(viewPager2);
    }

    @Override // com.oplus.aiunit.vision.jw9
    public boolean a(int i, int i2) {
        int i3 = (int) (-Math.signum(i2));
        return i == 0 ? ((ViewPager2) this.a).canScrollHorizontally(i3) : ((ViewPager2) this.a).canScrollVertically(i3);
    }

    @Override // com.oplus.aiunit.vision.jw9
    public int getOrientation() {
        return ((ViewPager2) this.a).getOrientation();
    }
}
