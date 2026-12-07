package com.google.android.gms.internal.wear_companion;

import java.io.IOException;
import java.util.BitSet;

/* loaded from: classes3.dex */
final class zzjfs extends zzjbm {
    @Override // com.google.android.gms.internal.wear_companion.zzjbm
    public final /* synthetic */ Object zza(zzjgw zzjgwVar) throws IOException, NumberFormatException {
        BitSet bitSet = new BitSet();
        zzjgwVar.zzc();
        int iZzu = zzjgwVar.zzu();
        int i = 0;
        while (iZzu != zzjgx.zzb) {
            int[] iArr = zzjfx.zza;
            int i2 = iZzu - 1;
            if (iZzu == 0) {
                throw null;
            }
            int i3 = iArr[i2];
            if (i3 == 1 || i3 == 2) {
                int iZzo = zzjgwVar.zzo();
                if (iZzo == 0) {
                    continue;
                } else {
                    if (iZzo != 1) {
                        String strZzs = zzjgwVar.zzs();
                        StringBuilder sb = new StringBuilder(String.valueOf(iZzo).length() + 48 + strZzs.length());
                        sb.append("Invalid bitset value ");
                        sb.append(iZzo);
                        sb.append(", expected 0 or 1; at path ");
                        sb.append(strZzs);
                        throw new zzjba(sb.toString());
                    }
                    bitSet.set(i);
                }
            } else {
                if (i3 != 3) {
                    String strZza = zzjgx.zza(iZzu);
                    String strZzr = zzjgwVar.zzr();
                    StringBuilder sb2 = new StringBuilder(String.valueOf(strZza).length() + 37 + strZzr.length());
                    sb2.append("Invalid bitset value type: ");
                    sb2.append(strZza);
                    sb2.append("; at path ");
                    sb2.append(strZzr);
                    throw new zzjba(sb2.toString());
                }
                if (zzjgwVar.zzk()) {
                    bitSet.set(i);
                }
            }
            i++;
            iZzu = zzjgwVar.zzu();
        }
        zzjgwVar.zzd();
        return bitSet;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjbm
    public final /* synthetic */ void zzb(zzjgy zzjgyVar, Object obj) throws IOException {
        BitSet bitSet = (BitSet) obj;
        zzjgyVar.zzh();
        int length = bitSet.length();
        for (int i = 0; i < length; i++) {
            zzjgyVar.zzq(bitSet.get(i) ? 1L : 0L);
        }
        zzjgyVar.zzi();
    }
}
