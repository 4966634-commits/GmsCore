package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.lang.ref.WeakReference;

/* loaded from: classes7.dex */
public abstract class vxk {
    public a a = new a(this);
    public Context b;

    public static class a extends Handler {
        public vxk a;

        public a(vxk vxkVar) {
            super(Looper.getMainLooper());
            this.a = (vxk) new WeakReference(vxkVar).get();
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            vxk vxkVar = this.a;
            if (vxkVar != null) {
                vxkVar.b(message);
            }
        }
    }

    public vxk(Context context) {
        this.b = context;
    }

    public abstract void b(Message message);

    public void c(int i, int i2, long j) {
    }
}
