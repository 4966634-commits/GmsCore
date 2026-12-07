package com.google.android.gms.internal.fitness;

import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.ckr;
import com.oplus.aiunit.vision.u7s;
import com.oplus.aiunit.vision.xsr;
import java.io.IOException;
import java.nio.charset.Charset;

/* loaded from: classes3.dex */
class zzgh extends zzge {
    protected final byte[] zzui;

    public zzgh(byte[] bArr) {
        bArr.getClass();
        this.zzui = bArr;
    }

    @Override // com.google.android.gms.internal.fitness.zzfx
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzfx) || size() != ((zzfx) obj).size()) {
            return false;
        }
        if (size() == 0) {
            return true;
        }
        if (!(obj instanceof zzgh)) {
            return obj.equals(this);
        }
        zzgh zzghVar = (zzgh) obj;
        int iZzax = zzax();
        int iZzax2 = zzghVar.zzax();
        if (iZzax == 0 || iZzax2 == 0 || iZzax == iZzax2) {
            return zza(zzghVar, 0, size());
        }
        return false;
    }

    @Override // com.google.android.gms.internal.fitness.zzfx
    public int size() {
        return this.zzui.length;
    }

    @Override // com.google.android.gms.internal.fitness.zzfx
    public final void zza(ckr ckrVar) throws IOException {
        ckrVar.a(this.zzui, zzay(), size());
    }

    @Override // com.google.android.gms.internal.fitness.zzfx
    public final boolean zzaw() {
        int iZzay = zzay();
        return u7s.c(this.zzui, iZzay, size() + iZzay);
    }

    public int zzay() {
        return 0;
    }

    @Override // com.google.android.gms.internal.fitness.zzfx
    public final int zzb(int i, int i2, int i3) {
        return xsr.c(i, this.zzui, zzay(), i3);
    }

    @Override // com.google.android.gms.internal.fitness.zzfx
    public final zzfx zzd(int i, int i2) {
        int iZzc = zzfx.zzc(0, i2, size());
        return iZzc == 0 ? zzfx.zzub : new zzga(this.zzui, zzay(), iZzc);
    }

    @Override // com.google.android.gms.internal.fitness.zzfx
    public byte zzj(int i) {
        return this.zzui[i];
    }

    @Override // com.google.android.gms.internal.fitness.zzfx
    public byte zzk(int i) {
        return this.zzui[i];
    }

    @Override // com.google.android.gms.internal.fitness.zzfx
    public final String zza(Charset charset) {
        return new String(this.zzui, zzay(), size(), charset);
    }

    @Override // com.google.android.gms.internal.fitness.zzge
    public final boolean zza(zzfx zzfxVar, int i, int i2) {
        if (i2 <= zzfxVar.size()) {
            if (i2 <= zzfxVar.size()) {
                if (zzfxVar instanceof zzgh) {
                    zzgh zzghVar = (zzgh) zzfxVar;
                    byte[] bArr = this.zzui;
                    byte[] bArr2 = zzghVar.zzui;
                    int iZzay = zzay() + i2;
                    int iZzay2 = zzay();
                    int iZzay3 = zzghVar.zzay();
                    while (iZzay2 < iZzay) {
                        if (bArr[iZzay2] != bArr2[iZzay3]) {
                            return false;
                        }
                        iZzay2++;
                        iZzay3++;
                    }
                    return true;
                }
                return zzfxVar.zzd(0, i2).equals(zzd(0, i2));
            }
            int size = zzfxVar.size();
            StringBuilder sb = new StringBuilder(59);
            sb.append("Ran off end of other: 0, ");
            sb.append(i2);
            sb.append(Consistents.SPLIT_DOS);
            sb.append(size);
            throw new IllegalArgumentException(sb.toString());
        }
        int size2 = size();
        StringBuilder sb2 = new StringBuilder(40);
        sb2.append("Length too large: ");
        sb2.append(i2);
        sb2.append(size2);
        throw new IllegalArgumentException(sb2.toString());
    }
}
