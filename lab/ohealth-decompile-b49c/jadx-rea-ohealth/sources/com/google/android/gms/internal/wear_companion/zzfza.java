package com.google.android.gms.internal.wear_companion;

import android.content.Context;
import com.google.android.gms.activeunlock.ActiveUnlock;
import com.google.android.gms.activeunlock.SettingsClient;
import com.google.android.gms.activeunlock.internal.InternalSettingsClient;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzfza implements zzjsm {
    public static SettingsClient zza(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        InternalSettingsClient settingsClient = ActiveUnlock.getSettingsClient(context);
        zzjsr.zzb(settingsClient);
        return settingsClient;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    public final /* bridge */ /* synthetic */ Object zzb() {
        throw null;
    }
}
