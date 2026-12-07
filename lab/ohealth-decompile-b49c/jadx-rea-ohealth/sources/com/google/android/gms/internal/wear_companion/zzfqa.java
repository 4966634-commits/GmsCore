package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.common.result.Result;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes3.dex */
final /* synthetic */ class zzfqa implements Function1 {
    static final /* synthetic */ zzfqa zza = new zzfqa();

    private /* synthetic */ zzfqa() {
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Object invoke(Object obj) {
        zzfpx zzfpxVar = zzfrd.zza;
        Object zza2 = ((Result) obj).getZza();
        if (true == (zza2 instanceof com.google.android.libraries.wear.common.result.zza)) {
            zza2 = null;
        }
        List list = (List) zza2;
        return new Integer(list != null ? list.size() : 0);
    }
}
