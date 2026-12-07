package com.google.android.gms.common.api.internal;

import androidx.annotation.WorkerThread;
import com.oplus.aiunit.vision.ceq;
import com.oplus.aiunit.vision.ise;
import com.oplus.aiunit.vision.p2h;
import com.oplus.aiunit.vision.x2h;
import java.util.Objects;

/* loaded from: classes3.dex */
public final class c implements Runnable {
    public final /* synthetic */ p2h i;
    public final /* synthetic */ ceq j;

    public c(ceq ceqVar, p2h p2hVar) {
        this.i = p2hVar;
        Objects.requireNonNull(ceqVar);
        this.j = ceqVar;
    }

    @Override // java.lang.Runnable
    @WorkerThread
    public final void run() {
        try {
            try {
                ThreadLocal threadLocal = BasePendingResult.zaa;
                threadLocal.set(Boolean.TRUE);
                ceq ceqVar = this.j;
                ceqVar.i().sendMessage(ceqVar.i().obtainMessage(0, ((x2h) ise.l(ceqVar.e())).b(this.i)));
                threadLocal.set(Boolean.FALSE);
                ceq ceqVar2 = this.j;
                ceq.o(this.i);
                com.google.android.gms.common.api.c cVar = (com.google.android.gms.common.api.c) ceqVar2.h().get();
                if (cVar != null) {
                    cVar.i(ceqVar2);
                }
            } catch (RuntimeException e) {
                ceq ceqVar3 = this.j;
                ceqVar3.i().sendMessage(ceqVar3.i().obtainMessage(1, e));
                BasePendingResult.zaa.set(Boolean.FALSE);
                ceq ceqVar4 = this.j;
                ceq.o(this.i);
                com.google.android.gms.common.api.c cVar2 = (com.google.android.gms.common.api.c) ceqVar4.h().get();
                if (cVar2 != null) {
                    cVar2.i(ceqVar4);
                }
            }
        } catch (Throwable th) {
            BasePendingResult.zaa.set(Boolean.FALSE);
            ceq ceqVar5 = this.j;
            ceq.o(this.i);
            com.google.android.gms.common.api.c cVar3 = (com.google.android.gms.common.api.c) ceqVar5.h().get();
            if (cVar3 != null) {
                cVar3.i(ceqVar5);
            }
            throw th;
        }
    }
}
