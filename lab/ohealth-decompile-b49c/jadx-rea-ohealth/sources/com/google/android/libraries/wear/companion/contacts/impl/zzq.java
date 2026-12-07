package com.google.android.libraries.wear.companion.contacts.impl;

import com.google.android.gms.internal.wear_companion.zzbhy;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class zzq extends zzbhy {
    final /* synthetic */ zzr zza;

    public zzq(zzr zzrVar) {
        this.zza = zzrVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbhy
    public final void zzb(Set reachableNodesForCapability) {
        Intrinsics.checkNotNullParameter(reachableNodesForCapability, "reachableNodesForCapability");
        this.zza.zzi();
    }
}
