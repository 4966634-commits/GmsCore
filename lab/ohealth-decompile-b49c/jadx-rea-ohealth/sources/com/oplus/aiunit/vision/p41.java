package com.oplus.aiunit.vision;

import android.bluetooth.BluetoothAdapter;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* loaded from: classes10.dex */
public abstract class p41 implements kp9 {
    public Context i;
    public zph j;
    public final Handler k = new a(Looper.getMainLooper());

    public class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            int i = message.what;
            if (i == 1002 || i == 1003) {
                p41.this.e();
            }
        }
    }

    public p41(Context context) {
        this.i = context.getApplicationContext();
    }

    @Override // com.oplus.aiunit.vision.kp9
    public void a(zph zphVar) {
        this.j = null;
    }

    public BluetoothAdapter c() {
        return BluetoothAdapter.getDefaultAdapter();
    }

    public void d(zw1 zw1Var) {
        zph zphVar = this.j;
        if (zphVar != null) {
            zphVar.f(zw1Var);
        }
    }

    public void e() {
        zph zphVar = this.j;
        if (zphVar != null) {
            zphVar.g();
        }
    }

    public void f(zph zphVar) {
        this.j = zphVar;
    }
}
