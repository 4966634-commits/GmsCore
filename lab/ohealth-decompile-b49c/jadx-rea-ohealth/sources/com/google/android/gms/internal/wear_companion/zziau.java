package com.google.android.gms.internal.wear_companion;

import android.content.Context;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import com.google.android.libraries.wear.companion.watchfaces.database.StyleSchemaDatabase;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zziau implements zzjsm {
    private final zziat zza;
    private final zzjss zzb;
    private final zzjss zzc;

    private zziau(zziat zziatVar, zzjss zzjssVar, zzjss zzjssVar2) {
        this.zza = zziatVar;
        this.zzb = zzjssVar;
        this.zzc = zzjssVar2;
    }

    public static zziau zza(zziat zziatVar, zzjss zzjssVar, zzjss zzjssVar2) {
        return new zziau(zziatVar, zzjssVar, zzjssVar2);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    public final /* synthetic */ Object zzb() {
        Context context = (Context) this.zzb.zzb();
        zzdrl featureFlags = ((zzdrm) this.zzc).zzb();
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(featureFlags, "featureFlags");
        RoomDatabase.Builder builderDatabaseBuilder = Room.databaseBuilder(context, StyleSchemaDatabase.class, "style-schema-database");
        builderDatabaseBuilder.enableMultiInstanceInvalidation();
        zzcyj.zza(builderDatabaseBuilder, featureFlags);
        StyleSchemaDatabase styleSchemaDatabase = (StyleSchemaDatabase) builderDatabaseBuilder.build();
        zzjsr.zzb(styleSchemaDatabase);
        return styleSchemaDatabase;
    }
}
