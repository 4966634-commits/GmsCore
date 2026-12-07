package com.heytap.accessory.msgexp;

import android.os.Handler;
import android.util.ArrayMap;
import com.heytap.accessory.BaseMessage;
import com.heytap.accessory.transport.d;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes4.dex */
public class a {
    public static final String h = "a";
    public long a;
    public Handler c;
    public com.heytap.accessory.session.a e;
    public Map<Integer, C0282a> f = new ArrayMap();
    public Map<String, Integer> b = new ArrayMap();
    public int g = 0;
    public int d = 0;

    /* renamed from: com.heytap.accessory.msgexp.a$a, reason: collision with other inner class name */
    public static class C0282a {
        public long a;
        public String b;
        public int c;
        public boolean d = false;
        public String e;
        public b f;

        public C0282a(int i, long j, String str, String str2) {
            this.c = i;
            this.a = j;
            this.e = str;
            this.b = str2;
        }

        public synchronized String a() {
            return this.b;
        }

        public synchronized void b(Handler handler) {
            b bVar = new b(this.c, this.a);
            this.f = bVar;
            handler.postDelayed(bVar, 21000L);
            this.d = true;
        }

        public synchronized String c() {
            return this.e;
        }

        public synchronized boolean d() {
            return this.d;
        }

        public synchronized void a(Handler handler) {
            b bVar = this.f;
            if (bVar != null) {
                handler.removeCallbacks(bVar);
            }
        }

        public synchronized int b() {
            return this.c;
        }
    }

    public static class b implements Runnable {
        public long a;
        public int b;

        public b(int i, long j) {
            this.b = i;
            this.a = j;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.heytap.accessory.msgexp.b.d().b(this.a, this.b, BaseMessage.ERROR_PEER_AGENT_NO_RESPONSE);
        }
    }

    public a(long j, com.heytap.accessory.session.a aVar, Handler handler) {
        this.a = j;
        this.e = aVar;
        this.c = handler;
    }

    public static a a(long j, Handler handler) {
        return new a(j, com.heytap.accessory.session.a.d(j), handler);
    }

    public synchronized String b(int i) {
        C0282a c0282a;
        c0282a = this.f.get(Integer.valueOf(i));
        return c0282a != null ? c0282a.a() : null;
    }

    public synchronized String c(int i) {
        C0282a c0282a;
        c0282a = this.f.get(Integer.valueOf(i));
        return c0282a != null ? c0282a.c() : null;
    }

    public synchronized boolean d(int i) {
        C0282a c0282a;
        c0282a = this.f.get(Integer.valueOf(i));
        return c0282a != null ? c0282a.d() : true;
    }

    public synchronized void e(int i) {
        C0282a c0282a = this.f.get(Integer.valueOf(i));
        if (c0282a != null) {
            c0282a.b(this.c);
        }
    }

    public synchronized int a(String str, String str2) {
        C0282a c0282a;
        try {
            if (this.d == 65535) {
                this.d = 0;
            }
            int i = this.d + 1;
            this.d = i;
            c0282a = new C0282a(i, this.a, str, str2);
            this.f.put(Integer.valueOf(c0282a.b()), c0282a);
        } catch (Throwable th) {
            throw th;
        }
        return c0282a.b();
    }

    public synchronized com.heytap.accessory.session.a b() {
        return this.e;
    }

    public final d c() {
        return d.f();
    }

    public synchronized void d() {
        this.g = 0;
        notify();
    }

    public synchronized void a(int i) {
        C0282a c0282aRemove = this.f.remove(Integer.valueOf(i));
        if (c0282aRemove != null) {
            c0282aRemove.a(this.c);
            com.heytap.accessory.base.logging.a.d(h, "cleared transaction<" + i + ">");
        }
    }

    public synchronized void a() {
        try {
            this.g = 2;
            notify();
            for (C0282a c0282a : this.f.values()) {
                if (c0282a.d()) {
                    c0282a.a(this.c);
                    com.heytap.accessory.msgexp.b.d().a(this.a, c0282a.c(), c0282a.a(), c0282a.b(), BaseMessage.ERROR_PEER_AGENT_UNREACHABLE);
                }
            }
            this.f.clear();
            this.b.clear();
            this.e.e();
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void a(String str) {
        Iterator<C0282a> it = this.f.values().iterator();
        while (it.hasNext()) {
            C0282a next = it.next();
            if (str.equals(next.c()) && !next.d()) {
                com.heytap.accessory.base.logging.a.e(h, " - clearing incomplete transaction<" + next.b() + "> for Agent: " + str + "!!!");
                it.remove();
            }
        }
    }

    public synchronized int a(com.heytap.accessory.message.a aVar) {
        int i;
        i = 0;
        try {
            try {
                int iA = c().a(this.a, aVar);
                if (iA == 0) {
                    e(aVar.l());
                    com.heytap.accessory.base.logging.a.a(h, ">>> timeout started for transaction<" + aVar.l() + ">");
                    this.g = 0;
                    notify();
                } else {
                    if (this.g == 2) {
                        notify();
                    } else if (iA == -1) {
                        this.g = 1;
                        i = BaseMessage.ERROR_TIMED_OUT;
                        this.e.e(this.a);
                        loop0: while (true) {
                            int i2 = 10108;
                            while (true) {
                                try {
                                    if (this.g == 0) {
                                        i = i2;
                                        break loop0;
                                    }
                                    this.g = 1;
                                    long jCurrentTimeMillis = System.currentTimeMillis();
                                    wait(180000L);
                                    int i3 = this.g;
                                    if (i3 != 0 && (i3 != 1 || ((int) (System.currentTimeMillis() - jCurrentTimeMillis)) >= 180000)) {
                                        com.heytap.accessory.base.logging.a.e(h, "write failed for MessageExchange! - status: " + this.g);
                                        if (this.g == 2) {
                                            try {
                                                notify();
                                                i2 = 10110;
                                            } catch (InterruptedException unused) {
                                                i = 10110;
                                                com.heytap.accessory.base.logging.a.e(h, "write interrupted on MessageExchange session status: " + this.g);
                                                return i;
                                            }
                                        }
                                    }
                                } catch (InterruptedException unused2) {
                                    i = i2;
                                }
                            }
                        }
                    }
                    i = 10110;
                }
            } catch (Throwable th) {
                a(aVar.l());
                aVar.f().recycle();
                throw th;
            } finally {
            }
        } catch (InterruptedException unused3) {
        }
        return i;
    }
}
