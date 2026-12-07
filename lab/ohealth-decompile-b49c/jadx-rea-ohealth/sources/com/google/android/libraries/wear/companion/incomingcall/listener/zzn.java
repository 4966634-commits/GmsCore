package com.google.android.libraries.wear.companion.incomingcall.listener;

import android.os.Build;
import android.util.Log;
import com.google.android.gms.internal.wear_companion.zzbhy;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes4.dex */
public final class zzn extends zzbhy {
    final /* synthetic */ zzp zza;

    public zzn(zzp zzpVar) {
        this.zza = zzpVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbhy
    public final void zzb(Set reachableNodesForCapability) {
        Intrinsics.checkNotNullParameter(reachableNodesForCapability, "reachableNodesForCapability");
        String str = zzq.zza;
        if (Log.isLoggable(str, 4)) {
            new StringBuilder(String.valueOf(reachableNodesForCapability).length() + 28);
            Objects.toString(reachableNodesForCapability);
            Iterator<String> it = StringsKt.chunked("onCapabilityChanged, nodes: ".concat(String.valueOf(reachableNodesForCapability)), 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.i(str, it.next());
            }
        }
        if (reachableNodesForCapability.isEmpty()) {
            if (Build.VERSION.SDK_INT < 31) {
                this.zza.zzk();
            }
            this.zza.zzh();
        } else {
            if (Build.VERSION.SDK_INT < 31) {
                this.zza.zzj();
            }
            this.zza.zzi();
        }
    }
}
