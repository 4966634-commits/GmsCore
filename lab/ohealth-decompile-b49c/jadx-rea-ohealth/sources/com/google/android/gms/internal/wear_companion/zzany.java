package com.google.android.gms.internal.wear_companion;

import java.util.Collections;
import java.util.List;

/* loaded from: classes3.dex */
public final class zzany extends zzjji implements zzjlh {
    private zzany() {
        throw null;
    }

    public final List zza() {
        return Collections.unmodifiableList(((zzanz) this.zza).zza());
    }

    public final zzany zzb(zzanw zzanwVar) {
        zzM();
        ((zzanz) this.zza).zze(zzanwVar);
        return this;
    }

    public final zzany zzc(long j) {
        zzM();
        ((zzanz) this.zza).zzg(j);
        return this;
    }

    public final zzany zzd(String str) {
        zzM();
        ((zzanz) this.zza).zzh(str);
        return this;
    }

    public /* synthetic */ zzany(byte[] bArr) {
        super(zzanz.zzh);
    }
}
