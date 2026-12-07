package com.google.android.gms.internal.wearable_oem;

/* loaded from: classes3.dex */
final class zzbk {
    public int zza;
    public long zzb;
    public Object zzc;
    public final zzce zzd;
    public int zze;

    public zzbk() {
        int i = zzce.zzb;
        int i2 = zzbj.zza;
        this.zzd = zzce.zza;
    }

    public static /* synthetic */ String zza(int i, int i2, byte b, String str, String str2) {
        StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + b + String.valueOf(i).length());
        sb.append(str);
        sb.append(i2);
        sb.append(str2);
        sb.append(i);
        return sb.toString();
    }

    public zzbk(zzce zzceVar) {
        zzceVar.getClass();
        this.zzd = zzceVar;
    }
}
