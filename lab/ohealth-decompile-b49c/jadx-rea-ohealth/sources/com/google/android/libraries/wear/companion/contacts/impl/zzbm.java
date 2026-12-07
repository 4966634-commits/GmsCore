package com.google.android.libraries.wear.companion.contacts.impl;

import com.google.android.gms.internal.wear_companion.zzcxb;
import com.google.android.gms.internal.wear_companion.zzjom;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class zzbm {
    private zzbm() {
        throw null;
    }

    public final boolean zza(zzjom zzjomVar) {
        Intrinsics.checkNotNullParameter(zzjomVar, "<this>");
        return zzjomVar == zzjom.SYNC_FULL || zzjomVar == zzjom.SYNC_UPGRADE_FULL;
    }

    public final String zzb(zzcxb zzcxbVar) {
        Intrinsics.checkNotNullParameter(zzcxbVar, "<this>");
        if (!zza(zzcxbVar.zzb())) {
            return "/contacts3/contact/";
        }
        int i = zzbl.zza[zzcxbVar.zzf().ordinal()];
        return (i == 1 || i == 2) ? "/contacts3/full_sync_contact/" : "/contacts3/contact/";
    }

    public /* synthetic */ zzbm(DefaultConstructorMarker defaultConstructorMarker) {
    }
}
