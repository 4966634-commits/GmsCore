package com.google.android.gms.internal.wear_companion;

import com.google.common.base.a;

/* loaded from: classes3.dex */
public abstract class zzbfe {
    public String zzh;
    public String zzi;
    public long zzg = -1;
    public boolean zzj = false;
    public boolean zzk = false;

    private zzbfe() {
    }

    public abstract void zza(zzbff zzbffVar);

    public final /* synthetic */ a.b zzb() {
        return a.c(this).c("existingDataId", this.zzg).d("sourceId", this.zzh).d("sourceVersion", this.zzi).e("isPrimary", this.zzj).e("isSuperPrimary", this.zzk);
    }

    public /* synthetic */ zzbfe(byte[] bArr) {
    }
}
