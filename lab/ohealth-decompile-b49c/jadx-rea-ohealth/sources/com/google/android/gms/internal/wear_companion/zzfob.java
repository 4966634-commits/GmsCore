package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
public final class zzfob extends zzbhy {
    final /* synthetic */ zzfod zza;

    public zzfob(zzfod zzfodVar) {
        this.zza = zzfodVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbhy
    public final void zzb(Set reachableNodesForCapability) {
        Intrinsics.checkNotNullParameter(reachableNodesForCapability, "reachableNodesForCapability");
        String str = zzfoe.zza;
        if (Log.isLoggable(str, 4)) {
            new StringBuilder(String.valueOf(reachableNodesForCapability).length() + 28);
            Objects.toString(reachableNodesForCapability);
            Iterator<String> it = StringsKt.chunked("onCapabilityChanged, nodes: ".concat(String.valueOf(reachableNodesForCapability)), 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.i(str, it.next());
            }
        }
        boolean z = !reachableNodesForCapability.isEmpty();
        zzfod zzfodVar = this.zza;
        if (Intrinsics.areEqual(zzfodVar.zzi, Boolean.valueOf(z))) {
            return;
        }
        String str2 = zzfoe.zza;
        if (Log.isLoggable(str2, 4)) {
            Boolean bool = zzfodVar.zzi;
            StringBuilder sb = new StringBuilder(String.valueOf(bool).length() + 32 + String.valueOf(z).length());
            sb.append("Capability changed, old: ");
            sb.append(bool);
            sb.append(", new: ");
            sb.append(z);
            Iterator<String> it2 = StringsKt.chunked(sb.toString(), 4064 - str2.length()).iterator();
            while (it2.hasNext()) {
                Log.i(str2, it2.next());
            }
        }
        zzfodVar.zzi = Boolean.valueOf(z);
        zzfodVar.zzh();
    }
}
