package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.common.result.Result;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes3.dex */
final /* synthetic */ class zzfoh implements Function1 {
    static final /* synthetic */ zzfoh zza = new zzfoh();

    private /* synthetic */ zzfoh() {
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Object invoke(Object obj) {
        Object zza2 = ((Result) obj).getZza();
        if (true == (zza2 instanceof com.google.android.libraries.wear.common.result.zza)) {
            zza2 = null;
        }
        List list = (List) zza2;
        return new Boolean(list != null && list.size() > 0);
    }
}
