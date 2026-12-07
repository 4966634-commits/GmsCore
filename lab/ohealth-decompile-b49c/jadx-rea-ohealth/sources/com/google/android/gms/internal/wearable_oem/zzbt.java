package com.google.android.gms.internal.wearable_oem;

import com.heytap.sporthealth.blib.Consistents;
import java.io.IOException;

/* loaded from: classes3.dex */
class zzbt extends zzbs {
    protected final byte[] zza;

    public zzbt(byte[] bArr) {
        super(null);
        bArr.getClass();
        this.zza = bArr;
    }

    @Override // com.google.android.gms.internal.wearable_oem.zzbu
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzbu) || zzc() != ((zzbu) obj).zzc()) {
            return false;
        }
        if (zzc() == 0) {
            return true;
        }
        if (!(obj instanceof zzbt)) {
            return obj.equals(this);
        }
        zzbt zzbtVar = (zzbt) obj;
        int iZzk = zzk();
        int iZzk2 = zzbtVar.zzk();
        if (iZzk != 0 && iZzk2 != 0 && iZzk != iZzk2) {
            return false;
        }
        int iZzc = zzc();
        if (iZzc > zzbtVar.zzc()) {
            int iZzc2 = zzc();
            StringBuilder sb = new StringBuilder(String.valueOf(iZzc).length() + 18 + String.valueOf(iZzc2).length());
            sb.append("Length too large: ");
            sb.append(iZzc);
            sb.append(iZzc2);
            throw new IllegalArgumentException(sb.toString());
        }
        if (iZzc > zzbtVar.zzc()) {
            int iZzc3 = zzbtVar.zzc();
            StringBuilder sb2 = new StringBuilder(String.valueOf(iZzc).length() + 27 + String.valueOf(iZzc3).length());
            sb2.append("Ran off end of other: 0, ");
            sb2.append(iZzc);
            sb2.append(Consistents.SPLIT_DOS);
            sb2.append(iZzc3);
            throw new IllegalArgumentException(sb2.toString());
        }
        byte[] bArr = this.zza;
        byte[] bArr2 = zzbtVar.zza;
        zzbtVar.zzd();
        int i = 0;
        int i2 = 0;
        while (i < iZzc) {
            if (bArr[i] != bArr2[i2]) {
                return false;
            }
            i++;
            i2++;
        }
        return true;
    }

    @Override // com.google.android.gms.internal.wearable_oem.zzbu
    public byte zza(int i) {
        return this.zza[i];
    }

    @Override // com.google.android.gms.internal.wearable_oem.zzbu
    public byte zzb(int i) {
        return this.zza[i];
    }

    @Override // com.google.android.gms.internal.wearable_oem.zzbu
    public int zzc() {
        return this.zza.length;
    }

    public int zzd() {
        return 0;
    }

    @Override // com.google.android.gms.internal.wearable_oem.zzbu
    public void zze(byte[] bArr, int i, int i2, int i3) {
        System.arraycopy(this.zza, 0, bArr, 0, i3);
    }

    @Override // com.google.android.gms.internal.wearable_oem.zzbu
    public final zzbu zzf(int i, int i2) {
        int iZzl = zzbu.zzl(0, i2, zzc());
        return iZzl == 0 ? zzbu.zzb : new zzbq(this.zza, 0, iZzl);
    }

    @Override // com.google.android.gms.internal.wearable_oem.zzbu
    public final void zzg(zzbn zzbnVar) throws IOException {
        ((zzbx) zzbnVar).zzr(this.zza, 0, zzc());
    }

    @Override // com.google.android.gms.internal.wearable_oem.zzbu
    public final int zzh(int i, int i2, int i3) {
        return zzdb.zzc(i, this.zza, 0, i3);
    }
}
