package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import android.util.LruCache;
import java.util.Iterator;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
public final class zzerw extends LruCache {
    public zzerw() {
        super(100);
    }

    @Override // android.util.LruCache
    /* renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final void entryRemoved(boolean z, String str, zzerv zzervVar, zzerv zzervVar2) {
        if (!z || zzervVar == null) {
            return;
        }
        String str2 = zzesb.zza;
        if (Log.isLoggable(str2, 4)) {
            String strZza = zzervVar.zza();
            int length = strZza.length();
            String strZzb = zzervVar.zzb();
            StringBuilder sb = new StringBuilder(length + 61 + String.valueOf(strZzb).length());
            sb.append("Evicting oldest notification with dismissal id: ");
            sb.append(strZza);
            sb.append("and package: ");
            sb.append(strZzb);
            Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str2.length()).iterator();
            while (it.hasNext()) {
                Log.i(str2, it.next());
            }
        }
    }
}
