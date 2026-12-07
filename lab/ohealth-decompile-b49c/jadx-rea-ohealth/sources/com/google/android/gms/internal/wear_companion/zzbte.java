package com.google.android.gms.internal.wear_companion;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.util.Log;
import androidx.core.content.pm.PackageInfoCompat;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
public final class zzbte {
    private static final String zza;

    static {
        String strZzb = zzbne.zzb("AssistantCondition");
        zzbni.zzb(strZzb);
        zza = strZzb;
    }

    public static final boolean zza(PackageManager packageManager) {
        Intrinsics.checkNotNullParameter(packageManager, "<this>");
        try {
            PackageInfo packageInfoZzd = zzd(packageManager);
            ApplicationInfo applicationInfo = packageInfoZzd.applicationInfo;
            if (applicationInfo != null && applicationInfo.enabled) {
                if (PackageInfoCompat.getLongVersionCode(packageInfoZzd) >= 301195453) {
                    return true;
                }
            }
            return false;
        } catch (PackageManager.NameNotFoundException unused) {
            String str = zza;
            if (Log.isLoggable(str, 6)) {
                Iterator<String> it = StringsKt.chunked("agsa package not found", 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.e(str, it.next());
                }
            }
            return false;
        }
    }

    public static final String zzb(PackageManager packageManager) {
        Intrinsics.checkNotNullParameter(packageManager, "<this>");
        try {
            String str = zzd(packageManager).versionName;
            return str == null ? "" : str;
        } catch (PackageManager.NameNotFoundException unused) {
            String str2 = zza;
            if (Log.isLoggable(str2, 6)) {
                Iterator<String> it = StringsKt.chunked("agsa package not found", 4064 - str2.length()).iterator();
                while (it.hasNext()) {
                    Log.e(str2, it.next());
                }
            }
            return "";
        }
    }

    public static final boolean zzc(zzgzz zzgzzVar) {
        Intrinsics.checkNotNullParameter(zzgzzVar, "<this>");
        return zzgzzVar.zzX().contains(zzakr.PRELOADED_ASSISTANT);
    }

    public static final PackageInfo zzd(PackageManager packageManager) throws PackageManager.NameNotFoundException {
        Intrinsics.checkNotNullParameter(packageManager, "<this>");
        if (Build.VERSION.SDK_INT >= 33) {
            PackageInfo packageInfo = packageManager.getPackageInfo("com.google.android.googlequicksearchbox", PackageManager.PackageInfoFlags.of(0L));
            Intrinsics.checkNotNull(packageInfo);
            return packageInfo;
        }
        PackageInfo packageInfo2 = packageManager.getPackageInfo("com.google.android.googlequicksearchbox", 0);
        Intrinsics.checkNotNull(packageInfo2);
        return packageInfo2;
    }
}
