package com.google.android.gms.internal.smartdevice;

import com.heytap.sporthealth.blib.Consistents;

/* loaded from: classes3.dex */
class zzbs extends zzbr {
    protected final byte[] zza;

    public zzbs(byte[] bArr) {
        super(null);
        bArr.getClass();
        this.zza = bArr;
    }

    @Override // com.google.android.gms.internal.smartdevice.zzbu
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzbu) || zzd() != ((zzbu) obj).zzd()) {
            return false;
        }
        if (zzd() == 0) {
            return true;
        }
        if (!(obj instanceof zzbs)) {
            return obj.equals(this);
        }
        zzbs zzbsVar = (zzbs) obj;
        int iZzi = zzi();
        int iZzi2 = zzbsVar.zzi();
        if (iZzi != 0 && iZzi2 != 0 && iZzi != iZzi2) {
            return false;
        }
        int iZzd = zzd();
        if (iZzd > zzbsVar.zzd()) {
            throw new IllegalArgumentException("Length too large: " + iZzd + zzd());
        }
        if (iZzd > zzbsVar.zzd()) {
            throw new IllegalArgumentException("Ran off end of other: 0, " + iZzd + Consistents.SPLIT_DOS + zzbsVar.zzd());
        }
        byte[] bArr = this.zza;
        byte[] bArr2 = zzbsVar.zza;
        zzbsVar.zzc();
        int i = 0;
        int i2 = 0;
        while (i < iZzd) {
            if (bArr[i] != bArr2[i2]) {
                return false;
            }
            i++;
            i2++;
        }
        return true;
    }

    @Override // com.google.android.gms.internal.smartdevice.zzbu
    public byte zza(int i) {
        return this.zza[i];
    }

    @Override // com.google.android.gms.internal.smartdevice.zzbu
    public byte zzb(int i) {
        return this.zza[i];
    }

    public int zzc() {
        return 0;
    }

    @Override // com.google.android.gms.internal.smartdevice.zzbu
    public int zzd() {
        return this.zza.length;
    }

    @Override // com.google.android.gms.internal.smartdevice.zzbu
    public final int zze(int i, int i2, int i3) {
        return zzcv.zzb(i, this.zza, 0, i3);
    }

    @Override // com.google.android.gms.internal.smartdevice.zzbu
    public final zzbu zzf(int i, int i2) {
        int iZzh = zzbu.zzh(0, i2, zzd());
        return iZzh == 0 ? zzbu.zzb : new zzbp(this.zza, 0, iZzh);
    }

    @Override // com.google.android.gms.internal.smartdevice.zzbu
    public final zzbz zzg() {
        return zzbz.zzH(this.zza, 0, zzd(), true);
    }
}
