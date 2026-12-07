package com.google.android.gms.internal.measurement;

import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.p4s;
import com.oplus.aiunit.vision.pwr;
import java.io.IOException;

/* loaded from: classes3.dex */
class zzik extends zzii {
    protected final byte[] zzb;

    public zzik(byte[] bArr) {
        super();
        bArr.getClass();
        this.zzb = bArr;
    }

    @Override // com.google.android.gms.internal.measurement.zzhx
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzhx) || zzb() != ((zzhx) obj).zzb()) {
            return false;
        }
        if (zzb() == 0) {
            return true;
        }
        if (!(obj instanceof zzik)) {
            return obj.equals(this);
        }
        zzik zzikVar = (zzik) obj;
        int iZza = zza();
        int iZza2 = zzikVar.zza();
        if (iZza == 0 || iZza2 == 0 || iZza == iZza2) {
            return zza(zzikVar, 0, zzb());
        }
        return false;
    }

    @Override // com.google.android.gms.internal.measurement.zzhx
    public byte zza(int i) {
        return this.zzb[i];
    }

    @Override // com.google.android.gms.internal.measurement.zzhx
    public byte zzb(int i) {
        return this.zzb[i];
    }

    public int zzc() {
        return 0;
    }

    @Override // com.google.android.gms.internal.measurement.zzhx
    public final zzhx zza(int i, int i2) {
        int iZza = zzhx.zza(0, i2, zzb());
        return iZza == 0 ? zzhx.zza : new zzib(this.zzb, zzc(), iZza);
    }

    @Override // com.google.android.gms.internal.measurement.zzhx
    public final int zzb(int i, int i2, int i3) {
        return p4s.a(i, this.zzb, zzc(), i3);
    }

    @Override // com.google.android.gms.internal.measurement.zzhx
    public int zzb() {
        return this.zzb.length;
    }

    @Override // com.google.android.gms.internal.measurement.zzhx
    public final void zza(pwr pwrVar) throws IOException {
        pwrVar.a(this.zzb, zzc(), zzb());
    }

    @Override // com.google.android.gms.internal.measurement.zzii
    public final boolean zza(zzhx zzhxVar, int i, int i2) {
        if (i2 <= zzhxVar.zzb()) {
            if (i2 <= zzhxVar.zzb()) {
                if (zzhxVar instanceof zzik) {
                    zzik zzikVar = (zzik) zzhxVar;
                    byte[] bArr = this.zzb;
                    byte[] bArr2 = zzikVar.zzb;
                    int iZzc = zzc() + i2;
                    int iZzc2 = zzc();
                    int iZzc3 = zzikVar.zzc();
                    while (iZzc2 < iZzc) {
                        if (bArr[iZzc2] != bArr2[iZzc3]) {
                            return false;
                        }
                        iZzc2++;
                        iZzc3++;
                    }
                    return true;
                }
                return zzhxVar.zza(0, i2).equals(zza(0, i2));
            }
            throw new IllegalArgumentException("Ran off end of other: 0" + Consistents.SPLIT_DOS + i2 + Consistents.SPLIT_DOS + zzhxVar.zzb());
        }
        throw new IllegalArgumentException("Length too large: " + i2 + zzb());
    }
}
