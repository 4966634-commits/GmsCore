package com.google.android.gms.internal.wear_companion;

import java.io.IOException;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes3.dex */
final class zzjge extends zzjbm {
    @Override // com.google.android.gms.internal.wear_companion.zzjbm
    public final /* synthetic */ Object zza(zzjgw zzjgwVar) throws IOException {
        return new AtomicBoolean(zzjgwVar.zzk());
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjbm
    public final /* synthetic */ void zzb(zzjgy zzjgyVar, Object obj) throws IOException {
        zzjgyVar.zzn(((AtomicBoolean) obj).get());
    }
}
