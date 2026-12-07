package com.heytap.device.data.sporthealth.pull.fetcher;

import android.os.Handler;
import android.os.Looper;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.gz0;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.u6k;
import com.oplus.aiunit.vision.un4;
import com.oplus.aiunit.vision.ur5;
import com.oplus.aiunit.vision.yn7;
import java.io.File;
import java.util.LinkedHashMap;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public class b implements un4.a {
    public static c s = new a();
    public final String k;
    public final int l;
    public final String m;
    public Handler o;
    public InterfaceC0310b q;
    public final String i = "FileReceiver";
    public final gz0 j = gz0.s();
    public int n = -1;
    public final LinkedHashMap<String, String> p = new LinkedHashMap<>();
    public c r = s;

    public class a implements c {
        @Override // com.heytap.device.data.sporthealth.pull.fetcher.b.c
        public String a(yn7 yn7Var) {
            return yn7Var.b();
        }

        @Override // com.heytap.device.data.sporthealth.pull.fetcher.b.c
        public boolean b(yn7 yn7Var) {
            return true;
        }
    }

    /* renamed from: com.heytap.device.data.sporthealth.pull.fetcher.b$b, reason: collision with other inner class name */
    public interface InterfaceC0310b {
        void c(String str, String str2);

        void d();

        void f(int i);
    }

    public interface c {
        String a(yn7 yn7Var);

        boolean b(yn7 yn7Var);
    }

    public b(String str, String str2, int i) {
        this.k = str;
        this.l = i;
        this.m = str2;
    }

    @Override // com.oplus.aiunit.vision.un4.a
    public void a(String str, yn7 yn7Var) {
    }

    @Override // com.oplus.aiunit.vision.un4.a
    public void b(String str, yn7 yn7Var) {
        f2b.o("FileReceiver", "On file transfer completed, fileName=" + yn7Var.b());
        if (!h(yn7Var) || this.p.get(yn7Var.h()) == null) {
            f2b.o("FileReceiver", "File not match, uri=" + yn7Var.i() + " fileName=" + yn7Var.b());
            return;
        }
        if (yn7Var.a() == 0) {
            if (this.p.get(yn7Var.h()) != null) {
                k(str, yn7Var);
                return;
            } else {
                f2b.g("FileReceiver", "On file transfer error, file path not exist");
                return;
            }
        }
        f2b.g("FileReceiver", "On file transfer error, code=" + yn7Var.a());
        j(yn7Var.a());
    }

    @Override // com.oplus.aiunit.vision.un4.a
    public void c(String str, yn7 yn7Var) {
        f2b.o("FileReceiver", "On file transfer requested, fileName=" + yn7Var.b());
        if (!h(yn7Var)) {
            f2b.o("FileReceiver", "File not match, uri=" + yn7Var.i() + " fileName=" + yn7Var.b());
            return;
        }
        String absolutePath = new File(this.m, this.r.a(yn7Var)).getAbsolutePath();
        this.p.put(yn7Var.h(), absolutePath);
        if (!this.j.C(yn7Var.h(), absolutePath)) {
            j(503);
        } else {
            f2b.o("FileReceiver", "Send receive file msg");
            f(g(yn7Var.c()));
        }
    }

    public final void f(int i) {
        if (this.o == null) {
            this.o = new Handler(Looper.getMainLooper());
        }
        this.o.removeCallbacksAndMessages(null);
        this.o.postDelayed(new Runnable() { // from class: com.oplus.aiunit.vision.hn7
            @Override // java.lang.Runnable
            public final void run() {
                this.i.i();
            }
        }, i);
    }

    public final int g(int i) {
        return (int) (Math.max(i / (((Boolean) ur5.d(lo4.managerApi.getCurrentConnectId()).a(new Function1() { // from class: com.oplus.aiunit.vision.in7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(((uv5) obj).G7());
            }
        })).booleanValue() ? 60.0d : 10240.0d), 30.0d) * 1000.0d);
    }

    public final boolean h(yn7 yn7Var) {
        int i = this.n;
        if (i <= 0 || i == yn7Var.g()) {
            return this.r.b(yn7Var);
        }
        return false;
    }

    public final /* synthetic */ void i() {
        f2b.g("FileReceiver", "On receive file timeout, uri=" + this.k);
        j(503);
    }

    public final void j(int i) {
        l();
        u6k.g().m(this.k, this);
        InterfaceC0310b interfaceC0310b = this.q;
        if (interfaceC0310b != null) {
            interfaceC0310b.f(i);
        }
    }

    public final void k(String str, yn7 yn7Var) {
        f2b.o("FileReceiver", "On receive one file SUCCESS, fileName=" + yn7Var.b());
        l();
        if (this.p.size() != this.l) {
            InterfaceC0310b interfaceC0310b = this.q;
            if (interfaceC0310b != null) {
                interfaceC0310b.c(str, this.p.get(yn7Var.h()));
                return;
            }
            return;
        }
        u6k.g().e(this.k, this);
        InterfaceC0310b interfaceC0310b2 = this.q;
        if (interfaceC0310b2 != null) {
            interfaceC0310b2.c(str, this.p.get(yn7Var.h()));
            this.q.d();
        }
    }

    public final void l() {
        Handler handler = this.o;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
    }

    public void m(InterfaceC0310b interfaceC0310b) {
        this.q = interfaceC0310b;
    }

    public void n(c cVar) {
        this.r = cVar;
    }

    public void o() {
        StringBuilder sb = new StringBuilder();
        sb.append("Start file receive, uri=");
        sb.append(this.k);
        sb.append(" serviceId=");
        int i = this.n;
        sb.append(i == -1 ? "未指定" : Integer.valueOf(i));
        f2b.o("FileReceiver", sb.toString());
        u6k.g().e(this.k, this);
        f(30000);
    }

    public void p() {
        StringBuilder sb = new StringBuilder();
        sb.append("Stop file receive, uri=");
        sb.append(this.k);
        sb.append(" serviceId=");
        int i = this.n;
        sb.append(i == -1 ? "未指定" : Integer.valueOf(i));
        f2b.o("FileReceiver", sb.toString());
        this.p.clear();
        u6k.g().m(this.k, this);
        l();
    }
}
