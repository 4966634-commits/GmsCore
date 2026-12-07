package com.oplus.aiunit.vision;

import android.os.RemoteException;
import com.google.android.gms.internal.measurement.zzdd;
import com.google.android.gms.measurement.internal.zzbf;
import com.google.android.gms.measurement.internal.zzfp;

/* loaded from: classes3.dex */
public final class ues implements Runnable {
    public final /* synthetic */ zzbf i;
    public final /* synthetic */ String j;
    public final /* synthetic */ zzdd k;
    public final /* synthetic */ xcs l;

    public ues(xcs xcsVar, zzbf zzbfVar, String str, zzdd zzddVar) {
        this.i = zzbfVar;
        this.j = str;
        this.k = zzddVar;
        this.l = xcsVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            zzfp zzfpVar = this.l.d;
            if (zzfpVar == null) {
                this.l.zzj().B().a("Discarding data. Failed to send event to service to bundle");
                return;
            }
            byte[] bArrZza = zzfpVar.zza(this.i, this.j);
            this.l.g0();
            this.l.f().Q(this.k, bArrZza);
        } catch (RemoteException e) {
            this.l.zzj().B().b("Failed to send event to the service to bundle", e);
        } finally {
            this.l.f().Q(this.k, null);
        }
    }
}
