package com.google.android.gms.internal.wear_companion;

import androidx.annotation.Size;
import java.util.logging.Level;

/* loaded from: classes3.dex */
public final class zziqo extends zziqm {
    public zziqo(zzirb zzirbVar) {
        super(zzirbVar);
    }

    public static zziqo zzf(@Size(max = 23) String str) {
        return new zziqo(zzirz.zzd(str));
    }

    @Override // com.google.android.gms.internal.wear_companion.zzipb
    /* renamed from: zzg, reason: merged with bridge method [inline-methods] */
    public final zziqk zza(Level level) {
        boolean zZzc = zzc(level);
        zzirz.zzh(zzb(), level, zZzc);
        return !zZzc ? zziqm.zza : new zziqn(this, level, false, null);
    }
}
