package com.oplus.aiunit.vision;

import android.os.Bundle;
import com.google.android.gms.cloudmessaging.zzt;

/* loaded from: classes3.dex */
public final class tvs extends dxs {
    public tvs(int i, int i2, Bundle bundle) {
        super(i, i2, bundle);
    }

    @Override // com.oplus.aiunit.vision.dxs
    public final void a(Bundle bundle) {
        if (bundle.getBoolean("ack", false)) {
            d(null);
        } else {
            c(new zzt(4, "Invalid response to one way request", null));
        }
    }

    @Override // com.oplus.aiunit.vision.dxs
    public final boolean b() {
        return true;
    }
}
