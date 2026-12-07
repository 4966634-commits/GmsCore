package com.google.android.libraries.wear.companion.init.internal;

import com.google.android.gms.internal.wear_companion.zzjsm;
import com.google.android.gms.internal.wear_companion.zzjsr;
import com.google.android.libraries.wear.companion.init.configuration.ContactSyncConfiguration;

/* loaded from: classes4.dex */
public final class zzja implements zzjsm {
    private final zziw zza;

    private zzja(zziw zziwVar) {
        this.zza = zziwVar;
    }

    public static zzja zzc(zziw zziwVar) {
        return new zzja(zziwVar);
    }

    public static ContactSyncConfiguration zzd(zziw zziwVar) {
        ContactSyncConfiguration contactSyncConfigurationZzd = zziwVar.zzd();
        zzjsr.zzb(contactSyncConfigurationZzd);
        return contactSyncConfigurationZzd;
    }

    public final ContactSyncConfiguration zza() {
        return zzd(this.zza);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    public final /* synthetic */ Object zzb() {
        return zzd(this.zza);
    }
}
