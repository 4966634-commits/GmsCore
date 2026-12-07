package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
final class zziab implements Function1 {
    final /* synthetic */ zziaq zza;
    final /* synthetic */ zziac zzb;

    public zziab(zziaq zziaqVar, zziac zziacVar) {
        this.zza = zziaqVar;
        this.zzb = zziacVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Object invoke(Object obj) {
        zza((Throwable) obj);
        return Unit.INSTANCE;
    }

    public final void zza(Throwable th) {
        String str = zziar.zza;
        if (Log.isLoggable(str, zzbne.zza() ? 3 : 4)) {
            Iterator<String> it = StringsKt.chunked("Unregistering favorites_operation_response listener", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.d(str, it.next());
            }
        }
        zzbkz zzbkzVar = this.zza.zzg;
        String strZza = zzawf.zzg.zza();
        Intrinsics.checkNotNullExpressionValue(strZza, "getPath(...)");
        zzbkzVar.zzb(strZza, this.zzb);
    }
}
