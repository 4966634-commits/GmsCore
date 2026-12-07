package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzitf extends zzitg {
    private final zzite zza;
    private final String zzb;

    private zzitf(zziqu zziquVar, int i, zzite zziteVar) {
        super(zziquVar, i);
        this.zza = zziteVar;
        StringBuilder sb = new StringBuilder("%");
        zziquVar.zzl(sb);
        sb.append(true != zziquVar.zzk() ? 't' : 'T');
        sb.append(zziteVar.zzb());
        this.zzb = sb.toString();
    }

    public static zzitg zza(zzite zziteVar, zziqu zziquVar, int i) {
        return new zzitf(zziquVar, i, zziteVar);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzitg
    public final void zzb(zzith zzithVar, Object obj) {
        zzithVar.zzd(obj, this.zza, zzd());
    }
}
