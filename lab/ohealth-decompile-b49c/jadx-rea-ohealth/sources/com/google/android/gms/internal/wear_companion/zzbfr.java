package com.google.android.gms.internal.wear_companion;

import com.oplus.aiunit.vision.jse;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
public final class zzbfr {
    private final zzbfg zza;
    private final zzbfl zzb;
    private String zzd;
    private String zze;
    private boolean zzf;
    private int zzg;
    private long zzc = -1;
    private final List zzh = new ArrayList();
    private final List zzi = new ArrayList();

    public zzbfr(zzbfg zzbfgVar, zzbfl zzbflVar) {
        this.zza = (zzbfg) jse.s(zzbfgVar);
        this.zzb = (zzbfl) jse.s(zzbflVar);
    }

    public final zzbfr zza(long j) {
        zzbfl zzbflVar = this.zzb;
        jse.y(zzbflVar == zzbfl.UPDATE || zzbflVar == zzbfl.UPDATE_SOURCE_ID_ONLY || zzbflVar == zzbfl.DELETE);
        jse.d(j >= 0);
        this.zzc = j;
        return this;
    }

    public final zzbfr zzb(String str) {
        jse.y(this.zzb == zzbfl.INSERT);
        this.zzd = (String) jse.s(str);
        return this;
    }

    public final zzbfr zzc(String str) {
        jse.y(this.zzb == zzbfl.INSERT);
        this.zze = (String) jse.s(str);
        return this;
    }

    public final zzbfr zzd(boolean z) {
        this.zzf = z;
        return this;
    }

    public final zzbfr zze(int i) {
        this.zzg = i;
        return this;
    }

    public final zzbfr zzf(zzbfe zzbfeVar) {
        this.zzh.add(zzbfeVar);
        return this;
    }

    public final zzbfr zzg(long j) {
        jse.y(this.zzb == zzbfl.UPDATE);
        this.zzi.add(Long.valueOf(j));
        return this;
    }

    public final zzbfq zzh() {
        return new zzbfq(this, null);
    }

    public final /* synthetic */ zzbfg zzi() {
        return this.zza;
    }

    public final /* synthetic */ zzbfl zzj() {
        return this.zzb;
    }

    public final /* synthetic */ long zzk() {
        return this.zzc;
    }

    public final /* synthetic */ String zzl() {
        return this.zzd;
    }

    public final /* synthetic */ String zzm() {
        return this.zze;
    }

    public final /* synthetic */ boolean zzn() {
        return this.zzf;
    }

    public final /* synthetic */ int zzo() {
        return this.zzg;
    }

    public final /* synthetic */ List zzp() {
        return this.zzh;
    }

    public final /* synthetic */ List zzq() {
        return this.zzi;
    }
}
