package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattDescriptor;
import android.text.TextUtils;
import com.lifesense.plugin.ble.data.LSDeviceInfo;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Queue;

@SuppressLint({"NewApi"})
/* loaded from: classes7.dex */
public final class paq extends n3q {
    public String f;
    public LSDeviceInfo g;
    public saq h;
    public haq i;
    public Runnable j = new uaq(this);
    public Queue d = new LinkedList();
    public daq e = null;

    public paq(saq saqVar, haq haqVar) {
        this.h = saqVar;
        this.i = haqVar;
        if (saqVar != null) {
            this.f = saqVar.a();
            this.g = saqVar.l();
        }
    }

    private void I() {
        saq saqVar = this.h;
        if (saqVar == null || saqVar.n() == null) {
            return;
        }
        this.h.n().removeCallbacks(this.j);
    }

    public final void A(boolean z) {
        if (z) {
            I();
            this.h.n().postDelayed(this.j, 10000L);
        }
    }

    public final synchronized boolean B(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, BluetoothGattDescriptor bluetoothGattDescriptor) throws Throwable {
        try {
            try {
                com.lifesense.plugin.ble.b.a.a aVar = com.lifesense.plugin.ble.b.a.a.Close_Character;
                if (!x(aVar, bluetoothGatt, bluetoothGattCharacteristic)) {
                    return false;
                }
                if (bluetoothGattDescriptor == null) {
                    return false;
                }
                m(k("try to disable characterisci >> " + d5q.k(bluetoothGattCharacteristic.getUuid()) + "; gatt obj==" + bluetoothGatt + "; characteristic =" + bluetoothGattCharacteristic, 1));
                String strK = d5q.k(bluetoothGattCharacteristic.getUuid());
                if (!bluetoothGatt.setCharacteristicNotification(bluetoothGattCharacteristic, false)) {
                    m(j(this.f, "failed to disable characteristic notify,has exception...", aVar, strK, false));
                    return false;
                }
                bluetoothGattDescriptor.setValue(BluetoothGattDescriptor.DISABLE_NOTIFICATION_VALUE);
                boolean zWriteDescriptor = bluetoothGatt.writeDescriptor(bluetoothGattDescriptor);
                if (!zWriteDescriptor) {
                    m(j(this.f, "failed to disable characteristic,has exception...", aVar, strK, false));
                }
                return zWriteDescriptor;
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public synchronized boolean C(daq daqVar) throws Throwable {
        Throwable th;
        paq paqVar;
        paq paqVar2;
        try {
            if (daqVar == null) {
                return false;
            }
            try {
                Queue queue = this.d;
                if (queue == null || queue.size() == 0) {
                    this.e = null;
                    return false;
                }
                daq daqVar2 = this.e;
                try {
                    if (daqVar2 != null) {
                        try {
                            if (daqVar.equals(daqVar2)) {
                                I();
                                boolean zRemove = this.d.remove(daqVar);
                                this.e = null;
                                return zRemove;
                            }
                            m(j(this.f, "failed to remove this gatt action=" + daqVar.toString() + "; current obj=" + this.e.toString(), com.lifesense.plugin.ble.b.a.a.Warning_Message, null, true));
                            return false;
                        } catch (Throwable th2) {
                            th = th2;
                            paqVar = this;
                            th = th;
                            throw th;
                        }
                    }
                    try {
                        try {
                            m(j(this.f, "failed to remove this gatt action=" + daqVar.l(), com.lifesense.plugin.ble.b.a.a.Program_Exception, null, true));
                            return false;
                        } catch (Throwable th3) {
                            th = th3;
                            paqVar2 = this;
                            th = th;
                            paqVar = paqVar2;
                            throw th;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        paqVar2 = this;
                    }
                } catch (Throwable th5) {
                    th = th5;
                }
            } catch (Throwable th6) {
                th = th6;
                paqVar = this;
            }
        } catch (Throwable th7) {
            th = th7;
        }
    }

    public void E() {
        this.d = new LinkedList();
    }

    public void G() {
        Queue queue;
        if (this.i == null || (queue = this.d) == null || queue.size() == 0) {
            return;
        }
        I();
        LinkedList linkedList = new LinkedList(this.d);
        this.d = new LinkedList();
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            this.i.b((daq) it.next());
        }
    }

    public daq H() {
        return this.e;
    }

    public synchronized daq o(boolean z) {
        Queue queue = this.d;
        if (queue != null && queue.size() != 0) {
            daq daqVar = (daq) this.d.peek();
            if (daqVar == null) {
                return null;
            }
            if (z) {
                m5q.c(this, "next gatt event:" + daqVar.l(), 3);
            }
            return daqVar;
        }
        return null;
    }

    public synchronized void q() {
        try {
            if (this.e != null) {
                return;
            }
            boolean zT = true;
            daq daqVarO = o(true);
            this.e = daqVarO;
            if (daqVarO == null) {
                return;
            }
            I();
            BluetoothGatt bluetoothGattA = this.e.a();
            BluetoothGattCharacteristic bluetoothGattCharacteristicG = this.e.g();
            if (com.lifesense.plugin.ble.a.a.o.ReadCharacteristic == this.e.h()) {
                zT = u(bluetoothGattA, bluetoothGattCharacteristicG);
            } else if (com.lifesense.plugin.ble.a.a.o.WriteCharacteristic == this.e.h() && this.e.i() != null) {
                bluetoothGattCharacteristicG.setValue(this.e.i().l());
                zT = w(bluetoothGattA, bluetoothGattCharacteristicG, this.e.k(), this.e.j());
            } else if (com.lifesense.plugin.ble.a.a.o.EnableCharacteristic == this.e.h()) {
                zT = v(bluetoothGattA, bluetoothGattCharacteristicG, bluetoothGattCharacteristicG.getDescriptor(p9q.p));
            } else if (com.lifesense.plugin.ble.a.a.o.DisableCharacteristic == this.e.h()) {
                zT = B(bluetoothGattA, bluetoothGattCharacteristicG, bluetoothGattCharacteristicG.getDescriptor(p9q.p));
            } else {
                if (com.lifesense.plugin.ble.a.a.o.ReadRssi != this.e.h()) {
                    if (com.lifesense.plugin.ble.a.a.o.DisableDone != this.e.h() && com.lifesense.plugin.ble.a.a.o.EnableDone != this.e.h() && com.lifesense.plugin.ble.a.a.o.ReadDone != this.e.h()) {
                        if (com.lifesense.plugin.ble.a.a.o.RequestMtu == this.e.h()) {
                            zT = t(bluetoothGattA, this.e.o());
                        } else {
                            zT = false;
                        }
                    }
                    this.i.a(this.e, zT);
                }
                zT = bluetoothGattA.readRemoteRssi();
            }
            A(zT);
            this.i.a(this.e, zT);
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void r(daq daqVar) throws Throwable {
        try {
            if (daqVar != null) {
                this.d.add(daqVar);
                return;
            }
            try {
                m(j(this.f, "failed to add gatt affairs,is null...", com.lifesense.plugin.ble.b.a.a.Warning_Message, null, true));
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public final synchronized boolean t(BluetoothGatt bluetoothGatt, int i) throws Throwable {
        try {
            if (bluetoothGatt == null) {
                m(j(this.f, "failed request mtu2:" + i + "; status=" + i, com.lifesense.plugin.ble.b.a.a.Gatt_Message, null, true));
                return false;
            }
            if (i <= 20) {
                m(j(this.f, "failed to request mtu:" + i + "; status=" + i, com.lifesense.plugin.ble.b.a.a.Gatt_Message, null, true));
                return true;
            }
            try {
                boolean zRequestMtu = bluetoothGatt.requestMtu(i);
                m(j(this.f, "request mtu:" + i + "; status=" + zRequestMtu, com.lifesense.plugin.ble.b.a.a.Gatt_Message, null, true));
                return zRequestMtu;
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public final synchronized boolean u(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic) throws Throwable {
        try {
            try {
                com.lifesense.plugin.ble.b.a.a aVar = com.lifesense.plugin.ble.b.a.a.Read_Character;
                if (!x(aVar, bluetoothGatt, bluetoothGattCharacteristic)) {
                    return false;
                }
                String strK = d5q.k(bluetoothGattCharacteristic.getUuid());
                if (zaq.d(bluetoothGattCharacteristic)) {
                    boolean characteristic = bluetoothGatt.readCharacteristic(bluetoothGattCharacteristic);
                    if (!characteristic) {
                        m(j(this.f, "failed to read characteristic,has exception...", aVar, strK, false));
                    }
                    return characteristic;
                }
                m(j(this.f, "no permission to read characteristic=[" + bluetoothGattCharacteristic + "] ; permission=" + bluetoothGattCharacteristic.getProperties(), aVar, strK, false));
                return false;
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            throw th;
        }
    }

    public final synchronized boolean v(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, BluetoothGattDescriptor bluetoothGattDescriptor) throws Throwable {
        try {
            try {
                com.lifesense.plugin.ble.b.a.a aVar = com.lifesense.plugin.ble.b.a.a.Enable_Character;
                if (!x(aVar, bluetoothGatt, bluetoothGattCharacteristic)) {
                    return false;
                }
                if (bluetoothGattDescriptor == null) {
                    return false;
                }
                String strK = d5q.k(bluetoothGattCharacteristic.getUuid());
                if (!bluetoothGatt.setCharacteristicNotification(bluetoothGattCharacteristic, true)) {
                    m(j(this.f, "failed to enable characteristic notify,has exception...", aVar, strK, false));
                    return false;
                }
                if ((bluetoothGattCharacteristic.getProperties() & 32) == 32) {
                    bluetoothGattDescriptor.setValue(BluetoothGattDescriptor.ENABLE_INDICATION_VALUE);
                } else {
                    bluetoothGattDescriptor.setValue(BluetoothGattDescriptor.ENABLE_NOTIFICATION_VALUE);
                }
                boolean zWriteDescriptor = bluetoothGatt.writeDescriptor(bluetoothGattDescriptor);
                if (!zWriteDescriptor) {
                    m(j(this.f, "failed to enable characteristic,has exception...", aVar, strK, false));
                }
                return zWriteDescriptor;
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public final synchronized boolean w(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, boolean z, String str) throws Throwable {
        paq paqVar;
        Throwable th;
        com.lifesense.plugin.ble.b.a.a aVar;
        paq paqVar2;
        try {
            try {
                aVar = com.lifesense.plugin.ble.b.a.a.Write_Response;
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            th = th3;
            paqVar = this;
        }
        if (x(aVar, bluetoothGatt, bluetoothGattCharacteristic)) {
            byte[] value = bluetoothGattCharacteristic.getValue();
            String strK = d5q.k(bluetoothGattCharacteristic.getUuid());
            try {
                if (zaq.e(bluetoothGattCharacteristic)) {
                    try {
                        String strA = o3q.A(value);
                        m5q.c(this, "write value=" + strA + "; length=" + value.length + "; characteristic=" + strK, 3);
                        if (!TextUtils.isEmpty(str)) {
                            strA = strA + "; status=" + str;
                        }
                        if (z) {
                            x5q.a().d(this.f, aVar, true, strA, strK);
                            aVar = aVar;
                        }
                        boolean zWriteCharacteristic = bluetoothGatt.writeCharacteristic(bluetoothGattCharacteristic);
                        if (zWriteCharacteristic) {
                            paqVar2 = this;
                        } else {
                            paqVar2 = this;
                            paqVar2.m(paqVar2.j(this.f, "failed to write characteristic,has exception >> {" + o3q.A(value) + "}", aVar, strK, false));
                        }
                        return zWriteCharacteristic;
                    } catch (Throwable th4) {
                        th = th4;
                        paqVar = this;
                    }
                } else {
                    try {
                        paqVar = this;
                        try {
                            paqVar.m(paqVar.j(this.f, "no permission to write characteristic=[" + strK + "]; permission=" + bluetoothGattCharacteristic.getProperties() + "; data=" + o3q.A(value), aVar, strK, false));
                            return false;
                        } catch (Throwable th5) {
                            th = th5;
                        }
                    } catch (Throwable th6) {
                        th = th6;
                        th = th;
                        paqVar = this;
                        throw th;
                    }
                }
            } catch (Throwable th7) {
                th = th7;
            }
            th = th;
            throw th;
        }
        return false;
    }

    public final boolean x(com.lifesense.plugin.ble.b.a.a aVar, BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic) {
        if (bluetoothGatt == null) {
            m(j(this.f, "action=" + aVar + "; status=false; reason=gatt is null..", aVar, null, false));
            return false;
        }
        if (bluetoothGattCharacteristic != null) {
            return true;
        }
        m(j(this.f, "action=" + aVar + "; status=false; reason=characteristic is null..", aVar, null, false));
        return false;
    }

    public Queue z() {
        return new LinkedList(this.d);
    }
}
