package com.google.android.gms.internal.wear_companion;

import android.util.Log;

/* loaded from: classes3.dex */
public final class zzbgx {
    private static volatile zzbgy zza = new zzbgy();

    public static void zza(String str, String str2) {
        if (Log.isLoggable("DefaultContactDbWriter", 2)) {
            Log.v("DefaultContactDbWriter", str2);
        }
    }

    public static void zzb(String str, String str2, Object... objArr) {
        if (Log.isLoggable("DefaultContactDbWriter", 2)) {
            Log.v("DefaultContactDbWriter", String.format(str2, objArr));
        }
    }

    public static void zzc(String str, String str2) {
        if (Log.isLoggable("KeyHashFileTracer", 3)) {
            Log.d("KeyHashFileTracer", "Empty list of files.");
        }
    }

    public static void zzd(String str, String str2, Object... objArr) {
        if (Log.isLoggable("ContactDatabaseWriter", 3)) {
            Log.d("ContactDatabaseWriter", String.format(str2, objArr));
        }
    }

    public static void zze(String str, String str2) {
        Log.w(str, str2);
    }

    public static void zzf(String str, String str2) {
        Log.e(str, str2);
    }

    public static void zzg(String str, Throwable th, String str2) {
        Log.e(str, str2, th);
    }
}
