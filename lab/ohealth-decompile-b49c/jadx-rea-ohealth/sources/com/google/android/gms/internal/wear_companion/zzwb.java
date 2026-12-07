package com.google.android.gms.internal.wear_companion;

import java.util.Collections;
import java.util.Map;

/* loaded from: classes3.dex */
public final class zzwb extends zzjji implements zzjlh {
    private zzwb() {
        throw null;
    }

    public final zzwb zza(String str) {
        zzM();
        ((zzwd) this.zza).zzd(str);
        return this;
    }

    public final zzwb zzb(zzys zzysVar) {
        zzM();
        ((zzwd) this.zza).zze(zzysVar);
        return this;
    }

    public final zzwb zzc() {
        zzM();
        ((zzwd) this.zza).zzg().clear();
        return this;
    }

    public final Map zzd() {
        return Collections.unmodifiableMap(((zzwd) this.zza).zzb());
    }

    public final zzwb zze(String str, zzjhx zzjhxVar) {
        str.getClass();
        zzjhxVar.getClass();
        zzM();
        ((zzwd) this.zza).zzg().put(str, zzjhxVar);
        return this;
    }

    public final zzwb zzf(Map map) {
        zzM();
        ((zzwd) this.zza).zzg().putAll(map);
        return this;
    }

    public final zzwb zzg(zzwi zzwiVar) {
        zzM();
        ((zzwd) this.zza).zzh(zzwiVar);
        return this;
    }

    public final zzwb zzh(String str) {
        zzM();
        ((zzwd) this.zza).zzi(str);
        return this;
    }

    public /* synthetic */ zzwb(byte[] bArr) {
        super(zzwd.zzj);
    }
}
