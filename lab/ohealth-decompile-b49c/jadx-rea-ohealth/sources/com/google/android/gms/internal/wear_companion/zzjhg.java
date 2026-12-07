package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
final class zzjhg {
    public int zza;
    public long zzb;
    public Object zzc;
    public final zzjit zzd;
    public int zze;

    public zzjhg() {
        int i = zzjit.zzb;
        int i2 = zzjhf.zza;
        this.zzd = zzjit.zza;
    }

    public static /* synthetic */ String zza(int i, int i2, byte b, String str, String str2) {
        StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + b + String.valueOf(i).length());
        sb.append(str);
        sb.append(i2);
        sb.append(str2);
        sb.append(i);
        return sb.toString();
    }

    public zzjhg(zzjit zzjitVar) {
        zzjitVar.getClass();
        this.zzd = zzjitVar;
    }
}
