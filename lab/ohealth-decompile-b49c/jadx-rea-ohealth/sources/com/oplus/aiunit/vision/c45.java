package com.oplus.aiunit.vision;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.NonNull;
import com.heytap.health.base.task.ThreadUtils;
import com.oplus.aiunit.vision.kun;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes12.dex */
public class c45 {
    public final int d;
    public kun e;
    public HandlerThread f;
    public HandlerThread g;
    public c h;
    public c i;
    public uq9 j;
    public pq9 k;
    public volatile boolean n;
    public volatile long o;
    public ysn q;
    public final Object a = new Object();
    public final Object b = new Object();
    public final Object c = new Object();
    public wxe l = new wxe();
    public List<byte[]> m = new ArrayList();
    public kun.b p = new a();
    public wo2<Void> r = new b();

    public class a implements kun.b {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.kun.b
        public void a(kz0 kz0Var) {
            if (c45.this.k != null) {
                c45.this.k.a(c45.this.d, kz0Var);
            }
        }
    }

    public class b implements wo2<Void> {
        public b() {
        }

        @Override // com.oplus.aiunit.vision.wo2
        public void a(Throwable th, int i) {
            c45.this.w(false);
            c45.this.o();
        }

        @Override // com.oplus.aiunit.vision.wo2
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void r2) {
            c45.this.w(false);
            c45.this.o();
        }
    }

    public class c extends Handler {
        public c(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i = message.what;
            if (i == 1) {
                c45.this.k();
            } else {
                if (i != 2) {
                    return;
                }
                c45.this.j();
            }
        }
    }

    public c45(int i) {
        this.d = i;
        m();
        l();
    }

    public final String h() {
        int i = this.d;
        return i == 1 ? "FILE" : i == 2 ? "MESSAGE" : "UNKNOWN";
    }

    public final void i(byte[] bArr) {
        this.e.v(bArr);
    }

    public final void j() {
        synchronized (this.b) {
            try {
                if (this.m.isEmpty()) {
                    r6p.k("DataWrapperImpl", "handleMessage, mMTUReceiveList.isEmpty()");
                } else {
                    i(this.m.remove(0));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void k() {
        synchronized (this.c) {
            try {
                if (this.l.e()) {
                    r6p.d("DataWrapperImpl", "handleMessage, mBTCommandQueue.isEmpty()");
                    return;
                }
                kz0 kz0VarD = this.l.d();
                if (kz0VarD == null) {
                    r6p.b("DataWrapperImpl", "handleSendCommand: btCommand is null");
                    return;
                }
                t(kz0VarD);
                if (kz0VarD.e()) {
                    return;
                }
                synchronized (this.c) {
                    this.l.f(kz0VarD);
                }
                p(kz0VarD);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void l() {
        r6p.a("DataWrapperImpl", "initCommandThread: " + this);
        String strH = h();
        HandlerThread handlerThread = new HandlerThread("DataWrapperImpl_write_" + strH);
        this.f = handlerThread;
        handlerThread.start();
        this.h = new c(this.f.getLooper());
        HandlerThread handlerThread2 = new HandlerThread("DataWrapperImpl_read_" + strH);
        this.g = handlerThread2;
        handlerThread2.start();
        this.i = new c(this.g.getLooper());
    }

    public final void m() {
        kun kunVar = new kun();
        this.e = kunVar;
        kunVar.setOnPackedListener(this.p);
    }

    public final /* synthetic */ void n() {
        this.e.g();
    }

    public final void o() {
        synchronized (this.a) {
            try {
                this.a.notifyAll();
            } catch (Exception e) {
                r6p.b("DataWrapperImpl", "mtuWriteNotify: " + e.getMessage());
            }
        }
    }

    public final void p(kz0 kz0Var) {
        wo2<Void> wo2VarB = kz0Var.b();
        if (wo2VarB != null) {
            wo2VarB.onSuccess(null);
        }
    }

    public void q(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            r6p.b("DataWrapperImpl", "packing: data is null");
            return;
        }
        synchronized (this.b) {
            this.m.add(bArr);
            Message messageObtain = Message.obtain();
            messageObtain.what = 2;
            this.i.sendMessage(messageObtain);
        }
    }

    public void r() {
        r6p.a("DataWrapperImpl", "release: " + this);
        c cVar = this.i;
        if (cVar != null) {
            cVar.removeCallbacksAndMessages(null);
        }
        HandlerThread handlerThread = this.g;
        if (handlerThread != null) {
            handlerThread.quitSafely();
            this.g = null;
        }
        c cVar2 = this.h;
        if (cVar2 != null) {
            cVar2.removeCallbacksAndMessages(null);
        }
        HandlerThread handlerThread2 = this.f;
        if (handlerThread2 != null) {
            handlerThread2.quitSafely();
            this.f = null;
        }
        synchronized (this.b) {
            this.m.clear();
        }
        synchronized (this.c) {
            try {
                Iterator<kz0> it = this.l.c().iterator();
                while (it.hasNext()) {
                    it.next().a(new Throwable("release"), -1, "DataWrapperImpl release");
                }
                this.l.b();
            } catch (Throwable th) {
                throw th;
            }
        }
        ThreadUtils.doInBackground(new Runnable() { // from class: com.oplus.aiunit.vision.b45
            @Override // java.lang.Runnable
            public final void run() {
                this.i.n();
            }
        });
    }

    public final void s(byte[] bArr) throws InterruptedException {
        List<byte[]> listX = this.e.x(bArr);
        long j = this.o;
        for (byte[] bArr2 : listX) {
            w(true);
            this.j.a(this.d, bArr2, this.r);
            try {
                synchronized (this.a) {
                    try {
                        if (this.n) {
                            this.a.wait(10000L);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (InterruptedException e) {
                r6p.b("DataWrapperImpl", "sendLinkPackageCommand: " + e.getMessage());
            }
        }
        if (j > 0) {
            try {
                r6p.a("DataWrapperImpl", "sendLinkPackageCommand: mInterval:" + j);
                Thread.sleep(j);
            } catch (InterruptedException e2) {
                r6p.b("DataWrapperImpl", "sendLinkPackageCommand InterruptedException = " + e2.getMessage());
            }
        }
    }

    public final synchronized void t(kz0 kz0Var) {
        int iG;
        synchronized (this.c) {
            iG = this.l.g();
        }
        if (iG == 0) {
            r6p.d("DataWrapperImpl", "sendWrapData: mBTCommandQueue is empty");
            return;
        }
        if (kz0Var == null) {
            r6p.d("DataWrapperImpl", "sendWrapData: btCommand == null");
            return;
        }
        List<byte[]> listW = this.e.w(kz0Var);
        if (listW != null && listW.size() != 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            r6p.a("DataWrapperImpl", "sendWrapData: start send ");
            for (int i = 0; i < listW.size(); i++) {
                s(listW.get(i));
            }
            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
            StringBuilder sb = new StringBuilder();
            sb.append("sendWrapData: send success ");
            sb.append(kz0Var.c() == null ? AbstractJsonLexerKt.NULL : Integer.valueOf(kz0Var.c().length));
            sb.append(" delay=");
            sb.append(jCurrentTimeMillis2);
            r6p.d("DataWrapperImpl", sb.toString());
            return;
        }
        r6p.b("DataWrapperImpl", "sendWrapData: packetList is null");
        kz0Var.a(new Throwable("packetList is null"), -1, "packetList is null");
    }

    public void u(@NonNull pq9 pq9Var) {
        this.k = pq9Var;
    }

    public void v(@NonNull uq9 uq9Var) {
        this.j = uq9Var;
    }

    public final void w(boolean z) {
        synchronized (this.a) {
            this.n = z;
        }
    }

    public void x(kz0 kz0Var) {
        synchronized (this.c) {
            this.l.a(kz0Var);
        }
        Message messageObtain = Message.obtain();
        messageObtain.what = 1;
        this.h.sendMessage(messageObtain);
    }

    public void y(ysn ysnVar) {
        this.q = ysnVar;
        this.e.r(ysnVar.a());
        this.e.q(this.q.c());
        this.e.s(this.q.d());
        this.e.t(this.q.b());
        this.o = this.q.b();
    }
}
