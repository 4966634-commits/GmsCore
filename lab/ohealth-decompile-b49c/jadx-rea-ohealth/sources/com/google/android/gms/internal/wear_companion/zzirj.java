package com.google.android.gms.internal.wear_companion;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes3.dex */
final class zzirj extends zzirm {
    private final Map zza;
    private final Map zzb;
    private final zzirl zzc;
    private final zzirk zzd;

    public /* synthetic */ zzirj(zziri zziriVar, byte[] bArr) {
        HashMap map = new HashMap();
        this.zza = map;
        HashMap map2 = new HashMap();
        this.zzb = map2;
        map.putAll(zziriVar.zzd());
        map2.putAll(zziriVar.zze());
        this.zzc = zziriVar.zzf();
        this.zzd = zziriVar.zzg();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzirm
    public final void zza(zzipz zzipzVar, Object obj, Object obj2) {
        zzirl zzirlVar = (zzirl) this.zza.get(zzipzVar);
        if (zzirlVar != null) {
            zzirlVar.zza(zzipzVar, obj, obj2);
        } else {
            this.zzc.zza(zzipzVar, obj, obj2);
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzirm
    public final void zzb(zzipz zzipzVar, Iterator it, Object obj) {
        zzirk zzirkVar = (zzirk) this.zzb.get(zzipzVar);
        if (zzirkVar != null) {
            zzirkVar.zza(zzipzVar, it, obj);
            return;
        }
        zzirk zzirkVar2 = this.zzd;
        if (zzirkVar2 != null && !this.zza.containsKey(zzipzVar)) {
            zzirkVar2.zza(zzipzVar, it, obj);
        } else {
            while (it.hasNext()) {
                zza(zzipzVar, it.next(), obj);
            }
        }
    }
}
