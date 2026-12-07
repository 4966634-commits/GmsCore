package com.google.android.gms.internal.wear_companion;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzijb implements zzjsm {
    private final zzjss zza;
    private final zzjss zzb;
    private final zzjss zzc;
    private final zzjss zzd;

    private zzijb(zzjss zzjssVar, zzjss zzjssVar2, zzjss zzjssVar3, zzjss zzjssVar4) {
        this.zza = zzjssVar;
        this.zzb = zzjssVar2;
        this.zzc = zzjssVar3;
        this.zzd = zzjssVar4;
    }

    public static zzijb zzc(zzjss zzjssVar, zzjss zzjssVar2, zzjss zzjssVar3, zzjss zzjssVar4) {
        return new zzijb(zzjssVar, zzjssVar2, zzjssVar3, zzjssVar4);
    }

    public static zziiv zzd(Context appContext, com.google.android.libraries.wear.companion.watchfaces.database.zzp watchFacePhotosDao, zziiu watchFacesPhotosExtractor, zzdrl featureFlags) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(watchFacePhotosDao, "watchFacePhotosDao");
        Intrinsics.checkNotNullParameter(watchFacesPhotosExtractor, "watchFacesPhotosExtractor");
        Intrinsics.checkNotNullParameter(featureFlags, "featureFlags");
        return new zziit(appContext, watchFacePhotosDao, watchFacesPhotosExtractor, featureFlags);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    /* renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final zziiv zzb() {
        return zzd((Context) this.zza.zzb(), ((zziay) this.zzb).zzb(), ((zziig) this.zzc).zzb(), ((zzdrm) this.zzd).zzb());
    }
}
