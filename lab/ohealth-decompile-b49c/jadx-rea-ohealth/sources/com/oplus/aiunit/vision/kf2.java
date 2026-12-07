package com.oplus.aiunit.vision;

import android.widget.ScrollView;

/* loaded from: classes9.dex */
public class kf2 extends mf2<ScrollView> {
    public kf2(ScrollView scrollView) {
        super(scrollView);
    }

    @Override // com.oplus.aiunit.vision.jw9
    public boolean a(int i, int i2) {
        if (i == 0) {
            return false;
        }
        return ((ScrollView) this.a).canScrollVertically((int) (-Math.signum(i2)));
    }

    @Override // com.oplus.aiunit.vision.jw9
    public int getOrientation() {
        return 1;
    }
}
