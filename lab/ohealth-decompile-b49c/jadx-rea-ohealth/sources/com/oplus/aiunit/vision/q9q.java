package com.oplus.aiunit.vision;

import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattDescriptor;
import java.util.UUID;

/* loaded from: classes7.dex */
public class q9q extends m3q {
    public final /* synthetic */ a9q a;

    public q9q(a9q a9qVar) {
        this.a = a9qVar;
    }

    @Override // com.oplus.aiunit.vision.m3q
    public void a(BluetoothGatt bluetoothGatt, String str) {
        a9q a9qVar = this.a;
        a9qVar.l = bluetoothGatt;
        a9qVar.n(bluetoothGatt);
    }

    @Override // com.oplus.aiunit.vision.m3q
    public void b(String str) {
        this.a.y(str);
    }

    @Override // com.oplus.aiunit.vision.m3q
    public void c(String str) {
        this.a.B(str);
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public synchronized void onCharacteristicChanged(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic) {
        Throwable th;
        UUID uuid;
        byte[] value;
        Exception exc;
        UUID uuid2;
        UUID uuid3;
        try {
            try {
                value = bluetoothGattCharacteristic.getValue();
                try {
                    uuid2 = bluetoothGattCharacteristic.getUuid();
                    try {
                        uuid3 = bluetoothGattCharacteristic.getService().getUuid();
                    } catch (Exception e) {
                        exc = e;
                        String str = "failed to get characteristic data,has exception >> " + exc.toString();
                        a9q a9qVar = this.a;
                        a9qVar.m(a9qVar.j(a9qVar.g, str, com.lifesense.plugin.ble.b.a.a.Gatt_Message, null, true));
                        this.a.C(null, uuid2, value);
                        return;
                    }
                } catch (Exception e2) {
                    exc = e2;
                    uuid2 = null;
                } catch (Throwable th2) {
                    th = th2;
                    uuid = null;
                    this.a.C(null, uuid, value);
                    throw th;
                }
            } catch (Exception e3) {
                exc = e3;
                value = null;
                uuid2 = null;
            } catch (Throwable th3) {
                th = th3;
                value = null;
                uuid = null;
            }
            if (value != null && value.length != 0) {
                this.a.q = false;
                String strA = o3q.A(value);
                m5q.c(this, "onChanged=" + strA + "; length=" + value.length + "; from=" + d5q.k(uuid2), 3);
                BluetoothGatt bluetoothGatt2 = this.a.k;
                if (bluetoothGatt2 != null && bluetoothGatt != null && !bluetoothGatt2.equals(bluetoothGatt)) {
                    strA = d5q.d(bluetoothGatt) + "{" + strA + "}";
                }
                String str2 = strA;
                if (this.a.v(uuid2, 0, value)) {
                    x5q.a().d(this.a.g, com.lifesense.plugin.ble.b.a.a.Receive_Data, true, str2, d5q.k(uuid2));
                }
                this.a.C(uuid3, uuid2, value);
                return;
            }
            a9q a9qVar2 = this.a;
            a9qVar2.m(a9qVar2.j(a9qVar2.g, "failed to get characteristic data....", com.lifesense.plugin.ble.b.a.a.Gatt_Message, null, true));
            this.a.C(uuid3, uuid2, value);
        } catch (Throwable th4) {
            th = th4;
        }
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public synchronized void onCharacteristicRead(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, int i) {
        Throwable th;
        byte[] value;
        UUID uuid;
        Exception exc;
        Exception exc2;
        UUID uuid2;
        UUID uuid3 = null;
        uuid3 = null;
        uuid3 = null;
        uuid3 = null;
        byte[] bArr = null;
        try {
            this.a.d.C(this.a.z0());
            value = bluetoothGattCharacteristic.getValue();
        } catch (Exception e) {
            exc = e;
            uuid = null;
        } catch (Throwable th2) {
            th = th2;
            value = null;
            uuid = null;
        }
        try {
            uuid = bluetoothGattCharacteristic.getUuid();
        } catch (Exception e2) {
            exc = e2;
            uuid = null;
            bArr = value;
            exc2 = exc;
            uuid2 = uuid;
            try {
                String str = "failed to read characteristic,excepetion >> " + exc2.toString() + " ; data=" + o3q.A(bArr);
                a9q a9qVar = this.a;
                a9qVar.m(a9qVar.l(a9qVar.g, str, com.lifesense.plugin.ble.b.a.a.Read_Character, null, true));
                this.a.z(uuid2, uuid, bArr);
            } catch (Throwable th3) {
                value = bArr;
                uuid3 = uuid2;
                th = th3;
                this.a.z(uuid3, uuid, value);
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            uuid = null;
        }
        try {
            uuid3 = bluetoothGattCharacteristic.getService().getUuid();
            String str2 = "onRead=" + o3q.y(value) + "; len=" + value.length + "; from=" + d5q.k(uuid3) + "[" + d5q.k(uuid) + "]; str=" + o3q.F(value);
            a9q a9qVar2 = this.a;
            a9qVar2.m(a9qVar2.l(a9qVar2.g, str2, com.lifesense.plugin.ble.b.a.a.Read_Character, null, true));
            this.a.z(uuid3, uuid, value);
        } catch (Exception e3) {
            uuid2 = uuid3;
            bArr = value;
            exc2 = e3;
            String str3 = "failed to read characteristic,excepetion >> " + exc2.toString() + " ; data=" + o3q.A(bArr);
            a9q a9qVar3 = this.a;
            a9qVar3.m(a9qVar3.l(a9qVar3.g, str3, com.lifesense.plugin.ble.b.a.a.Read_Character, null, true));
            this.a.z(uuid2, uuid, bArr);
        } catch (Throwable th5) {
            th = th5;
            this.a.z(uuid3, uuid, value);
            throw th;
        }
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public synchronized void onCharacteristicWrite(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, int i) {
        Throwable th;
        byte[] value;
        UUID uuid;
        Exception exc;
        com.lifesense.plugin.ble.a.a.u uVarA = com.lifesense.plugin.ble.a.a.u.UNKNOWN;
        try {
            if (this.a.z0() != null && this.a.z0().i() != null) {
                uVarA = this.a.z0().i().a();
            }
            this.a.d.C(this.a.z0());
            String str = "write success with status >> " + this.a.I() + "; data=" + o3q.y(null);
            a9q a9qVar = this.a;
            a9qVar.m(a9qVar.k(str, 3));
            value = bluetoothGattCharacteristic.getValue();
        } catch (Exception e) {
            exc = e;
            value = null;
            uuid = null;
        } catch (Throwable th2) {
            th = th2;
            value = null;
            uuid = null;
        }
        try {
            uuid = bluetoothGattCharacteristic.getUuid();
            try {
                try {
                    this.a.u(bluetoothGattCharacteristic.getService().getUuid(), uuid, value, uVarA);
                } catch (Exception e2) {
                    exc = e2;
                    String str2 = "faield to parse write characteristic callback,has exception >> " + exc.toString();
                    a9q a9qVar2 = this.a;
                    a9qVar2.m(a9qVar2.j(a9qVar2.g, str2, com.lifesense.plugin.ble.b.a.a.Write_Response, null, true));
                    this.a.u(null, uuid, value, uVarA);
                }
            } catch (Throwable th3) {
                th = th3;
                this.a.u(null, uuid, value, uVarA);
                throw th;
            }
        } catch (Exception e3) {
            exc = e3;
            uuid = null;
        } catch (Throwable th4) {
            th = th4;
            uuid = null;
            this.a.u(null, uuid, value, uVarA);
            throw th;
        }
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public synchronized void onConnectionStateChange(BluetoothGatt bluetoothGatt, int i, int i2) {
        if (bluetoothGatt != null) {
            try {
                if (bluetoothGatt.getDevice() != null && bluetoothGatt.getDevice().getAddress() != null) {
                    this.a.k = bluetoothGatt;
                    String strE = d5q.e(bluetoothGatt, i, i2, bluetoothGatt.getDevice().getAddress());
                    a9q a9qVar = this.a;
                    a9qVar.m(a9qVar.l(a9qVar.g, strE, com.lifesense.plugin.ble.b.a.a.Connect_State_Change, null, true));
                    BluetoothGatt bluetoothGatt2 = this.a.l;
                    if (bluetoothGatt2 != null && !bluetoothGatt2.equals(bluetoothGatt)) {
                        String str = "gatt exception,createObj=" + d5q.d(this.a.l) + "; thisObj=" + d5q.d(bluetoothGatt);
                        a9q a9qVar2 = this.a;
                        a9qVar2.m(a9qVar2.j(a9qVar2.g, str, com.lifesense.plugin.ble.b.a.a.Program_Exception, null, true));
                    }
                    if (i == 0 && i2 == 2) {
                        this.a.p = System.currentTimeMillis();
                        this.a.X(bluetoothGatt, i, i2);
                    } else {
                        this.a.i0(bluetoothGatt, i, i2);
                    }
                }
            } finally {
            }
        }
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public synchronized void onDescriptorWrite(BluetoothGatt bluetoothGatt, BluetoothGattDescriptor bluetoothGattDescriptor, int i) {
        a9q a9qVar;
        daq daqVarH0;
        try {
            com.lifesense.plugin.ble.a.a.o oVarH = com.lifesense.plugin.ble.a.a.o.Unknown;
            if (this.a.z0() != null) {
                oVarH = this.a.z0().h();
            }
            this.a.d.C(this.a.z0());
            try {
                try {
                    UUID uuid = bluetoothGattDescriptor.getCharacteristic().getService().getUuid();
                    UUID uuid2 = bluetoothGattDescriptor.getCharacteristic().getUuid();
                    String str = "characteristic=" + d5q.k(uuid) + "[" + d5q.k(uuid2) + "]; action=" + d5q.f(oVarH) + "; status=" + i;
                    a9q a9qVar2 = this.a;
                    a9qVar2.m(a9qVar2.l(a9qVar2.g, str, com.lifesense.plugin.ble.b.a.a.Gatt_Message, null, true));
                    this.a.Z(oVarH, uuid, uuid2);
                    daqVarH0 = this.a.h0(false);
                } catch (Throwable th) {
                    daq daqVarH02 = this.a.h0(false);
                    if (daqVarH02 == null) {
                        throw th;
                    }
                    if (com.lifesense.plugin.ble.a.a.o.ReadCharacteristic == daqVarH02.h() && com.lifesense.plugin.ble.a.a.o.WriteCharacteristic == daqVarH02.h()) {
                        throw th;
                    }
                    this.a.J();
                    throw th;
                }
            } catch (Exception e) {
                String str2 = "on descriptor write has exception >>" + e.toString();
                a9q a9qVar3 = this.a;
                a9qVar3.m(a9qVar3.l(a9qVar3.g, str2, com.lifesense.plugin.ble.b.a.a.Program_Exception, null, true));
                daq daqVarH03 = this.a.h0(false);
                if (daqVarH03 != null && (com.lifesense.plugin.ble.a.a.o.ReadCharacteristic != daqVarH03.h() || com.lifesense.plugin.ble.a.a.o.WriteCharacteristic != daqVarH03.h())) {
                    a9qVar = this.a;
                }
            }
            if (daqVarH0 != null && (com.lifesense.plugin.ble.a.a.o.ReadCharacteristic != daqVarH0.h() || com.lifesense.plugin.ble.a.a.o.WriteCharacteristic != daqVarH0.h())) {
                a9qVar = this.a;
                a9qVar.J();
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public void onMtuChanged(BluetoothGatt bluetoothGatt, int i, int i2) throws Throwable {
        super.onMtuChanged(bluetoothGatt, i, i2);
        this.a.d.C(this.a.z0());
        this.a.d.q();
        a9q a9qVar = this.a;
        a9qVar.m(a9qVar.j(a9qVar.f, "onMtuChanged >> " + i + "; status=" + i2, com.lifesense.plugin.ble.b.a.a.Warning_Message, null, true));
        this.a.o(bluetoothGatt, i, i2);
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public synchronized void onReadRemoteRssi(BluetoothGatt bluetoothGatt, int i, int i2) {
        try {
            this.a.d.C(this.a.z0());
            this.a.d.q();
            String address = this.a.g;
            if (bluetoothGatt != null && bluetoothGatt.getDevice() != null) {
                address = bluetoothGatt.getDevice().getAddress();
            }
            String str = address;
            String str2 = "rssi=" + i + "; obj=" + d5q.d(bluetoothGatt) + "; from[" + str + "]";
            a9q a9qVar = this.a;
            a9qVar.m(a9qVar.j(str, str2, com.lifesense.plugin.ble.b.a.a.Operating_Msg, null, true));
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public synchronized void onServicesDiscovered(BluetoothGatt bluetoothGatt, int i) {
        if (bluetoothGatt == null || i != 0) {
            this.a.p(bluetoothGatt, i, null);
            return;
        }
        a9q a9qVar = this.a;
        a9qVar.k = bluetoothGatt;
        a9qVar.e = new xaq(bluetoothGatt.getServices());
        this.a.w0();
        if (!this.a.e.g()) {
            a9q a9qVar2 = this.a;
            a9qVar2.p(bluetoothGatt, i, a9qVar2.e);
            return;
        }
        x5q.a().d(this.a.g, com.lifesense.plugin.ble.b.a.a.Discover_Service, true, "service{" + d5q.r(this.a.e.a()) + "}; status=" + i, null);
        l5q.p().r(this.a.f);
        a9q a9qVar3 = this.a;
        a9qVar3.p(bluetoothGatt, i, a9qVar3.e);
    }
}
