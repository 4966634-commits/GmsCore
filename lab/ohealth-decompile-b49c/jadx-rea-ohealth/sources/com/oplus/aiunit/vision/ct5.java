package com.oplus.aiunit.vision;

import android.bluetooth.BluetoothAdapter;
import com.heytap.wearable.oaf.proto.OafRecorder$DeviceEventStore;

/* loaded from: classes10.dex */
public class ct5 {
    public final String a;
    public final m07 b;
    public final OafRecorder$DeviceEventStore.Builder c;
    public boolean d = false;
    public String e;
    public String f;

    public ct5(String str, m07 m07Var, OafRecorder$DeviceEventStore.Builder builder) {
        this.b = m07Var;
        this.c = builder;
        this.a = "Event:" + str.substring(str.length() - 5) + ":";
        builder.setMac(str);
    }

    public final void a(int i, int i2) {
        this.b.a(this.c.getConnectedTime(), i, i2, this.c.getMac(), this.c.getDisconnectedTime(), this.f);
    }

    public final void b(int i, String str, int i2, boolean z) {
        this.b.b(i, this.c.getDisconnectedTime(), str, i2, this.c.getMac(), this.c.getConnectedTime(), z, this.e);
    }

    public synchronized void c(boolean z) {
        r6p.d(this.a, "markCalledConnect: " + z);
        this.c.setCallConnectedTime(System.currentTimeMillis());
        this.d = true;
    }

    public synchronized boolean d(String str, int i) {
        int i2;
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            long callConnectedTime = jCurrentTimeMillis - this.c.getCallConnectedTime();
            int state = BluetoothAdapter.getDefaultAdapter().getState();
            if (state != 12) {
                str = "BtOff";
                i2 = 2;
            } else {
                i2 = 4;
            }
            boolean z = this.c.getCallDisconnectTime() > this.c.getCallConnectedTime();
            try {
                if (!this.d && !this.c.getConnected()) {
                    r6p.d(this.a, "onConnectFailed: ignore this ");
                    return false;
                }
                this.d = false;
                this.c.setConnected(false);
                this.c.setDisconnectedTime(jCurrentTimeMillis);
                b(i2, str, i, z);
                r6p.d(this.a, "DEVICE-DISC notify:true intent:" + z + " BT:" + state + " delay:" + callConnectedTime + " " + str);
                return true;
            } finally {
                r6p.d(this.a, "DEVICE-DISC notify:false intent:" + z + " BT:" + state + " delay:" + callConnectedTime + " " + str);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized boolean e(int i, int i2, String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long callConnectedTime = jCurrentTimeMillis - this.c.getCallConnectedTime();
        try {
            if (!this.d && this.c.getConnected()) {
                r6p.k(this.a, "onConnectSuccess: preIsConnected, connected again");
                return false;
            }
            this.d = false;
            this.c.setConnected(true);
            this.c.setConnectedTime(jCurrentTimeMillis);
            a(i, i2);
            r6p.d(this.a, "DEVICE-CONN notify:true delay:" + callConnectedTime + " " + str);
            return true;
        } finally {
            r6p.d(this.a, "DEVICE-CONN notify:false delay:" + callConnectedTime + " " + str);
        }
    }
}
