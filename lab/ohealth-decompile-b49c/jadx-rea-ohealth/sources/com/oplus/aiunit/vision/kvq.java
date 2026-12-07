package com.oplus.aiunit.vision;

import android.os.RemoteException;
import androidx.annotation.GuardedBy;
import com.oplus.aiunit.vision.twa;

/* loaded from: classes3.dex */
public final class kvq implements yug, o2r {
    public final fvq a;

    @GuardedBy("this")
    public twa b;

    @GuardedBy("this")
    public boolean c = true;
    public final /* synthetic */ tvq d;

    public kvq(tvq tvqVar, twa twaVar, fvq fvqVar) {
        this.d = tvqVar;
        this.b = twaVar;
        this.a = fvqVar;
    }

    @Override // com.oplus.aiunit.vision.o2r
    public final synchronized void a(twa twaVar) {
        twa twaVar2 = this.b;
        if (twaVar2 != twaVar) {
            twaVar2.a();
            this.b = twaVar;
        }
    }

    @Override // com.oplus.aiunit.vision.yug
    public final /* bridge */ /* synthetic */ void accept(Object obj, Object obj2) throws RemoteException {
        twa.a aVarB;
        boolean z;
        com.google.android.gms.internal.location.f fVar = (com.google.android.gms.internal.location.f) obj;
        nlm nlmVar = (nlm) obj2;
        synchronized (this) {
            aVarB = this.b.b();
            z = this.c;
            this.b.a();
        }
        if (aVarB == null) {
            nlmVar.c(Boolean.FALSE);
        } else {
            this.a.a(fVar, aVarB, z, nlmVar);
        }
    }

    @Override // com.oplus.aiunit.vision.o2r
    public final synchronized twa zza() {
        return this.b;
    }

    @Override // com.oplus.aiunit.vision.o2r
    public final void zzb() {
        twa.a<?> aVarB;
        synchronized (this) {
            this.c = false;
            aVarB = this.b.b();
        }
        if (aVarB != null) {
            this.d.doUnregisterEventListener(aVarB, 2441);
        }
    }
}
