package com.google.android.gms.internal.wear_companion;

import com.heytap.sporthealth.blib.Consistents;
import java.io.IOException;
import java.nio.ByteBuffer;

/* loaded from: classes3.dex */
class zzjhu extends zzjht {
    protected final byte[] zza;

    public zzjhu(byte[] bArr) {
        super(null);
        bArr.getClass();
        this.zza = bArr;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjhx
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzjhx) || zzc() != ((zzjhx) obj).zzc()) {
            return false;
        }
        if (zzc() == 0) {
            return true;
        }
        if (!(obj instanceof zzjhu)) {
            return obj.equals(this);
        }
        zzjhu zzjhuVar = (zzjhu) obj;
        int iZzu = zzu();
        int iZzu2 = zzjhuVar.zzu();
        if (iZzu == 0 || iZzu2 == 0 || iZzu == iZzu2) {
            return zzh(zzjhuVar, 0, zzc());
        }
        return false;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjhx
    public byte zza(int i) {
        return this.zza[i];
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjhx
    public byte zzb(int i) {
        return this.zza[i];
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjhx
    public int zzc() {
        return this.zza.length;
    }

    public int zzd() {
        return 0;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjhx
    public void zze(byte[] bArr, int i, int i2, int i3) {
        System.arraycopy(this.zza, i, bArr, i2, i3);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjht
    public final boolean zzh(zzjhx zzjhxVar, int i, int i2) {
        if (i2 > zzjhxVar.zzc()) {
            int iZzc = zzc();
            StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 18 + String.valueOf(iZzc).length());
            sb.append("Length too large: ");
            sb.append(i2);
            sb.append(iZzc);
            throw new IllegalArgumentException(sb.toString());
        }
        int i3 = i + i2;
        if (i3 > zzjhxVar.zzc()) {
            int iZzc2 = zzjhxVar.zzc();
            int length = String.valueOf(i).length();
            StringBuilder sb2 = new StringBuilder(length + 24 + String.valueOf(i2).length() + 2 + String.valueOf(iZzc2).length());
            sb2.append("Ran off end of other: ");
            sb2.append(i);
            sb2.append(Consistents.SPLIT_DOS);
            sb2.append(i2);
            sb2.append(Consistents.SPLIT_DOS);
            sb2.append(iZzc2);
            throw new IllegalArgumentException(sb2.toString());
        }
        if (!(zzjhxVar instanceof zzjhu)) {
            return zzjhxVar.zzi(i, i3).equals(zzi(0, i2));
        }
        zzjhu zzjhuVar = (zzjhu) zzjhxVar;
        byte[] bArr = this.zza;
        byte[] bArr2 = zzjhuVar.zza;
        int iZzd = zzd() + i2;
        int iZzd2 = zzd();
        int iZzd3 = zzjhuVar.zzd() + i;
        while (iZzd2 < iZzd) {
            if (bArr[iZzd2] != bArr2[iZzd3]) {
                return false;
            }
            iZzd2++;
            iZzd3++;
        }
        return true;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjhx
    public final zzjhx zzi(int i, int i2) {
        int iZzw = zzjhx.zzw(i, i2, zzc());
        return iZzw == 0 ? zzjhx.zzb : new zzjhq(this.zza, zzd() + i, iZzw);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjhx
    public final ByteBuffer zzj() {
        return ByteBuffer.wrap(this.zza, zzd(), zzc()).asReadOnlyBuffer();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjhx
    public final void zzk(zzjhm zzjhmVar) throws IOException {
        zzjhmVar.zza(this.zza, zzd(), zzc());
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjhx
    public final int zzl(int i, int i2, int i3) {
        return zzjkh.zzc(i, this.zza, zzd() + i2, i3);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjhx
    public final zzjib zzm() {
        return zzjib.zzH(this.zza, zzd(), zzc(), true);
    }
}
