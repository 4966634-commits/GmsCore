package com.google.android.gms.wearable.internal;

import com.oplus.aiunit.vision.ea1;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.FutureTask;

/* loaded from: classes3.dex */
final class zzpm extends zzor {
    private final List zza;

    public zzpm(ea1 ea1Var, List list) {
        super(ea1Var);
        this.zza = list;
    }

    @Override // com.google.android.gms.wearable.internal.zza, com.google.android.gms.wearable.internal.zzkd
    public final void zzh(zzmu zzmuVar) {
        int i = zzmuVar.zza;
        zzR(new zzgp(zznn.zza(i), zzmuVar.zzb));
        if (i != 0) {
            Iterator it = this.zza.iterator();
            while (it.hasNext()) {
                ((FutureTask) it.next()).cancel(true);
            }
        }
    }
}
