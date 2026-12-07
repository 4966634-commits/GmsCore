package com.google.android.gms.internal.wear_companion;

import android.database.ContentObserver;
import android.util.Log;
import java.util.Iterator;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
public final class zzfly extends ContentObserver {
    final /* synthetic */ zzflz zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzfly(zzflz zzflzVar) {
        super(null);
        this.zza = zzflzVar;
    }

    @Override // android.database.ContentObserver
    public final boolean deliverSelfNotifications() {
        return true;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        zzflz zzflzVar = this.zza;
        boolean zZzh = zzflzVar.zzh();
        String str = zzflz.zze;
        if (Log.isLoggable(str, 3)) {
            StringBuilder sb = new StringBuilder(String.valueOf(zZzh).length() + 72);
            sb.append("Received updated phone usage and diagnostic report consent.  Setting to ");
            sb.append(zZzh);
            Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.d(str, it.next());
            }
        }
        zzflzVar.zzc.zzb(Boolean.valueOf(zZzh));
    }
}
