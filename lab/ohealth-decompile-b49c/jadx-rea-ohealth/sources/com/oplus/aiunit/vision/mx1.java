package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.bluetooth.BluetoothAdapter;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.oplus.aiunit.vision.nx1;

/* loaded from: classes10.dex */
public class mx1 {
    public final b a;
    public final boolean b;
    public String e;
    public int c = 0;
    public boolean d = false;
    public int f = 1;
    public boolean g = false;

    @SuppressLint({"HandlerLeak"})
    public Handler h = new a(jdc.a());
    public nx1.c i = new nx1.c() { // from class: com.oplus.aiunit.vision.lx1
        @Override // com.oplus.aiunit.vision.nx1.c
        public final void a(String str, int i) {
            this.a.m(str, i);
        }
    };

    public class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(@NonNull Message message) {
            int i = message.what;
            if (i != 1) {
                if (i != 2) {
                    return;
                }
                mx1.this.a.disconnect();
                return;
            }
            r6p.d("BluetoothPinMonitor", "passKey timeout");
            if (!mx1.this.d) {
                r6p.d("BluetoothPinMonitor", "not retry");
                return;
            }
            if (mx1.this.c >= mx1.this.f) {
                mx1.this.f = 0;
                mx1.this.d = false;
            }
            mx1.this.a.disconnect();
            mx1.this.a.connect();
            sendEmptyMessageDelayed(1, 12000L);
            mx1.this.c++;
        }
    }

    public interface b {
        boolean connect();

        void disconnect();
    }

    public mx1(String str, boolean z, b bVar) {
        this.e = str;
        this.b = z;
        this.a = bVar;
    }

    public void i() {
        k();
        int bondState = BluetoothAdapter.getDefaultAdapter().getRemoteDevice(this.e).getBondState();
        r6p.d("BluetoothPinMonitor", "createBond: bondState=" + bondState);
        if (!this.b || bondState != 10) {
            this.d = false;
            this.a.connect();
            return;
        }
        this.d = true;
        if (this.h.hasMessages(1)) {
            r6p.d("BluetoothPinMonitor", "createBond: bonding ignore");
        } else {
            this.a.connect();
            this.h.sendEmptyMessageDelayed(1, 12000L);
        }
    }

    public void j() {
        this.h.removeMessages(1);
        this.h.sendEmptyMessage(2);
    }

    public synchronized void k() {
        if (!this.g) {
            this.g = true;
            nx1.i().e(this.i);
        }
    }

    public boolean l() {
        return this.d;
    }

    public final /* synthetic */ void m(String str, int i) {
        if (TextUtils.equals(str, this.e)) {
            if (i == 11) {
                r6p.d("BluetoothPinMonitor", "BOND_BONDING");
                this.h.removeMessages(1);
                this.d = false;
            } else if (i == 12) {
                r6p.d("BluetoothPinMonitor", "BOND_BONDED");
                this.h.removeMessages(1);
                this.d = false;
            }
        }
    }

    public synchronized void n() {
        nx1.i().n(this.i);
        this.g = false;
    }
}
