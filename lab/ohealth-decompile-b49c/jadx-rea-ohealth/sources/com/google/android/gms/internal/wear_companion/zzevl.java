package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.init.configuration.ISdkConfiguration;
import com.google.android.libraries.wear.companion.notification.handler.NotificationHandler;

/* loaded from: classes3.dex */
public final class zzevl implements zzjsm {
    private final zzjss zza;

    private zzevl(zzjss zzjssVar) {
        this.zza = zzjssVar;
    }

    public static zzevl zzc(zzjss zzjssVar) {
        return new zzevl(zzjssVar);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    /* renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final NotificationHandler zzb() {
        return zzevk.zza.zza((ISdkConfiguration) this.zza.zzb());
    }
}
