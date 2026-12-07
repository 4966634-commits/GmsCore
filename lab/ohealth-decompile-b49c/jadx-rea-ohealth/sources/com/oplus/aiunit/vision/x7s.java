package com.oplus.aiunit.vision;

import android.os.RemoteException;
import com.google.android.gms.internal.measurement.zzdd;

/* loaded from: classes3.dex */
public final class x7s implements Runnable {
    public final /* synthetic */ zzdd i;
    public final /* synthetic */ com.google.android.gms.measurement.internal.h j;

    public x7s(com.google.android.gms.measurement.internal.h hVar, zzdd zzddVar) {
        this.i = zzddVar;
        this.j = hVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0069 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        Long lValueOf;
        wis wisVarP = this.j.p();
        if (wisVarP.e().H().B()) {
            if (!wisVarP.e().u(wisVarP.zzb().currentTimeMillis()) && wisVarP.e().s.a() != 0) {
                lValueOf = Long.valueOf(wisVarP.e().s.a());
            }
            if (lValueOf == null) {
                this.j.a.G().L(this.i, lValueOf.longValue());
                return;
            }
            try {
                this.i.zza(null);
                return;
            } catch (RemoteException e) {
                this.j.a.zzj().B().b("getSessionId failed with exception", e);
                return;
            }
        }
        wisVarP.zzj().H().a("Analytics storage consent denied; will not get session id");
        lValueOf = null;
        if (lValueOf == null) {
        }
    }
}
