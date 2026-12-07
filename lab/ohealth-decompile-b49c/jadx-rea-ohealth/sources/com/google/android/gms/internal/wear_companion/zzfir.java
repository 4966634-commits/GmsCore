package com.google.android.gms.internal.wear_companion;

import android.text.TextUtils;
import com.google.android.libraries.wear.companion.odsa.log.OdsaLog;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes3.dex */
public class zzfir {
    public static String zza(String str, boolean z) {
        if (str == null || TextUtils.isEmpty(str)) {
            return str;
        }
        if (!z || str.length() <= 4) {
            return "xxxx";
        }
        return String.valueOf(new String(new char[str.length() - 4]).replace("\u0000", "x")).concat(String.valueOf(str.substring(str.length() - 4)));
    }

    public static String zzb(zzfjy zzfjyVar) {
        String strZza;
        try {
            strZza = zzfjyVar.zza();
        } catch (SecurityException unused) {
            OdsaLog.e("Device Id Security Exception");
            strZza = null;
        }
        return strZza == null ? "" : strZza;
    }

    public static String zzc(zzfjy zzfjyVar) throws IllegalAccessException, NoSuchMethodException, IllegalArgumentException, InvocationTargetException {
        String strZzb;
        try {
            strZzb = zzfjyVar.zzb();
        } catch (SecurityException unused) {
            OdsaLog.e("Subscriber Id Security Exception");
            strZzb = null;
        }
        return strZzb == null ? "" : strZzb;
    }

    public static String zzd(zzfjy zzfjyVar) {
        String strZzf;
        try {
            strZzf = zzfjyVar.zzf();
        } catch (SecurityException unused) {
            OdsaLog.e("ICCID Security Exception");
            strZzf = null;
        }
        return strZzf == null ? "" : strZzf;
    }
}
