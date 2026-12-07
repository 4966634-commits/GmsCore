package com.google.android.gms.internal.measurement;

import android.content.Intent;
import android.os.RemoteException;
import com.google.android.gms.internal.measurement.zzdn;
import com.oplus.aiunit.vision.ise;

/* loaded from: classes3.dex */
public final class s extends zzdn.a {
    public final /* synthetic */ Intent m;
    public final /* synthetic */ zzdn n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(zzdn zzdnVar, Intent intent) {
        super(zzdnVar);
        this.m = intent;
        this.n = zzdnVar;
    }

    @Override // com.google.android.gms.internal.measurement.zzdn.a
    public final void a() throws RemoteException {
        ((zzdc) ise.l(this.n.i)).setSgtmDebugInfo(this.m);
    }
}
