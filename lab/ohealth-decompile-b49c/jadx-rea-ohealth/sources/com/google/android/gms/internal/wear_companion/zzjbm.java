package com.google.android.gms.internal.wear_companion;

import java.io.IOException;

/* loaded from: classes3.dex */
public abstract class zzjbm {
    public abstract Object zza(zzjgw zzjgwVar) throws IOException;

    public abstract void zzb(zzjgy zzjgyVar, Object obj) throws IOException;

    public final zzjbm zze() {
        return !(this instanceof zzjbl) ? new zzjbl(this, null) : this;
    }
}
