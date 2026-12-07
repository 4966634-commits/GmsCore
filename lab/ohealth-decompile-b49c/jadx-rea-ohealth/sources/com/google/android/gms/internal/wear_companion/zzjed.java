package com.google.android.gms.internal.wear_companion;

import java.io.IOException;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes3.dex */
final class zzjed extends zzjbm {
    static final zzjed zza = new zzjed();

    private zzjed() {
    }

    private final zzjar zzd(zzjgw zzjgwVar, int i) throws IOException {
        int[] iArr = zzjec.zza;
        if (i == 0) {
            throw null;
        }
        int i2 = iArr[i - 1];
        if (i2 == 1) {
            zzjgwVar.zzc();
            return new zzjao();
        }
        if (i2 != 2) {
            return null;
        }
        zzjgwVar.zze();
        return new zzjau();
    }

    private final zzjar zzf(zzjgw zzjgwVar, int i) throws IOException {
        int[] iArr = zzjec.zza;
        if (i == 0) {
            throw null;
        }
        int i2 = iArr[i - 1];
        if (i2 == 3) {
            return new zzjax(zzjgwVar.zzj());
        }
        if (i2 == 4) {
            return new zzjax(new zzjct(zzjgwVar.zzj()));
        }
        if (i2 == 5) {
            return new zzjax(Boolean.valueOf(zzjgwVar.zzk()));
        }
        if (i2 != 6) {
            throw new IllegalStateException("Unexpected token: ".concat(String.valueOf(zzjgx.zza(i))));
        }
        zzjgwVar.zzl();
        return zzjat.zza;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjbm
    public final /* synthetic */ Object zza(zzjgw zzjgwVar) throws IOException {
        int iZzu = zzjgwVar.zzu();
        zzjar zzjarVarZzd = zzd(zzjgwVar, iZzu);
        if (zzjarVarZzd == null) {
            return zzf(zzjgwVar, iZzu);
        }
        ArrayDeque arrayDeque = new ArrayDeque();
        while (true) {
            if (zzjgwVar.zzg()) {
                String strZzi = zzjarVarZzd instanceof zzjau ? zzjgwVar.zzi() : null;
                int iZzu2 = zzjgwVar.zzu();
                zzjar zzjarVarZzd2 = zzd(zzjgwVar, iZzu2);
                zzjar zzjarVarZzf = zzjarVarZzd2 == null ? zzf(zzjgwVar, iZzu2) : zzjarVarZzd2;
                if (zzjarVarZzd instanceof zzjao) {
                    ((zzjao) zzjarVarZzd).zza(zzjarVarZzf);
                } else {
                    ((zzjau) zzjarVarZzd).zza(strZzi, zzjarVarZzf);
                }
                if (zzjarVarZzd2 != null) {
                    arrayDeque.addLast(zzjarVarZzd);
                    zzjarVarZzd = zzjarVarZzf;
                }
            } else {
                if (zzjarVarZzd instanceof zzjao) {
                    zzjgwVar.zzd();
                } else {
                    zzjgwVar.zzf();
                }
                if (arrayDeque.isEmpty()) {
                    return zzjarVarZzd;
                }
                zzjarVarZzd = (zzjar) arrayDeque.removeLast();
            }
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjbm
    /* renamed from: zzc, reason: merged with bridge method [inline-methods] */
    public final void zzb(zzjgy zzjgyVar, zzjar zzjarVar) throws IOException {
        if (zzjarVar == null || (zzjarVar instanceof zzjat)) {
            zzjgyVar.zzs();
            return;
        }
        if (zzjarVar instanceof zzjax) {
            zzjax zzjaxVar = (zzjax) zzjarVar;
            if (zzjaxVar.zzf()) {
                zzjgyVar.zzr(zzjaxVar.zzg());
                return;
            } else if (zzjaxVar.zza()) {
                zzjgyVar.zzn(zzjaxVar.zze());
                return;
            } else {
                zzjgyVar.zzm(zzjaxVar.zzb());
                return;
            }
        }
        if (zzjarVar instanceof zzjao) {
            zzjgyVar.zzh();
            Iterator it = zzjarVar.zzd().iterator();
            while (it.hasNext()) {
                zzb(zzjgyVar, (zzjar) it.next());
            }
            zzjgyVar.zzi();
            return;
        }
        if (!(zzjarVar instanceof zzjau)) {
            throw new IllegalArgumentException("Couldn't write ".concat(String.valueOf(zzjarVar.getClass())));
        }
        zzjgyVar.zzj();
        for (Map.Entry entry : zzjarVar.zzc().zzf()) {
            zzjgyVar.zzl((String) entry.getKey());
            zzb(zzjgyVar, (zzjar) entry.getValue());
        }
        zzjgyVar.zzk();
    }
}
