package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
final class zzdlj implements Function1 {
    final /* synthetic */ AtomicBoolean zza;
    final /* synthetic */ String zzb;

    public zzdlj(AtomicBoolean atomicBoolean, String str) {
        this.zza = atomicBoolean;
        this.zzb = str;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Object invoke(Object obj) {
        zza((Throwable) obj);
        return Unit.INSTANCE;
    }

    public final void zza(Throwable th) {
        String strZzb = zzdgx.zzb();
        if (Log.isLoggable(strZzb, 5)) {
            String str = this.zzb;
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 24 + String.valueOf(th).length());
            sb.append("Canceling durint init ");
            sb.append(str);
            sb.append(": ");
            sb.append(th);
            Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - strZzb.length()).iterator();
            while (it.hasNext()) {
                Log.w(strZzb, it.next());
            }
        }
        this.zza.set(true);
    }
}
