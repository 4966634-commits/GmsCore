package com.oplus.aiunit.vision;

import android.os.Bundle;

/* loaded from: classes3.dex */
public final class u0t extends dxs {
    public u0t(int i, int i2, Bundle bundle) {
        super(i, i2, bundle);
    }

    @Override // com.oplus.aiunit.vision.dxs
    public final void a(Bundle bundle) {
        Bundle bundle2 = bundle.getBundle("data");
        if (bundle2 == null) {
            bundle2 = Bundle.EMPTY;
        }
        d(bundle2);
    }

    @Override // com.oplus.aiunit.vision.dxs
    public final boolean b() {
        return false;
    }
}
