package com.google.android.gms.internal.wear_companion;

import java.io.IOException;
import java.util.Currency;

/* loaded from: classes3.dex */
final class zzjfo extends zzjbm {
    @Override // com.google.android.gms.internal.wear_companion.zzjbm
    public final /* synthetic */ Object zza(zzjgw zzjgwVar) throws IOException {
        String strZzj = zzjgwVar.zzj();
        try {
            return Currency.getInstance(strZzj);
        } catch (IllegalArgumentException e) {
            throw new zzjba(zzjep.zzd((byte) 39, strZzj, zzjgwVar, "Failed parsing '", "' as Currency; at path "), e);
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjbm
    public final /* synthetic */ void zzb(zzjgy zzjgyVar, Object obj) throws IOException {
        zzjgyVar.zzm(((Currency) obj).getCurrencyCode());
    }
}
