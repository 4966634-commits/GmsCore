package com.oplus.aiunit.vision;

import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.internal.zacm;
import java.util.Objects;

/* loaded from: classes3.dex */
public final class xdq implements Runnable {
    public final /* synthetic */ zacm i;

    public xdq(zacm zacmVar) {
        Objects.requireNonNull(zacmVar);
        this.i = zacmVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.i.zaf().c(new ConnectionResult(4));
    }
}
