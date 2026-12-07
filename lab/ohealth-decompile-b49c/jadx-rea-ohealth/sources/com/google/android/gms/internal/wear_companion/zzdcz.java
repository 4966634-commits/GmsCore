package com.google.android.gms.internal.wear_companion;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzdcz implements Function1 {
    final /* synthetic */ zzddj zza;
    final /* synthetic */ String zzb;

    public zzdcz(zzddj zzddjVar, String str) {
        this.zza = zzddjVar;
        this.zzb = str;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Object invoke(Object obj) {
        List profiles = (List) obj;
        Intrinsics.checkNotNullParameter(profiles, "profiles");
        this.zza.zzk(profiles, this.zzb);
        return Unit.INSTANCE;
    }
}
