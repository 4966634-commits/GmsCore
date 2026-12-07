package com.oplus.aiunit.vision;

import com.heytap.epona.Request;
import com.heytap.epona.Response;
import com.oplus.aiunit.vision.wea;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes8.dex */
public class mmf implements wea.a {
    public final List<wea> a;
    public final int b;
    public final Request c;
    public final zn2 d;
    public final boolean e;

    public mmf(List<wea> list, int i, Request request, zn2 zn2Var, boolean z) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        arrayList.addAll(list);
        this.b = i;
        this.c = request;
        this.d = zn2Var;
        this.e = z;
    }

    @Override // com.oplus.aiunit.vision.wea.a
    public void a() {
        if (this.b >= this.a.size()) {
            this.d.onReceive(Response.defaultErrorResponse());
        } else {
            this.a.get(this.b).a(c(this.b + 1));
        }
    }

    @Override // com.oplus.aiunit.vision.wea.a
    public boolean b() {
        return this.e;
    }

    public final mmf c(int i) {
        return new mmf(this.a, i, this.c, this.d, this.e);
    }

    @Override // com.oplus.aiunit.vision.wea.a
    public zn2 callback() {
        return this.d;
    }

    @Override // com.oplus.aiunit.vision.wea.a
    public Request request() {
        return this.c;
    }
}
