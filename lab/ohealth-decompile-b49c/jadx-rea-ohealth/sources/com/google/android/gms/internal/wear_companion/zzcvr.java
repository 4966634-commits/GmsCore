package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.libraries.wear.companion.watch.WatchApi;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes3.dex */
public final class zzcvr implements zzdsr {
    private final CoroutineDispatcher zza;
    private final WatchApi zzb;
    private final zzcwp zzc;
    private final zzfyj zzd;
    private final zzdrl zze;

    public zzcvr(zzdrl featureFlags, CoroutineDispatcher mainCoroutineDispatcher, WatchApi watchApi, zzcwp consentManager, zzfyj rowLe) {
        Intrinsics.checkNotNullParameter(featureFlags, "featureFlags");
        Intrinsics.checkNotNullParameter(mainCoroutineDispatcher, "mainCoroutineDispatcher");
        Intrinsics.checkNotNullParameter(watchApi, "watchApi");
        Intrinsics.checkNotNullParameter(consentManager, "consentManager");
        Intrinsics.checkNotNullParameter(rowLe, "rowLe");
        this.zze = featureFlags;
        this.zza = mainCoroutineDispatcher;
        this.zzb = watchApi;
        this.zzc = consentManager;
        this.zzd = rowLe;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdsr
    public final void zza() {
        if (this.zzd.zza()) {
            String str = zzcvs.zza;
            if (zzbne.zza() ? Log.isLoggable(str, 3) : Log.isLoggable(str, 4)) {
                Iterator<String> it = StringsKt.chunked("Consent per watch feature not enabled.", 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.d(str, it.next());
                }
                return;
            }
            return;
        }
        String str2 = zzcvs.zza;
        if (Log.isLoggable(str2, 4)) {
            Iterator<String> it2 = StringsKt.chunked("Starting consent per watch migration listener.", 4064 - str2.length()).iterator();
            while (it2.hasNext()) {
                Log.i(str2, it2.next());
            }
        }
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(this.zza), null, null, new zzcvq(this, null), 3, null);
    }
}
