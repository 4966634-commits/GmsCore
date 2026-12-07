package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import androidx.annotation.Size;
import androidx.exifinterface.media.ExifInterface;
import java.text.SimpleDateFormat;
import java.time.Instant;
import java.util.Date;
import java.util.Iterator;
import java.util.Objects;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
public final class zzdbp {
    public static final zzdbm zza = new zzdbm(null);
    public zzbhg zzb;
    public zzdbs zzc;
    private final String zzd;
    private String zze;
    private final SimpleDateFormat zzf;

    public zzdbp(@Size(max = 23, min = 1) String tag, String prefix) {
        zzdss zzdssVar;
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        String strZzb = zzbne.zzb(tag);
        zzbni.zzb(strZzb);
        this.zzd = strZzb;
        this.zze = "";
        zza(prefix);
        this.zzf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS");
        zzdsu zzdsuVar = zzdsu.zza;
        zzdsuVar.zzc();
        zzjxg zzjxgVar = (zzjxg) zzdsuVar.zza().zzH().get(zzdbp.class);
        if (zzjxgVar == null || (zzdssVar = (zzdss) zzjxgVar.zzb()) == null) {
            throw new IllegalArgumentException("Invalid type");
        }
        Intrinsics.checkNotNull(zzdssVar, "null cannot be cast to non-null type com.google.android.libraries.wear.companion.inject.injector.ClassInjector<T of com.google.android.libraries.wear.companion.inject.injector.ComponentInjector.getInjector>");
        zzdssVar.zza(this);
    }

    private final String zzm(Function0 function0) {
        String str = this.zze;
        Object objInvoke = function0.invoke();
        new StringBuilder(String.valueOf(str).length() + String.valueOf(objInvoke).length());
        Objects.toString(objInvoke);
        return String.valueOf(str).concat(String.valueOf(objInvoke));
    }

    private final String zzn(String str, String str2) {
        if (this.zzb == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clock");
        }
        String str3 = this.zzf.format(new Date(Instant.now().toEpochMilli()));
        Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
        String str4 = this.zzd;
        StringBuilder sb = new StringBuilder(String.valueOf(str3).length() + 1 + str.length() + 1 + String.valueOf(str4).length() + 2 + str2.length());
        sb.append(str3);
        sb.append(" ");
        sb.append(str);
        sb.append(" ");
        sb.append(str4);
        sb.append(": ");
        sb.append(str2);
        return sb.toString();
    }

    public final void zza(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.zze = value.length() == 0 ? "" : String.valueOf(value).concat(" ");
    }

    public final zzdbp zzb(String prefix) {
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        return zza.zza(this.zzd, prefix);
    }

    public final void zzc(Function0 msgGen) {
        Intrinsics.checkNotNullParameter(msgGen, "msgGen");
        String str = this.zzd;
        String strZzm = zzm(msgGen);
        if (Log.isLoggable(str, 6)) {
            Iterator<String> it = StringsKt.chunked(strZzm, 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.e(str, it.next());
            }
        }
        zzl().zza(zzn(ExifInterface.LONGITUDE_EAST, strZzm));
    }

    public final void zzd(Throwable thr, Function0 msgGen) {
        Intrinsics.checkNotNullParameter(thr, "thr");
        Intrinsics.checkNotNullParameter(msgGen, "msgGen");
        String str = this.zzd;
        String strZzm = zzm(msgGen);
        if (Log.isLoggable(str, 6)) {
            Iterator<String> it = StringsKt.chunked(strZzm, 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.e(str, it.next(), thr);
            }
        }
        zzl().zza(zzn(ExifInterface.LONGITUDE_EAST, strZzm));
        zzl().zza("Error throwable message: ".concat(String.valueOf(thr.getMessage())));
    }

    public final void zze(Function0 msgGen) {
        Intrinsics.checkNotNullParameter(msgGen, "msgGen");
        String str = this.zzd;
        String strZzm = zzm(msgGen);
        if (Log.isLoggable(str, 5)) {
            Iterator<String> it = StringsKt.chunked(strZzm, 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.w(str, it.next());
            }
        }
        zzl().zza(zzn(ExifInterface.LONGITUDE_WEST, strZzm));
    }

    public final void zzf(Throwable thr, Function0 msgGen) {
        Intrinsics.checkNotNullParameter(thr, "thr");
        Intrinsics.checkNotNullParameter(msgGen, "msgGen");
        String str = this.zzd;
        String strZzm = zzm(msgGen);
        if (Log.isLoggable(str, 5)) {
            Iterator<String> it = StringsKt.chunked(strZzm, 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.w(str, it.next(), thr);
            }
        }
        zzl().zza(zzn(ExifInterface.LONGITUDE_WEST, strZzm));
        zzl().zza("Warning throwable message: ".concat(String.valueOf(thr.getMessage())));
    }

    public final void zzg(Function0 msgGen) {
        Intrinsics.checkNotNullParameter(msgGen, "msgGen");
        String str = this.zzd;
        String strZzm = zzm(msgGen);
        if (Log.isLoggable(str, 4)) {
            Iterator<String> it = StringsKt.chunked(strZzm, 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.i(str, it.next());
            }
        }
        zzl().zza(zzn("I", strZzm));
    }

    public final void zzh(Throwable thr, Function0 msgGen) {
        Intrinsics.checkNotNullParameter(thr, "thr");
        Intrinsics.checkNotNullParameter(msgGen, "msgGen");
        String str = this.zzd;
        String strZzm = zzm(msgGen);
        if (Log.isLoggable(str, 4)) {
            Iterator<String> it = StringsKt.chunked(strZzm, 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.i(str, it.next(), thr);
            }
        }
        zzl().zza(zzn("I", strZzm));
        zzl().zza("Info throwable message: ".concat(String.valueOf(thr.getMessage())));
    }

    public final void zzi(Function0 msgGen) {
        Intrinsics.checkNotNullParameter(msgGen, "msgGen");
        String str = this.zzd;
        String strZzm = zzm(msgGen);
        if (Log.isLoggable(str, zzbne.zza() ? 3 : 4)) {
            Iterator<String> it = StringsKt.chunked(strZzm, 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.d(str, it.next());
            }
        }
        zzl().zza(zzn("D", strZzm));
    }

    public final void zzj(Function0 msgGen) {
        Intrinsics.checkNotNullParameter(msgGen, "msgGen");
        String str = this.zzd;
        String strZzm = zzm(msgGen);
        if (Log.isLoggable(str, 3)) {
            Iterator<String> it = StringsKt.chunked(strZzm, 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.d(str, it.next());
            }
        }
        zzl().zza(zzn("D", strZzm));
    }

    public final void zzk(Function0 msgGen) {
        Intrinsics.checkNotNullParameter(msgGen, "msgGen");
        String str = this.zzd;
        String strZzm = zzm(msgGen);
        if (Log.isLoggable(str, 2)) {
            Iterator<String> it = StringsKt.chunked(strZzm, 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.v(str, it.next());
            }
        }
        zzl().zza(zzn(ExifInterface.GPS_MEASUREMENT_INTERRUPTED, strZzm));
    }

    public final zzdbs zzl() {
        zzdbs zzdbsVar = this.zzc;
        if (zzdbsVar != null) {
            return zzdbsVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("dumpLogger");
        return null;
    }
}
