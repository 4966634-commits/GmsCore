package com.google.android.gms.internal.wear_companion;

import java.io.IOException;

/* loaded from: classes3.dex */
final class zzjfj extends zzjbm {
    @Override // com.google.android.gms.internal.wear_companion.zzjbm
    public final /* synthetic */ Object zza(zzjgw zzjgwVar) throws IOException {
        if (zzjgwVar.zzu() != zzjgx.zzi) {
            return new StringBuffer(zzjgwVar.zzj());
        }
        zzjgwVar.zzl();
        return null;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjbm
    public final /* synthetic */ void zzb(zzjgy zzjgyVar, Object obj) throws IOException {
        StringBuffer stringBuffer = (StringBuffer) obj;
        zzjgyVar.zzm(stringBuffer == null ? null : stringBuffer.toString());
    }
}
