package com.oplus.aiunit.vision;

import android.bluetooth.BluetoothGatt;
import com.lifesense.plugin.ble.data.LSConnectState;
import com.lifesense.plugin.ble.data.LSDeviceInfo;
import com.lifesense.plugin.ble.data.other.ProductUserInfoType;
import java.util.UUID;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes7.dex */
public class qo8 {
    public LSDeviceInfo a;
    public Object b;
    public String c;
    public int d;
    public LSConnectState e;
    public saq f;
    public UUID g;
    public UUID h;
    public BluetoothGatt i;
    public ProductUserInfoType j;
    public String k;

    public synchronized Object a() {
        return this.b;
    }

    public synchronized BluetoothGatt b() {
        return this.i;
    }

    public synchronized LSDeviceInfo c() {
        return this.a;
    }

    public synchronized String d() {
        return this.c;
    }

    public synchronized int e() {
        return this.d;
    }

    public saq f() {
        return this.f;
    }

    public void g(UUID uuid) {
        this.h = uuid;
    }

    public void h(LSConnectState lSConnectState) {
        this.e = lSConnectState;
    }

    public synchronized void i(Object obj) {
        this.b = obj;
    }

    public synchronized void j(BluetoothGatt bluetoothGatt) {
        this.i = bluetoothGatt;
    }

    public synchronized void k(LSDeviceInfo lSDeviceInfo) {
        this.a = lSDeviceInfo;
    }

    public synchronized void l(String str) {
        this.c = str;
    }

    public synchronized void m(int i) {
        this.d = i;
    }

    public void n(saq saqVar) {
        this.f = saqVar;
    }

    public void o(UUID uuid) {
        this.g = uuid;
    }

    public String toString() {
        return "HandlerMessage{lsDevice=" + this.a + ", data=" + this.b + ", macAddress='" + this.c + "', packetType=" + this.d + ", connectState=" + this.e + ", protocolHandler=" + this.f + ", serviceName=" + this.g + ", characteristicName=" + this.h + ", gatt=" + this.i + ", userInfoType=" + this.j + ", srcData='" + this.k + '\'' + AbstractJsonLexerKt.END_OBJ;
    }
}
