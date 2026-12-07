package com.oplus.aiunit.vision;

import android.os.RemoteException;
import android.text.TextUtils;
import com.google.android.gms.measurement.internal.zzbf;
import com.google.android.gms.measurement.internal.zzfp;

/* loaded from: classes3.dex */
public final class ofs implements Runnable {
    public final /* synthetic */ boolean i;
    public final /* synthetic */ com.google.android.gms.measurement.internal.zzn j;
    public final /* synthetic */ boolean k;
    public final /* synthetic */ zzbf l;
    public final /* synthetic */ String m;
    public final /* synthetic */ xcs n;

    public ofs(xcs xcsVar, boolean z, com.google.android.gms.measurement.internal.zzn zznVar, boolean z2, zzbf zzbfVar, String str) {
        this.i = z;
        this.j = zznVar;
        this.k = z2;
        this.l = zzbfVar;
        this.m = str;
        this.n = xcsVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        zzfp zzfpVar = this.n.d;
        if (zzfpVar == null) {
            this.n.zzj().B().a("Discarding data. Failed to send event to service");
            return;
        }
        if (this.i) {
            ise.l(this.j);
            this.n.F(zzfpVar, this.k ? null : this.l, this.j);
        } else {
            try {
                if (TextUtils.isEmpty(this.m)) {
                    ise.l(this.j);
                    zzfpVar.zza(this.l, this.j);
                } else {
                    zzfpVar.zza(this.l, this.m, this.n.zzj().J());
                }
            } catch (RemoteException e) {
                this.n.zzj().B().b("Failed to send event to the service", e);
            }
        }
        this.n.g0();
    }
}
