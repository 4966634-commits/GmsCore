package com.google.android.gms.internal.wear_companion;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.StrictMode;
import java.util.Set;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzcjc {
    public static final zzcjb zza = new zzcjb(null);
    private final SharedPreferences zzb;

    public zzcjc(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
        SharedPreferences sharedPreferences = context.getSharedPreferences("COMPANION_SDK_SHARED_PREFERENCES", 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        this.zzb = sharedPreferences;
        StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
    }

    public static /* synthetic */ Set zzc(zzcjc zzcjcVar, String str, Set set, int i, Object obj) {
        Set<String> setEmptySet = SetsKt.emptySet();
        Intrinsics.checkNotNullParameter("contacts_mime_types", "key");
        Intrinsics.checkNotNullParameter(setEmptySet, "default");
        Set<String> stringSet = zzcjcVar.zzb.getStringSet("contacts_mime_types", setEmptySet);
        return stringSet == null ? setEmptySet : stringSet;
    }

    public final String zza(String key, String str) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter("", "default");
        String string = this.zzb.getString(key, "");
        return string == null ? "" : string;
    }

    public final void zzb(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        this.zzb.edit().putString(key, value).apply();
    }

    public final void zzd(String str, Set value) {
        Intrinsics.checkNotNullParameter("contacts_mime_types", "key");
        Intrinsics.checkNotNullParameter(value, "value");
        this.zzb.edit().putStringSet("contacts_mime_types", value).apply();
    }

    public final void zze(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.zzb.edit().remove(key).apply();
    }

    public final boolean zzf(String str, boolean z) {
        Intrinsics.checkNotNullParameter("WIFI_SYNC_OPTED_IN", "key");
        return this.zzb.getBoolean("WIFI_SYNC_OPTED_IN", false);
    }

    public final void zzg(String str, boolean z) {
        Intrinsics.checkNotNullParameter("WIFI_SYNC_OPTED_IN", "key");
        this.zzb.edit().putBoolean("WIFI_SYNC_OPTED_IN", true).apply();
    }

    public final long zzh(String key, long j) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.zzb.getLong(key, 0L);
    }

    public final void zzi(String key, long j) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.zzb.edit().putLong(key, j).apply();
    }
}
