package com.oplus.aiunit.vision;

import android.graphics.Rect;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.util.Log;

/* loaded from: classes7.dex */
public class q85 {
    public static final String k = "q85";
    public es2 a;
    public HandlerThread b;
    public Handler c;
    public l85 d;
    public Handler e;
    public Rect f;
    public boolean g = false;
    public final Object h = new Object();
    public final Handler.Callback i = new a();
    public final swe j = new b();

    public class a implements Handler.Callback {
        public a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i = message.what;
            if (i == com.google.zxing.client.android.R$id.zxing_decode) {
                q85.this.g((auj) message.obj);
                return true;
            }
            if (i != com.google.zxing.client.android.R$id.zxing_preview_failed) {
                return true;
            }
            q85.this.h();
            return true;
        }
    }

    public class b implements swe {
        public b() {
        }

        @Override // com.oplus.aiunit.vision.swe
        public void a(auj aujVar) {
            synchronized (q85.this.h) {
                try {
                    if (q85.this.g) {
                        q85.this.c.obtainMessage(com.google.zxing.client.android.R$id.zxing_decode, aujVar).sendToTarget();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.oplus.aiunit.vision.swe
        public void b(Exception exc) {
            synchronized (q85.this.h) {
                try {
                    if (q85.this.g) {
                        q85.this.c.obtainMessage(com.google.zxing.client.android.R$id.zxing_preview_failed).sendToTarget();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public q85(es2 es2Var, l85 l85Var, Handler handler) {
        k9o.a();
        this.a = es2Var;
        this.d = l85Var;
        this.e = handler;
    }

    public j6b f(auj aujVar) {
        if (this.f == null) {
            return null;
        }
        return aujVar.a();
    }

    public final void g(auj aujVar) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        aujVar.d(this.f);
        j6b j6bVarF = f(aujVar);
        m2h m2hVarC = j6bVarF != null ? this.d.c(j6bVarF) : null;
        if (m2hVarC != null) {
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            Log.d(k, "Found barcode in " + (jCurrentTimeMillis2 - jCurrentTimeMillis) + " ms");
            if (this.e != null) {
                Message messageObtain = Message.obtain(this.e, com.google.zxing.client.android.R$id.zxing_decode_succeeded, new a31(m2hVarC, aujVar));
                messageObtain.setData(new Bundle());
                messageObtain.sendToTarget();
            }
        } else {
            Handler handler = this.e;
            if (handler != null) {
                Message.obtain(handler, com.google.zxing.client.android.R$id.zxing_decode_failed).sendToTarget();
            }
        }
        if (this.e != null) {
            Message.obtain(this.e, com.google.zxing.client.android.R$id.zxing_possible_result_points, a31.e(this.d.d(), aujVar)).sendToTarget();
        }
        h();
    }

    public final void h() {
        this.a.s(this.j);
    }

    public void i(Rect rect) {
        this.f = rect;
    }

    public void j(l85 l85Var) {
        this.d = l85Var;
    }

    public void k() {
        k9o.a();
        HandlerThread handlerThread = new HandlerThread(k);
        this.b = handlerThread;
        handlerThread.start();
        this.c = new Handler(this.b.getLooper(), this.i);
        this.g = true;
        h();
    }

    public void l() {
        k9o.a();
        synchronized (this.h) {
            this.g = false;
            this.c.removeCallbacksAndMessages(null);
            this.b.quit();
        }
    }
}
