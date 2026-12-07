package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
final class zzdfr implements Function1 {
    final /* synthetic */ zzdft zza;
    final /* synthetic */ zzdfs zzb;

    public zzdfr(zzdft zzdftVar, zzdfs zzdfsVar) {
        this.zza = zzdftVar;
        this.zzb = zzdfsVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Object invoke(Object obj) {
        zza((Throwable) obj);
        return Unit.INSTANCE;
    }

    public final void zza(Throwable th) {
        String[] strArr = zzdft.zzk;
        if (Log.isLoggable(strArr[0], zzbne.zza() ? 3 : 4)) {
            for (String str : StringsKt.chunked("Unregistering profile_download_response listener", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.d(strArr[0], sb.toString());
            }
        }
        zzbkz zzbkzVar = this.zza.zzf;
        String strZza = zznc.zzm.zza();
        Intrinsics.checkNotNullExpressionValue(strZza, "getPath(...)");
        zzbkzVar.zzb(strZza, this.zzb);
    }
}
