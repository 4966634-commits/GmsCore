package com.google.android.gms.internal.wear_companion;

import android.annotation.SuppressLint;
import android.util.Log;
import com.google.android.gms.wearable.WifiClient;
import com.google.android.libraries.wear.common.stream.SingleValueStream;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;

@SuppressLint({"RestrictedApi"})
/* loaded from: classes3.dex */
public final class zzfnl implements zzfkk {
    public static final zzfnj zza = new zzfnj(null);
    public zzbpe zzb;
    private final zzbmi zzc;
    private final WifiClient zzd;
    private final zzcjc zze;

    public zzfnl(zzbmi mainCoroutineDispatcher, WifiClient wifiClient, zzcjc sharedPreferences) {
        Intrinsics.checkNotNullParameter(mainCoroutineDispatcher, "mainCoroutineDispatcher");
        Intrinsics.checkNotNullParameter(wifiClient, "wifiClient");
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        this.zzc = mainCoroutineDispatcher;
        this.zzd = wifiClient;
        this.zze = sharedPreferences;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzfkk
    public final boolean zza() {
        return this.zze.zzf("WIFI_SYNC_OPTED_IN", false);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzfkk
    public final SingleValueStream zzb() {
        String str = zzfnm.zza;
        if (Log.isLoggable(str, zzbne.zza() ? 3 : 4)) {
            Iterator<String> it = StringsKt.chunked("Wifi credential sync requested.", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.d(str, it.next());
            }
        }
        zzbpe zzbpeVar = new zzbpe(null);
        Intrinsics.checkNotNullParameter(zzbpeVar, "<set-?>");
        this.zzb = zzbpeVar;
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(this.zzc.zza().plus(JobKt__JobKt.Job$default((Job) null, 1, (Object) null))), null, null, new zzfnk(this, null), 3, null);
        return zzc().zzc();
    }

    public final zzbpe zzc() {
        zzbpe zzbpeVar = this.zzb;
        if (zzbpeVar != null) {
            return zzbpeVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("wifiSyncOptInStreamSource");
        return null;
    }
}
