package com.google.android.gms.internal.wear_companion;

import android.content.Context;
import com.google.android.gms.wearable.MessageClient;
import com.google.android.gms.wearable.Wearable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzbls implements zzjsm {
    private final zzjss zza;

    private zzbls(zzjss zzjssVar) {
        this.zza = zzjssVar;
    }

    public static zzbls zza(zzjss zzjssVar) {
        return new zzbls(zzjssVar);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    public final /* synthetic */ Object zzb() {
        Context context = (Context) this.zza.zzb();
        Intrinsics.checkNotNullParameter(context, "context");
        MessageClient messageClient = Wearable.getMessageClient(context);
        zzjsr.zzb(messageClient);
        return messageClient;
    }
}
