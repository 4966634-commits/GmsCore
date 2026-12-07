package com.google.android.gms.internal.wear_companion;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes3.dex */
public final class zzjsu {
    private final List zza;
    private final List zzb = Collections.EMPTY_LIST;

    public /* synthetic */ zzjsu(int i, int i2, zzjst zzjstVar) {
        this.zza = new ArrayList(i);
    }

    public final zzjsu zza(zzjss zzjssVar) {
        this.zza.add(zzjssVar);
        return this;
    }

    public final zzjsv zzb() {
        return new zzjsv(this.zza, this.zzb, null);
    }
}
