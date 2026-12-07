package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
public final class zzcbi implements zzdsr {
    public static final zzcbh zza = new zzcbh(null);
    private static final String[] zze = zzbng.zza.zza("WearBR", "[StartupListener]");
    private final zzbjj zzb;
    private final zzbkz zzc;
    private final zzcas zzd;

    public zzcbi(zzbjj dataClient, zzbkz messageClientReceiver, zzcas bugReportManager) {
        Intrinsics.checkNotNullParameter(dataClient, "dataClient");
        Intrinsics.checkNotNullParameter(messageClientReceiver, "messageClientReceiver");
        Intrinsics.checkNotNullParameter(bugReportManager, "bugReportManager");
        this.zzb = dataClient;
        this.zzc = messageClientReceiver;
        this.zzd = bugReportManager;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdsr
    public final void zza() {
        String[] strArr = zze;
        if (Log.isLoggable(strArr[0], zzbne.zza() ? 3 : 4)) {
            for (String str : StringsKt.chunked("Registering bug report listener.", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.d(strArr[0], sb.toString());
            }
        }
        zzbjj zzbjjVar = this.zzb;
        zzcas zzcasVar = this.zzd;
        zzbjjVar.zza("*", "/bugreport", zzcasVar);
        zzbkz zzbkzVar = this.zzc;
        zzbkzVar.zza("/bugreport", zzcasVar);
        zzbkzVar.zzc("/bugreport", zzcasVar.zzc(), null);
    }
}
