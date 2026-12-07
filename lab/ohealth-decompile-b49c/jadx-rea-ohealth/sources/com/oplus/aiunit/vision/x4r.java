package com.oplus.aiunit.vision;

import android.os.Bundle;
import com.oplus.aiunit.vision.ki0;

/* loaded from: classes4.dex */
public final class x4r implements ki0.a {
    public final /* synthetic */ har a;

    public x4r(har harVar) {
        this.a = harVar;
    }

    @Override // com.oplus.aiunit.vision.y0s
    public final void a(String str, String str2, Bundle bundle, long j) {
        if (this.a.a.contains(str2)) {
            Bundle bundle2 = new Bundle();
            bundle2.putString("events", wrq.a(str2));
            this.a.b.a(2, bundle2);
        }
    }
}
