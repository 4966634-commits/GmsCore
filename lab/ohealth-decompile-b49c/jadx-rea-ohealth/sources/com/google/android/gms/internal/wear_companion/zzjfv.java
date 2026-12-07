package com.google.android.gms.internal.wear_companion;

import java.io.IOException;
import java.util.Objects;

/* loaded from: classes3.dex */
final class zzjfv extends zzjbm {
    final /* synthetic */ zzjbm zza;
    final /* synthetic */ Class zzb;

    public zzjfv(zzjfw zzjfwVar, zzjbm zzjbmVar, Class cls) {
        this.zza = zzjbmVar;
        this.zzb = cls;
        Objects.requireNonNull(zzjfwVar);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjbm
    public final Object zza(zzjgw zzjgwVar) throws IOException {
        Object objZza = this.zza.zza(zzjgwVar);
        if (objZza != null) {
            Class cls = this.zzb;
            if (!cls.isInstance(objZza)) {
                Class<?> cls2 = objZza.getClass();
                String name = cls.getName();
                String name2 = cls2.getName();
                String strZzs = zzjgwVar.zzs();
                StringBuilder sb = new StringBuilder(name.length() + 20 + name2.length() + 10 + strZzs.length());
                sb.append("Expected a ");
                sb.append(name);
                sb.append(" but was ");
                sb.append(name2);
                sb.append("; at path ");
                sb.append(strZzs);
                throw new zzjba(sb.toString());
            }
        }
        return objZza;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjbm
    public final void zzb(zzjgy zzjgyVar, Object obj) throws IOException {
        this.zza.zzb(zzjgyVar, obj);
    }
}
