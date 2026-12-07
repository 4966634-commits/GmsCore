package com.google.android.gms.internal.wear_companion;

import java.io.IOException;

/* loaded from: classes3.dex */
final class zzjga extends zzjbm {
    @Override // com.google.android.gms.internal.wear_companion.zzjbm
    public final /* synthetic */ Object zza(zzjgw zzjgwVar) throws IOException {
        if (zzjgwVar.zzu() == zzjgx.zzi) {
            zzjgwVar.zzl();
            return null;
        }
        try {
            int iZzo = zzjgwVar.zzo();
            if (iZzo <= 255 && iZzo >= -128) {
                return Byte.valueOf((byte) iZzo);
            }
            String strZzs = zzjgwVar.zzs();
            StringBuilder sb = new StringBuilder(String.valueOf(iZzo).length() + 40 + strZzs.length());
            sb.append("Lossy conversion from ");
            sb.append(iZzo);
            sb.append(" to byte; at path ");
            sb.append(strZzs);
            throw new zzjba(sb.toString());
        } catch (NumberFormatException e) {
            throw new zzjba(e);
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjbm
    public final /* synthetic */ void zzb(zzjgy zzjgyVar, Object obj) throws IOException {
        if (((Number) obj) == null) {
            zzjgyVar.zzs();
        } else {
            zzjgyVar.zzq(r4.byteValue());
        }
    }
}
