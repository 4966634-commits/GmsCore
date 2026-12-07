package com.google.android.gms.internal.wear_companion;

import java.io.IOException;
import java.util.Collection;
import java.util.Iterator;

/* loaded from: classes3.dex */
final class zzjds extends zzjbm {
    private final zzjbm zza;
    private final zzjdd zzb;

    public zzjds(zzjbm zzjbmVar, zzjdd zzjddVar) {
        this.zza = zzjbmVar;
        this.zzb = zzjddVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjbm
    public final /* synthetic */ Object zza(zzjgw zzjgwVar) throws IOException {
        if (zzjgwVar.zzu() == zzjgx.zzi) {
            zzjgwVar.zzl();
            return null;
        }
        Collection collection = (Collection) this.zzb.zza();
        zzjgwVar.zzc();
        while (zzjgwVar.zzg()) {
            collection.add(this.zza.zza(zzjgwVar));
        }
        zzjgwVar.zzd();
        return collection;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjbm
    public final /* synthetic */ void zzb(zzjgy zzjgyVar, Object obj) throws IOException {
        Collection collection = (Collection) obj;
        if (collection == null) {
            zzjgyVar.zzs();
            return;
        }
        zzjgyVar.zzh();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            this.zza.zzb(zzjgyVar, it.next());
        }
        zzjgyVar.zzi();
    }
}
