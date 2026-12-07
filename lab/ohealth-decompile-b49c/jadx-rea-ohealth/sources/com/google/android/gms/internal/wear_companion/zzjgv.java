package com.google.android.gms.internal.wear_companion;

import java.io.IOException;

/* loaded from: classes3.dex */
final class zzjgv extends zzjcs {
    @Override // com.google.android.gms.internal.wear_companion.zzjcs
    public final void zza(zzjgw zzjgwVar) throws IOException {
        int i;
        int iZzh = zzjgwVar.zza;
        if (iZzh == 0) {
            iZzh = zzjgwVar.zzh();
        }
        if (iZzh == 13) {
            i = 9;
        } else if (iZzh == 12) {
            i = 8;
        } else {
            if (iZzh != 14) {
                throw zzjgwVar.zzt("a name");
            }
            i = 10;
        }
        zzjgwVar.zza = i;
    }
}
