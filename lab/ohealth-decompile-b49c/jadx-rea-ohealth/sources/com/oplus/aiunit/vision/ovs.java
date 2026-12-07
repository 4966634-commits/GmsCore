package com.oplus.aiunit.vision;

import androidx.core.app.NotificationCompat;
import java.util.List;

/* loaded from: classes3.dex */
public final class ovs extends gnq {
    public final h2t k;

    public ovs(h2t h2tVar) {
        super("internal.logger");
        this.k = h2tVar;
        this.j.put("log", new x0t(this, false, true));
        this.j.put(NotificationCompat.GROUP_KEY_SILENT, new dus(this, NotificationCompat.GROUP_KEY_SILENT));
        ((gnq) this.j.get(NotificationCompat.GROUP_KEY_SILENT)).b("log", new x0t(this, true, true));
        this.j.put("unmonitored", new gzs(this, "unmonitored"));
        ((gnq) this.j.get("unmonitored")).b("log", new x0t(this, false, false));
    }

    @Override // com.oplus.aiunit.vision.gnq
    public final ioq c(krr krrVar, List<ioq> list) {
        return ioq.P;
    }
}
