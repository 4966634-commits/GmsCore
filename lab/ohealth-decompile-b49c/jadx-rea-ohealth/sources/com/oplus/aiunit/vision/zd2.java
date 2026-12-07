package com.oplus.aiunit.vision;

import androidx.core.widget.NestedScrollView;

/* loaded from: classes9.dex */
public class zd2 extends mf2<NestedScrollView> {
    public zd2(NestedScrollView nestedScrollView) {
        super(nestedScrollView);
    }

    @Override // com.oplus.aiunit.vision.jw9
    public boolean a(int i, int i2) {
        if (i == 0) {
            return false;
        }
        return ((NestedScrollView) this.a).canScrollVertically((int) (-Math.signum(i2)));
    }

    @Override // com.oplus.aiunit.vision.jw9
    public int getOrientation() {
        return 1;
    }
}
