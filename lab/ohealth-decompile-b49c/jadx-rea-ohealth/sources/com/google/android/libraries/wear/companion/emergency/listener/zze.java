package com.google.android.libraries.wear.companion.emergency.listener;

import android.util.Log;
import com.google.android.gms.internal.wear_companion.zzbne;
import com.google.android.gms.internal.wear_companion.zzdbw;
import com.google.android.gms.internal.wear_companion.zzdsr;
import com.google.android.libraries.wear.companion.setup.status.impl.zzg;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.FlowKt;

/* loaded from: classes4.dex */
public final class zze implements zzdsr {
    private final zzdbw zza;
    private final CoroutineDispatcher zzb;
    private final zzg zzc;

    public zze(zzdbw emergencyNumberSyncClient, zzg setupStatusModel, CoroutineDispatcher backgroundDispatcher) {
        Intrinsics.checkNotNullParameter(emergencyNumberSyncClient, "emergencyNumberSyncClient");
        Intrinsics.checkNotNullParameter(setupStatusModel, "setupStatusModel");
        Intrinsics.checkNotNullParameter(backgroundDispatcher, "backgroundDispatcher");
        this.zza = emergencyNumberSyncClient;
        this.zzc = setupStatusModel;
        this.zzb = backgroundDispatcher;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdsr
    public final void zza() {
        String str = zzf.zza;
        if (Log.isLoggable(str, zzbne.zza() ? 3 : 4)) {
            Iterator<String> it = StringsKt.chunked("app starts, start syncing emergency", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.d(str, it.next());
            }
        }
        this.zza.zza();
        FlowKt.launchIn(FlowKt.onEach(this.zzc.zzb(), new zzd(this, null)), CoroutineScopeKt.CoroutineScope(this.zzb));
    }
}
