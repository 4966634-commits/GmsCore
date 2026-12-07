package com.oplus.aiunit.vision;

import androidx.core.app.NotificationCompat;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.api.a;

/* loaded from: classes3.dex */
public final class eeq {
    public static final a.g a;
    public static final a.g b;
    public static final a.AbstractC0197a c;
    public static final a.AbstractC0197a d;
    public static final Scope e;
    public static final Scope f;
    public static final com.google.android.gms.common.api.a g;
    public static final com.google.android.gms.common.api.a h;

    static {
        a.g gVar = new a.g();
        a = gVar;
        a.g gVar2 = new a.g();
        b = gVar2;
        wbq wbqVar = new wbq();
        c = wbqVar;
        kcq kcqVar = new kcq();
        d = kcqVar;
        e = new Scope("profile");
        f = new Scope(NotificationCompat.CATEGORY_EMAIL);
        g = new com.google.android.gms.common.api.a("SignIn.API", wbqVar, gVar);
        h = new com.google.android.gms.common.api.a("SignIn.INTERNAL_API", kcqVar, gVar2);
    }
}
