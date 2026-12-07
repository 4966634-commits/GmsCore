package com.heytap.log.core;

import com.heytap.log.core.LoganModel;
import com.oplus.aiunit.vision.b92;
import com.oplus.aiunit.vision.xfd;

/* loaded from: classes2.dex */
public class a {
    public static boolean c = false;
    public b a;
    public com.heytap.log.a b;

    public a(com.heytap.log.a aVar) {
        this.b = aVar;
        c = aVar.C();
        this.a = new b(aVar);
    }

    public void a() {
        b bVar = this.a;
        if (bVar == null) {
            throw new RuntimeException("Please initialize Logan first");
        }
        bVar.a();
    }

    public long b() {
        b bVar = this.a;
        if (bVar != null) {
            return bVar.b();
        }
        return 0L;
    }

    public void c(xfd xfdVar) {
        this.a.d(xfdVar);
    }

    public void d(b92 b92Var) {
        b bVar = this.a;
        if (bVar == null) {
            throw new RuntimeException("Please initialize Logan first with keyflag");
        }
        if (b92Var != null) {
            bVar.e(b92Var);
        }
    }

    public void e(String str, String str2, byte b, int i) {
        b bVar = this.a;
        if (bVar == null) {
            throw new RuntimeException("Please initialize Logan first");
        }
        bVar.f(str, str2, b, i);
    }

    public void flush(LoganModel.a aVar) {
        b bVar = this.a;
        if (bVar == null) {
            throw new RuntimeException("Please initialize Logan first");
        }
        bVar.flush(aVar);
    }
}
