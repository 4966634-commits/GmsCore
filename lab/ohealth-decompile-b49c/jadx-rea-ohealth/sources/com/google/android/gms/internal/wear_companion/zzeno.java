package com.google.android.gms.internal.wear_companion;

import android.os.Build;
import android.os.UserHandle;
import android.util.Log;
import com.google.android.libraries.wear.common.result.Result;
import java.util.Iterator;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
public final class zzeno implements zzenj {
    private static final zzenn zza = new zzenn(null);
    private static final String zzc;
    private final zzeni zzb;

    static {
        String strZzb = zzbne.zzb("UserProfileHelper");
        zzbni.zzb(strZzb);
        zzc = strZzb;
    }

    public zzeno(zzeni userManagerWrapper) {
        Intrinsics.checkNotNullParameter(userManagerWrapper, "userManagerWrapper");
        this.zzb = userManagerWrapper;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzenj
    public final boolean zza(UserHandle user) {
        Intrinsics.checkNotNullParameter(user, "user");
        String str = zzc;
        if (Log.isLoggable(str, 4)) {
            new StringBuilder(String.valueOf(user).length() + 25);
            Objects.toString(user);
            Iterator<String> it = StringsKt.chunked("getPrivateSpace for user ".concat(String.valueOf(user)), 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.i(str, it.next());
            }
        }
        if (Build.VERSION.SDK_INT < 35) {
            return false;
        }
        try {
            zzenn zzennVar = zza;
            if (zzennVar.zza(user) < 0) {
                return false;
            }
            Object objZza = this.zzb.zza(user);
            Object objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(objZza);
            if (objM4798errorOrNullimpl != null) {
                zzennVar.zzb((Exception) objM4798errorOrNullimpl, user);
                return false;
            }
            zzenh zzenhVar = (zzenh) objZza;
            String str2 = zzc;
            if (Log.isLoggable(str2, 4)) {
                Iterator<String> it2 = StringsKt.chunked("userProperties.showInQuietMode=".concat(String.valueOf(zzenhVar.name())), 4064 - str2.length()).iterator();
                while (it2.hasNext()) {
                    Log.i(str2, it2.next());
                }
            }
            return zzenhVar == zzenh.zzc;
        } catch (Exception e) {
            String str3 = zzc;
            if (Log.isLoggable(str3, 5)) {
                Iterator<String> it3 = StringsKt.chunked("Error getting user handle's ID", 4064 - str3.length()).iterator();
                while (it3.hasNext()) {
                    Log.w(str3, it3.next(), e);
                }
            }
            return false;
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzenj
    public final boolean zzb(UserHandle user) {
        Intrinsics.checkNotNullParameter(user, "user");
        String str = zzc;
        if (Log.isLoggable(str, 4)) {
            new StringBuilder(String.valueOf(user).length() + 23);
            Objects.toString(user);
            Iterator<String> it = StringsKt.chunked("isWorkProfile for user ".concat(String.valueOf(user)), 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.i(str, it.next());
            }
        }
        try {
            zzenn zzennVar = zza;
            if (zzennVar.zza(user) < 0) {
                return false;
            }
            Object objZzb = this.zzb.zzb(user);
            Object objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(objZzb);
            if (objM4798errorOrNullimpl != null) {
                zzennVar.zzb((Exception) objM4798errorOrNullimpl, user);
                return false;
            }
            boolean zBooleanValue = ((Boolean) objZzb).booleanValue();
            String str2 = zzc;
            if (Log.isLoggable(str2, 4)) {
                StringBuilder sb = new StringBuilder(String.valueOf(zBooleanValue).length() + 17);
                sb.append("isManagedProfile=");
                sb.append(zBooleanValue);
                Iterator<String> it2 = StringsKt.chunked(sb.toString(), 4064 - str2.length()).iterator();
                while (it2.hasNext()) {
                    Log.i(str2, it2.next());
                }
            }
            return zBooleanValue;
        } catch (Exception e) {
            String str3 = zzc;
            if (Log.isLoggable(str3, 5)) {
                Iterator<String> it3 = StringsKt.chunked("Error getting user handle's ID", 4064 - str3.length()).iterator();
                while (it3.hasNext()) {
                    Log.w(str3, it3.next(), e);
                }
            }
            return false;
        }
    }
}
