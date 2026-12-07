package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCharacteristic;
import com.lifesense.plugin.ble.data.LSConnectState;
import com.lifesense.plugin.ble.data.LSDeviceInfo;
import com.lifesense.plugin.ble.data.LSDisconnectStatus;
import java.util.Iterator;
import java.util.List;
import java.util.Queue;
import java.util.UUID;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

@SuppressLint({"DefaultLocale", "NewApi"})
/* loaded from: classes7.dex */
public abstract class a9q extends z9q {
    public paq d;
    public xaq e;
    public String f;
    public String g;
    public LSConnectState h;
    public LSDeviceInfo i;
    public boolean j;
    public BluetoothGatt k;
    public BluetoothGatt l;
    public boolean m;
    public com.lifesense.plugin.ble.a.a.o n;
    public boolean o;
    public long p;
    public boolean q;
    public boolean r;
    public haq s = new d9q(this);

    @SuppressLint({"NewApi"})
    public m3q t = new q9q(this);

    public a9q(String str) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Z(com.lifesense.plugin.ble.a.a.o oVar, UUID uuid, UUID uuid2) {
        if (com.lifesense.plugin.ble.a.a.o.EnableDone != oVar && com.lifesense.plugin.ble.a.a.o.DisableDone != oVar && com.lifesense.plugin.ble.a.a.o.ReadDone != oVar) {
            s(oVar, uuid, uuid2);
            return;
        }
        if (oVar == this.n) {
            return;
        }
        m(l(this.g, "characteristic status change=" + oVar, com.lifesense.plugin.ble.b.a.a.Callback_Message, null, true));
        this.n = oVar;
        s(oVar, uuid, uuid2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void w0() {
        xaq xaqVar = this.e;
        if (xaqVar == null) {
            return;
        }
        Iterator it = xaqVar.d().iterator();
        while (it.hasNext()) {
            a9q a9qVar = this;
            a9qVar.m(a9qVar.l(this.g, zaq.c((BluetoothGattCharacteristic) it.next(), "Read"), com.lifesense.plugin.ble.b.a.a.Gatt_Message, null, true));
            this = a9qVar;
        }
        a9q a9qVar2 = this;
        Iterator it2 = a9qVar2.e.e().iterator();
        while (it2.hasNext()) {
            a9qVar2.m(a9qVar2.l(a9qVar2.g, zaq.c((BluetoothGattCharacteristic) it2.next(), "Write"), com.lifesense.plugin.ble.b.a.a.Gatt_Message, null, true));
        }
        Iterator it3 = a9qVar2.e.f().iterator();
        while (it3.hasNext()) {
            a9qVar2.m(a9qVar2.l(a9qVar2.g, zaq.c((BluetoothGattCharacteristic) it3.next(), "Enable"), com.lifesense.plugin.ble.b.a.a.Gatt_Message, null, true));
        }
    }

    public synchronized void J() {
        paq paqVar = this.d;
        if (paqVar != null) {
            paqVar.q();
        }
    }

    public Queue K() {
        paq paqVar = this.d;
        if (paqVar == null) {
            return null;
        }
        return paqVar.z();
    }

    public boolean L() {
        paq paqVar = this.d;
        if (paqVar == null) {
            return false;
        }
        paqVar.E();
        return true;
    }

    public void S(saq saqVar) {
        this.d = new paq(saqVar, this.s);
        com.lifesense.plugin.ble.a.h.d(new v9q(this));
    }

    public void T(String str, UUID uuid, UUID uuid2, int i, int i2, com.lifesense.plugin.ble.a.a.u uVar, byte[] bArr) throws Throwable {
        if (str == null || str.length() == 0) {
            return;
        }
        int length = str.length() / 40;
        int length2 = str.length() % 40;
        for (int i3 = 0; i3 < length; i3++) {
            int i4 = i3 * 40;
            String strSubstring = str.substring(i4, i4 + 40);
            kbq kbqVar = new kbq();
            kbqVar.g(i2);
            kbqVar.d(strSubstring);
            kbqVar.e(uuid);
            kbqVar.h(uuid2);
            kbqVar.b(i);
            kbqVar.c(uVar);
            daq daqVar = new daq(this.k, kbqVar);
            daqVar.d(com.lifesense.plugin.ble.a.a.o.WriteCharacteristic);
            daqVar.e(E());
            daqVar.f(v(uuid2, i, bArr));
            this.d.r(daqVar);
        }
        if (length2 > 0) {
            String strSubstring2 = str.substring(length * 40, str.length());
            kbq kbqVar2 = new kbq();
            kbqVar2.g(i2);
            kbqVar2.e(uuid);
            kbqVar2.d(strSubstring2);
            kbqVar2.h(uuid2);
            kbqVar2.b(i);
            kbqVar2.c(uVar);
            daq daqVar2 = new daq(this.k, kbqVar2);
            daqVar2.d(com.lifesense.plugin.ble.a.a.o.WriteCharacteristic);
            daqVar2.e(E());
            daqVar2.f(v(uuid2, i, bArr));
            this.d.r(daqVar2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0087 A[Catch: all -> 0x0052, LOOP:0: B:28:0x0081->B:30:0x0087, LOOP_END, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0052, blocks: (B:11:0x0017, B:14:0x001e, B:15:0x0023, B:17:0x0029, B:19:0x003b, B:23:0x0059, B:30:0x0087), top: B:50:0x0017 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized boolean U(List list) throws Throwable {
        a9q a9qVar;
        Throwable th;
        a9q a9qVar2;
        try {
            try {
                xaq xaqVar = this.e;
                if (xaqVar != null && xaqVar.i()) {
                    this.n = com.lifesense.plugin.ble.a.a.o.ReadCharacteristic;
                    bluetoothGattCharacteristicA = null;
                    boolean z = true;
                    if (list != null) {
                        try {
                            if (list.size() == 0) {
                                for (BluetoothGattCharacteristic bluetoothGattCharacteristicA : this.e.d()) {
                                    daq daqVar = new daq(this.k);
                                    daqVar.c(bluetoothGattCharacteristicA);
                                    daqVar.d(com.lifesense.plugin.ble.a.a.o.ReadCharacteristic);
                                    this.d.r(daqVar);
                                }
                                daq daqVar2 = new daq(this.k);
                                daqVar2.d(com.lifesense.plugin.ble.a.a.o.ReadDone);
                                daqVar2.c(bluetoothGattCharacteristicA);
                                this.d.r(daqVar2);
                                this.d.q();
                            } else {
                                Iterator it = list.iterator();
                                int i = 0;
                                while (it.hasNext()) {
                                    bluetoothGattCharacteristicA = zaq.a((String) it.next(), this.e.d());
                                    if (bluetoothGattCharacteristicA != null) {
                                        i++;
                                        daq daqVar3 = new daq(this.k);
                                        daqVar3.c(bluetoothGattCharacteristicA);
                                        daqVar3.d(com.lifesense.plugin.ble.a.a.o.ReadCharacteristic);
                                        this.d.r(daqVar3);
                                    }
                                }
                                if (i > 0) {
                                    daq daqVar4 = new daq(this.k);
                                    daqVar4.d(com.lifesense.plugin.ble.a.a.o.ReadDone);
                                    daqVar4.c(bluetoothGattCharacteristicA);
                                    this.d.r(daqVar4);
                                    this.d.q();
                                }
                                z = i > 0;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            a9qVar = this;
                            throw th;
                        }
                    } else {
                        while (r1.hasNext()) {
                        }
                        daq daqVar22 = new daq(this.k);
                        daqVar22.d(com.lifesense.plugin.ble.a.a.o.ReadDone);
                        daqVar22.c(bluetoothGattCharacteristicA);
                        this.d.r(daqVar22);
                        this.d.q();
                    }
                    if (z) {
                        a9qVar2 = this;
                    } else {
                        a9qVar2 = this;
                        a9qVar2.m(a9qVar2.j(this.g, "failed to read characteristic:" + list + "; does not exist,status=" + z, com.lifesense.plugin.ble.b.a.a.Warning_Message, null, true));
                    }
                    return z;
                }
                m(l(this.g, "failed to read characteristic,unsupported...", com.lifesense.plugin.ble.b.a.a.Read_Character, null, false));
            } catch (Throwable th3) {
                th = th3;
                th = th;
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            a9qVar = this;
            th = th;
            throw th;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x001d A[Catch: all -> 0x00f0, TRY_ENTER, TryCatch #0 {all -> 0x00f0, blocks: (B:3:0x0001, B:5:0x0006, B:15:0x0023, B:39:0x00c0, B:32:0x0080, B:33:0x0084, B:37:0x00a5, B:14:0x001d), top: B:55:0x0001 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized boolean V(List list, Queue queue) throws Throwable {
        Throwable th;
        a9q a9qVar;
        a9q a9qVar2;
        try {
            try {
                xaq xaqVar = this.e;
                if (xaqVar != null && xaqVar.j()) {
                    if (queue != null) {
                        try {
                            if (queue.size() == 0) {
                                queue = this.e.f();
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            a9qVar = this;
                            throw th;
                        }
                    }
                    this.n = com.lifesense.plugin.ble.a.a.o.DisableCharacteristic;
                    bluetoothGattCharacteristicA = null;
                    boolean z = true;
                    if (list == null || list.size() == 0) {
                        for (BluetoothGattCharacteristic bluetoothGattCharacteristicA : queue) {
                            daq daqVar = new daq(this.k);
                            daqVar.c(bluetoothGattCharacteristicA);
                            daqVar.d(com.lifesense.plugin.ble.a.a.o.DisableCharacteristic);
                            this.d.r(daqVar);
                        }
                        daq daqVar2 = new daq(this.k);
                        daqVar2.d(com.lifesense.plugin.ble.a.a.o.DisableDone);
                        daqVar2.c(bluetoothGattCharacteristicA);
                        this.d.r(daqVar2);
                        this.d.q();
                    } else {
                        Iterator it = list.iterator();
                        int i = 0;
                        while (it.hasNext()) {
                            bluetoothGattCharacteristicA = zaq.a((String) it.next(), queue);
                            if (bluetoothGattCharacteristicA != null) {
                                i++;
                                daq daqVar3 = new daq(this.k);
                                daqVar3.c(bluetoothGattCharacteristicA);
                                daqVar3.d(com.lifesense.plugin.ble.a.a.o.DisableCharacteristic);
                                this.d.r(daqVar3);
                            }
                        }
                        if (i > 0) {
                            daq daqVar4 = new daq(this.k);
                            daqVar4.d(com.lifesense.plugin.ble.a.a.o.DisableDone);
                            daqVar4.c(bluetoothGattCharacteristicA);
                            this.d.r(daqVar4);
                            this.d.q();
                        }
                        z = i > 0;
                    }
                    if (z) {
                        a9qVar2 = this;
                    } else {
                        a9qVar2 = this;
                        a9qVar2.m(a9qVar2.j(this.g, "failed to disable characteristic:" + list + "; from{" + queue + "}", com.lifesense.plugin.ble.b.a.a.Warning_Message, null, true));
                    }
                    return z;
                }
                m(l(this.g, "failed to disable characteristic,unsupported...", com.lifesense.plugin.ble.b.a.a.Close_Character, null, false));
            } catch (Throwable th3) {
                th = th3;
                a9qVar = this;
                th = th;
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
        }
        return false;
    }

    public final void X(BluetoothGatt bluetoothGatt, int i, int i2) {
        if (this.j) {
            l5q.p().t(bluetoothGatt, this.f, false);
            l5q.p().A(this.f, bluetoothGatt, false);
        } else if (this.m) {
            m(i(this.g, "no permission to sent discover service request repeatedly...", com.lifesense.plugin.ble.b.a.a.Warning_Message, null, true));
        } else {
            this.m = true;
            Y(bluetoothGatt, LSConnectState.GattConnected, i, i2);
        }
    }

    public final void Y(BluetoothGatt bluetoothGatt, LSConnectState lSConnectState, int i, int i2) {
        if (lSConnectState == this.h) {
            return;
        }
        this.h = lSConnectState;
        q(bluetoothGatt, lSConnectState, i, i2);
    }

    public void d0(String str, UUID uuid, UUID uuid2, int i, int i2, com.lifesense.plugin.ble.a.a.u uVar, byte[] bArr) throws Throwable {
        if (str == null || str.length() == 0) {
            return;
        }
        kbq kbqVar = new kbq();
        kbqVar.g(i2);
        kbqVar.d(str);
        kbqVar.e(uuid);
        kbqVar.h(uuid2);
        kbqVar.b(i);
        kbqVar.c(uVar);
        daq daqVar = new daq(this.k, kbqVar);
        daqVar.d(com.lifesense.plugin.ble.a.a.o.WriteCharacteristic);
        daqVar.e(E());
        daqVar.f(v(uuid2, i, bArr));
        this.d.r(daqVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x001d A[Catch: all -> 0x00f0, TRY_ENTER, TryCatch #0 {all -> 0x00f0, blocks: (B:3:0x0001, B:5:0x0006, B:15:0x0023, B:39:0x00c0, B:32:0x0080, B:33:0x0084, B:37:0x00a5, B:14:0x001d), top: B:55:0x0001 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized boolean e0(List list, Queue queue) throws Throwable {
        Throwable th;
        a9q a9qVar;
        a9q a9qVar2;
        try {
            try {
                xaq xaqVar = this.e;
                if (xaqVar != null && xaqVar.j()) {
                    if (queue != null) {
                        try {
                            if (queue.size() == 0) {
                                queue = this.e.f();
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            a9qVar = this;
                            throw th;
                        }
                    }
                    this.n = com.lifesense.plugin.ble.a.a.o.EnableCharacteristic;
                    bluetoothGattCharacteristicA = null;
                    boolean z = true;
                    if (list == null || list.size() == 0) {
                        for (BluetoothGattCharacteristic bluetoothGattCharacteristicA : queue) {
                            daq daqVar = new daq(this.k);
                            daqVar.c(bluetoothGattCharacteristicA);
                            daqVar.d(com.lifesense.plugin.ble.a.a.o.EnableCharacteristic);
                            this.d.r(daqVar);
                        }
                        daq daqVar2 = new daq(this.k);
                        daqVar2.d(com.lifesense.plugin.ble.a.a.o.EnableDone);
                        daqVar2.c(bluetoothGattCharacteristicA);
                        this.d.r(daqVar2);
                        this.d.q();
                    } else {
                        Iterator it = list.iterator();
                        int i = 0;
                        while (it.hasNext()) {
                            bluetoothGattCharacteristicA = zaq.a((String) it.next(), queue);
                            if (bluetoothGattCharacteristicA != null) {
                                i++;
                                daq daqVar3 = new daq(this.k);
                                daqVar3.c(bluetoothGattCharacteristicA);
                                daqVar3.d(com.lifesense.plugin.ble.a.a.o.EnableCharacteristic);
                                this.d.r(daqVar3);
                            }
                        }
                        if (i > 0) {
                            daq daqVar4 = new daq(this.k);
                            daqVar4.d(com.lifesense.plugin.ble.a.a.o.EnableDone);
                            daqVar4.c(bluetoothGattCharacteristicA);
                            this.d.r(daqVar4);
                            this.d.q();
                        }
                        z = i > 0;
                    }
                    if (z) {
                        a9qVar2 = this;
                    } else {
                        a9qVar2 = this;
                        a9qVar2.m(a9qVar2.j(this.g, "failed to enable characteristic:" + list + "; from{" + queue + "}", com.lifesense.plugin.ble.b.a.a.Warning_Message, null, true));
                    }
                    return z;
                }
                m(l(this.g, "failed to enable characteristic,unsupported...", com.lifesense.plugin.ble.b.a.a.Enable_Character, null, false));
            } catch (Throwable th3) {
                th = th3;
                a9qVar = this;
                th = th;
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
        }
        return false;
    }

    public synchronized daq h0(boolean z) {
        paq paqVar = this.d;
        if (paqVar == null) {
            return null;
        }
        return paqVar.o(z);
    }

    public final void i0(BluetoothGatt bluetoothGatt, int i, int i2) {
        this.d.G();
        this.r = true;
        if (this.o) {
            this.r = false;
        }
        this.m = false;
        w(LSDisconnectStatus.Close);
        Y(bluetoothGatt, LSConnectState.Disconnect, i, i2);
    }

    public boolean k0(int i) throws Throwable {
        if (this.k == null || i <= 20) {
            return false;
        }
        daq daqVarH = this.d.H();
        m(j(this.g, "try to request MTU:" + i + "; obj=" + d5q.d(this.k) + "; task=" + (daqVarH != null ? daqVarH.l() : AbstractJsonLexerKt.NULL), com.lifesense.plugin.ble.b.a.a.Gatt_Message, null, true));
        daq daqVar = new daq(this.k);
        daqVar.d(com.lifesense.plugin.ble.a.a.o.RequestMtu);
        daqVar.b(i);
        this.d.r(daqVar);
        this.d.q();
        return true;
    }

    public final daq z0() {
        paq paqVar = this.d;
        if (paqVar != null) {
            return paqVar.H();
        }
        return null;
    }
}
