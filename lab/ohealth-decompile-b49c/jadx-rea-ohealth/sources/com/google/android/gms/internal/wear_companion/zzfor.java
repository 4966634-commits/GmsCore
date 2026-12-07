package com.google.android.gms.internal.wear_companion;

import android.annotation.SuppressLint;
import com.google.android.gms.pay.PayClient;
import com.oplus.aiunit.vision.mmm;
import com.oplus.aiunit.vision.nkm;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzfor {
    private final PayClient zza;
    private final HashMap zzb;

    public zzfor(PayClient payClient) {
        Intrinsics.checkNotNullParameter(payClient, "payClient");
        this.zza = payClient;
        this.zzb = new HashMap();
    }

    @SuppressLint({"RestrictedApi"})
    public final nkm zza(String peerId, int i, String str) {
        Intrinsics.checkNotNullParameter(peerId, "peerId");
        StringBuilder sb = new StringBuilder(String.valueOf(peerId).length() + 1 + String.valueOf(i).length());
        sb.append(peerId);
        sb.append("_");
        sb.append(i);
        String string = sb.toString();
        HashMap map = this.zzb;
        nkm nkmVar = (nkm) map.get(string);
        if (nkmVar != null && ((!nkmVar.o()) || nkmVar.p())) {
            return nkmVar;
        }
        nkm nkmVarI = mmm.i(this.zza.e(peerId, i), 30L, TimeUnit.SECONDS);
        map.put(string, nkmVarI);
        Intrinsics.checkNotNull(nkmVarI);
        return nkmVarI;
    }
}
