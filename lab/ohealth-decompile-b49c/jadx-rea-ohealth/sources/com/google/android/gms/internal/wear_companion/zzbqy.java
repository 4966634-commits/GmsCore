package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
public final class zzbqy implements zzdsr {
    public static final zzbqx zza = new zzbqx(null);
    private static final String zzc;
    private final zzbqv zzb;

    static {
        String strZzb = zzbne.zzb("AccountsTransferStartup");
        zzbni.zzb(strZzb);
        zzc = strZzb;
    }

    public zzbqy(zzbqv accountsTransferMessageListener) {
        Intrinsics.checkNotNullParameter(accountsTransferMessageListener, "accountsTransferMessageListener");
        this.zzb = accountsTransferMessageListener;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdsr
    public final void zza() {
        String str = zzc;
        if (Log.isLoggable(str, zzbne.zza() ? 3 : 4)) {
            Iterator<String> it = StringsKt.chunked("initialize", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.d(str, it.next());
            }
        }
        this.zzb.zza();
    }
}
