package com.google.android.gms.internal.wear_companion;

import android.content.Context;
import com.google.android.gms.wearable.WearBackupClient;
import com.google.android.gms.wearable.Wearable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzcrc implements zzjsm {
    public static WearBackupClient zza(zzcqw zzcqwVar, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        WearBackupClient wearBackupClient = Wearable.getWearBackupClient(context);
        Intrinsics.checkNotNullExpressionValue(wearBackupClient, "getWearBackupClient(...)");
        zzjsr.zzb(wearBackupClient);
        return wearBackupClient;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    public final /* bridge */ /* synthetic */ Object zzb() {
        throw null;
    }
}
