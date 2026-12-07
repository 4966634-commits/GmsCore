package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import com.google.android.gms.common.api.Status;

/* loaded from: classes3.dex */
public final class lbe {
    @NonNull
    public static <R extends p2h> hbe<R> a(@NonNull R r, @NonNull com.google.android.gms.common.api.c cVar) {
        ise.m(r, "Result must not be null");
        ise.b(!r.getStatus().isSuccess(), "Status code must not be SUCCESS");
        geq geqVar = new geq(cVar, r);
        geqVar.setResult(r);
        return geqVar;
    }

    @NonNull
    public static hbe<Status> b(@NonNull Status status, @NonNull com.google.android.gms.common.api.c cVar) {
        ise.m(status, "Result must not be null");
        j7l j7lVar = new j7l(cVar);
        j7lVar.setResult(status);
        return j7lVar;
    }
}
