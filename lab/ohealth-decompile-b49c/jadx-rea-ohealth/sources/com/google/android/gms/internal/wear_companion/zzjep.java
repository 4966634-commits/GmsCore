package com.google.android.gms.internal.wear_companion;

import java.io.IOException;
import java.lang.reflect.Field;

/* loaded from: classes3.dex */
abstract class zzjep {
    final String zzg;
    final Field zzh;
    final String zzi;

    public zzjep(String str, Field field) {
        this.zzg = str;
        this.zzh = field;
        this.zzi = field.getName();
    }

    public static /* synthetic */ String zzd(byte b, String str, zzjgw zzjgwVar, String str2, String str3) {
        String strZzs = zzjgwVar.zzs();
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + b + strZzs.length());
        sb.append(str2);
        sb.append(str);
        sb.append(str3);
        sb.append(strZzs);
        return sb.toString();
    }

    public abstract void zza(zzjgy zzjgyVar, Object obj) throws IllegalAccessException, IOException;

    public abstract void zzb(zzjgw zzjgwVar, int i, Object[] objArr) throws zzjav, IOException;

    public abstract void zzc(zzjgw zzjgwVar, Object obj) throws IllegalAccessException, IOException;
}
