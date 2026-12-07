package com.google.android.gms.internal.wear_companion;

import java.io.IOException;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes3.dex */
final class zzjll implements zzjlz {
    private final zzjlg zza;
    private final zzjms zzb;
    private final boolean zzc;
    private final zzjiu zzd;

    private zzjll(zzjms zzjmsVar, zzjiu zzjiuVar, zzjlg zzjlgVar) {
        this.zzb = zzjmsVar;
        this.zzc = zzjlgVar instanceof zzjjk;
        this.zzd = zzjiuVar;
        this.zza = zzjlgVar;
    }

    public static zzjll zzh(zzjms zzjmsVar, zzjiu zzjiuVar, zzjlg zzjlgVar) {
        return new zzjll(zzjmsVar, zzjiuVar, zzjlgVar);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjlz
    public final Object zza() {
        zzjlg zzjlgVar = this.zza;
        return zzjlgVar instanceof zzjjo ? ((zzjjo) zzjlgVar).zzao() : zzjlgVar.zzaM().zzT();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjlz
    public final boolean zzb(Object obj, Object obj2) {
        if (!((zzjjo) obj).zzc.equals(((zzjjo) obj2).zzc)) {
            return false;
        }
        if (this.zzc) {
            return ((zzjjk) obj).zzb.equals(((zzjjk) obj2).zzb);
        }
        return true;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjlz
    public final int zzc(Object obj) {
        int iHashCode = ((zzjjo) obj).zzc.hashCode();
        return this.zzc ? (iHashCode * 53) + ((zzjjk) obj).zzb.zza.hashCode() : iHashCode;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjlz
    public final void zzd(Object obj, Object obj2) {
        zzjmb.zzI(this.zzb, obj, obj2);
        if (this.zzc) {
            zzjmb.zzH(this.zzd, obj, obj2);
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjlz
    public final int zze(Object obj) {
        int iZzh = ((zzjjo) obj).zzc.zzh();
        return this.zzc ? iZzh + ((zzjjk) obj).zzb.zzg() : iZzh;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjlz
    public final void zzf(Object obj, zzjni zzjniVar) throws IOException {
        Iterator itZzc = ((zzjjk) obj).zzb.zzc();
        while (itZzc.hasNext()) {
            Map.Entry entry = (Map.Entry) itZzc.next();
            zzjiy zzjiyVar = (zzjiy) entry.getKey();
            if (zzjiyVar.zzc() != zzjng.MESSAGE || zzjiyVar.zzd() || zzjiyVar.zze()) {
                throw new IllegalStateException("Found invalid MessageSet item.");
            }
            if (entry instanceof zzjkm) {
                zzjniVar.zzv(zzjiyVar.zza(), ((zzjkm) entry).zza().zzc());
            } else {
                zzjniVar.zzv(zzjiyVar.zza(), entry.getValue());
            }
        }
        ((zzjjo) obj).zzc.zzf(zzjniVar);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjlz
    public final void zzg(Object obj, zzjlu zzjluVar, zzjit zzjitVar) throws IOException {
        this.zzb.zzh(obj);
        throw null;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjlz
    public final void zzj(Object obj, byte[] bArr, int i, int i2, zzjhg zzjhgVar) throws IOException {
        zzjjo zzjjoVar = (zzjjo) obj;
        if (zzjjoVar.zzc == zzjmt.zza()) {
            zzjjoVar.zzc = zzjmt.zzb();
        }
        throw null;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjlz
    public final void zzk(Object obj) {
        this.zzb.zzj(obj);
        this.zzd.zza(obj);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjlz
    public final boolean zzl(Object obj) {
        return ((zzjjk) obj).zzb.zze();
    }
}
