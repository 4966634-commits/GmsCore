package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
public final class zzcvt implements zzdsr {
    private final zzcwm zza;

    public zzcvt(zzcwm consentApiImpl) {
        Intrinsics.checkNotNullParameter(consentApiImpl, "consentApiImpl");
        this.zza = consentApiImpl;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdsr
    public final void zza() {
        String str = zzcvu.zza;
        if (Log.isLoggable(str, 4)) {
            Iterator<String> it = StringsKt.chunked("Registering consent change listener", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.i(str, it.next());
            }
        }
        this.zza.zza();
    }
}
