package com.google.android.gms.internal.wear_companion;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import com.google.android.libraries.wear.companion.init.configuration.PhoneSwitchingConfiguration;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes3.dex */
public final class zzfro extends BroadcastReceiver {
    public static final zzfrk zza = new zzfrk(null);
    private static final String zze;
    public zzhxi zzb;
    public PhoneSwitchingConfiguration zzc;
    public zzbmi zzd;

    static {
        String strZzb = zzbne.zzb("PhoneSwitchingReceiver");
        zzbni.zzb(strZzb);
        zze = strZzb;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        zzdss zzdssVar;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        zzdsu zzdsuVar = zzdsu.zza;
        zzdsuVar.zzc();
        zzjxg zzjxgVar = (zzjxg) zzdsuVar.zza().zzH().get(zzfro.class);
        if (zzjxgVar == null || (zzdssVar = (zzdss) zzjxgVar.zzb()) == null) {
            throw new IllegalArgumentException("Invalid type");
        }
        Intrinsics.checkNotNull(zzdssVar, "null cannot be cast to non-null type com.google.android.libraries.wear.companion.inject.injector.ClassInjector<T of com.google.android.libraries.wear.companion.inject.injector.ComponentInjector.getInjector>");
        zzdssVar.zza(this);
        if (Intrinsics.areEqual(intent.getAction(), "com.google.android.gms.SOURCE_D2D_TRANSFER_FINISHED")) {
            String str = zze;
            if (Log.isLoggable(str, zzbne.zza() ? 3 : 4)) {
                Iterator<String> it = StringsKt.chunked("Received SOURCE_TRANSFER_FINISHED", 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.d(str, it.next());
                }
            }
            zzbmi zzbmiVar = this.zzd;
            if (zzbmiVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mainCoroutineDispatcher");
                zzbmiVar = null;
            }
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(zzbmiVar.zza()), null, null, new zzfrn(this, null), 3, null);
        }
    }

    public final zzhxi zza() {
        zzhxi zzhxiVar = this.zzb;
        if (zzhxiVar != null) {
            return zzhxiVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("watchApi");
        return null;
    }

    public final PhoneSwitchingConfiguration zzb() {
        PhoneSwitchingConfiguration phoneSwitchingConfiguration = this.zzc;
        if (phoneSwitchingConfiguration != null) {
            return phoneSwitchingConfiguration;
        }
        Intrinsics.throwUninitializedPropertyAccessException("phoneSwitchingConfiguration");
        return null;
    }
}
