package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.zea;
import com.oplus.epona.Call$Callback;
import com.oplus.epona.Request;
import com.oplus.epona.Response;
import java.util.List;

/* loaded from: classes7.dex */
public class lmf implements zea.a {
    public final List<zea> a;
    public final int b;
    public final Request c;
    public final Call$Callback d;
    public final boolean e;

    public lmf(List<zea> list, int i, Request request, Call$Callback call$Callback, boolean z) {
        this.a = list;
        this.b = i;
        this.c = request;
        this.d = call$Callback;
        this.e = z;
    }

    @Override // com.oplus.aiunit.vision.zea.a
    public void a() {
        if (this.b < this.a.size()) {
            this.a.get(this.b).a(c(this.b + 1));
            return;
        }
        this.d.onReceive(Response.errorResponse(this.c.getComponentName() + "#" + this.c.getActionName() + " cannot be proceeded"));
    }

    @Override // com.oplus.aiunit.vision.zea.a
    public boolean b() {
        return this.e;
    }

    public final lmf c(int i) {
        return new lmf(this.a, i, this.c, this.d, this.e);
    }

    @Override // com.oplus.aiunit.vision.zea.a
    public Call$Callback callback() {
        return this.d;
    }

    @Override // com.oplus.aiunit.vision.zea.a
    public Request request() {
        return this.c;
    }
}
