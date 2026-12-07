package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.a;
import com.google.android.gms.pay.PayClient;

/* loaded from: classes3.dex */
public class zae {
    public static final a.g a;
    public static final a.g b;
    public static final a.AbstractC0197a c;
    public static final a.AbstractC0197a d;

    @NonNull
    public static final com.google.android.gms.common.api.a e;

    @NonNull
    public static final com.google.android.gms.common.api.a f;

    static {
        a.g gVar = new a.g();
        a = gVar;
        a.g gVar2 = new a.g();
        b = gVar2;
        xpq xpqVar = new xpq();
        c = xpqVar;
        eqq eqqVar = new eqq();
        d = eqqVar;
        e = new com.google.android.gms.common.api.a("Pay.API", xpqVar, gVar);
        f = new com.google.android.gms.common.api.a("Pay.THIRD_PARTY_API", eqqVar, gVar2);
    }

    @NonNull
    public static PayClient a(@NonNull Context context) {
        return new hrs(context);
    }
}
