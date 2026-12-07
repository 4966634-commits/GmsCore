package com.google.android.libraries.wear.companion.contacts.impl;

import android.util.Log;
import com.google.android.gms.internal.wear_companion.zzbhy;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes4.dex */
public final class zzbi extends zzbhy {
    final /* synthetic */ zzbj zza;

    public zzbi(zzbj zzbjVar) {
        this.zza = zzbjVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbhy
    public final void zzb(Set reachableNodesForCapability) {
        Intrinsics.checkNotNullParameter(reachableNodesForCapability, "reachableNodesForCapability");
        String str = zzbk.zza;
        if (Log.isLoggable(str, 4)) {
            new StringBuilder(String.valueOf(reachableNodesForCapability).length() + 36);
            Objects.toString(reachableNodesForCapability);
            Iterator<String> it = StringsKt.chunked("onWcsPhotoCapabilityChanged, nodes: ".concat(String.valueOf(reachableNodesForCapability)), 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.i(str, it.next());
            }
        }
        this.zza.zze.zzc(!reachableNodesForCapability.isEmpty());
    }
}
