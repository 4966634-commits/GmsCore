package com.google.android.gms.internal.wear_companion;

import java.io.IOException;
import java.util.Objects;

/* loaded from: classes3.dex */
final class zzjaf extends zzjbm {
    public zzjaf(zzjal zzjalVar) {
        Objects.requireNonNull(zzjalVar);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjbm
    public final /* synthetic */ Object zza(zzjgw zzjgwVar) throws IOException {
        if (zzjgwVar.zzu() != zzjgx.zzi) {
            return Float.valueOf((float) zzjgwVar.zzm());
        }
        zzjgwVar.zzl();
        return null;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjbm
    public final /* synthetic */ void zzb(zzjgy zzjgyVar, Object obj) throws IOException {
        Number numberValueOf = (Number) obj;
        if (numberValueOf == null) {
            zzjgyVar.zzs();
            return;
        }
        float fFloatValue = numberValueOf.floatValue();
        zzjal.zza(fFloatValue);
        if (!(numberValueOf instanceof Float)) {
            numberValueOf = Float.valueOf(fFloatValue);
        }
        zzjgyVar.zzr(numberValueOf);
    }
}
