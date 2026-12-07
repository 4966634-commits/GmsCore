package com.oplus.aiunit.vision;

import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;

/* loaded from: classes2.dex */
public class k1b implements mw9 {
    public kji a;
    public ss9 b;
    public a c;
    public Object d;
    public long f;
    public aq9 g;
    public toh j;
    public int e = 0;
    public boolean h = true;
    public long i = 0;
    public com.heytap.log.a k = null;

    public class a extends Thread {
        public toh i;
        public boolean j = false;

        public a(toh tohVar) {
            this.i = tohVar;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            super.run();
            while (!this.j) {
                if (this.i != null) {
                    long jD = k1b.this.b.d();
                    if (jD > 450) {
                        try {
                            if (!Thread.currentThread().isInterrupted()) {
                                Thread.sleep(1L);
                            }
                        } catch (Throwable unused) {
                        }
                    } else {
                        r0b r0bVarD = this.i.d();
                        if (r0bVarD == null) {
                            synchronized (k1b.this.d) {
                                try {
                                    this.i.f();
                                    k1b.this.d.wait();
                                } catch (Throwable unused2) {
                                }
                            }
                        } else {
                            if (k1b.this.b != null && jD > 200) {
                                if (k1b.this.e == 0) {
                                    k1b.this.f = System.currentTimeMillis();
                                }
                                k1b.e(k1b.this);
                                long jCurrentTimeMillis = System.currentTimeMillis();
                                if (k1b.this.e >= 10 && jCurrentTimeMillis - k1b.this.f < 1000) {
                                    k1b.this.e = 0;
                                    try {
                                        if (!Thread.currentThread().isInterrupted()) {
                                            Thread.sleep(100L);
                                        }
                                    } catch (InterruptedException unused3) {
                                        Thread.currentThread().interrupt();
                                    } catch (Throwable unused4) {
                                    }
                                }
                                if (jCurrentTimeMillis - k1b.this.f >= 1000) {
                                    k1b.this.e = 0;
                                }
                                try {
                                    if (!Thread.currentThread().isInterrupted()) {
                                        Thread.sleep(20L);
                                    }
                                } catch (InterruptedException unused5) {
                                    Thread.currentThread().interrupt();
                                } catch (Throwable unused6) {
                                }
                            }
                            if (r0bVarD.e() == 0) {
                                k1b.this.n(r0bVarD);
                            } else if (k1b.this.g != null) {
                                k1b.this.g.a(r0bVarD.a(), r0bVarD.d());
                            }
                        }
                    }
                }
            }
            Log.e("NearX-HLog_LogProcessor", "***********************************************");
            Log.e("NearX-HLog_LogProcessor", "*******************LogProcessor线程退出*****************");
            Log.e("NearX-HLog_LogProcessor", "***********************************************");
            toh tohVar = this.i;
            if (tohVar == null || tohVar.e() <= 0) {
                return;
            }
            this.i.b();
        }
    }

    public k1b(kji kjiVar, aq9 aq9Var, ss9 ss9Var, com.heytap.log.a aVar) {
        this.a = kjiVar;
        this.g = aq9Var;
        this.b = ss9Var;
        this.j = new toh(aVar);
        j();
    }

    public static /* synthetic */ int e(k1b k1bVar) {
        int i = k1bVar.e;
        k1bVar.e = i + 1;
        return i;
    }

    public boolean i() {
        toh tohVar = this.j;
        if (tohVar != null) {
            return tohVar.a();
        }
        return true;
    }

    public void j() {
        this.d = new Object();
        a aVar = new a(this.j);
        this.c = aVar;
        aVar.setName("logan-thread-1");
        this.c.start();
    }

    public final boolean k() {
        return Looper.myLooper() == Looper.getMainLooper();
    }

    public void l() {
        synchronized (this.d) {
            this.d.notify();
        }
    }

    public void m(r0b r0bVar) {
        if (r0bVar == null || this.c.j) {
            return;
        }
        String strF = r0bVar.f();
        String strC = r0bVar.c();
        if (TextUtils.isEmpty(strF)) {
            r0bVar.k("hlog");
        }
        if (TextUtils.isEmpty(strC)) {
            return;
        }
        if (this.a == null) {
            Log.e("NearX-HLog_LogProcessor", "HLog未初始化-->" + r0bVar.c());
            return;
        }
        toh tohVar = this.j;
        if (tohVar != null) {
            tohVar.c(r0bVar);
            if (k()) {
                long j = this.i + 1;
                this.i = j;
                if (j > 100) {
                    this.i = 0L;
                }
            } else {
                this.i = 0L;
            }
            if (this.i == 0) {
                l();
            }
        }
    }

    public void n(r0b r0bVar) {
        if (r0bVar == null) {
            return;
        }
        kji kjiVar = this.a;
        if (kjiVar != null) {
            kjiVar.u(r0bVar);
            return;
        }
        Log.e("NearX-HLog_LogProcessor", "HLog未初始化-->" + r0bVar.c());
    }

    @Override // com.oplus.aiunit.vision.mw9
    public void d(String str, String str2) {
        m(new r0b((byte) 2, str, str2));
    }

    @Override // com.oplus.aiunit.vision.mw9
    public void e(String str, String str2) {
        m(new r0b((byte) 5, str, str2));
    }
}
