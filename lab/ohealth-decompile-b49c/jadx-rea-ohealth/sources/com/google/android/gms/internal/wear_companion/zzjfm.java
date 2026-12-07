package com.google.android.gms.internal.wear_companion;

import java.io.IOException;
import java.net.InetAddress;

/* loaded from: classes3.dex */
final class zzjfm extends zzjbm {
    @Override // com.google.android.gms.internal.wear_companion.zzjbm
    public final /* synthetic */ Object zza(zzjgw zzjgwVar) throws IOException {
        if (zzjgwVar.zzu() != zzjgx.zzi) {
            return InetAddress.getByName(zzjgwVar.zzj());
        }
        zzjgwVar.zzl();
        return null;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjbm
    public final /* synthetic */ void zzb(zzjgy zzjgyVar, Object obj) throws IOException {
        InetAddress inetAddress = (InetAddress) obj;
        zzjgyVar.zzm(inetAddress == null ? null : inetAddress.getHostAddress());
    }
}
