package com.google.android.gms.wearable.internal;

import com.google.android.gms.common.api.Status;
import com.oplus.aiunit.vision.ea1;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes3.dex */
final class zzov extends zzor {
    public zzov(ea1 ea1Var) {
        super(ea1Var);
    }

    @Override // com.google.android.gms.wearable.internal.zza, com.google.android.gms.wearable.internal.zzkd
    public final void zzB(zzib zzibVar) {
        Status statusZza = zznn.zza(zzibVar.zza);
        List<zzbb> list = zzibVar.zzb;
        HashMap map = new HashMap();
        if (list != null) {
            for (zzbb zzbbVar : list) {
                map.put(zzbbVar.getName(), new zzaq(zzbbVar));
            }
        }
        zzR(new zzar(statusZza, map));
    }
}
