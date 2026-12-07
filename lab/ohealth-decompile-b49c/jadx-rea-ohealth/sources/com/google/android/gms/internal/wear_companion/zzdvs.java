package com.google.android.gms.internal.wear_companion;

import android.content.pm.PackageManager;
import android.os.BadParcelableException;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import androidx.annotation.VisibleForTesting;
import com.oplus.aiunit.vision.xh6;
import java.util.Iterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
public final class zzdvs {
    private zzdvs() {
        throw null;
    }

    public static final /* synthetic */ zzdxd zzb(zzdvs zzdvsVar, String str) {
        if (str == null) {
            str = "";
        }
        return new zzdxd(str, "", null, null, -1L, 0, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean zzf(zzdzu zzdzuVar, long j, long j2, double d, boolean z) {
        if (z != zzdzuVar.zzc()) {
            String str = zzdwk.zzu;
            if (Log.isLoggable(str, 4)) {
                boolean zZzc = zzdzuVar.zzc();
                StringBuilder sb = new StringBuilder(String.valueOf(zZzc).length() + 31 + String.valueOf(z).length());
                sb.append("playing state changed from ");
                sb.append(zZzc);
                sb.append(" to ");
                sb.append(z);
                Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.i(str, it.next());
                }
            }
            return true;
        }
        if (!xh6.a(d, zzdzuVar.zzt(), 9.999999974752427E-7d)) {
            String str2 = zzdwk.zzu;
            if (Log.isLoggable(str2, 4)) {
                float fZzt = zzdzuVar.zzt();
                StringBuilder sb2 = new StringBuilder(String.valueOf(fZzt).length() + 32 + String.valueOf(d).length());
                sb2.append("playback speed changed from ");
                sb2.append(fZzt);
                sb2.append(" to ");
                sb2.append(d);
                Iterator<String> it2 = StringsKt.chunked(sb2.toString(), 4064 - str2.length()).iterator();
                while (it2.hasNext()) {
                    Log.i(str2, it2.next());
                }
            }
            return true;
        }
        if (j != zzdzuVar.zzr() && (j == -1 || zzdzuVar.zzr() == -1)) {
            String str3 = zzdwk.zzu;
            if (Log.isLoggable(str3, 4)) {
                long jZzr = zzdzuVar.zzr();
                StringBuilder sb3 = new StringBuilder(String.valueOf(jZzr).length() + 26 + String.valueOf(j).length());
                sb3.append("position flipped from ");
                sb3.append(jZzr);
                sb3.append(" to ");
                sb3.append(j);
                Iterator<String> it3 = StringsKt.chunked(sb3.toString(), 4064 - str3.length()).iterator();
                while (it3.hasNext()) {
                    Log.i(str3, it3.next());
                }
            }
            return true;
        }
        if (j2 != zzdzuVar.zzs() && (j2 == 0 || zzdzuVar.zzs() == 0)) {
            String str4 = zzdwk.zzu;
            if (Log.isLoggable(str4, 4)) {
                long jZzs = zzdzuVar.zzs();
                StringBuilder sb4 = new StringBuilder(String.valueOf(jZzs).length() + 38 + String.valueOf(j2).length());
                sb4.append("position update time flipped from ");
                sb4.append(jZzs);
                sb4.append(" to ");
                sb4.append(j2);
                Iterator<String> it4 = StringsKt.chunked(sb4.toString(), 4064 - str4.length()).iterator();
                while (it4.hasNext()) {
                    Log.i(str4, it4.next());
                }
            }
            return true;
        }
        double dZzr = zzdzuVar.zzr();
        String str5 = zzdwk.zzu;
        if (Log.isLoggable(str5, 2)) {
            StringBuilder sb5 = new StringBuilder(String.valueOf(dZzr).length() + 17);
            sb5.append("currentPosition: ");
            sb5.append(dZzr);
            Iterator<String> it5 = StringsKt.chunked(sb5.toString(), 4064 - str5.length()).iterator();
            while (it5.hasNext()) {
                Log.v(str5, it5.next());
            }
        }
        if (zzdzuVar.zzc() && dZzr != -1.0d) {
            long jZzs2 = j2 - zzdzuVar.zzs();
            dZzr += d * jZzs2;
            String str6 = zzdwk.zzu;
            if (Log.isLoggable(str6, 2)) {
                StringBuilder sb6 = new StringBuilder(String.valueOf(dZzr).length() + 33 + String.valueOf(jZzs2).length());
                sb6.append("expectedPosition: ");
                sb6.append(dZzr);
                sb6.append(", timeElapsed: ");
                sb6.append(jZzs2);
                Iterator<String> it6 = StringsKt.chunked(sb6.toString(), 4064 - str6.length()).iterator();
                while (it6.hasNext()) {
                    Log.v(str6, it6.next());
                }
            }
        }
        double d2 = dZzr;
        boolean zA = xh6.a(j, d2, zzdwk.zzv);
        boolean z2 = !zA;
        if (zA) {
            String str7 = zzdwk.zzu;
            if (Log.isLoggable(str7, 2)) {
                Iterator<String> it7 = StringsKt.chunked("playback state not changed", 4064 - str7.length()).iterator();
                while (it7.hasNext()) {
                    Log.v(str7, it7.next());
                }
            }
        } else {
            String str8 = zzdwk.zzu;
            if (Log.isLoggable(str8, 4)) {
                StringBuilder sb7 = new StringBuilder(String.valueOf(d2).length() + 26 + String.valueOf(j).length());
                sb7.append("position changed from ");
                sb7.append(d2);
                sb7.append(" to ");
                sb7.append(j);
                Iterator<String> it8 = StringsKt.chunked(sb7.toString(), 4064 - str8.length()).iterator();
                while (it8.hasNext()) {
                    Log.i(str8, it8.next());
                }
            }
        }
        return z2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean zzg(PackageManager packageManager, String str) {
        try {
            return Intrinsics.areEqual(Build.VERSION.SDK_INT >= 30 ? packageManager.getInstallSourceInfo(str).getInstallingPackageName() : packageManager.getInstallerPackageName(str), "com.android.vending");
        } catch (PackageManager.NameNotFoundException e) {
            String str2 = zzdwk.zzu;
            if (!Log.isLoggable(str2, 5)) {
                return false;
            }
            Iterator<String> it = StringsKt.chunked("Installer not found for package ".concat(str), 4064 - str2.length()).iterator();
            while (it.hasNext()) {
                Log.w(str2, it.next(), e);
            }
            return false;
        } catch (NullPointerException e2) {
            String str3 = zzdwk.zzu;
            if (!Log.isLoggable(str3, 5)) {
                return false;
            }
            Iterator<String> it2 = StringsKt.chunked("Install source is null for package ".concat(str), 4064 - str3.length()).iterator();
            while (it2.hasNext()) {
                Log.w(str3, it2.next(), e2);
            }
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean zzh(Bundle bundle) {
        if (bundle == null) {
            return false;
        }
        try {
            bundle.isEmpty();
            return true;
        } catch (BadParcelableException e) {
            String str = zzdwk.zzu;
            if (!Log.isLoggable(str, 5)) {
                return false;
            }
            Iterator<String> it = StringsKt.chunked("Exception while unparcelling the data", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.w(str, it.next(), e);
            }
            return false;
        } catch (ClassNotFoundException e2) {
            String str2 = zzdwk.zzu;
            if (!Log.isLoggable(str2, 5)) {
                return false;
            }
            Iterator<String> it2 = StringsKt.chunked("Exception while unparcelling the data", 4064 - str2.length()).iterator();
            while (it2.hasNext()) {
                Log.w(str2, it2.next(), e2);
            }
            return false;
        }
    }

    @VisibleForTesting
    public final boolean zza(zzdzu oldMedia, String str, String str2, String str3, String str4) {
        Intrinsics.checkNotNullParameter(oldMedia, "oldMedia");
        zzdxd zzdxdVarZza = oldMedia.zza();
        String strZzb = zzdxdVarZza.zzb();
        String strZza = zzdxdVarZza.zza();
        String strZzd = zzdxdVarZza.zzd();
        String strZzg = zzdxdVarZza.zzg();
        if (!Intrinsics.areEqual(strZzb, str) && strZzb != null) {
            return true;
        }
        if (!Intrinsics.areEqual(strZza, str2) && strZza != null) {
            return true;
        }
        if (Intrinsics.areEqual(strZzd, str3) || strZzd == null) {
            return (Intrinsics.areEqual(strZzg, str4) || strZzg == null) ? false : true;
        }
        return true;
    }

    public /* synthetic */ zzdvs(DefaultConstructorMarker defaultConstructorMarker) {
    }
}
