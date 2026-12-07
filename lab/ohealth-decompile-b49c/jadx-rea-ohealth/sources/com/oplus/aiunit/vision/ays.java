package com.oplus.aiunit.vision;

import android.content.Context;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.internal.mlkit_common.zzai;
import java.util.HashMap;
import java.util.Objects;
import java.util.concurrent.Callable;

/* loaded from: classes3.dex */
public final class ays {
    public static final zzai i = zzai.zzc("optional-module-barcode", "com.google.android.gms.vision.barcode");
    public final String a;
    public final String b;
    public final uws c;
    public final hfi d;
    public final nkm e;
    public final nkm f;
    public final String g;
    public final int h;

    public ays(Context context, final hfi hfiVar, uws uwsVar, String str) {
        new HashMap();
        new HashMap();
        this.a = context.getPackageName();
        this.b = vj3.a(context);
        this.d = hfiVar;
        this.c = uwsVar;
        yys.a();
        this.g = str;
        this.e = com.google.mlkit.common.sdkinternal.a.a().b(new Callable() { // from class: com.oplus.aiunit.vision.vxs
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.i.a();
            }
        });
        com.google.mlkit.common.sdkinternal.a aVarA = com.google.mlkit.common.sdkinternal.a.a();
        Objects.requireNonNull(hfiVar);
        this.f = aVarA.b(new Callable() { // from class: com.oplus.aiunit.vision.xxs
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return hfiVar.a();
            }
        });
        zzai zzaiVar = i;
        this.h = zzaiVar.containsKey(str) ? DynamiteModule.c(context, (String) zzaiVar.get(str)) : -1;
    }

    public final /* synthetic */ String a() throws Exception {
        return ita.a().b(this.g);
    }
}
