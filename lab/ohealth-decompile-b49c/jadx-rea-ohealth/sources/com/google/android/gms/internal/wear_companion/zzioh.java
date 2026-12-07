package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.protogen.App;
import com.google.android.libraries.wear.protogen.manager.local.a;
import com.oplus.aiunit.vision.bxr;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzioh implements zzjsm {
    private final zzjss zza;
    private final zzjss zzb;
    private final zzjss zzc;
    private final zzjss zzd;

    private zzioh(zzjss zzjssVar, zzjss zzjssVar2, zzjss zzjssVar3, zzjss zzjssVar4) {
        this.zza = zzjssVar;
        this.zzb = zzjssVar2;
        this.zzc = zzjssVar3;
        this.zzd = zzjssVar4;
    }

    public static zzioh zza(zzjss zzjssVar, zzjss zzjssVar2, zzjss zzjssVar3, zzjss zzjssVar4) {
        return new zzioh(zzjssVar, zzjssVar2, zzjssVar3, zzjssVar4);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    public final /* synthetic */ Object zzb() {
        App hostApp = zzgaa.zzc();
        zzinn protogenCoroutineDispatcher = ((zziog) this.zzb).zzb();
        a localSettingManager = ((bxr) this.zzc).zzb();
        zziot remoteSettingManager = ((zziou) this.zzd).zzb();
        Intrinsics.checkNotNullParameter(hostApp, "hostApp");
        Intrinsics.checkNotNullParameter(protogenCoroutineDispatcher, "protogenCoroutineDispatcher");
        Intrinsics.checkNotNullParameter(localSettingManager, "localSettingManager");
        Intrinsics.checkNotNullParameter(remoteSettingManager, "remoteSettingManager");
        return new zzins(protogenCoroutineDispatcher, hostApp, localSettingManager, remoteSettingManager);
    }
}
