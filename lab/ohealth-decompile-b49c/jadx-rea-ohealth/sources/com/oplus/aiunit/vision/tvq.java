package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Looper;
import android.os.RemoteException;
import androidx.annotation.Nullable;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.b;
import com.google.android.gms.location.LocationRequest;
import com.oplus.aiunit.vision.twa;
import java.util.concurrent.Executor;

/* loaded from: classes3.dex */
public final class tvq extends com.google.android.gms.common.api.b implements p98 {
    public static final a.g a;
    public static final com.google.android.gms.common.api.a b;

    static {
        a.g gVar = new a.g();
        a = gVar;
        b = new com.google.android.gms.common.api.a("LocationServices.API", new evq(), gVar);
    }

    public tvq(Context context) {
        super(context, (com.google.android.gms.common.api.a<a.d.c>) b, a.d.J, b.a.c);
    }

    @Override // com.oplus.aiunit.vision.p98
    public final nkm<Void> c(LocationRequest locationRequest, nza nzaVar, @Nullable Looper looper) {
        if (looper == null) {
            looper = Looper.myLooper();
            ise.m(looper, "invalid null looper");
        }
        return g(locationRequest, uwa.a(nzaVar, looper, nza.class.getSimpleName()));
    }

    @Override // com.oplus.aiunit.vision.p98
    public final nkm<Void> f(nza nzaVar) {
        return doUnregisterEventListener(uwa.c(nzaVar, nza.class.getSimpleName()), 2418).i(new Executor() { // from class: com.oplus.aiunit.vision.uuq
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                runnable.run();
            }
        }, new b74() { // from class: com.oplus.aiunit.vision.btq
            @Override // com.oplus.aiunit.vision.b74
            public final Object a(nkm nkmVar) {
                a.g gVar = tvq.a;
                return null;
            }
        });
    }

    public final nkm g(final LocationRequest locationRequest, twa twaVar) {
        final kvq kvqVar = new kvq(this, twaVar, new fvq() { // from class: com.oplus.aiunit.vision.hqq
            @Override // com.oplus.aiunit.vision.fvq
            public final void a(com.google.android.gms.internal.location.f fVar, twa.a aVar, boolean z, nlm nlmVar) throws RemoteException {
                fVar.c(aVar, z, nlmVar);
            }
        });
        return doRegisterEventListener(prg.a().b(new yug() { // from class: com.oplus.aiunit.vision.nqq
            @Override // com.oplus.aiunit.vision.yug
            public final void accept(Object obj, Object obj2) throws RemoteException {
                a.g gVar = tvq.a;
                ((com.google.android.gms.internal.location.f) obj).e(kvqVar, locationRequest, (nlm) obj2);
            }
        }).f(kvqVar).g(twaVar).e(2436).a());
    }
}
