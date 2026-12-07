package com.heytap.mspsdk.interceptor;

import com.heytap.mspsdk.log.MspLog;
import com.heytap.sporthealth.blib.Consistents;
import java.util.List;

/* loaded from: classes9.dex */
public class c<REQUEST, RESPONSE> implements a<REQUEST, RESPONSE> {
    public final REQUEST a;
    public List<b<REQUEST, RESPONSE>> b;
    public int c;

    public c(List<b<REQUEST, RESPONSE>> list, int i, REQUEST request) {
        this.b = list;
        this.c = i;
        this.a = request;
    }

    @Override // com.heytap.mspsdk.interceptor.a
    public RESPONSE a(REQUEST request) {
        int i = this.c;
        if (i < 0 || i >= this.b.size()) {
            throw new IndexOutOfBoundsException("interceptors out bounds");
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        b<REQUEST, RESPONSE> bVar = this.b.get(this.c);
        RESPONSE responseA = bVar.a(new c(this.b, this.c + 1, request));
        MspLog.iIgnore("StandardListChain", bVar.getClass().getSimpleName() + Consistents.SPLIT_DOS + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms");
        return responseA;
    }

    @Override // com.heytap.mspsdk.interceptor.a
    public REQUEST request() {
        return this.a;
    }
}
