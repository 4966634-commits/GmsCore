package com.oplus.aiunit.vision;

import android.os.Bundle;
import com.heytap.accessory.constant.Constants;
import com.oplus.aiunit.vision.ki0;

/* loaded from: classes4.dex */
public final class ggr implements ki0.a {
    public final /* synthetic */ slr a;

    public ggr(slr slrVar) {
        this.a = slrVar;
    }

    @Override // com.oplus.aiunit.vision.y0s
    public final void a(String str, String str2, Bundle bundle, long j) {
        if (str == null || !wrq.f(str2)) {
            return;
        }
        Bundle bundle2 = new Bundle();
        bundle2.putString("name", str2);
        bundle2.putLong("timestampInMillis", j);
        bundle2.putBundle(Constants.EXTRA_PARAMS, bundle);
        this.a.a.a(3, bundle2);
    }
}
