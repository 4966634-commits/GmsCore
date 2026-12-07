package com.google.android.gms.internal.wear_companion;

import com.google.common.collect.ImmutableList;
import com.oplus.aiunit.vision.f98;

/* loaded from: classes3.dex */
final class zzbcd extends zzbck {
    private String zza;
    private boolean zzb;
    private Class zzc;
    private boolean zzd;
    private ImmutableList zze;
    private ImmutableList zzf;
    private f98 zzg;
    private zzbcl zzh;
    private byte zzi;
    private int zzj;

    @Override // com.google.android.gms.internal.wear_companion.zzbck
    public final zzbck zza(String str) {
        this.zza = str;
        return this;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbck
    public final zzbck zzb(boolean z) {
        this.zzb = z;
        this.zzi = (byte) (this.zzi | 1);
        return this;
    }

    public final zzbck zzc(Class cls) {
        this.zzc = cls;
        return this;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbck
    public final zzbck zzd(boolean z) {
        this.zzd = z;
        this.zzi = (byte) (this.zzi | 2);
        return this;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbck
    public final zzbck zze(zzm... zzmVarArr) {
        this.zze = ImmutableList.copyOf(zzmVarArr);
        return this;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbck
    public final zzbck zzf(zzm... zzmVarArr) {
        this.zzf = ImmutableList.copyOf(zzmVarArr);
        return this;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbck
    public final zzbck zzg(f98 f98Var) {
        this.zzg = f98Var;
        return this;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbck
    public final zzbck zzh(zzbcl zzbclVar) {
        this.zzh = zzbclVar;
        return this;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbck
    public final zzbcm zzi() {
        String str;
        Class cls;
        int i;
        ImmutableList immutableList;
        ImmutableList immutableList2;
        if (this.zzi == 3 && (str = this.zza) != null && (cls = this.zzc) != null && (i = this.zzj) != 0 && (immutableList = this.zze) != null && (immutableList2 = this.zzf) != null) {
            return new zzbce(str, this.zzb, cls, i, this.zzd, immutableList, immutableList2, null, this.zzg, this.zzh, null);
        }
        StringBuilder sb = new StringBuilder();
        if (this.zza == null) {
            sb.append(" path");
        }
        if ((this.zzi & 1) == 0) {
            sb.append(" isPathPrefix");
        }
        if (this.zzc == null) {
            sb.append(" payloadType");
        }
        if (this.zzj == 0) {
            sb.append(" autoSyncSchedule");
        }
        if ((this.zzi & 2) == 0) {
            sb.append(" isOnDemandRefreshSupported");
        }
        if (this.zze == null) {
            sb.append(" readers");
        }
        if (this.zzf == null) {
            sb.append(" writers");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbck
    public final zzbck zzj(int i) {
        if (i == 0) {
            throw new NullPointerException("Null autoSyncSchedule");
        }
        this.zzj = i;
        return this;
    }
}
