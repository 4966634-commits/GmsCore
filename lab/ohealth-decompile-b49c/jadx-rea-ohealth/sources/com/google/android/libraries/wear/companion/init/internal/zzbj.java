package com.google.android.libraries.wear.companion.init.internal;

import com.google.android.gms.internal.wear_companion.zzcqw;
import com.google.android.gms.internal.wear_companion.zzcyk;
import com.google.android.gms.internal.wear_companion.zzczr;
import com.google.android.gms.internal.wear_companion.zzdqo;
import com.google.android.gms.internal.wear_companion.zziat;
import com.google.android.gms.internal.wear_companion.zziaw;
import com.google.android.gms.internal.wear_companion.zzinu;
import com.google.android.gms.internal.wear_companion.zzjsr;

/* loaded from: classes4.dex */
public final class zzbj {
    private zza zza;
    private zzcqw zzb;
    private zzczr zzc;
    private zzcyk zzd;
    private zzinu zze;
    private zziw zzf;
    private zzdqo zzg;
    private zziat zzh;
    private zziaw zzi;

    private zzbj() {
        throw null;
    }

    public final zzbj zza(zza zzaVar) {
        this.zza = zzaVar;
        return this;
    }

    public final zzbj zzb(zziw zziwVar) {
        this.zzf = zziwVar;
        return this;
    }

    public final zze zzc() {
        zzjsr.zzc(this.zza, zza.class);
        if (this.zzb == null) {
            this.zzb = new zzcqw();
        }
        if (this.zzc == null) {
            this.zzc = new zzczr();
        }
        if (this.zzd == null) {
            this.zzd = new zzcyk();
        }
        if (this.zze == null) {
            this.zze = new zzinu();
        }
        zzjsr.zzc(this.zzf, zziw.class);
        if (this.zzg == null) {
            this.zzg = new zzdqo();
        }
        if (this.zzh == null) {
            this.zzh = new zziat();
        }
        if (this.zzi == null) {
            this.zzi = new zziaw();
        }
        return new zzbg(this.zza, this.zzb, this.zzc, this.zzd, this.zze, this.zzf, this.zzg, this.zzh, this.zzi);
    }

    public /* synthetic */ zzbj(byte[] bArr) {
    }
}
