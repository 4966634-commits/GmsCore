package com.google.android.gms.internal.wear_companion;

import android.content.Context;
import com.google.common.collect.ImmutableList;

/* loaded from: classes3.dex */
public final class zzbhr {
    public static final zzbhr zza;
    public static final zzbhr zzb;
    public static final zzbhr zzc;
    private final boolean zzd;
    private final ImmutableList zze;
    private final ImmutableList zzf;

    static {
        byte[] bArr = null;
        zzbhq zzbhqVar = new zzbhq(bArr);
        zzbhqVar.zzb();
        zza = zzbhqVar.zzd();
        zzbhq zzbhqVar2 = new zzbhq(bArr);
        zzbhqVar2.zzb();
        zzbhqVar2.zzc(new zzbhp());
        zzb = zzbhqVar2.zzd();
        zzbhq zzbhqVar3 = new zzbhq(bArr);
        zzbhqVar3.zza();
        zzc = zzbhqVar3.zzd();
    }

    public /* synthetic */ zzbhr(boolean z, boolean z2, ImmutableList immutableList, ImmutableList immutableList2, byte[] bArr) {
        this.zzd = z;
        this.zze = immutableList;
        this.zzf = immutableList2;
    }

    public final /* synthetic */ boolean zza() {
        return this.zzd;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ int zzb(Context context, zzbht zzbhtVar) {
        ImmutableList immutableList = this.zze;
        int size = immutableList.size();
        int i = 0;
        while (i < size) {
            zzbhv zzbhvVar = (zzbhv) immutableList.get(i);
            boolean z = this.zzd;
            int[] iArr = zzbhm.zza;
            int iZza = zzbhvVar.zza(context, zzbhtVar, z);
            int i2 = iZza - 1;
            if (iZza == 0) {
                throw null;
            }
            int i3 = iArr[i2];
            i++;
            if (i3 == 1) {
                return zzbhu.zza;
            }
            if (i3 == 2) {
                return zzbhu.zzb;
            }
        }
        return zzbhu.zzc;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ int zzc(Context context, String str) {
        ImmutableList immutableList = this.zzf;
        int size = immutableList.size();
        int i = 0;
        while (i < size) {
            zzbhl zzbhlVar = (zzbhl) immutableList.get(i);
            boolean z = this.zzd;
            int[] iArr = zzbhm.zza;
            int iZza = zzbhlVar.zza(context, str, z);
            int i2 = iZza - 1;
            if (iZza == 0) {
                throw null;
            }
            int i3 = iArr[i2];
            i++;
            if (i3 == 1) {
                return zzbhu.zza;
            }
            if (i3 == 2) {
                return zzbhu.zzb;
            }
        }
        return zzbhu.zzc;
    }
}
