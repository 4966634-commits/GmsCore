package com.google.android.gms.internal.wear_companion;

import android.content.Context;
import androidx.room.Room;
import com.google.android.libraries.wear.protogen.manager.local.SettingsDatabase;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzinv implements zzjsm {
    private final zzinu zza;
    private final zzjss zzb;

    private zzinv(zzinu zzinuVar, zzjss zzjssVar) {
        this.zza = zzinuVar;
        this.zzb = zzjssVar;
    }

    public static zzinv zza(zzinu zzinuVar, zzjss zzjssVar) {
        return new zzinv(zzinuVar, zzjssVar);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    public final /* synthetic */ Object zzb() {
        Context context = (Context) this.zzb.zzb();
        Intrinsics.checkNotNullParameter(context, "context");
        SettingsDatabase settingsDatabase = (SettingsDatabase) Room.databaseBuilder(context, SettingsDatabase.class, "protogen-database").enableMultiInstanceInvalidation().build();
        zzjsr.zzb(settingsDatabase);
        return settingsDatabase;
    }
}
