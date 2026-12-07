package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.settings.notifications.App;
import com.google.android.libraries.wear.companion.settings.notifications.AppMuteState;
import com.google.android.libraries.wear.companion.settings.notifications.NotificationMuteState;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;

/* loaded from: classes3.dex */
public final class zzgax extends zzgao {
    private final CoroutineDispatcher zzb;

    public zzgax(CoroutineDispatcher dispatcher) {
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        this.zzb = dispatcher;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzgao
    public final /* synthetic */ Object zzi(zzgab appKey) {
        Intrinsics.checkNotNullParameter(appKey, "appKey");
        return appKey;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzgao
    public final /* synthetic */ Object zzj(zzgct zzgctVar, Object obj) {
        Intrinsics.checkNotNullParameter(zzgctVar, "new");
        return zzgctVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzgao
    public final /* synthetic */ NotificationMuteState zzk(Object obj, Object obj2) {
        zzgab key = (zzgab) obj;
        zzgct muteData = (zzgct) obj2;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(muteData, "muteData");
        App appZza = muteData.zza();
        boolean z = true;
        if (!zza().contains(key) && zzgcp.zza.zzd(muteData.zza().getDefaultNotificationPermission())) {
            z = false;
        }
        return new zzgaw(new AppMuteState(appZza, z), this.zzb);
    }
}
