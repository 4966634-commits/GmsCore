package com.google.android.libraries.wear.companion.init.internal;

import android.content.Context;
import android.content.pm.PackageManager;
import com.google.android.gms.internal.wear_companion.zzbpj;
import com.google.android.gms.internal.wear_companion.zzcra;
import com.google.android.gms.internal.wear_companion.zzdrl;
import com.google.android.gms.internal.wear_companion.zzdrm;
import com.google.android.gms.internal.wear_companion.zzjsm;
import com.google.android.gms.internal.wear_companion.zzjss;
import com.google.android.gms.wearable.ExperienceClient;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class zzjc implements zzjsm {
    private final zziw zza;
    private final zzjss zzb;
    private final zzjss zzc;
    private final zzjss zzd;
    private final zzjss zze;
    private final zzjss zzf;

    private zzjc(zziw zziwVar, zzjss zzjssVar, zzjss zzjssVar2, zzjss zzjssVar3, zzjss zzjssVar4, zzjss zzjssVar5) {
        this.zza = zziwVar;
        this.zzb = zzjssVar;
        this.zzc = zzjssVar2;
        this.zzd = zzjssVar3;
        this.zze = zzjssVar4;
        this.zzf = zzjssVar5;
    }

    public static zzjc zza(zziw zziwVar, zzjss zzjssVar, zzjss zzjssVar2, zzjss zzjssVar3, zzjss zzjssVar4, zzjss zzjssVar5) {
        return new zzjc(zziwVar, zzjssVar, zzjssVar2, zzjssVar3, zzjssVar4, zzjssVar5);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    public final /* synthetic */ Object zzb() {
        ExperienceClient experienceClient = ((zzcra) this.zzb).zzb();
        PackageManager packageManager = ((zzc) this.zzc).zza();
        Context context = (Context) this.zzd.zzb();
        zzdrl featureFlags = ((zzdrm) this.zze).zzb();
        zzbpj eventLogger = (zzbpj) this.zzf.zzb();
        Intrinsics.checkNotNullParameter(experienceClient, "experienceClient");
        Intrinsics.checkNotNullParameter(packageManager, "packageManager");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(featureFlags, "featureFlags");
        Intrinsics.checkNotNullParameter(eventLogger, "eventLogger");
        return new com.google.android.libraries.wear.companion.experience.zzi(experienceClient, packageManager, context, featureFlags, eventLogger);
    }
}
