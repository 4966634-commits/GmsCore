package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
public final class zzfrs {
    public static final zzfrs zza = new zzfrs();
    private static final String zzb;
    private static boolean zzc;

    static {
        String strZzb = zzbne.zzb("ProcessModel");
        zzbni.zzb(strZzb);
        zzb = strZzb;
    }

    private zzfrs() {
    }

    public final void zza() {
        String str = zzb;
        if (Log.isLoggable(str, 4)) {
            Iterator<String> it = StringsKt.chunked("Initializing persistent process", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.i(str, it.next());
            }
        }
        synchronized (this) {
            zzc = true;
            Unit unit = Unit.INSTANCE;
        }
    }

    public final boolean zzb() {
        boolean z;
        synchronized (this) {
            z = zzc;
        }
        return z;
    }
}
