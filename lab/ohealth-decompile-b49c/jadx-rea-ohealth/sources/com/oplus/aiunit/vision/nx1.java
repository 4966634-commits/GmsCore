package com.oplus.aiunit.vision;

import android.bluetooth.BluetoothDevice;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;

/* loaded from: classes12.dex */
public class nx1 {
    public static volatile nx1 g;
    public IntentFilter e;
    public boolean f;
    public List<c> b = new ArrayList();
    public List<b> c = new CopyOnWriteArrayList();
    public Set<d> d = new CopyOnWriteArraySet();
    public final a a = new a();

    public final class a extends BroadcastReceiver {
        public final void a(Intent intent) {
            BluetoothDevice bluetoothDevice = (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE");
            r6p.d("BluetoothReceiverManager", "blueAclDisconnect: " + d7b.a(bluetoothDevice.getAddress()) + " " + nx1.this.d.size());
            Iterator it = nx1.this.d.iterator();
            while (it.hasNext()) {
                ((d) it.next()).a(bluetoothDevice, 0, 0);
            }
        }

        public final void b(Intent intent) {
            BluetoothDevice bluetoothDevice = (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE");
            int intExtra = intent.getIntExtra("android.bluetooth.adapter.extra.CONNECTION_STATE", 0);
            int intExtra2 = intent.getIntExtra("android.bluetooth.adapter.extra.PREVIOUS_CONNECTION_STATE", 0);
            r6p.d("BluetoothReceiverManager", "bluetoothConnectionChanged: " + d7b.a(bluetoothDevice.getAddress()) + " status=" + intExtra + " preStatus=" + intExtra2 + " " + nx1.this.d.size());
            Iterator it = nx1.this.d.iterator();
            while (it.hasNext()) {
                ((d) it.next()).a(bluetoothDevice, intExtra, intExtra2);
            }
        }

        public final void c(Intent intent) {
            int intExtra = intent.getIntExtra("android.bluetooth.adapter.extra.STATE", 10);
            r6p.d("BluetoothReceiverManager", "bluetoothStateChange: " + intExtra);
            nx1.this.j(intExtra);
        }

        public final void d(Intent intent) {
            BluetoothDevice bluetoothDevice = (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE");
            if (bluetoothDevice == null) {
                r6p.b("BluetoothReceiverManager", "BluetoothReceiver [onReceive] device is null");
                return;
            }
            String address = bluetoothDevice.getAddress();
            int intExtra = intent.getIntExtra("android.bluetooth.device.extra.BOND_STATE", 10);
            r6p.d("BluetoothReceiverManager", "bondStateChanged: " + d7b.a(address) + " " + intExtra);
            nx1.this.k(address, intExtra);
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent == null) {
                r6p.b("BluetoothReceiverManager", "BluetoothReceiver onReceive intent is null");
                return;
            }
            String action = intent.getAction();
            r6p.d("BluetoothReceiverManager", "onReceive: action:" + action);
            if (!yx1.a.l()) {
                r6p.k("BluetoothReceiverManager", "onReceive: no permission");
                return;
            }
            if (TextUtils.equals(action, "android.bluetooth.device.action.BOND_STATE_CHANGED")) {
                d(intent);
                return;
            }
            if (TextUtils.equals(action, "android.bluetooth.adapter.action.STATE_CHANGED")) {
                c(intent);
            } else if (TextUtils.equals("android.bluetooth.device.action.ACL_DISCONNECTED", action)) {
                a(intent);
            } else if (TextUtils.equals("android.bluetooth.adapter.action.CONNECTION_STATE_CHANGED", action)) {
                b(intent);
            }
        }

        public a() {
        }
    }

    public interface b {
        void d(int i);
    }

    public interface c {
        void a(String str, int i);
    }

    public interface d {
        void a(BluetoothDevice bluetoothDevice, int i, int i2);
    }

    public nx1() {
        IntentFilter intentFilter = new IntentFilter();
        this.e = intentFilter;
        intentFilter.addAction("android.bluetooth.device.action.BOND_STATE_CHANGED");
        this.e.addAction("android.bluetooth.adapter.action.STATE_CHANGED");
        this.e.addAction("android.bluetooth.device.action.ACL_DISCONNECTED");
    }

    public static void h() {
        g.g();
        g = null;
    }

    public static nx1 i() {
        if (g == null) {
            synchronized (nx1.class) {
                try {
                    if (g == null) {
                        g = new nx1();
                    }
                } finally {
                }
            }
        }
        return g;
    }

    public void d(@NonNull b bVar) {
        this.c.add(bVar);
    }

    public void e(@NonNull c cVar) {
        this.b.add(cVar);
    }

    public void f(d dVar) {
        this.d.add(dVar);
    }

    public final void g() {
        this.b.clear();
        this.c.clear();
    }

    public final void j(int i) {
        r6p.a("BluetoothReceiverManager", "onBluetoothStateChanged: state:" + i);
        Iterator<b> it = this.c.iterator();
        while (it.hasNext()) {
            it.next().d(i);
        }
    }

    public final void k(String str, int i) {
        Iterator<c> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().a(str, i);
        }
    }

    public void l(@NonNull Context context) {
        if (this.f) {
            return;
        }
        orf.a(context, this.a, this.e, 2);
        this.f = true;
    }

    public void m(@NonNull b bVar) {
        this.c.remove(bVar);
    }

    public void n(@NonNull c cVar) {
        this.b.remove(cVar);
    }

    public void o(d dVar) {
        this.d.remove(dVar);
    }

    public void p(@NonNull Context context) {
        if (this.f) {
            context.unregisterReceiver(this.a);
        }
        this.f = false;
    }
}
