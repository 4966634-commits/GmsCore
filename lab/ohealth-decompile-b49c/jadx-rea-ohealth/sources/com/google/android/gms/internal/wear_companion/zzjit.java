package com.google.android.gms.internal.wear_companion;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes3.dex */
public final class zzjit {
    static final zzjit zza = new zzjit(true);
    public static final /* synthetic */ int zzb = 0;
    private static volatile boolean zzc = false;
    private final Map zzd;

    public zzjit() {
        this.zzd = new HashMap();
    }

    public static zzjit zza() {
        int i = zzjhf.zza;
        return zza;
    }

    public final zzjjm zzb(zzjlg zzjlgVar, int i) {
        return (zzjjm) this.zzd.get(new zzjis(zzjlgVar, i));
    }

    public zzjit(boolean z) {
        this.zzd = Collections.EMPTY_MAP;
    }
}
