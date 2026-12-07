package com.oplus.aiunit.vision;

import com.google.android.gms.common.api.Status;
import com.oplus.aiunit.vision.hbe;
import com.oplus.aiunit.vision.kbe;
import java.util.concurrent.TimeUnit;

/* loaded from: classes3.dex */
public final class zfq implements hbe.a {
    public final /* synthetic */ hbe a;
    public final /* synthetic */ nlm b;
    public final /* synthetic */ kbe.a c;
    public final /* synthetic */ igq d;

    public zfq(hbe hbeVar, nlm nlmVar, kbe.a aVar, igq igqVar) {
        this.a = hbeVar;
        this.b = nlmVar;
        this.c = aVar;
        this.d = igqVar;
    }

    @Override // com.oplus.aiunit.vision.hbe.a
    public final void a(Status status) {
        if (!status.isSuccess()) {
            this.b.b(tf0.a(status));
        } else {
            this.b.c(this.c.convert(this.a.await(0L, TimeUnit.MILLISECONDS)));
        }
    }
}
