package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCallback;
import android.os.Handler;
import android.os.HandlerThread;
import android.text.TextUtils;
import com.lifesense.plugin.ble.data.LSDeviceInfo;
import java.util.HashMap;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

@SuppressLint({"NewApi"})
/* loaded from: classes7.dex */
public final class l5q extends n3q implements m8q {
    public static l5q i;
    public HandlerThread d;
    public Handler e;
    public Queue f = new ConcurrentLinkedQueue();
    public a5q g;
    public Map h;

    public l5q() {
        HandlerThread handlerThread = new HandlerThread("GattClientThread", 10);
        this.d = handlerThread;
        handlerThread.start();
        this.e = new Handler(this.d.getLooper());
        this.h = new HashMap();
    }

    public static synchronized l5q p() {
        l5q l5qVar = i;
        if (l5qVar != null) {
            return l5qVar;
        }
        l5q l5qVar2 = new l5q();
        i = l5qVar2;
        return l5qVar2;
    }

    public void A(String str, BluetoothGatt bluetoothGatt, boolean z) {
        if (x(str) == null) {
            m(k("no permission to send close gatt again:" + bluetoothGatt + "; device=" + str, 1));
            return;
        }
        if (bluetoothGatt != null) {
            C(str);
            p6q.p().s(bluetoothGatt, str, this);
        } else {
            BluetoothGatt bluetoothGattX = x(str);
            C(str);
            p6q.p().s(bluetoothGattX, str, this);
        }
    }

