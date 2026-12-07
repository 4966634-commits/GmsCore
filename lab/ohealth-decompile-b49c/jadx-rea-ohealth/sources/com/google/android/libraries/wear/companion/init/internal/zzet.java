package com.google.android.libraries.wear.companion.init.internal;

import com.google.android.gms.internal.wear_companion.zzcqw;
import com.google.android.gms.internal.wear_companion.zzcyk;
import com.google.android.gms.internal.wear_companion.zzdqo;
import com.google.android.gms.internal.wear_companion.zziat;
import com.google.android.gms.internal.wear_companion.zziaw;
import com.google.android.gms.internal.wear_companion.zzinu;
import com.google.android.gms.internal.wear_companion.zzjsr;

/* loaded from: classes4.dex */
public final class zzet {
    private zza zza;
    private zzcqw zzb;
    private zzdqo zzc;
    private zzcyk zzd;
    private zziw zze;
    private zzinu zzf;
    private zziat zzg;
    private zziaw zzh;

    private zzet() {
        throw null;
    }

    public final zzet zza(zza zzaVar) {
        this.zza = zzaVar;
        return this;
    }

    public final zzet zzb(zziw zziwVar) {
        this.zze = zziwVar;
        return this;
    }

    public final zzit zzc() {
        zzjsr.zzc(this.zza, zza.class);
        if (this.zzb == null) {
            this.zzb = new zzcqw();
        }
        if (this.zzc == null) {
            this.zzc = new zzdqo();
        }
        if (this.zzd == null) {
            this.zzd = new zzcyk();
        }
        zzjsr.zzc(this.zze, zziw.class);
        if (this.zzf == null) {
            this.zzf = new zzinu();
        }
        if (this.zzg == null) {
            this.zzg = new zziat();
        }
        if (this.zzh == null) {
            this.zzh = new zziaw();
        }
        return new zzhv(this.zza, this.zzb, this.zzc, this.zzd, this.zze, this.zzf, this.zzg, this.zzh);
    }

    public /* synthetic */ zzet(byte[] bArr) {
    }
}
