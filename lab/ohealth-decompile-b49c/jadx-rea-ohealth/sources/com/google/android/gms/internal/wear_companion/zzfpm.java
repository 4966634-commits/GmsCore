package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
public final class zzfpm implements zzdsr {
    private final zzbkz zza;
    private final zzfpk zzb;

    public zzfpm(zzbkz messageClientReceiver, zzfpk permissionSyncPackageInstallListener) {
        Intrinsics.checkNotNullParameter(messageClientReceiver, "messageClientReceiver");
        Intrinsics.checkNotNullParameter(permissionSyncPackageInstallListener, "permissionSyncPackageInstallListener");
        this.zza = messageClientReceiver;
        this.zzb = permissionSyncPackageInstallListener;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdsr
    public final void zza() {
        String str = zzfpn.zza;
        if (Log.isLoggable(str, 4)) {
            Iterator<String> it = StringsKt.chunked("Permission sync listener attached for path.", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.i(str, it.next());
            }
        }
        zzbkz zzbkzVar = this.zza;
        String strZza = zzaeb.zza.zza();
        Intrinsics.checkNotNullExpressionValue(strZza, "getPath(...)");
        zzbkzVar.zza(strZza, this.zzb);
    }
}
