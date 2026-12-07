package com.google.android.gms.internal.wear_companion;

import android.content.Context;
import android.net.ConnectivityManager;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzeoh implements zzjsm {
    private final zzjss zza;

    private zzeoh(zzjss zzjssVar) {
        this.zza = zzjssVar;
    }

    public static zzeoh zzc(zzjss zzjssVar) {
        return new zzeoh(zzjssVar);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    /* renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final ConnectivityManager zzb() {
        Context applicationContext = (Context) this.zza.zzb();
        Intrinsics.checkNotNullParameter(applicationContext, "applicationContext");
        Object systemService = applicationContext.getSystemService((Class<Object>) ConnectivityManager.class);
        Intrinsics.checkNotNullExpressionValue(systemService, "getSystemService(...)");
        ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
        zzjsr.zzb(connectivityManager);
        return connectivityManager;
    }
}
