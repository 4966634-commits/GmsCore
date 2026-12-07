package com.oplus.aiunit.vision;

import java.util.Iterator;
import java.util.Map;

/* loaded from: classes3.dex */
public final class snr extends fpr {
    public snr() {
        super(null);
    }

    @Override // com.oplus.aiunit.vision.fpr
    public final void a() {
        if (!j()) {
            for (int i = 0; i < c(); i++) {
                ((c9r) ((ynr) g(i)).a()).zzg();
            }
            Iterator it = d().iterator();
            while (it.hasNext()) {
                ((c9r) ((Map.Entry) it.next()).getKey()).zzg();
            }
        }
        super.a();
    }
}
