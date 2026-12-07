package com.oplus.aiunit.vision;

import android.os.Bundle;

/* loaded from: classes3.dex */
public final class f6s implements Runnable {
    public final /* synthetic */ Bundle i;
    public final /* synthetic */ com.google.android.gms.measurement.internal.h j;

    public f6s(com.google.android.gms.measurement.internal.h hVar, Bundle bundle) {
        this.i = bundle;
        this.j = hVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.google.android.gms.measurement.internal.h.O(this.j, this.i);
    }
}
