package com.google.android.libraries.wear.companion.locale.impl;

import android.util.Log;
import com.google.android.gms.internal.wear_companion.zzbin;
import com.google.android.gms.internal.wear_companion.zzbne;
import com.google.android.gms.internal.wear_companion.zzbni;
import com.google.android.gms.internal.wear_companion.zzdsr;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes4.dex */
public final class zzh implements zzdsr {
    public static final zzg zza = new zzg(null);
    private static final String zzd;
    private final zzbin zzb;
    private final zzf zzc;

    static {
        String strZzb = zzbne.zzb("LocaleStartupListener");
        zzbni.zzb(strZzb);
        zzd = strZzb;
    }

    public zzh(zzbin listenerDispatcher, zzf localeConnectionListener) {
        Intrinsics.checkNotNullParameter(listenerDispatcher, "listenerDispatcher");
        Intrinsics.checkNotNullParameter(localeConnectionListener, "localeConnectionListener");
        this.zzb = listenerDispatcher;
        this.zzc = localeConnectionListener;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdsr
    public final void zza() {
        String str = zzd;
        if (Log.isLoggable(str, zzbne.zza() ? 3 : 4)) {
            Iterator<String> it = StringsKt.chunked("Initializing locale updates", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.d(str, it.next());
            }
        }
        this.zzb.zzi(this.zzc);
    }
}
