package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
public final class zzcfu extends zzbhy {
    final /* synthetic */ zzcfy zza;

    public zzcfu(zzcfy zzcfyVar) {
        this.zza = zzcfyVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbhy
    public final void zzb(Set reachableNodesForCapability) {
        Intrinsics.checkNotNullParameter(reachableNodesForCapability, "reachableNodesForCapability");
        String str = zzcfz.zza;
        if (Log.isLoggable(str, 4)) {
            new StringBuilder(String.valueOf(reachableNodesForCapability).length() + 28);
            Objects.toString(reachableNodesForCapability);
            Iterator<String> it = StringsKt.chunked("onCapabilityChanged, nodes: ".concat(String.valueOf(reachableNodesForCapability)), 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.i(str, it.next());
            }
        }
        if (reachableNodesForCapability.isEmpty()) {
            this.zza.zzg();
        } else {
            this.zza.zzf();
        }
    }
}
