package com.heytap.log.core;

import android.os.Process;
import android.text.TextUtils;
import com.heytap.log.core.LoganModel;
import com.oplus.aiunit.vision.b92;
import com.oplus.aiunit.vision.g2b;
import com.oplus.aiunit.vision.tzp;
import com.oplus.aiunit.vision.xfd;
import java.text.SimpleDateFormat;
import java.util.concurrent.LinkedBlockingQueue;

/* loaded from: classes2.dex */
public class b {
    public LinkedBlockingQueue<LoganModel> a;
    public String b;
    public String c;
    public String d;
    public long e;
    public long f;
    public long g;
    public int h;
    public String i;
    public String j;
    public long k;
    public d l;
    public com.heytap.log.a n;
    public SimpleDateFormat m = new SimpleDateFormat("yyyy-MM-dd");
    public long o = 0;

    public b(com.heytap.log.a aVar) {
        this.h = 500;
        aVar.l().k();
        this.n = aVar;
        g2b g2bVarL = aVar.l();
        this.c = g2bVarL.c;
        this.b = g2bVarL.b;
        this.d = g2bVarL.d;
        this.e = g2bVarL.f;
        this.g = g2bVarL.h;
        this.f = g2bVarL.e;
        this.h = (int) g2bVarL.g;
        this.k = g2bVarL.a;
        this.i = new String(g2bVarL.i);
        this.j = new String(g2bVarL.j);
        if (this.h < 200) {
            this.h = 500;
        }
        this.a = new LinkedBlockingQueue<>(this.h);
        aVar.h("HLog", "second cache size : " + this.h);
        aVar.h("HLog", "mAllLogsFileSize : " + this.k);
        c();
    }

    public void a() {
        d dVar;
        if (TextUtils.isEmpty(this.c) || (dVar = this.l) == null) {
            return;
        }
        dVar.i();
    }

    public long b() {
        return this.n.r();
    }

    public final void c() {
        if (this.l == null) {
            d dVar = new d(this.n, this.a, this.b, this.c, this.e, this.f, this.g, this.i, this.j, this.d, this.k);
            this.l = dVar;
            dVar.setName("logan-thread");
            this.l.start();
        }
    }

    public void d(xfd xfdVar) {
        this.l.p(xfdVar);
    }

    public void e(b92 b92Var) {
        if (b92Var == null || TextUtils.isEmpty(b92Var.a())) {
            return;
        }
        LoganModel loganModel = new LoganModel();
        loganModel.a = LoganModel.Action.WRITE;
        tzp tzpVar = new tzp();
        tzpVar.a = b92Var.c();
        tzpVar.c = b92Var.a();
        tzpVar.b = b92Var.b();
        tzpVar.f = System.currentTimeMillis();
        tzpVar.g = b92Var.f();
        tzpVar.d = b92Var.d();
        tzpVar.e = b92Var.e();
        tzpVar.h = b92Var.g();
        loganModel.c = tzpVar;
        try {
            this.a.put(loganModel);
            this.n.w();
            if (this.n.r() % 100 == 0) {
                this.n.F(this.a.size());
            }
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    public void f(String str, String str2, byte b, int i) {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        LoganModel loganModel = new LoganModel();
        loganModel.a = LoganModel.Action.WRITE;
        tzp tzpVar = new tzp();
        String name = Thread.currentThread().getName();
        long jMyTid = Process.myTid();
        tzpVar.a = str;
        tzpVar.c = str2;
        tzpVar.b = b;
        tzpVar.f = System.currentTimeMillis();
        tzpVar.g = i;
        tzpVar.d = jMyTid;
        tzpVar.e = name;
        loganModel.c = tzpVar;
        try {
            this.a.put(loganModel);
            this.n.w();
            if (this.n.r() % 100 == 0) {
                this.n.F(this.a.size());
            }
        } catch (Throwable unused) {
        }
    }

    public void flush(LoganModel.a aVar) {
        if (TextUtils.isEmpty(this.c)) {
            return;
        }
        LoganModel loganModel = new LoganModel();
        loganModel.a = LoganModel.Action.FLUSH;
        loganModel.b = aVar;
        this.a.add(loganModel);
    }
}
