package com.google.android.libraries.wear.companion.watch.impl;

import android.util.Log;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt;

/* loaded from: classes4.dex */
final class zzk implements Function1 {
    final /* synthetic */ zzp zza;
    final /* synthetic */ zzm zzb;

    public zzk(zzp zzpVar, zzm zzmVar) {
        this.zza = zzpVar;
        this.zzb = zzmVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Object invoke(Object obj) {
        zza((Throwable) obj);
        return Unit.INSTANCE;
    }

    public final void zza(Throwable th) {
        String str = zzp.zzd;
        if (Log.isLoggable(str, 5)) {
            Iterator<String> it = StringsKt.chunked("Timed out, unregistering receiver", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.w(str, it.next());
            }
        }
        zzp zzpVar = this.zza;
        zzpVar.zzb.zzb("companion_unpaired", this.zzb);
    }
}
