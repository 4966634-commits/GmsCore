package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.b;
import com.google.android.gms.common.internal.TelemetryData;
import com.oplus.aiunit.vision.okm;

/* loaded from: classes3.dex */
public final class vfq extends com.google.android.gms.common.api.b implements zmm {
    public static final a.g a;
    public static final a.AbstractC0197a b;
    public static final com.google.android.gms.common.api.a c;

    static {
        a.g gVar = new a.g();
        a = gVar;
        nfq nfqVar = new nfq();
        b = nfqVar;
        c = new com.google.android.gms.common.api.a("ClientTelemetry.API", nfqVar, gVar);
    }

    public vfq(Context context, anm anmVar) {
        super(context, (com.google.android.gms.common.api.a<anm>) c, anmVar, b.a.c);
    }

    @Override // com.oplus.aiunit.vision.zmm
    public final nkm<Void> b(final TelemetryData telemetryData) {
        okm.a aVarA = okm.a();
        aVarA.d(neq.a);
        aVarA.c(false);
        aVarA.b(new yug() { // from class: com.oplus.aiunit.vision.rfq
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.oplus.aiunit.vision.yug
            public final /* synthetic */ void accept(Object obj, Object obj2) throws RemoteException {
                a.g gVar = vfq.a;
                ((com.google.android.gms.common.internal.service.zai) ((agq) obj).getService()).zae(telemetryData);
                ((nlm) obj2).c(null);
            }
        });
        return doBestEffortWrite(aVarA.a());
    }
}
