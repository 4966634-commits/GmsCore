package com.oplus.aiunit.vision;

import android.os.Bundle;
import com.google.android.gms.measurement.internal.zzbf;

/* loaded from: classes3.dex */
public final class gms implements Runnable {
    public final /* synthetic */ String i;
    public final /* synthetic */ String j;
    public final /* synthetic */ Bundle k;
    public final /* synthetic */ jms l;

    public gms(jms jmsVar, String str, String str2, Bundle bundle) {
        this.i = str;
        this.j = str2;
        this.k = bundle;
        this.l = jmsVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.l.a.r((zzbf) ise.l(this.l.a.o0().C(this.i, this.j, this.k, "auto", this.l.a.zzb().currentTimeMillis(), false, true)), this.i);
    }
}
