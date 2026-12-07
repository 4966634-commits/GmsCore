package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.watchfaces.database.WatchFacesPhotosDatabase;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zziay implements zzjsm {
    private final zziaw zza;
    private final zzjss zzb;

    private zziay(zziaw zziawVar, zzjss zzjssVar) {
        this.zza = zziawVar;
        this.zzb = zzjssVar;
    }

    public static zziay zzc(zziaw zziawVar, zzjss zzjssVar) {
        return new zziay(zziawVar, zzjssVar);
    }

    public static com.google.android.libraries.wear.companion.watchfaces.database.zzp zzd(zziaw zziawVar, WatchFacesPhotosDatabase watchFacesPhotosDatabase) {
        Intrinsics.checkNotNullParameter(watchFacesPhotosDatabase, "watchFacesPhotosDatabase");
        com.google.android.libraries.wear.companion.watchfaces.database.zzp zzpVarZza = watchFacesPhotosDatabase.zza();
        zzjsr.zzb(zzpVarZza);
        return zzpVarZza;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    /* renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final com.google.android.libraries.wear.companion.watchfaces.database.zzp zzb() {
        return zzd(this.zza, (WatchFacesPhotosDatabase) this.zzb.zzb());
    }
}
