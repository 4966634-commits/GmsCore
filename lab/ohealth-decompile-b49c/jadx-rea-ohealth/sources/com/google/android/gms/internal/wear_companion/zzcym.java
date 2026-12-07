package com.google.android.gms.internal.wear_companion;

import android.content.Context;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import com.google.android.libraries.wear.companion.database.wear.WearDatabase;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzcym implements zzjsm {
    private final zzcyk zza;
    private final zzjss zzb;
    private final zzjss zzc;

    private zzcym(zzcyk zzcykVar, zzjss zzjssVar, zzjss zzjssVar2) {
        this.zza = zzcykVar;
        this.zzb = zzjssVar;
        this.zzc = zzjssVar2;
    }

    public static zzcym zza(zzcyk zzcykVar, zzjss zzjssVar, zzjss zzjssVar2) {
        return new zzcym(zzcykVar, zzjssVar, zzjssVar2);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    public final /* synthetic */ Object zzb() {
        Context context = (Context) this.zzb.zzb();
        zzdrl featureFlags = ((zzdrm) this.zzc).zzb();
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(featureFlags, "featureFlags");
        RoomDatabase.Builder builderDatabaseBuilder = Room.databaseBuilder(context, WearDatabase.class, "wear-database");
        builderDatabaseBuilder.enableMultiInstanceInvalidation();
        builderDatabaseBuilder.addMigrations(com.google.android.libraries.wear.companion.database.wear.zzc.zza(), com.google.android.libraries.wear.companion.database.wear.zzc.zzb());
        zzcyj.zza(builderDatabaseBuilder, featureFlags);
        WearDatabase wearDatabase = (WearDatabase) builderDatabaseBuilder.build();
        zzjsr.zzb(wearDatabase);
        return wearDatabase;
    }
}
