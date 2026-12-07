package com.google.android.gms.internal.wear_companion;

import java.io.IOException;

/* loaded from: classes3.dex */
final class zzjfc extends zzjbm {
    @Override // com.google.android.gms.internal.wear_companion.zzjbm
    public final /* synthetic */ Object zza(zzjgw zzjgwVar) throws IOException {
        if (zzjgwVar.zzu() == zzjgx.zzi) {
            zzjgwVar.zzl();
            return null;
        }
        String strZzj = zzjgwVar.zzj();
        if (strZzj.length() == 1) {
            return Character.valueOf(strZzj.charAt(0));
        }
        throw new zzjba(zzjep.zzd((byte) 31, strZzj, zzjgwVar, "Expecting character, got: ", "; at "));
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjbm
    public final /* synthetic */ void zzb(zzjgy zzjgyVar, Object obj) throws IOException {
        Character ch = (Character) obj;
        zzjgyVar.zzm(ch == null ? null : ch.toString());
    }
}
