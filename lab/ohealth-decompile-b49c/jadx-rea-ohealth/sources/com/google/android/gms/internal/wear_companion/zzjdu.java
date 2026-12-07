package com.google.android.gms.internal.wear_companion;

import java.util.Date;

/* loaded from: classes3.dex */
final class zzjdu implements zzjbn {
    public final String toString() {
        return "DefaultDateTypeAdapter#DEFAULT_STYLE_FACTORY";
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjbn
    public final zzjbm zza(zzjal zzjalVar, zzjgu zzjguVar) {
        if (zzjguVar.zza() == Date.class) {
            return new zzjdx(zzjdw.zza, 2, 2, null);
        }
        return null;
    }
}
