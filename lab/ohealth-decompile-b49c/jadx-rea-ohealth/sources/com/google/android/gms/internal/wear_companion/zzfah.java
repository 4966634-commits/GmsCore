package com.google.android.gms.internal.wear_companion;

import android.content.ComponentName;
import android.content.Context;
import com.google.android.libraries.wear.companion.notification.service.CompanionNotificationListenerService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzfah implements zzjsm {
    private final zzjss zza;

    private zzfah(zzjss zzjssVar) {
        this.zza = zzjssVar;
    }

    public static zzfah zza(zzjss zzjssVar) {
        return new zzfah(zzjssVar);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    public final /* synthetic */ Object zzb() {
        Context context = (Context) this.zza.zzb();
        Intrinsics.checkNotNullParameter(context, "context");
        return new ComponentName(context, (Class<?>) CompanionNotificationListenerService.class);
    }
}