    public final synchronized a5q B() throws Throwable {
        l5q l5qVar;
        try {
            try {
                Queue queue = this.f;
                if (queue == null || queue.isEmpty()) {
                    this.g = null;
                    m5q.c(this, "no next connect bluetooth device,is empty...", 1);
                    return null;
                }
                this.f.remove(this.g);
                a5q a5qVar = (a5q) this.f.peek();
                this.g = a5qVar;
                if (a5qVar == null) {
                    this.g = null;
                    m5q.c(this, "no next bluetooth device to connect,is null... ", 1);
                    return null;
                }
                try {
                    m(l(null, "next connect device is[" + a5qVar.e() + "]", com.lifesense.plugin.ble.b.a.a.Warning_Message, null, true));
                    return this.g;
                } catch (Throwable th) {
                    th = th;
                    l5qVar = this;
                    Throwable th2 = th;
                    throw th2;
                }
            } catch (Throwable th3) {
                th = th3;
                l5qVar = this;
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }

    public void C(String str) {
        Map map;
        if (TextUtils.isEmpty(str) || (map = this.h) == null || map.size() == 0) {
            return;
        }
        String str2 = str;
        for (String str3 : this.h.keySet()) {
            if (str3.equalsIgnoreCase(str)) {
                str2 = str3;
            }
        }
        this.h.remove(str2);
    }

    public final a5q D(String str) {
        Queue queue;
        if (!TextUtils.isEmpty(str) && (queue = this.f) != null && !queue.isEmpty()) {
            for (a5q a5qVar : this.f) {
                if (a5qVar != null && a5qVar.e() != null && str.equalsIgnoreCase(a5qVar.e())) {
                    return a5qVar;
                }
            }
        }
        return null;
    }

    public final void E(String str) {
        Queue queue = this.f;
        if (queue == null || queue.size() <= 0) {
            return;
        }
        a5q a5qVarD = D(str);
        if (a5qVarD != null) {
            this.f.remove(a5qVarD);
            return;
        }
        m(k("failed to remove device from connecting queue:" + this.f.toString() + "; key=" + str, 3));
    }

    @Override // com.oplus.aiunit.vision.m8q
    public void b(String str, BluetoothGatt bluetoothGatt, boolean z) throws Throwable {
        if (this.e == null) {
            return;
        }
        if (bluetoothGatt == null && !z) {
            m(j(str, "failed to create gatt obj,is null..." + str, com.lifesense.plugin.ble.b.a.a.Warning_Message, null, true));
            r(str);
            return;
        }
        if (bluetoothGatt == null || !z) {
            return;
        }
        a5q a5qVar = this.g;
        if (a5qVar != null && a5qVar.d() != null && (this.g.d() instanceof m3q)) {
            ((m3q) this.g.d()).a(bluetoothGatt, str);
        }
        s(str, bluetoothGatt);
    }

    @Override // com.oplus.aiunit.vision.m8q
    public void d(String str, boolean z) throws Throwable {
        if (z) {
            C(str);
        }
        r(str);
    }

    public void r(String str) throws Throwable {
        a5q a5qVar;
        if (this.e == null || TextUtils.isEmpty(str) || (a5qVar = this.g) == null || TextUtils.isEmpty(a5qVar.e())) {
            return;
        }
        if (str.equalsIgnoreCase(this.g.e())) {
            a5q a5qVarB = B();
            this.g = a5qVarB;
            if (a5qVarB == null) {
                return;
            }
            this.e.postDelayed(new w5q(this), 5000L);
            return;
        }
        m(k("request connect next device from [" + str + "]; current connecting device[" + this.g.e() + "]", 1));
    }

    public void s(String str, BluetoothGatt bluetoothGatt) {
        Map map;
        if (bluetoothGatt == null || TextUtils.isEmpty(str) || this.h == null) {
            return;
        }
        String strG = d5q.g(str);
        BluetoothGatt bluetoothGattX = x(strG);
        if (bluetoothGattX == null) {
            map = this.h;
        } else {
            m(j(str, "not released gatt obj:" + bluetoothGattX, com.lifesense.plugin.ble.b.a.a.Warning_Message, null, true));
            this.h.remove(strG);
            map = this.h;
        }
        map.put(strG, bluetoothGatt);
    }

    public boolean t(BluetoothGatt bluetoothGatt, String str, boolean z) {
        E(str);
        if (bluetoothGatt == null) {
            A(str, x(str), true);
            return true;
        }
        p6q.p().H(bluetoothGatt, str);
        return true;
    }

    public final boolean u(a5q a5qVar) {
        Queue queue;
        boolean z = false;
        if (this.g != null && (queue = this.f) != null && queue.size() != 0 && a5qVar != null && a5qVar.d() != null && a5qVar.e() != null) {
            String strE = a5qVar.e();
            if (a5qVar.d() instanceof m3q) {
                ((m3q) a5qVar.d()).b(strE);
            }
            this.e.post(new g6q(this));
            BluetoothGatt bluetoothGattX = x(strE);
            z = true;
            if (bluetoothGattX == null) {
                p6q.p().z(this.g, this);
                return true;
            }
            a5q a5qVar2 = new a5q(strE, a5qVar.c(), a5qVar.d());
            m(j(strE, "released gatt obj=" + d5q.d(bluetoothGattX) + " {" + strE + "}", com.lifesense.plugin.ble.b.a.a.Warning_Message, null, true));
            p6q.p().s(bluetoothGattX, strE, this);
            this.e.postDelayed(new q6q(this, a5qVar2, strE), 5000L);
        }
        return z;
    }

    public synchronized boolean w(String str, LSDeviceInfo lSDeviceInfo, BluetoothDevice bluetoothDevice, BluetoothGattCallback bluetoothGattCallback) throws Throwable {
        try {
            if (bluetoothDevice != null && bluetoothGattCallback != null) {
                try {
                    if (BluetoothAdapter.checkBluetoothAddress(bluetoothDevice.getAddress())) {
                        if (this.f.isEmpty() || this.f.size() == 0) {
                            m5q.c(this, "connecting device now >> " + str, 1);
                            a5q a5qVar = new a5q(str, bluetoothDevice, bluetoothGattCallback);
                            this.g = a5qVar;
                            a5qVar.a(lSDeviceInfo);
                            this.f.add(this.g);
                            return u(this.g);
                        }
                        if (D(str) != null) {
                            m(l(str, "no permission to add device in queue again,is exist :" + str, com.lifesense.plugin.ble.b.a.a.Connection_Queue, null, true));
                            return false;
                        }
                        a5q a5qVar2 = new a5q(str, bluetoothDevice, bluetoothGattCallback);
                        a5qVar2.a(lSDeviceInfo);
                        this.f.add(a5qVar2);
                        m(l(str, "waiting for connect,queue=[" + d5q.j(this.f) + "]", com.lifesense.plugin.ble.b.a.a.Connection_Queue, null, true));
                        return false;
                    }
                } catch (Throwable th) {
                    th = th;
                    throw th;
                }
            }
            m(j(null, "failed to send connect request with device [" + (bluetoothDevice == null ? AbstractJsonLexerKt.NULL : bluetoothDevice.getAddress()) + "]", com.lifesense.plugin.ble.b.a.a.Warning_Message, null, true));
            return false;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public BluetoothGatt x(String str) {
        Map map;
        if (!TextUtils.isEmpty(str) && (map = this.h) != null && map.size() != 0) {
            for (String str2 : this.h.keySet()) {
                if (str2.equalsIgnoreCase(str)) {
                    return (BluetoothGatt) this.h.get(str2);
                }
            }
        }
        return null;
    }

    public void b() {
        Queue queue = this.f;
        if (queue != null) {
            queue.clear();
            this.f = new ConcurrentLinkedQueue();
            m(j(null, "remove all connecting obj....", com.lifesense.plugin.ble.b.a.a.Operating_Msg, null, true));
        }
    }
}
