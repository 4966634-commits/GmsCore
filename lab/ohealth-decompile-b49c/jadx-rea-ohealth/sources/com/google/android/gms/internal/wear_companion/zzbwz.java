package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
public final class zzbwz extends zzbhy {
    final /* synthetic */ zzbxj zza;

    public zzbwz(zzbxj zzbxjVar) {
        this.zza = zzbxjVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbhy
    public final void zzb(Set reachableNodesForCapability) {
        Intrinsics.checkNotNullParameter(reachableNodesForCapability, "reachableNodesForCapability");
        zzbxj zzbxjVar = this.zza;
        if (reachableNodesForCapability.contains(zzbxjVar.zzg)) {
            String[] strArr = zzbxjVar.zzh;
            if (Log.isLoggable(strArr[0], 4)) {
                for (String str : StringsKt.chunked("v2 Received capability. Switching to v2.", (4063 - strArr[1].length()) - strArr[0].length())) {
                    String str2 = strArr[1];
                    StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                    sb.append(str2);
                    sb.append(" ");
                    sb.append(str);
                    Log.i(strArr[0], sb.toString());
                }
            }
            zzbxjVar.zzE();
            zzbxjVar.zzH();
            zzbxjVar.zzG();
        }
    }
}
