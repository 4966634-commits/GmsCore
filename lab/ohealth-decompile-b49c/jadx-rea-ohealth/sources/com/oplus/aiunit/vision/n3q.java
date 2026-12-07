package com.oplus.aiunit.vision;

/* loaded from: classes7.dex */
public abstract class n3q {
    public boolean c = true;

    public b5q i(String str, String str2, com.lifesense.plugin.ble.b.a.a aVar, String str3, boolean z) {
        b5q b5qVar = new b5q();
        b5qVar.b(2);
        b5qVar.g(str2);
        b5qVar.c(aVar);
        b5qVar.d(str);
        b5qVar.h(true);
        b5qVar.e(z);
        b5qVar.i(str3);
        return b5qVar;
    }

    public b5q j(String str, String str2, com.lifesense.plugin.ble.b.a.a aVar, String str3, boolean z) {
        b5q b5qVar = new b5q();
        b5qVar.b(1);
        b5qVar.g(str2);
        b5qVar.c(aVar);
        b5qVar.d(str);
        b5qVar.h(true);
        b5qVar.e(z);
        b5qVar.i(str3);
        return b5qVar;
    }

    public b5q k(String str, int i) {
        b5q b5qVar = new b5q();
        b5qVar.b(i);
        b5qVar.g(str);
        return b5qVar;
    }

    public b5q l(String str, String str2, com.lifesense.plugin.ble.b.a.a aVar, String str3, boolean z) {
        b5q b5qVar = new b5q();
        b5qVar.b(3);
        b5qVar.g(str2);
        b5qVar.c(aVar);
        b5qVar.d(str);
        b5qVar.h(true);
        b5qVar.e(z);
        b5qVar.i(str3);
        return b5qVar;
    }

    public void m(b5q b5qVar) {
        if (b5qVar == null) {
            return;
        }
        if (this.c) {
            m5q.c(this, b5qVar.k(), b5qVar.m());
        }
        if (b5qVar.n()) {
            x5q.a().d(b5qVar.a(), b5qVar.f(), b5qVar.j(), b5qVar.k(), b5qVar.l());
        }
    }
}
