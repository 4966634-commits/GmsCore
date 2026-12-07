package com.google.android.gms.internal.wear_companion;

import android.content.Context;
import android.os.UserManager;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzenq implements zzjsm {
    private final zzjss zza;

    private zzenq(zzjss zzjssVar) {
        this.zza = zzjssVar;
    }

    public static zzenq zzc(zzjss zzjssVar) {
        return new zzenq(zzjssVar);
    }

    public static UserManager zzd(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService((Class<Object>) UserManager.class);
        Intrinsics.checkNotNullExpressionValue(systemService, "getSystemService(...)");
        UserManager userManager = (UserManager) systemService;
        zzjsr.zzb(userManager);
        return userManager;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    /* renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final UserManager zzb() {
        return zzd((Context) this.zza.zzb());
    }
}
