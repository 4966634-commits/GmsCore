package com.google.android.gms.internal.wear_companion;

import java.io.IOException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.Request;

/* loaded from: classes3.dex */
final class zzkab {
    final String zza;
    final boolean zzb;
    private final Method zzc;
    private final HttpUrl zzd;
    private final String zze;
    private final Headers zzf;
    private final MediaType zzg;
    private final boolean zzh;
    private final boolean zzi;
    private final boolean zzj;
    private final zzjzu[] zzk;

    public zzkab(zzkaa zzkaaVar) {
        this.zzc = zzkaaVar.zzb;
        this.zzd = zzkaaVar.zza.zzb;
        this.zza = zzkaaVar.zzn;
        this.zze = zzkaaVar.zzr;
        this.zzf = zzkaaVar.zzs;
        this.zzg = zzkaaVar.zzt;
        this.zzh = zzkaaVar.zzo;
        this.zzi = zzkaaVar.zzp;
        this.zzj = zzkaaVar.zzq;
        this.zzk = zzkaaVar.zzv;
        this.zzb = zzkaaVar.zzw;
    }

    public final Request zza(Object[] objArr) throws IOException {
        zzjzu[] zzjzuVarArr = this.zzk;
        int length = objArr.length;
        int length2 = zzjzuVarArr.length;
        if (length != length2) {
            StringBuilder sb = new StringBuilder(String.valueOf(length).length() + 48 + String.valueOf(length2).length() + 1);
            sb.append("Argument count (");
            sb.append(length);
            sb.append(") doesn't match expected count (");
            sb.append(length2);
            sb.append(")");
            throw new IllegalArgumentException(sb.toString());
        }
        zzjzz zzjzzVar = new zzjzz(this.zza, this.zzd, this.zze, this.zzf, this.zzg, this.zzh, this.zzi, this.zzj);
        if (this.zzb) {
            length--;
        }
        ArrayList arrayList = new ArrayList(length);
        for (int i = 0; i < length; i++) {
            arrayList.add(objArr[i]);
            zzjzuVarArr[i].zza(zzjzzVar, objArr[i]);
        }
        return zzjzzVar.zzk().tag(zzjyo.class, new zzjyo(this.zzc, arrayList)).build();
    }
}
