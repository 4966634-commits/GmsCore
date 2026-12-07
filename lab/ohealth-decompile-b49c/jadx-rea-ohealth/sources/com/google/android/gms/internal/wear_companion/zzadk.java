package com.google.android.gms.internal.wear_companion;

import com.google.android.gms.wearable.DataMap;
import org.simpleframework.xml.strategy.Name;

/* loaded from: classes3.dex */
public final class zzadk {
    private final DataMap zza = new DataMap();

    private zzadk() {
    }

    public final String toString() {
        return this.zza.toString();
    }

    public final zzadl zza() {
        return new zzadl(this.zza);
    }

    public final zzadk zzb(int i) {
        this.zza.putInt("id", i);
        return this;
    }

    public final zzadk zzc(int i) {
        this.zza.putInt(Name.LENGTH, i);
        return this;
    }

    public final zzadk zzd(int i) {
        this.zza.putInt("color", i);
        return this;
    }

    public /* synthetic */ zzadk(byte[] bArr) {
    }
}
