package com.oplus.aiunit.vision;

import com.google.android.gms.common.api.internal.zacm;
import java.util.Objects;

/* loaded from: classes3.dex */
public final class ydq implements Runnable {
    public final /* synthetic */ com.google.android.gms.signin.internal.zak i;
    public final /* synthetic */ zacm j;

    public ydq(zacm zacmVar, com.google.android.gms.signin.internal.zak zakVar) {
        this.i = zakVar;
        Objects.requireNonNull(zacmVar);
        this.j = zacmVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.j.zae(this.i);
    }
}
