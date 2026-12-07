package com.google.android.gms.internal.wear_companion;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzfmd implements zzjsm {
    private final zzjss zza;
    private final zzjss zzb;
    private final zzjss zzc;

    private zzfmd(zzjss zzjssVar, zzjss zzjssVar2, zzjss zzjssVar3) {
        this.zza = zzjssVar;
        this.zzb = zzjssVar2;
        this.zzc = zzjssVar3;
    }

    public static zzfmd zzc(zzjss zzjssVar, zzjss zzjssVar2, zzjss zzjssVar3) {
        return new zzfmd(zzjssVar, zzjssVar2, zzjssVar3);
    }

    public static com.google.android.libraries.wear.companion.optin.permissions.zza zzd(Context appContext, zzbpj eventLogger, zzdsw invisibleActivityProvider) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(eventLogger, "eventLogger");
        Intrinsics.checkNotNullParameter(invisibleActivityProvider, "invisibleActivityProvider");
        return new zzfni(appContext, eventLogger, invisibleActivityProvider, zzfna.zzb);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    /* renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final com.google.android.libraries.wear.companion.optin.permissions.zza zzb() {
        return zzd((Context) this.zza.zzb(), (zzbpj) this.zzb.zzb(), (zzdsw) this.zzc.zzb());
    }
}
