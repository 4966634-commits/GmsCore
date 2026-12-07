package com.google.android.gms.internal.wear_companion;

import java.io.IOException;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes3.dex */
final class zzjgd extends zzjbm {
    @Override // com.google.android.gms.internal.wear_companion.zzjbm
    public final /* synthetic */ Object zza(zzjgw zzjgwVar) throws IOException {
        try {
            return new AtomicInteger(zzjgwVar.zzo());
        } catch (NumberFormatException e) {
            throw new zzjba(e);
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjbm
    public final /* synthetic */ void zzb(zzjgy zzjgyVar, Object obj) throws IOException {
        zzjgyVar.zzq(((AtomicInteger) obj).get());
    }
}
