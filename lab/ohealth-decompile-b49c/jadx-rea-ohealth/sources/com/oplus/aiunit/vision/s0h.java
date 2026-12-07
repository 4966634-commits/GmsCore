package com.oplus.aiunit.vision;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* loaded from: classes9.dex */
public class s0h {
    public boolean a;
    public final Handler b = new Handler(Looper.getMainLooper(), new a());

    public static final class a implements Handler.Callback {
        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != 1) {
                return false;
            }
            ((d0h) message.obj).recycle();
            return true;
        }
    }

    public synchronized void a(d0h<?> d0hVar, boolean z) {
        try {
            if (this.a || z) {
                this.b.obtainMessage(1, d0hVar).sendToTarget();
            } else {
                this.a = true;
                d0hVar.recycle();
                this.a = false;
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
