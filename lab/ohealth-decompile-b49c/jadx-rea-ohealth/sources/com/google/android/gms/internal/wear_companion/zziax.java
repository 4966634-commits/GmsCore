package com.google.android.gms.internal.wear_companion;

import android.content.Context;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import com.google.android.libraries.wear.companion.watchfaces.database.WatchFacesPhotosDatabase;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zziax implements zzjsm {
    private final zziaw zza;
    private final zzjss zzb;
    private final zzjss zzc;

    private zziax(zziaw zziawVar, zzjss zzjssVar, zzjss zzjssVar2) {
        this.zza = zziawVar;
        this.zzb = zzjssVar;
        this.zzc = zzjssVar2;
    }

    public static zziax zza(zziaw zziawVar, zzjss zzjssVar, zzjss zzjssVar2) {
        return new zziax(zziawVar, zzjssVar, zzjssVar2);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    public final /* synthetic */ Object zzb() {
        Context context = (Context) this.zzb.zzb();
        zzdrl featureFlags = ((zzdrm) this.zzc).zzb();
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(featureFlags, "featureFlags");
        RoomDatabase.Builder builderDatabaseBuilder = Room.databaseBuilder(context, WatchFacesPhotosDatabase.class, "watch-faces-photos-database");
        builderDatabaseBuilder.enableMultiInstanceInvalidation();
        zzcyj.zza(builderDatabaseBuilder, featureFlags);
        WatchFacesPhotosDatabase watchFacesPhotosDatabase = (WatchFacesPhotosDatabase) builderDatabaseBuilder.build();
        zzjsr.zzb(watchFacesPhotosDatabase);
        return watchFacesPhotosDatabase;
    }
}
